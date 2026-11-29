package com.oplus.utrace.hlog;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.log.INetAvailable;
import com.heytap.log.Logger;
import com.heytap.log.Settings;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Om;
import com.oplus.systemui.plugins.r8.T3;
import com.oplus.utrace.lib.HLogConst;
import com.oplus.utrace.lib.PackageNames;
import com.oplus.utrace.sdk.BuildConfig;
import com.oplus.utrace.sdk.UTraceApp;
import com.oplus.utrace.utils.Logs;
import com.oplus.utrace.utils.SafeHandlerThread;
import com.oplus.utrace.utils.TraceUtil;
import com.oplus.utrace.utils.UtilsKt;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class HLogUtils {
    private static final String[] DOG_EXT;
    private static final String HLOG_SO_DIR = "lib/arm64-v8a";
    private static final String HLOG_SO_NAME = "heytaplog";
    public static final String TAG = "UTrace.Sdk.HLogUtils";
    private static volatile Boolean canResolveReceiver;
    private static final Map<String, UploadFlag> defaultUploadFlags;
    private static volatile Boolean isPlugin;
    public static final HLogUtils INSTANCE = new HLogUtils();
    private static final InterfaceC0206ge logPrefix$delegate = kotlin.a.b(new Function0<String>() { // from class: com.oplus.utrace.hlog.HLogUtils$logPrefix$2
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return TraceUtil.generateLogPrefix$utrace_sdk_log_logRelease$default(null, 1, null);
        }
    });
    private static final AtomicBoolean libDirEnsured = new AtomicBoolean(false);
    private static final InterfaceC0206ge thread$delegate = kotlin.a.b(new Function0<SafeHandlerThread>() { // from class: com.oplus.utrace.hlog.HLogUtils$thread$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final SafeHandlerThread invoke() {
            return TraceUtil.newHandlerThread$utrace_sdk_log_logRelease(HLogUtils.TAG);
        }
    });

    static {
        UploadFlag uploadFlag = UploadFlag.NEED_PROXY;
        Pair pair = new Pair(PackageNames.SYSTEM_UI, uploadFlag);
        Pair pair2 = new Pair(PackageNames.LAUNCHER, uploadFlag);
        Pair pair3 = new Pair(PackageNames.SECONDARY_HOME, uploadFlag);
        Pair pair4 = new Pair(PackageNames.ASSISTANT_SCREEN, uploadFlag);
        UploadFlag uploadFlag2 = UploadFlag.CAN_UPLOAD;
        defaultUploadFlags = kotlin.collections.a.J(pair, pair2, pair3, pair4, new Pair("com.oplus.pantanal.ums", uploadFlag2), new Pair(PackageNames.METIS, uploadFlag2), new Pair(PackageNames.SCENE_SERVICE, uploadFlag2), new Pair("com.oplus.utrace", uploadFlag2), new Pair(PackageNames.UTRACE_MGR, uploadFlag));
        DOG_EXT = new String[]{".dog3", ".dog2", ".dog1"};
    }

    private HLogUtils() {
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [com.oplus.utrace.hlog.HLogUtils$buildLogger$idProvider$1] */
    @JvmStatic
    public static final Logger buildLogger(final Context context, final Om om, String logFilePath) {
        Object objA;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logFilePath, "logFilePath");
        Logs logs = Logs.INSTANCE;
        StringBuilder sb = new StringBuilder();
        HLogUtils hLogUtils = INSTANCE;
        sb.append(hLogUtils.getLogPrefix());
        sb.append(" buildLogger() context=");
        sb.append(context);
        sb.append(" logFilePath=");
        sb.append(logFilePath);
        logs.d(TAG, sb.toString());
        String str = om != null ? om.a : null;
        if (str == null || StringsKt.isBlank(str)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(hLogUtils.getLogPrefix());
            sb2.append(" buildLogger() ouid='");
            sb2.append(om != null ? om.a : null);
            sb2.append('\'');
            logs.w(TAG, sb2.toString());
            return null;
        }
        Pair pairGenerateFileNamePrefix$utrace_sdk_log_logRelease$default = TraceUtil.generateFileNamePrefix$utrace_sdk_log_logRelease$default(context, null, 2, null);
        String str2 = (String) pairGenerateFileNamePrefix$utrace_sdk_log_logRelease$default.a();
        String str3 = (String) pairGenerateFileNamePrefix$utrace_sdk_log_logRelease$default.b();
        StringBuilder sb3 = new StringBuilder();
        com.heytap.log.a.z(sb3, hLogUtils.getLogPrefix(), " buildLogger() processName=", str2, " namePrefix=");
        sb3.append(str3);
        logs.d(TAG, sb3.toString());
        T3 t3 = new T3(12);
        ?? r2 = new Settings.IOpenIdProvider() { // from class: com.oplus.utrace.hlog.HLogUtils$buildLogger$idProvider$1
            @Override // com.heytap.log.Settings.IOpenIdProvider
            public String getDuid() {
                Om om2 = om;
                String str4 = om2 != null ? om2.b : null;
                return str4 == null ? "" : str4;
            }

            @Override // com.heytap.log.Settings.IOpenIdProvider
            public String getGuid() {
                return "";
            }

            @Override // com.heytap.log.Settings.IOpenIdProvider
            public String getOuid() {
                Om om2 = om;
                String str4 = om2 != null ? om2.a : null;
                return str4 == null ? "" : str4;
            }
        };
        HLogConfigHelper hLogConfigHelper = HLogConfigHelper.INSTANCE;
        int logExpireDays$utrace_sdk_log_logRelease = hLogConfigHelper.getLogExpireDays$utrace_sdk_log_logRelease();
        long maxLogFileSizeMB$utrace_sdk_log_logRelease = hLogConfigHelper.getMaxLogFileSizeMB$utrace_sdk_log_logRelease();
        long maxLogFileTotalMB$utrace_sdk_log_logRelease = hLogConfigHelper.getMaxLogFileTotalMB$utrace_sdk_log_logRelease();
        try {
            Settings.Builder builder = new Settings.Builder(context, t3, r2);
            boolean setHLogDebug$utrace_sdk_log_logRelease = UTraceApp.INSTANCE.getSetHLogDebug$utrace_sdk_log_logRelease();
            Settings settings = builder.a;
            settings.p = setHLogDebug$utrace_sdk_log_logRelease;
            settings.i = 6;
            if (logExpireDays$utrace_sdk_log_logRelease < 3 || logExpireDays$utrace_sdk_log_logRelease > 30) {
                Log.e("HLog_Settings", "日志缓存时间至少3天,最长30天," + logExpireDays$utrace_sdk_log_logRelease + "天不合法");
            } else {
                settings.j = logExpireDays$utrace_sdk_log_logRelease;
            }
            builder.b(str3 + '_' + str2 + '_');
            builder.a.o = new INetAvailable() { // from class: com.oplus.utrace.hlog.f
                @Override // com.heytap.log.INetAvailable
                public final boolean b() {
                    return HLogUtils.buildLogger$lambda$12$lambda$10(context);
                }
            };
            Settings settingsA = builder.a();
            settingsA.b = logFilePath;
            com.heytap.log.util.f.a().f("log-nx-dir", logFilePath);
            settingsA.d = logFilePath;
            TextUtils.isEmpty(logFilePath);
            String str4 = defaultLogCachePath(context) + File.separator + str2;
            settingsA.c = str4;
            com.heytap.log.util.f.a().f("cache-nx-dir", str4);
            Logger logger = new Logger();
            logger.i(settingsA);
            objA = logger;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.w(TAG, INSTANCE.getLogPrefix() + " buildLogger() exception=" + thA, thA);
        }
        Logger logger2 = (Logger) (objA instanceof Result.Failure ? null : objA);
        Logs.INSTANCE.i(TAG, INSTANCE.getLogPrefix() + " buildLogger() logger=" + logger2 + " setHLogDebug=" + UTraceApp.INSTANCE.getSetHLogDebug$utrace_sdk_log_logRelease() + " logExpireDays=" + logExpireDays$utrace_sdk_log_logRelease + " maxLogFileSizeMB=" + maxLogFileSizeMB$utrace_sdk_log_logRelease + " maxLogFileTotalMB=" + maxLogFileTotalMB$utrace_sdk_log_logRelease);
        return logger2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildLogger$lambda$12$lambda$10(Context context) {
        Intrinsics.checkNotNullParameter(context, "$context");
        return isNeedNetAvailable(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String buildLogger$lambda$9() {
        return "";
    }

    @JvmStatic
    public static final String defaultLogCachePath(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = new StringBuilder();
        sb.append(defaultLogPath(context));
        return com.heytap.log.a.j(sb, File.separator, "cache");
    }

    @JvmStatic
    public static final String defaultLogPath(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir());
        return com.heytap.log.a.j(sb, File.separator, BuildConfig.FLAVOR);
    }

    @JvmStatic
    public static final String defaultLogUploadPath(Context context, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = new StringBuilder();
        sb.append(defaultLogPath(context));
        String str = File.separator;
        sb.append(str);
        sb.append("upload");
        sb.append(str);
        sb.append(j);
        return sb.toString();
    }

    @JvmStatic
    public static final void ensureLibraryDirectories$utrace_sdk_log_logRelease() {
        Object objA;
        Object objA2;
        boolean andSet = libDirEnsured.getAndSet(true);
        Logs logs = Logs.INSTANCE;
        StringBuilder sb = new StringBuilder();
        HLogUtils hLogUtils = INSTANCE;
        sb.append(hLogUtils.getLogPrefix());
        sb.append(" ensureLibraryDirectories() libDirEnsured=");
        sb.append(andSet);
        logs.d(TAG, sb.toString());
        if (andSet) {
            return;
        }
        try {
            ClassLoader classLoader = HLogUtils.class.getClassLoader();
            logs.d(TAG, hLogUtils.getLogPrefix() + " ensureLibraryDirectories() classLoader=" + classLoader);
            Field declaredField = BaseDexClassLoader.class.getDeclaredField("pathList");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(classLoader);
            String firstDexFileNameFromPathList = UtilsKt.getFirstDexFileNameFromPathList(obj);
            logs.d(TAG, hLogUtils.getLogPrefix() + " ensureLibraryDirectories() firstDexFileName=" + firstDexFileNameFromPathList);
            if (firstDexFileNameFromPathList != null && firstDexFileNameFromPathList.length() != 0) {
                Method declaredMethod = obj.getClass().getDeclaredMethod("addNativePath", Collection.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(obj, AbstractC0324kl.B(firstDexFileNameFromPathList.concat("!/lib/arm64-v8a")));
                Field declaredField2 = obj.getClass().getDeclaredField("nativeLibraryPathElements");
                declaredField2.setAccessible(true);
                Object obj2 = declaredField2.get(obj);
                logs.i(TAG, hLogUtils.getLogPrefix() + " ensureLibraryDirectories() nativeLibraryPathElements(after)=" + AbstractC0423o8.h(obj2 instanceof Object[] ? (Object[]) obj2 : null));
                objA = Unit.a;
                Throwable thA = Result.a(objA);
                if (thA != null) {
                    Logs.INSTANCE.w(TAG, INSTANCE.getLogPrefix() + " ensureLibraryDirectories() exception=" + thA.getMessage(), thA);
                }
                Logs logs2 = Logs.INSTANCE;
                if (logs2.getDebuggable()) {
                    HLogUtils hLogUtils2 = INSTANCE;
                    try {
                        System.loadLibrary(HLOG_SO_NAME);
                        logs2.d(TAG, hLogUtils2.getLogPrefix() + " ensureLibraryDirectories() try load heytaplog ok");
                        objA2 = Unit.a;
                    } catch (Throwable th) {
                        objA2 = kotlin.b.a(th);
                    }
                    Throwable thA2 = Result.a(objA2);
                    if (thA2 != null) {
                        Logs.INSTANCE.d(TAG, INSTANCE.getLogPrefix() + " ensureLibraryDirectories() try load heytaplog fails: " + thA2.getMessage(), thA2);
                    }
                }
            }
        } catch (Throwable th2) {
            objA = kotlin.b.a(th2);
        }
    }

    @JvmStatic
    public static final String extractFileTimeFromDogFile$utrace_sdk_log_logRelease(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "file.name");
        List listD = StringsKt.D((CharSequence) StringsKt.D(name, new String[]{"."}, 0, 6).get(0), new String[]{"_"}, 0, 6);
        int size = listD.size();
        return ((String) listD.get(size - 4)) + '-' + ((String) listD.get(size - 3)) + '-' + ((String) listD.get(size - 2)) + '-' + ((String) listD.get(size - 1));
    }

    @JvmStatic
    public static final SimpleDateFormat getLogFileTimeFormat$utrace_sdk_log_logRelease() {
        return new SimpleDateFormat("yyyy-MM-dd-HH");
    }

    private final String getLogPrefix() {
        return (String) logPrefix$delegate.getValue();
    }

    @JvmStatic
    public static final boolean isInPlugin() {
        Context applicationContext;
        if (isPlugin == null) {
            Context context = UTraceApp.mContext;
            ClassLoader classLoader = (context == null || (applicationContext = context.getApplicationContext()) == null) ? null : applicationContext.getClass().getClassLoader();
            ClassLoader classLoader2 = HLogUtils.class.getClassLoader();
            if (classLoader != null) {
                isPlugin = Boolean.valueOf(!classLoader.equals(classLoader2));
            }
            Logs.INSTANCE.d(TAG, INSTANCE.getLogPrefix() + " isInPlugin() isPlugin=" + isPlugin + " myLoader=" + classLoader2 + " appLoader=" + classLoader);
        }
        return Intrinsics.areEqual(isPlugin, Boolean.TRUE);
    }

    @JvmStatic
    private static final boolean isNeedNetAvailable(Context context) {
        String packageName = context.getPackageName();
        boolean z = !F2.Q(PackageNames.INSTANCE.getKEY_NEED_PROXY_APP(), packageName) && UtilsKt.isMainProcess(context);
        Logs.INSTANCE.d(TAG, "isNeedNetAvailable===name==" + packageName + "===ret=" + z);
        return z;
    }

    @JvmStatic
    public static final boolean resolveReceiver(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (canResolveReceiver == null) {
            List<ResolveInfo> listResolveReceivers = resolveReceivers(context);
            Logs logs = Logs.INSTANCE;
            if (logs.getDebuggable()) {
                logs.d(TAG, INSTANCE.getLogPrefix() + " resolveReceiver() resolvedList=" + listResolveReceivers);
            }
            canResolveReceiver = Boolean.valueOf(!listResolveReceivers.isEmpty());
        }
        return Intrinsics.areEqual(canResolveReceiver, Boolean.TRUE);
    }

    @JvmStatic
    private static final List<ResolveInfo> resolveReceivers(Context context) {
        Object objA;
        Intent intent = new Intent(HLogConst.PUSH_TO_UPLOAD_ACTION);
        intent.setPackage(context.getPackageName());
        try {
            objA = context.getPackageManager().queryBroadcastReceivers(intent, PackageManager.ResolveInfoFlags.of(128L));
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.d(TAG, INSTANCE.getLogPrefix() + " resolveReceivers() exception=" + thA.getMessage(), thA);
        }
        if (objA instanceof Result.Failure) {
            objA = null;
        }
        List<ResolveInfo> list = (List) objA;
        return list == null ? EmptyList.b : list;
    }

    public final String[] getDOG_EXT$utrace_sdk_log_logRelease() {
        return DOG_EXT;
    }

    public final Map<String, UploadFlag> getDefaultUploadFlags$utrace_sdk_log_logRelease() {
        return defaultUploadFlags;
    }

    public final SafeHandlerThread getThread$utrace_sdk_log_logRelease() {
        return (SafeHandlerThread) thread$delegate.getValue();
    }
}
