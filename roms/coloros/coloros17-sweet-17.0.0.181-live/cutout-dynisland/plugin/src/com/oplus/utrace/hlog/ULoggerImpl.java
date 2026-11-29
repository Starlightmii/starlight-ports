package com.oplus.utrace.hlog;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import com.heytap.log.HLog;
import com.heytap.log.ISimpleLog;
import com.heytap.log.Logger;
import com.heytap.log.uploader.j;
import com.heytap.log.uploader.k;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.Ga;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Om;
import com.oplus.utrace.sdk.IULogger;
import com.oplus.utrace.sdk.IUploadListener;
import com.oplus.utrace.sdk.UTraceApp;
import com.oplus.utrace.utils.Logs;
import com.oplus.utrace.utils.SafeHandlerThread;
import com.oplus.utrace.utils.TraceUtil;
import com.oplus.utrace.utils.UserUnlockManager;
import com.oplus.utrace.utils.UtilsKt;
import java.io.File;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Result;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class ULoggerImpl implements IULogger, Handler.Callback {
    private static Context context;
    private final ULoggerImpl$activityLifecycleCallbacks$1 activityLifecycleCallbacks;
    private final Context context$1;
    private long flushBaseTime;
    private final InterfaceC0206ge handler$delegate;
    private volatile boolean isRequestOpenId;
    private long lastSyncFlushTime;
    private final String logFilePath;
    private final String logPrefix;
    private volatile Logger logger;
    private volatile int pendingLogCount;
    private HLogReceiver receiver;
    private volatile int retryCount;
    private volatile ISimpleLog simpleLog;
    public static final Companion Companion = new Companion(null);
    private static final ULoggerImpl$Companion$unlockListener$1 unlockListener = new UserUnlockManager.UserUnlockListener() { // from class: com.oplus.utrace.hlog.ULoggerImpl$Companion$unlockListener$1
        @Override // com.oplus.utrace.utils.UserUnlockManager.UserUnlockListener
        public void onUserUnlock() {
            if (!UtilsKt.isUserUnlocked() || ULoggerImpl.context == null) {
                return;
            }
            UserUnlockManager.INSTANCE.unregisterListener(this);
            Context context2 = ULoggerImpl.context;
            if (context2 != null) {
                ULoggerImpl.Companion.loadAndQueryHLogConfig(context2);
            }
        }
    };

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void loadAndQueryHLogConfig(Context context) {
            HLogConfigHelper hLogConfigHelper = HLogConfigHelper.INSTANCE;
            hLogConfigHelper.loadHLogConfigFromSp(context);
            hLogConfigHelper.queryHLogConfig(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void quit$lambda$0() {
            HLogConfigHelper.INSTANCE.release();
        }

        public final synchronized void loadAndQuery(Context context) {
            try {
                Intrinsics.checkNotNullParameter(context, "context");
                ULoggerImpl.context = context;
                if (UtilsKt.isUserUnlocked()) {
                    loadAndQueryHLogConfig(context);
                } else {
                    UserUnlockManager.INSTANCE.registerListener(ULoggerImpl.unlockListener);
                }
                HLogReporter.Companion.init$utrace_sdk_log_logRelease(context);
            } catch (Throwable th) {
                throw th;
            }
        }

        public final void quit() {
            Handler handler;
            Logs.INSTANCE.i("UTrace.Sdk.HLog.ULoggerImpl", TraceUtil.generateLogPrefix$utrace_sdk_log_logRelease$default(null, 1, null) + " quit()");
            ReentrantLock reentrantLock = HLog.a;
            reentrantLock.lock();
            try {
                if (HLog.b.booleanValue()) {
                    HLog.b = Boolean.FALSE;
                }
                reentrantLock.unlock();
                HLogUtils hLogUtils = HLogUtils.INSTANCE;
                SafeHandlerThread thread$utrace_sdk_log_logRelease = hLogUtils.getThread$utrace_sdk_log_logRelease();
                if (thread$utrace_sdk_log_logRelease != null && (handler = thread$utrace_sdk_log_logRelease.getHandler()) != null) {
                    handler.post(new com.oplus.systemui.livealert.template.origin.a(8));
                }
                SafeHandlerThread thread$utrace_sdk_log_logRelease2 = hLogUtils.getThread$utrace_sdk_log_logRelease();
                if (thread$utrace_sdk_log_logRelease2 != null) {
                    thread$utrace_sdk_log_logRelease2.quit();
                }
                UserUnlockManager.INSTANCE.unregisterListener(ULoggerImpl.unlockListener);
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }

        private Companion() {
        }
    }

    public ULoggerImpl(Context context2) {
        Intrinsics.checkNotNullParameter(context2, "context");
        this.context$1 = context2;
        this.logFilePath = HLogUtils.defaultLogPath(context2);
        String strGenerateLogPrefix$utrace_sdk_log_logRelease = TraceUtil.generateLogPrefix$utrace_sdk_log_logRelease(this);
        this.logPrefix = strGenerateLogPrefix$utrace_sdk_log_logRelease;
        this.handler$delegate = kotlin.a.b(new Function0<Handler>() { // from class: com.oplus.utrace.hlog.ULoggerImpl$handler$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Handler invoke() {
                Looper mainLooper;
                SafeHandlerThread commonThread = TraceUtil.INSTANCE.getCommonThread();
                if (commonThread == null || (mainLooper = commonThread.getLooper()) == null) {
                    mainLooper = Looper.getMainLooper();
                }
                return new Handler(mainLooper, this.this$0);
            }
        });
        boolean z = UTraceApp.INSTANCE.getMEnabled$utrace_sdk_log_logRelease() && UTraceApp.mContext != null;
        boolean zIsLogEnabled$utrace_sdk_log_logRelease = HLogConfigHelper.INSTANCE.isLogEnabled$utrace_sdk_log_logRelease();
        Logs.INSTANCE.i("UTrace.Sdk.HLog.ULoggerImpl", strGenerateLogPrefix$utrace_sdk_log_logRelease + " init ULoggerImpl. switchOn=" + z + " logEnabled=" + zIsLogEnabled$utrace_sdk_log_logRelease + " context=" + context2);
        if (z && zIsLogEnabled$utrace_sdk_log_logRelease) {
            TraceUtil.runSafeThread$utrace_sdk_log_logRelease(new Function0<Unit>() { // from class: com.oplus.utrace.hlog.ULoggerImpl.1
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
                    if (HLogUtils.isInPlugin()) {
                        HLogUtils.ensureLibraryDirectories$utrace_sdk_log_logRelease();
                    }
                    HLogConfigHelper hLogConfigHelper = HLogConfigHelper.INSTANCE;
                    Om deviceIds$utrace_sdk_log_logRelease = hLogConfigHelper.getDeviceIds$utrace_sdk_log_logRelease();
                    String str = deviceIds$utrace_sdk_log_logRelease != null ? deviceIds$utrace_sdk_log_logRelease.a : null;
                    if (str == null || str.length() == 0) {
                        ULoggerImpl uLoggerImpl = ULoggerImpl.this;
                        uLoggerImpl.initOpenId(uLoggerImpl.context$1);
                        return;
                    }
                    Om deviceIds$utrace_sdk_log_logRelease2 = hLogConfigHelper.getDeviceIds$utrace_sdk_log_logRelease();
                    if (deviceIds$utrace_sdk_log_logRelease2 != null) {
                        ULoggerImpl uLoggerImpl2 = ULoggerImpl.this;
                        uLoggerImpl2.initLogger(uLoggerImpl2.context$1, deviceIds$utrace_sdk_log_logRelease2);
                    }
                }
            });
        }
        this.activityLifecycleCallbacks = new ULoggerImpl$activityLifecycleCallbacks$1(this);
    }

    private final boolean checkOuid(String str) {
        return (str == null || str.length() == 0 || StringsKt.B(str, "0", "").length() == 0) ? false : true;
    }

    public static /* synthetic */ void getFlushBaseTime$utrace_sdk_log_logRelease$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler getHandler() {
        return (Handler) this.handler$delegate.getValue();
    }

    public static /* synthetic */ void getPendingLogCount$utrace_sdk_log_logRelease$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initLogger(Context context2, Om om) {
        Logs logs = Logs.INSTANCE;
        logs.d("UTrace.Sdk.HLog.ULoggerImpl", this.logPrefix + " initLogger() context=" + context2);
        getHandler().removeMessages(300);
        this.logger = HLogUtils.buildLogger(context2, om, this.logFilePath);
        Logger logger = this.logger;
        this.simpleLog = logger != null ? logger.g() : null;
        logs.i("UTrace.Sdk.HLog.ULoggerImpl", this.logPrefix + " initLogger() logger=" + this.logger + " simpleLog=" + this.simpleLog + " logFilePath=" + this.logFilePath);
        Logger logger2 = this.logger;
        if (logger2 != null) {
            this.receiver = HLogReceiver.Companion.register$utrace_sdk_log_logRelease(context2);
            logs.setLogger(this);
            j jVar = new j() { // from class: com.oplus.utrace.hlog.ULoggerImpl$initLogger$2$1
                @Override // com.heytap.log.uploader.j
                public void onUploaderFailed(String str) {
                    Logs.INSTANCE.w("UTrace.Sdk.HLog.ULoggerImpl", this.this$0.logPrefix + " onUploaderFailed() " + str);
                }

                public void onUploaderSuccess() {
                    Logs.INSTANCE.d("UTrace.Sdk.HLog.ULoggerImpl", this.this$0.logPrefix + " onUploaderSuccess()");
                }
            };
            k kVar = logger2.a;
            if (kVar != null) {
                kVar.e = jVar;
            }
            registerActivityLifecycleCallback();
            getHandler().sendEmptyMessageDelayed(300, 5000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initOpenId(Context context2) {
        Object objA;
        Logs logs = Logs.INSTANCE;
        logs.d("UTrace.Sdk.HLog.ULoggerImpl", this.logPrefix + " initOpenId() isRequestOpenId=" + this.isRequestOpenId);
        if (this.isRequestOpenId) {
            return;
        }
        HLogConfigHelper hLogConfigHelper = HLogConfigHelper.INSTANCE;
        Om deviceIds$utrace_sdk_log_logRelease = hLogConfigHelper.getDeviceIds$utrace_sdk_log_logRelease();
        if (checkOuid(deviceIds$utrace_sdk_log_logRelease != null ? deviceIds$utrace_sdk_log_logRelease.a : null)) {
            logs.d("UTrace.Sdk.HLog.ULoggerImpl", this.logPrefix + " initOpenId() checkOuid=true");
            return;
        }
        if (this.retryCount > 3) {
            logs.e("UTrace.Sdk.HLog.ULoggerImpl", this.logPrefix + " initOpenId retryCount is more than 3,so will not request ouid");
            return;
        }
        try {
            this.isRequestOpenId = true;
            logs.d("UTrace.Sdk.HLog.ULoggerImpl", this.logPrefix + " initOpenId() start request openId");
            AbstractC0594uc.n(context2);
            Om info = AbstractC0594uc.l(context2);
            this.isRequestOpenId = false;
            if (checkOuid(info.a)) {
                this.retryCount = 0;
                hLogConfigHelper.setDeviceIds$utrace_sdk_log_logRelease(info);
                Intrinsics.checkNotNullExpressionValue(info, "info");
                initLogger(context2, info);
            } else {
                this.retryCount++;
                logs.w("UTrace.Sdk.HLog.ULoggerImpl", this.logPrefix + " initOpenId() end request openId ,openId is null.retryCount=" + this.retryCount);
            }
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.i("UTrace.Sdk.HLog.ULoggerImpl", this.logPrefix + " initOpenId() exception=" + thA.getMessage(), thA);
        }
    }

    private final void registerActivityLifecycleCallback() {
        Context applicationContext = this.context$1.getApplicationContext();
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(this.activityLifecycleCallbacks);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tryFlushInThread(boolean z) {
        Object objA;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Triple<Boolean, Boolean, Boolean> tripleCanFlush$utrace_sdk_log_logRelease = canFlush$utrace_sdk_log_logRelease(z, jElapsedRealtime);
        boolean zBooleanValue = ((Boolean) tripleCanFlush$utrace_sdk_log_logRelease.a()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) tripleCanFlush$utrace_sdk_log_logRelease.b()).booleanValue();
        if (((Boolean) tripleCanFlush$utrace_sdk_log_logRelease.c()).booleanValue()) {
            this.flushBaseTime = jElapsedRealtime;
        }
        if (zBooleanValue) {
            this.pendingLogCount = 0;
            try {
                Logger logger = this.logger;
                if (logger != null) {
                    logger.f(zBooleanValue2);
                    objA = Unit.a;
                } else {
                    objA = null;
                }
            } catch (Throwable th) {
                objA = kotlin.b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                Log.i("UTrace.Sdk.HLog.ULoggerImpl", this.logPrefix + " tryFlushInThread() exception=" + thA);
            }
            this.flushBaseTime = jElapsedRealtime;
            if (zBooleanValue2) {
                this.lastSyncFlushTime = jElapsedRealtime;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unregisterActivityLifecycleCallback() {
        Context applicationContext = this.context$1.getApplicationContext();
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(this.activityLifecycleCallbacks);
        }
    }

    @Override // com.oplus.utrace.sdk.IULogger
    public boolean available() {
        return (this.logger == null || this.simpleLog == null) ? false : true;
    }

    public final Triple<Boolean, Boolean, Boolean> canFlush$utrace_sdk_log_logRelease(boolean z, long j) {
        long j2 = j - this.flushBaseTime;
        if (j2 < 5000) {
            Boolean bool = Boolean.FALSE;
            return new Triple<>(bool, bool, bool);
        }
        int i = this.pendingLogCount;
        if (i <= 0) {
            Boolean bool2 = Boolean.FALSE;
            return new Triple<>(bool2, bool2, Boolean.TRUE);
        }
        boolean z2 = true;
        boolean z3 = z || i >= 100 || j2 >= 15000;
        if (!z && j - this.lastSyncFlushTime < 60000) {
            z2 = false;
        }
        if (z3 && Logs.INSTANCE.getDebuggable()) {
            Log.d("UTrace.Sdk.HLog.ULoggerImpl", this.logPrefix + " can flush logger=" + this.logger + " logCount=" + i + " elapseTime=" + (j2 / 1000) + " forceFlush=" + z + " sync=" + z2 + " version=2.0.48-f378a7d-20260327-022527");
        }
        return new Triple<>(Boolean.valueOf(z3), Boolean.valueOf(z2), Boolean.valueOf(z3));
    }

    @Override // com.oplus.utrace.utils.ILogger
    public int d(String tag, String message) {
        Object objA;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (!Logs.INSTANCE.getDebuggable()) {
            return 0;
        }
        try {
            ISimpleLog iSimpleLog = this.simpleLog;
            if (iSimpleLog != null) {
                iSimpleLog.d(tag, message);
            }
            this.pendingLogCount++;
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA == null) {
            return 0;
        }
        Log.d("UTrace.Sdk.HLog.ULoggerImpl", this.logPrefix + " d(2) exception=" + thA.getMessage(), thA);
        return 0;
    }

    @Override // com.oplus.utrace.sdk.IULogger
    public void deleteLog() {
        Object objA;
        Logs.INSTANCE.i("UTrace.Sdk.HLog.ULoggerImpl", this.logPrefix + " deleteLog() logger=" + this.logger);
        try {
            objA = Boolean.valueOf(Ga.U(new File(this.logFilePath)));
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Log.i("UTrace.Sdk.HLog.ULoggerImpl", this.logPrefix + " deleteLog() exception=" + thA);
        }
    }

    @Override // com.oplus.utrace.utils.ILogger
    public int e(String tag, String message) {
        Object objA;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            ISimpleLog iSimpleLog = this.simpleLog;
            if (iSimpleLog != null) {
                iSimpleLog.e(tag, message);
            }
            this.pendingLogCount++;
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA == null) {
            return 0;
        }
        Log.d("UTrace.Sdk.HLog.ULoggerImpl", this.logPrefix + " e(2) exception=" + thA.getMessage(), thA);
        return 0;
    }

    public final long getFlushBaseTime$utrace_sdk_log_logRelease() {
        return this.flushBaseTime;
    }

    public final String getLogFilePath$utrace_sdk_log_logRelease() {
        return this.logFilePath;
    }

    public final int getPendingLogCount$utrace_sdk_log_logRelease() {
        return this.pendingLogCount;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what != 300) {
            return false;
        }
        if (this.logger == null) {
            return true;
        }
        tryFlushInThread(false);
        getHandler().sendEmptyMessageDelayed(300, 5000L);
        return true;
    }

    @Override // com.oplus.utrace.utils.ILogger
    public int i(String tag, String message) {
        Object objA;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            ISimpleLog iSimpleLog = this.simpleLog;
            if (iSimpleLog != null) {
                iSimpleLog.i(tag, message);
            }
            this.pendingLogCount++;
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA == null) {
            return 0;
        }
        Log.d("UTrace.Sdk.HLog.ULoggerImpl", this.logPrefix + " i(2) exception=" + thA.getMessage(), thA);
        return 0;
    }

    @Override // com.oplus.utrace.utils.ILogger
    public int println(int i, String str, String str2) {
        Object objA;
        if (str == null || StringsKt.isBlank(str) || str2 == null || StringsKt.isBlank(str2)) {
            return 0;
        }
        try {
            if (i == 2) {
                ISimpleLog iSimpleLog = this.simpleLog;
                if (iSimpleLog != null) {
                    iSimpleLog.v(str, str2);
                }
            } else if (i == 3) {
                ISimpleLog iSimpleLog2 = this.simpleLog;
                if (iSimpleLog2 != null) {
                    iSimpleLog2.d(str, str2);
                }
            } else if (i == 4) {
                ISimpleLog iSimpleLog3 = this.simpleLog;
                if (iSimpleLog3 != null) {
                    iSimpleLog3.i(str, str2);
                }
            } else if (i == 5) {
                ISimpleLog iSimpleLog4 = this.simpleLog;
                if (iSimpleLog4 != null) {
                    iSimpleLog4.w(str, str2);
                }
            } else {
                if (i != 6) {
                    return 0;
                }
                ISimpleLog iSimpleLog5 = this.simpleLog;
                if (iSimpleLog5 != null) {
                    iSimpleLog5.e(str, str2);
                }
            }
            this.pendingLogCount++;
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA == null) {
            return 0;
        }
        Log.d("UTrace.Sdk.HLog.ULoggerImpl", this.logPrefix + " println() exception=" + thA.getMessage(), thA);
        return 0;
    }

    @Override // com.oplus.utrace.sdk.IULogger
    public void release() {
        TraceUtil.runSafeThread$utrace_sdk_log_logRelease(new Function0<Unit>() { // from class: com.oplus.utrace.hlog.ULoggerImpl.release.1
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
                Object objA;
                Logs logs = Logs.INSTANCE;
                logs.i("UTrace.Sdk.HLog.ULoggerImpl", ULoggerImpl.this.logPrefix + " release() logger=" + ULoggerImpl.this.logger);
                logs.setLogger(null);
                ULoggerImpl.this.getHandler().removeMessages(300);
                ULoggerImpl.this.simpleLog = null;
                try {
                    Logger logger = ULoggerImpl.this.logger;
                    if (logger != null) {
                        logger.m();
                        logger.e();
                        objA = logger;
                    } else {
                        objA = null;
                    }
                } catch (Throwable th) {
                    objA = kotlin.b.a(th);
                }
                ULoggerImpl uLoggerImpl = ULoggerImpl.this;
                Throwable thA = Result.a(objA);
                if (thA != null) {
                    Log.i("UTrace.Sdk.HLog.ULoggerImpl", uLoggerImpl.logPrefix + " release() exception=" + thA, thA);
                }
                ULoggerImpl.this.logger = null;
                ULoggerImpl.this.retryCount = 0;
                ULoggerImpl.this.setPendingLogCount$utrace_sdk_log_logRelease(0);
                ULoggerImpl.this.setFlushBaseTime$utrace_sdk_log_logRelease(0L);
                ULoggerImpl.this.lastSyncFlushTime = 0L;
                HLogReceiver hLogReceiver = ULoggerImpl.this.receiver;
                if (hLogReceiver != null) {
                    hLogReceiver.unregister$utrace_sdk_log_logRelease(ULoggerImpl.this.context$1);
                }
                ULoggerImpl.this.receiver = null;
                ULoggerImpl.this.unregisterActivityLifecycleCallback();
            }
        });
    }

    public final void setFlushBaseTime$utrace_sdk_log_logRelease(long j) {
        this.flushBaseTime = j;
    }

    public final void setPendingLogCount$utrace_sdk_log_logRelease(int i) {
        this.pendingLogCount = i;
    }

    @Override // com.oplus.utrace.sdk.IULogger
    public void upload(String pushRawContent, IUploadListener listener) {
        Intrinsics.checkNotNullParameter(pushRawContent, "pushRawContent");
        Intrinsics.checkNotNullParameter(listener, "listener");
        new HLogUploadWrapper(this.logger).uploadFor(pushRawContent).listenBy(listener).startUpload();
    }

    @Override // com.oplus.utrace.utils.ILogger
    public int v(String tag, String message) {
        Object objA;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            ISimpleLog iSimpleLog = this.simpleLog;
            if (iSimpleLog != null) {
                iSimpleLog.v(tag, message);
            }
            this.pendingLogCount++;
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA == null) {
            return 0;
        }
        Log.d("UTrace.Sdk.HLog.ULoggerImpl", this.logPrefix + " v(2) exception=" + thA.getMessage(), thA);
        return 0;
    }

    @Override // com.oplus.utrace.utils.ILogger
    public int w(String tag, String message) {
        Object objA;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            ISimpleLog iSimpleLog = this.simpleLog;
            if (iSimpleLog != null) {
                iSimpleLog.w(tag, message);
            }
            this.pendingLogCount++;
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA == null) {
            return 0;
        }
        Log.d("UTrace.Sdk.HLog.ULoggerImpl", this.logPrefix + " w(2) exception=" + thA.getMessage(), thA);
        return 0;
    }

    @Override // com.oplus.utrace.utils.ILogger
    public int e(String tag, String message, Throwable th) {
        Object objA;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            ISimpleLog iSimpleLog = this.simpleLog;
            if (iSimpleLog != null) {
                iSimpleLog.e(tag, message);
            }
            this.pendingLogCount++;
            objA = Unit.a;
        } catch (Throwable th2) {
            objA = kotlin.b.a(th2);
        }
        Throwable thA = Result.a(objA);
        if (thA == null) {
            return 0;
        }
        Log.d("UTrace.Sdk.HLog.ULoggerImpl", this.logPrefix + " e(3) exception=" + thA.getMessage(), thA);
        return 0;
    }

    @Override // com.oplus.utrace.utils.ILogger
    public int i(String tag, String message, Throwable th) {
        Object objA;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            ISimpleLog iSimpleLog = this.simpleLog;
            if (iSimpleLog != null) {
                iSimpleLog.i(tag, message);
            }
            this.pendingLogCount++;
            objA = Unit.a;
        } catch (Throwable th2) {
            objA = kotlin.b.a(th2);
        }
        Throwable thA = Result.a(objA);
        if (thA == null) {
            return 0;
        }
        Log.d("UTrace.Sdk.HLog.ULoggerImpl", this.logPrefix + " i(3) exception=" + thA.getMessage(), thA);
        return 0;
    }

    @Override // com.oplus.utrace.utils.ILogger
    public int v(String tag, String message, Throwable th) {
        Object objA;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            ISimpleLog iSimpleLog = this.simpleLog;
            if (iSimpleLog != null) {
                iSimpleLog.v(tag, message);
            }
            this.pendingLogCount++;
            objA = Unit.a;
        } catch (Throwable th2) {
            objA = kotlin.b.a(th2);
        }
        Throwable thA = Result.a(objA);
        if (thA == null) {
            return 0;
        }
        Log.d("UTrace.Sdk.HLog.ULoggerImpl", this.logPrefix + " v(3) exception=" + thA.getMessage(), thA);
        return 0;
    }

    @Override // com.oplus.utrace.utils.ILogger
    public int w(String tag, String message, Throwable th) {
        Object objA;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            ISimpleLog iSimpleLog = this.simpleLog;
            if (iSimpleLog != null) {
                iSimpleLog.w(tag, message);
            }
            this.pendingLogCount++;
            objA = Unit.a;
        } catch (Throwable th2) {
            objA = kotlin.b.a(th2);
        }
        Throwable thA = Result.a(objA);
        if (thA == null) {
            return 0;
        }
        Log.d("UTrace.Sdk.HLog.ULoggerImpl", this.logPrefix + " w(3) exception=" + thA.getMessage(), thA);
        return 0;
    }

    @Override // com.oplus.utrace.utils.ILogger
    public int d(String tag, String message, Throwable th) {
        Object objA;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (!Logs.INSTANCE.getDebuggable()) {
            return 0;
        }
        try {
            ISimpleLog iSimpleLog = this.simpleLog;
            if (iSimpleLog != null) {
                iSimpleLog.d(tag, message);
            }
            this.pendingLogCount++;
            objA = Unit.a;
        } catch (Throwable th2) {
            objA = kotlin.b.a(th2);
        }
        Throwable thA = Result.a(objA);
        if (thA == null) {
            return 0;
        }
        Log.d("UTrace.Sdk.HLog.ULoggerImpl", this.logPrefix + " d(3) exception=" + thA.getMessage(), thA);
        return 0;
    }
}
