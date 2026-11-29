package com.oplus.utrace.hlog;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import com.oplus.systemui.plugins.r8.AbstractC0266ij;
import com.oplus.systemui.plugins.r8.AbstractC0510rc;
import com.oplus.systemui.plugins.r8.C0151ef;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Om;
import com.oplus.utrace.lib.ConstValuesKt;
import com.oplus.utrace.lib.HLogConst;
import com.oplus.utrace.lib.SdkConfigConst;
import com.oplus.utrace.lib.SdkConfigData;
import com.oplus.utrace.sdk.IULogger;
import com.oplus.utrace.sdk.ULog;
import com.oplus.utrace.sdk.UTraceApp;
import com.oplus.utrace.sdk.internal.ISdkConfigListener;
import com.oplus.utrace.sdk.internal.SdkConfig;
import com.oplus.utrace.utils.Logs;
import com.oplus.utrace.utils.Providers;
import com.oplus.utrace.utils.SafeHandlerThread;
import com.oplus.utrace.utils.SharedPreferencesUtil;
import com.oplus.utrace.utils.TraceUtil;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.random.Random$Default;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class HLogConfigHelper implements ISdkConfigListener {
    private static final int CHECK_FILES_DEF_PRINT_CNT = 10;
    private static final int CHECK_FILES_MAX_PRINT_CNT = 24;
    private static final long DELAY_CHECK_FILES = 300000;
    private static final long DELAY_SDKCONFIG_CHANGED = 500;
    private static final String KEY_HLOG_CLOUD_CONFIG = "utrace_hlog_config_cloud";
    private static final String KEY_HLOG_CTRL = "key_hlog_ctrl_cache";
    private static final int MSG_CHECK_FILES = 103;
    private static final int MSG_SCHED_NEXT_QUERY = 102;
    private static final int MSG_SDKCONFIG_CHANGED = 104;
    private static final int MSG_START_QUERY_CONFIG = 101;
    private static final String TAG = "UTrace.Sdk.HLogConfigHelper";
    private static Om deviceIds;
    public static final HLogConfigHelper INSTANCE = new HLogConfigHelper();
    private static final C0151ef DELAY_RANGE = new C0151ef(2700000, 3300000);
    private static SdkConfigData.HLogCtrl localHLogCtrl = new SdkConfigData.HLogCtrl(false, 0, 0, 0, false, 0, 63, null);
    private static final InterfaceC0206ge logPrefix$delegate = kotlin.a.b(new Function0<String>() { // from class: com.oplus.utrace.hlog.HLogConfigHelper$logPrefix$2
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return TraceUtil.generateLogPrefix$utrace_sdk_log_logRelease$default(null, 1, null);
        }
    });
    private static volatile boolean running = true;
    private static final InterfaceC0206ge handler$delegate = kotlin.a.b(new Function0<HLogConfigHelper$handler$2.AnonymousClass1>() { // from class: com.oplus.utrace.hlog.HLogConfigHelper$handler$2
        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Type inference failed for: r0v0, types: [com.oplus.utrace.hlog.HLogConfigHelper$handler$2$1] */
        @Override // kotlin.jvm.functions.Function0
        public final AnonymousClass1 invoke() {
            Looper mainLooper;
            SafeHandlerThread commonThread = TraceUtil.INSTANCE.getCommonThread();
            if (commonThread == null || (mainLooper = commonThread.getLooper()) == null) {
                mainLooper = Looper.getMainLooper();
            }
            return new Handler(mainLooper) { // from class: com.oplus.utrace.hlog.HLogConfigHelper$handler$2.1
                @Override // android.os.Handler
                public void handleMessage(Message msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    switch (msg.what) {
                        case 101:
                        case 102:
                        case 104:
                            Context context = UTraceApp.mContext;
                            if (context != null) {
                                HLogConfigHelper.INSTANCE.doQueryHLogConfig(context);
                            }
                            break;
                        case 103:
                            Context context2 = UTraceApp.mContext;
                            if (context2 != null) {
                                HLogConfigHelper.INSTANCE.checkLogFiles(context2);
                            }
                            break;
                    }
                }
            };
        }
    });

    /* JADX INFO: renamed from: com.oplus.utrace.hlog.HLogConfigHelper$checkLogFiles$1, reason: invalid class name */
    public static final class AnonymousClass1 extends Lambda implements Function0<Unit> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int invoke$lambda$5$lambda$2(Function2 tmp0, Object obj, Object obj2) {
            Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
            return ((Number) tmp0.invoke(obj, obj2)).intValue();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object objA;
            HLogConfigHelper hLogConfigHelper = HLogConfigHelper.INSTANCE;
            try {
                List<Pair> listVisitLogFolder = hLogConfigHelper.visitLogFolder(HLogUtils.defaultLogPath(this.$context));
                if (listVisitLogFolder.isEmpty()) {
                    Logs.INSTANCE.i(HLogConfigHelper.TAG, hLogConfigHelper.getLogPrefix() + " checkLogFiles() no log files");
                } else {
                    int size = listVisitLogFolder.size();
                    Iterator it = listVisitLogFolder.iterator();
                    long jLongValue = 0;
                    while (it.hasNext()) {
                        jLongValue += ((Number) ((Pair) it.next()).d()).longValue();
                    }
                    ArrayList arrayList = new ArrayList(I6.W(listVisitLogFolder));
                    for (Pair pair : listVisitLogFolder) {
                        arrayList.add(new Triple(pair.c(), pair.d(), HLogUtils.extractFileTimeFromDogFile$utrace_sdk_log_logRelease((File) pair.c())));
                    }
                    List listN0 = L6.n0(arrayList, new c(new Function2<Triple<? extends File, ? extends Long, ? extends String>, Triple<? extends File, ? extends Long, ? extends String>, Integer>() { // from class: com.oplus.utrace.hlog.HLogConfigHelper$checkLogFiles$1$1$sortedFiles$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Integer invoke(Triple<? extends File, ? extends Long, ? extends String> triple, Triple<? extends File, ? extends Long, ? extends String> triple2) {
                            return invoke2((Triple<? extends File, Long, String>) triple, (Triple<? extends File, Long, String>) triple2);
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final Integer invoke2(Triple<? extends File, Long, String> triple, Triple<? extends File, Long, String> triple2) {
                            return Integer.valueOf(((String) triple.f()).compareTo((String) triple2.f()));
                        }
                    }, 0));
                    SimpleDateFormat logFileTimeFormat$utrace_sdk_log_logRelease = HLogUtils.getLogFileTimeFormat$utrace_sdk_log_logRelease();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String str = logFileTimeFormat$utrace_sdk_log_logRelease.format(new Date(jCurrentTimeMillis - ConstValuesKt.HOUR));
                    String str2 = logFileTimeFormat$utrace_sdk_log_logRelease.format(new Date(jCurrentTimeMillis));
                    ArrayList arrayList2 = new ArrayList();
                    int i = 0;
                    for (Object obj : listN0) {
                        int i2 = i + 1;
                        if (i < 0) {
                            H6.V();
                            throw null;
                        }
                        Triple triple = (Triple) obj;
                        if (i < 10 || i >= size - 10 || Intrinsics.areEqual(triple.f(), str2) || Intrinsics.areEqual(triple.f(), str)) {
                            arrayList2.add(obj);
                        }
                        i = i2;
                    }
                    int size2 = arrayList2.size();
                    List listSubList = arrayList2;
                    if (size2 > HLogConfigHelper.CHECK_FILES_MAX_PRINT_CNT) {
                        listSubList = arrayList2.subList(arrayList2.size() - HLogConfigHelper.CHECK_FILES_MAX_PRINT_CNT, arrayList2.size());
                    }
                    String strG0 = L6.g0(listSubList, ",", null, null, new Function1<Triple<? extends File, ? extends Long, ? extends String>, CharSequence>() { // from class: com.oplus.utrace.hlog.HLogConfigHelper$checkLogFiles$1$1$recentFiles$3
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ CharSequence invoke(Triple<? extends File, ? extends Long, ? extends String> triple2) {
                            return invoke2((Triple<? extends File, Long, String>) triple2);
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final CharSequence invoke2(Triple<? extends File, Long, String> it2) {
                            Intrinsics.checkNotNullParameter(it2, "it");
                            return "(" + ((File) it2.d()).getName() + ',' + ((Number) it2.e()).longValue() + ')';
                        }
                    }, 30);
                    Logs.INSTANCE.i(HLogConfigHelper.TAG, hLogConfigHelper.getLogPrefix() + " checkLogFiles() totalSize=" + jLongValue + '(' + (jLongValue / ConstValuesKt.MB) + "MB) logFiles.size=" + size + " recentFiles={" + strG0 + '}');
                }
                objA = Unit.a;
            } catch (Throwable th) {
                objA = kotlin.b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                Logs.INSTANCE.w(HLogConfigHelper.TAG, HLogConfigHelper.INSTANCE.getLogPrefix() + " checkLogFiles() exception=" + thA, thA);
            }
            HLogConfigHelper.INSTANCE.getHandler().sendEmptyMessageDelayed(103, ConstValuesKt.HOUR);
        }
    }

    private HLogConfigHelper() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkLogFiles(Context context) {
        TraceUtil.runSafeThread$utrace_sdk_log_logRelease(new AnonymousClass1(context));
    }

    private final void delayQueryConfig() {
        if (!running) {
            Logs.INSTANCE.i(TAG, getLogPrefix() + " delayQueryConfig() running=false");
            return;
        }
        Logs.INSTANCE.i(TAG, getLogPrefix() + " delayQueryConfig() sendEmptyMessageDelayed what = MSG_SCHED_NEXT_QUERY,delayMillis = HOUR");
        getHandler().removeMessages(104);
        getHandler().removeMessages(102);
        getHandler().sendEmptyMessageDelayed(102, ConstValuesKt.HOUR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doQueryHLogConfig(Context context) {
        Handler handler;
        Logs.INSTANCE.d(TAG, getLogPrefix() + " doQueryHLogConfig() context=" + context);
        SafeHandlerThread thread$utrace_sdk_log_logRelease = HLogUtils.INSTANCE.getThread$utrace_sdk_log_logRelease();
        if (thread$utrace_sdk_log_logRelease != null && (handler = thread$utrace_sdk_log_logRelease.getHandler()) != null) {
            handler.post(new a(0, context));
        }
        delayQueryConfig();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void doQueryHLogConfig$lambda$6(Context context) {
        Object objA;
        Intrinsics.checkNotNullParameter(context, "$context");
        HLogConfigHelper hLogConfigHelper = INSTANCE;
        SdkConfigData.HLogCtrl hLogCtrlQueryLogConfigBySetting = hLogConfigHelper.queryLogConfigBySetting(context);
        if (hLogCtrlQueryLogConfigBySetting != null && hLogCtrlQueryLogConfigBySetting.getHlogEnv() != -1 && localHLogCtrl.getHlogEnv() == hLogCtrlQueryLogConfigBySetting.getHlogEnv()) {
            hLogConfigHelper.handlerHLogConfig(hLogCtrlQueryLogConfigBySetting);
            return;
        }
        try {
            if (running) {
                SdkConfigData.HLogCtrl hLogCtrl = SdkConfig.INSTANCE.getHLogCtrl();
                if (hLogCtrl == null) {
                    hLogCtrl = hLogConfigHelper.queryLogConfigByProvider(context);
                }
                if (hLogCtrl != null) {
                    hLogConfigHelper.handlerHLogConfig(hLogCtrl);
                } else {
                    Logs.INSTANCE.i(TAG, hLogConfigHelper.getLogPrefix() + " doQueryHLogConfig() can't query log config");
                    Unit unit = Unit.a;
                }
            } else {
                Logs.INSTANCE.i(TAG, hLogConfigHelper.getLogPrefix() + " doQueryHLogConfig() running=false #2");
            }
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.e(TAG, INSTANCE.getLogPrefix() + " doQueryHLogConfig error: " + thA.getMessage());
        }
    }

    public static /* synthetic */ void getDELAY_RANGE$utrace_sdk_log_logRelease$annotations() {
    }

    public static /* synthetic */ long getDelayTime$utrace_sdk_log_logRelease$default(HLogConfigHelper hLogConfigHelper, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = System.currentTimeMillis();
        }
        return hLogConfigHelper.getDelayTime$utrace_sdk_log_logRelease(j);
    }

    private final String getHLogConfigInfo(Context context) {
        Result.Failure failureA;
        if (context != null) {
            try {
                String string = Settings.Secure.getString(context.getContentResolver(), KEY_HLOG_CLOUD_CONFIG);
                Logs.INSTANCE.i(TAG, "getHLogConfigInfo data=" + string);
                return string;
            } catch (Throwable th) {
                failureA = kotlin.b.a(th);
            }
        } else {
            failureA = null;
        }
        Throwable thA = Result.a(failureA);
        if (thA != null) {
            Logs.INSTANCE.e(TAG, "getHLogConfigInfo fail result=" + thA);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HLogConfigHelper$handler$2.AnonymousClass1 getHandler() {
        return (HLogConfigHelper$handler$2.AnonymousClass1) handler$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getLogPrefix() {
        return (String) logPrefix$delegate.getValue();
    }

    private final void handlerHLogConfig(SdkConfigData.HLogCtrl hLogCtrl) {
        IULogger mLogger$utrace_sdk_log_logRelease;
        boolean z = hLogCtrl.getLogEnabledV2() != localHLogCtrl.getLogEnabledV2();
        boolean z2 = hLogCtrl.getExpireDaysV2() != localHLogCtrl.getExpireDaysV2();
        Logs logs = Logs.INSTANCE;
        StringBuilder sb = new StringBuilder();
        sb.append(getLogPrefix());
        sb.append(" doQueryHLogConfig() result=");
        sb.append(hLogCtrl);
        sb.append(" enableChanged=");
        sb.append(z);
        sb.append(" hlog=");
        ULog uLog = ULog.INSTANCE;
        sb.append(uLog.getMLogger$utrace_sdk_log_logRelease());
        sb.append(" expireChanged=");
        sb.append(z2);
        logs.i(TAG, sb.toString());
        setLocalHLogCtrl(hLogCtrl);
        SharedPreferencesUtil.putString(KEY_HLOG_CTRL, localHLogCtrl.toJsonString(), true);
        if (z) {
            if (localHLogCtrl.getLogEnabledV2()) {
                initHLog();
                return;
            } else {
                releaseHLog();
                return;
            }
        }
        if (localHLogCtrl.getLogEnabledV2()) {
            if (z2 || (mLogger$utrace_sdk_log_logRelease = uLog.getMLogger$utrace_sdk_log_logRelease()) == null || !mLogger$utrace_sdk_log_logRelease.available()) {
                initHLog();
            }
        }
    }

    private final void initHLog() {
        Logs logs = Logs.INSTANCE;
        StringBuilder sb = new StringBuilder();
        sb.append(getLogPrefix());
        sb.append(" initHLog() enter. logger=");
        ULog uLog = ULog.INSTANCE;
        sb.append(uLog.getMLogger$utrace_sdk_log_logRelease());
        logs.d(TAG, sb.toString());
        ULog.releaseLogger$utrace_sdk_log_logRelease();
        Context context = UTraceApp.mContext;
        uLog.setMLogger$utrace_sdk_log_logRelease(context != null ? new ULoggerImpl(context) : null);
        logs.d(TAG, getLogPrefix() + " initHLog() exit. logger=" + uLog.getMLogger$utrace_sdk_log_logRelease());
    }

    private final SdkConfigData.HLogCtrl queryLogConfigByProvider(Context context) {
        Providers providers = Providers.INSTANCE;
        Bundle bundle = new Bundle();
        bundle.putString(HLogConst.KEY_MODULE_NAME, F2.S(",", new String[]{context.getPackageName(), UTraceApp.moduleName}));
        Iterator<T> it = INSTANCE.visitLogFolder(HLogUtils.defaultLogPath(context)).iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += ((Number) ((Pair) it.next()).d()).longValue();
        }
        bundle.putLong(HLogConst.KEY_SIZE, jLongValue);
        Logs logs = Logs.INSTANCE;
        StringBuilder sb = new StringBuilder();
        HLogConfigHelper hLogConfigHelper = INSTANCE;
        sb.append(hLogConfigHelper.getLogPrefix());
        sb.append(" queryLogConfigByProvider() extras=");
        sb.append(bundle);
        logs.d(TAG, sb.toString());
        Unit unit = Unit.a;
        Bundle bundleCallCoreProvider = providers.callCoreProvider(context, HLogConst.METHOD_GET_LOG_CONFIG, bundle);
        if (logs.getDebuggable()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(hLogConfigHelper.getLogPrefix());
            sb2.append(" queryLogConfigByProvider() result=(");
            sb2.append(bundleCallCoreProvider != null ? Integer.valueOf(bundleCallCoreProvider.size()) : null);
            sb2.append(')');
            sb2.append(bundleCallCoreProvider);
            logs.d(TAG, sb2.toString());
        }
        if (bundleCallCoreProvider != null) {
            if (bundleCallCoreProvider.isEmpty()) {
                bundleCallCoreProvider = null;
            }
            if (bundleCallCoreProvider != null) {
                if (bundleCallCoreProvider.containsKey(SdkConfigConst.KEY_IS_VALID) && !bundleCallCoreProvider.getBoolean(SdkConfigConst.KEY_IS_VALID, false)) {
                    bundleCallCoreProvider = null;
                }
                if (bundleCallCoreProvider != null) {
                    boolean z = bundleCallCoreProvider.getBoolean(HLogConst.KEY_LOG_ENABLED, false);
                    boolean z2 = bundleCallCoreProvider.getBoolean(HLogConst.KEY_LOG_ENABLED_V2, z);
                    int i = bundleCallCoreProvider.getInt(HLogConst.KEY_LOG_EXPIRE_DAYS, 0);
                    Integer numValueOf = Integer.valueOf(i);
                    if (i <= 0) {
                        numValueOf = null;
                    }
                    int iIntValue = numValueOf != null ? numValueOf.intValue() : 7;
                    int i2 = bundleCallCoreProvider.getInt(HLogConst.KEY_LOG_EXPIRE_DAYS_V2, iIntValue);
                    Integer numValueOf2 = Integer.valueOf(i2);
                    if (i2 <= 0) {
                        numValueOf2 = null;
                    }
                    int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 7;
                    int i3 = bundleCallCoreProvider.getInt(HLogConst.KEY_MAX_LOG_FILES_MB, 0);
                    Integer numValueOf3 = i3 > 0 ? Integer.valueOf(i3) : null;
                    int iIntValue3 = numValueOf3 != null ? numValueOf3.intValue() : HLogConst.DEFAULT_MAX_LOG_FILES_MB;
                    int i4 = bundleCallCoreProvider.getInt(HLogConst.KEY_HLOG_CONFIG_ENV, -1);
                    SdkConfigData.HLogCtrl hLogCtrl = new SdkConfigData.HLogCtrl(z, iIntValue, iIntValue3, 0, z2, iIntValue2, 8, null);
                    hLogCtrl.setHlogEnv(i4);
                    return hLogCtrl;
                }
            }
        }
        return null;
    }

    private final SdkConfigData.HLogCtrl queryLogConfigBySetting(Context context) {
        Object objA;
        try {
            JSONObject jSONObject = new JSONObject(INSTANCE.getHLogConfigInfo(context));
            boolean zOptBoolean = jSONObject.optBoolean(HLogConst.KEY_LOG_ENABLED);
            boolean zOptBoolean2 = jSONObject.optBoolean(HLogConst.KEY_LOG_ENABLED_V2);
            int iOptInt = jSONObject.optInt(HLogConst.KEY_LOG_EXPIRE_DAYS);
            Integer numValueOf = Integer.valueOf(iOptInt);
            if (iOptInt <= 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : 7;
            int iOptInt2 = jSONObject.optInt(HLogConst.KEY_LOG_EXPIRE_DAYS_V2);
            Integer numValueOf2 = Integer.valueOf(iOptInt2);
            if (iOptInt2 <= 0) {
                numValueOf2 = null;
            }
            int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 7;
            int iOptInt3 = jSONObject.optInt(HLogConst.KEY_MAX_LOG_FILES_MB);
            Integer numValueOf3 = Integer.valueOf(iOptInt3);
            if (iOptInt3 <= 0) {
                numValueOf3 = null;
            }
            int iIntValue3 = numValueOf3 != null ? numValueOf3.intValue() : HLogConst.DEFAULT_MAX_LOG_FILES_MB;
            int iOptInt4 = jSONObject.optInt(HLogConst.KEY_HLOG_CONFIG_ENV, -1);
            SdkConfigData.HLogCtrl hLogCtrl = new SdkConfigData.HLogCtrl(zOptBoolean, iIntValue, iIntValue3, 0, zOptBoolean2, iIntValue2, 8, null);
            hLogCtrl.setHlogEnv(iOptInt4);
            objA = hLogCtrl;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.i(TAG, INSTANCE.getLogPrefix() + " queryLogConfigBySetting() fail:" + thA.getMessage());
        }
        return null;
    }

    private final void releaseHLog() {
        Logs.INSTANCE.d(TAG, getLogPrefix() + " releaseHLog() logger=" + ULog.INSTANCE.getMLogger$utrace_sdk_log_logRelease());
        ULog.releaseLogger$utrace_sdk_log_logRelease();
    }

    private final void setLocalHLogCtrl(SdkConfigData.HLogCtrl hLogCtrl) {
        localHLogCtrl = hLogCtrl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Pair<File, Long>> visitLogFolder(String str) {
        File[] fileArrListFiles;
        File file = new File(str);
        if (!file.exists()) {
            file = null;
        }
        if (file == null || (fileArrListFiles = file.listFiles(new b())) == null) {
            return EmptyList.b;
        }
        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
        for (File file2 : fileArrListFiles) {
            arrayList.add(new Pair(file2, Long.valueOf(file2.length())));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean visitLogFolder$lambda$26(File file) {
        if (file.isFile()) {
            for (String str : HLogUtils.INSTANCE.getDOG_EXT$utrace_sdk_log_logRelease()) {
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "file.name");
                if (StringsKt__StringsJVMKt.endsWith$default(name, str, false, 2, null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final C0151ef getDELAY_RANGE$utrace_sdk_log_logRelease() {
        return DELAY_RANGE;
    }

    public final long getDelayTime$utrace_sdk_log_logRelease(long j) {
        long j2 = 2699999 + j;
        long j3 = j2 - (j2 % ConstValuesKt.HOUR);
        C0151ef c0151ef = DELAY_RANGE;
        Random$Default random = AbstractC0266ij.b;
        Intrinsics.checkNotNullParameter(c0151ef, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        try {
            return (j3 + AbstractC0510rc.v(random, c0151ef)) - j;
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    public final Om getDeviceIds$utrace_sdk_log_logRelease() {
        return deviceIds;
    }

    public final SdkConfigData.HLogCtrl getLocalHLogCtrl$utrace_sdk_log_logRelease() {
        return localHLogCtrl;
    }

    public final int getLogExpireDays$utrace_sdk_log_logRelease() {
        return localHLogCtrl.getExpireDaysV2();
    }

    public final int getMaxLogFileSizeMB$utrace_sdk_log_logRelease() {
        return localHLogCtrl.getMaxLogFileSizeMB();
    }

    public final int getMaxLogFileTotalMB$utrace_sdk_log_logRelease() {
        return localHLogCtrl.getMaxLogFilesMB();
    }

    public final String handleModuleName(String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        return (String) L6.h0(StringsKt.D(moduleName, new String[]{"."}, 0, 6));
    }

    public final boolean isLogEnabled$utrace_sdk_log_logRelease() {
        return localHLogCtrl.getLogEnabledV2();
    }

    public final void loadHLogConfigFromSp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SdkConfigData.HLogCtrl.Companion companion = SdkConfigData.HLogCtrl.Companion;
        String string = SharedPreferencesUtil.getString(KEY_HLOG_CTRL);
        if (string == null) {
            string = "";
        }
        SdkConfigData.HLogCtrl hLogCtrlFromJsonString = companion.fromJsonString(string);
        if (hLogCtrlFromJsonString == null) {
            boolean z = SharedPreferencesUtil.getBoolean(HLogConst.KEY_LOG_ENABLED);
            int i = SharedPreferencesUtil.getInt(HLogConst.KEY_LOG_EXPIRE_DAYS);
            if (i <= 0) {
                i = 7;
            }
            int i2 = i;
            hLogCtrlFromJsonString = new SdkConfigData.HLogCtrl(z, i2, SharedPreferencesUtil.getInt(HLogConst.KEY_MAX_LOG_FILES_MB), 0, z, i2, 8, null);
        }
        setLocalHLogCtrl(hLogCtrlFromJsonString);
        Logs.INSTANCE.i(TAG, getLogPrefix() + " loadHLogConfigFromSp() hLogCtrl=" + localHLogCtrl);
    }

    @Override // com.oplus.utrace.sdk.internal.ISdkConfigListener
    public void onSdkConfigChange() {
        Logs logs = Logs.INSTANCE;
        if (logs.getDebuggable()) {
            logs.d(TAG, "onSdkConfigChange() running=" + running);
        }
        if (running) {
            getHandler().removeMessages(104);
            getHandler().sendEmptyMessageDelayed(104, DELAY_SDKCONFIG_CHANGED);
        }
    }

    public final void queryHLogConfig(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getApplicationContext() != null) {
            Logs.INSTANCE.d(TAG, getLogPrefix() + " queryHLogConfig() call doQueryHLogConfig() now");
            doQueryHLogConfig(context);
        } else {
            Logs.INSTANCE.d(TAG, getLogPrefix() + " queryHLogConfig() send MSG_START_QUERY_CONFIG");
            getHandler().sendEmptyMessage(101);
        }
        SdkConfig.INSTANCE.setListener(this);
        getHandler().sendEmptyMessageDelayed(103, 300000L);
    }

    public final void release() {
        Logs.INSTANCE.i(TAG, getLogPrefix() + " release()");
        running = false;
        getHandler().removeMessages(101);
        getHandler().removeMessages(102);
        getHandler().removeMessages(104);
        getHandler().removeMessages(103);
    }

    public final void setDeviceIds$utrace_sdk_log_logRelease(Om om) {
        deviceIds = om;
    }
}
