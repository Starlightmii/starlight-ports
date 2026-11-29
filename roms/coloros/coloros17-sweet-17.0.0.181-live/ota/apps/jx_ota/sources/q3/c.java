package q3;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public lf.a f12631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.datatransport.runtime.dagger.internal.c f12632b;
    public lf.a c;
    public lf.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public lf.a f12633e;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ((v3.c) this.d.get()).close();
    }
}
