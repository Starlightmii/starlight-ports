package fg;

import java.io.IOException;
import kotlin.jvm.internal.j;
import okio.Buffer;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends a {
    public boolean d;

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f8956b) {
            return;
        }
        if (!this.d) {
            a();
        }
        this.f8956b = true;
    }

    @Override // fg.a, okio.Source
    public final long read(Buffer sink, long j2) throws IOException {
        j.g(sink, "sink");
        if (j2 < 0) {
            throw new IllegalArgumentException(androidx.view.e.k("byteCount < 0: ", j2).toString());
        }
        if (this.f8956b) {
            throw new IllegalStateException("closed");
        }
        if (this.d) {
            return -1L;
        }
        long j3 = super.read(sink, j2);
        if (j3 != -1) {
            return j3;
        }
        this.d = true;
        a();
        return -1L;
    }
}
