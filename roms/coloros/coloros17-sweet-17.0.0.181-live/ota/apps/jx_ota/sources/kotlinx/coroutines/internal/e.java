package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.n1;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends f0 implements nf.b, kotlin.coroutines.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f11159h = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final kotlinx.coroutines.u d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ContinuationImpl f11160e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f11161f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f11162g;

    public e(kotlinx.coroutines.u uVar, ContinuationImpl continuationImpl) {
        super(-1);
        this.d = uVar;
        this.f11160e = continuationImpl;
        this.f11161f = a.f11151b;
        this.f11162g = a.m(continuationImpl.getContext());
    }

    @Override // kotlinx.coroutines.f0
    public final kotlin.coroutines.c e() {
        return this;
    }

    @Override // nf.b
    public final nf.b getCallerFrame() {
        return this.f11160e;
    }

    @Override // kotlin.coroutines.c
    public final kotlin.coroutines.i getContext() {
        return this.f11160e.getContext();
    }

    @Override // kotlinx.coroutines.f0
    public final Object j() {
        Object obj = this.f11161f;
        this.f11161f = a.f11151b;
        return obj;
    }

    @Override // kotlin.coroutines.c
    public final void resumeWith(Object obj) {
        Throwable thM51exceptionOrNullimpl = Result.m51exceptionOrNullimpl(obj);
        Object qVar = thM51exceptionOrNullimpl == null ? obj : new kotlinx.coroutines.q(thM51exceptionOrNullimpl, false);
        ContinuationImpl continuationImpl = this.f11160e;
        kotlin.coroutines.i context = continuationImpl.getContext();
        kotlinx.coroutines.u uVar = this.d;
        if (uVar.k(context)) {
            this.f11161f = qVar;
            this.c = 0;
            uVar.g(continuationImpl.getContext(), this);
            return;
        }
        p0 p0VarA = n1.a();
        if (p0VarA.u()) {
            this.f11161f = qVar;
            this.c = 0;
            p0VarA.n(this);
            return;
        }
        p0VarA.r(true);
        try {
            kotlin.coroutines.i context2 = continuationImpl.getContext();
            Object objN = a.n(context2, this.f11162g);
            try {
                continuationImpl.resumeWith(obj);
                a.i(context2, objN);
                while (p0VarA.w()) {
                }
            } catch (Throwable th) {
                a.i(context2, objN);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                i(th2);
            } finally {
                p0VarA.m(true);
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + a0.t(this.f11160e) + ']';
    }
}
