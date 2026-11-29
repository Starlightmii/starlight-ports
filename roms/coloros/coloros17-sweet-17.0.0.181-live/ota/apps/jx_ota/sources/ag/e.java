package ag;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends h {
    public static final e d = new e(k.c, k.d, k.f291e, k.f289a);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // kotlinx.coroutines.u
    public final String toString() {
        return "Dispatchers.Default";
    }
}
