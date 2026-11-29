package com.pantanal.fundation.internal.thread;

import com.oplus.channel.server.utils.NamedThreadFactory;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.C0369ma;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.RejectedExecutionHandlerC0671x5;
import com.oplus.systemui.plugins.r8.S8;
import com.oplus.systemui.plugins.r8.ThreadFactoryC0088c7;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final InterfaceC0206ge a = kotlin.a.b(new Function0<f>() { // from class: com.pantanal.fundation.internal.thread.DispatchersUtil$cardServerDispatcher$2
        @Override // kotlin.jvm.functions.Function0
        public final f invoke() {
            InterfaceC0206ge interfaceC0206ge = a.a;
            ExecutorService single = Executors.newSingleThreadExecutor(new ThreadFactoryC0088c7("pcs_server", 1));
            Intrinsics.checkNotNullExpressionValue(single, "single");
            return new C0369ma(single);
        }
    });
    public static final InterfaceC0206ge b = kotlin.a.b(new Function0<f>() { // from class: com.pantanal.fundation.internal.thread.DispatchersUtil$queryInfoDispatcher$2
        @Override // kotlin.jvm.functions.Function0
        public final f invoke() {
            Object objA;
            InterfaceC0206ge interfaceC0206ge = a.a;
            try {
                int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                ILog.DefaultImpls.i$default(Oh.b, "DispatchersUtil", "core = " + iAvailableProcessors, false, null, false, 0, false, null, 252, null);
                objA = Integer.valueOf(iAvailableProcessors);
            } catch (Throwable th) {
                objA = b.a(th);
            }
            if (Result.a(objA) != null) {
                ILog.DefaultImpls.e$default(Oh.b, "DispatchersUtil", "availableProcessors error, use default count:8", false, null, false, 0, false, null, 252, null);
            }
            if (objA instanceof Result.Failure) {
                objA = 8;
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, ((Number) objA).intValue() * 2, 120L, TimeUnit.SECONDS, new LinkedBlockingQueue(200), new NamedThreadFactory("pcs_query"), new RejectedExecutionHandlerC0671x5());
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            return new C0369ma(threadPoolExecutor);
        }
    });
    public static final InterfaceC0206ge c = kotlin.a.b(new Function0<f>() { // from class: com.pantanal.fundation.internal.thread.DispatchersUtil$decisionAppDispatcher$2
        @Override // kotlin.jvm.functions.Function0
        public final f invoke() {
            InterfaceC0206ge interfaceC0206ge = a.a;
            ExecutorService single = Executors.newSingleThreadExecutor(new ThreadFactoryC0088c7("pcs_decision", 1));
            Intrinsics.checkNotNullExpressionValue(single, "single");
            return new C0369ma(single);
        }
    });

    static {
        kotlin.a.b(new Function0<f>() { // from class: com.pantanal.fundation.internal.thread.DispatchersUtil$cardConvertDispatcher$2
            @Override // kotlin.jvm.functions.Function0
            public final f invoke() {
                S8 s8 = new S8(0);
                InterfaceC0206ge interfaceC0206ge = a.a;
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 120L, TimeUnit.SECONDS, new LinkedBlockingQueue(), s8);
                threadPoolExecutor.allowCoreThreadTimeOut(true);
                return new C0369ma(threadPoolExecutor);
            }
        });
    }

    public static final void a(f fVar) {
        Object objA;
        Object objA2;
        Object objA3;
        try {
            ILog.DefaultImpls.i$default(Oh.b, "DispatchersUtil", "cancelChildren " + fVar, false, null, false, 0, false, null, 252, null);
            kotlinx.coroutines.a.b(fVar);
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.i$default(Oh.b, "DispatchersUtil", com.heytap.log.a.B("cancelChildren fail ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
        }
        try {
            ILog.DefaultImpls.i$default(Oh.b, "DispatchersUtil", "cancel " + fVar, false, null, false, 0, false, null, 252, null);
            kotlinx.coroutines.a.a(fVar, null);
            objA2 = Unit.a;
        } catch (Throwable th2) {
            objA2 = b.a(th2);
        }
        Throwable thA2 = Result.a(objA2);
        if (thA2 != null) {
            ILog.DefaultImpls.i$default(Oh.b, "DispatchersUtil", com.heytap.log.a.B("cancel fail ", thA2.getMessage()), false, null, false, 0, false, null, 252, null);
        }
        try {
            ILog.DefaultImpls.i$default(Oh.b, "DispatchersUtil", "close " + fVar, false, null, false, 0, false, null, 252, null);
            Intrinsics.checkNotNull(fVar, "null cannot be cast to non-null type kotlinx.coroutines.ExecutorCoroutineDispatcher");
            fVar.close();
            objA3 = Unit.a;
        } catch (Throwable th3) {
            objA3 = b.a(th3);
        }
        Throwable thA3 = Result.a(objA3);
        if (thA3 != null) {
            ILog.DefaultImpls.i$default(Oh.b, "DispatchersUtil", com.heytap.log.a.B("close fail ", thA3.getMessage()), false, null, false, 0, false, null, 252, null);
        }
    }
}
