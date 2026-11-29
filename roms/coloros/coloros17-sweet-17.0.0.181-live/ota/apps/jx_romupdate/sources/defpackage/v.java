package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class v extends a0 {
    public final Object a;

    public v(Object obj) {
        Objects.requireNonNull(obj, "origin");
        this.a = obj;
    }

    public byte[] a() {
        return Files.readAllBytes(getPath());
    }

    public CharSequence b(Charset charset) {
        return new String(a(), charset);
    }

    public InputStream c(OpenOption... openOptionArr) {
        return Files.newInputStream(getPath(), openOptionArr);
    }

    public OutputStream d(OpenOption... openOptionArr) {
        return Files.newOutputStream(getPath(), openOptionArr);
    }

    public Reader e(Charset charset) {
        return Files.newBufferedReader(getPath(), charset);
    }

    public Writer f(Charset charset, OpenOption... openOptionArr) {
        return Files.newBufferedWriter(getPath(), charset, openOptionArr);
    }

    @Override // defpackage.a0
    public final Object get() {
        return this.a;
    }

    public Path getPath() {
        String simpleName = getClass().getSimpleName();
        Object obj = this.a;
        throw new UnsupportedOperationException(String.format("%s#getPath() for %s origin %s", simpleName, obj.getClass().getSimpleName(), obj));
    }

    public final String toString() {
        return getClass().getSimpleName() + "[" + this.a.toString() + "]";
    }
}
