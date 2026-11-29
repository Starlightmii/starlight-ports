package kotlinx.coroutines.scheduling;

/* JADX INFO: loaded from: classes.dex */
public final class d extends g {
    public static final d d;

    static {
        int i7 = k.f6810b;
        int i10 = k.f6811c;
        long j = k.d;
        d dVar = new d();
        dVar.f6804c = new b(j, i7, i10);
        d = dVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // ta.o
    public final String toString() {
        return "Dispatchers.Default";
    }
}
