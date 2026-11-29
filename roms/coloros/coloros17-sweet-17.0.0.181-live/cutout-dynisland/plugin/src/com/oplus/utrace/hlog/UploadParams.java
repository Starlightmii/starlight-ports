package com.oplus.utrace.hlog;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.oplus.utrace.lib.HLogConst;
import com.oplus.utrace.sdk.UTraceApp;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class UploadParams {
    public static final Companion Companion = new Companion(null);
    private final long createTime;
    private final long maxFileSize;
    private final PushData pushData;
    private final String sendFrom;
    private final boolean simFdTimeout;
    private final UploadFlag uploadFlag;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UploadParams from(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            String stringExtra = intent.getStringExtra(HLogConst.KEY_BUSINESS);
            if (stringExtra == null) {
                stringExtra = "";
            }
            long longExtra = intent.getLongExtra("traceId", 0L);
            long longExtra2 = intent.getLongExtra("startTime", 0L);
            long longExtra3 = intent.getLongExtra("endTime", 0L);
            boolean booleanExtra = intent.getBooleanExtra(HLogConst.KEY_USE_WIFI, false);
            long longExtra4 = intent.getLongExtra(HLogConst.KEY_MAX_FILE_SIZE, 0L);
            Context context = UTraceApp.mContext;
            UploadFlag uploadFlag$utrace_sdk_log_logRelease = getUploadFlag$utrace_sdk_log_logRelease(intent, context != null ? context.getPackageName() : null);
            boolean booleanExtra2 = intent.getBooleanExtra(HLogConst.KEY_EXTRAS_SIM_FD_TIMEOUT, false);
            String stringExtra2 = intent.getStringExtra(HLogConst.KEY_SEND_FROM);
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            String str = stringExtra;
            String stringExtra3 = intent.getStringExtra(HLogConst.KEY_TRACE_PKG);
            if (stringExtra3 == null) {
                stringExtra3 = UTraceApp.mPkgName;
            }
            Intrinsics.checkNotNullExpressionValue(stringExtra3, "intent.getStringExtra(KE…?: UTraceApp.getPkgName()");
            String stringExtra4 = intent.getStringExtra(HLogConst.KEY_RAW_CONTENT);
            return new UploadParams(str, longExtra, longExtra2, longExtra3, booleanExtra, longExtra4, uploadFlag$utrace_sdk_log_logRelease, booleanExtra2, stringExtra2, stringExtra3, stringExtra4 != null ? stringExtra4 : "", null);
        }

        public final UploadParams fromAndInitReporter(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            UploadParams uploadParamsFrom = from(intent);
            uploadParamsFrom.setReporter(new HLogReporter().setPushData(uploadParamsFrom.getPushData()));
            return uploadParamsFrom;
        }

        public final UploadFlag getUploadFlag$utrace_sdk_log_logRelease(Intent intent, String str) {
            UploadFlag uploadFlag;
            UploadFlag uploadFlag2;
            Intrinsics.checkNotNullParameter(intent, "intent");
            UploadFlag uploadFlagFrom = UploadFlag.Companion.from(intent.getIntExtra(HLogConst.KEY_UPLOAD_FLAG, 0));
            if (uploadFlagFrom != null) {
                return uploadFlagFrom;
            }
            if (str == null || (uploadFlag2 = HLogUtils.INSTANCE.getDefaultUploadFlags$utrace_sdk_log_logRelease().get(str)) == null) {
                uploadFlag = null;
            } else {
                uploadFlag = UploadFlag.CAN_UPLOAD;
                if (uploadFlag2 != uploadFlag) {
                    uploadFlag = UploadFlag.NO_UPLOAD;
                }
            }
            return uploadFlag == null ? UploadFlag.CAN_UPLOAD : uploadFlag;
        }

        private Companion() {
        }
    }

    public /* synthetic */ UploadParams(String str, long j, long j2, long j3, boolean z, long j4, UploadFlag uploadFlag, boolean z2, String str2, String str3, String str4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, j2, j3, z, j4, uploadFlag, z2, str2, str3, str4);
    }

    public final long getBeginTime() {
        return this.pushData.getBeginTime();
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final long getEndTime() {
        return this.pushData.getEndTime();
    }

    public final long getMaxFileSize() {
        return this.maxFileSize;
    }

    public final PushData getPushData() {
        return this.pushData;
    }

    public final IHLogReporter getReporter() {
        return this.pushData.getReporter();
    }

    public final String getSendFrom() {
        return this.sendFrom;
    }

    public final boolean getSimFdTimeout() {
        return this.simFdTimeout;
    }

    public final long getTraceId() {
        return this.pushData.getTraceId();
    }

    public final UploadFlag getUploadFlag() {
        return this.uploadFlag;
    }

    public final void setReporter(IHLogReporter iHLogReporter) {
        this.pushData.setReporter(iHLogReporter);
    }

    public final String toKey() {
        return this.pushData.getBusiness() + '-' + getTraceId() + '-' + getBeginTime() + '-' + getEndTime();
    }

    public String toString() {
        return "UploadParams(sendFrom=" + this.sendFrom + ", uploadFlag=" + this.uploadFlag + ", pushData=" + this.pushData + ')';
    }

    private UploadParams(String str, long j, long j2, long j3, boolean z, long j4, UploadFlag uploadFlag, boolean z2, String str2, String str3, String str4) {
        this.maxFileSize = j4;
        this.uploadFlag = uploadFlag;
        this.simFdTimeout = z2;
        this.sendFrom = str2;
        this.pushData = new PushData(str, j, j2, j3, z, str3, str4, null, 128, null);
        this.createTime = SystemClock.elapsedRealtime();
    }
}
