package com.oplus.systemui.plugins.r8;

import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;
import kotlin.text.Typography;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.pd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0456pd implements Closeable, AutoCloseable {
    public final Reader b;
    public long j;
    public int k;
    public String l;
    public int[] m;
    public String[] o;
    public int[] p;
    public boolean c = false;
    public final char[] d = new char[1024];
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public int h = 0;
    public int i = 0;
    public int n = 1;

    static {
        P3.l = new P3(5);
    }

    public C0456pd(Reader reader) {
        int[] iArr = new int[32];
        this.m = iArr;
        iArr[0] = 6;
        this.o = new String[32];
        this.p = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.b = reader;
    }

    public void A() throws IOException {
        int iP = this.i;
        if (iP == 0) {
            iP = p();
        }
        if (iP != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + T() + I());
        }
        int i = this.n;
        this.n = i - 1;
        int[] iArr = this.p;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.i = 0;
    }

    public void B() throws IOException {
        int iP = this.i;
        if (iP == 0) {
            iP = p();
        }
        if (iP != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + T() + I());
        }
        int i = this.n;
        int i2 = i - 1;
        this.n = i2;
        this.o[i2] = null;
        int[] iArr = this.p;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.i = 0;
    }

    public final boolean C(int i) throws IOException {
        int i2;
        int i3;
        int i4 = this.h;
        int i5 = this.e;
        this.h = i4 - i5;
        int i6 = this.f;
        char[] cArr = this.d;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.f = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.f = 0;
        }
        this.e = 0;
        do {
            int i8 = this.f;
            int i9 = this.b.read(cArr, i8, cArr.length - i8);
            if (i9 == -1) {
                return false;
            }
            i2 = this.f + i9;
            this.f = i2;
            if (this.g == 0 && (i3 = this.h) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.e++;
                this.h = i3 + 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    public String D() {
        return E(false);
    }

    public final String E(boolean z) {
        StringBuilder sb = new StringBuilder("$");
        int i = 0;
        while (true) {
            int i2 = this.n;
            if (i >= i2) {
                return sb.toString();
            }
            int i3 = this.m[i];
            if (i3 == 1 || i3 == 2) {
                int i4 = this.p[i];
                if (z && i4 > 0 && i == i2 - 1) {
                    i4--;
                }
                sb.append('[');
                sb.append(i4);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String str = this.o[i];
                if (str != null) {
                    sb.append(str);
                }
            }
            i++;
        }
    }

    public String F() {
        return E(true);
    }

    public boolean G() throws IOException {
        int iP = this.i;
        if (iP == 0) {
            iP = p();
        }
        return (iP == 2 || iP == 4 || iP == 17) ? false : true;
    }

    public final boolean H(char c) throws MalformedJsonException {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m();
        return false;
    }

    final String I() {
        StringBuilder sbN = com.heytap.log.a.n(" at line ", this.g + 1, (this.e - this.h) + 1, " column ", " path ");
        sbN.append(D());
        return sbN.toString();
    }

    public boolean J() throws IOException {
        int iP = this.i;
        if (iP == 0) {
            iP = p();
        }
        if (iP == 5) {
            this.i = 0;
            int[] iArr = this.p;
            int i = this.n - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iP != 6) {
            throw new IllegalStateException("Expected a boolean but was " + T() + I());
        }
        this.i = 0;
        int[] iArr2 = this.p;
        int i2 = this.n - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return false;
    }

    public double K() throws IOException {
        int iP = this.i;
        if (iP == 0) {
            iP = p();
        }
        if (iP == 15) {
            this.i = 0;
            int[] iArr = this.p;
            int i = this.n - 1;
            iArr[i] = iArr[i] + 1;
            return this.j;
        }
        if (iP == 16) {
            this.l = new String(this.d, this.e, this.k);
            this.e += this.k;
        } else if (iP == 8 || iP == 9) {
            this.l = Q(iP == 8 ? '\'' : Typography.quote);
        } else if (iP == 10) {
            this.l = S();
        } else if (iP != 11) {
            throw new IllegalStateException("Expected a double but was " + T() + I());
        }
        this.i = 11;
        double d = Double.parseDouble(this.l);
        if (!this.c && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + d + I());
        }
        this.l = null;
        this.i = 0;
        int[] iArr2 = this.p;
        int i2 = this.n - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return d;
    }

    public int L() throws IOException {
        int iP = this.i;
        if (iP == 0) {
            iP = p();
        }
        if (iP == 15) {
            long j = this.j;
            int i = (int) j;
            if (j != i) {
                throw new NumberFormatException("Expected an int but was " + this.j + I());
            }
            this.i = 0;
            int[] iArr = this.p;
            int i2 = this.n - 1;
            iArr[i2] = iArr[i2] + 1;
            return i;
        }
        if (iP == 16) {
            this.l = new String(this.d, this.e, this.k);
            this.e += this.k;
        } else {
            if (iP != 8 && iP != 9 && iP != 10) {
                throw new IllegalStateException("Expected an int but was " + T() + I());
            }
            if (iP == 10) {
                this.l = S();
            } else {
                this.l = Q(iP == 8 ? '\'' : Typography.quote);
            }
            try {
                int i3 = Integer.parseInt(this.l);
                this.i = 0;
                int[] iArr2 = this.p;
                int i4 = this.n - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        }
        this.i = 11;
        double d = Double.parseDouble(this.l);
        int i5 = (int) d;
        if (i5 != d) {
            throw new NumberFormatException("Expected an int but was " + this.l + I());
        }
        this.l = null;
        this.i = 0;
        int[] iArr3 = this.p;
        int i6 = this.n - 1;
        iArr3[i6] = iArr3[i6] + 1;
        return i5;
    }

    public long M() throws IOException {
        int iP = this.i;
        if (iP == 0) {
            iP = p();
        }
        if (iP == 15) {
            this.i = 0;
            int[] iArr = this.p;
            int i = this.n - 1;
            iArr[i] = iArr[i] + 1;
            return this.j;
        }
        if (iP == 16) {
            this.l = new String(this.d, this.e, this.k);
            this.e += this.k;
        } else {
            if (iP != 8 && iP != 9 && iP != 10) {
                throw new IllegalStateException("Expected a long but was " + T() + I());
            }
            if (iP == 10) {
                this.l = S();
            } else {
                this.l = Q(iP == 8 ? '\'' : Typography.quote);
            }
            try {
                long j = Long.parseLong(this.l);
                this.i = 0;
                int[] iArr2 = this.p;
                int i2 = this.n - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        }
        this.i = 11;
        double d = Double.parseDouble(this.l);
        long j2 = (long) d;
        if (j2 != d) {
            throw new NumberFormatException("Expected a long but was " + this.l + I());
        }
        this.l = null;
        this.i = 0;
        int[] iArr3 = this.p;
        int i3 = this.n - 1;
        iArr3[i3] = iArr3[i3] + 1;
        return j2;
    }

    public String N() throws IOException {
        String strQ;
        int iP = this.i;
        if (iP == 0) {
            iP = p();
        }
        if (iP == 14) {
            strQ = S();
        } else if (iP == 12) {
            strQ = Q('\'');
        } else {
            if (iP != 13) {
                throw new IllegalStateException("Expected a name but was " + T() + I());
            }
            strQ = Q(Typography.quote);
        }
        this.i = 0;
        this.o[this.n - 1] = strQ;
        return strQ;
    }

    public final int O(boolean z) throws IOException {
        int i = this.e;
        int i2 = this.f;
        while (true) {
            if (i == i2) {
                this.e = i;
                if (!C(1)) {
                    if (!z) {
                        return -1;
                    }
                    throw new EOFException("End of input" + I());
                }
                i = this.e;
                i2 = this.f;
            }
            int i3 = i + 1;
            char[] cArr = this.d;
            char c = cArr[i];
            if (c == '\n') {
                this.g++;
                this.h = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.e = i3;
                    if (i3 == i2) {
                        this.e = i;
                        boolean zC = C(2);
                        this.e++;
                        if (!zC) {
                        }
                        return c;
                    }
                    m();
                    int i4 = this.e;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.e = i4 + 1;
                        while (true) {
                            if (this.e + 2 > this.f && !C(2)) {
                                a0("Unterminated comment");
                                throw null;
                            }
                            int i5 = this.e;
                            if (cArr[i5] != '\n') {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= 2) {
                                        i = this.e + 2;
                                        i2 = this.f;
                                        break;
                                    }
                                    if (cArr[this.e + i6] != "*/".charAt(i6)) {
                                        break;
                                    }
                                    i6++;
                                }
                            } else {
                                this.g++;
                                this.h = i5 + 1;
                            }
                            this.e++;
                        }
                    } else {
                        if (c2 != '/') {
                            return c;
                        }
                        this.e = i4 + 1;
                        X();
                        i = this.e;
                        i2 = this.f;
                    }
                } else {
                    if (c != '#') {
                        this.e = i3;
                        return c;
                    }
                    this.e = i3;
                    m();
                    X();
                    i = this.e;
                    i2 = this.f;
                }
            }
            i = i3;
        }
    }

    public void P() throws IOException {
        int iP = this.i;
        if (iP == 0) {
            iP = p();
        }
        if (iP != 7) {
            throw new IllegalStateException("Expected null but was " + T() + I());
        }
        this.i = 0;
        int[] iArr = this.p;
        int i = this.n - 1;
        iArr[i] = iArr[i] + 1;
    }

    public final String Q(char c) throws MalformedJsonException {
        int i;
        char[] cArr;
        StringBuilder sb = null;
        do {
            int i2 = this.e;
            int i3 = this.f;
            while (true) {
                int i4 = i3;
                i = i2;
                while (true) {
                    cArr = this.d;
                    if (i2 < i4) {
                        int i5 = i2 + 1;
                        char c2 = cArr[i2];
                        if (c2 == c) {
                            this.e = i5;
                            int i6 = (i5 - i) - 1;
                            if (sb == null) {
                                return new String(cArr, i, i6);
                            }
                            sb.append(cArr, i, i6);
                            return sb.toString();
                        }
                        if (c2 == '\\') {
                            this.e = i5;
                            int i7 = i5 - i;
                            int i8 = i7 - 1;
                            if (sb == null) {
                                sb = new StringBuilder(Math.max(i7 * 2, 16));
                            }
                            sb.append(cArr, i, i8);
                            sb.append(V());
                            i2 = this.e;
                            i3 = this.f;
                        } else {
                            if (c2 == '\n') {
                                this.g++;
                                this.h = i5;
                            }
                            i2 = i5;
                        }
                    }
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i2 - i) * 2, 16));
            }
            sb.append(cArr, i, i2 - i);
            this.e = i2;
        } while (C(1));
        a0("Unterminated string");
        throw null;
    }

    public String R() throws IOException {
        String str;
        int iP = this.i;
        if (iP == 0) {
            iP = p();
        }
        if (iP == 10) {
            str = S();
        } else if (iP == 8) {
            str = Q('\'');
        } else if (iP == 9) {
            str = Q(Typography.quote);
        } else if (iP == 11) {
            str = this.l;
            this.l = null;
        } else if (iP == 15) {
            str = Long.toString(this.j);
        } else {
            if (iP != 16) {
                throw new IllegalStateException("Expected a string but was " + T() + I());
            }
            str = new String(this.d, this.e, this.k);
            this.e += this.k;
        }
        this.i = 0;
        int[] iArr = this.p;
        int i = this.n - 1;
        iArr[i] = iArr[i] + 1;
        return str;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    public final String S() throws MalformedJsonException {
        String string;
        StringBuilder sb = null;
        int i = 0;
        while (true) {
            int i2 = 0;
            while (true) {
                int i3 = this.e;
                int i4 = i3 + i2;
                int i5 = this.f;
                char[] cArr = this.d;
                if (i4 < i5) {
                    char c = cArr[i3 + i2];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        m();
                    }
                    i = i2;
                } else if (i2 >= cArr.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i2, 16));
                    }
                    sb.append(cArr, this.e, i2);
                    this.e += i2;
                    if (!C(1)) {
                    }
                } else if (!C(i2 + 1)) {
                    i = i2;
                }
                if (sb == null) {
                    string = new String(cArr, this.e, i);
                } else {
                    sb.append(cArr, this.e, i);
                    string = sb.toString();
                }
                this.e += i;
                return string;
            }
        }
    }

    public JsonToken T() throws IOException {
        int iP = this.i;
        if (iP == 0) {
            iP = p();
        }
        switch (iP) {
            case 1:
                return JsonToken.d;
            case 2:
                return JsonToken.e;
            case 3:
                return JsonToken.b;
            case 4:
                return JsonToken.c;
            case 5:
            case 6:
                return JsonToken.i;
            case 7:
                return JsonToken.j;
            case 8:
            case 9:
            case 10:
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                return JsonToken.g;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
            case 14:
                return JsonToken.f;
            case 15:
            case 16:
                return JsonToken.h;
            case 17:
                return JsonToken.k;
            default:
                throw new AssertionError();
        }
    }

    public final void U(int i) {
        int i2 = this.n;
        int[] iArr = this.m;
        if (i2 == iArr.length) {
            int i3 = i2 * 2;
            this.m = Arrays.copyOf(iArr, i3);
            this.p = Arrays.copyOf(this.p, i3);
            this.o = (String[]) Arrays.copyOf(this.o, i3);
        }
        int[] iArr2 = this.m;
        int i4 = this.n;
        this.n = i4 + 1;
        iArr2[i4] = i;
    }

    public final char V() throws MalformedJsonException {
        int i;
        if (this.e == this.f && !C(1)) {
            a0("Unterminated escape sequence");
            throw null;
        }
        int i2 = this.e;
        int i3 = i2 + 1;
        this.e = i3;
        char[] cArr = this.d;
        char c = cArr[i2];
        if (c == '\n') {
            this.g++;
            this.h = i3;
            return c;
        }
        if (c == '\"' || c == '\'' || c == '/' || c == '\\') {
            return c;
        }
        if (c == 'b') {
            return '\b';
        }
        if (c == 'f') {
            return '\f';
        }
        if (c == 'n') {
            return '\n';
        }
        if (c == 'r') {
            return '\r';
        }
        if (c == 't') {
            return '\t';
        }
        if (c != 'u') {
            a0("Invalid escape sequence");
            throw null;
        }
        if (i2 + 5 > this.f && !C(4)) {
            a0("Unterminated escape sequence");
            throw null;
        }
        int i4 = this.e;
        int i5 = i4 + 4;
        char c2 = 0;
        while (i4 < i5) {
            char c3 = cArr[i4];
            char c4 = (char) (c2 << 4);
            if (c3 >= '0' && c3 <= '9') {
                i = c3 - '0';
            } else if (c3 >= 'a' && c3 <= 'f') {
                i = c3 - 'W';
            } else {
                if (c3 < 'A' || c3 > 'F') {
                    throw new NumberFormatException("\\u".concat(new String(cArr, this.e, 4)));
                }
                i = c3 - '7';
            }
            c2 = (char) (i + c4);
            i4++;
        }
        this.e += 4;
        return c2;
    }

    public final void W(char c) throws MalformedJsonException {
        do {
            int i = this.e;
            int i2 = this.f;
            while (i < i2) {
                int i3 = i + 1;
                char c2 = this.d[i];
                if (c2 == c) {
                    this.e = i3;
                    return;
                }
                if (c2 == '\\') {
                    this.e = i3;
                    V();
                    i = this.e;
                    i2 = this.f;
                } else {
                    if (c2 == '\n') {
                        this.g++;
                        this.h = i3;
                    }
                    i = i3;
                }
            }
            this.e = i;
        } while (C(1));
        a0("Unterminated string");
        throw null;
    }

    public final void X() {
        char c;
        do {
            if (this.e >= this.f && !C(1)) {
                return;
            }
            int i = this.e;
            int i2 = i + 1;
            this.e = i2;
            c = this.d[i];
            if (c == '\n') {
                this.g++;
                this.h = i2;
                return;
            }
        } while (c != '\r');
    }

    public final void Y() throws MalformedJsonException {
        do {
            int i = 0;
            while (true) {
                int i2 = this.e;
                if (i2 + i < this.f) {
                    char c = this.d[i2 + i];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        m();
                    }
                    this.e += i;
                    return;
                }
                this.e = i2 + i;
            }
        } while (C(1));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void Z() throws IOException {
        int i = 0;
        do {
            int iP = this.i;
            if (iP == 0) {
                iP = p();
            }
            switch (iP) {
                case 1:
                    U(3);
                    i++;
                    this.i = 0;
                    break;
                case 2:
                    if (i == 0) {
                        this.o[this.n - 1] = null;
                    }
                    this.n--;
                    i--;
                    this.i = 0;
                    break;
                case 3:
                    U(1);
                    i++;
                    this.i = 0;
                    break;
                case 4:
                    this.n--;
                    i--;
                    this.i = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                case 15:
                default:
                    this.i = 0;
                    break;
                case 8:
                    W('\'');
                    this.i = 0;
                    break;
                case 9:
                    W(Typography.quote);
                    this.i = 0;
                    break;
                case 10:
                    Y();
                    this.i = 0;
                    break;
                case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                    W('\'');
                    if (i == 0) {
                        this.o[this.n - 1] = "<skipped>";
                    }
                    this.i = 0;
                    break;
                case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                    W(Typography.quote);
                    if (i == 0) {
                        this.o[this.n - 1] = "<skipped>";
                    }
                    this.i = 0;
                    break;
                case 14:
                    Y();
                    if (i == 0) {
                        this.o[this.n - 1] = "<skipped>";
                    }
                    this.i = 0;
                    break;
                case 16:
                    this.e += this.k;
                    this.i = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i > 0);
        int[] iArr = this.p;
        int i2 = this.n - 1;
        iArr[i2] = iArr[i2] + 1;
    }

    public void a() throws IOException {
        int iP = this.i;
        if (iP == 0) {
            iP = p();
        }
        if (iP == 3) {
            U(1);
            this.p[this.n - 1] = 0;
            this.i = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + T() + I());
        }
    }

    public final void a0(String str) throws MalformedJsonException {
        StringBuilder sbM = com.heytap.log.a.m(str);
        sbM.append(I());
        throw new MalformedJsonException(sbM.toString());
    }

    public void b() throws IOException {
        int iP = this.i;
        if (iP == 0) {
            iP = p();
        }
        if (iP == 1) {
            U(3);
            this.i = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + T() + I());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.i = 0;
        this.m[0] = 8;
        this.n = 1;
        this.b.close();
    }

    public final void m() throws MalformedJsonException {
        if (this.c) {
            return;
        }
        a0("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0146  */
    /* JADX WARN: Code duplicated, block: B:108:0x0162  */
    /* JADX WARN: Code duplicated, block: B:110:0x016a  */
    /* JADX WARN: Code duplicated, block: B:115:0x017f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:116:0x0180  */
    /* JADX WARN: Code duplicated, block: B:119:0x0192  */
    /* JADX WARN: Code duplicated, block: B:122:0x0198  */
    /* JADX WARN: Code duplicated, block: B:125:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a9 A[PHI: r4 r15
      0x01a9: PHI (r4v10 int) = (r4v9 int), (r4v15 int) binds: [B:118:0x0190, B:125:0x01a3] A[DONT_GENERATE, DONT_INLINE]
      0x01a9: PHI (r15v3 int) = (r15v2 int), (r15v4 int) binds: [B:118:0x0190, B:125:0x01a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:128:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:130:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:168:0x0214  */
    /* JADX WARN: Code duplicated, block: B:169:0x0216  */
    /* JADX WARN: Code duplicated, block: B:181:0x0237 A[DONT_INVERT, PHI: r8
      0x0237: PHI (r8v19 int) = (r8v18 int), (r8v20 int) binds: [B:167:0x0212, B:173:0x021f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:182:0x0239  */
    /* JADX WARN: Code duplicated, block: B:195:0x0256  */
    /* JADX WARN: Code duplicated, block: B:197:0x0259  */
    /* JADX WARN: Code duplicated, block: B:200:0x025e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:204:0x0267 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:205:0x0268  */
    /* JADX WARN: Code duplicated, block: B:207:0x0272  */
    /* JADX WARN: Code duplicated, block: B:209:0x0278  */
    /* JADX WARN: Code duplicated, block: B:211:0x027e  */
    /* JADX WARN: Code duplicated, block: B:213:0x0281 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:214:0x0283  */
    /* JADX WARN: Code duplicated, block: B:216:0x0287  */
    /* JADX WARN: Code duplicated, block: B:226:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:228:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:269:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x01a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x015b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:92:0x012a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0136  */
    /* JADX WARN: Code duplicated, block: B:97:0x013d  */
    public final int p() throws IOException {
        int iO;
        int i;
        int iO2;
        char c;
        String str;
        String str2;
        int i2;
        int length;
        int i3;
        char c2;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        char c3;
        int i8;
        int i9;
        int[] iArr = this.m;
        int i10 = this.n - 1;
        int i11 = iArr[i10];
        char[] cArr = this.d;
        if (i11 == 1) {
            iArr[i10] = 2;
        } else if (i11 == 2) {
            int iO3 = O(true);
            if (iO3 != 44) {
                if (iO3 != 59) {
                    if (iO3 == 93) {
                        this.i = 4;
                        return 4;
                    }
                    a0("Unterminated array");
                    throw null;
                }
                m();
            }
        } else {
            if (i11 == 3 || i11 == 5) {
                iArr[i10] = 4;
                if (i11 == 5 && (iO = O(true)) != 44) {
                    if (iO != 59) {
                        if (iO == 125) {
                            this.i = 2;
                            return 2;
                        }
                        a0("Unterminated object");
                        throw null;
                    }
                    m();
                }
                int iO4 = O(true);
                if (iO4 == 34) {
                    this.i = 13;
                    return 13;
                }
                if (iO4 == 39) {
                    m();
                    this.i = 12;
                    return 12;
                }
                if (iO4 == 125) {
                    if (i11 != 5) {
                        this.i = 2;
                        return 2;
                    }
                    a0("Expected name");
                    throw null;
                }
                m();
                this.e--;
                if (H((char) iO4)) {
                    this.i = 14;
                    return 14;
                }
                a0("Expected name");
                throw null;
            }
            if (i11 != 4) {
                if (i11 == 6) {
                    if (this.c) {
                        O(true);
                        int i12 = this.e;
                        this.e = i12 - 1;
                        if (i12 + 4 <= this.f || C(5)) {
                            int i13 = this.e;
                            if (cArr[i13] == ')' && cArr[i13 + 1] == ']' && cArr[i13 + 2] == '}' && cArr[i13 + 3] == '\'' && cArr[i13 + 4] == '\n') {
                                this.e = i13 + 5;
                            }
                        }
                    }
                    this.m[this.n - 1] = 7;
                } else if (i11 == 7) {
                    i = 0;
                    if (O(false) == -1) {
                        this.i = 17;
                        return 17;
                    }
                    m();
                    this.e--;
                } else {
                    i = 0;
                    if (i11 == 8) {
                        throw new IllegalStateException("JsonReader is closed");
                    }
                }
                iO2 = O(true);
                if (iO2 != 34) {
                    this.i = 9;
                    return 9;
                }
                if (iO2 != 39) {
                    m();
                    this.i = 8;
                    return 8;
                }
                if (iO2 != 44 && iO2 != 59) {
                    if (iO2 != 91) {
                        this.i = 3;
                        return 3;
                    }
                    if (iO2 != 93) {
                        if (iO2 != 123) {
                            this.i = 1;
                            return 1;
                        }
                        int i14 = this.e - 1;
                        this.e = i14;
                        c = cArr[i14];
                        if (c != 't' || c == 'T') {
                            str = "true";
                            str2 = "TRUE";
                            i2 = 5;
                        } else {
                            if (c != 'f' && c != 'F') {
                                if (c != 'n' && c != 'N') {
                                    i2 = i;
                                    break;
                                }
                                str = "null";
                                str2 = "NULL";
                                i2 = 7;
                                if (i2 != 0) {
                                    return i2;
                                }
                                int i15 = this.e;
                                i4 = this.f;
                                i5 = i;
                                i6 = i5;
                                int i16 = i6;
                                i7 = i15;
                                z = true;
                                long j = 0;
                                while (true) {
                                    if (i7 + i6 != i4) {
                                        c3 = cArr[i7 + i6];
                                        if (c3 != '+') {
                                            if (c3 != 'E' || c3 == 'e') {
                                                if (i5 != 2 || i5 == 4) {
                                                    i5 = 5;
                                                    i6++;
                                                }
                                            } else if (c3 == '-') {
                                                if (i5 == 0) {
                                                    i5 = 1;
                                                    i16 = 1;
                                                } else {
                                                    if (i5 != 5) {
                                                    }
                                                    i5 = 6;
                                                }
                                                i6++;
                                            } else if (c3 != '.') {
                                                if (c3 >= '0' && c3 <= '9') {
                                                    if (i5 == 1 || i5 == 0) {
                                                        j = -(c3 - '0');
                                                        i5 = 2;
                                                    } else if (i5 == 2) {
                                                        if (j != 0) {
                                                            long j2 = (10 * j) - ((long) (c3 - '0'));
                                                            z &= j > -922337203685477580L || (j == -922337203685477580L && j2 < j);
                                                            j = j2;
                                                        }
                                                    } else if (i5 == 3) {
                                                        i5 = 4;
                                                    } else if (i5 == 5 || i5 == 6) {
                                                        i5 = 7;
                                                    }
                                                    i6++;
                                                } else if (!H(c3)) {
                                                    i9 = 2;
                                                    if (i5 != 2) {
                                                        if (i5 != i9 || i5 == 4 || i5 == 7) {
                                                            this.k = i6;
                                                            i8 = 16;
                                                            this.i = 16;
                                                        }
                                                    } else if (z || ((j == Long.MIN_VALUE && i16 == 0) || (j == 0 && i16 != 0))) {
                                                        i9 = 2;
                                                        if (i5 != i9) {
                                                        }
                                                        this.k = i6;
                                                        i8 = 16;
                                                        this.i = 16;
                                                    } else {
                                                        if (i16 == 0) {
                                                            j = -j;
                                                        }
                                                        this.j = j;
                                                        this.e += i6;
                                                        i8 = 15;
                                                        this.i = 15;
                                                    }
                                                }
                                            } else if (i5 == 2) {
                                                i5 = 3;
                                                i6++;
                                            }
                                            if (i8 != 0) {
                                                return i8;
                                            }
                                            if (H(cArr[this.e])) {
                                                a0("Expected value");
                                                throw null;
                                            }
                                            m();
                                            this.i = 10;
                                            return 10;
                                        }
                                        if (i5 != 5) {
                                        }
                                        i5 = 6;
                                        i6++;
                                    } else if (i6 != cArr.length) {
                                        if (C(i6 + 1)) {
                                            i7 = this.e;
                                            i4 = this.f;
                                            c3 = cArr[i7 + i6];
                                            if (c3 != '+') {
                                                if (c3 != 'E') {
                                                    if (i5 != 2) {
                                                    }
                                                    i5 = 5;
                                                    i6++;
                                                } else {
                                                    if (i5 != 2) {
                                                    }
                                                    i5 = 5;
                                                    i6++;
                                                }
                                                if (i8 != 0) {
                                                    return i8;
                                                }
                                                if (H(cArr[this.e])) {
                                                    a0("Expected value");
                                                    throw null;
                                                }
                                                m();
                                                this.i = 10;
                                                return 10;
                                            }
                                            if (i5 != 5) {
                                            }
                                            i5 = 6;
                                            i6++;
                                        }
                                        i9 = 2;
                                        if (i5 != 2) {
                                            if (i5 != i9) {
                                            }
                                            this.k = i6;
                                            i8 = 16;
                                            this.i = 16;
                                        } else {
                                            if (z) {
                                            }
                                            i9 = 2;
                                            if (i5 != i9) {
                                            }
                                            this.k = i6;
                                            i8 = 16;
                                            this.i = 16;
                                        }
                                        if (i8 != 0) {
                                            return i8;
                                        }
                                        if (H(cArr[this.e])) {
                                            a0("Expected value");
                                            throw null;
                                        }
                                        m();
                                        this.i = 10;
                                        return 10;
                                    }
                                    i8 = 0;
                                    if (i8 != 0) {
                                        return i8;
                                    }
                                    if (H(cArr[this.e])) {
                                        a0("Expected value");
                                        throw null;
                                    }
                                    m();
                                    this.i = 10;
                                    return 10;
                                }
                            }
                            str = "false";
                            str2 = "FALSE";
                            i2 = 6;
                        }
                        length = str.length();
                        i3 = 1;
                        while (true) {
                            if (i3 >= length) {
                                if ((this.e + length < this.f && !C(length + 1)) || !H(cArr[this.e + length])) {
                                    this.e += length;
                                    this.i = i2;
                                    break;
                                }
                                break;
                            }
                            if ((this.e + i3 >= this.f || C(i3 + 1)) && ((c2 = cArr[this.e + i3]) == str.charAt(i3) || c2 == str2.charAt(i3))) {
                            }
                            i2 = i;
                            break;
                        }
                        if (i2 != 0) {
                            return i2;
                        }
                        int i17 = this.e;
                        i4 = this.f;
                        i5 = i;
                        i6 = i5;
                        int i18 = i6;
                        i7 = i17;
                        z = true;
                        long j3 = 0;
                        while (true) {
                            if (i7 + i6 != i4) {
                                c3 = cArr[i7 + i6];
                                if (c3 != '+') {
                                    if (c3 != 'E') {
                                        if (i5 != 2) {
                                        }
                                        i5 = 5;
                                        i6++;
                                    } else {
                                        if (i5 != 2) {
                                        }
                                        i5 = 5;
                                        i6++;
                                    }
                                    if (i8 != 0) {
                                        return i8;
                                    }
                                    if (H(cArr[this.e])) {
                                        a0("Expected value");
                                        throw null;
                                    }
                                    m();
                                    this.i = 10;
                                    return 10;
                                }
                                if (i5 != 5) {
                                }
                                i5 = 6;
                                i6++;
                            } else if (i6 != cArr.length) {
                                if (C(i6 + 1)) {
                                    i7 = this.e;
                                    i4 = this.f;
                                    c3 = cArr[i7 + i6];
                                    if (c3 != '+') {
                                        if (c3 != 'E') {
                                            if (i5 != 2) {
                                            }
                                            i5 = 5;
                                            i6++;
                                        } else {
                                            if (i5 != 2) {
                                            }
                                            i5 = 5;
                                            i6++;
                                        }
                                        if (i8 != 0) {
                                            return i8;
                                        }
                                        if (H(cArr[this.e])) {
                                            a0("Expected value");
                                            throw null;
                                        }
                                        m();
                                        this.i = 10;
                                        return 10;
                                    }
                                    if (i5 != 5) {
                                    }
                                    i5 = 6;
                                    i6++;
                                }
                                i9 = 2;
                                if (i5 != 2) {
                                    if (i5 != i9) {
                                    }
                                    this.k = i6;
                                    i8 = 16;
                                    this.i = 16;
                                } else {
                                    if (z) {
                                    }
                                    i9 = 2;
                                    if (i5 != i9) {
                                    }
                                    this.k = i6;
                                    i8 = 16;
                                    this.i = 16;
                                }
                                if (i8 != 0) {
                                    return i8;
                                }
                                if (H(cArr[this.e])) {
                                    a0("Expected value");
                                    throw null;
                                }
                                m();
                                this.i = 10;
                                return 10;
                            }
                            i8 = 0;
                            if (i8 != 0) {
                                return i8;
                            }
                            if (H(cArr[this.e])) {
                                a0("Expected value");
                                throw null;
                            }
                            m();
                            this.i = 10;
                            return 10;
                        }
                    }
                    if (i11 == 1) {
                        this.i = 4;
                        return 4;
                    }
                }
                if (i11 == 1 && i11 != 2) {
                    a0("Unexpected value");
                    throw null;
                }
                m();
                this.e--;
                this.i = 7;
                return 7;
            }
            iArr[i10] = 5;
            int iO5 = O(true);
            if (iO5 != 58) {
                if (iO5 != 61) {
                    a0("Expected ':'");
                    throw null;
                }
                m();
                if (this.e < this.f || C(1)) {
                    int i19 = this.e;
                    if (cArr[i19] == '>') {
                        this.e = i19 + 1;
                    }
                }
            }
        }
        i = 0;
        iO2 = O(true);
        if (iO2 != 34) {
            this.i = 9;
            return 9;
        }
        if (iO2 != 39) {
            m();
            this.i = 8;
            return 8;
        }
        if (iO2 != 44) {
            if (iO2 != 91) {
                this.i = 3;
                return 3;
            }
            if (iO2 != 93) {
                if (iO2 != 123) {
                    this.i = 1;
                    return 1;
                }
                int i110 = this.e - 1;
                this.e = i110;
                c = cArr[i110];
                if (c != 't') {
                    str = "true";
                    str2 = "TRUE";
                    i2 = 5;
                    length = str.length();
                    i3 = 1;
                    while (true) {
                        if (i3 >= length) {
                            if (this.e + length < this.f) {
                            }
                            this.e += length;
                            this.i = i2;
                            break;
                        }
                        i3 = this.e + i3 >= this.f ? i3 + 1 : i3 + 1;
                    }
                    if (i2 != 0) {
                        return i2;
                    }
                    int i111 = this.e;
                    i4 = this.f;
                    i5 = i;
                    i6 = i5;
                    int i112 = i6;
                    i7 = i111;
                    z = true;
                    long j4 = 0;
                    while (true) {
                        if (i7 + i6 != i4) {
                            c3 = cArr[i7 + i6];
                            if (c3 != '+') {
                                if (c3 != 'E') {
                                    if (i5 != 2) {
                                    }
                                    i5 = 5;
                                    i6++;
                                } else {
                                    if (i5 != 2) {
                                    }
                                    i5 = 5;
                                    i6++;
                                }
                                if (i8 != 0) {
                                    return i8;
                                }
                                if (H(cArr[this.e])) {
                                    a0("Expected value");
                                    throw null;
                                }
                                m();
                                this.i = 10;
                                return 10;
                            }
                            if (i5 != 5) {
                            }
                            i5 = 6;
                            i6++;
                        } else if (i6 != cArr.length) {
                            if (C(i6 + 1)) {
                                i7 = this.e;
                                i4 = this.f;
                                c3 = cArr[i7 + i6];
                                if (c3 != '+') {
                                    if (c3 != 'E') {
                                        if (i5 != 2) {
                                        }
                                        i5 = 5;
                                        i6++;
                                    } else {
                                        if (i5 != 2) {
                                        }
                                        i5 = 5;
                                        i6++;
                                    }
                                    if (i8 != 0) {
                                        return i8;
                                    }
                                    if (H(cArr[this.e])) {
                                        a0("Expected value");
                                        throw null;
                                    }
                                    m();
                                    this.i = 10;
                                    return 10;
                                }
                                if (i5 != 5) {
                                }
                                i5 = 6;
                                i6++;
                            }
                            i9 = 2;
                            if (i5 != 2) {
                                if (i5 != i9) {
                                }
                                this.k = i6;
                                i8 = 16;
                                this.i = 16;
                            } else {
                                if (z) {
                                }
                                i9 = 2;
                                if (i5 != i9) {
                                }
                                this.k = i6;
                                i8 = 16;
                                this.i = 16;
                            }
                            if (i8 != 0) {
                                return i8;
                            }
                            if (H(cArr[this.e])) {
                                a0("Expected value");
                                throw null;
                            }
                            m();
                            this.i = 10;
                            return 10;
                        }
                        i8 = 0;
                        if (i8 != 0) {
                            return i8;
                        }
                        if (H(cArr[this.e])) {
                            a0("Expected value");
                            throw null;
                        }
                        m();
                        this.i = 10;
                        return 10;
                    }
                }
                str = "true";
                str2 = "TRUE";
                i2 = 5;
                length = str.length();
                i3 = 1;
                while (true) {
                    if (i3 >= length) {
                        if (this.e + length < this.f) {
                        }
                        this.e += length;
                        this.i = i2;
                        break;
                    }
                    if (this.e + i3 >= this.f) {
                    }
                }
                if (i2 != 0) {
                    return i2;
                }
                int i113 = this.e;
                i4 = this.f;
                i5 = i;
                i6 = i5;
                int i114 = i6;
                i7 = i113;
                z = true;
                long j5 = 0;
                while (true) {
                    if (i7 + i6 != i4) {
                        c3 = cArr[i7 + i6];
                        if (c3 != '+') {
                            if (c3 != 'E') {
                                if (i5 != 2) {
                                }
                                i5 = 5;
                                i6++;
                            } else {
                                if (i5 != 2) {
                                }
                                i5 = 5;
                                i6++;
                            }
                            if (i8 != 0) {
                                return i8;
                            }
                            if (H(cArr[this.e])) {
                                a0("Expected value");
                                throw null;
                            }
                            m();
                            this.i = 10;
                            return 10;
                        }
                        if (i5 != 5) {
                        }
                        i5 = 6;
                        i6++;
                    } else if (i6 != cArr.length) {
                        if (C(i6 + 1)) {
                            i7 = this.e;
                            i4 = this.f;
                            c3 = cArr[i7 + i6];
                            if (c3 != '+') {
                                if (c3 != 'E') {
                                    if (i5 != 2) {
                                    }
                                    i5 = 5;
                                    i6++;
                                } else {
                                    if (i5 != 2) {
                                    }
                                    i5 = 5;
                                    i6++;
                                }
                                if (i8 != 0) {
                                    return i8;
                                }
                                if (H(cArr[this.e])) {
                                    a0("Expected value");
                                    throw null;
                                }
                                m();
                                this.i = 10;
                                return 10;
                            }
                            if (i5 != 5) {
                            }
                            i5 = 6;
                            i6++;
                        }
                        i9 = 2;
                        if (i5 != 2) {
                            if (i5 != i9) {
                            }
                            this.k = i6;
                            i8 = 16;
                            this.i = 16;
                        } else {
                            if (z) {
                            }
                            i9 = 2;
                            if (i5 != i9) {
                            }
                            this.k = i6;
                            i8 = 16;
                            this.i = 16;
                        }
                        if (i8 != 0) {
                            return i8;
                        }
                        if (H(cArr[this.e])) {
                            a0("Expected value");
                            throw null;
                        }
                        m();
                        this.i = 10;
                        return 10;
                    }
                    i8 = 0;
                    if (i8 != 0) {
                        return i8;
                    }
                    if (H(cArr[this.e])) {
                        a0("Expected value");
                        throw null;
                    }
                    m();
                    this.i = 10;
                    return 10;
                }
                i2 = i;
                if (i2 != 0) {
                    return i2;
                }
                int i115 = this.e;
                i4 = this.f;
                i5 = i;
                i6 = i5;
                int i116 = i6;
                i7 = i115;
                z = true;
                long j6 = 0;
                while (true) {
                    if (i7 + i6 != i4) {
                        c3 = cArr[i7 + i6];
                        if (c3 != '+') {
                            if (c3 != 'E') {
                                if (i5 != 2) {
                                }
                                i5 = 5;
                                i6++;
                            } else {
                                if (i5 != 2) {
                                }
                                i5 = 5;
                                i6++;
                            }
                            if (i8 != 0) {
                                return i8;
                            }
                            if (H(cArr[this.e])) {
                                a0("Expected value");
                                throw null;
                            }
                            m();
                            this.i = 10;
                            return 10;
                        }
                        if (i5 != 5) {
                        }
                        i5 = 6;
                        i6++;
                    } else if (i6 != cArr.length) {
                        if (C(i6 + 1)) {
                            i7 = this.e;
                            i4 = this.f;
                            c3 = cArr[i7 + i6];
                            if (c3 != '+') {
                                if (c3 != 'E') {
                                    if (i5 != 2) {
                                    }
                                    i5 = 5;
                                    i6++;
                                } else {
                                    if (i5 != 2) {
                                    }
                                    i5 = 5;
                                    i6++;
                                }
                                if (i8 != 0) {
                                    return i8;
                                }
                                if (H(cArr[this.e])) {
                                    a0("Expected value");
                                    throw null;
                                }
                                m();
                                this.i = 10;
                                return 10;
                            }
                            if (i5 != 5) {
                            }
                            i5 = 6;
                            i6++;
                        }
                        i9 = 2;
                        if (i5 != 2) {
                            if (i5 != i9) {
                            }
                            this.k = i6;
                            i8 = 16;
                            this.i = 16;
                        } else {
                            if (z) {
                            }
                            i9 = 2;
                            if (i5 != i9) {
                            }
                            this.k = i6;
                            i8 = 16;
                            this.i = 16;
                        }
                        if (i8 != 0) {
                            return i8;
                        }
                        if (H(cArr[this.e])) {
                            a0("Expected value");
                            throw null;
                        }
                        m();
                        this.i = 10;
                        return 10;
                    }
                    i8 = 0;
                    if (i8 != 0) {
                        return i8;
                    }
                    if (H(cArr[this.e])) {
                        a0("Expected value");
                        throw null;
                    }
                    m();
                    this.i = 10;
                    return 10;
                }
            }
            if (i11 == 1) {
                this.i = 4;
                return 4;
            }
        }
        if (i11 == 1) {
        }
        m();
        this.e--;
        this.i = 7;
        return 7;
    }

    public String toString() {
        return getClass().getSimpleName() + I();
    }
}
