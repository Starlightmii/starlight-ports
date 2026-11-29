package com.heytap.usercenter.accountsdk;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.emoji2.text.k;
import androidx.lifecycle.m0;
import com.heytap.msp.v2.result.BaseAppError;
import com.heytap.service.accountsdk.AccountService;
import com.heytap.service.accountsdk.IStatistics;
import com.heytap.usercenter.accountsdk.helper.AccountHelper;
import com.heytap.usercenter.accountsdk.helper.AccountPrefUtils;
import com.heytap.usercenter.accountsdk.helper.Constants;
import com.heytap.usercenter.accountsdk.http.AccountNameTask;
import com.heytap.usercenter.accountsdk.http.IAsyncTaskExecutor;
import com.heytap.usercenter.accountsdk.model.AccountEntity;
import com.heytap.usercenter.accountsdk.model.BasicUserInfo;
import com.heytap.usercenter.accountsdk.model.IpcAccountEntity;
import com.heytap.usercenter.accountsdk.model.SignInAccount;
import com.heytap.usercenter.accountsdk.utils.StatusCodeUtil;
import com.nearme.aidl.UserEntity;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.basic.core.mvvm.Resource;
import com.platform.usercenter.basic.provider.UCCommonXor8Provider;
import com.platform.usercenter.tools.ApkInfoHelper;
import com.platform.usercenter.tools.algorithm.MD5Util;
import com.platform.usercenter.tools.env.IEnvConstant;
import com.platform.usercenter.tools.log.UCLogUtil;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class AccountAgentWrapper implements AccountAgentInterface {
    private static final String TAG = "AccountAgentWrapper ";
    private Handler mLocalReqHandlerRef;
    private int mVersionCode = -1;

    public class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Handler f7146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f7147b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Looper looper, Handler handler, int i9) {
            super(looper);
            this.f7146a = handler;
            this.f7147b = i9;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f7146a == null) {
                return;
            }
            Message messageObtain = Message.obtain((Handler) null, this.f7147b);
            messageObtain.obj = message.obj;
            this.f7146a.sendMessage(messageObtain);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f7148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ IAsyncTaskExecutor f7149b;
        final /* synthetic */ AccountNameTask.onReqAccountCallback c;
        final /* synthetic */ Context d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f7150e;

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ IpcAccountEntity f7152a;

            /* JADX INFO: renamed from: com.heytap.usercenter.accountsdk.AccountAgentWrapper$b$a$a, reason: collision with other inner class name */
            public class C0010a implements m0 {
                public C0010a() {
                }

                @Override // androidx.lifecycle.m0
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onChanged(Resource<BasicUserInfo> resource) {
                    a aVar = a.this;
                    b bVar = b.this;
                    AccountAgentWrapper.this.handleUserInfo(bVar.d, resource, aVar.f7152a, bVar.c);
                }
            }

            public a(IpcAccountEntity ipcAccountEntity) {
                this.f7152a = ipcAccountEntity;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f7152a == null) {
                    SignInAccount signInAccount = new SignInAccount();
                    signInAccount.isLogin = false;
                    signInAccount.resultCode = StatusCodeUtil.ERROR_CODE_NO_ACCOUNT_LOGIN;
                    signInAccount.resultMsg = StatusCodeUtil.matchResultMsg(StatusCodeUtil.ERROR_CODE_NO_ACCOUNT_LOGIN);
                    b.this.c.onReqFinish(signInAccount);
                    return;
                }
                if (!TextUtils.equals(AccountPrefUtils.getString(b.this.d, "invalid_token_md5_key"), MD5Util.md5Hex(this.f7152a.authToken))) {
                    com.accountbase.d.a().a(b.this.f7150e, this.f7152a).observeForever(new C0010a());
                    return;
                }
                UCLogUtil.e(AccountAgentWrapper.TAG, "authToken is invalid");
                SignInAccount signInAccount2 = new SignInAccount();
                signInAccount2.isLogin = true;
                signInAccount2.token = this.f7152a.authToken;
                signInAccount2.resultCode = StatusCodeUtil.ERROR_CODE_LOGIN_STATUS_INVALID;
                signInAccount2.resultMsg = StatusCodeUtil.matchResultMsg(StatusCodeUtil.ERROR_CODE_LOGIN_STATUS_INVALID);
                b.this.c.onReqFinish(signInAccount2);
            }
        }

        public b(String str, IAsyncTaskExecutor iAsyncTaskExecutor, AccountNameTask.onReqAccountCallback onreqaccountcallback, Context context, boolean z10) {
            this.f7148a = str;
            this.f7149b = iAsyncTaskExecutor;
            this.c = onreqaccountcallback;
            this.d = context;
            this.f7150e = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7149b.runOnMainThread(new a(com.heytap.usercenter.accountsdk.agent.a.a().ipcEntity(this.f7148a)));
        }
    }

    public class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f7155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f7156b;
        final /* synthetic */ AccountNameTask.onReqAccountCallback c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Looper looper, Context context, String str, AccountNameTask.onReqAccountCallback onreqaccountcallback) {
            super(looper);
            this.f7155a = context;
            this.f7156b = str;
            this.c = onreqaccountcallback;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            AccountAgentWrapper.this.handleLoginMessage(this.f7155a, message, this.f7156b, this.c);
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f7157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f7158b;
        final /* synthetic */ Handler c;

        public d(Context context, String str, Handler handler) {
            this.f7157a = context;
            this.f7158b = str;
            this.c = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AccountAgentWrapper.this.isLogin(this.f7157a, this.f7158b)) {
                AccountAgentWrapper.this.reqReSignin(this.f7157a, this.c, this.f7158b);
            } else {
                AccountAgentWrapper.this.realReqToken(this.f7157a, this.c, this.f7158b);
            }
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Handler f7159a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f7160b;
        final /* synthetic */ String c;

        public e(Handler handler, Context context, String str) {
            this.f7159a = handler;
            this.f7160b = context;
            this.c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AccountAgentWrapper.this.mLocalReqHandlerRef = this.f7159a;
                AccountHelper.startReqTokenActivity(this.f7160b, this.c, false, AccountAgentWrapper.this.isShowLoginPage());
            } catch (ActivityNotFoundException unused) {
                UCLogUtil.w("userCenterIpc", "AccountAgentWrapper reqToken isSingleUserVersion isNotLogged ActivityNotFoundException");
                AccountAgentWrapper.this.sendUserMessage(this.f7159a, new UserEntity(Constants.REQ_USERCENTER_NOT_EXIST, "usercenter is not exist!", "", ""));
            }
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f7161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ IAsyncTaskExecutor f7162b;
        final /* synthetic */ AccountNameTask.onReqAccountCallback c;
        final /* synthetic */ Context d;

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ IpcAccountEntity f7164a;

            /* JADX INFO: renamed from: com.heytap.usercenter.accountsdk.AccountAgentWrapper$f$a$a, reason: collision with other inner class name */
            public class C0011a implements m0 {
                public C0011a() {
                }

                @Override // androidx.lifecycle.m0
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onChanged(Resource<BasicUserInfo> resource) {
                    a aVar = a.this;
                    f fVar = f.this;
                    AccountAgentWrapper.this.handleUserInfo(fVar.d, resource, aVar.f7164a, fVar.c);
                }
            }

            public a(IpcAccountEntity ipcAccountEntity) {
                this.f7164a = ipcAccountEntity;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f7164a != null) {
                    com.accountbase.d.a().a(false, this.f7164a).observeForever(new C0011a());
                    return;
                }
                UCLogUtil.i("userCenterIpc", "AccountAgentWrapper IPC account is null");
                SignInAccount signInAccount = new SignInAccount();
                signInAccount.isLogin = false;
                signInAccount.resultCode = StatusCodeUtil.ERROR_CODE_IPC;
                signInAccount.resultMsg = StatusCodeUtil.matchResultMsg(StatusCodeUtil.ERROR_CODE_IPC);
                f.this.c.onReqFinish(signInAccount);
            }
        }

        public f(String str, IAsyncTaskExecutor iAsyncTaskExecutor, AccountNameTask.onReqAccountCallback onreqaccountcallback, Context context) {
            this.f7161a = str;
            this.f7162b = iAsyncTaskExecutor;
            this.c = onreqaccountcallback;
            this.d = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7162b.runOnMainThread(new a(com.heytap.usercenter.accountsdk.agent.a.a().ipcEntity(this.f7161a)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleLoginMessage(Context context, Message message, String str, AccountNameTask.onReqAccountCallback<SignInAccount> onreqaccountcallback) {
        if (onreqaccountcallback == null) {
            UCLogUtil.e("userCenterIpc", "AccountAgentWrapper please handleLoginMessage set callback");
            return;
        }
        UserEntity userEntity = (UserEntity) message.obj;
        if (userEntity != null && userEntity.getResult() == 30001001) {
            UCLogUtil.i("userCenterIpc", "AccountAgentWrapper handleLoginMessage success");
            IAsyncTaskExecutor asyncTaskExecutor = UCDispatcherManager.getInstance().getAsyncTaskExecutor();
            asyncTaskExecutor.runOnAsyncExecutor(new f(str, asyncTaskExecutor, onreqaccountcallback, context));
        } else {
            UCLogUtil.i("userCenterIpc", "AccountAgentWrapper handleLoginMessage failure");
            SignInAccount signInAccount = new SignInAccount();
            signInAccount.isLogin = false;
            signInAccount.resultCode = StatusCodeUtil.ERROR_CODE_ACCOUNT_LOGIN_FAIL;
            signInAccount.resultMsg = StatusCodeUtil.matchResultMsg(StatusCodeUtil.ERROR_CODE_ACCOUNT_LOGIN_FAIL);
            onreqaccountcallback.onReqFinish(signInAccount);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleUserInfo(Context context, Resource<BasicUserInfo> resource, IpcAccountEntity ipcAccountEntity, AccountNameTask.onReqAccountCallback<SignInAccount> onreqaccountcallback) {
        if (Resource.isLoading(resource.status)) {
            onreqaccountcallback.onReqStart();
            onreqaccountcallback.onReqLoading();
            return;
        }
        if (Resource.isSuccessed(resource.status) && resource.data != null) {
            SignInAccount signInAccount = new SignInAccount();
            Log.i(TAG, "handleUserInfo account userInfo = success");
            signInAccount.isLogin = true;
            signInAccount.resultCode = StatusCodeUtil.SUCCESS_CODE_REQ_NETWORK;
            signInAccount.resultMsg = StatusCodeUtil.matchResultMsg(StatusCodeUtil.SUCCESS_CODE_REQ_NETWORK);
            signInAccount.userInfo = resource.data;
            signInAccount.token = ipcAccountEntity.authToken;
            signInAccount.deviceId = ipcAccountEntity.deviceId;
            onreqaccountcallback.onReqFinish(signInAccount);
            return;
        }
        if (Resource.isError(resource.status)) {
            StringBuilder sb2 = new StringBuilder("AccountAgentWrapper handleUserInfo account isLogin = ");
            sb2.append(resource.data != null);
            sb2.append(" result = ");
            sb2.append(resource.code);
            sb2.append(resource.message);
            Log.i("userCenterIpc", sb2.toString());
            if (StatusCodeUtil.ERROR_CODE_LOGIN_STATUS_INVALID.equals("" + resource.code)) {
                UCLogUtil.e(TAG, "token invalid, cache authToken");
                AccountPrefUtils.setString(context, "invalid_token_md5_key", MD5Util.md5Hex(ipcAccountEntity.authToken));
            }
            if (resource.data == null) {
                SignInAccount signInAccount2 = new SignInAccount();
                signInAccount2.isLogin = false;
                signInAccount2.resultCode = StatusCodeUtil.ERROR_CODE_NO_NETWORT_CONNECT;
                signInAccount2.resultMsg = StatusCodeUtil.matchResultMsg(StatusCodeUtil.ERROR_CODE_NO_NETWORT_CONNECT);
                onreqaccountcallback.onReqFinish(signInAccount2);
                return;
            }
            SignInAccount signInAccount3 = new SignInAccount();
            signInAccount3.isLogin = true;
            signInAccount3.resultCode = StatusCodeUtil.SUCCESS_CODE_READ_CACHE;
            signInAccount3.resultMsg = StatusCodeUtil.matchResultMsg(StatusCodeUtil.SUCCESS_CODE_READ_CACHE);
            signInAccount3.userInfo = resource.data;
            signInAccount3.token = ipcAccountEntity.authToken;
            signInAccount3.deviceId = ipcAccountEntity.deviceId;
            onreqaccountcallback.onReqFinish(signInAccount3);
        }
    }

    private boolean isMultiAccountVersion(Context context) {
        return !isSingleUserVersion(context) && ApkInfoHelper.getVersionCode(context, UCCommonXor8Provider.getUCServicePackageName()) > 0 && getVersionCode(context) >= 230;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isShowLoginPage() {
        if (AccountAgentClient.get().getConfig() != null) {
            return AccountAgentClient.get().getConfig().mExtension.isShowAcPage();
        }
        return true;
    }

    private void jumpToUserCenter(Context context, String str) {
        try {
            context.startActivity(AccountHelper.getUserCenterIntent(context));
        } catch (ActivityNotFoundException e3) {
            UCLogUtil.e(TAG, e3.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reqReSignin$0(Context context, String str) {
        AccountHelper.startReqSignInActivity(context, str, isShowLoginPage());
    }

    @SuppressLint({"HandlerLeak"})
    private static Handler provideHandler(Handler handler, int i9) {
        return new a(Looper.getMainLooper(), handler, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void realReqToken(Context context, Handler handler, String str) {
        Handler handlerProvideHandler = provideHandler(handler, 40001000);
        if (!isSingleUserVersion(context)) {
            UCLogUtil.i("userCenterIpc", "AccountAgentWrapper reqToken isNotSingleUserVersion");
            this.mLocalReqHandlerRef = null;
            AccountService.initAgent();
            AccountService.reqToken(context, handlerProvideHandler, str);
            return;
        }
        IpcAccountEntity ipcAccountEntityIpcEntity = com.heytap.usercenter.accountsdk.agent.a.a().ipcEntity(str);
        StringBuilder sb2 = new StringBuilder("AccountAgentWrapper reqToken isSingleUserVersion true, ");
        sb2.append(ipcAccountEntityIpcEntity != null);
        UCLogUtil.i("userCenterIpc", sb2.toString());
        if (ipcAccountEntityIpcEntity == null) {
            handlerProvideHandler.post(new e(handlerProvideHandler, context, str));
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.obj = new UserEntity(30001001, BaseAppError.CODE_SUCCESS_INFO, ipcAccountEntityIpcEntity.accountName, ipcAccountEntityIpcEntity.authToken);
        handlerProvideHandler.sendMessage(messageObtain);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendUserMessage(Handler handler, UserEntity userEntity) {
        if (handler == null) {
            UCLogUtil.i("userCenterIpc", "AccountAgentWrapper sendUserMessage handler = null ");
            return;
        }
        UCLogUtil.i("userCenterIpc", "AccountAgentWrapper sendUserMessage success ");
        Message messageObtain = Message.obtain();
        messageObtain.obj = userEntity;
        handler.sendMessage(messageObtain);
        this.mLocalReqHandlerRef = null;
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public AccountEntity getAccountEntity(Context context, String str) {
        IpcAccountEntity ipcAccountEntityIpcEntity = com.heytap.usercenter.accountsdk.agent.a.a().ipcEntity(str);
        if (ipcAccountEntityIpcEntity == null) {
            return null;
        }
        AccountEntity accountEntity = new AccountEntity();
        accountEntity.authToken = ipcAccountEntityIpcEntity.authToken;
        accountEntity.accountName = ipcAccountEntityIpcEntity.accountName;
        accountEntity.ssoid = ipcAccountEntityIpcEntity.ssoid;
        accountEntity.deviceId = ipcAccountEntityIpcEntity.deviceId;
        accountEntity.avatar = ipcAccountEntityIpcEntity.avatar;
        return accountEntity;
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public String getAccountName(Context context, String str) {
        return null;
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public AccountResult getAccountResult(Context context, String str) {
        if (getVersionCode(context) < 331) {
            boolean zIsLogin = com.heytap.usercenter.accountsdk.agent.a.a().isLogin(str);
            AccountResult accountResult = new AccountResult();
            accountResult.setCanJump2Bind(false);
            if (zIsLogin) {
                accountResult.setOldUserName(getUserName(context, str));
                accountResult.setResultCode(Constants.REQ_NO_SUPPORT_ACCOUNTNAME);
                accountResult.setResultMsg("usercenter low version");
            } else {
                accountResult.setOldUserName(null);
                accountResult.setResultCode(30003042);
                accountResult.setResultMsg("usercenter has none account");
            }
            return accountResult;
        }
        IpcAccountEntity ipcAccountEntityIpcEntity = com.heytap.usercenter.accountsdk.agent.a.a().ipcEntity(str);
        AccountResult accountResult2 = new AccountResult();
        if (ipcAccountEntityIpcEntity != null) {
            accountResult2.setCanJump2Bind(true);
            accountResult2.setNeedBind(ipcAccountEntityIpcEntity.isNeed2Bind);
            accountResult2.setNameModified(ipcAccountEntityIpcEntity.isNameModified);
            accountResult2.setAccountName(ipcAccountEntityIpcEntity.showUserName);
            accountResult2.setOldUserName(ipcAccountEntityIpcEntity.accountName);
            accountResult2.setAvatar(ipcAccountEntityIpcEntity.avatar);
            accountResult2.setResultCode(30001001);
            accountResult2.setResultMsg(BaseAppError.CODE_SUCCESS_INFO);
        } else {
            accountResult2.setCanJump2Bind(false);
            accountResult2.setOldUserName(null);
            accountResult2.setResultCode(30003042);
            accountResult2.setResultMsg("usercenter has none account");
        }
        return accountResult2;
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    @SuppressLint({"StaticFieldLeak"})
    public void getSignInAccount(Context context, String str, AccountNameTask.onReqAccountCallback<SignInAccount> onreqaccountcallback) {
        boolean zIsForeground;
        if (onreqaccountcallback == null) {
            UCLogUtil.e("userCenterIpc", "AccountAgentWrapper please getSignInAccount set callback");
            return;
        }
        IAsyncTaskExecutor asyncTaskExecutor = UCDispatcherManager.getInstance().getAsyncTaskExecutor();
        if (AccountAgentClient.get().getConfig() != null) {
            zIsForeground = AccountAgentClient.get().getConfig().mExtension.isForeground();
        } else {
            Log.w("userCenterIpc", "do not AccountAgentClient.get().init, use default");
            zIsForeground = false;
        }
        boolean z10 = zIsForeground;
        UCLogUtil.e("userCenterIpc", "AccountAgentWrapper getSignInAccount is foreground " + z10 + ",pkgName=" + context.getPackageName() + ", getSignInAccount env:" + AccountSDKConfig.sEnv);
        asyncTaskExecutor.runOnAsyncExecutor(new b(str, asyncTaskExecutor, onreqaccountcallback, context, z10));
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public String getToken(Context context, String str) {
        IpcAccountEntity ipcAccountEntityIpcEntity = com.heytap.usercenter.accountsdk.agent.a.a().ipcEntity(str);
        if (ipcAccountEntityIpcEntity != null) {
            return ipcAccountEntityIpcEntity.authToken;
        }
        return null;
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public String getUserName(Context context, String str) {
        IpcAccountEntity ipcAccountEntityIpcEntity = com.heytap.usercenter.accountsdk.agent.a.a().ipcEntity(str);
        if (ipcAccountEntityIpcEntity != null) {
            return ipcAccountEntityIpcEntity.accountName;
        }
        return null;
    }

    public int getVersionCode(Context context) {
        if (this.mVersionCode < 0) {
            this.mVersionCode = AccountHelper.getUserCenterVersionCode(context);
        }
        return this.mVersionCode;
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public boolean hasUserCenterApp(Context context) {
        return getVersionCode(context) > 0;
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public void init(Context context, IStatistics iStatistics, IEnvConstant iEnvConstant) {
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public boolean isLogin(Context context, String str) {
        return com.heytap.usercenter.accountsdk.agent.a.a().isLogin(str);
    }

    public boolean isSingleUserVersion(Context context) {
        if (this.mVersionCode < 0) {
            this.mVersionCode = AccountHelper.getUserCenterVersionCode(context);
        }
        return this.mVersionCode >= 300;
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public boolean isSupportAccountCountry(Context context) {
        return !TextUtils.isEmpty(reqAccountCountry(context));
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public boolean isVersionUpV320(Context context) {
        if (this.mVersionCode < 0) {
            this.mVersionCode = AccountHelper.getUserCenterVersionCode(context);
        }
        return this.mVersionCode >= 320;
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public String reqAccountCountry(Context context) {
        IpcAccountEntity ipcAccountEntityIpcEntity = com.heytap.usercenter.accountsdk.agent.a.a().ipcEntity("");
        if (ipcAccountEntityIpcEntity != null) {
            return ipcAccountEntityIpcEntity.country;
        }
        return null;
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public void reqLogout(Context context, String str) {
        if (isSingleUserVersion(context)) {
            jumpToUserCenter(context, str);
        } else {
            AccountService.jumpToFuc(context, str);
        }
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public void reqReSignin(Context context, Handler handler, String str) {
        Handler handlerProvideHandler = provideHandler(handler, Constants.MSG_WHAT_UC_OPERATE_REFRESH);
        if (!isSingleUserVersion(context)) {
            UCLogUtil.i("userCenterIpc", "AccountAgentWrapper reqReSignin isNotSingleUserVersion");
            AccountService.reqReSignin(context, handlerProvideHandler, str);
            return;
        }
        UCLogUtil.i("userCenterIpc", "AccountAgentWrapper reqReSignin isSingleUserVersion");
        try {
            this.mLocalReqHandlerRef = handlerProvideHandler;
            handlerProvideHandler.post(new k(this, 6, context, str));
        } catch (ActivityNotFoundException unused) {
            UCLogUtil.w("userCenterIpc", "AccountAgentWrapper reqReSignin isSingleUserVersion ActivityNotFoundException");
            sendUserMessage(handlerProvideHandler, new UserEntity(Constants.REQ_USERCENTER_NOT_EXIST, "usercenter is not exist!", "", ""));
        }
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    @SuppressLint({"HandlerLeak"})
    public void reqSignInAccount(Context context, String str, AccountNameTask.onReqAccountCallback<SignInAccount> onreqaccountcallback) {
        if (onreqaccountcallback == null) {
            throw new RuntimeException("please reqSignInAccount set callback");
        }
        UCLogUtil.i(TAG, "reqSignInAccount start pkgName = " + context.getPackageName());
        onreqaccountcallback.onReqStart();
        onreqaccountcallback.onReqLoading();
        UCDispatcherManager.getInstance().getAsyncTaskExecutor().runOnAsyncExecutor(new d(context, str, new c(Looper.getMainLooper(), context, str, onreqaccountcallback)));
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public void reqToken(Context context, Handler handler, String str) {
        if (handler == null) {
            throw new RuntimeException("reqToken method please set handler");
        }
        realReqToken(context, handler, str);
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public void sendSingleReqMessage(UserEntity userEntity) {
        UCLogUtil.i("userCenterIpc", "AccountAgentWrapper sendSingleReqMessage");
        Handler handler = this.mLocalReqHandlerRef;
        if (handler != null) {
            sendUserMessage(handler, userEntity);
        }
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public void startAccountSettingActivity(Context context, String str) {
        if (isSingleUserVersion(context)) {
            jumpToUserCenter(context, str);
        } else {
            AccountService.jumpToFuc(context, "");
        }
    }
}
