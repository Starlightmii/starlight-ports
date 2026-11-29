package com.google.common.util.concurrent;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractFuture<V> extends com.google.common.util.concurrent.a<V> {

    public static final class Failure {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final Failure f6712b = new Failure(new Throwable("Failure occurred while trying to finish a future.") { // from class: com.google.common.util.concurrent.AbstractFuture.Failure.1
            @Override // java.lang.Throwable
            public Throwable fillInStackTrace() {
                return this;
            }
        });

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f6713a;

        public Failure(Throwable th) {
            th.getClass();
            this.f6713a = th;
        }
    }

    public static final class a {
        static final a c;
        static final a d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f6714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Throwable f6715b;

        static {
            if (com.google.common.util.concurrent.a.GENERATE_CANCELLATION_CAUSES) {
                d = null;
                c = null;
            } else {
                d = new a(null, false);
                c = new a(null, true);
            }
        }

        public a(Throwable th, boolean z10) {
            this.f6714a = z10;
            this.f6715b = th;
        }
    }

    public static final class b<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AbstractFuture<V> f6716a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final d0 f6717b;

        public b(AbstractFuture abstractFuture, d0 d0Var) {
            this.f6716a = abstractFuture;
            this.f6717b = d0Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f6716a.value() != this) {
                return;
            }
            if (com.google.common.util.concurrent.a.casValue(this.f6716a, this, AbstractFuture.g(this.f6717b))) {
                AbstractFuture.e(this.f6716a, false);
            }
        }
    }

    public interface d<V> extends d0 {
    }

    public static abstract class e<V> extends AbstractFuture<V> implements d<V> {
    }

    public static void e(AbstractFuture abstractFuture, boolean z10) {
        c cVar = null;
        while (true) {
            abstractFuture.releaseWaiters();
            if (z10) {
                abstractFuture.interruptTask();
                z10 = false;
            }
            abstractFuture.afterDone();
            c cVar2 = cVar;
            c cVarGasListeners = abstractFuture.gasListeners(c.c);
            c cVar3 = cVar2;
            while (cVarGasListeners != null) {
                c cVar4 = cVarGasListeners.next;
                cVarGasListeners.next = cVar3;
                cVar3 = cVarGasListeners;
                cVarGasListeners = cVar4;
            }
            while (cVar3 != null) {
                cVar = cVar3.next;
                Runnable runnable = cVar3.f6718a;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof b) {
                    b bVar = (b) runnable2;
                    abstractFuture = bVar.f6716a;
                    if (abstractFuture.value() != bVar || !com.google.common.util.concurrent.a.casValue(abstractFuture, bVar, g(bVar.f6717b))) {
                    }
                } else {
                    Executor executor = cVar3.f6719b;
                    Objects.requireNonNull(executor);
                    f(runnable2, executor);
                }
                cVar3 = cVar;
            }
            return;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e3) {
            com.google.common.util.concurrent.a.log.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object g(d0 d0Var) {
        Object obj;
        Throwable thTryInternalFastPathGetFailure;
        if (d0Var instanceof d) {
            Object objValue = ((AbstractFuture) d0Var).value();
            if (objValue instanceof a) {
                a aVar = (a) objValue;
                if (aVar.f6714a) {
                    objValue = aVar.f6715b != null ? new a(aVar.f6715b, false) : a.d;
                }
            }
            Objects.requireNonNull(objValue);
            return objValue;
        }
        if ((d0Var instanceof b7.a) && (thTryInternalFastPathGetFailure = ((b7.a) d0Var).tryInternalFastPathGetFailure()) != null) {
            return new Failure(thTryInternalFastPathGetFailure);
        }
        boolean zIsCancelled = d0Var.isCancelled();
        boolean z10 = true;
        if ((!com.google.common.util.concurrent.a.GENERATE_CANCELLATION_CAUSES) && zIsCancelled) {
            a aVar2 = a.d;
            Objects.requireNonNull(aVar2);
            return aVar2;
        }
        boolean z11 = false;
        while (true) {
            try {
                try {
                    obj = d0Var.get();
                    break;
                } catch (InterruptedException unused) {
                    z11 = z10;
                } catch (Throwable th) {
                    if (z11) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (Error | Exception e3) {
                return new Failure(e3);
            } catch (CancellationException e10) {
                if (zIsCancelled) {
                    return new a(e10, false);
                }
                return new Failure(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + d0Var, e10));
            } catch (ExecutionException e11) {
                if (!zIsCancelled) {
                    return new Failure(e11.getCause());
                }
                return new a(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + d0Var, e11), false);
            }
        }
        if (z11) {
            Thread.currentThread().interrupt();
        }
        if (!zIsCancelled) {
            return obj == null ? com.google.common.util.concurrent.a.NULL : obj;
        }
        return new a(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + d0Var), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <V> V getDoneValue(Object obj) throws ExecutionException {
        if (obj instanceof a) {
            Throwable th = ((a) obj).f6715b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof Failure) {
            throw new ExecutionException(((Failure) obj).f6713a);
        }
        if (obj == com.google.common.util.concurrent.a.NULL) {
            return null;
        }
        return obj;
    }

    public static boolean notInstanceOfDelegatingToFuture(Object obj) {
        return !(obj instanceof b);
    }

    @Override // com.google.common.util.concurrent.d0
    public void addListener(Runnable runnable, Executor executor) {
        c cVarListeners;
        com.google.common.base.y.l(runnable, "Runnable was null.");
        com.google.common.base.y.l(executor, "Executor was null.");
        if (!isDone() && (cVarListeners = listeners()) != c.c) {
            c cVar = new c(runnable, executor);
            do {
                cVar.next = cVarListeners;
                if (casListeners(cVarListeners, cVar)) {
                    return;
                } else {
                    cVarListeners = listeners();
                }
            } while (cVarListeners != c.c);
        }
        f(runnable, executor);
    }

    public void afterDone() {
    }

    public final void b(StringBuilder sb2) {
        V v5;
        boolean z10 = false;
        while (true) {
            try {
                try {
                    v5 = get();
                    break;
                } catch (InterruptedException unused) {
                    z10 = true;
                } catch (Throwable th) {
                    if (z10) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb2.append("CANCELLED");
                return;
            } catch (ExecutionException e3) {
                sb2.append("FAILURE, cause=[");
                sb2.append(e3.getCause());
                sb2.append("]");
                return;
            } catch (Exception e10) {
                sb2.append("UNKNOWN, cause=[");
                sb2.append(e10.getClass());
                sb2.append(" thrown from get()]");
                return;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        sb2.append("SUCCESS, result=[");
        c(sb2, v5);
        sb2.append("]");
    }

    public final void c(StringBuilder sb2, Object obj) {
        if (obj == null) {
            sb2.append("null");
        } else {
            if (obj == this) {
                sb2.append("this future");
                return;
            }
            sb2.append(obj.getClass().getName());
            sb2.append("@");
            sb2.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        a aVar;
        Object objValue = value();
        if (!(objValue == null) && !(objValue instanceof b)) {
            return false;
        }
        if (com.google.common.util.concurrent.a.GENERATE_CANCELLATION_CAUSES) {
            aVar = new a(new CancellationException("Future.cancel() was called."), z10);
        } else {
            aVar = z10 ? a.c : a.d;
            Objects.requireNonNull(aVar);
        }
        boolean z11 = false;
        while (true) {
            if (com.google.common.util.concurrent.a.casValue(this, objValue, aVar)) {
                e(this, z10);
                if (!(objValue instanceof b)) {
                    return true;
                }
                d0 d0Var = ((b) objValue).f6717b;
                if (!(d0Var instanceof d)) {
                    d0Var.cancel(z10);
                    return true;
                }
                this = (AbstractFuture) d0Var;
                objValue = this.value();
                if (!(objValue == null) && !(objValue instanceof b)) {
                    return true;
                }
                z11 = true;
            } else {
                objValue = this.value();
                if (notInstanceOfDelegatingToFuture(objValue)) {
                    return z11;
                }
            }
        }
    }

    @Override // java.util.concurrent.Future
    public V get() throws ExecutionException, InterruptedException {
        return blockingGet();
    }

    public final V getFromAlreadyDoneTrustedFuture() throws ExecutionException {
        Object objValue = value();
        if (!(objValue == null) && !(objValue instanceof b)) {
            return (V) getDoneValue(objValue);
        }
        throw new IllegalStateException("Cannot get() on a pending future.");
    }

    public void interruptTask() {
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return value() instanceof a;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object objValue = value();
        return notInstanceOfDelegatingToFuture(objValue) & (objValue != null);
    }

    public final void maybePropagateCancellationTo(Future<?> future) {
        if ((future != null) && isCancelled()) {
            future.cancel(wasInterrupted());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String pendingToString() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public boolean set(Object obj) {
        if (obj == null) {
            obj = com.google.common.util.concurrent.a.NULL;
        }
        if (!com.google.common.util.concurrent.a.casValue(this, null, obj)) {
            return false;
        }
        e(this, false);
        return true;
    }

    public boolean setException(Throwable th) {
        th.getClass();
        if (!com.google.common.util.concurrent.a.casValue(this, null, new Failure(th))) {
            return false;
        }
        e(this, false);
        return true;
    }

    public boolean setFuture(d0 d0Var) {
        Failure failure;
        d0Var.getClass();
        Object objValue = value();
        if (objValue == null) {
            if (d0Var.isDone()) {
                if (!com.google.common.util.concurrent.a.casValue(this, null, g(d0Var))) {
                    return false;
                }
                e(this, false);
                return true;
            }
            b bVar = new b(this, d0Var);
            if (com.google.common.util.concurrent.a.casValue(this, null, bVar)) {
                try {
                    d0Var.addListener(bVar, DirectExecutor.INSTANCE);
                } catch (Throwable th) {
                    try {
                        failure = new Failure(th);
                    } catch (Error | Exception unused) {
                        failure = Failure.f6712b;
                    }
                    com.google.common.util.concurrent.a.casValue(this, bVar, failure);
                }
                return true;
            }
            objValue = value();
        }
        if (objValue instanceof a) {
            d0Var.cancel(((a) objValue).f6714a);
        }
        return false;
    }

    public String toString() {
        String strPendingToString;
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            b(sb2);
        } else {
            int length = sb2.length();
            sb2.append("PENDING");
            Object objValue = value();
            if (objValue instanceof b) {
                sb2.append(", setFuture=[");
                d0 d0Var = ((b) objValue).f6717b;
                try {
                    if (d0Var == this) {
                        sb2.append("this future");
                    } else {
                        sb2.append(d0Var);
                    }
                } catch (Throwable th) {
                    if ((th instanceof Error) && !(th instanceof StackOverflowError)) {
                        throw th;
                    }
                    sb2.append("Exception thrown from implementation: ");
                    sb2.append(th.getClass());
                }
                sb2.append("]");
            } else {
                try {
                    strPendingToString = pendingToString();
                    if (com.google.common.base.y.C(strPendingToString)) {
                        strPendingToString = null;
                    }
                } catch (Throwable th2) {
                    if ((th2 instanceof Error) && !(th2 instanceof StackOverflowError)) {
                        throw th2;
                    }
                    strPendingToString = "Exception thrown from implementation: " + th2.getClass();
                }
                if (strPendingToString != null) {
                    sb2.append(", info=[");
                    sb2.append(strPendingToString);
                    sb2.append("]");
                }
            }
            if (isDone()) {
                sb2.delete(length, sb2.length());
                b(sb2);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // b7.a
    public final Throwable tryInternalFastPathGetFailure() {
        if (!(this instanceof d)) {
            return null;
        }
        Object objValue = value();
        if (objValue instanceof Failure) {
            return ((Failure) objValue).f6713a;
        }
        return null;
    }

    public final boolean wasInterrupted() {
        Object objValue = value();
        return (objValue instanceof a) && ((a) objValue).f6714a;
    }

    @Override // java.util.concurrent.Future
    public V get(long j2, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return blockingGet(j2, timeUnit);
    }

    public static final class c {
        static final c c = new c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f6718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f6719b;
        c next;

        public c(Runnable runnable, Executor executor) {
            this.f6718a = runnable;
            this.f6719b = executor;
        }

        public c() {
            this.f6718a = null;
            this.f6719b = null;
        }
    }
}
