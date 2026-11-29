package com.heytap.baselib.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/baselib/utils/MainThreadHandler;", "Landroid/os/Handler;", "<init>", "()V", "Landroid/os/Message;", "msg", "Lkotlin/n;", "handleMessage", "(Landroid/os/Message;)V", "lib_utils_release"}, k = 1, mv = {1, 4, 0})
public final class MainThreadHandler extends Handler {
    public MainThreadHandler() {
        super(Looper.getMainLooper());
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        if (msg == null) {
            return;
        }
        Object obj = msg.obj;
        if (obj instanceof Runnable) {
            try {
                if (obj == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.Runnable");
                }
                ((Runnable) obj).run();
            } catch (Exception e3) {
                TLog.w$default(TLog.INSTANCE, null, null, e3, 3, null);
            }
        }
    }
}
