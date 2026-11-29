package com.accountservice;

import android.content.Context;
import android.text.TextUtils;
import com.accountservice.c0;
import com.platform.account.net.netrequest.uc.CoreResponse;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.apis.beans.AcRefreshTokenResponse;
import com.platform.usercenter.account.ams.apis.beans.AcTokenBean;
import com.platform.usercenter.account.ams.apis.beans.RefreshTokenRequest;
import com.platform.usercenter.account.ams.ipc.AuthResponse;
import com.platform.usercenter.account.ams.ipc.BasicInfoBean;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.account.ams.trace.AcChainManager;
import com.platform.usercenter.account.ams.trace.AcTraceConstant;
import com.platform.usercenter.account.ams.trace.AcTraceHelper;
import com.platform.usercenter.common.constants.AcConstants;
import com.platform.usercenter.common.net.AcNetworkBase;
import com.platform.usercenter.common.util.AcAppHelper;
import com.platform.usercenter.common.util.AcEnvUtil;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcRequestHelper;
import com.platform.usercenter.tools.json.JsonUtil;
import java.util.HashMap;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2982a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public static p f2983b;

    public static final class a {
    }

    public final void a(final Context context, final AuthResponse authResponse, final String str, final String str2, final String str3, final sf.b bVar) {
        String str4;
        String str5;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String envInfo = AcEnvUtil.INSTANCE.getEnvInfo(context, str, str2, authResponse.getPkgSign(), authResponse.getDeviceId());
        String id2 = authResponse.getId();
        if ((id2 == null || id2.length() == 0) && AcRequestHelper.a(authResponse)) {
            AcRequestHelper.a(context, authResponse, str);
        }
        String id3 = authResponse.getId();
        if (id3 == null || id3.length() == 0) {
            AcLogUtil.e("AcRefreshTokenApi", "refreshToken error: parse id error!traceId: " + str3);
            ResponseEnum responseEnum = ResponseEnum.PARSE_ID_ERROR;
            ((d0) bVar).invoke((Object) new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
            return;
        }
        String accessToken = authResponse.getAccessToken();
        String refreshToken = authResponse.getRefreshToken();
        if (b0.d == null) {
            synchronized (b0.class) {
                try {
                    if (b0.d == null) {
                        b0.d = new b0(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        b0 b0Var = b0.d;
        synchronized (b0Var) {
            if (TextUtils.isEmpty(b0Var.f2979b)) {
                try {
                    if (!b0Var.c) {
                        AcLogUtil.i("AcOpenIdHelper", "initStdId");
                        try {
                            s4.a.D(b0Var.f2978a);
                            b0Var.c = true;
                            AcLogUtil.i("AcOpenIdHelper", "init stdid finish");
                        } catch (Exception unused) {
                            AcLogUtil.e("AcOpenIdHelper", "init stdid fail!");
                        }
                    }
                    b0Var.f2979b = (String) s4.a.A(4).d;
                    AcLogUtil.i("AcOpenIdHelper", "getDuid finish! duid is null? " + TextUtils.isEmpty(b0Var.f2979b));
                } catch (Exception e3) {
                    AcLogUtil.e("AcOpenIdHelper", "getDuid error: " + e3);
                }
                str4 = b0Var.f2979b;
            } else {
                str4 = b0Var.f2979b;
            }
            str5 = str4;
        }
        final RefreshTokenRequest refreshTokenRequest = new RefreshTokenRequest(str2, id3, envInfo, accessToken, refreshToken, str5);
        AcChainManager.addChainNode(str3, context, AcTraceHelper.INSTANCE.mapOfNetRequest(str, str2, authResponse.getHost()), jCurrentTimeMillis, System.currentTimeMillis(), AcTraceConstant.METHOD_ID_REFRESH_API_REQUEST, null, kotlin.collections.x.q0(new Pair("i", id3), new Pair("at", refreshTokenRequest.getAccessToken()), new Pair("rt", refreshTokenRequest.getRefreshToken())).toString(), null, (512 & 512) != 0 ? null : null);
        m0 m0Var = (m0) t.a(context).getRetrofitApi(authResponse.getHost(), m0.class);
        HashMap map = new HashMap();
        map.put("X-BIZ-PACKAGE", AcEnvUtil.getPkgName(context));
        map.put("X-BIZ-VERSION", AcEnvUtil.getPkgVersion(context));
        map.put("X-BIZ-APPKEY", str2);
        String sdkVersionName = AcAppHelper.getSdkVersionName();
        kotlin.jvm.internal.j.f(sdkVersionName, "getSdkVersionName()");
        map.put("X-SDK-VERSION", sdkVersionName);
        map.put("X-SDK-TYPE", AcConstants.ID_SDK_TYPE);
        map.put("X-ID-SDK-VERSION", "10401");
        retrofit2.c<CoreResponse<AcRefreshTokenResponse>> cVarA = m0Var.a(map, refreshTokenRequest);
        AcLogUtil.s("AcRefreshTokenApi", "refresh token by " + refreshTokenRequest + ", sign: " + refreshTokenRequest.sign + ", traceId: " + str3);
        t.a(context).handleRetrofitCall(cVarA, str3, new AcNetworkBase.RequestCallBack() { // from class: q0.a
            @Override // com.platform.usercenter.common.net.AcNetworkBase.RequestCallBack
            public final void call(AcApiResponse acApiResponse) {
                c0.a(context, str3, str, str2, authResponse, bVar, refreshTokenRequest, acApiResponse);
            }
        });
    }

    public static final void a(Context context, String traceId, String appId, String appKey, AuthResponse authCache, sf.b callback, RefreshTokenRequest request, AcApiResponse acApiResponse) {
        AuthResponse authResponse;
        kotlin.jvm.internal.j.g(context, "$context");
        kotlin.jvm.internal.j.g(traceId, "$traceId");
        kotlin.jvm.internal.j.g(appId, "$appId");
        kotlin.jvm.internal.j.g(appKey, "$appKey");
        kotlin.jvm.internal.j.g(authCache, "$authCache");
        kotlin.jvm.internal.j.g(callback, "$callback");
        kotlin.jvm.internal.j.g(request, "$request");
        if (acApiResponse.getCode() == ResponseEnum.NET_ACCOUNT_EXPIRED.getCode()) {
            AcRequestHelper.a(context);
            AcLogUtil.d("AcRefreshTokenApi", "accountStateHandle NET_ACCOUNT_EXPIRED");
        }
        AcLogUtil.s("AcRefreshTokenApi", "refresh token response " + JsonUtil.toJson(acApiResponse));
        StringBuilder sb2 = new StringBuilder("refresh token response, code ");
        sb2.append(acApiResponse.getCode());
        sb2.append(", data is null? ");
        sb2.append(acApiResponse.getData() == null);
        AcLogUtil.i("AcRefreshTokenApi", sb2.toString());
        AcTraceHelper acTraceHelper = AcTraceHelper.INSTANCE;
        AcChainManager.addChainNode(traceId, context, acTraceHelper.mapOfBizResponse(appId, appKey, acApiResponse.getCode(), acApiResponse.getMsg()), System.currentTimeMillis(), System.currentTimeMillis(), AcTraceConstant.METHOD_ID_REFRESH_API_RESPONSE, null, null, acTraceHelper.mapOfRefreshResponse((AcRefreshTokenResponse) acApiResponse.getData()).toString(), (512 & 512) != 0 ? null : null);
        if (acApiResponse.isSuccess() && acApiResponse.getData() != null) {
            AcRefreshTokenResponse acRefreshTokenResponse = (AcRefreshTokenResponse) acApiResponse.getData();
            StringBuilder sbA = g.a("refresh token success, v3TokenResp is null? ");
            sbA.append((acRefreshTokenResponse != null ? acRefreshTokenResponse.getV3TokenResp() : null) == null);
            AcLogUtil.i("AcRefreshTokenApi", sbA.toString());
            if ((acRefreshTokenResponse != null ? acRefreshTokenResponse.getV3TokenResp() : null) != null) {
                AcTokenBean v3TokenResp = acRefreshTokenResponse.getV3TokenResp();
                kotlin.jvm.internal.j.d(v3TokenResp);
                String idToken = v3TokenResp.getIdToken();
                if (idToken == null) {
                    idToken = authCache.getIdToken();
                }
                AcTokenBean v3TokenResp2 = acRefreshTokenResponse.getV3TokenResp();
                kotlin.jvm.internal.j.d(v3TokenResp2);
                String accessToken = v3TokenResp2.getAccessToken();
                AcTokenBean v3TokenResp3 = acRefreshTokenResponse.getV3TokenResp();
                kotlin.jvm.internal.j.d(v3TokenResp3);
                String refreshToken = v3TokenResp3.getRefreshToken();
                String pkgSign = authCache.getPkgSign();
                String deviceId = authCache.getDeviceId();
                String host = authCache.getHost();
                AcTokenBean v3TokenResp4 = acRefreshTokenResponse.getV3TokenResp();
                kotlin.jvm.internal.j.d(v3TokenResp4);
                Long accessTokenExp = v3TokenResp4.getAccessTokenExp();
                AcTokenBean v3TokenResp5 = acRefreshTokenResponse.getV3TokenResp();
                kotlin.jvm.internal.j.d(v3TokenResp5);
                Long refreshTokenExp = v3TokenResp5.getRefreshTokenExp();
                AcTokenBean v3TokenResp6 = acRefreshTokenResponse.getV3TokenResp();
                kotlin.jvm.internal.j.d(v3TokenResp6);
                Long accessTokenRfAdv = v3TokenResp6.getAccessTokenRfAdv();
                AcTokenBean v3TokenResp7 = acRefreshTokenResponse.getV3TokenResp();
                kotlin.jvm.internal.j.d(v3TokenResp7);
                AuthResponse authResponse2 = new AuthResponse(idToken, accessToken, refreshToken, pkgSign, deviceId, host, accessTokenExp, refreshTokenExp, accessTokenRfAdv, v3TokenResp7.getRefreshTokenRfAdv());
                authResponse2.setId(authCache.getId());
                authResponse2.setBrand(authCache.getBrand());
                authResponse2.setCountry(authCache.getCountry());
                authResponse2.setIdc(authCache.getIdc());
                authResponse = authResponse2;
            } else {
                AcLogUtil.i("AcRefreshTokenApi", "Refresh token finish: Tokens are not expired! traceId: ".concat(traceId));
                authResponse = authCache;
            }
            callback.invoke(new AcApiResponse(ResponseEnum.SUCCESS.getCode(), null, authResponse, 2, null));
            return;
        }
        AcLogUtil.e("AcRefreshTokenApi", "refresh token error");
        callback.invoke(new AcApiResponse(acApiResponse.getCode(), acApiResponse.getMsg(), null, 4, null));
        String json = JsonUtil.toJson(new n0(authCache.getAccessToken(), authCache.getRefreshToken(), authCache.getPkgSign(), authCache.getDeviceId()));
        kotlin.jvm.internal.j.f(json, "toJson(this)");
        BasicInfoBean basicInfo = AcEnvUtil.getBasicInfo(context);
        String host2 = authCache.getHost();
        String pkgName = basicInfo.getPkgName();
        String pkgVersion = basicInfo.getPkgVersion();
        long j2 = request.timestamp;
        int code = acApiResponse.getCode();
        String msg = acApiResponse.getMsg();
        if (msg == null) {
            msg = "none";
        }
        AcTraceHelper.networkErrorTrace(appId, appKey, "refreshApi", json, host2, pkgName, pkgVersion, j2, code, msg, traceId);
    }
}
