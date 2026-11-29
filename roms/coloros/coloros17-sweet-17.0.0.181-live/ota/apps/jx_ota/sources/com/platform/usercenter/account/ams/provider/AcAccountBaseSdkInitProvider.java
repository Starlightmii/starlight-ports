package com.platform.usercenter.account.ams.provider;

import android.content.Context;
import android.content.IntentFilter;
import com.accountservice.u;
import com.heytap.usercenter.accountsdk.utils.UCAccountSDKInitProvider;
import com.platform.usercenter.account.ams.broadcast.AcIDAccountOperateReceiver;
import com.platform.usercenter.account.ams.trace.AcChainManager;
import com.platform.usercenter.common.constants.AcConstants;
import com.platform.usercenter.common.util.AcAppHelper;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.tools.thread.BackgroundExecutor;
import u3.h;

/* JADX INFO: loaded from: classes2.dex */
public class AcAccountBaseSdkInitProvider extends UCAccountSDKInitProvider {
    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        Context context = getContext();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(AcConstants.getProviderUsercenterAccountLogoutXor8());
        intentFilter.addAction(AcConstants.ACTION_USERCENTER_ACCOUNT_LOGOUT);
        AcIDAccountOperateReceiver acIDAccountOperateReceiver = new AcIDAccountOperateReceiver();
        AcLogUtil.i("AcAccountBaseSdkInitProvider", "registerLogoutReceiver, SDK >= TIRAMISU");
        context.registerReceiver(acIDAccountOperateReceiver, intentFilter, "com.usercenter.permission.COMPONENT_SAFE", null, 2);
    }

    @Override // com.heytap.usercenter.accountsdk.utils.UCAccountSDKInitProvider, android.content.ContentProvider
    public boolean onCreate() {
        AcLogUtil.i("AcAccountBaseSdkInitProvider", "onCreate");
        AcAppHelper.init(getContext());
        BackgroundExecutor.getWorkExecutor().execute(new h(this, 4));
        AcChainManager.INSTANCE.setTraceStorage(new u(getContext()));
        return super.onCreate();
    }
}
