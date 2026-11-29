package com.oplus.channel.server.utils;

import com.oplus.channel.server.utils.AsyncCallExecutor;
import com.oplus.systemui.livealert.classic.source.d;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class AsyncCallExecutor {
    private static final int CORE_THREAD_POOL_SIZE = 1;
    public static final Companion Companion = new Companion(null);
    private static final InterfaceC0206ge INSTANCE$delegate = a.b(new Function0<AsyncCallExecutor>() { // from class: com.oplus.channel.server.utils.AsyncCallExecutor$Companion$INSTANCE$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AsyncCallExecutor invoke() {
            return new AsyncCallExecutor();
        }
    });
    private static final int MAX_THREAD_POOL_SIZE = 8;
    private static final String TAG = "AsyncCallExecutor";
    private static final long TASK_TIME_OUT = 10;
    private static final String THREAD_POOL_NAME = "channel-async-call";
    private static final long TIME_EXECUTOR_KEEP_ALIVE = 60;
    private final InterfaceC0206ge task$delegate = a.b(new Function0<ThreadPoolExecutor>() { // from class: com.oplus.channel.server.utils.AsyncCallExecutor$task$2
        @Override // kotlin.jvm.functions.Function0
        public final ThreadPoolExecutor invoke() {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 8, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("channel-async-call"));
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            return threadPoolExecutor;
        }
    });

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AsyncCallExecutor getINSTANCE() {
            return (AsyncCallExecutor) AsyncCallExecutor.INSTANCE$delegate.getValue();
        }

        private Companion() {
        }
    }

    private final ThreadPoolExecutor getTask() {
        return (ThreadPoolExecutor) this.task$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: run$lambda-0, reason: not valid java name */
    public static final void m14run$lambda0(String clientName, Function0 action) {
        Intrinsics.checkNotNullParameter(clientName, "$clientName");
        Intrinsics.checkNotNullParameter(action, "$action");
        LogUtil.d(TAG, Intrinsics.stringPlus("run. task submit... : ", clientName));
        action.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: run$lambda-3, reason: not valid java name */
    public static final Result m15run$lambda3(AsyncCallExecutor this$0, Future future, String clientName) {
        Object objA;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(clientName, "$clientName");
        try {
            objA = future.get(TASK_TIME_OUT, TimeUnit.SECONDS);
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            future.cancel(true);
            LogUtil.e(TAG, "run. e: " + ((Object) thA.getMessage()) + ": " + clientName);
        }
        return new Result(objA);
    }

    public final void run(final String clientName, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(clientName, "clientName");
        Intrinsics.checkNotNullParameter(action, "action");
        LogUtil.d(TAG, Intrinsics.stringPlus("run. task handle... : ", clientName));
        final Future<?> futureSubmit = getTask().submit(new d(8, clientName, action));
        CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.systemui.plugins.r8.H2
            @Override // java.util.function.Supplier
            public final Object get() {
                return AsyncCallExecutor.m15run$lambda3(this.a, futureSubmit, clientName);
            }
        });
    }
}
