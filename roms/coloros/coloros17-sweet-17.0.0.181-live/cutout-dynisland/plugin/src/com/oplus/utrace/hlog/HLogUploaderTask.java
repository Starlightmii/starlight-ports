package com.oplus.utrace.hlog;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.heytap.log.Logger;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.r8.Ga;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.utrace.hlog.upload.HLogHandlerPushCollectFile;
import com.oplus.utrace.lib.HLogConst;
import com.oplus.utrace.lib.PackageNames;
import com.oplus.utrace.sdk.IUploadListener;
import com.oplus.utrace.utils.Logs;
import com.oplus.utrace.utils.SafeHandlerThread;
import com.oplus.utrace.utils.TraceUtil;
import com.oplus.utrace.utils.UtilsKt;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
public final class HLogUploaderTask implements Handler.Callback {
    private final Context context;
    private final Handler handler;
    private final String logFilePath;
    private final String logPrefix;
    private final Function1<PushData, Unit> onFinish;
    private final PushData pushData;
    private UploadState state;
    private final HashMap<String, Boolean> targetPkgs;

    /* JADX WARN: Multi-variable type inference failed */
    public HLogUploaderTask(Context context, Handler handler, PushData pushData, Function1<? super PushData, Unit> onFinish) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushData, "pushData");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        this.context = context;
        this.handler = handler;
        this.pushData = pushData;
        this.onFinish = onFinish;
        this.state = UploadState.INIT;
        this.logFilePath = HLogUtils.defaultLogUploadPath(context, pushData.getTraceId());
        this.logPrefix = "[" + pushData.getTraceId() + ']';
        this.targetPkgs = new HashMap<>();
    }

    private final boolean checkIfUpload() {
        int i;
        Collection<Boolean> collectionValues = this.targetPkgs.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "targetPkgs.values");
        if (collectionValues.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = collectionValues.iterator();
            i = 0;
            while (it.hasNext()) {
                if (!((Boolean) it.next()).booleanValue() && (i = i + 1) < 0) {
                    H6.U();
                    throw null;
                }
            }
        }
        if (i == 0) {
            doUpload();
            return true;
        }
        Logs logs = Logs.INSTANCE;
        StringBuilder sb = new StringBuilder();
        com.heytap.log.a.y(sb, this.logPrefix, " 还有其他跨进程收集日志未返回，等待其他进程收集结果，collect file upload,checkIfUpload() pendingCount=", i, " pending=");
        HashMap<String, Boolean> map = this.targetPkgs;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Boolean> entry : map.entrySet()) {
            if (!entry.getValue().booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        sb.append(linkedHashMap.keySet());
        logs.d("UTrace.Sdk.HLogUploaderTask", sb.toString());
        return false;
    }

    private final UploadFlag checkUploadFlag(String str) {
        if (F2.Q(PackageNames.INSTANCE.getUTRACE_DEMO_APPS(), str)) {
            Object orDefault = this.pushData.getExtras().getOrDefault(HLogConst.KEY_EXTRAS_UPLOAD_FLAG, 0);
            Integer num = orDefault instanceof Integer ? (Integer) orDefault : null;
            if (num != null) {
                UploadFlag uploadFlagFrom = UploadFlag.Companion.from(num.intValue());
                if (uploadFlagFrom != null) {
                    return uploadFlagFrom;
                }
            }
        }
        return HLogUtils.INSTANCE.getDefaultUploadFlags$utrace_sdk_log_logRelease().getOrDefault(str, UploadFlag.CAN_UPLOAD);
    }

    private final void copyLogFile(String str, ParcelFileDescriptor parcelFileDescriptor) throws Throwable {
        Object objA;
        Logs logs = Logs.INSTANCE;
        logs.d("UTrace.Sdk.HLogUploaderTask", com.heytap.log.a.k(new StringBuilder(), this.logPrefix, " 开始本次日志文件的拷贝， copyLogFile() fileName=", str));
        String strB = StringsKt.p(str, HLogConst.HLOG_BUSINESS_NAME) ? str : com.heytap.log.a.B("ums_", str);
        try {
            logs.d("UTrace.Sdk.HLogUploaderTask", this.logPrefix + " copyLogFile() fileName=" + str + "->" + strB + " total=" + UtilsKt.copyFileWithFD(new File(this.logFilePath, strB), parcelFileDescriptor));
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA == null) {
            return;
        }
        Logs logs2 = Logs.INSTANCE;
        StringBuilder sb = new StringBuilder();
        com.heytap.log.a.z(sb, this.logPrefix, " copyLogFile() fileName=", str, " exception=");
        sb.append(thA);
        logs2.w("UTrace.Sdk.HLogUploaderTask", sb.toString(), thA);
        throw thA;
    }

    private final void doUpload() {
        List<? extends File> listW;
        final String str = "[pkg=" + this.pushData.getTracePkg() + ",traceId=" + this.pushData.getTraceId() + ']';
        Logs logs = Logs.INSTANCE;
        logs.i("UTrace.Sdk.HLogUploaderTask", this.logPrefix + str + " 检测状态是否可以上传 collect file upload,doUpload() pushData=" + this.pushData + " state=" + this.state);
        if (this.state != UploadState.STARTED) {
            IHLogReporter reporter = this.pushData.getReporter();
            if (reporter != null) {
                reporter.report(IHLogReporter.Codes.RecvFds_150005_uploader_error, "expected STARTED, statue=" + this.state);
                return;
            }
            return;
        }
        this.state = UploadState.UPLOADING;
        IHLogReporter reporter2 = this.pushData.getReporter();
        if (reporter2 != null) {
            File[] fileArrListFiles = new File(this.logFilePath).listFiles();
            if (fileArrListFiles == null || (listW = F2.W(fileArrListFiles)) == null) {
                listW = EmptyList.b;
            }
            reporter2.setLogFiles(listW);
        }
        final Logger loggerBuildLogger = HLogUtils.buildLogger(this.context, HLogConfigHelper.INSTANCE.getDeviceIds$utrace_sdk_log_logRelease(), this.logFilePath);
        if (loggerBuildLogger == null) {
            logs.w("UTrace.Sdk.HLogUploaderTask", this.logPrefix + " doUpload() logger is null");
            IHLogReporter reporter3 = this.pushData.getReporter();
            if (reporter3 != null) {
                reporter3.report(IHLogReporter.Codes.UploadSvc_160003_hlog_error, "logger==null");
                return;
            }
            return;
        }
        new HLogUploadWrapper(loggerBuildLogger);
        logs.i("UTrace.Sdk.HLogUploaderTask", this.logPrefix + str + " 开始发起日志上传，collect file upload real start upload, doUpload invoke logger.upload() with pushData = " + this.pushData);
        new HLogUploadWrapper(loggerBuildLogger).uploadFor(this.pushData.getRawContent()).listenBy(new IUploadListener() { // from class: com.oplus.utrace.hlog.HLogUploaderTask.doUpload.1
            private final void exit() {
                Object objA;
                Logger logger = loggerBuildLogger;
                try {
                    logger.m();
                    logger.e();
                    objA = Unit.a;
                } catch (Throwable th) {
                    objA = kotlin.b.a(th);
                }
                HLogUploaderTask hLogUploaderTask = HLogUploaderTask.this;
                Throwable thA = Result.a(objA);
                if (thA != null) {
                    Log.i("UTrace.Sdk.HLogUploaderTask", hLogUploaderTask.logPrefix + " onUploadFinish() exception=" + thA);
                }
                HLogUploaderTask.this.onUploadFinishImpl();
            }

            @Override // com.oplus.utrace.sdk.IUploadListener
            public void onUploadFail(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                IHLogReporter reporter4 = HLogUploaderTask.this.pushData.getReporter();
                if (reporter4 != null) {
                    reporter4.report(IHLogReporter.Codes.UploadSvc_160004_upload_fail, message);
                }
                Logs logs2 = Logs.INSTANCE;
                StringBuilder sb = new StringBuilder();
                sb.append(HLogUploaderTask.this.logPrefix);
                logs2.i("UTrace.Sdk.HLogUploaderTask", com.heytap.log.a.k(sb, str, " 日志上传失败,doUpload upload fail,message=", message));
                exit();
            }

            @Override // com.oplus.utrace.sdk.IUploadListener
            public void onUploadSuccess(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                IHLogReporter reporter4 = HLogUploaderTask.this.pushData.getReporter();
                if (reporter4 != null) {
                    reporter4.report(IHLogReporter.Codes.UploadSvc_160000_upload_succ, "upload success");
                }
                Logs logs2 = Logs.INSTANCE;
                StringBuilder sb = new StringBuilder();
                sb.append(HLogUploaderTask.this.logPrefix);
                logs2.i("UTrace.Sdk.HLogUploaderTask", com.heytap.log.a.k(sb, str, " ,日志上传成功,doUpload upload success,message=", message));
                exit();
            }
        }).startUpload();
    }

    private final void finishInThread() {
        Logs.INSTANCE.i("UTrace.Sdk.HLogUploaderTask", this.logPrefix + " finishInThread() pushData=" + this.pushData + " state=" + this.state);
        this.state = UploadState.FIN;
        Ga.U(new File(this.logFilePath));
        this.onFinish.invoke(this.pushData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleMessage$lambda$12(HLogUploaderTask this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.checkIfUpload()) {
            return;
        }
        this$0.finishInThread();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleMessage$lambda$13(HLogUploaderTask this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.finishInThread();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onUploadFinishImpl() {
        Handler handler;
        Logs.INSTANCE.d("UTrace.Sdk.HLogUploaderTask", this.logPrefix + " onUploadFinishImpl()");
        SafeHandlerThread commonThread = TraceUtil.INSTANCE.getCommonThread();
        if (commonThread != null && (handler = commonThread.getHandler()) != null) {
            handler.removeMessages(202);
        }
        Handler handler2 = this.handler;
        if (handler2 != null) {
            handler2.post(new e(this, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onUploadFinishImpl$lambda$24(HLogUploaderTask this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.finishInThread();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void receiveLogFiles$lambda$16(HLogUploaderTask this$0, String targetPkg, Map fds) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(targetPkg, "$targetPkg");
        Intrinsics.checkNotNullParameter(fds, "$fds");
        this$0.receiveLogFilesInThread(targetPkg, fds);
        Iterator it = fds.values().iterator();
        while (it.hasNext()) {
            try {
                ((ParcelFileDescriptor) it.next()).close();
                Unit unit = Unit.a;
            } catch (Throwable th) {
                kotlin.b.a(th);
            }
        }
    }

    private final void receiveLogFilesInThread(String str, Map<String, ? extends ParcelFileDescriptor> map) {
        SafeHandlerThread commonThread;
        Handler handler;
        IHLogReporter extras;
        Object objA;
        StringBuilder sbO = com.heytap.log.a.o("[pkg=", str, ",traceId=");
        sbO.append(this.pushData.getTraceId());
        sbO.append(",”收到跨进程回调的日志“]");
        String string = sbO.toString();
        Logs logs = Logs.INSTANCE;
        StringBuilder sb = new StringBuilder();
        com.heytap.log.a.z(sb, this.logPrefix, string, " collect file upload,receiveLogFilesInThread() pkg=", str);
        sb.append(" fds.size=");
        sb.append(map.size());
        sb.append(" state=");
        sb.append(this.state);
        logs.i("UTrace.Sdk.HLogUploaderTask", sb.toString());
        if (this.state != UploadState.STARTED) {
            IHLogReporter reporter = this.pushData.getReporter();
            if (reporter != null) {
                reporter.report(IHLogReporter.Codes.RecvFds_150005_uploader_error, "expected STARTED, state=" + this.state);
                return;
            }
            return;
        }
        if (!this.targetPkgs.containsKey(str)) {
            IHLogReporter reporter2 = this.pushData.getReporter();
            if (reporter2 != null) {
                IHLogReporter.Codes codes = IHLogReporter.Codes.RecvFds_150005_uploader_error;
                StringBuilder sbO2 = com.heytap.log.a.o("unexpected targetPkg=", str, ", expected=");
                sbO2.append(this.targetPkgs.keySet());
                reporter2.report(codes, sbO2.toString());
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        Throwable th = null;
        for (Map.Entry<String, ? extends ParcelFileDescriptor> entry : map.entrySet()) {
            String key = entry.getKey();
            try {
                copyLogFile(key, entry.getValue());
                objA = Unit.a;
            } catch (Throwable th2) {
                objA = kotlin.b.a(th2);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                Logs.INSTANCE.w("UTrace.Sdk.HLogUploaderTask", this.logPrefix + string + " collect file upload,receiveLogFilesInThread() copyLogFile exception=" + thA, thA);
                if (th == null) {
                    th = thA;
                }
                arrayList.add(key);
            }
        }
        this.targetPkgs.put(str, Boolean.TRUE);
        if (!arrayList.isEmpty()) {
            String str2 = "copy log files fails: " + arrayList.size() + '/' + map.size() + ", exception=" + th;
            IHLogReporter reporter3 = this.pushData.getReporter();
            if (reporter3 != null && (extras = reporter3.setExtras(new Pair("copy_failed_names", arrayList))) != null) {
                extras.report(IHLogReporter.Codes.RecvFds_150006_copy_error, str2);
            }
        }
        if (!checkIfUpload() || (commonThread = TraceUtil.INSTANCE.getCommonThread()) == null || (handler = commonThread.getHandler()) == null) {
            return;
        }
        handler.removeMessages(201);
    }

    private final int sendBroadcasts(List<String> list) {
        IHLogReporter extras;
        Object objA;
        Intent intent = new Intent(HLogConst.PUSH_TO_UPLOAD_ACTION);
        intent.putExtra(HLogConst.KEY_BUSINESS, this.pushData.getBusiness());
        intent.putExtra("traceId", this.pushData.getTraceId());
        intent.putExtra("startTime", this.pushData.getBeginTime());
        intent.putExtra("endTime", this.pushData.getEndTime());
        intent.putExtra(HLogConst.KEY_USE_WIFI, this.pushData.getUseWifi());
        intent.putExtra(HLogConst.KEY_MAX_FILE_SIZE, HLogUploaderTaskKt.DEFAULT_MAX_FILE_SIZE);
        intent.putExtra(HLogConst.KEY_SEND_FROM, this.context.getPackageName());
        intent.putExtra(HLogConst.KEY_TRACE_PKG, this.pushData.getTracePkg());
        intent.putExtra(HLogConst.KEY_RAW_CONTENT, this.pushData.getRawContent());
        if (F2.Q(PackageNames.INSTANCE.getUTRACE_DEMO_APPS(), this.context.getPackageName())) {
            intent.putExtra(HLogConst.KEY_EXTRAS_SIM_FD_TIMEOUT, Intrinsics.areEqual(this.pushData.getExtras().get(HLogConst.KEY_EXTRAS_SIM_FD_TIMEOUT), Boolean.TRUE));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        Throwable th = null;
        for (String str : list) {
            UploadFlag uploadFlagCheckUploadFlag = checkUploadFlag(str);
            Logs logs = Logs.INSTANCE;
            StringBuilder sb = new StringBuilder();
            com.heytap.log.a.z(sb, this.logPrefix, " sendBroadcasts() packageName=", str, " uploadFlag=");
            sb.append(uploadFlagCheckUploadFlag);
            logs.i("UTrace.Sdk.HLogUploaderTask", sb.toString());
            UploadFlag uploadFlag = UploadFlag.NEED_PROXY;
            if (uploadFlagCheckUploadFlag != uploadFlag) {
                this.targetPkgs.put(str, Boolean.TRUE);
            }
            if (uploadFlagCheckUploadFlag == UploadFlag.NO_UPLOAD) {
                arrayList.add(str);
            } else {
                Intent intent2 = new Intent(intent);
                intent2.putExtra(HLogConst.KEY_UPLOAD_FLAG, uploadFlagCheckUploadFlag.getValue());
                intent2.setPackage(str);
                try {
                    logs.i("UTrace.Sdk.HLogUploaderTask", this.logPrefix + " 该入口通过广播继续收集日志，sendBroadcasts() packageName=" + str + " context=" + this.context + " intent=" + intent2 + " uploadFlag=" + uploadFlagCheckUploadFlag);
                    try {
                        this.context.sendOrderedBroadcast(intent2, null);
                        arrayList2.add(str);
                        if (uploadFlagCheckUploadFlag == uploadFlag) {
                            i++;
                        }
                        objA = Unit.a;
                    } catch (Throwable th2) {
                        th = th2;
                        objA = kotlin.b.a(th);
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                Throwable thA = Result.a(objA);
                if (thA != null) {
                    Logs.INSTANCE.w("UTrace.Sdk.HLogUploaderTask", this.logPrefix + " sendBroadcasts exception=" + thA);
                    if (th == null) {
                        th = thA;
                    }
                }
            }
        }
        IHLogReporter reporter = this.pushData.getReporter();
        if (reporter != null && (extras = reporter.setExtras(new Pair("NO_UPLOAD", arrayList), new Pair("broadcast", arrayList2), new Pair("exception", th))) != null) {
            extras.report(IHLogReporter.Codes.Start_120000_broadcast, "broadcast " + arrayList2.size());
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$0(HLogUploaderTask this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startInThread();
    }

    private final void startInThread() {
        Handler handler;
        Logs.INSTANCE.i("UTrace.Sdk.HLogUploaderTask", this.logPrefix + " startInThread() pushData=" + this.pushData + " state=" + this.state);
        if (this.state != UploadState.INIT) {
            IHLogReporter reporter = this.pushData.getReporter();
            if (reporter != null) {
                reporter.report(IHLogReporter.Codes.Start_120005_uploader_error, "expect INIT. state=" + this.state);
                return;
            }
            return;
        }
        this.state = UploadState.STARTED;
        int i = 0;
        List listD = StringsKt.D(this.pushData.getTracePkg(), new String[]{","}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            this.targetPkgs.put((String) obj2, Boolean.FALSE);
        }
        Logs.INSTANCE.i("UTrace.Sdk.HLogUploaderTask", this.logPrefix + " startInThread() targetPkgs=" + this.targetPkgs.keySet());
        ArrayList arrayList2 = new ArrayList();
        new HLogHandlerPushCollectFile().startCollectAppUploadHLog(this.context, this.pushData, this.targetPkgs, arrayList2);
        Iterator<Map.Entry<String, Boolean>> it = this.targetPkgs.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            if (!arrayList2.contains(key)) {
                this.targetPkgs.put(key, Boolean.TRUE);
            }
        }
        if (arrayList2.isEmpty()) {
            Logs.INSTANCE.d("UTrace.Sdk.HLogUploaderTask", this.logPrefix + " 日志已通过provider收集完成,push collect and upload finish");
            IHLogReporter reporter2 = this.pushData.getReporter();
            if (reporter2 != null) {
                reporter2.report(IHLogReporter.Codes.Proxy_180002_result, "push collect and upload finish");
                return;
            }
            return;
        }
        int iSendBroadcasts = sendBroadcasts(arrayList2);
        Iterator<Map.Entry<String, Boolean>> it2 = this.targetPkgs.entrySet().iterator();
        while (it2.hasNext()) {
            if (checkUploadFlag(it2.next().getKey()) == UploadFlag.NEED_PROXY) {
                iSendBroadcasts++;
            }
        }
        Logs.INSTANCE.d("UTrace.Sdk.HLogUploaderTask", this.logPrefix + " startInThread() sendBroadcasts returns " + iSendBroadcasts);
        if (iSendBroadcasts == 0) {
            finishInThread();
            return;
        }
        SafeHandlerThread commonThread = TraceUtil.INSTANCE.getCommonThread();
        if (commonThread == null || (handler = commonThread.getHandler()) == null) {
            return;
        }
        handler.removeMessages(201);
        handler.sendEmptyMessageDelayed(201, HLogUploaderTaskKt.DELAY_UPLOAD);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = msg.what;
        if (i == 201) {
            Logs.INSTANCE.d("UTrace.Sdk.HLogUploaderTask", this.logPrefix + " handleMessage() MSG_UPLOAD");
            Handler handler = this.handler;
            if (handler == null) {
                return true;
            }
            handler.post(new e(this, 1));
            return true;
        }
        if (i != 202) {
            return true;
        }
        Logs.INSTANCE.d("UTrace.Sdk.HLogUploaderTask", this.logPrefix + " handleMessage() MSG_FINISH");
        Handler handler2 = this.handler;
        if (handler2 == null) {
            return true;
        }
        handler2.post(new e(this, 2));
        return true;
    }

    public final void receiveLogFiles(String targetPkg, Map<String, ? extends ParcelFileDescriptor> fds, HLogReporter reporter) {
        Intrinsics.checkNotNullParameter(targetPkg, "targetPkg");
        Intrinsics.checkNotNullParameter(fds, "fds");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        PushData pushData = this.pushData;
        pushData.setReporter(reporter.mergeTo(pushData.getReporter()).setExtras(new Pair("recv_fds", fds.keySet())));
        Handler handler = this.handler;
        if (handler != null) {
            handler.post(new com.oplus.systemui.livealert.classic.origin.d(this, targetPkg, fds, 14));
        }
    }

    public final void start() {
        Handler handler = this.handler;
        if (handler != null) {
            handler.post(new e(this, 3));
        }
    }
}
