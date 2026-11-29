package com.oplus.utrace.hlog;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.util.LruCache;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.utrace.lib.HLogConst;
import com.oplus.utrace.sdk.IULogger;
import com.oplus.utrace.sdk.IUploadListener;
import com.oplus.utrace.sdk.ULog;
import com.oplus.utrace.sdk.UTraceApp;
import com.oplus.utrace.utils.Logs;
import com.oplus.utrace.utils.Providers;
import com.oplus.utrace.utils.SafeHandlerThread;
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
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: loaded from: classes.dex */
public final class HLogReceiver extends BroadcastReceiver {
    private static final String TAG = "UTrace.Sdk.HLogReceiver";
    public static final Companion Companion = new Companion(null);
    private static LruCache<String, UploadParams> receivedMessages = new LruCache<>(4);
    private static final InterfaceC0206ge logPrefix$delegate = kotlin.a.b(new Function0<String>() { // from class: com.oplus.utrace.hlog.HLogReceiver$Companion$logPrefix$2
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return TraceUtil.generateLogPrefix$utrace_sdk_log_logRelease(HLogReceiver.Companion);
        }
    });

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:52:0x00da  */
        /* JADX WARN: Code duplicated, block: B:57:0x00e7  */
        private final Pair<List<File>, String> getLogFiles(long j, long j2, String str, long j3) throws ParseException {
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
                    objA = kotlin.b.a(th);
                }
            } catch (Throwable th2) {
                th = th2;
                jLongValue = j;
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                Logs.INSTANCE.w(HLogReceiver.TAG, HLogReceiver.Companion.getLogPrefix() + " getLogFiles() exception=" + thA);
            }
            if (objA instanceof Result.Failure) {
                objA = null;
            }
            Long l = (Long) objA;
            if (l != null) {
                jLongValue = l.longValue();
            }
            File fileC = com.heytap.log.util.c.c(str);
            if (fileC == null) {
                Logs.INSTANCE.i(HLogReceiver.TAG, com.heytap.log.a.k(new StringBuilder(), getLogPrefix(), " getLogFiles() can't access directory ", str));
                return new Pair<>(EmptyList.b, com.heytap.log.a.B("can't access directory ", str));
            }
            File[] fileArrListFiles = fileC.listFiles(new d(0));
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                Logs.INSTANCE.i(HLogReceiver.TAG, getLogPrefix() + " getLogFiles() no log files");
                return new Pair<>(EmptyList.b, "no log files");
            }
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
            return new Pair<>(L6.n0(arrayList, new c(new Function2<File, File, Integer>() { // from class: com.oplus.utrace.hlog.HLogReceiver$Companion$getLogFiles$2
                @Override // kotlin.jvm.functions.Function2
                public final Integer invoke(File file2, File file3) {
                    return Integer.valueOf(Long.signum(file3.lastModified() - file2.lastModified()));
                }
            }, 1)), "");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean getLogFiles$lambda$4(File file, String filename) {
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
        public static final int getLogFiles$lambda$7(Function2 tmp0, Object obj, Object obj2) {
            Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
            return ((Number) tmp0.invoke(obj, obj2)).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getLogPrefix() {
            return (String) HLogReceiver.logPrefix$delegate.getValue();
        }

        private final synchronized HLogReceiver registerReceiver(Context context) {
            if (UtilsKt.isSubProcess(context)) {
                return null;
            }
            HLogReceiver hLogReceiver = new HLogReceiver();
            hLogReceiver.register$utrace_sdk_log_logRelease(context);
            return hLogReceiver;
        }

        public final HLogReceiver register$utrace_sdk_log_logRelease(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (UTraceApp.inSeedlingPlugin || UTraceApp.isRegisHLogReceiver) {
                return registerReceiver(context);
            }
            return null;
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Pair<List<File>, String> getLogFiles(UploadParams uploadParams) {
            IULogger mLogger$utrace_sdk_log_logRelease = ULog.INSTANCE.getMLogger$utrace_sdk_log_logRelease();
            ULoggerImpl uLoggerImpl = mLogger$utrace_sdk_log_logRelease instanceof ULoggerImpl ? (ULoggerImpl) mLogger$utrace_sdk_log_logRelease : null;
            String logFilePath$utrace_sdk_log_logRelease = uLoggerImpl != null ? uLoggerImpl.getLogFilePath$utrace_sdk_log_logRelease() : null;
            if (logFilePath$utrace_sdk_log_logRelease != null && !StringsKt.isBlank(logFilePath$utrace_sdk_log_logRelease)) {
                return getLogFiles(uploadParams.getBeginTime(), uploadParams.getEndTime(), logFilePath$utrace_sdk_log_logRelease, uploadParams.getMaxFileSize());
            }
            Logs.INSTANCE.i(HLogReceiver.TAG, getLogPrefix() + " getLogFiles() logFilePath is null or blank");
            return new Pair<>(EmptyList.b, "logFilePath is null or blank");
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UploadFlag.values().length];
            try {
                iArr[UploadFlag.NO_UPLOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UploadFlag.CAN_UPLOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UploadFlag.NEED_PROXY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void onActionUpload(Context context, Intent intent) {
        UploadParams uploadParamsFrom = UploadParams.Companion.from(intent);
        Logs logs = Logs.INSTANCE;
        StringBuilder sb = new StringBuilder();
        Companion companion = Companion;
        sb.append(companion.getLogPrefix());
        sb.append(" onActionUpload() uploadParams=");
        sb.append(uploadParamsFrom);
        sb.append(" this=");
        sb.append(this);
        logs.i(TAG, sb.toString());
        HLogReporter pushData = new HLogReporter().setPushData(uploadParamsFrom.getPushData());
        uploadParamsFrom.setReporter(pushData);
        IHLogReporter reporter = uploadParamsFrom.getReporter();
        if (reporter != null) {
            reporter.report(IHLogReporter.Codes.Receiver_130005_onreceive, uploadParamsFrom.getPushData().getTracePkg() + " onReceive params=" + uploadParamsFrom);
        }
        boolean zIsLogEnabled$utrace_sdk_log_logRelease = HLogConfigHelper.INSTANCE.isLogEnabled$utrace_sdk_log_logRelease();
        logs.d(TAG, companion.getLogPrefix() + " onActionUpload() logEnabled:" + zIsLogEnabled$utrace_sdk_log_logRelease);
        if (!zIsLogEnabled$utrace_sdk_log_logRelease) {
            pushData.report(IHLogReporter.Codes.Receiver_130002_disabled, "isLogEnabled=false");
            return;
        }
        UploadParams uploadParams = receivedMessages.get(uploadParamsFrom.toKey());
        if (uploadParams != null) {
            if (SystemClock.elapsedRealtime() - uploadParams.getCreateTime() > 1000) {
                uploadParams = null;
            }
            if (uploadParams != null) {
                logs.d(TAG, companion.getLogPrefix() + " onActionUpload() duplicated upload message. previous=" + uploadParams);
                StringBuilder sb2 = new StringBuilder("previously created ");
                sb2.append(SystemClock.elapsedRealtime() - uploadParams.getCreateTime());
                sb2.append("ms ago");
                pushData.report(IHLogReporter.Codes.Receiver_130003_duplicated, sb2.toString());
                return;
            }
        }
        receivedMessages.put(uploadParamsFrom.toKey(), uploadParamsFrom);
        int i = WhenMappings.$EnumSwitchMapping$0[uploadParamsFrom.getUploadFlag().ordinal()];
        if (i == 2) {
            onActionUploadDirectUpload(uploadParamsFrom);
        } else {
            if (i != 3) {
                return;
            }
            onActionUploadNeedProxy(context, uploadParamsFrom);
        }
    }

    private final void onActionUploadDirectUpload(final UploadParams uploadParams) {
        IULogger mLogger$utrace_sdk_log_logRelease = ULog.INSTANCE.getMLogger$utrace_sdk_log_logRelease();
        if (mLogger$utrace_sdk_log_logRelease == null) {
            Logs.INSTANCE.w(TAG, Companion.getLogPrefix() + " onActionUpload() mLogger is null. this=" + this);
            IHLogReporter reporter = uploadParams.getReporter();
            if (reporter != null) {
                reporter.report(IHLogReporter.Codes.Receiver_130002_disabled, "logger==null");
                return;
            }
            return;
        }
        Companion companion = Companion;
        Pair logFiles = companion.getLogFiles(uploadParams);
        List<? extends File> list = (List) logFiles.a();
        String str = (String) logFiles.b();
        Logs logs = Logs.INSTANCE;
        if (logs.getDebuggable()) {
            StringBuilder sb = new StringBuilder();
            sb.append(companion.getLogPrefix());
            sb.append(" onActionUploadDirectUpload() files=");
            ArrayList arrayList = new ArrayList(I6.W(list));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((File) it.next()).getName());
            }
            sb.append(arrayList);
            sb.append(" msg=");
            sb.append(str);
            logs.d(TAG, sb.toString());
        }
        IHLogReporter reporter2 = uploadParams.getReporter();
        if (reporter2 != null) {
            reporter2.setLogFiles(list);
        }
        Logs.INSTANCE.i(TAG, Companion.getLogPrefix() + " 通过广播收集日志，开始发起日志上传，onActionUpload() invoke logger.upload() with uploadParams=" + uploadParams + " this=" + this);
        mLogger$utrace_sdk_log_logRelease.upload(uploadParams.getPushData().getRawContent(), new IUploadListener() { // from class: com.oplus.utrace.hlog.HLogReceiver.onActionUploadDirectUpload.2
            @Override // com.oplus.utrace.sdk.IUploadListener
            public void onUploadFail(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                IHLogReporter reporter3 = uploadParams.getReporter();
                if (reporter3 != null) {
                    reporter3.report(IHLogReporter.Codes.Receiver_130004_upload_fail, message);
                }
            }

            @Override // com.oplus.utrace.sdk.IUploadListener
            public void onUploadSuccess(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                IHLogReporter reporter3 = uploadParams.getReporter();
                if (reporter3 != null) {
                    reporter3.report(IHLogReporter.Codes.Receiver_130000_upload_succ, message);
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v29, types: [T, android.net.Uri] */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, android.net.Uri] */
    private final void onActionUploadNeedProxy(final Context context, final UploadParams uploadParams) {
        Handler handler;
        IHLogReporter reporter;
        IHLogReporter extras;
        Object objA;
        IHLogReporter extras2;
        if (context == null) {
            Logs.INSTANCE.i(TAG, Companion.getLogPrefix() + " onActionUploadNeedProxy() context=null");
            IHLogReporter reporter2 = uploadParams.getReporter();
            if (reporter2 != null) {
                reporter2.report(IHLogReporter.Codes.SendFds_140001_resolve, "context==null");
                return;
            }
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        HLogFilesCollector.Companion companion = HLogFilesCollector.Companion;
        ?? ResolveLogCollectorUri$utrace_sdk_log_logRelease = companion.resolveLogCollectorUri$utrace_sdk_log_logRelease(context, uploadParams.getSendFrom());
        objectRef.element = ResolveLogCollectorUri$utrace_sdk_log_logRelease;
        if (ResolveLogCollectorUri$utrace_sdk_log_logRelease == 0) {
            Logs logs = Logs.INSTANCE;
            StringBuilder sb = new StringBuilder();
            Companion companion2 = Companion;
            sb.append(companion2.getLogPrefix());
            sb.append(" onActionUploadNeedProxy() collectorUri=null");
            logs.w(TAG, sb.toString());
            IHLogReporter reporter3 = uploadParams.getReporter();
            if (reporter3 != null) {
                reporter3.report(IHLogReporter.Codes.SendFds_140001_resolve, "collectorUri==null sendFrom=" + uploadParams.getSendFrom());
            }
            objectRef.element = companion.getUmsHLogFileUploadUri();
            logs.w(TAG, companion2.getLogPrefix() + " onActionUploadNeedProxy getHLogUri=" + objectRef.element);
            if (objectRef.element == 0) {
                return;
            }
        }
        Companion companion3 = Companion;
        Pair logFiles = companion3.getLogFiles(uploadParams);
        List<? extends File> list = (List) logFiles.a();
        String str = (String) logFiles.b();
        Logs logs2 = Logs.INSTANCE;
        if (logs2.getDebuggable()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(companion3.getLogPrefix());
            sb2.append(" onActionUploadNeedProxy() files=");
            ArrayList arrayList = new ArrayList(I6.W(list));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((File) it.next()).getName());
            }
            sb2.append(arrayList);
            sb2.append(" msg=");
            sb2.append(str);
            sb2.append(" params=");
            sb2.append(uploadParams);
            logs2.d(TAG, sb2.toString());
        }
        IHLogReporter reporter4 = uploadParams.getReporter();
        if (reporter4 != null && (extras2 = reporter4.setExtras(new Pair("collector_uri", objectRef.element))) != null) {
            extras2.setLogFiles(list);
        }
        if (list.isEmpty()) {
            Logs.INSTANCE.i(TAG, Companion.getLogPrefix() + " onActionUploadNeedProxy() no log files");
            IHLogReporter reporter5 = uploadParams.getReporter();
            if (reporter5 != null) {
                reporter5.report(IHLogReporter.Codes.SendFds_140002_open, "no matching log files: " + str);
                return;
            }
            return;
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList();
        Throwable th = null;
        for (File file : list) {
            try {
                objA = ParcelFileDescriptor.open(file, 268435456);
            } catch (Throwable th2) {
                objA = kotlin.b.a(th2);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                Logs.INSTANCE.w(TAG, Companion.getLogPrefix() + " onActionUploadNeedProxy() open fd exception=" + thA);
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
        if (!arrayList2.isEmpty() && (reporter = uploadParams.getReporter()) != null && (extras = reporter.setExtras(new Pair("open_failed_names", arrayList2))) != null) {
            extras.report(IHLogReporter.Codes.SendFds_140002_open, "error opening log files: " + th);
        }
        final Bundle bundle = new Bundle();
        bundle.putLong("traceId", uploadParams.getTraceId());
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            bundle2.putParcelable((String) entry.getKey(), (ParcelFileDescriptor) entry.getValue());
        }
        Unit unit = Unit.a;
        bundle.putBundle(HLogFilesCollector.KEY_FILES, bundle2);
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.oplus.utrace.hlog.HLogReceiver$onActionUploadNeedProxy$actionCall$1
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
                Object objA2;
                IHLogReporter extras3;
                Context context2 = context;
                Ref.ObjectRef<Uri> objectRef2 = objectRef;
                Bundle bundle3 = bundle;
                UploadParams uploadParams2 = uploadParams;
                Map<String, ParcelFileDescriptor> map = linkedHashMap;
                try {
                    Bundle bundleUnstableProviderCall$default = Providers.unstableProviderCall$default(Providers.INSTANCE, context2, objectRef2.element, HLogFilesCollector.METHOD_RECV_FILES, null, bundle3, 8, null);
                    IHLogReporter reporter6 = uploadParams2.getReporter();
                    objA2 = null;
                    if (reporter6 != null && (extras3 = reporter6.setExtras(new Pair("send_fds", map.keySet()))) != null) {
                        IHLogReporter.Codes codes = IHLogReporter.Codes.SendFds_140000_send;
                        StringBuilder sb3 = new StringBuilder("result=");
                        sb3.append(bundleUnstableProviderCall$default != null ? Integer.valueOf(bundleUnstableProviderCall$default.size()) : null);
                        sb3.append('|');
                        sb3.append(bundleUnstableProviderCall$default);
                        extras3.report(codes, sb3.toString());
                        objA2 = Unit.a;
                    }
                } catch (Throwable th3) {
                    objA2 = kotlin.b.a(th3);
                }
                UploadParams uploadParams3 = uploadParams;
                Throwable thA2 = Result.a(objA2);
                if (thA2 != null) {
                    Logs.INSTANCE.w("UTrace.Sdk.HLogReceiver", HLogReceiver.Companion.getLogPrefix() + " onActionUploadNeedProxy() provider call exception=" + thA2, thA2);
                    IHLogReporter reporter7 = uploadParams3.getReporter();
                    if (reporter7 != null) {
                        reporter7.report(IHLogReporter.Codes.SendFds_140003_call, "invoke call() exception: " + thA2);
                    }
                }
            }
        };
        if (!uploadParams.getSimFdTimeout()) {
            function0.invoke();
            return;
        }
        Logs.INSTANCE.d(TAG, Companion.getLogPrefix() + " onActionUploadNeedProxy() simulate fd timeout");
        SafeHandlerThread commonThread = TraceUtil.INSTANCE.getCommonThread();
        if (commonThread == null || (handler = commonThread.getHandler()) == null) {
            return;
        }
        handler.postDelayed(new a(1, function0), HLogUploaderTaskKt.DELAY_UPLOAD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActionUploadNeedProxy$lambda$15(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            Logs.INSTANCE.d(TAG, Companion.getLogPrefix() + " onReceive intent is null");
            new HLogReporter().report(IHLogReporter.Codes.Receiver_130001_invalid_message, "intent==null");
            return;
        }
        if (!UtilsKt.checkIntent(intent)) {
            new HLogReporter().report(IHLogReporter.Codes.Receiver_130001_invalid_message, "check intent fail");
            return;
        }
        Logs logs = Logs.INSTANCE;
        StringBuilder sb = new StringBuilder();
        Companion companion = Companion;
        sb.append(companion.getLogPrefix());
        sb.append(" onReceive() ");
        sb.append(intent);
        sb.append(" this=");
        sb.append(this);
        logs.i(TAG, sb.toString());
        String action = intent.getAction();
        if (Intrinsics.areEqual(action, HLogConst.PUSH_TO_UPLOAD_ACTION)) {
            onActionUpload(context, intent);
            return;
        }
        logs.d(TAG, companion.getLogPrefix() + " onReceive action:" + action);
    }

    public final void register$utrace_sdk_log_logRelease(Context context) {
        Object objA;
        Intrinsics.checkNotNullParameter(context, "context");
        Logs.INSTANCE.d(TAG, Companion.getLogPrefix() + " register() context=" + context + " this=" + this);
        try {
            objA = context.registerReceiver(this, new IntentFilter(HLogConst.PUSH_TO_UPLOAD_ACTION), 2);
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.w(TAG, Companion.getLogPrefix() + " register() exception=" + thA.getMessage() + " this=" + this, thA);
        }
    }

    public final void unregister$utrace_sdk_log_logRelease(Context context) {
        Object objA;
        Intrinsics.checkNotNullParameter(context, "context");
        Logs.INSTANCE.d(TAG, Companion.getLogPrefix() + " unregister() context=" + context + " this=" + this);
        try {
            context.unregisterReceiver(this);
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.w(TAG, Companion.getLogPrefix() + " unregister() exception=" + thA.getMessage() + " this=" + this, thA);
        }
    }
}
