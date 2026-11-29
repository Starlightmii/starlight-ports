package com.heytap.mspsdk.core.crash;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.heytap.mspsdk.log.MspLog;

/* JADX INFO: loaded from: classes.dex */
public class AppCrashReceiver extends BroadcastReceiver {
    private static final String TAG = "AppCrashReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        MspLog.d(TAG, "AppCrashReceiver onReceive");
        if (TextUtils.isEmpty(intent.getAction())) {
            MspLog.d(TAG, "AppCrashReceiver onReceive action is null");
            return;
        }
        MspLog.d(TAG, "AppCrashReceiver onReceive action:" + intent.getAction());
        if (intent.getAction().equals(CrashConstant.SUB_PROCESS_CRASH_ACTION)) {
            String stringExtra = intent.getStringExtra(CrashConstant.KEY_MSP_APP_CRASH_PROCESS_NAME);
            int intExtra = intent.getIntExtra(CrashConstant.KEY_MSP_APP_CRASH_COUNT, 0);
            int intExtra2 = intent.getIntExtra(CrashConstant.KEY_MSP_APP_LAUNCH_COUNT, 0);
            int intExtra3 = intent.getIntExtra(CrashConstant.KEY_MSP_APP_VERSION_CODE, 0);
            String stringExtra2 = intent.getStringExtra(CrashConstant.KEY_MSP_APP_VERSION_NAME);
            if (TextUtils.isEmpty(stringExtra)) {
                return;
            }
            AppCrashManager.getInstance().handleCrashMsg(context, stringExtra, intExtra, intExtra2, intExtra3, stringExtra2);
        }
    }
}
