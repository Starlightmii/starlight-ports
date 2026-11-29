package yf;

import com.google.common.util.concurrent.d0;
import com.google.common.util.concurrent.q0;
import com.google.common.util.concurrent.w;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f13689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q0 f13690b = new q0();
    public boolean c;

    public b(c cVar) {
        this.f13689a = cVar;
    }

    @Override // com.google.common.util.concurrent.d0
    public final void addListener(Runnable runnable, Executor executor) {
        this.f13690b.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) throws IllegalAccessException, InvocationTargetException {
        if (!this.f13690b.cancel(z10)) {
            return false;
        }
        this.f13689a.b(null);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Future
    public final Object get() throws Throwable {
        V v5 = this.f13690b.get();
        if (v5 instanceof a) {
            throw new CancellationException().initCause(((a) v5).f13688a);
        }
        return v5;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        boolean z10;
        q0 q0Var = this.f13690b;
        if (q0Var.isCancelled()) {
            return true;
        }
        if (q0Var.isDone() && !this.c) {
            try {
                z10 = w.c(q0Var) instanceof a;
            } catch (CancellationException unused) {
                z10 = true;
            } catch (ExecutionException unused2) {
                this.c = true;
                z10 = false;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f13690b.isDone();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        q0 q0Var = this.f13690b;
        if (q0Var.isDone()) {
            try {
                Object objC = w.c(q0Var);
                if (objC instanceof a) {
                    sb2.append("CANCELLED, cause=[" + ((a) objC).f13688a + ']');
                } else {
                    sb2.append("SUCCESS, result=[" + objC + ']');
                }
            } catch (CancellationException unused) {
                sb2.append("CANCELLED");
            } catch (ExecutionException e3) {
                sb2.append("FAILURE, cause=[" + e3.getCause() + ']');
            } catch (Throwable th) {
                sb2.append("UNKNOWN, cause=[" + th.getClass() + " thrown from get()]");
            }
        } else {
            sb2.append("PENDING, delegate=[" + q0Var + ']');
        }
        sb2.append(']');
        String string = sb2.toString();
        j.f(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Future
    public final Object get(long j2, TimeUnit timeUnit) throws Throwable {
        V v5 = this.f13690b.get(j2, timeUnit);
        if (v5 instanceof a) {
            throw new CancellationException().initCause(((a) v5).f13688a);
        }
        return v5;
    }
}
