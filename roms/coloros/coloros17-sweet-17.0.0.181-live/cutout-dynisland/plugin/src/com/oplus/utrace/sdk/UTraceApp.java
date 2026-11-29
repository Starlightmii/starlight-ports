package com.oplus.utrace.sdk;

import android.content.Context;
import android.util.Log;
import com.oplus.utrace.hlog.ULoggerImpl;
import com.oplus.utrace.sdk.internal.SdkConfig;
import com.oplus.utrace.utils.ExceptionProtectUtil;
import com.oplus.utrace.utils.Logs;
import com.oplus.utrace.utils.SharedPreferencesUtil;
import com.oplus.utrace.utils.TraceUtil;
import com.oplus.utrace.utils.UserUnlockManager;
import com.oplus.utrace.utils.UtilsKt;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class UTraceApp {
    public static final int FLAG_ENABLE_CORE = 1;
    public static final int FLAG_ENABLE_LOG_DEBUG = 3;
    public static final int FLAG_IN_SEEDLING_PLUGIN = 2;
    public static final int FLAG_SET_HLOG_DEBUG = 4;
    public static final int NO = 0;
    public static final int YES = 1;
    private static boolean inSeedlingPlugin;
    private static boolean isRegisHLogReceiver;
    private static Context mContext;
    private static boolean setHLogDebug;
    public static final UTraceApp INSTANCE = new UTraceApp();
    private static String mPkgName = "";
    private static String moduleName = "base";
    private static boolean mEnabled = true;
    private static final AtomicBoolean initLockObj = new AtomicBoolean(false);

    private UTraceApp() {
    }

    @JvmStatic
    public static final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        init(context, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initLog(Context context) {
        Logs.INSTANCE.i("UTrace.Sdk.App", TraceUtil.generateLogPrefix$utrace_sdk_log_logRelease$default(null, 1, null) + " initLog() context=" + context + " loader=" + UTraceApp.class.getClassLoader());
        ULoggerImpl.Companion.loadAndQuery(context);
    }

    @JvmStatic
    public static final void setFlag(int i, int i2) {
        Log.d("UTrace.Sdk.App", "setFlag flag = " + i + ", value = " + i2);
        if (i == 1) {
            mEnabled = i2 != 0;
        } else if (i == 2) {
            inSeedlingPlugin = i2 != 0;
        } else {
            if (i != 4) {
                return;
            }
            setHLogDebug = i2 != 0;
        }
    }

    @JvmStatic
    public static final void uninit() {
        Logs.INSTANCE.i("UTrace.Sdk.App", "uninit() moduleName=" + moduleName + " version=2.0.48-f378a7d-20260327-022527");
        UserUnlockManager.INSTANCE.release();
        INSTANCE.uninitLog();
        TraceUtil.quit$utrace_sdk_log_logRelease();
        SdkConfig.INSTANCE.uninit();
        mContext = null;
    }

    private final void uninitLog() {
        Logs.INSTANCE.i("UTrace.Sdk.App", TraceUtil.generateLogPrefix$utrace_sdk_log_logRelease$default(null, 1, null) + " uninit() mLogger=" + ULog.INSTANCE.getMLogger$utrace_sdk_log_logRelease() + " loader=" + UTraceApp.class.getClassLoader());
        ULog.releaseLogger$utrace_sdk_log_logRelease();
        ULoggerImpl.Companion.quit();
    }

    public final boolean getMEnabled$utrace_sdk_log_logRelease() {
        return mEnabled;
    }

    public final boolean getSetHLogDebug$utrace_sdk_log_logRelease() {
        return setHLogDebug;
    }

    public final void setMEnabled$utrace_sdk_log_logRelease(boolean z) {
        mEnabled = z;
    }

    public final void setSetHLogDebug$utrace_sdk_log_logRelease(boolean z) {
        setHLogDebug = z;
    }

    @JvmStatic
    public static final void init(Context context, String moduleName2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moduleName2, "moduleName");
        init(context, moduleName2, false);
    }

    @JvmStatic
    public static final void init(Context context, final String moduleName2, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moduleName2, "moduleName");
        if (mContext != null) {
            Log.d("UTrace.Sdk.App", "init() redundant call. moduleName=" + moduleName2 + ' ');
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        mContext = applicationContext;
        String packageName = applicationContext.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "context1.packageName");
        mPkgName = packageName;
        moduleName = moduleName2.length() == 0 ? "base" : moduleName2;
        isRegisHLogReceiver = z;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        TraceUtil.runSafeThread$utrace_sdk_log_logRelease(new Function0<Unit>() { // from class: com.oplus.utrace.sdk.UTraceApp.init.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (UTraceApp.initLockObj.getAndSet(true)) {
                    return;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                Logs.INSTANCE.i("UTrace.Sdk.App", "init() moduleName=" + moduleName2 + " process=" + UtilsKt.getProcessName(applicationContext) + " context=" + UTraceApp.mContext + "version=2.0.48-f378a7d-20260327-022527,launchSdkInitThread init log time  = " + jCurrentTimeMillis2);
                ExceptionProtectUtil.setContext(applicationContext);
                SharedPreferencesUtil.setContext(applicationContext);
                UserUnlockManager.INSTANCE.init(applicationContext);
                UTraceApp.INSTANCE.initLog(applicationContext);
            }
        });
    }
}
