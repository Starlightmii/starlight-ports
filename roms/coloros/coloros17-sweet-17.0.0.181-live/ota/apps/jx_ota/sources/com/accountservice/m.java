package com.accountservice;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.heytap.usercenter.accountsdk.AccountAgent;
import com.heytap.usercenter.accountsdk.AccountAgentInterface;
import com.platform.usercenter.account.ams.AcAccountConfig;
import com.platform.usercenter.account.ams.AcAccountManager;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcAccountToken;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.bean.AcLoginParam;
import com.platform.usercenter.account.ams.clients.IAcAccountClient;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.common.constants.AcConstants;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcMD5Util;
import com.platform.usercenter.tools.os.UCRuntimeEnvironment;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes.dex */
public final class m implements IAcAccountClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f3008b;
    public final Lazy c;
    public final Lazy d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AccountAgentInterface f3009e;

    public static final class a extends Lambda implements sf.c {
        public final /* synthetic */ AcCallback<AcApiResponse<AcAccountInfo>> $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AcCallback<AcApiResponse<AcAccountInfo>> acCallback) {
            super(2);
            this.$callback = acCallback;
        }

        @Override // sf.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke(((Number) obj).intValue(), (String) obj2);
            return kotlin.n.f10928a;
        }

        public final void invoke(int i9, String msg) {
            kotlin.jvm.internal.j.g(msg, "msg");
            this.$callback.call(new AcApiResponse<>(i9, msg, null, 4, null));
        }
    }

    public static final class b extends Lambda implements sf.b {
        public final /* synthetic */ AcCallback<AcApiResponse<AcAccountInfo>> $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AcCallback<AcApiResponse<AcAccountInfo>> acCallback) {
            super(1);
            this.$callback = acCallback;
        }

        @Override // sf.b
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((IAcAccountClient) obj);
            return kotlin.n.f10928a;
        }

        public final void invoke(IAcAccountClient client) {
            kotlin.jvm.internal.j.g(client, "client");
            client.getAccountInfo(this.$callback);
        }
    }

    public static final class c extends Lambda implements sf.c {
        public final /* synthetic */ Ref$ObjectRef<AcApiResponse<AcAccountToken>> $response;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref$ObjectRef<AcApiResponse<AcAccountToken>> ref$ObjectRef) {
            super(2);
            this.$response = ref$ObjectRef;
        }

        @Override // sf.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke(((Number) obj).intValue(), (String) obj2);
            return kotlin.n.f10928a;
        }

        /* JADX WARN: Type inference failed for: r6v0, types: [T, com.platform.usercenter.account.ams.apis.beans.AcApiResponse] */
        public final void invoke(int i9, String msg) {
            kotlin.jvm.internal.j.g(msg, "msg");
            this.$response.element = new AcApiResponse(i9, msg, null, 4, null);
        }
    }

    public static final class d extends Lambda implements sf.b {
        public final /* synthetic */ Ref$ObjectRef<AcApiResponse<AcAccountToken>> $response;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Ref$ObjectRef<AcApiResponse<AcAccountToken>> ref$ObjectRef) {
            super(1);
            this.$response = ref$ObjectRef;
        }

        @Override // sf.b
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((IAcAccountClient) obj);
            return kotlin.n.f10928a;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [T, com.platform.usercenter.account.ams.apis.beans.AcApiResponse, java.lang.Object] */
        public final void invoke(IAcAccountClient client) {
            kotlin.jvm.internal.j.g(client, "client");
            Ref$ObjectRef<AcApiResponse<AcAccountToken>> ref$ObjectRef = this.$response;
            ?? accountToken = client.getAccountToken();
            kotlin.jvm.internal.j.f(accountToken, "client.getAccountToken()");
            ref$ObjectRef.element = accountToken;
        }
    }

    public static final class e extends Lambda implements sf.c {
        public final /* synthetic */ AcCallback<AcApiResponse<AcAccountToken>> $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
            super(2);
            this.$callback = acCallback;
        }

        @Override // sf.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke(((Number) obj).intValue(), (String) obj2);
            return kotlin.n.f10928a;
        }

        public final void invoke(int i9, String msg) {
            kotlin.jvm.internal.j.g(msg, "msg");
            this.$callback.call(new AcApiResponse<>(i9, msg, null, 4, null));
        }
    }

    public static final class f extends Lambda implements sf.b {
        public final /* synthetic */ AcCallback<AcApiResponse<AcAccountToken>> $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
            super(1);
            this.$callback = acCallback;
        }

        @Override // sf.b
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((IAcAccountClient) obj);
            return kotlin.n.f10928a;
        }

        public final void invoke(IAcAccountClient client) {
            kotlin.jvm.internal.j.g(client, "client");
            client.getAccountTokenAsync(this.$callback);
        }
    }

    public static final class g extends Lambda implements sf.c {
        public final /* synthetic */ AcCallback<AcApiResponse<AcAccountToken>> $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
            super(2);
            this.$callback = acCallback;
        }

        @Override // sf.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke(((Number) obj).intValue(), (String) obj2);
            return kotlin.n.f10928a;
        }

        public final void invoke(int i9, String msg) {
            kotlin.jvm.internal.j.g(msg, "msg");
            this.$callback.call(new AcApiResponse<>(i9, msg, null, 4, null));
        }
    }

    public static final class h extends Lambda implements sf.b {
        public final /* synthetic */ AcCallback<AcApiResponse<AcAccountToken>> $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
            super(1);
            this.$callback = acCallback;
        }

        @Override // sf.b
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((IAcAccountClient) obj);
            return kotlin.n.f10928a;
        }

        public final void invoke(IAcAccountClient client) {
            kotlin.jvm.internal.j.g(client, "client");
            client.getH5Token(this.$callback);
        }
    }

    public static final class i extends Lambda implements sf.c {
        public final /* synthetic */ Ref$ObjectRef<AcApiResponse<String>> $response;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Ref$ObjectRef<AcApiResponse<String>> ref$ObjectRef) {
            super(2);
            this.$response = ref$ObjectRef;
        }

        @Override // sf.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke(((Number) obj).intValue(), (String) obj2);
            return kotlin.n.f10928a;
        }

        /* JADX WARN: Type inference failed for: r6v0, types: [T, com.platform.usercenter.account.ams.apis.beans.AcApiResponse] */
        public final void invoke(int i9, String msg) {
            kotlin.jvm.internal.j.g(msg, "msg");
            this.$response.element = new AcApiResponse(i9, msg, null, 4, null);
        }
    }

    public static final class j extends Lambda implements sf.b {
        public final /* synthetic */ Ref$ObjectRef<AcApiResponse<String>> $response;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Ref$ObjectRef<AcApiResponse<String>> ref$ObjectRef) {
            super(1);
            this.$response = ref$ObjectRef;
        }

        @Override // sf.b
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((IAcAccountClient) obj);
            return kotlin.n.f10928a;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [T, com.platform.usercenter.account.ams.apis.beans.AcApiResponse, java.lang.Object] */
        public final void invoke(IAcAccountClient client) {
            kotlin.jvm.internal.j.g(client, "client");
            Ref$ObjectRef<AcApiResponse<String>> ref$ObjectRef = this.$response;
            ?? id2 = client.getId();
            kotlin.jvm.internal.j.f(id2, "client.getId()");
            ref$ObjectRef.element = id2;
        }
    }

    public static final class k extends Lambda implements sf.c {
        public final /* synthetic */ AcCallback<AcApiResponse<AcAccountToken>> $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
            super(2);
            this.$callback = acCallback;
        }

        @Override // sf.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke(((Number) obj).intValue(), (String) obj2);
            return kotlin.n.f10928a;
        }

        public final void invoke(int i9, String msg) {
            kotlin.jvm.internal.j.g(msg, "msg");
            this.$callback.call(new AcApiResponse<>(i9, msg, null, 4, null));
        }
    }

    public static final class l extends Lambda implements sf.b {
        public final /* synthetic */ AcCallback<AcApiResponse<AcAccountToken>> $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
            super(1);
            this.$callback = acCallback;
        }

        @Override // sf.b
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((IAcAccountClient) obj);
            return kotlin.n.f10928a;
        }

        public final void invoke(IAcAccountClient client) {
            kotlin.jvm.internal.j.g(client, "client");
            client.getSdkToken(this.$callback);
        }
    }

    /* JADX INFO: renamed from: com.accountservice.m$m, reason: collision with other inner class name */
    public static final class C0005m extends Lambda implements sf.a {
        public static final C0005m INSTANCE = new C0005m();

        public C0005m() {
            super(0);
        }

        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final com.accountservice.s mo43invoke() {
            return new com.accountservice.s();
        }
    }

    public static final class n extends Lambda implements sf.a {
        public n() {
            super(0);
        }

        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final com.accountservice.w mo43invoke() {
            m mVar = m.this;
            return new com.accountservice.w(mVar.f3007a, mVar.f3008b);
        }
    }

    public static final class o extends Lambda implements sf.c {
        public final /* synthetic */ Ref$BooleanRef $res;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Ref$BooleanRef ref$BooleanRef) {
            super(2);
            this.$res = ref$BooleanRef;
        }

        @Override // sf.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke(((Number) obj).intValue(), (String) obj2);
            return kotlin.n.f10928a;
        }

        public final void invoke(int i9, String msg) {
            kotlin.jvm.internal.j.g(msg, "msg");
            this.$res.element = false;
        }
    }

    public static final class p extends Lambda implements sf.b {
        public final /* synthetic */ Ref$BooleanRef $res;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Ref$BooleanRef ref$BooleanRef) {
            super(1);
            this.$res = ref$BooleanRef;
        }

        @Override // sf.b
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((IAcAccountClient) obj);
            return kotlin.n.f10928a;
        }

        public final void invoke(IAcAccountClient client) {
            kotlin.jvm.internal.j.g(client, "client");
            this.$res.element = client.isTokenExist();
        }
    }

    public static final class q extends Lambda implements sf.c {
        public final /* synthetic */ AcCallback<AcApiResponse<AcAccountToken>> $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
            super(2);
            this.$callback = acCallback;
        }

        @Override // sf.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke(((Number) obj).intValue(), (String) obj2);
            return kotlin.n.f10928a;
        }

        public final void invoke(int i9, String msg) {
            kotlin.jvm.internal.j.g(msg, "msg");
            this.$callback.call(new AcApiResponse<>(i9, msg, null, 4, null));
        }
    }

    public static final class r extends Lambda implements sf.b {
        public final /* synthetic */ AcCallback<AcApiResponse<AcAccountToken>> $callback;
        public final /* synthetic */ Context $context;
        public final /* synthetic */ boolean $isShowPage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(Context context, boolean z10, AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
            super(1);
            this.$context = context;
            this.$isShowPage = z10;
            this.$callback = acCallback;
        }

        @Override // sf.b
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((IAcAccountClient) obj);
            return kotlin.n.f10928a;
        }

        public final void invoke(IAcAccountClient client) {
            kotlin.jvm.internal.j.g(client, "client");
            client.login(this.$context, this.$isShowPage, this.$callback);
        }
    }

    public static final class s extends Lambda implements sf.c {
        public final /* synthetic */ AcCallback<AcApiResponse<AcAccountToken>> $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
            super(2);
            this.$callback = acCallback;
        }

        @Override // sf.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke(((Number) obj).intValue(), (String) obj2);
            return kotlin.n.f10928a;
        }

        public final void invoke(int i9, String msg) {
            kotlin.jvm.internal.j.g(msg, "msg");
            this.$callback.call(new AcApiResponse<>(i9, msg, null, 4, null));
        }
    }

    public static final class t extends Lambda implements sf.b {
        public final /* synthetic */ AcCallback<AcApiResponse<AcAccountToken>> $callback;
        public final /* synthetic */ Context $context;
        public final /* synthetic */ boolean $isShowPage;
        public final /* synthetic */ AcLoginParam $request;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(Context context, boolean z10, AcLoginParam acLoginParam, AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
            super(1);
            this.$context = context;
            this.$isShowPage = z10;
            this.$request = acLoginParam;
            this.$callback = acCallback;
        }

        @Override // sf.b
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((IAcAccountClient) obj);
            return kotlin.n.f10928a;
        }

        public final void invoke(IAcAccountClient client) {
            kotlin.jvm.internal.j.g(client, "client");
            client.loginWithParam(this.$context, this.$isShowPage, this.$request, this.$callback);
        }
    }

    public static final class u extends Lambda implements sf.c {
        public final /* synthetic */ AcCallback<AcApiResponse<AcAccountToken>> $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
            super(2);
            this.$callback = acCallback;
        }

        @Override // sf.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke(((Number) obj).intValue(), (String) obj2);
            return kotlin.n.f10928a;
        }

        public final void invoke(int i9, String msg) {
            kotlin.jvm.internal.j.g(msg, "msg");
            this.$callback.call(new AcApiResponse<>(i9, msg, null, 4, null));
        }
    }

    public static final class v extends Lambda implements sf.b {
        public final /* synthetic */ AcCallback<AcApiResponse<AcAccountToken>> $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
            super(1);
            this.$callback = acCallback;
        }

        @Override // sf.b
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((IAcAccountClient) obj);
            return kotlin.n.f10928a;
        }

        public final void invoke(IAcAccountClient client) {
            kotlin.jvm.internal.j.g(client, "client");
            client.refreshToken(this.$callback);
        }
    }

    public static final class w extends Lambda implements sf.c {
        public static final w INSTANCE = new w();

        public w() {
            super(2);
        }

        public final void invoke(int i9, String str) {
            kotlin.jvm.internal.j.g(str, "<anonymous parameter 1>");
        }

        @Override // sf.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke(((Number) obj).intValue(), (String) obj2);
            return kotlin.n.f10928a;
        }
    }

    public static final class x extends Lambda implements sf.b {
        public final /* synthetic */ int $env;
        public final /* synthetic */ Boolean $isOpOverSea;
        public final /* synthetic */ Ref$BooleanRef $response;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(Ref$BooleanRef ref$BooleanRef, int i9, Boolean bool) {
            super(1);
            this.$response = ref$BooleanRef;
            this.$env = i9;
            this.$isOpOverSea = bool;
        }

        @Override // sf.b
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((IAcAccountClient) obj);
            return kotlin.n.f10928a;
        }

        public final void invoke(IAcAccountClient client) {
            kotlin.jvm.internal.j.g(client, "client");
            this.$response.element = client.switchEnv(this.$env, this.$isOpOverSea);
        }
    }

    public m(String appId, Context mContext) {
        kotlin.jvm.internal.j.g(appId, "appId");
        kotlin.jvm.internal.j.g(mContext, "mContext");
        this.f3007a = appId;
        this.f3008b = mContext;
        this.c = LazyKt.lazy(C0005m.INSTANCE);
        this.d = LazyKt.lazy(new n());
    }

    public final void a(sf.c cVar, sf.b bVar) {
        AccountAgentInterface accountAgentInterface;
        if (AcAccountManager.isGuest() || AccountAgent.isGuest(null)) {
            bVar.invoke((IAcAccountClient) this.c.getValue());
            return;
        }
        if (com.accountservice.k.f3002a.d(this.f3008b)) {
            bVar.invoke((IAcAccountClient) this.d.getValue());
            return;
        }
        if (this.f3009e == null) {
            String brand = Build.BRAND;
            try {
                kotlin.jvm.internal.j.f(brand, "brand");
                Locale locale = Locale.getDefault();
                kotlin.jvm.internal.j.f(locale, "getDefault()");
                String upperCase = brand.toUpperCase(locale);
                kotlin.jvm.internal.j.f(upperCase, "this as java.lang.String).toUpperCase(locale)");
                String strMd5Hex = AcMD5Util.md5Hex(upperCase);
                kotlin.jvm.internal.j.f(strMd5Hex, "md5Hex(brand.uppercase(Locale.getDefault()))");
                if (TextUtils.equals("5836b6c1f251363d1ebc8e1c2e1fb9b9", strMd5Hex)) {
                    com.accountservice.d dVar = com.accountservice.d.f2984a;
                    Context context = this.f3008b;
                    kotlin.jvm.internal.j.g(context, "context");
                    if (dVar.a(context, AcConstants.PACKAGE_NAME_OPS_ACCOUNT)) {
                        AcLogUtil.i("AcClientWrapper", "try to init opAgent");
                        AcAccountConfig config = AcAccountManager.getConfig(this.f3007a);
                        boolean zIsOpHeytap = config != null ? config.isOpHeytap() : false;
                        UCRuntimeEnvironment.init(this.f3008b);
                        AcLogUtil.i("AcClientWrapper", "initOpAgent，try to initial opAgent, isHt? " + zIsOpHeytap);
                        try {
                            if (UCRuntimeEnvironment.sIsExp || zIsOpHeytap) {
                                AcLogUtil.i("AcClientWrapper", "initOpAgent，try to init opAccount");
                                Object objNewInstance = Class.forName("com.heytap.OPAccountAgentWrapper").getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(!zIsOpHeytap));
                                kotlin.jvm.internal.j.e(objNewInstance, "null cannot be cast to non-null type com.heytap.usercenter.accountsdk.AccountAgentInterface");
                                accountAgentInterface = (AccountAgentInterface) objNewInstance;
                            } else {
                                AcLogUtil.i("AcClientWrapper", "initOpAgent，try to init opOwn");
                                Object objNewInstance2 = Class.forName("com.heytap.opsdk.OPOwnAccountAgentWrapper").newInstance();
                                kotlin.jvm.internal.j.e(objNewInstance2, "null cannot be cast to non-null type com.heytap.usercenter.accountsdk.AccountAgentInterface");
                                accountAgentInterface = (AccountAgentInterface) objNewInstance2;
                            }
                            this.f3009e = accountAgentInterface;
                            AccountAgent.register(this.f3008b, accountAgentInterface);
                        } catch (Throwable th) {
                            AcLogUtil.e("AcClientWrapper", "find opAgent error! " + th);
                            ResponseEnum responseEnum = ResponseEnum.ERROR_GET_OP_AGENT_ERROR;
                            cVar.invoke(Integer.valueOf(responseEnum.getCode()), responseEnum.getRemark());
                            return;
                        }
                    }
                }
            } catch (Throwable th2) {
                AcLogUtil.e("AcApkUtils", "isOpDevice failed " + th2);
            }
        }
        AcAccountConfig config2 = AcAccountManager.getConfig(this.f3007a);
        com.accountservice.x.a aVar = com.accountservice.x.f3039f;
        Context context2 = this.f3008b;
        long timeout = config2 != null ? config2.getTimeout() : AcAccountConfig.DEFAULT_REQ_TIMEOUT;
        kotlin.jvm.internal.j.g(context2, "context");
        aVar.a(context2).d.setTimeout(timeout);
        bVar.invoke(aVar.a(this.f3008b));
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void getAccountInfo(AcCallback<AcApiResponse<AcAccountInfo>> callback) {
        kotlin.jvm.internal.j.g(callback, "callback");
        a(new a(callback), new b(callback));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, com.platform.usercenter.account.ams.apis.beans.AcApiResponse] */
    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public AcApiResponse<AcAccountToken> getAccountToken() {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ResponseEnum responseEnum = ResponseEnum.ERROR_UNKNOWN_CLIENT_ERROR;
        ref$ObjectRef.element = new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null);
        a(new c(ref$ObjectRef), new d(ref$ObjectRef));
        return (AcApiResponse) ref$ObjectRef.element;
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void getAccountTokenAsync(AcCallback<AcApiResponse<AcAccountToken>> callback) {
        kotlin.jvm.internal.j.g(callback, "callback");
        a(new e(callback), new f(callback));
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void getH5Token(AcCallback<AcApiResponse<AcAccountToken>> callback) {
        kotlin.jvm.internal.j.g(callback, "callback");
        a(new g(callback), new h(callback));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, com.platform.usercenter.account.ams.apis.beans.AcApiResponse] */
    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public AcApiResponse<String> getId() {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ResponseEnum responseEnum = ResponseEnum.ERROR_UNKNOWN_CLIENT_ERROR;
        ref$ObjectRef.element = new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null);
        a(new i(ref$ObjectRef), new j(ref$ObjectRef));
        return (AcApiResponse) ref$ObjectRef.element;
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void getSdkToken(AcCallback<AcApiResponse<AcAccountToken>> callback) {
        kotlin.jvm.internal.j.g(callback, "callback");
        a(new k(callback), new l(callback));
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public boolean isTokenExist() {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        a(new o(ref$BooleanRef), new p(ref$BooleanRef));
        return ref$BooleanRef.element;
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void login(Context context, boolean z10, AcCallback<AcApiResponse<AcAccountToken>> callback) {
        kotlin.jvm.internal.j.g(context, "context");
        kotlin.jvm.internal.j.g(callback, "callback");
        a(new q(callback), new r(context, z10, callback));
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void loginWithParam(Context context, boolean z10, AcLoginParam acLoginParam, AcCallback<AcApiResponse<AcAccountToken>> callback) {
        kotlin.jvm.internal.j.g(context, "context");
        kotlin.jvm.internal.j.g(callback, "callback");
        a(new s(callback), new t(context, z10, acLoginParam, callback));
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void refreshToken(AcCallback<AcApiResponse<AcAccountToken>> callback) {
        kotlin.jvm.internal.j.g(callback, "callback");
        a(new u(callback), new v(callback));
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public boolean switchEnv(int i9, Boolean bool) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        a(w.INSTANCE, new x(ref$BooleanRef, i9, bool));
        return ref$BooleanRef.element;
    }
}
