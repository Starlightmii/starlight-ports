package com.platform.usercenter.account.ams;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.Keep;
import androidx.appcompat.app.l0;
import com.accountservice.m;
import com.accountservice.t;
import com.accountservice.x;
import com.heytap.usercenter.accountsdk.AccountAgent;
import com.heytap.usercenter.accountsdk.AccountAgentClient;
import com.heytap.usercenter.accountsdk.AccountSDKConfig;
import com.heytap.usercenter.accountsdk.helper.AccountHelper;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcAccountToken;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.broadcast.AcIDAccountOperateReceiver;
import com.platform.usercenter.account.ams.clients.IAcAccountClient;
import com.platform.usercenter.common.constants.AccountLoginStatus;
import com.platform.usercenter.common.util.AcAppHelper;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcThreadPoolUtils;
import com.platform.usercenter.common.util.Submitter;
import kotlin.n;
import sf.b;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AcIDAccountManager extends AcIAccountManager {
    private static final String TAG = "AcIDAccountManager";
    private Context appContext;
    private AcAccountConfig idConfig;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static AcIDAccountManager f8422a = new AcIDAccountManager();
    }

    public static AcIDAccountManager getInstance() {
        return a.f8422a;
    }

    private void initInMain(final Context context, long j2) {
        AcThreadPoolUtils.runInBlock(j2, new b() { // from class: com.platform.usercenter.account.ams.a
            @Override // sf.b
            public final Object invoke(Object obj) {
                return AcIDAccountManager.lambda$initInMain$1(context, (Submitter) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initInMain$0(Context context, Submitter submitter) {
        if (AccountAgentClient.get().getConfig() == null) {
            AccountAgentClient.get().init(new AccountSDKConfig.Builder().context(context).create());
        }
        AcLogUtil.i(TAG, "init in main thread finish");
        submitter.submit(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ n lambda$initInMain$1(Context context, Submitter submitter) {
        AcLogUtil.i(TAG, "ready to init in main thread");
        AcThreadPoolUtils.runOnMainThread(new l0(22, context, submitter));
        return null;
    }

    @Override // com.platform.usercenter.account.ams.AcIAccountManager
    public AccountLoginStatus getAccountLoginStatus() {
        int iB = com.accountservice.a.b(this.appContext);
        AcLogUtil.i(TAG, "getAccountLoginStatus " + iB);
        if (iB == 1) {
            return AccountLoginStatus.LOGIN;
        }
        if (iB != 2 && AccountAgent.isLogin(this.appContext, "")) {
            return AccountLoginStatus.LOGIN;
        }
        return AccountLoginStatus.LOGOUT;
    }

    @Override // com.platform.usercenter.account.ams.AcIAccountManager
    public Intent getAccountSettingIntent(Context context) {
        return AccountHelper.getUserCenterIntent(context);
    }

    @Override // com.platform.usercenter.account.ams.AcIAccountManager
    public IAcAccountClient getClient(String str) {
        Context context = this.appContext;
        if (context != null) {
            return new m(str, context);
        }
        throw new IllegalStateException("Please init context first!");
    }

    public AcAccountConfig getConfig() {
        return this.idConfig;
    }

    @Override // com.platform.usercenter.account.ams.AcIAccountManager
    @Deprecated
    public String getOldToken(Context context) {
        AcLogUtil.i(TAG, "getOldToken");
        return AccountAgent.getToken(context, "");
    }

    @Override // com.platform.usercenter.account.ams.AcIAccountManager
    public int getVersionCode() {
        return 10401;
    }

    @Override // com.platform.usercenter.account.ams.AcIAccountManager
    public String getVersionName() {
        return "1.4.1";
    }

    @Override // com.platform.usercenter.account.ams.AcIAccountManager
    public void init(Context context, AcAccountConfig acAccountConfig) {
        if (this.appContext == null) {
            Context applicationContext = context.getApplicationContext();
            this.appContext = applicationContext;
            initInMain(applicationContext, acAccountConfig.timeout);
        }
        this.idConfig = acAccountConfig;
        AcAppHelper.init(this.appContext);
        t.f3021b = true;
        AcLogUtil.i(TAG, "init by appId: ${config.appId}");
    }

    @Override // com.platform.usercenter.account.ams.AcIAccountManager
    public boolean isOpen() {
        return false;
    }

    @Override // com.platform.usercenter.account.ams.AcIAccountManager
    @Deprecated
    public void refreshOldToken(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        AcLogUtil.i(TAG, "refreshOldToken");
        x.f3039f.a(this.appContext).refreshToken(acCallback);
    }

    @Override // com.platform.usercenter.account.ams.AcIAccountManager
    public void registerLogoutCallback(ILogoutCallback iLogoutCallback) {
        AcLogUtil.i(TAG, "registerLogoutCallback");
        AcIDAccountOperateReceiver.f8424a.add(iLogoutCallback);
    }

    @Override // com.platform.usercenter.account.ams.AcIAccountManager
    public void unregisterLogoutCallback(ILogoutCallback iLogoutCallback) {
        AcLogUtil.i(TAG, "unregisterLogoutCallback");
        AcIDAccountOperateReceiver.f8424a.remove(iLogoutCallback);
    }
}
