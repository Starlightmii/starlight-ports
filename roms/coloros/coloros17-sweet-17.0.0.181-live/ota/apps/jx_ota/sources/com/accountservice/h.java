package com.accountservice;

import android.content.Context;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.ipc.AuthResponse;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.account.ams.trace.AcChainManager;
import com.platform.usercenter.account.ams.trace.AcTraceConstant;
import com.platform.usercenter.account.ams.trace.AcTraceHelper;
import com.platform.usercenter.common.util.AcEnvUtil;
import com.platform.usercenter.common.util.AcJsonUtils;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcRequestHelper;

/* JADX INFO: loaded from: classes.dex */
public final class h implements AcCallback<AcApiResponse<AuthResponse>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f2988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f2989b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f2990e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sf.b f2991f;

    public h(String str, Context context, String str2, String str3, p pVar, sf.b bVar) {
        this.f2988a = str;
        this.f2989b = context;
        this.c = str2;
        this.d = str3;
        this.f2990e = pVar;
        this.f2991f = bVar;
    }

    @Override // com.platform.usercenter.account.ams.apis.AcCallback
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void call(AcApiResponse<AuthResponse> response) {
        kotlin.jvm.internal.j.g(response, "response");
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iA = h0.f2992a.a(response.getCode());
        AcApiResponse<AuthResponse> acApiResponse = iA != response.getCode() ? new AcApiResponse<>(iA, response.getMsg(), response.getData()) : response;
        StringBuilder sbA = g.a("auth finish. response: ");
        sbA.append(acApiResponse.getCode());
        sbA.append(", data is null? ");
        sbA.append(acApiResponse.getData() == null);
        sbA.append("，traceId: ");
        sbA.append(this.f2988a);
        AcLogUtil.i("AcAuthApi", sbA.toString());
        AcLogUtil.s("AcAuthApi", "auth finish, response " + AcJsonUtils.toJson(acApiResponse));
        String str = this.f2988a;
        Context context = this.f2989b;
        AcTraceHelper acTraceHelper = AcTraceHelper.INSTANCE;
        AcApiResponse<AuthResponse> acApiResponse2 = acApiResponse;
        AcChainManager.addChainNode(str, context, acTraceHelper.mapOfBizResponse(this.c, this.d, acApiResponse.getCode(), acApiResponse.getMsg()), jCurrentTimeMillis, System.currentTimeMillis(), AcTraceConstant.METHOD_ID_AUTH_API_RESPONSE, null, null, acTraceHelper.mapOfAuthResponse(acApiResponse.getData()).toString(), (512 & 512) != 0 ? null : null);
        AuthResponse data = acApiResponse2.getData();
        if (data != null) {
            Context context2 = this.f2989b;
            String str2 = this.c;
            if (!AcRequestHelper.a(data)) {
                AcLogUtil.e("AcAuthApi", "it parse error!");
                ResponseEnum responseEnum = ResponseEnum.PARSE_ID_ERROR;
                call(new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
                return;
            }
            AcRequestHelper.a(context2, data, str2);
        }
        if (iA == ResponseEnum.REMOTE_SERVICE_DEAD.getCode()) {
            String str3 = this.c;
            String str4 = this.d;
            String pkgName = AcEnvUtil.getPkgName(this.f2989b);
            String pkgVersion = AcEnvUtil.getPkgVersion(this.f2989b);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            String msg = response.getMsg();
            if (msg == null) {
                msg = "";
            }
            acTraceHelper.binderDepthTrace(str3, str4, pkgName, pkgVersion, jCurrentTimeMillis2, iA, msg, this.f2988a);
        } else if (iA == ResponseEnum.NET_AUTH_EXPIRED.getCode()) {
            AcRequestHelper.a(this.f2989b);
        }
        this.f2990e.a(this.c + "_auth_api", acApiResponse2);
        this.f2991f.invoke(acApiResponse2);
    }
}
