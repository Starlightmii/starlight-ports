package kotlinx.coroutines.flow.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends kotlinx.coroutines.internal.p {
    @Override // kotlinx.coroutines.c1
    public final boolean E(Throwable th) {
        if (th instanceof ChildCancelledException) {
            return true;
        }
        return A(th);
    }
}
