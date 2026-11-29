package com.accountservice;

import android.annotation.SuppressLint;
import android.content.Context;
import com.heytap.usercenter.accountsdk.AccountAgent;
import com.heytap.usercenter.accountsdk.AccountAgentClient;
import com.heytap.usercenter.accountsdk.AccountSDKConfig;
import com.heytap.usercenter.accountsdk.http.AccountNameTask;
import com.heytap.usercenter.accountsdk.model.AccountEntity;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcAccountToken;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.apis.beans.RequestKeys;
import com.platform.usercenter.account.ams.bean.AcLoginParam;
import com.platform.usercenter.account.ams.clients.AcAccountScheduler;
import com.platform.usercenter.account.ams.helper.AcProcessForegroundMonitor;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.account.ams.trace.AcTraceHelper;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcThreadPoolUtils;
import com.platform.usercenter.common.util.Submitter;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class x extends i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f3039f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    public static x f3040g;
    public Context c;
    public final AcAccountScheduler d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AccountSDKConfig f3041e;

    public static final class a {
        public final x a(Context context) {
            kotlin.jvm.internal.j.g(context, "context");
            x xVar = x.f3040g;
            if (xVar == null) {
                synchronized (this) {
                    xVar = x.f3040g;
                    if (xVar == null) {
                        xVar = new x(context);
                        x.f3040g = xVar;
                    }
                }
            }
            return xVar;
        }
    }

    public static final class b extends Lambda implements sf.b {

        public static final class a implements AcCallback<AcApiResponse<AcAccountToken>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Submitter<AcApiResponse<AcAccountToken>> f3042a;

            public a(Submitter<AcApiResponse<AcAccountToken>> submitter) {
                this.f3042a = submitter;
            }

            @Override // com.platform.usercenter.account.ams.apis.AcCallback
            public void call(AcApiResponse<AcAccountToken> acApiResponse) {
                AcApiResponse<AcAccountToken> response = acApiResponse;
                kotlin.jvm.internal.j.g(response, "response");
                this.f3042a.submit(response);
            }
        }

        public b() {
            super(1);
        }

        @Override // sf.b
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Submitter<AcApiResponse<AcAccountToken>>) obj);
            return kotlin.n.f10928a;
        }

        public final void invoke(Submitter<AcApiResponse<AcAccountToken>> submitter) {
            kotlin.jvm.internal.j.g(submitter, "submitter");
            x.this.getAccountTokenAsync(new a(submitter));
        }
    }

    public static final class c extends Lambda implements sf.b {
        public final /* synthetic */ String $traceId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(1);
            this.$traceId = str;
        }

        @Override // sf.b
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AcCallback<Object>) obj);
            return kotlin.n.f10928a;
        }

        public final void invoke(AcCallback<Object> innerCallback) {
            kotlin.jvm.internal.j.g(innerCallback, "innerCallback");
            boolean zIsLogin = AccountAgent.isLogin(x.this.c, "");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("getAccountTokenAsync, isLogin? ");
            sb2.append(zIsLogin);
            sb2.append("，traceId: ");
            com.accountservice.e.a(sb2, this.$traceId, "AcOldAccountClient");
            if (zIsLogin) {
                x xVar = x.this;
                AccountAgent.getSignInAccount(xVar.c, "", x.a(xVar, this.$traceId, RequestKeys.REQUEST_GET_ACCOUNT_TOKEN, innerCallback));
            } else {
                ResponseEnum responseEnum = ResponseEnum.ERROR_NOT_AUTH;
                innerCallback.call(new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null));
            }
        }
    }

    public static final class d extends Lambda implements sf.b {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ boolean $isShowPage;
        public final /* synthetic */ String $traceId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z10, Context context, String str) {
            super(1);
            this.$isShowPage = z10;
            this.$context = context;
            this.$traceId = str;
        }

        @Override // sf.b
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AcCallback<Object>) obj);
            return kotlin.n.f10928a;
        }

        public final void invoke(AcCallback<Object> innerCallback) {
            kotlin.jvm.internal.j.g(innerCallback, "innerCallback");
            x.a(x.this, this.$isShowPage);
            AccountAgent.reqSignInAccount(this.$context, "", x.a(x.this, this.$traceId, RequestKeys.REQUEST_AUTH_SIGN_IN, innerCallback));
        }
    }

    public static final class e extends Lambda implements sf.b {
        public final /* synthetic */ String $traceId;
        public final /* synthetic */ x this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, x xVar) {
            super(1);
            this.$traceId = str;
            this.this$0 = xVar;
        }

        @Override // sf.b
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AcCallback<Object>) obj);
            return kotlin.n.f10928a;
        }

        public final void invoke(AcCallback<Object> innerCallback) {
            kotlin.jvm.internal.j.g(innerCallback, "innerCallback");
            if (!AcProcessForegroundMonitor.getInstance().isForeground()) {
                StringBuilder sbA = g.a("refreshToken failed, app is in background，traceId: ");
                sbA.append(this.$traceId);
                AcLogUtil.e("AcOldAccountClient", sbA.toString());
                innerCallback.call(new AcApiResponse(ResponseEnum.ERROR_JUMP_IN_BACKGROUND.getCode(), "Can't refresh token in background", null, 4, null));
                return;
            }
            boolean zIsLogin = AccountAgent.isLogin(this.this$0.c, "");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("refreshToken, isLogin? ");
            sb2.append(zIsLogin);
            sb2.append("，traceId: ");
            com.accountservice.e.a(sb2, this.$traceId, "AcOldAccountClient");
            if (!zIsLogin) {
                ResponseEnum responseEnum = ResponseEnum.ERROR_NOT_AUTH;
                innerCallback.call(new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
            } else {
                x.a(this.this$0, false);
                x xVar = this.this$0;
                AccountAgent.reqSignInAccount(xVar.c, "", x.a(xVar, this.$traceId, RequestKeys.REQUEST_REFRESH_TOKEN, innerCallback));
            }
        }
    }

    public x(Context context) {
        super(context);
        this.c = context;
        this.d = new AcAccountScheduler("AcOldAccountClient", "");
    }

    public static final AccountNameTask.onReqAccountCallback a(x xVar, String str, String str2, AcCallback acCallback) {
        xVar.getClass();
        return new y(str2, str, xVar, acCallback);
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void getAccountInfo(AcCallback<AcApiResponse<AcAccountInfo>> callback) {
        kotlin.jvm.internal.j.g(callback, "callback");
        AcThreadPoolUtils.Companion companion = AcThreadPoolUtils.INSTANCE;
        if (companion.isMainThread()) {
            AcLogUtil.i("AcOldAccountClient", "run getAccountInfo on new thread");
            companion.runOnWorkerThread(new p000if.c(6, this, callback));
        } else {
            String strCreateTraceId = AcTraceHelper.createTraceId();
            this.d.executeAsync(RequestKeys.REQUEST_GET_USER_INFO, strCreateTraceId, callback, new z(this, strCreateTraceId));
        }
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public AcApiResponse<AcAccountToken> getAccountToken() {
        AcThreadPoolUtils.Companion companion = AcThreadPoolUtils.INSTANCE;
        if (companion.isMainThread()) {
            AcLogUtil.e("AcOldAccountClient", "getAccountToken error: main thread");
            ResponseEnum responseEnum = ResponseEnum.GET_TOKEN_IN_MAIN_ERROR;
            return new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null);
        }
        AcApiResponse<AcAccountToken> acApiResponse = (AcApiResponse) companion.runInBlock(this.d.getTimeout(), new b());
        if (acApiResponse != null) {
            return acApiResponse;
        }
        AcLogUtil.e("AcOldAccountClient", "getAccountToken error, data is null");
        ResponseEnum responseEnum2 = ResponseEnum.ERROR_UNKNOWN_INNER_ERROR;
        return new AcApiResponse<>(responseEnum2.getCode(), responseEnum2.getRemark(), null, 4, null);
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void getAccountTokenAsync(AcCallback<AcApiResponse<AcAccountToken>> callback) {
        kotlin.jvm.internal.j.g(callback, "callback");
        String strCreateTraceId = AcTraceHelper.createTraceId();
        this.d.executeAsync(RequestKeys.REQUEST_GET_ACCOUNT_TOKEN, strCreateTraceId, callback, new c(strCreateTraceId));
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public AcApiResponse<String> getId() {
        AccountEntity accountEntity = AccountAgent.getAccountEntity(this.c, "");
        if (accountEntity == null) {
            AcLogUtil.e("AcOldAccountClient", "getId failed! User didn't login");
            ResponseEnum responseEnum = ResponseEnum.ERROR_NOT_AUTH;
            return new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null);
        }
        String str = accountEntity.ssoid;
        if (str == null) {
            AcLogUtil.e("AcOldAccountClient", "getId failed! id is null");
            return new AcApiResponse<>(ResponseEnum.REMOTE_DATA_NULL.getCode(), "Id is null", null, 4, null);
        }
        AcLogUtil.i("AcOldAccountClient", "getId success");
        return new AcApiResponse<>(ResponseEnum.SUCCESS.getCode(), null, str, 2, null);
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public boolean isTokenExist() {
        return AccountAgent.isLogin(this.c, "");
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void login(Context context, boolean z10, AcCallback<AcApiResponse<AcAccountToken>> callback) {
        kotlin.jvm.internal.j.g(context, "context");
        kotlin.jvm.internal.j.g(callback, "callback");
        if (com.accountservice.d.b(context) >= 82300 || z10) {
            String strCreateTraceId = AcTraceHelper.createTraceId();
            this.d.executeAsync(RequestKeys.REQUEST_AUTH_SIGN_IN, strCreateTraceId, callback, new d(z10, context, strCreateTraceId));
        } else if (AccountAgent.isLogin(context, "")) {
            AcLogUtil.i("AcOldAccountClient", "account isLogin, start getAccountToken");
            getAccountTokenAsync(callback);
        } else {
            AcLogUtil.i("AcOldAccountClient", "account isUnLogin, isShowPage needs to be set to true");
            ResponseEnum responseEnum = ResponseEnum.AUTH_NOT_SHOW_PAGE;
            callback.call(new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null));
        }
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void loginWithParam(Context context, boolean z10, AcLoginParam acLoginParam, AcCallback<AcApiResponse<AcAccountToken>> callback) {
        kotlin.jvm.internal.j.g(context, "context");
        kotlin.jvm.internal.j.g(callback, "callback");
        AcLogUtil.i("AcOldAccountClient", "not support login with param, just common login");
        login(context, z10, callback);
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void refreshToken(AcCallback<AcApiResponse<AcAccountToken>> callback) {
        kotlin.jvm.internal.j.g(callback, "callback");
        String strCreateTraceId = AcTraceHelper.createTraceId();
        this.d.executeAsync(RequestKeys.REQUEST_REFRESH_TOKEN, strCreateTraceId, callback, new e(strCreateTraceId, this));
    }

    @Override // com.accountservice.i, com.platform.usercenter.account.ams.clients.IAcAccountClient
    public boolean switchEnv(int i9, Boolean bool) {
        super.switchEnv(i9, bool);
        return true;
    }

    public static final void a(x xVar, boolean z10) {
        xVar.getClass();
        xVar.f3041e = AccountAgentClient.get().getConfig();
        AccountAgentClient.get().init(AccountAgentClient.get().getConfig().newBuilder().extension(new a0(z10)).create());
    }

    public static final void a(x this$0, AcCallback callback) {
        kotlin.jvm.internal.j.g(this$0, "this$0");
        kotlin.jvm.internal.j.g(callback, "$callback");
        String strCreateTraceId = AcTraceHelper.createTraceId();
        this$0.d.executeAsync(RequestKeys.REQUEST_GET_USER_INFO, strCreateTraceId, callback, new z(this$0, strCreateTraceId));
    }
}
