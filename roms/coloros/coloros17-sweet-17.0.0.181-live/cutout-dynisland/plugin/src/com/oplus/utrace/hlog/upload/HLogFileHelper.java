package com.oplus.utrace.hlog.upload;

import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import com.heytap.log.util.c;
import com.oplus.systemui.plugins.r8.C0349li;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.utrace.hlog.HLogConfigHelper;
import com.oplus.utrace.hlog.HLogFilesCollector;
import com.oplus.utrace.hlog.HLogReporter;
import com.oplus.utrace.hlog.HLogUtils;
import com.oplus.utrace.hlog.IHLogReporter;
import com.oplus.utrace.hlog.ULoggerImpl;
import com.oplus.utrace.hlog.UploadParams;
import com.oplus.utrace.hlog.d;
import com.oplus.utrace.sdk.IULogger;
import com.oplus.utrace.sdk.ULog;
import com.oplus.utrace.utils.Logs;
import com.oplus.utrace.utils.TraceUtil;
import com.oplus.utrace.utils.UtilsKt;
import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.b;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: loaded from: classes2.dex */
public final class HLogFileHelper {
    private static final String TAG = "UTrace.Sdk.HLogFileHelper";
    public static final HLogFileHelper INSTANCE = new HLogFileHelper();
    private static final InterfaceC0206ge logPrefix$delegate = a.b(new Function0<String>() { // from class: com.oplus.utrace.hlog.upload.HLogFileHelper$logPrefix$2
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return TraceUtil.generateLogPrefix$utrace_sdk_log_logRelease(HLogFileHelper.INSTANCE);
        }
    });

    private HLogFileHelper() {
    }

    @JvmStatic
    public static final Map<String, ParcelFileDescriptor> extractLogFilesFD(Bundle bundle, HLogReporter reporter) {
        Object objA;
        Map<String, ParcelFileDescriptor> mapE;
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final ArrayList arrayList = new ArrayList();
        if (bundle != null) {
            try {
                objA = bundle.getBundle(HLogFilesCollector.KEY_FILES);
            } catch (Throwable th) {
                objA = b.a(th);
            }
        } else {
            objA = null;
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.w(TAG, "collect file upload,extractLogFilesFD() exception=" + thA);
        } else {
            thA = null;
        }
        Bundle bundle2 = (Bundle) (objA instanceof Result.Failure ? null : objA);
        if (bundle2 == null || (mapE = UtilsKt.extractFdsFromBundle(bundle2, new Function2<String, Throwable, Unit>() { // from class: com.oplus.utrace.hlog.upload.HLogFileHelper$extractLogFilesFD$result$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, Throwable th2) {
                invoke2(str, th2);
                return Unit.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String fileName, Throwable exception) {
                Intrinsics.checkNotNullParameter(fileName, "fileName");
                Intrinsics.checkNotNullParameter(exception, "exception");
                Ref.ObjectRef<Throwable> objectRef2 = objectRef;
                if (objectRef2.element == null) {
                    objectRef2.element = exception;
                }
                arrayList.add(fileName);
            }
        })) == null) {
            mapE = kotlin.collections.a.E();
        }
        if (mapE.isEmpty() || !arrayList.isEmpty() || thA != null || objectRef.element != 0) {
            reporter.setExtras(new Pair("get_fd_failed_names", arrayList), new Pair("get_fd_names", mapE.keySet()), new Pair("get_fds_exception", thA), new Pair("get_fd_exception", objectRef.element)).report(IHLogReporter.Codes.RecvFds_150003_extract_fds, "extracted " + mapE.size() + ", failed " + arrayList.size());
        }
        return mapE;
    }

    @JvmStatic
    public static final Pair<List<File>, String> getLogFiles(String tag, UploadParams params) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(params, "params");
        IULogger mLogger$utrace_sdk_log_logRelease = ULog.INSTANCE.getMLogger$utrace_sdk_log_logRelease();
        ULoggerImpl uLoggerImpl = mLogger$utrace_sdk_log_logRelease instanceof ULoggerImpl ? (ULoggerImpl) mLogger$utrace_sdk_log_logRelease : null;
        String logFilePath$utrace_sdk_log_logRelease = uLoggerImpl != null ? uLoggerImpl.getLogFilePath$utrace_sdk_log_logRelease() : null;
        if (logFilePath$utrace_sdk_log_logRelease != null && !StringsKt.isBlank(logFilePath$utrace_sdk_log_logRelease)) {
            return getLogFiles(tag, params.getBeginTime(), params.getEndTime(), logFilePath$utrace_sdk_log_logRelease, params.getMaxFileSize());
        }
        Logs.INSTANCE.i(tag, INSTANCE.getLogPrefix() + " getLogFiles() logFilePath is null or blank");
        return new Pair<>(EmptyList.b, "logFilePath is null or blank");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getLogFiles$lambda$11(File file, String filename) {
        Intrinsics.checkNotNullExpressionValue(filename, "filename");
        if (filename.length() > 0) {
            for (String str : HLogUtils.INSTANCE.getDOG_EXT$utrace_sdk_log_logRelease()) {
                if (StringsKt__StringsJVMKt.endsWith$default(filename, str, false, 2, null)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getLogFiles$lambda$14(Function2 tmp0, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Number) tmp0.invoke(obj, obj2)).intValue();
    }

    private final String getLogPrefix() {
        return (String) logPrefix$delegate.getValue();
    }

    @JvmStatic
    public static final boolean onActionUploadNeedProxy(String tag, UploadParams params, Bundle resultBundle) {
        IHLogReporter reporter;
        IHLogReporter extras;
        Object objA;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(resultBundle, "resultBundle");
        boolean zIsLogEnabled$utrace_sdk_log_logRelease = HLogConfigHelper.INSTANCE.isLogEnabled$utrace_sdk_log_logRelease();
        String str = "pkg=" + params.getPushData().getTracePkg() + ",traceId=" + params.getTraceId();
        Logs logs = Logs.INSTANCE;
        StringBuilder sb = new StringBuilder();
        HLogFileHelper hLogFileHelper = INSTANCE;
        sb.append(hLogFileHelper.getLogPrefix());
        sb.append('[');
        sb.append(str);
        sb.append("] collect file upload,onActionUploadNeedProxy logEnabled:");
        sb.append(zIsLogEnabled$utrace_sdk_log_logRelease);
        logs.d(TAG, sb.toString());
        if (zIsLogEnabled$utrace_sdk_log_logRelease) {
            Pair<List<File>, String> logFiles = getLogFiles(tag, params);
            List<File> list = (List) logFiles.a();
            String str2 = (String) logFiles.b();
            if (logs.getDebuggable()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hLogFileHelper.getLogPrefix());
                sb2.append('[');
                sb2.append(str);
                sb2.append("] collect file upload,onActionUploadNeedProxy files=");
                ArrayList arrayList = new ArrayList(I6.W(list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((File) it.next()).getName());
                }
                sb2.append(arrayList);
                sb2.append(" msg=");
                sb2.append(str2);
                sb2.append(" params=");
                sb2.append(params);
                logs.d(tag, sb2.toString());
            }
            if (!list.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                ArrayList arrayList2 = new ArrayList();
                Throwable th = null;
                for (File file : list) {
                    try {
                        objA = ParcelFileDescriptor.open(file, 268435456);
                    } catch (Throwable th2) {
                        objA = b.a(th2);
                    }
                    Throwable thA = Result.a(objA);
                    if (thA != null) {
                        Logs.INSTANCE.w(tag, INSTANCE.getLogPrefix() + '[' + str + "] collect file upload,onActionUploadNeedProxy open fd exception=" + thA);
                        String name = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "file.name");
                        arrayList2.add(name);
                        if (th == null) {
                            th = thA;
                        }
                    }
                    if (objA instanceof Result.Failure) {
                        objA = null;
                    }
                    ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) objA;
                    if (parcelFileDescriptor != null) {
                        String name2 = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "file.name");
                        linkedHashMap.put(name2, parcelFileDescriptor);
                    }
                }
                if (!arrayList2.isEmpty() && (reporter = params.getReporter()) != null && (extras = reporter.setExtras(new Pair("open_failed_names", arrayList2))) != null) {
                    extras.report(IHLogReporter.Codes.SendFds_140002_open, "error opening log files: " + th);
                }
                Logs.INSTANCE.d(TAG, INSTANCE.getLogPrefix() + '[' + str + "] collect file upload,onActionUploadNeedProxy collect file result success filesSize=" + list.size());
                resultBundle.putLong("traceId", params.getTraceId());
                Bundle bundle = new Bundle();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    bundle.putParcelable((String) entry.getKey(), (ParcelFileDescriptor) entry.getValue());
                }
                Unit unit = Unit.a;
                resultBundle.putBundle(HLogFilesCollector.KEY_FILES, bundle);
                return true;
            }
            Logs.INSTANCE.i(tag, INSTANCE.getLogPrefix() + '[' + str + "] collect file upload,onActionUploadNeedProxy no log files");
            IHLogReporter reporter2 = params.getReporter();
            if (reporter2 != null) {
                reporter2.report(IHLogReporter.Codes.SendFds_140002_open, "no matching log files: " + str2);
            }
        } else {
            IHLogReporter reporter3 = params.getReporter();
            if (reporter3 != null) {
                reporter3.report(IHLogReporter.Codes.Receiver_130002_disabled, "isLogEnabled=false");
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00da  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e7  */
    @JvmStatic
    private static final Pair<List<File>, String> getLogFiles(String str, long j, long j2, String str2, long j3) throws ParseException {
        long jLongValue;
        Object objA;
        Boolean boolValueOf;
        SimpleDateFormat logFileTimeFormat$utrace_sdk_log_logRelease = HLogUtils.getLogFileTimeFormat$utrace_sdk_log_logRelease();
        try {
            jLongValue = j;
            try {
                Date date = logFileTimeFormat$utrace_sdk_log_logRelease.parse(logFileTimeFormat$utrace_sdk_log_logRelease.format(new Date(jLongValue)));
                objA = date != null ? Long.valueOf(date.getTime()) : null;
            } catch (Throwable th) {
                th = th;
                objA = b.a(th);
            }
        } catch (Throwable th2) {
            th = th2;
            jLongValue = j;
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.w(str, INSTANCE.getLogPrefix() + " getLogFiles() exception=" + thA);
        }
        if (objA instanceof Result.Failure) {
            objA = null;
        }
        Long l = (Long) objA;
        if (l != null) {
            jLongValue = l.longValue();
        }
        File fileC = c.c(str2);
        if (fileC == null) {
            Logs.INSTANCE.i(str, com.heytap.log.a.k(new StringBuilder(), INSTANCE.getLogPrefix(), " getLogFiles() can't access directory ", str2));
            return new Pair<>(EmptyList.b, com.heytap.log.a.B("can't access directory ", str2));
        }
        File[] fileArrListFiles = fileC.listFiles(new d(1));
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            ArrayList arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                if (jLongValue > 0 && j2 > 0) {
                    Intrinsics.checkNotNullExpressionValue(file, "file");
                    Date date2 = logFileTimeFormat$utrace_sdk_log_logRelease.parse(HLogUtils.extractFileTimeFromDogFile$utrace_sdk_log_logRelease(file));
                    if (date2 != null) {
                        long time = date2.getTime();
                        boolValueOf = Boolean.valueOf(jLongValue <= time && time <= j2);
                    } else {
                        boolValueOf = null;
                    }
                    if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                        if (j3 > 0) {
                            arrayList.add(file);
                        } else {
                            arrayList.add(file);
                        }
                    }
                } else if (j3 > 0 || file.length() <= j3) {
                    arrayList.add(file);
                }
            }
            return new Pair<>(L6.n0(arrayList, new C0349li(new Function2<File, File, Integer>() { // from class: com.oplus.utrace.hlog.upload.HLogFileHelper.getLogFiles.2
                @Override // kotlin.jvm.functions.Function2
                public final Integer invoke(File file2, File file3) {
                    return Integer.valueOf(Long.signum(file3.lastModified() - file2.lastModified()));
                }
            }, 1)), "");
        }
        Logs.INSTANCE.i(str, INSTANCE.getLogPrefix() + " getLogFiles() no log files");
        return new Pair<>(EmptyList.b, "no log files");
    }
}
