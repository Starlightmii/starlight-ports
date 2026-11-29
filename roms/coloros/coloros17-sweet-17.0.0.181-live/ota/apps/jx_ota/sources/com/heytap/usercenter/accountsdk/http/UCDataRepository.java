package com.heytap.usercenter.accountsdk.http;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.usercenter.accountsdk.AccountAsyncTask;
import com.heytap.usercenter.accountsdk.helper.AccountPrefUtils;
import com.heytap.usercenter.accountsdk.model.AccountEntity;
import com.heytap.usercenter.accountsdk.model.BasicUserInfo;
import com.heytap.usercenter.accountsdk.model.SignInAccount;
import com.heytap.usercenter.accountsdk.utils.StatusCodeUtil;
import com.heytap.usercenter.helper.NoNetworkUtil;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;
import com.platform.usercenter.tools.algorithm.MD5Util;
import com.platform.usercenter.tools.log.UCLogUtil;
import retrofit2.f;
import retrofit2.k0;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Deprecated
public class UCDataRepository {
    public static final String OP_INVALID_TOKEN_MD5 = "op_invalid_token_md5";
    private static final String TAG = "UCDataRepository";
    private static final UCServiceApi sServiceApi = (UCServiceApi) UCProviderRepository.provideAccountService(UCServiceApi.class);

    public class a extends AccountAsyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f7183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AccountNameTask.onReqAccountCallback f7184b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, String str, Context context2, AccountNameTask.onReqAccountCallback onreqaccountcallback) {
            super(context, str);
            this.f7183a = context2;
            this.f7184b = onreqaccountcallback;
        }

        @Override // com.heytap.usercenter.accountsdk.AccountAsyncTask
        public void onPostExecute(AccountEntity accountEntity) {
            UCDataRepository.postReqAccountInfoCache(this.f7183a, accountEntity, this.f7184b);
        }
    }

    public class b implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AccountEntity f7185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f7186b;
        final /* synthetic */ String c;
        final /* synthetic */ AccountNameTask.onReqAccountCallback d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f7187e;

        public class a extends AccountAsyncTask {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ k0 f7188a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, String str, k0 k0Var) {
                super(context, str);
                this.f7188a = k0Var;
            }

            @Override // com.heytap.usercenter.accountsdk.AccountAsyncTask
            public void onPostExecute(AccountEntity accountEntity) {
                b bVar = b.this;
                UCDataRepository.postReqAccountInfoResult(bVar.f7186b, (CoreResponse) this.f7188a.f12875b, accountEntity, bVar.c, bVar.d);
            }
        }

        public b(AccountEntity accountEntity, Context context, String str, AccountNameTask.onReqAccountCallback onreqaccountcallback, String str2) {
            this.f7185a = accountEntity;
            this.f7186b = context;
            this.c = str;
            this.d = onreqaccountcallback;
            this.f7187e = str2;
        }

        @Override // retrofit2.f
        public void onFailure(retrofit2.c<CoreResponse<BasicUserInfo>> cVar, Throwable th) {
            UCDataRepository.postReqAccountInfoResult(this.f7186b, null, this.f7185a, this.c, this.d);
        }

        @Override // retrofit2.f
        public void onResponse(retrofit2.c<CoreResponse<BasicUserInfo>> cVar, k0<CoreResponse<BasicUserInfo>> k0Var) {
            if (this.f7185a == null && k0Var.f12874a.d()) {
                UCLogUtil.i("UCDataRepository onResponse failure");
                new a(this.f7186b, this.f7187e, k0Var);
            } else {
                UCLogUtil.i("UCDataRepository onResponse success");
                UCDataRepository.postReqAccountInfoResult(this.f7186b, (CoreResponse) k0Var.f12875b, this.f7185a, this.c, this.d);
            }
        }
    }

    public static void postReqAccountInfoCache(Context context, AccountEntity accountEntity, AccountNameTask.onReqAccountCallback<SignInAccount> onreqaccountcallback) {
        SignInAccount signInAccount = new SignInAccount();
        if (accountEntity != null && (!TextUtils.isEmpty(accountEntity.accountName) || !TextUtils.isEmpty(accountEntity.ssoid))) {
            Log.i(TAG, "postReqAccountInfoCache account is not null");
            BasicUserInfo userInfo = AccountPrefUtils.getUserInfo(context, TextUtils.isEmpty(accountEntity.ssoid) ? accountEntity.accountName : accountEntity.ssoid);
            if (userInfo != null) {
                Log.i(TAG, "postReqAccountInfoCache account userInfo = " + userInfo.toJson());
                signInAccount.isLogin = true;
                signInAccount.resultCode = StatusCodeUtil.SUCCESS_CODE_READ_CACHE;
                signInAccount.resultMsg = StatusCodeUtil.matchResultMsg(StatusCodeUtil.SUCCESS_CODE_READ_CACHE);
                signInAccount.userInfo = userInfo;
                signInAccount.token = accountEntity.authToken;
                signInAccount.deviceId = accountEntity.deviceId;
                onreqaccountcallback.onReqFinish(signInAccount);
                return;
            }
        }
        Log.i(TAG, "postReqAccountInfoCache account isLogin = false");
        signInAccount.isLogin = false;
        signInAccount.resultCode = StatusCodeUtil.ERROR_CODE_NO_NETWORT_CONNECT;
        signInAccount.resultMsg = StatusCodeUtil.matchResultMsg(StatusCodeUtil.ERROR_CODE_NO_NETWORT_CONNECT);
        onreqaccountcallback.onReqFinish(signInAccount);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"StaticFieldLeak"})
    public static void postReqAccountInfoResult(Context context, CoreResponse<BasicUserInfo> coreResponse, AccountEntity accountEntity, String str, AccountNameTask.onReqAccountCallback<SignInAccount> onreqaccountcallback) {
        CoreResponse.ErrorResp errorResp;
        SignInAccount signInAccount = new SignInAccount();
        if (coreResponse == null || !coreResponse.isSuccess()) {
            StringBuilder sb2 = new StringBuilder("UCDataRepository postReqAccountInfoResult failure ");
            sb2.append(accountEntity != null);
            UCLogUtil.i(sb2.toString());
            if (coreResponse != null && coreResponse.error != null) {
                if (StatusCodeUtil.ERROR_CODE_LOGIN_STATUS_INVALID.equals("" + coreResponse.error.code)) {
                    UCLogUtil.e(TAG, "token invalid, cache authToken");
                    AccountPrefUtils.setString(context, OP_INVALID_TOKEN_MD5, MD5Util.md5Hex(str));
                }
            }
            if (accountEntity != null) {
                postReqAccountInfoCache(context, accountEntity, onreqaccountcallback);
                return;
            }
            signInAccount.isLogin = !TextUtils.isEmpty(str);
            signInAccount.token = str;
            if (coreResponse == null || (errorResp = coreResponse.error) == null) {
                signInAccount.resultCode = StatusCodeUtil.ERROR_CODE_OTHER;
                signInAccount.resultMsg = StatusCodeUtil.matchResultMsg(StatusCodeUtil.ERROR_CODE_OTHER);
            } else {
                signInAccount.resultCode = String.valueOf(errorResp.code);
                signInAccount.resultMsg = coreResponse.error.message;
            }
        } else {
            UCLogUtil.i("UCDataRepository postReqAccountInfoResult success");
            if (accountEntity == null) {
                UCLogUtil.i("UCDataRepository postReqAccountInfoResult success account null");
                signInAccount.isLogin = false;
                signInAccount.resultCode = StatusCodeUtil.ERROR_CODE_ACCOUNT_LOGIN_FAIL;
                signInAccount.resultMsg = StatusCodeUtil.matchResultMsg(StatusCodeUtil.ERROR_CODE_ACCOUNT_LOGIN_FAIL);
            } else {
                if (coreResponse.data == null) {
                    UCLogUtil.i("UCDataRepository postReqAccountInfoResult success reqResult.data = null");
                    postReqAccountInfoCache(context, accountEntity, onreqaccountcallback);
                    return;
                }
                signInAccount.isLogin = true;
                signInAccount.resultCode = StatusCodeUtil.SUCCESS_CODE_REQ_NETWORK;
                signInAccount.resultMsg = StatusCodeUtil.matchResultMsg(StatusCodeUtil.SUCCESS_CODE_REQ_NETWORK);
                signInAccount.token = accountEntity.authToken;
                signInAccount.deviceId = accountEntity.deviceId;
                BasicUserInfo basicUserInfo = coreResponse.data;
                signInAccount.userInfo = basicUserInfo;
                if (TextUtils.isEmpty(basicUserInfo.ssoid)) {
                    signInAccount.userInfo.ssoid = accountEntity.ssoid;
                }
                signInAccount.userInfo.validTime = System.currentTimeMillis() + 600000;
                AccountPrefUtils.saveUserInfo(context, TextUtils.isEmpty(signInAccount.userInfo.ssoid) ? accountEntity.accountName : signInAccount.userInfo.ssoid, signInAccount.userInfo);
                UCLogUtil.i("UCDataRepository postReqAccountInfoResult success signInAccount = " + signInAccount.toString());
            }
        }
        onreqaccountcallback.onReqFinish(signInAccount);
    }

    @SuppressLint({"StaticFieldLeak"})
    public static void reqAccountInfo(Context context, String str, AccountEntity accountEntity, String str2, AccountNameTask.onReqAccountCallback<SignInAccount> onreqaccountcallback) {
        if (onreqaccountcallback == null) {
            return;
        }
        if (!NoNetworkUtil.isConnectNet(context)) {
            UCLogUtil.i("netErr post cache");
            if (accountEntity != null) {
                postReqAccountInfoCache(context, accountEntity, onreqaccountcallback);
                return;
            } else {
                new a(context, str2, context, onreqaccountcallback);
                return;
            }
        }
        if (!TextUtils.equals(str, AccountPrefUtils.getString(context, OP_INVALID_TOKEN_MD5))) {
            UCLogUtil.i("UCDataRepository start");
            sServiceApi.reqSignInAccount(new AccountBasicParam(str)).k(new b(accountEntity, context, str, onreqaccountcallback, str2));
            return;
        }
        UCLogUtil.e(TAG, "token invalid, return and callback");
        SignInAccount signInAccount = new SignInAccount();
        signInAccount.isLogin = !TextUtils.isEmpty(str);
        signInAccount.token = str;
        signInAccount.resultCode = StatusCodeUtil.ERROR_CODE_LOGIN_STATUS_INVALID;
        signInAccount.resultMsg = StatusCodeUtil.matchResultMsg(StatusCodeUtil.ERROR_CODE_LOGIN_STATUS_INVALID);
        onreqaccountcallback.onReqFinish(signInAccount);
    }
}
