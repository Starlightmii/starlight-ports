package com.oplus.systemui.plugins.r8;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractFutureC0721z implements Future {
    public static final boolean e = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger f = Logger.getLogger(AbstractFutureC0721z.class.getName());
    public static final AbstractC0324kl g;
    public static final Object h;
    public volatile Object b;
    public volatile C0609v c;
    public volatile C0693y d;

    static {
        AbstractC0324kl c0665x;
        try {
            c0665x = new C0637w(AtomicReferenceFieldUpdater.newUpdater(C0693y.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C0693y.class, C0693y.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC0721z.class, C0693y.class, "d"), AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC0721z.class, C0609v.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC0721z.class, Object.class, "b"));
            th = null;
        } catch (Throwable th) {
            th = th;
            c0665x = new C0665x();
        }
        g = c0665x;
        if (th != null) {
            f.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static void b(AbstractFutureC0721z abstractFutureC0721z) {
        C0693y c0693y;
        C0609v c0609v;
        do {
            c0693y = abstractFutureC0721z.d;
        } while (!g.k(abstractFutureC0721z, c0693y, C0693y.c));
        while (c0693y != null) {
            Thread thread = c0693y.a;
            if (thread != null) {
                c0693y.a = null;
                LockSupport.unpark(thread);
            }
            c0693y = c0693y.b;
        }
        do {
            c0609v = abstractFutureC0721z.c;
        } while (!g.i(abstractFutureC0721z, c0609v));
        C0609v c0609v2 = null;
        while (c0609v != null) {
            C0609v c0609v3 = c0609v.a;
            c0609v.a = c0609v2;
            c0609v2 = c0609v;
            c0609v = c0609v3;
        }
        while (c0609v2 != null) {
            c0609v2 = c0609v2.a;
            try {
                throw null;
            } catch (RuntimeException e2) {
                f.log(Level.SEVERE, "RuntimeException while executing runnable null with executor null", (Throwable) e2);
            }
        }
    }

    public static Object c(Object obj) throws ExecutionException {
        if (obj instanceof C0553t) {
            CancellationException cancellationException = ((C0553t) obj).a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof AbstractC0581u) {
            ((AbstractC0581u) obj).getClass();
            throw new ExecutionException((Throwable) null);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    public static Object d(AbstractFutureC0721z abstractFutureC0721z) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = abstractFutureC0721z.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public final void a(StringBuilder sb) {
        try {
            Object objD = d(this);
            sb.append("SUCCESS, result=[");
            sb.append(objD == this ? "this future" : String.valueOf(objD));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e3) {
            sb.append("FAILURE, cause=[");
            sb.append(e3.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        C0553t c0553t;
        Object obj = this.b;
        if (obj != null) {
            return false;
        }
        if (e) {
            c0553t = new C0553t(z, new CancellationException("Future.cancel() was called."));
        } else {
            c0553t = z ? C0553t.b : C0553t.c;
        }
        if (!g.j(this, obj, c0553t)) {
            return false;
        }
        b(this);
        return true;
    }

    public final void e(C0693y c0693y) {
        c0693y.a = null;
        while (true) {
            C0693y c0693y2 = this.d;
            if (c0693y2 == C0693y.c) {
                return;
            }
            C0693y c0693y3 = null;
            while (c0693y2 != null) {
                C0693y c0693y4 = c0693y2.b;
                if (c0693y2.a != null) {
                    c0693y3 = c0693y2;
                } else if (c0693y3 != null) {
                    c0693y3.b = c0693y4;
                    if (c0693y3.a == null) {
                    }
                } else if (!g.k(this, c0693y2, c0693y4)) {
                }
                c0693y2 = c0693y4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.b;
        if (obj != null) {
            return c(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C0693y c0693y = this.d;
            C0693y c0693y2 = C0693y.c;
            if (c0693y != c0693y2) {
                C0693y c0693y3 = new C0693y();
                while (true) {
                    AbstractC0324kl abstractC0324kl = g;
                    abstractC0324kl.E(c0693y3, c0693y);
                    if (abstractC0324kl.k(this, c0693y, c0693y3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                e(c0693y3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.b;
                            if (obj2 != null) {
                                return c(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        e(c0693y3);
                        break;
                    }
                    c0693y = this.d;
                    if (c0693y == c0693y2) {
                    }
                }
            }
            return c(this.b);
        }
        while (nanos > 0) {
            Object obj3 = this.b;
            if (obj3 != null) {
                return c(obj3);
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
        String strF = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String strF2 = com.heytap.log.a.f(strF, " (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strF3 = strF2 + jConvert + " " + lowerCase;
                if (z) {
                    strF3 = com.heytap.log.a.f(strF3, ",");
                }
                strF2 = com.heytap.log.a.f(strF3, " ");
            }
            if (z) {
                strF2 = strF2 + nanos2 + " nanoseconds ";
            }
            strF = com.heytap.log.a.f(strF2, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(com.heytap.log.a.f(strF, " but future completed as timeout expired"));
        }
        throw new TimeoutException(com.heytap.log.a.g(strF, " for ", string));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.b instanceof C0553t;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.b != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.b instanceof C0553t) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e2) {
                str = "Exception thrown from implementation: " + e2.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.b;
            if (obj2 != null) {
                return c(obj2);
            }
            C0693y c0693y = this.d;
            C0693y c0693y2 = C0693y.c;
            if (c0693y != c0693y2) {
                C0693y c0693y3 = new C0693y();
                do {
                    AbstractC0324kl abstractC0324kl = g;
                    abstractC0324kl.E(c0693y3, c0693y);
                    if (abstractC0324kl.k(this, c0693y, c0693y3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.b;
                            } else {
                                e(c0693y3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return c(obj);
                    }
                    c0693y = this.d;
                } while (c0693y != c0693y2);
            }
            return c(this.b);
        }
        throw new InterruptedException();
    }
}
