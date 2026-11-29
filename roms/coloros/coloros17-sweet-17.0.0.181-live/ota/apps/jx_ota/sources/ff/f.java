package ff;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Charset f8949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RandomAccessFile f8950b;
    public final long c;
    public final byte[][] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8952f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f8953g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8954h = false;

    /* JADX WARN: Code duplicated, block: B:11:0x0041  */
    /* JADX WARN: Code duplicated, block: B:12:0x0046  */
    public f(File file, Charset charset) throws IOException {
        int i9;
        Charset charsetDefaultCharset;
        this.f8949a = charset;
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        this.f8950b = randomAccessFile;
        long length = randomAccessFile.length();
        long j2 = 4096;
        int i10 = (int) (length % j2);
        if (i10 <= 0) {
            this.c = length / j2;
            i9 = length > 0 ? 4096 : i9;
            this.f8953g = new e(this, this.c, i9, null);
            Charset charset2 = a.f8938a;
            if (charset == null) {
                charsetDefaultCharset = Charset.defaultCharset();
            } else {
                charsetDefaultCharset = charset;
            }
            if (charsetDefaultCharset.newEncoder().maxBytesPerChar() != 1.0f || charsetDefaultCharset == a.d || charsetDefaultCharset == Charset.forName("Shift_JIS")) {
                this.f8952f = 1;
            } else {
                if (charsetDefaultCharset == a.f8939b && charsetDefaultCharset != a.c) {
                    if (charsetDefaultCharset == a.f8938a) {
                        throw new UnsupportedEncodingException("For UTF-16, you need to specify the byte order (use UTF-16BE or UTF-16LE)");
                    }
                    throw new UnsupportedEncodingException("Encoding " + charset + " is not supported yet (feel free to submit a patch)");
                }
                this.f8952f = 2;
            }
            byte[][] bArr = {"\r\n".getBytes(charset.name()), "\n".getBytes(charset.name()), "\r".getBytes(charset.name())};
            this.d = bArr;
            this.f8951e = bArr[0].length;
        }
        this.c = (length / j2) + 1;
        i9 = i10;
        this.f8953g = new e(this, this.c, i9, null);
        Charset charset3 = a.f8938a;
        if (charset == null) {
            charsetDefaultCharset = Charset.defaultCharset();
        } else {
            charsetDefaultCharset = charset;
        }
        if (charsetDefaultCharset.newEncoder().maxBytesPerChar() != 1.0f) {
            this.f8952f = 1;
        } else {
            if (charsetDefaultCharset == a.f8939b) {
            }
            this.f8952f = 2;
        }
        byte[][] bArr2 = {"\r\n".getBytes(charset.name()), "\n".getBytes(charset.name()), "\r".getBytes(charset.name())};
        this.d = bArr2;
        this.f8951e = bArr2[0].length;
    }

    public final String a() {
        e eVar;
        String strA = e.a(this.f8953g);
        while (strA == null) {
            e eVar2 = this.f8953g;
            if (eVar2.d > -1) {
                throw new IllegalStateException("Current currentLastCharPos unexpectedly positive... last readLine() should have returned something! currentLastCharPos=" + eVar2.d);
            }
            long j2 = eVar2.f8946a;
            f fVar = eVar2.f8948e;
            if (j2 > 1) {
                fVar.getClass();
                eVar = new e(fVar, j2 - 1, 4096, eVar2.c);
            } else {
                if (eVar2.c != null) {
                    throw new IllegalStateException("Unexpected leftover of the last block: leftOverOfThisFilePart=".concat(new String(eVar2.c, fVar.f8949a.name())));
                }
                eVar = null;
            }
            this.f8953g = eVar;
            if (eVar == null) {
                break;
            }
            strA = e.a(eVar);
        }
        if (!"".equals(strA) || this.f8954h) {
            return strA;
        }
        this.f8954h = true;
        return a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f8950b.close();
    }
}
