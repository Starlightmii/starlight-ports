package com.oplus.systemui.plugins.r8;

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

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ud, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0595ud implements Closeable, Flushable, AutoCloseable {
    public static final Pattern j = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    public static final String[] k = new String[128];
    public static final String[] l;
    public final Writer b;
    public int[] c;
    public int d;
    public final String e;
    public boolean f;
    public boolean g;
    public String h;
    public boolean i;

    static {
        for (int i = 0; i <= 31; i++) {
            k[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = k;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        l = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public C0595ud(Writer writer) {
        int[] iArr = new int[32];
        this.c = iArr;
        this.d = 0;
        if (iArr.length == 0) {
            this.c = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.c;
        int i = this.d;
        this.d = i + 1;
        iArr2[i] = 6;
        this.e = ":";
        this.i = true;
        Objects.requireNonNull(writer, "out == null");
        this.b = writer;
    }

    public void A() throws IOException {
        p(1, 2, ']');
    }

    public void B() throws IOException {
        p(3, 5, '}');
    }

    public void C(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.h != null) {
            throw new IllegalStateException();
        }
        if (this.d == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.h = str;
    }

    public final void D() {
    }

    public C0595ud E() throws IOException {
        if (this.h != null) {
            if (!this.i) {
                this.h = null;
                return this;
            }
            M();
        }
        a();
        this.b.write("null");
        return this;
    }

    public final int F() {
        int i = this.d;
        if (i != 0) {
            return this.c[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    public final void G(String str) throws IOException {
        String str2;
        String[] strArr = this.g ? l : k;
        Writer writer = this.b;
        writer.write(34);
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        writer.write(str, i, i2 - i);
                    }
                    writer.write(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                    writer.write(str, i, i2 - i);
                }
                writer.write(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            writer.write(str, i, length - i);
        }
        writer.write(34);
    }

    public void H(double d) throws IOException {
        M();
        if (this.f || !(Double.isNaN(d) || Double.isInfinite(d))) {
            a();
            this.b.append((CharSequence) Double.toString(d));
        } else {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d);
        }
    }

    public void I(long j2) throws IOException {
        M();
        a();
        this.b.write(Long.toString(j2));
    }

    public void J(Number number) throws IOException {
        if (number == null) {
            E();
            return;
        }
        M();
        String string = number.toString();
        if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Double.class && cls != Float.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class && !j.matcher(string).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + string);
            }
        } else if (!this.f) {
            throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(string));
        }
        a();
        this.b.append((CharSequence) string);
    }

    public void K(String str) throws IOException {
        if (str == null) {
            E();
            return;
        }
        M();
        a();
        G(str);
    }

    public void L(boolean z) throws IOException {
        M();
        a();
        this.b.write(z ? "true" : "false");
    }

    public final void M() throws IOException {
        if (this.h != null) {
            int iF = F();
            if (iF == 5) {
                this.b.write(44);
            } else if (iF != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            D();
            this.c[this.d - 1] = 4;
            G(this.h);
            this.h = null;
        }
    }

    public final void a() throws IOException {
        int iF = F();
        if (iF == 1) {
            this.c[this.d - 1] = 2;
            D();
            return;
        }
        Writer writer = this.b;
        if (iF == 2) {
            writer.append(',');
            D();
        } else {
            if (iF == 4) {
                writer.append((CharSequence) this.e);
                this.c[this.d - 1] = 5;
                return;
            }
            if (iF != 6) {
                if (iF != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            this.c[this.d - 1] = 7;
        }
    }

    public void b() throws IOException {
        M();
        a();
        int i = this.d;
        int[] iArr = this.c;
        if (i == iArr.length) {
            this.c = Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = this.c;
        int i2 = this.d;
        this.d = i2 + 1;
        iArr2[i2] = 1;
        this.b.write(91);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b.close();
        int i = this.d;
        if (i > 1 || (i == 1 && this.c[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.d = 0;
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.d == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.b.flush();
    }

    public void m() throws IOException {
        M();
        a();
        int i = this.d;
        int[] iArr = this.c;
        if (i == iArr.length) {
            this.c = Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = this.c;
        int i2 = this.d;
        this.d = i2 + 1;
        iArr2[i2] = 3;
        this.b.write(123);
    }

    public final void p(int i, int i2, char c) throws IOException {
        int iF = F();
        if (iF != i2 && iF != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.h != null) {
            throw new IllegalStateException("Dangling name: " + this.h);
        }
        this.d--;
        if (iF == i2) {
            D();
        }
        this.b.write(c);
    }
}
