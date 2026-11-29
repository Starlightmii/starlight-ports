package com.oplus.utrace.hlog.upload;

import android.os.ParcelFileDescriptor;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.utrace.hlog.HLogConfigHelper;
import com.oplus.utrace.hlog.HLogFilesCollector;
import com.oplus.utrace.hlog.HLogReporter;
import com.oplus.utrace.hlog.IHLogReporter;
import com.oplus.utrace.hlog.UploadParams;
import com.oplus.utrace.sdk.IULogger;
import com.oplus.utrace.sdk.IUploadListener;
import com.oplus.utrace.sdk.ULog;
import com.oplus.utrace.utils.Logs;
import com.oplus.utrace.utils.TraceUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class HLogUploadHelper {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "UTrace.Sdk.HLogUploadHelper";
    private final InterfaceC0206ge logPrefix$delegate = a.b(new Function0<String>() { // from class: com.oplus.utrace.hlog.upload.HLogUploadHelper$logPrefix$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return TraceUtil.generateLogPrefix$utrace_sdk_log_logRelease(this.this$0);
        }
    });

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getLogPrefix() {
        return (String) this.logPrefix$delegate.getValue();
    }

    private final void startUpload(IULogger iULogger, final UploadParams uploadParams) {
        Logs.INSTANCE.i(TAG, getLogPrefix() + "[pkg=" + uploadParams.getPushData().getTracePkg() + ",traceId=" + uploadParams.getTraceId() + ",开始发起日志上传] collect file upload real start upload, onActionUploadDirectUpload invoke logger.upload() with uploadParams=" + uploadParams);
        iULogger.upload(uploadParams.getPushData().getRawContent(), new IUploadListener() { // from class: com.oplus.utrace.hlog.upload.HLogUploadHelper.startUpload.1
            @Override // com.oplus.utrace.sdk.IUploadListener
            public void onUploadFail(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                IHLogReporter reporter = uploadParams.getReporter();
                if (reporter != null) {
                    reporter.report(IHLogReporter.Codes.Receiver_130004_upload_fail, message);
                }
                Logs.INSTANCE.i(HLogUploadHelper.TAG, this.getLogPrefix() + "[pkg=" + uploadParams.getPushData().getTracePkg() + ",traceId=" + uploadParams.getTraceId() + ",日志上传失败],onActionUploadDirectUpload upload fail,message=" + message);
            }

            @Override // com.oplus.utrace.sdk.IUploadListener
            public void onUploadSuccess(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                IHLogReporter reporter = uploadParams.getReporter();
                if (reporter != null) {
                    reporter.report(IHLogReporter.Codes.Receiver_130000_upload_succ, message);
                }
                Logs.INSTANCE.i(HLogUploadHelper.TAG, this.getLogPrefix() + "[pkg=" + uploadParams.getPushData().getTracePkg() + ",traceId=" + uploadParams.getTraceId() + ",日志上传成功],onActionUploadDirectUpload upload success,message=" + message);
            }
        });
    }

    public final String onActionUploadDirectUpload(UploadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!HLogConfigHelper.INSTANCE.isLogEnabled$utrace_sdk_log_logRelease()) {
            Logs.INSTANCE.w(TAG, getLogPrefix() + "[pkg=" + params.getPushData().getTracePkg() + ",traceId=" + params.getTraceId() + ",本入口开关处于关闭状态] onActionUploadDirectUpload collect file upload，logEnabled is false");
            IHLogReporter reporter = params.getReporter();
            if (reporter == null) {
                return "hLog logEnabled is false";
            }
            reporter.report(IHLogReporter.Codes.Receiver_130002_disabled, "isLogEnabled=false");
            return "hLog logEnabled is false";
        }
        IULogger mLogger$utrace_sdk_log_logRelease = ULog.INSTANCE.getMLogger$utrace_sdk_log_logRelease();
        if (mLogger$utrace_sdk_log_logRelease == null) {
            Logs.INSTANCE.w(TAG, getLogPrefix() + "[pkg=" + params.getPushData().getTracePkg() + ",traceId=" + params.getTraceId() + ",本入口ULog.mLogger为空终止上传] onActionUploadDirectUpload collect file upload mLogger is null");
            IHLogReporter reporter2 = params.getReporter();
            if (reporter2 == null) {
                return "onActionUploadDirectUpload logger is null";
            }
            reporter2.report(IHLogReporter.Codes.Receiver_130002_disabled, "logger==null");
            return "onActionUploadDirectUpload logger is null";
        }
        Pair<List<File>, String> logFiles = HLogFileHelper.getLogFiles(TAG, params);
        List<? extends File> list = (List) logFiles.a();
        String str = (String) logFiles.b();
        Logs logs = Logs.INSTANCE;
        StringBuilder sb = new StringBuilder();
        sb.append(getLogPrefix());
        sb.append("[pkg=");
        sb.append(params.getPushData().getTracePkg());
        sb.append(",traceId=");
        sb.append(params.getTraceId());
        sb.append(",收集到的日志文件] collect file upload onActionUploadDirectUpload files=");
        ArrayList arrayList = new ArrayList(I6.W(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((File) it.next()).getName());
        }
        sb.append(arrayList);
        sb.append(" msg=");
        sb.append(str);
        logs.d(TAG, sb.toString());
        IHLogReporter reporter3 = params.getReporter();
        if (reporter3 != null) {
            reporter3.setLogFiles(list);
        }
        startUpload(mLogger$utrace_sdk_log_logRelease, params);
        return "";
    }

    public final void startUploadProxyLogFile(long j, String pkg, Map<String, ? extends ParcelFileDescriptor> fds, HLogReporter reporter) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(fds, "fds");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        HLogFilesCollector.Companion.receiveLogFiles(j, pkg, fds, reporter);
    }
}
