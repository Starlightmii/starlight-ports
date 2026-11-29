package com.accountservice;

import com.heytap.usercenter.accountsdk.AccountAgent;
import com.heytap.usercenter.accountsdk.http.AccountNameTask;
import com.heytap.usercenter.accountsdk.model.BasicUserInfo;
import com.heytap.usercenter.accountsdk.model.SignInAccount;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.common.util.AcLogUtil;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class z extends Lambda implements sf.b {
    public final /* synthetic */ String $traceId;
    public final /* synthetic */ x this$0;

    public static final class a implements AccountNameTask.onReqAccountCallback<SignInAccount> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f3045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AcCallback<Object> f3046b;

        public a(String str, AcCallback<Object> acCallback) {
            this.f3045a = str;
            this.f3046b = acCallback;
        }

        @Override // com.heytap.usercenter.accountsdk.http.AccountNameTask.onReqAccountCallback
        public void onReqFinish(SignInAccount signInAccount) {
            SignInAccount signInAccount2 = signInAccount;
            AcLogUtil.s("AcOldAccountClient", "request realGetAccountInfo finish, data: " + signInAccount2 + "，traceId: " + this.f3045a);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("request realGetAccountInfo finish, data is null? ");
            boolean z10 = false;
            sb2.append(signInAccount2 == null);
            sb2.append("，traceId: ");
            e.a(sb2, this.f3045a, "AcOldAccountClient");
            if (signInAccount2 == null) {
                AcCallback<Object> acCallback = this.f3046b;
                ResponseEnum responseEnum = ResponseEnum.REMOTE_DATA_NULL;
                acCallback.call(new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null));
                return;
            }
            if (!signInAccount2.isLogin) {
                int iA = h0.f2992a.a(signInAccount2.resultCode);
                String str = signInAccount2.resultMsg;
                String str2 = str != null ? str : "";
                AcLogUtil.e("AcOldAccountClient", "request realGetAccountInfo fail, code: " + iA + ", msg: " + str2 + "，traceId: " + this.f3045a);
                this.f3046b.call(new AcApiResponse(iA, str2, null));
                return;
            }
            e.a(g.a("realGetAccountInfo success，traceId: "), this.f3045a, "AcOldAccountClient");
            BasicUserInfo basicUserInfo = signInAccount2.userInfo;
            String str3 = basicUserInfo != null ? basicUserInfo.avatarUrl : null;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = basicUserInfo != null ? basicUserInfo.userName : null;
            if (str4 == null) {
                str4 = "";
            }
            String str5 = basicUserInfo != null ? basicUserInfo.accountName : null;
            if (str5 == null) {
                str5 = "";
            }
            String str6 = basicUserInfo != null ? basicUserInfo.ssoid : null;
            AcAccountInfo acAccountInfo = new AcAccountInfo(str3, str4, str5, str6 != null ? str6 : "");
            acAccountInfo.setSex(basicUserInfo != null ? basicUserInfo.gender : null);
            acAccountInfo.setClassifyByAge(basicUserInfo != null ? basicUserInfo.classifyByAge : null);
            acAccountInfo.setStatus(basicUserInfo != null ? basicUserInfo.status : null);
            acAccountInfo.setMaskedMobile(basicUserInfo != null ? basicUserInfo.boundPhone : null);
            acAccountInfo.setMaskedEmail(basicUserInfo != null ? basicUserInfo.boundEmail : null);
            acAccountInfo.setCountry(basicUserInfo != null ? basicUserInfo.country : null);
            if (basicUserInfo != null && !basicUserInfo.userNameNeedModify) {
                z10 = true;
            }
            acAccountInfo.setNameHasModified(z10);
            acAccountInfo.setRegisterTime(basicUserInfo != null ? basicUserInfo.registerTime : null);
            AcCallback<Object> acCallback2 = this.f3046b;
            ResponseEnum responseEnum2 = ResponseEnum.SUCCESS;
            acCallback2.call(new AcApiResponse(responseEnum2.getCode(), responseEnum2.getRemark(), acAccountInfo));
        }

        @Override // com.heytap.usercenter.accountsdk.http.AccountNameTask.onReqAccountCallback
        public void onReqLoading() {
            e.a(g.a("realGetAccountInfo loading..traceId: "), this.f3045a, "AcOldAccountClient");
        }

        @Override // com.heytap.usercenter.accountsdk.http.AccountNameTask.onReqAccountCallback
        public void onReqStart() {
            e.a(g.a("realGetAccountInfo start..traceId: "), this.f3045a, "AcOldAccountClient");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(x xVar, String str) {
        super(1);
        this.this$0 = xVar;
        this.$traceId = str;
    }

    @Override // sf.b
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((AcCallback<Object>) obj);
        return kotlin.n.f10928a;
    }

    public final void invoke(AcCallback<Object> innerCallback) {
        kotlin.jvm.internal.j.g(innerCallback, "innerCallback");
        boolean zIsLogin = AccountAgent.isLogin(this.this$0.c, "");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("realGetAccountInfo, isLogin? ");
        sb2.append(zIsLogin);
        sb2.append("，traceId: ");
        e.a(sb2, this.$traceId, "AcOldAccountClient");
        if (zIsLogin) {
            AccountAgent.getSignInAccount(this.this$0.c, "", new a(this.$traceId, innerCallback));
        } else {
            ResponseEnum responseEnum = ResponseEnum.ERROR_NOT_AUTH;
            innerCallback.call(new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
        }
    }
}
