package kotlinx.coroutines.channels;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.JobCancellationException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i extends kotlinx.coroutines.a implements h {
    public final e d;

    public i(kotlin.coroutines.i iVar, e eVar) {
        super(iVar, true);
        this.d = eVar;
    }

    @Override // kotlinx.coroutines.c1
    public final void B(CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        this.d.k(cancellationException, true);
        A(cancellationException);
    }

    @Override // kotlinx.coroutines.c1, kotlinx.coroutines.w0
    public final void b(CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(D(), null, this);
        }
        B(cancellationException);
    }

    @Override // kotlinx.coroutines.channels.u
    public final Object e(kotlin.coroutines.c cVar) {
        return this.d.e(cVar);
    }

    @Override // kotlinx.coroutines.channels.v
    public final boolean f(Throwable th) {
        return this.d.k(th, false);
    }

    @Override // kotlinx.coroutines.channels.u
    public final d iterator() {
        e eVar = this.d;
        eVar.getClass();
        return new d(eVar);
    }

    @Override // kotlinx.coroutines.channels.u
    public final cb.a j() {
        return this.d.j();
    }

    @Override // kotlinx.coroutines.channels.u
    public final cb.a m() {
        return this.d.m();
    }

    @Override // kotlinx.coroutines.channels.u
    public final Object n(ContinuationImpl continuationImpl) {
        e eVar = this.d;
        eVar.getClass();
        Object objH = e.H(eVar, continuationImpl);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objH;
    }

    @Override // kotlinx.coroutines.channels.u
    public final Object r() {
        return this.d.r();
    }

    @Override // kotlinx.coroutines.channels.v
    public final Object u(Object obj) {
        return this.d.u(obj);
    }

    @Override // kotlinx.coroutines.channels.v
    public final Object v(Object obj, kotlin.coroutines.c cVar) {
        return this.d.v(obj, cVar);
    }

    @Override // kotlinx.coroutines.channels.v
    public final void w(sf.b bVar) {
        this.d.w(bVar);
    }
}
