package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

import android.os.Handler;
import android.os.Looper;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.InterfaceC0679xd;
import com.oplus.systemui.plugins.seedling.engine.queueengine.EnqueueResult;
import com.oplus.systemui.plugins.seedling.engine.utils.ListenerContainer$RepeatStrategy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes.dex */
public final class B {
    public static final com.oplus.systemui.plugins.seedling.engine.queueengine.b j;
    public final q a;
    public final com.oplus.systemui.plugins.seedling.engine.queueengine.a b;
    public final Handler c;
    public final com.oplus.systemui.plugins.seedling.engine.queueengine.e d;
    public final AtomicReference e;
    public com.oplus.systemui.plugins.seedling.engine.utils.d f;
    public com.oplus.systemui.plugins.seedling.engine.utils.d g;
    public com.oplus.systemui.plugins.seedling.engine.utils.d h;
    public final AtomicBoolean i;

    static {
        com.oplus.systemui.plugins.seedling.engine.queueengine.a aVar = new com.oplus.systemui.plugins.seedling.engine.queueengine.a(0);
        y next = y.c;
        Intrinsics.checkNotNullParameter(next, "next");
        List strategies = H6.S(aVar, next);
        Intrinsics.checkNotNullParameter(strategies, "strategies");
        new ArrayList().addAll(strategies);
        com.oplus.systemui.plugins.seedling.engine.queueengine.a aVar2 = new com.oplus.systemui.plugins.seedling.engine.queueengine.a(2);
        Intrinsics.checkNotNullParameter(next, "next");
        j = new com.oplus.systemui.plugins.seedling.engine.queueengine.b(H6.S(aVar2, next));
    }

    public B(Looper looper, q stateMachine, com.oplus.systemui.plugins.seedling.engine.queueengine.a defaultEnqueueStrategy) {
        final int i = 1;
        final int i2 = 0;
        Intrinsics.checkNotNullParameter(looper, "looper");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        Intrinsics.checkNotNullParameter(defaultEnqueueStrategy, "defaultEnqueueStrategy");
        this.a = stateMachine;
        this.b = defaultEnqueueStrategy;
        this.c = new Handler(looper);
        com.oplus.systemui.plugins.seedling.engine.queueengine.e eVar = new com.oplus.systemui.plugins.seedling.engine.queueengine.e(defaultEnqueueStrategy);
        this.d = eVar;
        this.e = new AtomicReference();
        this.i = new AtomicBoolean(false);
        Consumer listener = new Consumer(this) { // from class: com.oplus.systemui.plugins.seedling.engine.statemachineengine.w
            public final /* synthetic */ B b;

            {
                this.b = this;
            }

            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                int i3 = i2;
                B b = this.b;
                com.oplus.systemui.plugins.seedling.engine.queueengine.e it = (com.oplus.systemui.plugins.seedling.engine.queueengine.e) obj;
                switch (i3) {
                    case 0:
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (b.i.get()) {
                            return;
                        }
                        synchronized (b.c) {
                            b.d(new u(b, 1));
                            b.d(new u(b, 0));
                            Unit unit = Unit.a;
                        }
                        return;
                    default:
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (b.i.get()) {
                            return;
                        }
                        synchronized (b.c) {
                            b.d(new u(b, 2));
                            Unit unit2 = Unit.a;
                        }
                        return;
                }
            }
        };
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (eVar.g == null) {
            ListenerContainer$RepeatStrategy listenerContainer$RepeatStrategy = ListenerContainer$RepeatStrategy.b;
            eVar.g = new com.oplus.systemui.plugins.seedling.engine.utils.d();
        }
        com.oplus.systemui.plugins.seedling.engine.utils.d dVar = eVar.g;
        if (dVar != null) {
            dVar.a(listener);
        }
        Consumer listener2 = new Consumer(this) { // from class: com.oplus.systemui.plugins.seedling.engine.statemachineengine.w
            public final /* synthetic */ B b;

            {
                this.b = this;
            }

            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                int i3 = i;
                B b = this.b;
                com.oplus.systemui.plugins.seedling.engine.queueengine.e it = (com.oplus.systemui.plugins.seedling.engine.queueengine.e) obj;
                switch (i3) {
                    case 0:
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (b.i.get()) {
                            return;
                        }
                        synchronized (b.c) {
                            b.d(new u(b, 1));
                            b.d(new u(b, 0));
                            Unit unit = Unit.a;
                        }
                        return;
                    default:
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (b.i.get()) {
                            return;
                        }
                        synchronized (b.c) {
                            b.d(new u(b, 2));
                            Unit unit2 = Unit.a;
                        }
                        return;
                }
            }
        };
        Intrinsics.checkNotNullParameter(listener2, "listener");
        if (eVar.f == null) {
            ListenerContainer$RepeatStrategy listenerContainer$RepeatStrategy2 = ListenerContainer$RepeatStrategy.b;
            eVar.f = new com.oplus.systemui.plugins.seedling.engine.utils.d();
        }
        com.oplus.systemui.plugins.seedling.engine.utils.d dVar2 = eVar.f;
        if (dVar2 != null) {
            dVar2.a(listener2);
        }
        t listener3 = new t(this, i);
        Intrinsics.checkNotNullParameter(listener3, "listener");
        if (eVar.h == null) {
            ListenerContainer$RepeatStrategy listenerContainer$RepeatStrategy3 = ListenerContainer$RepeatStrategy.b;
            eVar.h = new com.oplus.systemui.plugins.seedling.engine.utils.d();
        }
        com.oplus.systemui.plugins.seedling.engine.utils.d dVar3 = eVar.h;
        if (dVar3 != null) {
            dVar3.a(listener3);
        }
        stateMachine.b(new C() { // from class: com.oplus.systemui.plugins.seedling.engine.statemachineengine.x
            @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.C
            public final void a(StateMachineListener$Action stateMachineListener$Action, r arg) {
                B b = this.a;
                Intrinsics.checkNotNullParameter(stateMachineListener$Action, "<unused var>");
                Intrinsics.checkNotNullParameter(arg, "arg");
                synchronized (b.c) {
                    b.a(arg.b, EventResult.b);
                    Unit unit = Unit.a;
                }
            }
        });
    }

    public final void a(C0822a c0822a, EventResult eventResult) {
        e(eventResult);
        if (Intrinsics.areEqual(this.e.get(), c0822a)) {
            this.e.set(null);
        }
        com.oplus.systemui.plugins.seedling.engine.utils.d dVar = this.g;
        if (dVar != null) {
            dVar.c(new l(c0822a, eventResult, this, 1));
        }
        com.oplus.systemui.plugins.seedling.engine.queueengine.e eVar = this.d;
        synchronized (eVar) {
            if (eVar.d.remove(c0822a)) {
                eVar.c();
            }
        }
        d(new u(this, 0));
    }

    public final boolean b() {
        boolean z;
        com.oplus.systemui.plugins.seedling.engine.queueengine.e eVar = this.d;
        synchronized (eVar) {
            z = eVar.c.isEmpty() && eVar.d.isEmpty();
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0057  */
    public final EnqueueResult c(C0822a event, com.oplus.systemui.plugins.seedling.engine.queueengine.c enqueueStrategy) {
        C0822a c0822a;
        Object obj;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(enqueueStrategy, "enqueueStrategy");
        if (this.i.get()) {
            com.oplus.systemui.plugins.common.util.o.B("Engine", "StateMachineHandler", "statemachine handler already stopped", 8);
            return EnqueueResult.d;
        }
        if (enqueueStrategy instanceof z) {
            c0822a = (C0822a) this.e.get();
        } else {
            c0822a = null;
            if (enqueueStrategy instanceof com.oplus.systemui.plugins.seedling.engine.queueengine.b) {
                com.oplus.systemui.plugins.seedling.engine.queueengine.b bVar = (com.oplus.systemui.plugins.seedling.engine.queueengine.b) enqueueStrategy;
                InterfaceC0679xd cls = Reflection.getOrCreateKotlinClass(z.class);
                bVar.getClass();
                Intrinsics.checkNotNullParameter(cls, "cls");
                ArrayList arrayList = bVar.a;
                int size = arrayList.size();
                int i = 0;
                do {
                    if (i >= size) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i);
                    i++;
                } while (!cls.isInstance((com.oplus.systemui.plugins.seedling.engine.queueengine.c) obj));
                if (obj != null) {
                    c0822a = (C0822a) this.e.get();
                }
            }
        }
        EnqueueResult enqueueResultA = this.d.a(event, enqueueStrategy);
        if (c0822a != null) {
            this.a.l(c0822a);
        }
        return enqueueResultA;
    }

    public final void d(Runnable runnable) {
        Handler handler = this.c;
        if (Intrinsics.areEqual(handler.getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    public final void e(EventResult eventResult) {
        int iOrdinal = eventResult.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
            throw new NoWhenBranchMatchedException();
        }
    }
}
