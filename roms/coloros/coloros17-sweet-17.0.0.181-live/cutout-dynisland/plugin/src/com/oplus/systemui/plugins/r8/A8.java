package com.oplus.systemui.plugins.r8;

/* JADX INFO: loaded from: classes.dex */
public final class A8 extends AbstractC0546sk {
    public static final A8 d;

    static {
        int i = AbstractC0466pn.c;
        int i2 = AbstractC0466pn.d;
        long j = AbstractC0466pn.e;
        String str = AbstractC0466pn.a;
        A8 a8 = new A8();
        a8.c = new ExecutorC0144e8(i, i2, j, str);
        d = a8;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // kotlinx.coroutines.c
    public final String toString() {
        return "Dispatchers.Default";
    }
}
