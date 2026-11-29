package com.oplus.utrace.hlog;

import android.util.Log;
import com.heytap.log.Logger;
import com.heytap.log.uploader.j;
import com.heytap.log.uploader.k;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.utrace.sdk.IUploadListener;
import com.oplus.utrace.utils.Logs;
import com.oplus.utrace.utils.TraceUtil;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class HLogUploadWrapper implements j {
    private IUploadListener listener;
    private final Logger logger;
    private Runnable uploadRunnable;
    private final InterfaceC0206ge logPrefix$delegate = kotlin.a.b(new Function0<String>() { // from class: com.oplus.utrace.hlog.HLogUploadWrapper$logPrefix$2
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return TraceUtil.generateLogPrefix$utrace_sdk_log_logRelease$default(null, 1, null);
        }
    });
    private final AtomicBoolean finished = new AtomicBoolean(false);

    public HLogUploadWrapper(Logger logger) {
        this.logger = logger;
    }

    private final String getLogPrefix() {
        return (String) this.logPrefix$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uploadFor$lambda$2(HLogUploadWrapper this$0, String pushRawContent) {
        Object objA;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(pushRawContent, "$pushRawContent");
        Logs.INSTANCE.d("UTrace.Sdk.HLogUploader", this$0.getLogPrefix() + " invoke upload on " + this$0.logger + " with (" + pushRawContent + ')');
        IUploadListener iUploadListener = null;
        try {
            Logger logger = this$0.logger;
            if (logger != null) {
                logger.a(pushRawContent);
            }
            Logger logger2 = this$0.logger;
            if (logger2 != null) {
                k kVar = logger2.a;
                if (kVar != null) {
                    kVar.e = this$0;
                }
                objA = Unit.a;
            } else {
                objA = null;
            }
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Log.i("UTrace.Sdk.HLogUploader", this$0.getLogPrefix() + " invoke upload on " + this$0.logger + " with exception=" + thA);
            IUploadListener iUploadListener2 = this$0.listener;
            if (iUploadListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listener");
            } else {
                iUploadListener = iUploadListener2;
            }
            iUploadListener.onUploadFail("exception=" + thA);
        }
    }

    public final HLogUploadWrapper listenBy(IUploadListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
        return this;
    }

    @Override // com.heytap.log.uploader.j
    public void onUploaderFailed(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Logs.INSTANCE.i("UTrace.Sdk.HLogUploader", com.heytap.log.a.k(new StringBuilder(), getLogPrefix(), " onUploaderFailed: ", message));
        if (this.finished.getAndSet(true)) {
            return;
        }
        IUploadListener iUploadListener = this.listener;
        if (iUploadListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            iUploadListener = null;
        }
        iUploadListener.onUploadFail("onUploaderFailed: " + message);
    }

    public void onUploaderSuccess() {
        Logs.INSTANCE.i("UTrace.Sdk.HLogUploader", getLogPrefix() + " onUploaderSuccess");
        if (this.finished.getAndSet(true)) {
            return;
        }
        IUploadListener iUploadListener = this.listener;
        if (iUploadListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            iUploadListener = null;
        }
        iUploadListener.onUploadSuccess("onUploaderSuccess");
    }

    public final void startUpload() {
        Runnable runnable = this.uploadRunnable;
        if (runnable == null) {
            Logs.INSTANCE.e("UTrace.Sdk.HLogUploader", getLogPrefix() + " startUpload() should initialize uploadRunnable first");
            return;
        }
        IUploadListener iUploadListener = this.listener;
        if (iUploadListener == null) {
            Logs.INSTANCE.e("UTrace.Sdk.HLogUploader", getLogPrefix() + " startUpload() should initialize listener first");
            return;
        }
        if (this.logger == null) {
            if (iUploadListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listener");
                iUploadListener = null;
            }
            iUploadListener.onUploadFail("logger==null");
            return;
        }
        if (runnable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadRunnable");
            runnable = null;
        }
        runnable.run();
    }

    public final HLogUploadWrapper uploadFor(String pushRawContent) {
        Intrinsics.checkNotNullParameter(pushRawContent, "pushRawContent");
        this.uploadRunnable = new com.oplus.systemui.livealert.classic.source.d(29, this, pushRawContent);
        return this;
    }
}
