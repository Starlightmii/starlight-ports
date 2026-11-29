package com.pantanal.server.content.utils;

import com.oplus.systemui.plugins.r8.C0369ma;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Mg;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final InterfaceC0206ge a;

    static {
        kotlin.a.b(new Function0<ScheduledExecutorService>() { // from class: com.pantanal.server.content.utils.ThreadExecutor$singleScheduledExecutor$2
            @Override // kotlin.jvm.functions.Function0
            public final ScheduledExecutorService invoke() {
                return Executors.newSingleThreadScheduledExecutor(new Mg("#se_single"));
            }
        });
        a = kotlin.a.b(new Function0<ThreadPoolExecutor>() { // from class: com.pantanal.server.content.utils.ThreadExecutor$governDefaultCacheExecutor$2
            @Override // kotlin.jvm.functions.Function0
            public final ThreadPoolExecutor invoke() {
                return new ThreadPoolExecutor(0, Runtime.getRuntime().availableProcessors(), 60L, TimeUnit.SECONDS, new SynchronousQueue(), new Mg("#sg_executor"));
            }
        });
    }

    public static C0369ma a() {
        return new C0369ma((ThreadPoolExecutor) a.getValue());
    }
}
