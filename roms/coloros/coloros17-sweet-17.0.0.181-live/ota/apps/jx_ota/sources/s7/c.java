package s7;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class c implements Closeable, Flushable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f13025j = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String[] f13026p = new String[128];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String[] f13027r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Writer f13028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f13029b;
    public int c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f13030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f13032g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f13033h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f13034i;

    static {
        for (int i9 = 0; i9 <= 31; i9++) {
            f13026p[i9] = String.format("\\u%04x", Integer.valueOf(i9));
        }
        String[] strArr = f13026p;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f13027r = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        int[] iArr = new int[32];
        this.f13029b = iArr;
        this.c = 0;
        if (iArr.length == 0) {
            this.f13029b = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.f13029b;
        int i9 = this.c;
        this.c = i9 + 1;
        iArr2[i9] = 6;
        this.f13030e = ":";
        this.f13034i = true;
        Objects.requireNonNull(writer, "out == null");
        this.f13028a = writer;
    }

    public final void a() throws IOException {
        int iJ = j();
        if (iJ == 1) {
            this.f13029b[this.c - 1] = 2;
            h();
            return;
        }
        Writer writer = this.f13028a;
        if (iJ == 2) {
            writer.append(',');
            h();
        } else {
            if (iJ == 4) {
                writer.append((CharSequence) this.f13030e);
                this.f13029b[this.c - 1] = 5;
                return;
            }
            if (iJ != 6) {
                if (iJ != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f13031f) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            this.f13029b[this.c - 1] = 7;
        }
    }

    public void b() throws IOException {
        r();
        a();
        int i9 = this.c;
        int[] iArr = this.f13029b;
        if (i9 == iArr.length) {
            this.f13029b = Arrays.copyOf(iArr, i9 * 2);
        }
        int[] iArr2 = this.f13029b;
        int i10 = this.c;
        this.c = i10 + 1;
        iArr2[i10] = 1;
        this.f13028a.write(91);
    }

    public void c() throws IOException {
        r();
        a();
        int i9 = this.c;
        int[] iArr = this.f13029b;
        if (i9 == iArr.length) {
            this.f13029b = Arrays.copyOf(iArr, i9 * 2);
        }
        int[] iArr2 = this.f13029b;
        int i10 = this.c;
        this.c = i10 + 1;
        iArr2[i10] = 3;
        this.f13028a.write(123);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f13028a.close();
        int i9 = this.c;
        if (i9 > 1 || (i9 == 1 && this.f13029b[i9 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.c = 0;
    }

    public final void d(int i9, int i10, char c) throws IOException {
        int iJ = j();
        if (iJ != i10 && iJ != i9) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f13033h != null) {
            throw new IllegalStateException("Dangling name: " + this.f13033h);
        }
        this.c--;
        if (iJ == i10) {
            h();
        }
        this.f13028a.write(c);
    }

    public void e() throws IOException {
        d(1, 2, ']');
    }

    public void f() throws IOException {
        d(3, 5, '}');
    }

    public void flush() throws IOException {
        if (this.c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f13028a.flush();
    }

    public void g(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f13033h != null) {
            throw new IllegalStateException();
        }
        if (this.c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f13033h = str;
    }

    public final void h() throws IOException {
        if (this.d == null) {
            return;
        }
        Writer writer = this.f13028a;
        writer.write(10);
        int i9 = this.c;
        for (int i10 = 1; i10 < i9; i10++) {
            writer.write(this.d);
        }
    }

    public c i() throws IOException {
        if (this.f13033h != null) {
            if (!this.f13034i) {
                this.f13033h = null;
                return this;
            }
            r();
        }
        a();
        this.f13028a.write("null");
        return this;
    }

    public final int j() {
        int i9 = this.c;
        if (i9 != 0) {
            return this.f13029b[i9 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    public final void k(String str) throws IOException {
        String str2;
        String[] strArr = this.f13032g ? f13027r : f13026p;
        Writer writer = this.f13028a;
        writer.write(34);
        int length = str.length();
        int i9 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i9 < i10) {
                        writer.write(str, i9, i10 - i9);
                    }
                    writer.write(str2);
                    i9 = i10 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i9 < i10) {
                    writer.write(str, i9, i10 - i9);
                }
                writer.write(str2);
                i9 = i10 + 1;
            }
        }
        if (i9 < length) {
            writer.write(str, i9, length - i9);
        }
        writer.write(34);
    }

    public void l(double d) throws IOException {
        r();
        if (this.f13031f || !(Double.isNaN(d) || Double.isInfinite(d))) {
            a();
            this.f13028a.append((CharSequence) Double.toString(d));
        } else {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d);
        }
    }

    public void m(long j2) throws IOException {
        r();
        a();
        this.f13028a.write(Long.toString(j2));
    }

    public void n(Boolean bool) throws IOException {
        if (bool == null) {
            i();
            return;
        }
        r();
        a();
        this.f13028a.write(bool.booleanValue() ? "true" : "false");
    }

    public void o(Number number) throws IOException {
        if (number == null) {
            i();
            return;
        }
        r();
        String string = number.toString();
        if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Double.class && cls != Float.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class && !f13025j.matcher(string).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + string);
            }
        } else if (!this.f13031f) {
            throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(string));
        }
        a();
        this.f13028a.append((CharSequence) string);
    }

    public void p(String str) throws IOException {
        if (str == null) {
            i();
            return;
        }
        r();
        a();
        k(str);
    }

    public void q(boolean z10) throws IOException {
        r();
        a();
        this.f13028a.write(z10 ? "true" : "false");
    }

    public final void r() throws IOException {
        if (this.f13033h != null) {
            int iJ = j();
            if (iJ == 5) {
                this.f13028a.write(44);
            } else if (iJ != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            h();
            this.f13029b[this.c - 1] = 4;
            k(this.f13033h);
            this.f13033h = null;
        }
    }
}
