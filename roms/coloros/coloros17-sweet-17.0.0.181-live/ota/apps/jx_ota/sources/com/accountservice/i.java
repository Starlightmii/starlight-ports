package com.accountservice;

import android.content.Context;
import com.heytap.usercenter.accountsdk.AccountAgentClient;
import com.heytap.usercenter.accountsdk.AccountSDKConfig;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcAccountToken;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.clients.IAcAccountClient;
import com.platform.usercenter.basic.provider.UCCommonXor8Provider;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.tools.ApkInfoHelper;
import com.platform.usercenter.tools.device.UCDeviceInfoUtil;
import com.platform.usercenter.tools.os.UCRuntimeEnvironment;

/* JADX INFO: loaded from: classes.dex */
public abstract class i implements IAcAccountClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f2995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2996b;

    public i(Context mContext) {
        kotlin.jvm.internal.j.g(mContext, "mContext");
        this.f2995a = mContext;
        this.f2996b = getClass().getSimpleName();
    }

    public final void a(int i9, Boolean bool) {
        try {
            Class<?> cls = Class.forName("com.platform.usercenter.env.AccountEnvSwitch");
            cls.getMethod("setEnv", Integer.TYPE, Boolean.TYPE).invoke(cls.newInstance(), Integer.valueOf(i9), bool);
        } catch (Throwable th) {
            String tag = this.f2996b;
            kotlin.jvm.internal.j.f(tag, "tag");
            AcLogUtil.e(tag, "find AccountEnvSwitch error! " + th);
        }
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void getH5Token(AcCallback<AcApiResponse<AcAccountToken>> callback) {
        kotlin.jvm.internal.j.g(callback, "callback");
        String tag = this.f2996b;
        kotlin.jvm.internal.j.f(tag, "tag");
        AcLogUtil.i(tag, "getH5Token");
        x.f3039f.a(this.f2995a).getAccountTokenAsync(callback);
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void getSdkToken(AcCallback<AcApiResponse<AcAccountToken>> callback) {
        kotlin.jvm.internal.j.g(callback, "callback");
        String tag = this.f2996b;
        kotlin.jvm.internal.j.f(tag, "tag");
        AcLogUtil.i(tag, "getSdkToken");
        x.f3039f.a(this.f2995a).getAccountTokenAsync(callback);
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public boolean switchEnv(int i9, Boolean bool) {
        AccountSDKConfig.ENV env;
        if (bool == null) {
            boolean z10 = UCDeviceInfoUtil.isRed(this.f2995a) && UCRuntimeEnvironment.sIsExp && ApkInfoHelper.getVersionCode(this.f2995a, UCCommonXor8Provider.getPkgnameOpHtXor8()) >= 82800;
            String tag = this.f2996b;
            kotlin.jvm.internal.j.f(tag, "tag");
            AcLogUtil.i(tag, "set isOverseaOp " + z10);
            t.a(this.f2995a).setDefaultEnv(z10);
            a(i9, Boolean.valueOf(z10));
        } else {
            t.a(this.f2995a).setDefaultEnv(bool.booleanValue());
            a(i9, bool);
        }
        if (i9 == 1) {
            env = AccountSDKConfig.ENV.ENV_TEST_1;
        } else if (i9 == 2) {
            env = AccountSDKConfig.ENV.ENV_TEST_3;
        } else if (i9 != 3) {
            env = i9 != 4 ? AccountSDKConfig.ENV.ENV_RELEASE : AccountSDKConfig.ENV.ENV_PRE;
        } else {
            env = AccountSDKConfig.ENV.ENV_DEV;
        }
        AccountSDKConfig config = AccountAgentClient.get().getConfig();
        if (config != null) {
            AccountAgentClient.get().init(config.newBuilder().env(env).setOverseaOp(bool).create());
        }
        String tag2 = this.f2996b;
        kotlin.jvm.internal.j.f(tag2, "tag");
        AcLogUtil.i(tag2, "switchEnv env: " + i9 + ", realEnv: " + env + ", isOpOverSea: " + bool);
        return false;
    }
}
