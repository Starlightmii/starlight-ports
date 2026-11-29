package com.oplus.systemui.plugins.r8;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.c7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ThreadFactoryC0088c7 implements ThreadFactory {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ ThreadFactoryC0088c7(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.a) {
            case 0:
                Thread thread = new Thread(runnable, this.b);
                thread.setPriority(10);
                return thread;
            case 1:
                String threadName = this.b;
                Intrinsics.checkNotNullParameter(threadName, "$threadName");
                return new Thread(runnable, threadName);
            default:
                Thread thread2 = new Thread(runnable, this.b);
                thread2.setDaemon(true);
                return thread2;
        }
    }

    public /* synthetic */ ThreadFactoryC0088c7(String str, AtomicInteger atomicInteger) {
        this.a = 2;
        this.b = str;
    }
}
