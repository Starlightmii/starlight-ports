package okhttp3.internal.publicsuffix;

import hg.m;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import k9.a;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.n;
import kotlin.collections.u;
import kotlin.io.b;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.j;
import kotlin.reflect.w;
import kotlin.sequences.c;
import kotlin.sequences.d;
import kotlin.text.o;
import o9.e;
import okio.BufferedSource;
import okio.GzipSource;
import okio.Okio;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "", "<init>", "()V", "k9/a", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PublicSuffixDatabase {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f12186e = {42};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final List f12187f = e.E("*");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final PublicSuffixDatabase f12188g = new PublicSuffixDatabase();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f12189a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CountDownLatch f12190b = new CountDownLatch(1);
    public byte[] c;
    public byte[] d;

    public static List c(String str) {
        List listQ0 = o.q0(str, new char[]{'.'});
        if (!j.b(n.E0(listQ0), "")) {
            return listQ0;
        }
        List list = listQ0;
        int size = listQ0.size() - 1;
        return n.I0(list, size >= 0 ? size : 0);
    }

    public final String a(String str) {
        String strC;
        String strC2;
        String strC3;
        List listQ0;
        int size;
        int size2;
        int i9 = 0;
        String unicodeDomain = IDN.toUnicode(str);
        j.f(unicodeDomain, "unicodeDomain");
        List listC = c(unicodeDomain);
        if (this.f12189a.get() || !this.f12189a.compareAndSet(false, true)) {
            try {
                this.f12190b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z10 = false;
            while (true) {
                try {
                    try {
                        b();
                        break;
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z10 = true;
                    } catch (IOException e3) {
                        m mVar = m.f9729a;
                        m.f9729a.getClass();
                        m.f(5, "Failed to read public suffix list", e3);
                        if (z10) {
                        }
                    }
                } catch (Throwable th) {
                    if (z10) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z10) {
                Thread.currentThread().interrupt();
            }
        }
        if (this.c == null) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
        }
        int size3 = listC.size();
        byte[][] bArr = new byte[size3][];
        for (int i10 = 0; i10 < size3; i10++) {
            String str2 = (String) listC.get(i10);
            Charset UTF_8 = StandardCharsets.UTF_8;
            j.f(UTF_8, "UTF_8");
            byte[] bytes = str2.getBytes(UTF_8);
            j.f(bytes, "this as java.lang.String).getBytes(charset)");
            bArr[i10] = bytes;
        }
        int i11 = 0;
        while (true) {
            if (i11 >= size3) {
                strC = null;
                break;
            }
            byte[] bArr2 = this.c;
            if (bArr2 == null) {
                j.n("publicSuffixListBytes");
                throw null;
            }
            strC = a.c(bArr2, i11, bArr);
            if (strC != null) {
                break;
            }
            i11++;
        }
        if (size3 <= 1) {
            strC2 = null;
            break;
        }
        byte[][] bArr3 = (byte[][]) bArr.clone();
        int length = bArr3.length - 1;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                strC2 = null;
                break;
            }
            bArr3[i12] = f12186e;
            byte[] bArr4 = this.c;
            if (bArr4 == null) {
                j.n("publicSuffixListBytes");
                throw null;
            }
            strC2 = a.c(bArr4, i12, bArr3);
            if (strC2 != null) {
                break;
            }
            i12++;
        }
        if (strC2 == null) {
            strC3 = null;
            break;
        }
        int i13 = size3 - 1;
        int i14 = 0;
        while (true) {
            if (i14 >= i13) {
                strC3 = null;
                break;
            }
            byte[] bArr5 = this.d;
            if (bArr5 == null) {
                j.n("publicSuffixExceptionListBytes");
                throw null;
            }
            strC3 = a.c(bArr5, i14, bArr);
            if (strC3 != null) {
                break;
            }
            i14++;
        }
        if (strC3 != null) {
            listQ0 = o.q0("!".concat(strC3), new char[]{'.'});
        } else if (strC == null && strC2 == null) {
            listQ0 = f12187f;
        } else {
            List listQ1 = strC != null ? o.q0(strC, new char[]{'.'}) : EmptyList.INSTANCE;
            listQ0 = strC2 != null ? o.q0(strC2, new char[]{'.'}) : EmptyList.INSTANCE;
            if (listQ1.size() > listQ0.size()) {
                listQ0 = listQ1;
            }
        }
        if (listC.size() == listQ0.size() && ((String) listQ0.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listQ0.get(0)).charAt(0) == '!') {
            size = listC.size();
            size2 = listQ0.size();
        } else {
            size = listC.size();
            size2 = listQ0.size() + 1;
        }
        int i15 = size - size2;
        List listC2 = c(str);
        j.g(listC2, "<this>");
        kotlin.sequences.j uVar = new u(listC2, 0);
        if (i15 < 0) {
            throw new IllegalArgumentException(androidx.view.e.h(i15, "Requested element count ", " is less than zero.").toString());
        }
        if (i15 != 0) {
            uVar = uVar instanceof d ? ((d) uVar).a(i15) : new c(uVar, i15);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        for (Object obj : uVar) {
            i9++;
            if (i9 > 1) {
                sb2.append((CharSequence) ".");
            }
            w.b(sb2, obj, null);
        }
        sb2.append((CharSequence) "");
        String string = sb2.toString();
        j.f(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, byte[]] */
    /* JADX WARN: Type inference failed for: r3v7, types: [T, byte[]] */
    public final void b() {
        try {
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
            if (resourceAsStream == null) {
                this.f12190b.countDown();
                return;
            }
            BufferedSource bufferedSourceBuffer = Okio.buffer(new GzipSource(Okio.source(resourceAsStream)));
            try {
                ref$ObjectRef.element = bufferedSourceBuffer.readByteArray(bufferedSourceBuffer.readInt());
                ref$ObjectRef2.element = bufferedSourceBuffer.readByteArray(bufferedSourceBuffer.readInt());
                b.a(bufferedSourceBuffer, null);
                synchronized (this) {
                    T t4 = ref$ObjectRef.element;
                    j.d(t4);
                    this.c = (byte[]) t4;
                    T t6 = ref$ObjectRef2.element;
                    j.d(t6);
                    this.d = (byte[]) t6;
                }
                this.f12190b.countDown();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    b.a(bufferedSourceBuffer, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            this.f12190b.countDown();
            throw th3;
        }
    }
}
