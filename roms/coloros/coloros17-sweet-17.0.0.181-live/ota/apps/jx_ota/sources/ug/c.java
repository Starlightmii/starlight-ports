package ug;

import java.io.FilterInputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends e {
    @Override // ug.e, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((FilterInputStream) this).in = d.f13341a;
    }
}
