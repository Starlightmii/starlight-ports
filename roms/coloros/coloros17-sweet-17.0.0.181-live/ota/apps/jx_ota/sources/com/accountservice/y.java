package com.accountservice;

import com.heytap.usercenter.accountsdk.AccountAgentClient;
import com.heytap.usercenter.accountsdk.AccountSDKConfig;
import com.heytap.usercenter.accountsdk.http.AccountNameTask;
import com.heytap.usercenter.accountsdk.model.BasicUserInfo;
import com.heytap.usercenter.accountsdk.model.SignInAccount;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcAccountToken;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.common.util.AcLogUtil;

/* JADX INFO: loaded from: classes.dex */
public final class y implements AccountNameTask.onReqAccountCallback<SignInAccount> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f3043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f3044b;
    public final /* synthetic */ x c;
    public final /* synthetic */ AcCallback<Object> d;

    public y(String str, String str2, x xVar, AcCallback<Object> acCallback) {
        this.f3043a = str;
        this.f3044b = str2;
        this.c = xVar;
        this.d = acCallback;
    }

    @Override // com.heytap.usercenter.accountsdk.http.AccountNameTask.onReqAccountCallback
    public void onReqFinish(SignInAccount signInAccount) {
        SignInAccount signInAccount2 = signInAccount;
        AccountSDKConfig accountSDKConfig = this.c.f3041e;
        if (accountSDKConfig != null) {
            AccountAgentClient.get().init(accountSDKConfig);
        }
        StringBuilder sbA = g.a("request ");
        sbA.append(this.f3043a);
        sbA.append(" finish, data: ");
        sbA.append(signInAccount2);
        sbA.append("，traceId: ");
        sbA.append(this.f3044b);
        AcLogUtil.s("AcOldAccountClient", sbA.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("request ");
        sb2.append(this.f3043a);
        sb2.append(" finish, data is null? ");
        sb2.append(signInAccount2 == null);
        sb2.append("，traceId: ");
        e.a(sb2, this.f3044b, "AcOldAccountClient");
        if (signInAccount2 == null) {
            AcCallback<Object> acCallback = this.d;
            ResponseEnum responseEnum = ResponseEnum.REMOTE_DATA_NULL;
            acCallback.call(new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null));
            return;
        }
        String str = signInAccount2.token;
        String str2 = signInAccount2.deviceId;
        if (str2 == null) {
            str2 = "";
        }
        BasicUserInfo basicUserInfo = signInAccount2.userInfo;
        String str3 = basicUserInfo != null ? basicUserInfo.ssoid : null;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = basicUserInfo != null ? basicUserInfo.country : null;
        String str5 = str4 == null ? "" : str4;
        if (str != null) {
            StringBuilder sbA2 = g.a("request ");
            sbA2.append(this.f3043a);
            sbA2.append(" success，traceId: ");
            e.a(sbA2, this.f3044b, "AcOldAccountClient");
            this.d.call(new AcApiResponse(ResponseEnum.SUCCESS.getCode(), null, new AcAccountToken(str, str2, str3, null, str5, null), 2, null));
            return;
        }
        int iA = h0.f2992a.a(signInAccount2.resultCode);
        String str6 = signInAccount2.resultMsg;
        String str7 = str6 != null ? str6 : "";
        StringBuilder sbA3 = g.a("request ");
        sbA3.append(this.f3043a);
        sbA3.append(" fail, code: ");
        sbA3.append(iA);
        sbA3.append(", msg: ");
        sbA3.append(str7);
        sbA3.append("，traceId: ");
        sbA3.append(this.f3044b);
        AcLogUtil.e("AcOldAccountClient", sbA3.toString());
        this.d.call(new AcApiResponse(iA, str7, null));
    }

    @Override // com.heytap.usercenter.accountsdk.http.AccountNameTask.onReqAccountCallback
    public void onReqLoading() {
        StringBuilder sbA = g.a("request ");
        sbA.append(this.f3043a);
        sbA.append(" loading..traceId: ");
        e.a(sbA, this.f3044b, "AcOldAccountClient");
    }

    @Override // com.heytap.usercenter.accountsdk.http.AccountNameTask.onReqAccountCallback
    public void onReqStart() {
        StringBuilder sbA = g.a("request ");
        sbA.append(this.f3043a);
        sbA.append(" start..traceId: ");
        e.a(sbA, this.f3044b, "AcOldAccountClient");
    }
}
