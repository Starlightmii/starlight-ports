package com.google.common.util.concurrent;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
abstract class a<V> extends b7.a implements d0 {
    private static final AbstractC0008a ATOMIC_HELPER;
    static final boolean GENERATE_CANCELLATION_CAUSES;
    private static final long SPIN_THRESHOLD_NANOS = 1000;
    volatile AbstractFuture.c listenersField;
    volatile Object valueField;
    volatile e waitersField;
    static final Object NULL = new Object();
    static final c0 log = new c0(AbstractFuture.class);

    /* JADX INFO: renamed from: com.google.common.util.concurrent.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0008a {
        public abstract String a();

        public abstract boolean b(a aVar, AbstractFuture.c cVar, AbstractFuture.c cVar2);

        public abstract boolean c(a aVar, Object obj, Object obj2);

        public abstract boolean d(a aVar, e eVar, e eVar2);

        public abstract AbstractFuture.c e(a aVar, AbstractFuture.c cVar);

        public abstract e f(a aVar, e eVar);

        public abstract void g(e eVar, e eVar2);

        public abstract void h(e eVar, Thread thread);
    }

    public static final class b extends AbstractC0008a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final AtomicReferenceFieldUpdater<e, Thread> f6733a = AtomicReferenceFieldUpdater.newUpdater(e.class, Thread.class, "thread");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final AtomicReferenceFieldUpdater<e, e> f6734b = AtomicReferenceFieldUpdater.newUpdater(e.class, e.class, "next");
        private static final AtomicReferenceFieldUpdater<? super a<?>, e> c = AtomicReferenceFieldUpdater.newUpdater(a.class, e.class, "waitersField");
        private static final AtomicReferenceFieldUpdater<? super a<?>, AbstractFuture.c> d = AtomicReferenceFieldUpdater.newUpdater(a.class, AbstractFuture.c.class, "listenersField");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final AtomicReferenceFieldUpdater<? super a<?>, Object> f6735e = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "valueField");

        @Override // com.google.common.util.concurrent.a.AbstractC0008a
        public final String a() {
            return "AtomicReferenceFieldUpdaterAtomicHelper";
        }

        @Override // com.google.common.util.concurrent.a.AbstractC0008a
        public final boolean b(a aVar, AbstractFuture.c cVar, AbstractFuture.c cVar2) {
            return d.compareAndSet(aVar, cVar, cVar2);
        }

        @Override // com.google.common.util.concurrent.a.AbstractC0008a
        public final boolean c(a aVar, Object obj, Object obj2) {
            return f6735e.compareAndSet(aVar, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.a.AbstractC0008a
        public final boolean d(a aVar, e eVar, e eVar2) {
            return c.compareAndSet(aVar, eVar, eVar2);
        }

        @Override // com.google.common.util.concurrent.a.AbstractC0008a
        public final AbstractFuture.c e(a aVar, AbstractFuture.c cVar) {
            return d.getAndSet(aVar, cVar);
        }

        @Override // com.google.common.util.concurrent.a.AbstractC0008a
        public final e f(a aVar, e eVar) {
            return c.getAndSet(aVar, eVar);
        }

        @Override // com.google.common.util.concurrent.a.AbstractC0008a
        public final void g(e eVar, e eVar2) {
            f6734b.lazySet(eVar, eVar2);
        }

        @Override // com.google.common.util.concurrent.a.AbstractC0008a
        public final void h(e eVar, Thread thread) {
            f6733a.lazySet(eVar, thread);
        }
    }

    public static final class c extends AbstractC0008a {
        @Override // com.google.common.util.concurrent.a.AbstractC0008a
        public final String a() {
            return "SynchronizedHelper";
        }

        @Override // com.google.common.util.concurrent.a.AbstractC0008a
        public final boolean b(a aVar, AbstractFuture.c cVar, AbstractFuture.c cVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.listenersField != cVar) {
                        return false;
                    }
                    aVar.listenersField = cVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.a.AbstractC0008a
        public final boolean c(a aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                try {
                    if (aVar.valueField != obj) {
                        return false;
                    }
                    aVar.valueField = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.a.AbstractC0008a
        public final boolean d(a aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.waitersField != eVar) {
                        return false;
                    }
                    aVar.waitersField = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.a.AbstractC0008a
        public final AbstractFuture.c e(a aVar, AbstractFuture.c cVar) {
            AbstractFuture.c cVar2;
            synchronized (aVar) {
                try {
                    cVar2 = aVar.listenersField;
                    if (cVar2 != cVar) {
                        aVar.listenersField = cVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return cVar2;
        }

        @Override // com.google.common.util.concurrent.a.AbstractC0008a
        public final e f(a aVar, e eVar) {
            e eVar2;
            synchronized (aVar) {
                try {
                    eVar2 = aVar.waitersField;
                    if (eVar2 != eVar) {
                        aVar.waitersField = eVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return eVar2;
        }

        @Override // com.google.common.util.concurrent.a.AbstractC0008a
        public final void g(e eVar, e eVar2) {
            eVar.next = eVar2;
        }

        @Override // com.google.common.util.concurrent.a.AbstractC0008a
        public final void h(e eVar, Thread thread) {
            eVar.thread = thread;
        }
    }

    public static final class d extends AbstractC0008a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Unsafe f6736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final long f6737b;
        static final long c;
        static final long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final long f6738e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final long f6739f;

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e3) {
                    throw new RuntimeException("Could not initialize intrinsics", e3.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: com.google.common.util.concurrent.b
                    @Override // java.security.PrivilegedExceptionAction
                    public final Object run() {
                        return a.d.i();
                    }
                });
            }
            try {
                c = unsafe.objectFieldOffset(a.class.getDeclaredField("waitersField"));
                f6737b = unsafe.objectFieldOffset(a.class.getDeclaredField("listenersField"));
                d = unsafe.objectFieldOffset(a.class.getDeclaredField("valueField"));
                f6738e = unsafe.objectFieldOffset(e.class.getDeclaredField("thread"));
                f6739f = unsafe.objectFieldOffset(e.class.getDeclaredField("next"));
                f6736a = unsafe;
            } catch (NoSuchFieldException e10) {
                throw new RuntimeException(e10);
            }
        }

        public static /* synthetic */ Unsafe i() throws IllegalAccessException {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            throw new NoSuchFieldError("the Unsafe");
        }

        @Override // com.google.common.util.concurrent.a.AbstractC0008a
        public final String a() {
            return "UnsafeAtomicHelper";
        }

        @Override // com.google.common.util.concurrent.a.AbstractC0008a
        public final boolean b(a aVar, AbstractFuture.c cVar, AbstractFuture.c cVar2) {
            return f6736a.compareAndSwapObject(aVar, f6737b, cVar, cVar2);
        }

        @Override // com.google.common.util.concurrent.a.AbstractC0008a
        public final boolean c(a aVar, Object obj, Object obj2) {
            return f6736a.compareAndSwapObject(aVar, d, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.a.AbstractC0008a
        public final boolean d(a aVar, e eVar, e eVar2) {
            return f6736a.compareAndSwapObject(aVar, c, eVar, eVar2);
        }

        @Override // com.google.common.util.concurrent.a.AbstractC0008a
        public final AbstractFuture.c e(a aVar, AbstractFuture.c cVar) {
            AbstractFuture.c cVar2;
            do {
                cVar2 = aVar.listenersField;
                if (cVar == cVar2) {
                    return cVar2;
                }
            } while (!b(aVar, cVar2, cVar));
            return cVar2;
        }

        @Override // com.google.common.util.concurrent.a.AbstractC0008a
        public final e f(a aVar, e eVar) {
            e eVar2;
            do {
                eVar2 = aVar.waitersField;
                if (eVar == eVar2) {
                    return eVar2;
                }
            } while (!d(aVar, eVar2, eVar));
            return eVar2;
        }

        @Override // com.google.common.util.concurrent.a.AbstractC0008a
        public final void g(e eVar, e eVar2) {
            f6736a.putObject(eVar, f6739f, eVar2);
        }

        @Override // com.google.common.util.concurrent.a.AbstractC0008a
        public final void h(e eVar, Thread thread) {
            f6736a.putObject(eVar, f6738e, thread);
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f6740a = new e();
        volatile e next;
        volatile Thread thread;

        public e() {
            a.access$000(this, Thread.currentThread());
        }
    }

    static {
        boolean z10;
        AbstractC0008a cVar;
        Throwable th;
        AbstractC0008a dVar;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z10 = false;
        }
        GENERATE_CANCELLATION_CAUSES = z10;
        String property = System.getProperty("java.runtime.name", "");
        Throwable e3 = null;
        if (property == null || property.contains("Android")) {
            try {
                dVar = new d();
            } catch (Error | Exception e10) {
                try {
                    cVar = new b();
                } catch (Error | Exception e11) {
                    e3 = e11;
                    cVar = new c();
                }
                AbstractC0008a abstractC0008a = cVar;
                th = e10;
                dVar = abstractC0008a;
            }
        } else {
            try {
                dVar = new b();
            } catch (NoClassDefFoundError unused2) {
                dVar = new c();
            }
        }
        th = null;
        ATOMIC_HELPER = dVar;
        if (e3 != null) {
            c0 c0Var = log;
            Logger loggerA = c0Var.a();
            Level level = Level.SEVERE;
            loggerA.log(level, "UnsafeAtomicHelper is broken!", th);
            c0Var.a().log(level, "AtomicReferenceFieldUpdaterAtomicHelper is broken!", e3);
        }
    }

    public static void access$000(e eVar, Thread thread) {
        ATOMIC_HELPER.h(eVar, thread);
    }

    public static void access$100(e eVar, e eVar2) {
        ATOMIC_HELPER.g(eVar, eVar2);
    }

    public static String atomicHelperTypeForTest() {
        return ATOMIC_HELPER.a();
    }

    public static boolean casValue(a<?> aVar, Object obj, Object obj2) {
        return ATOMIC_HELPER.c(aVar, obj, obj2);
    }

    public final void a(e eVar) {
        eVar.thread = null;
        while (true) {
            e eVar2 = this.waitersField;
            if (eVar2 == e.f6740a) {
                return;
            }
            e eVar3 = null;
            while (eVar2 != null) {
                e eVar4 = eVar2.next;
                if (eVar2.thread != null) {
                    eVar3 = eVar2;
                } else if (eVar3 != null) {
                    eVar3.next = eVar4;
                    if (eVar3.thread == null) {
                    }
                } else if (!ATOMIC_HELPER.d(this, eVar2, eVar4)) {
                }
                eVar2 = eVar4;
            }
            return;
        }
    }

    public final V blockingGet(long j2, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j2);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.valueField;
        if ((obj != null) && AbstractFuture.notInstanceOfDelegatingToFuture(obj)) {
            return (V) AbstractFuture.getDoneValue(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= SPIN_THRESHOLD_NANOS) {
            e eVar = this.waitersField;
            if (eVar != e.f6740a) {
                e eVar2 = new e();
                while (true) {
                    access$100(eVar2, eVar);
                    if (ATOMIC_HELPER.d(this, eVar, eVar2)) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(eVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.valueField;
                            if ((obj2 != null) && AbstractFuture.notInstanceOfDelegatingToFuture(obj2)) {
                                return (V) AbstractFuture.getDoneValue(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= SPIN_THRESHOLD_NANOS);
                        a(eVar2);
                        break;
                    }
                    eVar = this.waitersField;
                    if (eVar == e.f6740a) {
                    }
                }
            }
            Object obj3 = this.valueField;
            Objects.requireNonNull(obj3);
            return (V) AbstractFuture.getDoneValue(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.valueField;
            if ((obj4 != null) && AbstractFuture.notInstanceOfDelegatingToFuture(obj4)) {
                return (V) AbstractFuture.getDoneValue(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbK = dc.a.k("Waited ", j2, " ");
        sbK.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbK.toString();
        if (nanos + SPIN_THRESHOLD_NANOS < 0) {
            String strL = androidx.view.e.l(string3, " (plus ");
            long j3 = -nanos;
            long jConvert = timeUnit.convert(j3, TimeUnit.NANOSECONDS);
            long nanos2 = j3 - timeUnit.toNanos(jConvert);
            boolean z10 = jConvert == 0 || nanos2 > SPIN_THRESHOLD_NANOS;
            if (jConvert > 0) {
                String strL2 = strL + jConvert + " " + lowerCase;
                if (z10) {
                    strL2 = androidx.view.e.l(strL2, ",");
                }
                strL = androidx.view.e.l(strL2, " ");
            }
            if (z10) {
                strL = strL + nanos2 + " nanoseconds ";
            }
            string3 = androidx.view.e.l(strL, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(androidx.view.e.l(string3, " but future completed as timeout expired"));
        }
        throw new TimeoutException(dc.a.e(string3, " for ", string));
    }

    public final boolean casListeners(AbstractFuture.c cVar, AbstractFuture.c cVar2) {
        return ATOMIC_HELPER.b(this, cVar, cVar2);
    }

    public final AbstractFuture.c gasListeners(AbstractFuture.c cVar) {
        return ATOMIC_HELPER.e(this, cVar);
    }

    public final AbstractFuture.c listeners() {
        return this.listenersField;
    }

    public final void releaseWaiters() {
        for (e eVarF = ATOMIC_HELPER.f(this, e.f6740a); eVarF != null; eVarF = eVarF.next) {
            Thread thread = eVarF.thread;
            if (thread != null) {
                eVarF.thread = null;
                LockSupport.unpark(thread);
            }
        }
    }

    public final Object value() {
        return this.valueField;
    }

    public final V blockingGet() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.valueField;
            if ((obj2 != null) & AbstractFuture.notInstanceOfDelegatingToFuture(obj2)) {
                return (V) AbstractFuture.getDoneValue(obj2);
            }
            e eVar = this.waitersField;
            if (eVar != e.f6740a) {
                e eVar2 = new e();
                do {
                    access$100(eVar2, eVar);
                    if (ATOMIC_HELPER.d(this, eVar, eVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.valueField;
                            } else {
                                a(eVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & AbstractFuture.notInstanceOfDelegatingToFuture(obj)));
                        return (V) AbstractFuture.getDoneValue(obj);
                    }
                    eVar = this.waitersField;
                } while (eVar != e.f6740a);
            }
            Object obj3 = this.valueField;
            Objects.requireNonNull(obj3);
            return (V) AbstractFuture.getDoneValue(obj3);
        }
        throw new InterruptedException();
    }
}
