package defpackage;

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
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class w8 implements Closeable, Flushable {
    public static final Pattern i = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    public static final String[] j = new String[CpioConstants.C_IWUSR];
    public static final String[] k;
    public final Writer a;
    public int[] b;
    public int c;
    public final String d;
    public boolean e;
    public boolean f;
    public String g;
    public boolean h;

    static {
        for (int i2 = 0; i2 <= 31; i2++) {
            j[i2] = String.format("\\u%04x", Integer.valueOf(i2));
        }
        String[] strArr = j;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        k = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public w8(Writer writer) {
        int[] iArr = new int[32];
        this.b = iArr;
        this.c = 0;
        if (iArr.length == 0) {
            this.b = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.b;
        int i2 = this.c;
        this.c = i2 + 1;
        iArr2[i2] = 6;
        this.d = ":";
        this.h = true;
        Objects.requireNonNull(writer, "out == null");
        this.a = writer;
    }

    public final void A(int i2, int i3, char c) throws IOException {
        int iG = G();
        if (iG != i3 && iG != i2) {
            k3.k("Nesting problem.");
            return;
        }
        if (this.g != null) {
            k3.C(this.g, "Dangling name: ");
            return;
        }
        this.c--;
        if (iG == i3) {
            E();
        }
        this.a.write(c);
    }

    public void B() {
        A(1, 2, ']');
    }

    public void C() {
        A(3, 5, '}');
    }

    public void D(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.g != null) {
            throw new IllegalStateException();
        }
        if (this.c != 0) {
            this.g = str;
        } else {
            k3.k("JsonWriter is closed.");
        }
    }

    public final void E() {
    }

    public w8 F() {
        if (this.g != null) {
            if (!this.h) {
                this.g = null;
                return this;
            }
            N();
        }
        x();
        this.a.write("null");
        return this;
    }

    public final int G() {
        int i2 = this.c;
        if (i2 != 0) {
            return this.b[i2 - 1];
        }
        k3.k("JsonWriter is closed.");
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    public final void H(String str) throws IOException {
        String str2;
        String[] strArr = this.f ? k : j;
        Writer writer = this.a;
        writer.write(34);
        int length = str.length();
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i2 < i3) {
                        writer.write(str, i2, i3 - i2);
                    }
                    writer.write(str2);
                    i2 = i3 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i2 < i3) {
                    writer.write(str, i2, i3 - i2);
                }
                writer.write(str2);
                i2 = i3 + 1;
            }
        }
        if (i2 < length) {
            writer.write(str, i2, length - i2);
        }
        writer.write(34);
    }

    public void I(double d) {
        N();
        if (this.e || !(Double.isNaN(d) || Double.isInfinite(d))) {
            x();
            this.a.append((CharSequence) Double.toString(d));
        } else {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d);
        }
    }

    public void J(long j2) {
        N();
        x();
        this.a.write(Long.toString(j2));
    }

    public void K(Number number) {
        if (number == null) {
            F();
            return;
        }
        N();
        String string = number.toString();
        if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Double.class && cls != Float.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class && !i.matcher(string).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + string);
            }
        } else if (!this.e) {
            k3.w("Numeric values must be finite, but was ".concat(string));
            return;
        }
        x();
        this.a.append((CharSequence) string);
    }

    public void L(String str) {
        if (str == null) {
            F();
            return;
        }
        N();
        x();
        H(str);
    }

    public void M(boolean z) {
        N();
        x();
        this.a.write(z ? "true" : "false");
    }

    public final void N() {
        if (this.g != null) {
            int iG = G();
            if (iG == 5) {
                this.a.write(44);
            } else if (iG != 3) {
                k3.k("Nesting problem.");
                return;
            }
            E();
            this.b[this.c - 1] = 4;
            H(this.g);
            this.g = null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
        int i2 = this.c;
        if (i2 > 1 || (i2 == 1 && this.b[i2 - 1] != 7)) {
            k3.y("Incomplete document");
        } else {
            this.c = 0;
        }
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.c != 0) {
            this.a.flush();
        } else {
            k3.k("JsonWriter is closed.");
        }
    }

    public final void x() {
        int iG = G();
        if (iG == 1) {
            this.b[this.c - 1] = 2;
            E();
            return;
        }
        Writer writer = this.a;
        if (iG == 2) {
            writer.append(',');
            E();
            return;
        }
        if (iG == 4) {
            writer.append((CharSequence) this.d);
            this.b[this.c - 1] = 5;
            return;
        }
        if (iG != 6) {
            if (iG != 7) {
                k3.k("Nesting problem.");
                return;
            } else if (!this.e) {
                k3.k("JSON must have only one top-level value.");
                return;
            }
        }
        this.b[this.c - 1] = 7;
    }

    public void y() {
        N();
        x();
        int i2 = this.c;
        int[] iArr = this.b;
        if (i2 == iArr.length) {
            this.b = Arrays.copyOf(iArr, i2 * 2);
        }
        int[] iArr2 = this.b;
        int i3 = this.c;
        this.c = i3 + 1;
        iArr2[i3] = 1;
        this.a.write(91);
    }

    public void z() {
        N();
        x();
        int i2 = this.c;
        int[] iArr = this.b;
        if (i2 == iArr.length) {
            this.b = Arrays.copyOf(iArr, i2 * 2);
        }
        int[] iArr2 = this.b;
        int i3 = this.c;
        this.c = i3 + 1;
        iArr2[i3] = 3;
        this.a.write(123);
    }
}
