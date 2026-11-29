package defpackage;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.net.URI;
import java.nio.file.Path;
import java.nio.file.Paths;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class w extends a0 {
    private v origin;

    public static m newByteArrayOrigin(byte[] bArr) {
        return new m(bArr);
    }

    public static n newCharSequenceOrigin(CharSequence charSequence) {
        return new n(charSequence);
    }

    public static o newFileOrigin(String str) {
        return new o(new File(str));
    }

    public static p newInputStreamOrigin(InputStream inputStream) {
        return new p(inputStream);
    }

    public static q newOutputStreamOrigin(OutputStream outputStream) {
        return new q(outputStream);
    }

    public static r newPathOrigin(String str) {
        return new r(Paths.get(str, new String[0]));
    }

    public static s newReaderOrigin(Reader reader) {
        return new s(reader);
    }

    public static t newURIOrigin(URI uri) {
        return new t(uri);
    }

    public static u newWriterOrigin(Writer writer) {
        return new u(writer);
    }

    public v checkOrigin() {
        v vVar = this.origin;
        if (vVar != null) {
            return vVar;
        }
        k3.k("origin == null");
        return null;
    }

    public v getOrigin() {
        return this.origin;
    }

    public boolean hasOrigin() {
        return this.origin != null;
    }

    public w setByteArray(byte[] bArr) {
        return setOrigin(newByteArrayOrigin(bArr));
    }

    public w setCharSequence(CharSequence charSequence) {
        return setOrigin(newCharSequenceOrigin(charSequence));
    }

    public w setFile(File file) {
        return setOrigin(newFileOrigin(file));
    }

    public w setInputStream(InputStream inputStream) {
        return setOrigin(newInputStreamOrigin(inputStream));
    }

    public w setOrigin(v vVar) {
        this.origin = vVar;
        return (w) asThis();
    }

    public w setOutputStream(OutputStream outputStream) {
        return setOrigin(newOutputStreamOrigin(outputStream));
    }

    public w setPath(Path path) {
        return setOrigin(newPathOrigin(path));
    }

    public w setReader(Reader reader) {
        return setOrigin(newReaderOrigin(reader));
    }

    public w setURI(URI uri) {
        return setOrigin(newURIOrigin(uri));
    }

    public w setWriter(Writer writer) {
        return setOrigin(newWriterOrigin(writer));
    }

    public w setFile(String str) {
        return setOrigin(newFileOrigin(str));
    }

    public w setPath(String str) {
        return setOrigin(newPathOrigin(str));
    }

    public static o newFileOrigin(File file) {
        return new o(file);
    }

    public static r newPathOrigin(Path path) {
        return new r(path);
    }
}
