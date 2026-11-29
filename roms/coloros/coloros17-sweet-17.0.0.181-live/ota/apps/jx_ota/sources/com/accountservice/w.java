package com.accountservice;

import android.app.Activity;
import android.content.Context;
import com.platform.usercenter.account.ams.AcAccountConfig;
import com.platform.usercenter.account.ams.AcAccountManager;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcAccountToken;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.apis.beans.FileConstants;
import com.platform.usercenter.account.ams.apis.beans.RequestKeys;
import com.platform.usercenter.account.ams.bean.AcLoginParam;
import com.platform.usercenter.account.ams.clients.AcAccountScheduler;
import com.platform.usercenter.account.ams.helper.AcProcessForegroundMonitor;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;
import com.platform.usercenter.account.ams.ipc.AcAuthLoginRequestBean;
import com.platform.usercenter.account.ams.ipc.AuthResponse;
import com.platform.usercenter.account.ams.ipc.BasicInfoBean;
import com.platform.usercenter.account.ams.ipc.IpcRequest;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.account.ams.trace.AcChainManager;
import com.platform.usercenter.account.ams.trace.AcTraceConstant;
import com.platform.usercenter.account.ams.trace.AcTraceHelper;
import com.platform.usercenter.account.ams.trace.Chain;
import com.platform.usercenter.common.util.AcEnvUtil;
import com.platform.usercenter.common.util.AcJsonUtils;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcRequestHelper;
import com.platform.usercenter.common.util.AcThreadPoolUtils;
import com.platform.usercenter.common.util.Submitter;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class w extends com.accountservice.i {
    public final String c;
    public Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AcAccountScheduler f3025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f3026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f3027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f3028h;

    public static final class a extends Lambda implements sf.a {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final com.accountservice.f mo43invoke() {
            return new com.accountservice.f();
        }
    }

    public static final class b extends Lambda implements sf.b {
        public final /* synthetic */ String $traceId;

        public static final class a extends Lambda implements sf.b {
            public final /* synthetic */ AcCallback<Object> $innerCallback;
            public final /* synthetic */ String $traceId;
            public final /* synthetic */ w this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(w wVar, String str, AcCallback<Object> acCallback) {
                super(1);
                this.this$0 = wVar;
                this.$traceId = str;
                this.$innerCallback = acCallback;
            }

            @Override // sf.b
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AcApiResponse<AcAccountInfo>) obj);
                return kotlin.n.f10928a;
            }

            public final void invoke(AcApiResponse<AcAccountInfo> res) {
                kotlin.jvm.internal.j.g(res, "res");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("getAccountInfo response ");
                sb2.append(res.getCode());
                sb2.append(", appId: ");
                sb2.append(this.this$0.c);
                sb2.append(", traceId: ");
                com.accountservice.e.a(sb2, this.$traceId, "AcInnerAccountClient");
                this.$innerCallback.call(res);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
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
            AcAccountConfig config = AcAccountManager.getConfig(w.this.c);
            String appKey = config != null ? config.getAppKey() : null;
            if (appKey == null) {
                appKey = "";
            }
            q qVar = (q) w.this.f3028h.getValue();
            w wVar = w.this;
            Context context = wVar.d;
            String appId = wVar.c;
            String traceId = this.$traceId;
            a aVar = new a(wVar, traceId, innerCallback);
            qVar.getClass();
            kotlin.jvm.internal.j.g(context, "context");
            kotlin.jvm.internal.j.g(appId, "appId");
            kotlin.jvm.internal.j.g(traceId, "traceId");
            if (((AuthResponse) AcRequestHelper.a(context, FileConstants.AUTH_SP_NAME, appId, AuthResponse.class, false, 16)) == null) {
                AcLogUtil.e("AcGetProfileApi", "request error: auth token is null, traceId: ".concat(traceId));
                ResponseEnum responseEnum = ResponseEnum.ERROR_NOT_AUTH;
                aVar.invoke((Object) new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
                return;
            }
            p pVarA = q.f3017b;
            if (pVarA == null) {
                pVarA = new p.a(context, "profileApiControl").a("STRATEGY_ERROR").a();
                q.f3017b = pVarA;
                kotlin.jvm.internal.j.f(pVarA, "Builder(context, GET_PRO… = this\n                }");
            }
            String strA = pVarA.a(appId.concat("_get_profile_api"));
            if (strA == null) {
                IpcRequest ipcRequest = new IpcRequest();
                ipcRequest.setRequestType(-1002);
                BasicInfoBean basicInfo = AcEnvUtil.getBasicInfo(context);
                basicInfo.setBizAppId(appId);
                basicInfo.setBizAppKey(appKey);
                AcRequestHelper.a(false, context, ipcRequest, basicInfo, AcAccountInfo.class, traceId, false, new r(traceId, pVarA, appId, aVar));
                return;
            }
            AcLogUtil.e("AcGetProfileApi", "request freq, interrupted by " + strA + " , traceId: " + traceId);
            ResponseEnum responseEnum2 = ResponseEnum.GET_PROFILE_FREQUENTLY_ERROR;
            aVar.invoke((Object) new AcApiResponse(responseEnum2.getCode(), responseEnum2.getRemark(), null, 4, null));
        }
    }

    public static final class c extends Lambda implements sf.b {

        public static final class a implements AcCallback<AcApiResponse<AcAccountToken>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Submitter<AcApiResponse<AcAccountToken>> f3029a;

            public a(Submitter<AcApiResponse<AcAccountToken>> submitter) {
                this.f3029a = submitter;
            }

            @Override // com.platform.usercenter.account.ams.apis.AcCallback
            public void call(AcApiResponse<AcAccountToken> acApiResponse) {
                AcApiResponse<AcAccountToken> response = acApiResponse;
                kotlin.jvm.internal.j.g(response, "response");
                this.f3029a.submit(response);
            }
        }

        public c() {
            super(1);
        }

        @Override // sf.b
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Submitter<AcApiResponse<AcAccountToken>>) obj);
            return kotlin.n.f10928a;
        }

        public final void invoke(Submitter<AcApiResponse<AcAccountToken>> submitter) {
            kotlin.jvm.internal.j.g(submitter, "submitter");
            w.this.getAccountTokenAsync(new a(submitter));
        }
    }

    public static final class d implements AcCallback<AcApiResponse<AcAccountToken>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AcCallback<AcApiResponse<AcAccountToken>> f3031b;

        public d(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
            this.f3031b = acCallback;
        }

        @Override // com.platform.usercenter.account.ams.apis.AcCallback
        public void call(AcApiResponse<AcAccountToken> acApiResponse) {
            AcApiResponse<AcAccountToken> response = acApiResponse;
            kotlin.jvm.internal.j.g(response, "response");
            AcLogUtil.s("AcInnerAccountClient", "getAccountTokenAsync callback " + AcJsonUtils.toJson(response) + ", appId: " + w.this.c);
            StringBuilder sb2 = new StringBuilder("getAccountTokenAsync callback code: ");
            sb2.append(response.getCode());
            sb2.append(", data is null? ");
            sb2.append(response.getData() == null);
            AcLogUtil.i("AcInnerAccountClient", sb2.toString());
            if (response.isSuccess()) {
                this.f3031b.call(response);
                return;
            }
            AcCallback<AcApiResponse<AcAccountToken>> acCallback = this.f3031b;
            ResponseEnum responseEnum = ResponseEnum.ERROR_NOT_AUTH;
            acCallback.call(new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
        }
    }

    public static final class e extends Lambda implements sf.b {
        public final /* synthetic */ AcAccountConfig $config;
        public final /* synthetic */ Context $context;
        public final /* synthetic */ boolean $isShowPage;
        public final /* synthetic */ AcLoginParam $request;
        public final /* synthetic */ String $traceId;
        public final /* synthetic */ w this$0;

        public static final class a extends Lambda implements sf.b {
            public final /* synthetic */ AcCallback<Object> $innerCallback;
            public final /* synthetic */ String $traceId;
            public final /* synthetic */ w this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(w wVar, String str, AcCallback<Object> acCallback) {
                super(1);
                this.this$0 = wVar;
                this.$traceId = str;
                this.$innerCallback = acCallback;
            }

            @Override // sf.b
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AcApiResponse<AuthResponse>) obj);
                return kotlin.n.f10928a;
            }

            public final void invoke(AcApiResponse<AuthResponse> res) {
                kotlin.jvm.internal.j.g(res, "res");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("login response ");
                sb2.append(res.getCode());
                sb2.append(", appId: ");
                sb2.append(this.this$0.c);
                sb2.append(", traceId: ");
                com.accountservice.e.a(sb2, this.$traceId, "AcInnerAccountClient");
                this.$innerCallback.call(this.this$0.a(res));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context, w wVar, String str, AcAccountConfig acAccountConfig, boolean z10, AcLoginParam acLoginParam) {
            super(1);
            this.$context = context;
            this.this$0 = wVar;
            this.$traceId = str;
            this.$config = acAccountConfig;
            this.$isShowPage = z10;
            this.$request = acLoginParam;
        }

        @Override // sf.b
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AcCallback<Object>) obj);
            return kotlin.n.f10928a;
        }

        public final void invoke(AcCallback<Object> innerCallback) {
            kotlin.jvm.internal.j.g(innerCallback, "innerCallback");
            WeakReference weakReference = new WeakReference(this.$context);
            com.accountservice.f fVarA = this.this$0.a();
            Context context = this.this$0.d;
            String traceId = this.$traceId;
            AcAccountConfig acAccountConfig = this.$config;
            String appId = acAccountConfig != null ? acAccountConfig.getAppId() : null;
            if (appId == null) {
                appId = "";
            }
            AcAccountConfig acAccountConfig2 = this.$config;
            String appKey = acAccountConfig2 != null ? acAccountConfig2.getAppKey() : null;
            String str = appKey != null ? appKey : "";
            boolean z10 = this.$isShowPage;
            AcLoginParam acLoginParam = this.$request;
            a aVar = new a(this.this$0, this.$traceId, innerCallback);
            fVarA.getClass();
            kotlin.jvm.internal.j.g(context, "context");
            kotlin.jvm.internal.j.g(traceId, "traceId");
            p pVarA = com.accountservice.f.f2987b;
            if (pVarA == null) {
                pVarA = new p.a(context, "authApiControl").a("STRATEGY_SUCCESS").a("STRATEGY_ERROR").a();
                com.accountservice.f.f2987b = pVarA;
                kotlin.jvm.internal.j.f(pVarA, "Builder(context, AUTH_FR… = this\n                }");
            }
            String strA = pVarA.a(appId.concat("_auth_api"));
            if (strA != null) {
                AcLogUtil.e("AcAuthApi", "request freq, interrupted by " + strA + " , traceId: " + traceId);
                if (strA.equals("STRATEGY_SUCCESS")) {
                    aVar.invoke((Object) fVarA.a(context, appId));
                    return;
                } else {
                    ResponseEnum responseEnum = ResponseEnum.AUTH_CALLED_FREQUENTLY_ERROR;
                    aVar.invoke((Object) new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
                    return;
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zIsForeground = AcProcessForegroundMonitor.getInstance().isForeground();
            String json = AcJsonUtils.toJson(new AcAuthLoginRequestBean(appId, str, zIsForeground, z10, null, null, acLoginParam));
            IpcRequest ipcRequest = new IpcRequest();
            ipcRequest.setRequestType(-1001);
            ipcRequest.setParamsJson(json);
            ipcRequest.setTraceId(traceId);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("request by isShowPage: ");
            sb2.append(z10);
            sb2.append(", isForeground: ");
            sb2.append(zIsForeground);
            sb2.append(", traceId: ");
            com.accountservice.e.a(sb2, traceId, "AcAuthApi");
            String str2 = appId;
            String str3 = str;
            AcChainManager.addChainNode(traceId, context, AcTraceHelper.INSTANCE.mapOfBizRequest(appId, str), jCurrentTimeMillis, System.currentTimeMillis(), AcTraceConstant.METHOD_ID_AUTH_API_REQUEST, null, kotlin.collections.x.q0(new Pair("isShowPage", Boolean.valueOf(z10)), new Pair("isForeground", Boolean.valueOf(zIsForeground))).toString(), null, (512 & 512) != 0 ? null : null);
            BasicInfoBean basicInfo = AcEnvUtil.getBasicInfo(context);
            basicInfo.setBizAppId(str2);
            basicInfo.setBizAppKey(str3);
            AcRequestHelper.a(true, context, weakReference, ipcRequest, basicInfo, AuthResponse.class, traceId, true, new com.accountservice.h(traceId, context, str2, str3, pVarA, aVar));
        }
    }

    public static final class f implements AcCallback<AcApiResponse<AcAccountToken>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Chain f3032a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ w f3033b;
        public final /* synthetic */ AcAccountConfig c;
        public final /* synthetic */ String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ AcCallback<AcApiResponse<AcAccountToken>> f3034e;

        public f(Chain chain, w wVar, AcAccountConfig acAccountConfig, String str, AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
            this.f3032a = chain;
            this.f3033b = wVar;
            this.c = acAccountConfig;
            this.d = str;
            this.f3034e = acCallback;
        }

        @Override // com.platform.usercenter.account.ams.apis.AcCallback
        public void call(AcApiResponse<AcAccountToken> acApiResponse) {
            AcApiResponse<AcAccountToken> response = acApiResponse;
            kotlin.jvm.internal.j.g(response, "response");
            Chain chain = this.f3032a;
            w wVar = this.f3033b;
            Context context = wVar.d;
            AcTraceHelper acTraceHelper = AcTraceHelper.INSTANCE;
            String str = wVar.c;
            AcAccountConfig acAccountConfig = this.c;
            String appKey = acAccountConfig != null ? acAccountConfig.getAppKey() : null;
            if (appKey == null) {
                appKey = "";
            }
            chain.add(context, acTraceHelper.mapOfBizResponse(str, appKey, response.getCode(), response.getMsg()), System.currentTimeMillis(), System.currentTimeMillis(), AcTraceConstant.METHOD_ID_INNER_LOGIN_RESPONSE, AcTraceConstant.EVENT_END, null, acTraceHelper.mapOfAccountToken(response.getData()).toString(), Boolean.valueOf(response.isSuccess()));
            Context context2 = this.f3033b.d;
            t tVarA = t.a(context2);
            kotlin.jvm.internal.j.f(tVarA, "getInstance(mContext)");
            AcChainManager.closeChain(context2, tVarA, this.d, !response.isSuccess());
            this.f3034e.call(response);
        }
    }

    public static final class g extends Lambda implements sf.a {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final q mo43invoke() {
            return new q();
        }
    }

    public static final class h extends Lambda implements sf.a {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final c0 mo43invoke() {
            return new c0();
        }
    }

    public static final class i extends Lambda implements sf.b {
        public final /* synthetic */ AcAccountConfig $config;
        public final /* synthetic */ Context $context;
        public final /* synthetic */ boolean $isRefreshOldToken;
        public final /* synthetic */ String $traceId;

        public static final class a extends Lambda implements sf.b {
            public final /* synthetic */ AcCallback<Object> $innerCallback;
            public final /* synthetic */ String $traceId;
            public final /* synthetic */ w this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(w wVar, String str, AcCallback<Object> acCallback) {
                super(1);
                this.this$0 = wVar;
                this.$traceId = str;
                this.$innerCallback = acCallback;
            }

            @Override // sf.b
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AcApiResponse<AuthResponse>) obj);
                return kotlin.n.f10928a;
            }

            public final void invoke(AcApiResponse<AuthResponse> res) {
                kotlin.jvm.internal.j.g(res, "res");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("refreshToken response ");
                sb2.append(res.getCode());
                sb2.append(", appId: ");
                sb2.append(this.this$0.c);
                sb2.append(", traceId: ");
                com.accountservice.e.a(sb2, this.$traceId, "AcInnerAccountClient");
                this.$innerCallback.call(this.this$0.a(res));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context, AcAccountConfig acAccountConfig, String str, boolean z10) {
            super(1);
            this.$context = context;
            this.$config = acAccountConfig;
            this.$traceId = str;
            this.$isRefreshOldToken = z10;
        }

        @Override // sf.b
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AcCallback<Object>) obj);
            return kotlin.n.f10928a;
        }

        public final void invoke(AcCallback<Object> innerCallback) {
            kotlin.jvm.internal.j.g(innerCallback, "innerCallback");
            c0 c0Var = (c0) w.this.f3027g.getValue();
            Context context = this.$context;
            AcAccountConfig acAccountConfig = this.$config;
            String appId = acAccountConfig != null ? acAccountConfig.getAppId() : null;
            String str = appId == null ? "" : appId;
            AcAccountConfig acAccountConfig2 = this.$config;
            String appKey = acAccountConfig2 != null ? acAccountConfig2.getAppKey() : null;
            String str2 = appKey == null ? "" : appKey;
            String traceId = this.$traceId;
            boolean z10 = this.$isRefreshOldToken;
            a aVar = new a(w.this, traceId, innerCallback);
            c0Var.getClass();
            kotlin.jvm.internal.j.g(context, "context");
            kotlin.jvm.internal.j.g(traceId, "traceId");
            AuthResponse authResponse = (AuthResponse) AcRequestHelper.a(context, FileConstants.AUTH_SP_NAME, str, AuthResponse.class, false, 16);
            if (authResponse == null) {
                AcLogUtil.e("AcRefreshTokenApi", "request error: auth token is null, traceId: ".concat(traceId));
                ResponseEnum responseEnum = ResponseEnum.ERROR_NOT_AUTH;
                aVar.invoke((Object) new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
                return;
            }
            p pVarA = c0.f2983b;
            if (pVarA == null) {
                pVarA = new p.a(context, "refreshApiControl").a("STRATEGY_SUCCESS").a("STRATEGY_ERROR").a();
                c0.f2983b = pVarA;
                kotlin.jvm.internal.j.f(pVarA, "Builder(context, REFRESH… = this\n                }");
            }
            p pVar = pVarA;
            String strA = pVar.a(str.concat("_refresh_token_api"));
            if (strA == null) {
                c0Var.a(context, authResponse, str, str2, traceId, new d0(traceId, context, str, pVar, aVar));
                if (z10) {
                    x.f3039f.a(context).refreshToken(new e0());
                    return;
                }
                return;
            }
            AcLogUtil.e("AcRefreshTokenApi", "request freq, interrupted by " + strA + " , traceId: " + traceId);
            if (strA.equals("STRATEGY_SUCCESS")) {
                aVar.invoke((Object) new AcApiResponse(ResponseEnum.SUCCESS.getCode(), "request frequently", authResponse));
            } else {
                ResponseEnum responseEnum2 = ResponseEnum.REFRESH_FREQUENTLY_ERROR;
                aVar.invoke((Object) new AcApiResponse(responseEnum2.getCode(), responseEnum2.getRemark(), null, 4, null));
            }
        }
    }

    public static final class j implements AcCallback<AcApiResponse<AcAccountToken>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Chain f3035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f3036b;
        public final /* synthetic */ w c;
        public final /* synthetic */ AcAccountConfig d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f3037e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ AcCallback<AcApiResponse<AcAccountToken>> f3038f;

        public j(Chain chain, Context context, w wVar, AcAccountConfig acAccountConfig, String str, AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
            this.f3035a = chain;
            this.f3036b = context;
            this.c = wVar;
            this.d = acAccountConfig;
            this.f3037e = str;
            this.f3038f = acCallback;
        }

        @Override // com.platform.usercenter.account.ams.apis.AcCallback
        public void call(AcApiResponse<AcAccountToken> acApiResponse) {
            AcApiResponse<AcAccountToken> response = acApiResponse;
            kotlin.jvm.internal.j.g(response, "response");
            Chain chain = this.f3035a;
            Context context = this.f3036b;
            AcTraceHelper acTraceHelper = AcTraceHelper.INSTANCE;
            String str = this.c.c;
            AcAccountConfig acAccountConfig = this.d;
            String appKey = acAccountConfig != null ? acAccountConfig.getAppKey() : null;
            if (appKey == null) {
                appKey = "";
            }
            chain.add(context, acTraceHelper.mapOfBizResponse(str, appKey, response.getCode(), response.getMsg()), System.currentTimeMillis(), System.currentTimeMillis(), AcTraceConstant.METHOD_ID_REFRESH_TOKEN_RESPONSE, AcTraceConstant.EVENT_END, null, acTraceHelper.mapOfAccountToken(response.getData()).toString(), Boolean.valueOf(response.isSuccess()));
            Context context2 = this.c.d;
            t tVarA = t.a(context2);
            kotlin.jvm.internal.j.f(tVarA, "getInstance(mContext)");
            AcChainManager.closeChain(context2, tVarA, this.f3037e, !response.isSuccess());
            this.f3038f.call(response);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(String appId, Context mContext) {
        super(mContext);
        kotlin.jvm.internal.j.g(appId, "appId");
        kotlin.jvm.internal.j.g(mContext, "mContext");
        this.c = appId;
        this.d = mContext;
        AcAccountScheduler acAccountScheduler = new AcAccountScheduler("AcInnerAccountClient", appId);
        AcAccountConfig config = AcAccountManager.getConfig(appId);
        acAccountScheduler.setTimeout(config != null ? config.getTimeout() : AcAccountConfig.DEFAULT_REQ_TIMEOUT);
        this.f3025e = acAccountScheduler;
        this.f3026f = LazyKt.lazy(a.INSTANCE);
        this.f3027g = LazyKt.lazy(h.INSTANCE);
        this.f3028h = LazyKt.lazy(g.INSTANCE);
    }

    public final com.accountservice.f a() {
        return (com.accountservice.f) this.f3026f.getValue();
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void getAccountInfo(AcCallback<AcApiResponse<AcAccountInfo>> callback) {
        kotlin.jvm.internal.j.g(callback, "callback");
        Context context = this.d;
        t tVarA = t.a(context);
        kotlin.jvm.internal.j.f(tVarA, "getInstance(mContext)");
        AcChainManager.checkUpload(context, tVarA);
        String strCreateTraceId = AcTraceHelper.createTraceId();
        this.f3025e.executeAsync(RequestKeys.REQUEST_ACCOUNT_INFO, strCreateTraceId, callback, new b(strCreateTraceId));
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public AcApiResponse<AcAccountToken> getAccountToken() {
        AcThreadPoolUtils.Companion companion = AcThreadPoolUtils.INSTANCE;
        if (companion.isMainThread()) {
            AcLogUtil.e("AcInnerAccountClient", "getAccountToken error: main thread");
            ResponseEnum responseEnum = ResponseEnum.GET_TOKEN_IN_MAIN_ERROR;
            return new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null);
        }
        AcApiResponse<AcAccountToken> acApiResponse = (AcApiResponse) companion.runInBlock(this.f3025e.getTimeout(), new c());
        if (acApiResponse == null) {
            ResponseEnum responseEnum2 = ResponseEnum.ERROR_UNKNOWN_INNER_ERROR;
            acApiResponse = new AcApiResponse<>(responseEnum2.getCode(), responseEnum2.getRemark(), null, 4, null);
        }
        StringBuilder sbA = com.accountservice.g.a("getAccountToken response on thread: ");
        sbA.append(Thread.currentThread().getId());
        sbA.append(", code: ");
        sbA.append(acApiResponse.getCode());
        sbA.append(", appId: ");
        com.accountservice.e.a(sbA, this.c, "AcInnerAccountClient");
        Context context = this.d;
        t tVarA = t.a(context);
        kotlin.jvm.internal.j.f(tVarA, "getInstance(mContext)");
        AcChainManager.checkUpload(context, tVarA);
        return acApiResponse;
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void getAccountTokenAsync(AcCallback<AcApiResponse<AcAccountToken>> callback) {
        Long accessTokenRfAdv;
        Long accessTokenExp;
        Long refreshTokenRfAdv;
        Long refreshTokenExp;
        kotlin.jvm.internal.j.g(callback, "callback");
        int iB = com.accountservice.a.b(this.d);
        AcApiResponse<AuthResponse> acApiResponseA = a().a(this.d, this.c);
        StringBuilder sbA = com.accountservice.g.a("getAccountTokenAsync cache ");
        sbA.append(AcJsonUtils.toJson(acApiResponseA));
        sbA.append(", appId: ");
        sbA.append(this.c);
        AcLogUtil.s("AcInnerAccountClient", sbA.toString());
        AcLogUtil.i("AcInnerAccountClient", "loginStatus " + iB + ", has cache? " + acApiResponseA.isSuccess());
        d dVar = new d(callback);
        if (iB == 1 && !acApiResponseA.isSuccess()) {
            AcLogUtil.i("AcInnerAccountClient", "getAccountTokenAsync to login");
            login(this.d, false, dVar);
            return;
        }
        if (iB == 2 && acApiResponseA.isSuccess() && acApiResponseA.getData() != null) {
            AcLogUtil.i("AcInnerAccountClient", "getAccountTokenAsync， ac logout, clear");
            AcRequestHelper.a(this.d);
            ResponseEnum responseEnum = ResponseEnum.ERROR_NOT_AUTH;
            callback.call(new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
            return;
        }
        if (!acApiResponseA.isSuccess() || acApiResponseA.getData() == null) {
            AcLogUtil.i("AcInnerAccountClient", "getAccountTokenAsync no cache");
            ResponseEnum responseEnum2 = ResponseEnum.ERROR_NOT_AUTH;
            callback.call(new AcApiResponse<>(responseEnum2.getCode(), responseEnum2.getRemark(), null, 4, null));
            return;
        }
        if (com.accountservice.a.c(this.d)) {
            AcLogUtil.i("AcInnerAccountClient", "getAccountToken but account changed, clear authCache and login");
            AcRequestHelper.a(this.d);
            login(this.d, false, dVar);
            return;
        }
        AuthResponse data = acApiResponseA.getData();
        long jLongValue = (data == null || (refreshTokenExp = data.getRefreshTokenExp()) == null) ? 0L : refreshTokenExp.longValue();
        long jLongValue2 = ((data == null || (refreshTokenRfAdv = data.getRefreshTokenRfAdv()) == null) ? 0L : refreshTokenRfAdv.longValue()) * 1000;
        long jLongValue3 = (data == null || (accessTokenExp = data.getAccessTokenExp()) == null) ? 0L : accessTokenExp.longValue();
        long j2 = jLongValue - jLongValue2;
        long jLongValue4 = jLongValue3 - (((data == null || (accessTokenRfAdv = data.getAccessTokenRfAdv()) == null) ? 0L : accessTokenRfAdv.longValue()) * 1000);
        if (j2 < 0 || jLongValue4 < 0) {
            AcLogUtil.i("AcInnerAccountClient", "getAccountTokenAsync expTime is null, return");
            callback.call(a(acApiResponseA));
            return;
        }
        if (jLongValue == 0 && jLongValue3 == 0) {
            AcLogUtil.i("AcInnerAccountClient", "getAccountTokenAsync refreshTokenExp=0 ,  to refresh");
            a(this.d, false, dVar);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sbK = dc.a.k("now ", jCurrentTimeMillis, ", refreshTokenGap ");
        sbK.append(j2);
        sbK.append(", accessTokenGap ");
        sbK.append(jLongValue4);
        AcLogUtil.d("AcInnerAccountClient", sbK.toString());
        if (jCurrentTimeMillis >= j2) {
            AcLogUtil.i("AcInnerAccountClient", "getAccountTokenAsync rf exp, to login");
            login(this.d, false, dVar);
        } else if (jCurrentTimeMillis >= jLongValue4) {
            AcLogUtil.i("AcInnerAccountClient", "getAccountTokenAsync ac exp, to refresh");
            a(this.d, false, dVar);
        } else {
            AcLogUtil.i("AcInnerAccountClient", "getAccountTokenAsync callback finish");
            callback.call(a(acApiResponseA));
        }
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public AcApiResponse<String> getId() {
        AcApiResponse<String> acApiResponse;
        q qVar = (q) this.f3028h.getValue();
        Context context = this.d;
        String appId = this.c;
        qVar.getClass();
        kotlin.jvm.internal.j.g(context, "context");
        kotlin.jvm.internal.j.g(appId, "appId");
        AuthResponse authResponse = (AuthResponse) AcRequestHelper.a(context, FileConstants.AUTH_SP_NAME, appId, AuthResponse.class, false, 16);
        if (authResponse != null) {
            String id2 = authResponse.getId();
            if ((id2 == null || id2.length() == 0) && AcRequestHelper.a(authResponse)) {
                AcRequestHelper.a(context, authResponse, appId);
            }
            String id3 = authResponse.getId();
            if (id3 == null || id3.length() == 0) {
                AcLogUtil.e("AcGetProfileApi", "parse token to id error. id is null!");
                ResponseEnum responseEnum = ResponseEnum.PARSE_ID_ERROR;
                acApiResponse = new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null);
            } else {
                acApiResponse = new AcApiResponse<>(ResponseEnum.SUCCESS.getCode(), null, authResponse.getId(), 2, null);
            }
        } else {
            AcLogUtil.e("AcGetProfileApi", "Can't get id for it didn't auth login");
            ResponseEnum responseEnum2 = ResponseEnum.ERROR_NOT_AUTH;
            acApiResponse = new AcApiResponse<>(responseEnum2.getCode(), responseEnum2.getRemark(), null, 4, null);
        }
        StringBuilder sbA = com.accountservice.g.a("getId response on ");
        sbA.append(Thread.currentThread().getId());
        sbA.append(", code: ");
        sbA.append(acApiResponse.getCode());
        sbA.append(", appId: ");
        com.accountservice.e.a(sbA, this.c, "AcInnerAccountClient");
        return acApiResponse;
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public boolean isTokenExist() {
        if (com.accountservice.a.b(this.d) == 2) {
            AcLogUtil.i("AcInnerAccountClient", "isTokenExist， ac logout, clear");
            AcRequestHelper.a(this.d);
            return false;
        }
        if (com.accountservice.a.c(this.d)) {
            AcLogUtil.i("AcInnerAccountClient", "isTokenExist， ac changed, clear");
            AcRequestHelper.a(this.d);
            return false;
        }
        boolean z10 = a().a(this.d, this.c).getData() != null;
        AcLogUtil.i("AcInnerAccountClient", "isTokenExist " + z10);
        return z10;
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void login(Context context, boolean z10, AcCallback<AcApiResponse<AcAccountToken>> callback) {
        kotlin.jvm.internal.j.g(context, "context");
        kotlin.jvm.internal.j.g(callback, "callback");
        AcLogUtil.i("AcInnerAccountClient", "common login");
        loginWithParam(context, z10, null, callback);
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void loginWithParam(Context context, boolean z10, AcLoginParam acLoginParam, AcCallback<AcApiResponse<AcAccountToken>> callback) {
        kotlin.jvm.internal.j.g(context, "context");
        kotlin.jvm.internal.j.g(callback, "callback");
        AcLogUtil.i("AcInnerAccountClient", "loginWithParam request == " + acLoginParam);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strCreateTraceId = AcTraceHelper.createTraceId();
        AcAccountConfig config = AcAccountManager.getConfig(this.c);
        Chain chainCreateChain$default = AcChainManager.createChain$default(strCreateTraceId, this.c, null, 4, null);
        f fVar = new f(chainCreateChain$default, this, config, strCreateTraceId, callback);
        Context context2 = this.d;
        AcTraceHelper acTraceHelper = AcTraceHelper.INSTANCE;
        String str = this.c;
        String appKey = config != null ? config.getAppKey() : null;
        if (appKey == null) {
            appKey = "";
        }
        chainCreateChain$default.add(context2, acTraceHelper.mapOfBizRequest(str, appKey), jCurrentTimeMillis, System.currentTimeMillis(), AcTraceConstant.METHOD_ID_INNER_LOGIN_REQUEST, AcTraceConstant.EVENT_START, kotlin.collections.x.p0(new Pair("isShowPage", String.valueOf(z10))).toString(), null, (256 & 256) != 0 ? null : null);
        StringBuilder sbA = com.accountservice.g.a("REQUEST_AUTH_SIGN_IN_");
        sbA.append(context instanceof Activity ? "1" : "0");
        this.f3025e.executeAsync(sbA.toString(), strCreateTraceId, fVar, new e(context, this, strCreateTraceId, config, z10, acLoginParam));
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void refreshToken(AcCallback<AcApiResponse<AcAccountToken>> callback) {
        kotlin.jvm.internal.j.g(callback, "callback");
        a(this.d, true, callback);
    }

    public final void a(Context context, boolean z10, AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        String strCreateTraceId = AcTraceHelper.createTraceId();
        AcAccountConfig config = AcAccountManager.getConfig(this.c);
        Chain chainCreateChain$default = AcChainManager.createChain$default(strCreateTraceId, this.c, null, 4, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        j jVar = new j(chainCreateChain$default, context, this, config, strCreateTraceId, acCallback);
        AcTraceHelper acTraceHelper = AcTraceHelper.INSTANCE;
        String str = this.c;
        String appKey = config != null ? config.getAppKey() : null;
        if (appKey == null) {
            appKey = "";
        }
        chainCreateChain$default.add(context, acTraceHelper.mapOfBizRequest(str, appKey), jCurrentTimeMillis, System.currentTimeMillis(), AcTraceConstant.METHOD_ID_REFRESH_TOKEN_REQUEST, AcTraceConstant.EVENT_START, null, null, (256 & 256) != 0 ? null : null);
        this.f3025e.executeAsync(RequestKeys.REQUEST_REFRESH_TOKEN, strCreateTraceId, jVar, new i(context, config, strCreateTraceId, z10));
    }

    public final AcApiResponse<AcAccountToken> a(AcApiResponse<AuthResponse> acApiResponse) {
        if (acApiResponse.isSuccess()) {
            int code = acApiResponse.getCode();
            AuthResponse data = acApiResponse.getData();
            kotlin.jvm.internal.j.d(data);
            String accessToken = data.getAccessToken();
            AuthResponse data2 = acApiResponse.getData();
            kotlin.jvm.internal.j.d(data2);
            String deviceId = data2.getDeviceId();
            AuthResponse data3 = acApiResponse.getData();
            kotlin.jvm.internal.j.d(data3);
            String id2 = data3.getId();
            if (id2 == null) {
                id2 = "";
            }
            String str = id2;
            AuthResponse data4 = acApiResponse.getData();
            kotlin.jvm.internal.j.d(data4);
            String brand = data4.getBrand();
            AuthResponse data5 = acApiResponse.getData();
            kotlin.jvm.internal.j.d(data5);
            String country = data5.getCountry();
            AuthResponse data6 = acApiResponse.getData();
            kotlin.jvm.internal.j.d(data6);
            return new AcApiResponse<>(code, null, new AcAccountToken(accessToken, deviceId, str, brand, country, data6.getIdc()), 2, null);
        }
        return new AcApiResponse<>(acApiResponse.getCode(), acApiResponse.getMsg(), null, 4, null);
    }
}
