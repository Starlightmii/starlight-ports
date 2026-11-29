package pantanal.app;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class TimeoutExtKt {
    public static final TimeOutLoadCallback createTimeOutLoadCallback(String cardLogMsg, int i, OnLoadCallback cb) {
        Intrinsics.checkNotNullParameter(cardLogMsg, "cardLogMsg");
        Intrinsics.checkNotNullParameter(cb, "cb");
        return new TimeOutLoadCallback(cardLogMsg, i, cb);
    }
}
