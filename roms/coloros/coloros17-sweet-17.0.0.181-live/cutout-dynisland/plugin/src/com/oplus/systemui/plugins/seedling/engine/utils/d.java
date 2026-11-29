package com.oplus.systemui.plugins.seedling.engine.utils;

import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.h;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public final ListenerContainer$RepeatStrategy a;
    public final ListenerContainer$RetentionStrategy b;
    public final boolean c;
    public final boolean d;
    public final ArrayList e;
    public final AtomicBoolean f;

    public d() {
        ListenerContainer$RepeatStrategy repeatStrategy = ListenerContainer$RepeatStrategy.b;
        ListenerContainer$RetentionStrategy retentionStrategy = ListenerContainer$RetentionStrategy.b;
        Intrinsics.checkNotNullParameter(repeatStrategy, "repeatStrategy");
        Intrinsics.checkNotNullParameter(retentionStrategy, "retentionStrategy");
        this.a = repeatStrategy;
        this.b = retentionStrategy;
        this.c = true;
        this.d = true;
        this.e = new ArrayList();
        this.f = new AtomicBoolean(false);
    }

    public static int d(Object obj) {
        if (!(obj instanceof b)) {
            return 50;
        }
        b bVar = (b) obj;
        if (bVar.a() < 0) {
            return 0;
        }
        if (bVar.a() > 99) {
            return 99;
        }
        return bVar.a();
    }

    public final boolean a(Object obj) {
        boolean z;
        synchronized (this.e) {
            try {
                z = true;
                if (this.e.contains(obj)) {
                    int iOrdinal = this.a.ordinal();
                    if (iOrdinal == 0) {
                        z = false;
                    } else if (iOrdinal == 1) {
                        this.e.remove(obj);
                        b(obj);
                    } else {
                        if (iOrdinal != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        b(obj);
                    }
                } else {
                    b(obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final void b(Object obj) {
        int iD = d(obj);
        ArrayList arrayList = this.e;
        if (arrayList.isEmpty()) {
            arrayList.add(obj);
            return;
        }
        if (arrayList.size() == 1) {
            if (iD < d(arrayList.get(0))) {
                arrayList.add(0, obj);
                return;
            } else {
                arrayList.add(obj);
                return;
            }
        }
        if (iD >= d(L6.h0(arrayList))) {
            arrayList.add(obj);
            return;
        }
        if (iD < d(L6.b0(arrayList))) {
            arrayList.add(0, obj);
            return;
        }
        int size = arrayList.size();
        for (int i = 1; i < size; i++) {
            if (iD < d(arrayList.get(i))) {
                arrayList.add(i, obj);
                return;
            }
        }
    }

    public final void c(Consumer consumer) {
        Object objA;
        Object objA2;
        Object objA3;
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        AtomicBoolean atomicBoolean = this.f;
        boolean z = this.c;
        ListenerContainer$RetentionStrategy listenerContainer$RetentionStrategy = this.b;
        boolean z2 = this.d;
        if (!z) {
            atomicBoolean.set(true);
            boolean z3 = false;
            for (Object obj : g()) {
                try {
                    consumer.accept(obj);
                    objA = Unit.a;
                } catch (Throwable th) {
                    objA = kotlin.b.a(th);
                }
                Throwable thA = Result.a(objA);
                if (thA != null) {
                    com.heytap.log.core.bean.b.l("ListenerContainer", new h(thA, 2));
                    if (listenerContainer$RetentionStrategy == ListenerContainer$RetentionStrategy.c) {
                        f(obj);
                    }
                    if (z2) {
                        atomicBoolean.set(false);
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Any");
                        throw new ObjectException(obj, null, thA);
                    }
                    z3 = true;
                }
                if (z3) {
                    break;
                }
            }
            atomicBoolean.set(false);
            return;
        }
        atomicBoolean.set(true);
        if (!z2) {
            for (Object obj2 : g()) {
                try {
                    consumer.accept(obj2);
                    objA2 = Unit.a;
                } catch (Throwable th2) {
                    objA2 = kotlin.b.a(th2);
                }
                Throwable thA2 = Result.a(objA2);
                if (thA2 != null) {
                    com.heytap.log.core.bean.b.l("ListenerContainer", new h(thA2, 4));
                    if (listenerContainer$RetentionStrategy == ListenerContainer$RetentionStrategy.c) {
                        f(obj2);
                    }
                }
            }
            atomicBoolean.set(false);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : g()) {
            try {
                consumer.accept(obj3);
                objA3 = Unit.a;
            } catch (Throwable th3) {
                objA3 = kotlin.b.a(th3);
            }
            Throwable thA3 = Result.a(objA3);
            if (thA3 != null) {
                com.heytap.log.core.bean.b.l("ListenerContainer", new h(thA3, 3));
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Any");
                arrayList.add(new ObjectException(obj3, null, thA3));
                if (listenerContainer$RetentionStrategy == ListenerContainer$RetentionStrategy.c) {
                    f(obj3);
                }
            }
        }
        atomicBoolean.set(false);
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == 1) {
            throw ((Throwable) arrayList.get(0));
        }
        throw new CombinationException(arrayList.size() + " listeners invoke exception", arrayList);
    }

    public final int e() {
        int size;
        synchronized (this.e) {
            size = this.e.size();
        }
        return size;
    }

    public final boolean f(Object obj) {
        boolean zRemove;
        synchronized (this.e) {
            zRemove = this.e.remove(obj);
        }
        return zRemove;
    }

    public final List g() {
        List listR0;
        synchronized (this.e) {
            try {
                if (this.b == ListenerContainer$RetentionStrategy.d) {
                    listR0 = L6.r0(this.e);
                    this.e.clear();
                } else {
                    listR0 = L6.r0(this.e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return listR0;
    }

    public final String toString() {
        return "ListenerContainer(repeatStrategy=" + this.a + ", retentionStrategy=" + this.b + ", isolationInvoke=" + this.c + ", size=" + e() + ", runningFlag=" + this.f + ")";
    }
}
