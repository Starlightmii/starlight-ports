package com.oplus.utrace.utils;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.log.a;
import com.oplus.systemui.livealert.classic.origin.d;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.L6;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: loaded from: classes.dex */
public final class UtilsKt {
    public static final String CORE_PROCESS_SUFFIX = ":utrace_core";
    private static final String TAG = "UTrace.Lib.Utils";
    private static final long TRANSFORM_LOG_WINDOW = 100;
    private static volatile Boolean isCoreProcess = null;
    private static volatile Boolean isMainProcess = null;
    private static long previousTransformLogWindow = 0;
    private static volatile String processName = "";
    private static final String DEX_FILE_NAME = getDexFileName();
    private static volatile String logSuffix = generateLogSuffix();

    public static final boolean checkIntent(Intent intent) {
        Object objA;
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            intent.getBooleanExtra("check_intent", false);
            objA = Boolean.TRUE;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            intent.replaceExtras((Bundle) null);
            Logs.INSTANCE.w(TAG, "checkIntent() exception=" + thA + " intent=" + intent);
        }
        Boolean bool = Boolean.FALSE;
        if (objA instanceof Result.Failure) {
            objA = bool;
        }
        return ((Boolean) objA).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f A[RETURN] */
    public static final int copyFileWithFD(File outFile, ParcelFileDescriptor parcelFd) throws Throwable {
        Throwable thA;
        Intrinsics.checkNotNullParameter(outFile, "outFile");
        Intrinsics.checkNotNullParameter(parcelFd, "parcelFd");
        if (outFile.exists()) {
            outFile.delete();
        }
        File parentFile = outFile.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        outFile.createNewFile();
        boolean z = false;
        try {
            FileInputStream fileInputStream = new FileInputStream(parcelFd.getFileDescriptor());
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(outFile);
                try {
                    try {
                        byte[] bArr = new byte[1024];
                        int i = 0;
                        while (true) {
                            int i2 = fileInputStream.read(bArr);
                            if (i2 <= 0) {
                                Unit unit = Unit.a;
                                fileOutputStream.close();
                                try {
                                    fileInputStream.close();
                                    return i;
                                } catch (Throwable th) {
                                    th = th;
                                    z = true;
                                    thA = Result.a(b.a(th));
                                    if (thA != null) {
                                        return -1;
                                    }
                                    if (z) {
                                        outFile.delete();
                                    }
                                    throw thA;
                                }
                            }
                            fileOutputStream.write(bArr, 0, i2);
                            i += i2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z = true;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            AbstractC0423o8.g(fileInputStream, th);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        AbstractC0423o8.g(fileOutputStream, th4);
                        throw th5;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
            thA = Result.a(b.a(th));
            if (thA != null) {
                return -1;
            }
            if (z) {
                outFile.delete();
            }
            throw thA;
        }
    }

    public static final Map<String, ParcelFileDescriptor> extractFdsFromBundle(Bundle bundle, Function2<? super String, ? super Throwable, Unit> failure) {
        Object objA;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(failure, "failure");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<String> setKeySet = bundle.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "bundle.keySet()");
        for (String fileName : setKeySet) {
            try {
                objA = Build.VERSION.SDK_INT > 33 ? (ParcelFileDescriptor) bundle.getParcelable(fileName, ParcelFileDescriptor.class) : (ParcelFileDescriptor) bundle.getParcelable(fileName);
            } catch (Throwable th) {
                objA = b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                Logs.INSTANCE.w(TAG, "extractFdsFromBundle() exception=" + thA, thA);
                Intrinsics.checkNotNullExpressionValue(fileName, "fileName");
                failure.invoke(fileName, thA);
            }
            if (objA instanceof Result.Failure) {
                objA = null;
            }
            ParcelFileDescriptor it = (ParcelFileDescriptor) objA;
            if (it != null) {
                Intrinsics.checkNotNullExpressionValue(fileName, "fileName");
                Intrinsics.checkNotNullExpressionValue(it, "it");
                linkedHashMap.put(fileName, it);
            }
        }
        Logs logs = Logs.INSTANCE;
        if (logs.getDebuggable()) {
            logs.d(TAG, "extractFdsFromBundle() result=" + linkedHashMap.keySet());
        }
        return linkedHashMap;
    }

    public static /* synthetic */ Map extractFdsFromBundle$default(Bundle bundle, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            function2 = new Function2<String, Throwable, Unit>() { // from class: com.oplus.utrace.utils.UtilsKt.extractFdsFromBundle.1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(String str, Throwable th) {
                    Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                    Intrinsics.checkNotNullParameter(th, "<anonymous parameter 1>");
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, Throwable th) {
                    invoke2(str, th);
                    return Unit.a;
                }
            };
        }
        return extractFdsFromBundle(bundle, function2);
    }

    private static final String generateLogSuffix() {
        String[] strArr = {DEX_FILE_NAME, processName, "2.0.48-f378a7d"};
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 3; i++) {
            String str = strArr[i];
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        String strG0 = L6.g0(arrayList, "|", null, null, null, 62);
        if (StringsKt.isBlank(strG0)) {
            strG0 = null;
        }
        if (strG0 == null) {
            return null;
        }
        return "[" + strG0 + ']';
    }

    public static final long getAppVersionCode(Context context, String pkgName) {
        Object objA;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        try {
            objA = Long.valueOf(context.getPackageManager().getPackageInfo(pkgName, 0).getLongVersionCode());
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.e(TAG, "getAppVersionCode: error:" + thA);
        }
        if (objA instanceof Result.Failure) {
            objA = 0L;
        }
        long jLongValue = ((Number) objA).longValue();
        Logs.INSTANCE.d(TAG, "getAppVersionCode pkgName:" + pkgName + " versionCode:" + jLongValue);
        return jLongValue;
    }

    public static final String getAppVersionName(Context context, String pkgName) {
        Object objA;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        try {
            objA = context.getPackageManager().getPackageInfo(pkgName, 0).versionName;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.e(TAG, "getAppVersionName: error:" + thA);
        }
        if (objA instanceof Result.Failure) {
            objA = null;
        }
        String str = (String) objA;
        if (str == null) {
            str = "unknown";
        }
        Logs.INSTANCE.d(TAG, a.h("getAppVersionName pkgName:", pkgName, " versionName:", str));
        return str;
    }

    public static final String getBaseName(File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "name");
        int iW = StringsKt.w('.', name);
        Integer numValueOf = Integer.valueOf(iW);
        if (iW <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            String name2 = file.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "name");
            String strSubstring = name2.substring(0, iIntValue);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            if (strSubstring != null) {
                return strSubstring;
            }
        }
        String name3 = file.getName();
        Intrinsics.checkNotNullExpressionValue(name3, "name");
        return name3;
    }

    private static final String getCurrentDexFileName() {
        try {
            Logs logs = Logs.INSTANCE;
            ClassLoader classLoader = logs.getClass().getClassLoader();
            if (logs.getDebuggable()) {
                logs.d(TAG, "getCurrentDexFileName() classLoader=" + classLoader);
            }
            Field declaredField = BaseDexClassLoader.class.getDeclaredField("pathList");
            declaredField.setAccessible(true);
            String firstDexFileNameFromPathList = getFirstDexFileNameFromPathList(declaredField.get(classLoader));
            if (logs.getDebuggable()) {
                logs.d(TAG, "getCurrentDexFileName() result=" + firstDexFileNameFromPathList);
            }
            return firstDexFileNameFromPathList;
        } catch (Throwable th) {
            Throwable thA = Result.a(b.a(th));
            if (thA == null) {
                return null;
            }
            Logs logs2 = Logs.INSTANCE;
            if (!logs2.getDebuggable()) {
                return null;
            }
            logs2.d(TAG, "getCurrentDexFileName() exception=" + thA.getMessage(), thA);
            return null;
        }
    }

    public static final String getDEX_FILE_NAME() {
        return DEX_FILE_NAME;
    }

    private static final String getDexFileName() {
        String name;
        String currentDexFileName = getCurrentDexFileName();
        if (currentDexFileName == null || (name = new File(currentDexFileName).getName()) == null) {
            return null;
        }
        if (!StringsKt__StringsJVMKt.endsWith$default(name, ".apk", false, 2, null)) {
            return name;
        }
        String strSubstring = name.substring(0, name.length() - 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a6  */
    public static final String getFirstDexFileNameFromPathList(Object obj) throws IllegalAccessException, NoSuchFieldException {
        String str;
        if (obj == null) {
            return null;
        }
        Field declaredField = obj.getClass().getDeclaredField("dexElements");
        declaredField.setAccessible(true);
        Object obj2 = declaredField.get(obj);
        Object[] objArr = obj2 instanceof Object[] ? (Object[]) obj2 : null;
        Logs logs = Logs.INSTANCE;
        if (logs.getDebuggable()) {
            logs.d(TAG, "getFirstDexFileNameFromPathList() dexElements=" + AbstractC0423o8.h(objArr));
        }
        if (objArr != null) {
            Intrinsics.checkNotNullParameter(objArr, "<this>");
            ArrayList destination = new ArrayList();
            Intrinsics.checkNotNullParameter(objArr, "<this>");
            Intrinsics.checkNotNullParameter(destination, "destination");
            int i = 0;
            for (Object obj3 : objArr) {
                if (obj3 != null) {
                    destination.add(obj3);
                }
            }
            int size = destination.size();
            while (i < size) {
                Object obj4 = destination.get(i);
                i++;
                Field declaredField2 = obj4.getClass().getDeclaredField("dexFile");
                declaredField2.setAccessible(true);
                Object obj5 = declaredField2.get(obj4);
                if (obj5 != null) {
                    Field declaredField3 = obj5.getClass().getDeclaredField("mFileName");
                    declaredField3.setAccessible(true);
                    Object obj6 = declaredField3.get(obj5);
                    str = obj6 instanceof String ? (String) obj6 : null;
                    if (str == null || !new File(str).isFile()) {
                        str = null;
                    }
                } else {
                    str = null;
                }
                if (str != null) {
                    return str;
                }
            }
        }
        return null;
    }

    public static final String getProcessName(Context context) {
        if (processName.length() == 0) {
            String processName2 = Application.getProcessName();
            Intrinsics.checkNotNullExpressionValue(processName2, "{\n            Applicatio…etProcessName()\n        }");
            processName = processName2;
            logSuffix = generateLogSuffix();
        }
        return processName;
    }

    public static final boolean isCoreProcess(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean bool = isCoreProcess;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zEndsWith$default = StringsKt__StringsJVMKt.endsWith$default(getProcessName(context), CORE_PROCESS_SUFFIX, false, 2, null);
        isCoreProcess = Boolean.valueOf(zEndsWith$default);
        return zEndsWith$default;
    }

    public static final boolean isMainProcess(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean bool = isMainProcess;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zAreEqual = Intrinsics.areEqual(getProcessName(context), context.getPackageName());
        isMainProcess = Boolean.valueOf(zAreEqual);
        return zAreEqual;
    }

    public static final boolean isSubButCoreProcess(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (isMainProcess(context) || isCoreProcess(context)) ? false : true;
    }

    public static final boolean isSubProcess(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return !isMainProcess(context);
    }

    public static final boolean isUserUnlocked() {
        return UserUnlockManager.INSTANCE.isUnlocked();
    }

    public static final Looper startNewLooper(String name, Looper defVal) {
        Object objA;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(defVal, "defVal");
        try {
            HandlerThread handlerThread = new HandlerThread(name);
            handlerThread.start();
            objA = handlerThread.getLooper();
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.e(TAG, "startNewLooper(" + name + "): " + thA);
        }
        Object obj = defVal;
        if (!(objA instanceof Result.Failure)) {
            obj = objA;
        }
        Looper looper = (Looper) obj;
        Intrinsics.checkNotNullExpressionValue(obj, "runCatching {\n        va…read=${it.thread}\")\n    }");
        return looper;
    }

    public static /* synthetic */ Looper startNewLooper$default(String str, Looper looper, int i, Object obj) {
        if ((i & 2) != 0) {
            looper = Looper.getMainLooper();
            Intrinsics.checkNotNullExpressionValue(looper, "getMainLooper()");
        }
        return startNewLooper(str, looper);
    }

    public static final <T> Future<T> submit(Handler handler, Callable<T> callable) {
        Intrinsics.checkNotNullParameter(handler, "<this>");
        Intrinsics.checkNotNullParameter(callable, "callable");
        CompletableFuture completableFuture = new CompletableFuture();
        if (!handler.post(new d(handler, completableFuture, callable, 15))) {
            completableFuture.completeExceptionally(new IllegalStateException("post() returns false"));
        }
        return completableFuture;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void submit$lambda$27(Handler this_submit, CompletableFuture future, Callable callable) {
        Object objA;
        Intrinsics.checkNotNullParameter(this_submit, "$this_submit");
        Intrinsics.checkNotNullParameter(future, "$future");
        Intrinsics.checkNotNullParameter(callable, "$callable");
        try {
            objA = Boolean.valueOf(future.complete(callable.call()));
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Log.d(TAG, "submit() exception=" + thA);
            future.completeExceptionally(thA);
        }
    }

    public static final void submitSafe(ExecutorService executorService, Runnable runnable) {
        Object objA;
        Intrinsics.checkNotNullParameter(executorService, "<this>");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        try {
            if (!executorService.isShutdown()) {
                executorService.submit(runnable);
            }
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Log.d(TAG, "submitSafe() exception=" + thA);
        }
    }

    public static final String transformLogMessage(String message, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
        String str = logSuffix;
        if (str != null) {
            if (!z) {
                long jCurrentTimeMillis = System.currentTimeMillis() / TRANSFORM_LOG_WINDOW;
                if (previousTransformLogWindow == jCurrentTimeMillis) {
                    str = null;
                } else {
                    previousTransformLogWindow = jCurrentTimeMillis;
                }
            }
            if (str != null) {
                String str2 = message + ' ' + str;
                if (str2 != null) {
                    return str2;
                }
            }
        }
        return message;
    }

    public static /* synthetic */ String transformLogMessage$default(String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return transformLogMessage(str, z);
    }
}
