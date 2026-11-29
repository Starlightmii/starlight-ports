package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class g1 extends kotlin.coroutines.a implements w0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g1 f11139b = new g1(v.f11258b);

    @Override // kotlinx.coroutines.w0
    public final boolean a() {
        return true;
    }

    @Override // kotlinx.coroutines.w0
    public final void b(CancellationException cancellationException) {
    }

    @Override // kotlinx.coroutines.w0
    public final h0 c(boolean z10, boolean z11, sf.b bVar) {
        return h1.f11142a;
    }

    @Override // kotlinx.coroutines.w0
    public final Object i(kotlin.coroutines.c cVar) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // kotlinx.coroutines.w0
    public final boolean isCancelled() {
        return false;
    }

    @Override // kotlinx.coroutines.w0
    public final CancellationException q() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // kotlinx.coroutines.w0
    public final boolean s() {
        return false;
    }

    @Override // kotlinx.coroutines.w0
    public final boolean start() {
        return false;
    }

    @Override // kotlinx.coroutines.w0
    public final l t(c1 c1Var) {
        return h1.f11142a;
    }

    public final String toString() {
        return "NonCancellable";
    }
}
