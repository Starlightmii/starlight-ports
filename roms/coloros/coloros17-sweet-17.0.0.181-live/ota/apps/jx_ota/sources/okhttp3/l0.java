package okhttp3;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes2.dex */
public final class l0 extends Reader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BufferedSource f12229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Charset f12230b;
    public boolean c;
    public InputStreamReader d;

    public l0(BufferedSource source, Charset charset) {
        kotlin.jvm.internal.j.g(source, "source");
        kotlin.jvm.internal.j.g(charset, "charset");
        this.f12229a = source;
        this.f12230b = charset;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        kotlin.n nVar;
        this.c = true;
        InputStreamReader inputStreamReader = this.d;
        if (inputStreamReader != null) {
            inputStreamReader.close();
            nVar = kotlin.n.f10928a;
        } else {
            nVar = null;
        }
        if (nVar == null) {
            this.f12229a.close();
        }
    }

    @Override // java.io.Reader
    public final int read(char[] cbuf, int i9, int i10) throws IOException {
        kotlin.jvm.internal.j.g(cbuf, "cbuf");
        if (this.c) {
            throw new IOException("Stream closed");
        }
        InputStreamReader inputStreamReader = this.d;
        if (inputStreamReader == null) {
            BufferedSource bufferedSource = this.f12229a;
            inputStreamReader = new InputStreamReader(bufferedSource.inputStream(), cg.b.t(bufferedSource, this.f12230b));
            this.d = inputStreamReader;
        }
        return inputStreamReader.read(cbuf, i9, i10);
    }
}
