package kotlinx.coroutines;

import java.lang.reflect.InvocationTargetException;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes2.dex */
public final class p1 extends kotlinx.coroutines.internal.p implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f11204e;

    public p1(long j2, ContinuationImpl continuationImpl) {
        super(continuationImpl, continuationImpl.getContext());
        this.f11204e = j2;
    }

    @Override // kotlinx.coroutines.c1
    public final String S() {
        return super.S() + "(timeMillis=" + this.f11204e + ')';
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InvocationTargetException {
        a0.i(this.c);
        A(new TimeoutCancellationException("Timed out waiting for " + this.f11204e + " ms", this));
    }
}
