package com.platform.usercenter.tools.handler;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class WeakHandler<T> extends Handler {
    private final WeakReference<T> mRef;

    public WeakHandler(Looper looper, T t4) {
        super(looper);
        this.mRef = new WeakReference<>(t4);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        T t4 = this.mRef.get();
        if (t4 == null) {
            return;
        }
        handleMessage(message, t4);
    }

    public abstract void handleMessage(Message message, T t4);

    public WeakHandler(T t4) {
        this.mRef = new WeakReference<>(t4);
    }
}
