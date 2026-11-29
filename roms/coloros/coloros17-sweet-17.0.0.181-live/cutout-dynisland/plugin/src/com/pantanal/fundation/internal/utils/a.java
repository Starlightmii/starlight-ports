package com.pantanal.fundation.internal.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.S8;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static final InterfaceC0206ge a;
    public static final InterfaceC0206ge b;

    static {
        kotlin.a.b(new Function0<Handler>() { // from class: com.pantanal.fundation.internal.utils.ThreadUtils$ioHandler$2
            @Override // kotlin.jvm.functions.Function0
            public final Handler invoke() {
                HandlerThread handlerThread = new HandlerThread("PantanalCardSdk-IO-handler");
                handlerThread.start();
                return new Handler(handlerThread.getLooper());
            }
        });
        a = kotlin.a.b(new Function0<Handler>() { // from class: com.pantanal.fundation.internal.utils.ThreadUtils$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public final Handler invoke() {
                return new Handler(Looper.getMainLooper());
            }
        });
        b = kotlin.a.b(new Function0<ScheduledExecutorService>() { // from class: com.pantanal.fundation.internal.utils.ThreadUtils$executor$2
            @Override // kotlin.jvm.functions.Function0
            public final ScheduledExecutorService invoke() {
                return Executors.newScheduledThreadPool(1, new S8(2));
            }
        });
    }

    public static final void a(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            ((ScheduledExecutorService) b.getValue()).execute(runnable);
        } else {
            runnable.run();
        }
    }
}
