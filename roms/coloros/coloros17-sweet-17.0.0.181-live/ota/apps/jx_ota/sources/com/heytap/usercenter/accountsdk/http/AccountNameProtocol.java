package com.heytap.usercenter.accountsdk.http;

import android.text.TextUtils;
import com.heytap.msp.v2.result.BaseAppError;
import com.heytap.usercenter.accountsdk.AccountResult;
import com.heytap.usercenter.accountsdk.helper.AccountPrefUtils;
import com.heytap.usercenter.accountsdk.model.BasicUserInfo;
import com.heytap.usercenter.accountsdk.tools.UCStatisticsHelper;
import com.heytap.usercenter.accountsdk.utils.GsonUtil;
import com.heytap.usercenter.accountsdk.utils.StatusCodeUtil;
import com.oplus.drs.core.provider.DrsTrackProvider;
import com.platform.usercenter.BaseApp;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.basic.annotation.NoSign;
import com.platform.usercenter.basic.annotation.Path;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;
import com.platform.usercenter.tools.algorithm.MD5Util;
import com.platform.usercenter.tools.algorithm.UCSignHelper;
import com.platform.usercenter.tools.log.UCLogUtil;
import org.json.JSONObject;
import retrofit2.f;
import retrofit2.k0;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Deprecated
public class AccountNameProtocol {
    private static final String OP_INVALID_TOKEN_MD5 = "op_invalid_token_md5";
    private static final String TAG = "AccountNameProtocol";

    @Path(path = "v5.0/userinfo/basic")
    @Deprecated
    @Keep
    public static class AccountNameParam extends UCAccountHostParam {
        private String userToken;
        private long timestamp = System.currentTimeMillis();

        @NoSign
        public String sign = MD5Util.md5Hex(UCSignHelper.signWithAnnotation(this));

        public AccountNameParam(String str) {
            this.userToken = str;
        }
    }

    public class a extends UCCommonResponse<BasicUserInfo> {
        @Override // com.heytap.usercenter.accountsdk.http.UCCommonResponse
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BasicUserInfo parserData(JSONObject jSONObject) {
            return null;
        }
    }

    public class b implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AccountNameTask.onReqAccountCallback f7178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f7179b;
        final /* synthetic */ UCStatisticsHelper.StatBuilder c;

        public class a extends UCCommonResponse<BasicUserInfo> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ k0 f7180a;

            public a(k0 k0Var) {
                this.f7180a = k0Var;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.heytap.usercenter.accountsdk.http.UCCommonResponse
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public BasicUserInfo parserData(JSONObject jSONObject) {
                Object obj;
                if (!this.f7180a.f12874a.d() || (obj = this.f7180a.f12875b) == null) {
                    return null;
                }
                return (BasicUserInfo) ((CoreResponse) obj).data;
            }
        }

        /* JADX INFO: renamed from: com.heytap.usercenter.accountsdk.http.AccountNameProtocol$b$b, reason: collision with other inner class name */
        public class C0013b extends UCCommonResponse<BasicUserInfo> {
            public C0013b() {
            }

            @Override // com.heytap.usercenter.accountsdk.http.UCCommonResponse
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public BasicUserInfo parserData(JSONObject jSONObject) {
                return null;
            }
        }

        public b(AccountNameTask.onReqAccountCallback onreqaccountcallback, String str, UCStatisticsHelper.StatBuilder statBuilder) {
            this.f7178a = onreqaccountcallback;
            this.f7179b = str;
            this.c = statBuilder;
        }

        @Override // retrofit2.f
        public void onFailure(retrofit2.c<CoreResponse<BasicUserInfo>> cVar, Throwable th) {
            try {
                C0013b c0013b = new C0013b();
                c0013b.setSuccess(false);
                c0013b.error.message = th.getMessage();
                this.f7178a.onReqFinish(c0013b);
                this.c.putInfo("onFailure", th.getMessage()).statistics();
            } catch (Exception e3) {
                UCLogUtil.e(e3);
            }
        }

        @Override // retrofit2.f
        public void onResponse(retrofit2.c<CoreResponse<BasicUserInfo>> cVar, k0<CoreResponse<BasicUserInfo>> k0Var) {
            a aVar = new a(k0Var);
            boolean zD = k0Var.f12874a.d();
            okhttp3.k0 k0Var2 = k0Var.f12874a;
            Object obj = k0Var.f12875b;
            if (!zD || obj == null) {
                aVar.setSuccess(false);
                UCCommonResponse.ErrorResp errorResp = new UCCommonResponse.ErrorResp();
                aVar.error = errorResp;
                errorResp.code = String.valueOf(obj);
                aVar.error.message = k0Var2.c;
            } else {
                aVar.setSuccess(((CoreResponse) obj).isSuccess());
                aVar.data = ((CoreResponse) obj).data;
                if (((CoreResponse) obj).error != null) {
                    UCCommonResponse.ErrorResp errorResp2 = new UCCommonResponse.ErrorResp();
                    aVar.error = errorResp2;
                    errorResp2.code = String.valueOf(((CoreResponse) obj).error.code);
                    aVar.error.message = ((CoreResponse) obj).error.message;
                }
            }
            this.f7178a.onReqFinish(aVar);
            UCCommonResponse.ErrorResp errorResp3 = aVar.error;
            if (errorResp3 != null && StatusCodeUtil.ERROR_CODE_LOGIN_STATUS_INVALID.equals(errorResp3.code)) {
                UCLogUtil.e(AccountNameProtocol.TAG, "token invalid, cache authToken");
                AccountPrefUtils.setString(BaseApp.mContext, "op_invalid_token_md5", MD5Util.md5Hex(this.f7179b));
            }
            if (!k0Var2.d()) {
                this.c.putInfo(DrsTrackProvider.BUNDLE_KEY_RESPONSE, k0Var2.b() + "  " + k0Var2.c).statistics();
                return;
            }
            if (obj == null || ((CoreResponse) obj).error == null) {
                return;
            }
            this.c.putInfo(DrsTrackProvider.BUNDLE_KEY_RESPONSE, ((CoreResponse) obj).error.code + "  " + ((CoreResponse) obj).error.message).statistics();
        }
    }

    private static AccountResult formatByBasicInfo(BasicUserInfo basicUserInfo, int i9, boolean z10) {
        if (basicUserInfo == null) {
            return null;
        }
        AccountResult accountResult = new AccountResult();
        accountResult.setResultCode(30001001);
        accountResult.setResultMsg(BaseAppError.CODE_SUCCESS_INFO);
        accountResult.setOldUserName(basicUserInfo.userName);
        accountResult.setAccountName(basicUserInfo.accountName);
        accountResult.setNameModified(!basicUserInfo.userNameNeedModify);
        accountResult.setNeedBind(TextUtils.isEmpty(basicUserInfo.boundPhone));
        accountResult.setCanJump2Bind(i9 > 330);
        formatByExp(z10, accountResult, basicUserInfo, i9);
        return accountResult;
    }

    private static void formatByExp(boolean z10, AccountResult accountResult, BasicUserInfo basicUserInfo, int i9) {
        if (accountResult == null || basicUserInfo == null || !z10 || i9 >= 500) {
            return;
        }
        accountResult.setNameModified(true);
        if (TextUtils.isEmpty(accountResult.getAccountName())) {
            if (TextUtils.isEmpty(basicUserInfo.boundEmail)) {
                accountResult.setAccountName(basicUserInfo.userName);
            } else {
                accountResult.setAccountName(basicUserInfo.boundEmail);
            }
        }
    }

    public static void requestTask(String str, AccountNameTask.onReqAccountCallback<UCCommonResponse<BasicUserInfo>> onreqaccountcallback) {
        if (onreqaccountcallback == null) {
            return;
        }
        onreqaccountcallback.onReqStart();
        onreqaccountcallback.onReqLoading();
        UCStatisticsHelper.StatBuilder statBuilderEventId = new UCStatisticsHelper.StatBuilder().logTag(UCStatisticsHelper.LOG_TAG_106).eventId(TAG);
        AccountBasicParam accountBasicParam = new AccountBasicParam(str);
        statBuilderEventId.putInfo("param", GsonUtil.toJson(accountBasicParam));
        if (!TextUtils.equals(MD5Util.md5Hex(str), AccountPrefUtils.getString(BaseApp.mContext, "op_invalid_token_md5"))) {
            ((UCServiceApi) UCProviderRepository.provideAccountService(UCServiceApi.class)).reqSignInAccount(accountBasicParam).k(new b(onreqaccountcallback, str, statBuilderEventId));
            return;
        }
        UCLogUtil.e(TAG, "token invalid, return and callback");
        a aVar = new a();
        aVar.setSuccess(false);
        UCCommonResponse.ErrorResp errorResp = new UCCommonResponse.ErrorResp();
        aVar.error = errorResp;
        errorResp.code = StatusCodeUtil.ERROR_CODE_LOGIN_STATUS_INVALID;
        errorResp.message = StatusCodeUtil.matchResultMsg(StatusCodeUtil.ERROR_CODE_LOGIN_STATUS_INVALID);
        onreqaccountcallback.onReqFinish(aVar);
    }
}
