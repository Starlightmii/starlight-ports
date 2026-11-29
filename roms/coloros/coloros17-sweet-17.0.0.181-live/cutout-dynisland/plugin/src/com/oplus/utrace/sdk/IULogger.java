package com.oplus.utrace.sdk;

import com.oplus.utrace.utils.ILogger;

/* JADX INFO: loaded from: classes.dex */
public interface IULogger extends ILogger {
    boolean available();

    void deleteLog();

    void release();

    void upload(String str, IUploadListener iUploadListener);
}
