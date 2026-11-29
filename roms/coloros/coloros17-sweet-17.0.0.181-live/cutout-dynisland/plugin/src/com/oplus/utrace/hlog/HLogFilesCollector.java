package com.oplus.utrace.hlog;

import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import com.oplus.statistics.OplusTrack;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.utrace.hlog.upload.HLogFileHelper;
import com.oplus.utrace.hlog.upload.HLogUploadHelper;
import com.oplus.utrace.utils.Logs;
import com.oplus.utrace.utils.Providers;
import com.oplus.utrace.utils.SafeHandlerThread;
import com.oplus.utrace.utils.UtilsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class HLogFilesCollector extends ContentProvider {
    public static final int CODE_UPLOAD_FILE_FAIL = -2;
    public static final int CODE_UPLOAD_FILE_SUCCESS = 200;
    private static final String KEY_APP_ID = "key_app_id";
    private static final String KEY_DATA_MAP = "key_data_map";
    private static final String KEY_EVENT_ID = "key_event_id";
    public static final String KEY_FILES = "logFiles";
    private static final String KEY_LOG_TAG = "key_log_tag";
    public static final String KEY_UPLOAD_FILE_RESULT_MSG = "msg";
    public static final String KEY_UPLOAD_FILE_RESULT_RESULT_CODE = "result";
    public static final String METHOD_COLLECT_PUSH_LOG_FILE = "collect_h_log";
    public static final String METHOD_DELEGATE_DCS_REPORT = "delegateDcsReport";
    public static final String METHOD_PULL_LOG_FILE = "upload_h_log";
    public static final String METHOD_RECV_FILES = "receiveLogFiles";
    private static final String TAG = "UTrace.Sdk.HLogFiles";
    private static Uri collectorUri;
    public static final Companion Companion = new Companion(null);
    private static final HashMap<Long, HLogUploaderTask> uploaders = new HashMap<>();

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void processMessage$lambda$0(Context context, PushData pushData) {
            Intrinsics.checkNotNullParameter(context, "$context");
            Intrinsics.checkNotNullParameter(pushData, "$pushData");
            Companion companion = HLogFilesCollector.Companion;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            companion.processMessageInThread(context, pushData);
        }

        private final void processMessageInThread(Context context, PushData pushData) {
            Logs logs = Logs.INSTANCE;
            logs.d(HLogFilesCollector.TAG, "[" + pushData.getTraceId() + "] processMessageInThread() pushData=" + pushData);
            long traceId = pushData.getTraceId();
            if (HLogFilesCollector.uploaders.containsKey(Long.valueOf(traceId))) {
                logs.i(HLogFilesCollector.TAG, "[" + pushData.getTraceId() + "] processMessageInThread() duplicated traceId=" + traceId);
                IHLogReporter reporter = pushData.getReporter();
                if (reporter != null) {
                    IHLogReporter.DefaultImpls.report$default(reporter, IHLogReporter.Codes.Start_120004_duplicated, null, 2, null);
                    return;
                }
                return;
            }
            SafeHandlerThread thread$utrace_sdk_log_logRelease = HLogUtils.INSTANCE.getThread$utrace_sdk_log_logRelease();
            HLogUploaderTask hLogUploaderTask = new HLogUploaderTask(context, thread$utrace_sdk_log_logRelease != null ? thread$utrace_sdk_log_logRelease.getHandler() : null, pushData, new Function1<PushData, Unit>() { // from class: com.oplus.utrace.hlog.HLogFilesCollector$Companion$processMessageInThread$1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(PushData it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    HLogFilesCollector.uploaders.remove(Long.valueOf(it.getTraceId()));
                    Logs.INSTANCE.d("UTrace.Sdk.HLogFiles", "[" + it.getTraceId() + "] processMessageInThread() traceId=" + it.getTraceId() + " is finished");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PushData pushData2) {
                    invoke2(pushData2);
                    return Unit.a;
                }
            });
            HLogFilesCollector.uploaders.put(Long.valueOf(traceId), hLogUploaderTask);
            logs.d(HLogFilesCollector.TAG, "[" + traceId + "] processMessageInThread() traceId=" + traceId + " is cached");
            hLogUploaderTask.start();
        }

        public static /* synthetic */ Uri resolveLogCollectorUri$utrace_sdk_log_logRelease$default(Companion companion, Context context, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            return companion.resolveLogCollectorUri$utrace_sdk_log_logRelease(context, str);
        }

        public final void delegateReport$utrace_sdk_log_logRelease(Context context, String appId, String logTag, String eventId, Map<String, String> logMap) throws JSONException {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(appId, "appId");
            Intrinsics.checkNotNullParameter(logTag, "logTag");
            Intrinsics.checkNotNullParameter(eventId, "eventId");
            Intrinsics.checkNotNullParameter(logMap, "logMap");
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, String> entry : logMap.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "JSONObject().also {\n    …\n            }.toString()");
            Bundle bundle = new Bundle();
            bundle.putString(HLogFilesCollector.KEY_APP_ID, appId);
            bundle.putString(HLogFilesCollector.KEY_LOG_TAG, logTag);
            bundle.putString(HLogFilesCollector.KEY_EVENT_ID, eventId);
            bundle.putString(HLogFilesCollector.KEY_DATA_MAP, string);
            Object objA = null;
            try {
                Uri uriResolveLogCollectorUri$utrace_sdk_log_logRelease$default = resolveLogCollectorUri$utrace_sdk_log_logRelease$default(this, context, null, 2, null);
                if (uriResolveLogCollectorUri$utrace_sdk_log_logRelease$default != null) {
                    Providers.unstableProviderCall$default(Providers.INSTANCE, context, uriResolveLogCollectorUri$utrace_sdk_log_logRelease$default, HLogFilesCollector.METHOD_DELEGATE_DCS_REPORT, null, bundle, 8, null);
                    objA = uriResolveLogCollectorUri$utrace_sdk_log_logRelease$default;
                }
            } catch (Throwable th) {
                objA = kotlin.b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                Logs.INSTANCE.w(HLogFilesCollector.TAG, "delegateReport() provider call exception=" + thA, thA);
            }
        }

        public final Uri getUmsHLogFileUploadUri() {
            try {
                return Uri.parse("content://com.oplus.pantanal.ums.hlogcollector");
            } catch (Throwable th) {
                kotlin.b.a(th);
                return null;
            }
        }

        public final boolean isLogEnabled() {
            return HLogConfigHelper.INSTANCE.isLogEnabled$utrace_sdk_log_logRelease();
        }

        public final void processMessage(Context context, PushData pushData) {
            Handler handler;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(pushData, "pushData");
            Logs logs = Logs.INSTANCE;
            logs.i(HLogFilesCollector.TAG, "[" + pushData.getTraceId() + "] processMessage() pushData=" + pushData + " isLogEnabled=" + isLogEnabled());
            HLogReporter pushData2 = new HLogReporter().setPushData(pushData);
            pushData.setReporter(pushData2);
            if (!isLogEnabled()) {
                pushData2.report(IHLogReporter.Codes.Start_120001_hlog_disabled, "isLogEnabled=false");
                return;
            }
            if (!StringsKt.isBlank(pushData.getTracePkg())) {
                SafeHandlerThread thread$utrace_sdk_log_logRelease = HLogUtils.INSTANCE.getThread$utrace_sdk_log_logRelease();
                if (thread$utrace_sdk_log_logRelease != null && (handler = thread$utrace_sdk_log_logRelease.getHandler()) != null) {
                    handler.post(new com.oplus.systemui.livealert.classic.source.d(28, context, pushData));
                }
                IHLogReporter.DefaultImpls.report$default(pushData2, IHLogReporter.Codes.Start_120003_enqueue, null, 2, null);
                return;
            }
            logs.i(HLogFilesCollector.TAG, "[" + pushData.getTraceId() + "] processMessage() tracePkg is blank. pushData=" + pushData);
            pushData2.report(IHLogReporter.Codes.Start_120002_invalid_message, "targetPkg is blank");
        }

        public final void receiveLogFiles(long j, String targetPkg, Map<String, ? extends ParcelFileDescriptor> fds, HLogReporter reporter) {
            Unit unit;
            Intrinsics.checkNotNullParameter(targetPkg, "targetPkg");
            Intrinsics.checkNotNullParameter(fds, "fds");
            Intrinsics.checkNotNullParameter(reporter, "reporter");
            HLogUploaderTask hLogUploaderTask = (HLogUploaderTask) HLogFilesCollector.uploaders.get(Long.valueOf(j));
            if (hLogUploaderTask != null) {
                hLogUploaderTask.receiveLogFiles(targetPkg, fds, reporter);
                unit = Unit.a;
            } else {
                unit = null;
            }
            if (unit == null) {
                Logs.INSTANCE.d(HLogFilesCollector.TAG, "[" + j + "] collect file upload,receiveLogFiles() no uploaders found");
                IHLogReporter.DefaultImpls.report$default(reporter, IHLogReporter.Codes.RecvFds_150004_no_uploader, null, 2, null);
                Iterator<T> it = fds.values().iterator();
                while (it.hasNext()) {
                    try {
                        ((ParcelFileDescriptor) it.next()).close();
                        Unit unit2 = Unit.a;
                    } catch (Throwable th) {
                        kotlin.b.a(th);
                    }
                }
            }
        }

        public final Uri resolveLogCollectorUri$utrace_sdk_log_logRelease(Context context, String suggestPackage) {
            Uri uriResolveUriWithComponent;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(suggestPackage, "suggestPackage");
            if (HLogFilesCollector.collectorUri == null) {
                String[] strArr = {suggestPackage, "com.oplus.utrace", "com.oplus.pantanal.ums"};
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < 3; i++) {
                    String str = strArr[i];
                    if (!StringsKt.isBlank(str)) {
                        arrayList.add(str);
                    }
                }
                ArrayList arrayList2 = new ArrayList(I6.W(arrayList));
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    arrayList2.add(new ComponentName((String) obj, HLogFilesCollector.class.getName()));
                }
                int size2 = arrayList2.size();
                int i3 = 0;
                do {
                    if (i3 >= size2) {
                        uriResolveUriWithComponent = null;
                        break;
                    }
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    uriResolveUriWithComponent = Providers.INSTANCE.resolveUriWithComponent(context, (ComponentName) obj2, false);
                } while (uriResolveUriWithComponent == null);
                Logs.INSTANCE.i(HLogFilesCollector.TAG, "resolveLogCollectorUri() suggestPackage=" + suggestPackage + " result=" + uriResolveUriWithComponent);
                HLogFilesCollector.collectorUri = uriResolveUriWithComponent;
            }
            return HLogFilesCollector.collectorUri;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void call$lambda$3(HLogFilesCollector this$0, Bundle bundle, HLogReporter reporter, String str, Long l) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(reporter, "$reporter");
        Map<String, ParcelFileDescriptor> mapExtractLogFilesFD = this$0.extractLogFilesFD(bundle, reporter);
        if (str == null || mapExtractLogFilesFD.isEmpty()) {
            return;
        }
        Companion.receiveLogFiles(l.longValue(), str, mapExtractLogFilesFD, reporter);
    }

    private final void delegateReport(Bundle bundle) {
        if (bundle == null) {
            Logs.INSTANCE.i(TAG, "delegateReport() invalid extras=null");
            return;
        }
        String string = bundle.getString(KEY_APP_ID);
        String string2 = bundle.getString(KEY_LOG_TAG);
        String string3 = bundle.getString(KEY_EVENT_ID);
        String string4 = bundle.getString(KEY_DATA_MAP);
        String[] strArr = {string, string2, string3, string4};
        for (int i = 0; i < 4; i++) {
            String str = strArr[i];
            if (str == null || StringsKt.isBlank(str)) {
                Logs.INSTANCE.i(TAG, "delegateReport() invalid data extras=" + bundle);
                return;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (string4 != null) {
            JSONObject jSONObject = new JSONObject(string4);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "o.keys()");
            while (itKeys.hasNext()) {
                String k = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(k, "k");
                String strOptString = jSONObject.optString(k);
                Intrinsics.checkNotNullExpressionValue(strOptString, "o.optString(k)");
                linkedHashMap.put(k, strOptString);
            }
        }
        Logs logs = Logs.INSTANCE;
        if (logs.getDebuggable()) {
            logs.d(TAG, "delegateReport() with (" + string + ',' + string2 + ',' + string3 + ") and logMap=" + linkedHashMap);
        }
        Context context = getContext();
        if (context != null) {
            OplusTrack.onCommon(context, string, string2, string3, linkedHashMap);
        }
    }

    private final Map<String, ParcelFileDescriptor> extractLogFilesFD(Bundle bundle, HLogReporter hLogReporter) {
        Object objA;
        Map<String, ParcelFileDescriptor> mapE;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final ArrayList arrayList = new ArrayList();
        if (bundle != null) {
            try {
                objA = bundle.getBundle(KEY_FILES);
            } catch (Throwable th) {
                objA = kotlin.b.a(th);
            }
        } else {
            objA = null;
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.w(TAG, "extractLogFilesFD() exception=" + thA);
        } else {
            thA = null;
        }
        Bundle bundle2 = (Bundle) (objA instanceof Result.Failure ? null : objA);
        if (bundle2 == null || (mapE = UtilsKt.extractFdsFromBundle(bundle2, new Function2<String, Throwable, Unit>() { // from class: com.oplus.utrace.hlog.HLogFilesCollector$extractLogFilesFD$result$3$1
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
            hLogReporter.setExtras(new Pair("get_fd_failed_names", arrayList), new Pair("get_fd_names", mapE.keySet()), new Pair("get_fds_exception", thA), new Pair("get_fd_exception", objectRef.element)).report(IHLogReporter.Codes.RecvFds_150003_extract_fds, "extracted " + mapE.size() + ", failed " + arrayList.size());
        }
        return mapE;
    }

    private final Bundle startCollectLogFileAndCallUmsLogUpload(Bundle bundle) {
        Object objA;
        Object objA2;
        Context applicationContext;
        try {
            Context context = getContext();
            objA = (context == null || (applicationContext = context.getApplicationContext()) == null) ? null : applicationContext.getPackageName();
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        String str = "";
        if (objA instanceof Result.Failure) {
            objA = "";
        }
        Logs logs = Logs.INSTANCE;
        logs.i(TAG, "collect file upload, pkgName = " + ((String) objA));
        Bundle bundle2 = new Bundle();
        int i = -2;
        if (bundle != null) {
            try {
                Intent intent = new Intent();
                intent.putExtras(bundle);
                boolean zOnActionUploadNeedProxy = HLogFileHelper.onActionUploadNeedProxy(TAG, UploadParams.Companion.fromAndInitReporter(intent), bundle2);
                logs.i(TAG, "collect file upload,collect result " + zOnActionUploadNeedProxy);
                if (zOnActionUploadNeedProxy) {
                    i = 200;
                }
            } catch (Throwable th2) {
                objA2 = kotlin.b.a(th2);
            }
        } else {
            str = "call collect_h_log extras is null";
        }
        objA2 = Unit.a;
        Throwable thA = Result.a(objA2);
        if (thA != null) {
            String message = thA.getMessage();
            if (message == null) {
                message = "解析异常";
            }
            str = message;
        }
        bundle2.putInt(KEY_UPLOAD_FILE_RESULT_RESULT_CODE, i);
        bundle2.putString(KEY_UPLOAD_FILE_RESULT_MSG, str);
        return bundle2;
    }

    private final Bundle startUploadHLog(Bundle bundle) {
        Object objA;
        Object objA2;
        Context applicationContext;
        try {
            Context context = getContext();
            objA = (context == null || (applicationContext = context.getApplicationContext()) == null) ? null : applicationContext.getPackageName();
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        String strOnActionUploadDirectUpload = "";
        if (objA instanceof Result.Failure) {
            objA = "";
        }
        Logs.INSTANCE.i(TAG, "collect file upload, pkgName = " + ((String) objA));
        Bundle bundle2 = new Bundle();
        int i = -2;
        if (bundle != null) {
            try {
                Intent intent = new Intent();
                intent.putExtras(bundle);
                strOnActionUploadDirectUpload = new HLogUploadHelper().onActionUploadDirectUpload(UploadParams.Companion.fromAndInitReporter(intent));
                if (strOnActionUploadDirectUpload.length() == 0) {
                    i = 200;
                }
            } catch (Throwable th2) {
                objA2 = kotlin.b.a(th2);
            }
        } else {
            strOnActionUploadDirectUpload = "call collect_h_log extras is null";
        }
        objA2 = Unit.a;
        Throwable thA = Result.a(objA2);
        if (thA != null) {
            String message = thA.getMessage();
            if (message == null) {
                message = "解析异常";
            }
            strOnActionUploadDirectUpload = message;
        }
        bundle2.putInt(KEY_UPLOAD_FILE_RESULT_RESULT_CODE, i);
        bundle2.putString(KEY_UPLOAD_FILE_RESULT_MSG, strOnActionUploadDirectUpload);
        return bundle2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.ContentProvider
    public Bundle call(String authority, String method, String str, Bundle bundle) {
        Object objA;
        Handler handler;
        Object objA2;
        Intrinsics.checkNotNullParameter(authority, "authority");
        Intrinsics.checkNotNullParameter(method, "method");
        String callingPackage = getCallingPackage();
        Logs logs = Logs.INSTANCE;
        StringBuilder sbM = AbstractC0517rj.m("call() callingPkg=", callingPackage, " method=", method, " arg=");
        sbM.append(str);
        sbM.append(" extras=");
        sbM.append(bundle);
        sbM.append(" authority=");
        sbM.append(authority);
        logs.i(TAG, sbM.toString());
        HLogReporter extras = new HLogReporter().setExtras(new Pair("calling_pkg", callingPackage), new Pair("method", method));
        if (bundle != null) {
            try {
                objA = Long.valueOf(bundle.getLong("traceId"));
            } catch (Throwable th) {
                objA = kotlin.b.a(th);
            }
        } else {
            objA = null;
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.w(TAG, "call() method=" + method + " exception=" + thA);
        } else {
            thA = null;
        }
        if (objA instanceof Result.Failure) {
            objA = null;
        }
        Long l = (Long) objA;
        switch (method.hashCode()) {
            case -1356166353:
                if (method.equals(METHOD_PULL_LOG_FILE)) {
                    return startUploadHLog(bundle);
                }
                break;
            case -1114432616:
                if (method.equals(METHOD_COLLECT_PUSH_LOG_FILE)) {
                    return startCollectLogFileAndCallUmsLogUpload(bundle);
                }
                break;
            case 186307990:
                if (method.equals(METHOD_RECV_FILES)) {
                    if (l != null) {
                        IHLogReporter.DefaultImpls.report$default(extras.setPushData(l.longValue(), callingPackage == null ? "" : callingPackage, (Object) null), IHLogReporter.Codes.RecvFds_150002_enqueue, null, 2, null);
                        SafeHandlerThread thread$utrace_sdk_log_logRelease = HLogUtils.INSTANCE.getThread$utrace_sdk_log_logRelease();
                        if (thread$utrace_sdk_log_logRelease != null && (handler = thread$utrace_sdk_log_logRelease.getHandler()) != null) {
                            handler.post(new com.oplus.systemui.plugins.seedling.data.schedule.c(this, bundle, extras, callingPackage, l, 3));
                        }
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("message", "enqueued");
                        return bundle2;
                    }
                    Logs.INSTANCE.w(TAG, "call() method=" + method + " traceId=null");
                    extras.report(IHLogReporter.Codes.RecvFds_150001_invalid_call, "traceId==null");
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("message", "traceId==null exception=" + thA);
                    return bundle3;
                }
                break;
            case 586825251:
                if (method.equals(METHOD_DELEGATE_DCS_REPORT)) {
                    try {
                        delegateReport(bundle);
                        objA2 = Unit.a;
                        break;
                    } catch (Throwable th2) {
                        objA2 = kotlin.b.a(th2);
                    }
                    Throwable thA2 = Result.a(objA2);
                    if (thA2 != null) {
                        Logs.INSTANCE.w(TAG, "call() method=" + method + " exception=" + thA2);
                    }
                    Bundle bundle4 = new Bundle();
                    bundle4.putString("message", "done");
                    return bundle4;
                }
                break;
        }
        Bundle bundle5 = new Bundle();
        bundle5.putString("message", "unknown method '" + method + '\'');
        return bundle5;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }
}
