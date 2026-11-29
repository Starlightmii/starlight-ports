package com.heytap.backup.sdk.common.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class StaticHandler<T> extends Handler {
    private static final String TAG = "StaticHandler";
    protected WeakReference<T> ref;

    public StaticHandler(T t4) {
        this.ref = new WeakReference<>(t4);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        T t4 = this.ref.get();
        if (t4 == null) {
            BRLog.w(TAG, "ref.get is null.");
        } else {
            handleMessage(message, t4);
            super.handleMessage(message);
        }
    }

    public abstract void handleMessage(Message message, T t4);

    public StaticHandler(T t4, Looper looper) {
        super(looper);
        this.ref = new WeakReference<>(t4);
    }
}
