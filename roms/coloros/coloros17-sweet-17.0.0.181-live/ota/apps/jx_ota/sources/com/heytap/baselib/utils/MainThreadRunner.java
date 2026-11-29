package com.heytap.baselib.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/baselib/utils/MainThreadRunner;", "", "<init>", "()V", "Ljava/lang/Runnable;", "runnable", "Lkotlin/n;", "run", "(Ljava/lang/Runnable;)V", "Lcom/heytap/baselib/utils/MainThreadHandler;", "mainHandler", "Lcom/heytap/baselib/utils/MainThreadHandler;", "lib_utils_release"}, k = 1, mv = {1, 4, 0})
public final class MainThreadRunner {
    public static final MainThreadRunner INSTANCE = new MainThreadRunner();
    private static final MainThreadHandler mainHandler = new MainThreadHandler();

    private MainThreadRunner() {
    }

    public final void run(Runnable runnable) {
        j.h(runnable, "runnable");
        mainHandler.obtainMessage(0, runnable).sendToTarget();
    }
}
