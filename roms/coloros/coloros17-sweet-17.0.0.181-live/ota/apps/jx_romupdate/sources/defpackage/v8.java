package defpackage;

import com.heytap.msp.push.mode.ErrorCode;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class v8 implements Closeable {
    public StringReader a;
    public boolean b;
    public char[] c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public long i;
    public int j;
    public String k;
    public int[] l;
    public int m;
    public String[] n;
    public int[] o;

    static {
        i1.c = new i1(13);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x017b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:116:0x017c  */
    /* JADX WARN: Code duplicated, block: B:119:0x018d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0193  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a4 A[PHI: r2 r11
      0x01a4: PHI (r2v42 int) = (r2v41 int), (r2v54 int) binds: [B:118:0x018b, B:126:0x01a0] A[DONT_GENERATE, DONT_INLINE]
      0x01a4: PHI (r11v11 int) = (r11v10 int), (r11v12 int) binds: [B:118:0x018b, B:126:0x01a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:129:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:171:0x021f  */
    /* JADX WARN: Code duplicated, block: B:172:0x0221  */
    /* JADX WARN: Code duplicated, block: B:184:0x0242 A[DONT_INVERT, PHI: r9
      0x0242: PHI (r9v20 char) = (r9v19 char), (r9v21 char) binds: [B:170:0x021d, B:176:0x022a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:185:0x0244  */
    /* JADX WARN: Code duplicated, block: B:200:0x0269  */
    /* JADX WARN: Code duplicated, block: B:203:0x026e  */
    /* JADX WARN: Code duplicated, block: B:208:0x027c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:209:0x027d  */
    /* JADX WARN: Code duplicated, block: B:211:0x0287  */
    /* JADX WARN: Code duplicated, block: B:213:0x028f  */
    /* JADX WARN: Code duplicated, block: B:275:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x019b A[SYNTHETIC] */
    public final int A() throws IOException {
        int iN;
        int i;
        String str;
        String str2;
        int i2;
        int i3;
        char c;
        int i4;
        int i5;
        boolean z;
        int i6;
        boolean z2;
        char c2;
        char c3;
        int i7;
        char c4;
        char[] cArr = this.c;
        int[] iArr = this.l;
        boolean z3 = true;
        int i8 = this.m - 1;
        int i9 = iArr[i8];
        if (i9 == 1) {
            iArr[i8] = 2;
        } else if (i9 == 2) {
            int iN2 = N(true);
            if (iN2 != 44) {
                if (iN2 != 59) {
                    if (iN2 == 93) {
                        this.h = 4;
                        return 4;
                    }
                    Z("Unterminated array");
                    throw null;
                }
                z();
            }
        } else {
            if (i9 == 3 || i9 == 5) {
                iArr[i8] = 4;
                if (i9 == 5 && (iN = N(true)) != 44) {
                    if (iN != 59) {
                        if (iN == 125) {
                            this.h = 2;
                            return 2;
                        }
                        Z("Unterminated object");
                        throw null;
                    }
                    z();
                }
                int iN3 = N(true);
                if (iN3 == 34) {
                    this.h = 13;
                    return 13;
                }
                if (iN3 == 39) {
                    z();
                    this.h = 12;
                    return 12;
                }
                if (iN3 == 125) {
                    if (i9 != 5) {
                        this.h = 2;
                        return 2;
                    }
                    Z("Expected name");
                    throw null;
                }
                z();
                this.d--;
                if (G((char) iN3)) {
                    this.h = 14;
                    return 14;
                }
                Z("Expected name");
                throw null;
            }
            if (i9 == 4) {
                iArr[i8] = 5;
                int iN4 = N(true);
                if (iN4 != 58) {
                    if (iN4 != 61) {
                        Z("Expected ':'");
                        throw null;
                    }
                    z();
                    if (this.d < this.e || D(1)) {
                        int i10 = this.d;
                        if (cArr[i10] == '>') {
                            this.d = i10 + 1;
                        }
                    }
                }
            } else if (i9 == 6) {
                if (this.b) {
                    N(true);
                    int i11 = this.d;
                    this.d = i11 - 1;
                    if (i11 + 4 <= this.e || D(5)) {
                        int i12 = this.d;
                        if (cArr[i12] == ')' && cArr[i12 + 1] == ']' && cArr[i12 + 2] == '}' && cArr[i12 + 3] == '\'' && cArr[i12 + 4] == '\n') {
                            this.d = i12 + 5;
                        }
                    }
                }
                this.l[this.m - 1] = 7;
            } else if (i9 == 7) {
                if (N(false) == -1) {
                    this.h = 17;
                    return 17;
                }
                z();
                this.d--;
            } else if (i9 == 8) {
                k3.k("JsonReader is closed");
                return 0;
            }
        }
        int iN5 = N(true);
        if (iN5 == 34) {
            this.h = 9;
            return 9;
        }
        if (iN5 == 39) {
            z();
            this.h = 8;
            return 8;
        }
        if (iN5 == 44 || iN5 == 59) {
            i = 1;
        } else {
            if (iN5 == 91) {
                this.h = 3;
                return 3;
            }
            if (iN5 != 93) {
                if (iN5 == 123) {
                    this.h = 1;
                    return 1;
                }
                int i13 = this.d - 1;
                this.d = i13;
                char c5 = cArr[i13];
                if (c5 == 't' || c5 == 'T') {
                    str = "true";
                    str2 = "TRUE";
                    i2 = 5;
                } else {
                    if (c5 != 'f' && c5 != 'F') {
                        if (c5 != 'n' && c5 != 'N') {
                            i3 = 0;
                            break;
                        }
                        str = "null";
                        str2 = "NULL";
                        i2 = 7;
                        if (i3 != 0) {
                            return i3;
                        }
                        i4 = this.d;
                        i5 = this.e;
                        z = true;
                        i6 = 0;
                        z2 = false;
                        long j = 0;
                        c2 = 0;
                        while (true) {
                            if (i4 + i6 != i5) {
                                c3 = cArr[i4 + i6];
                                if (c3 == '+') {
                                    if (c2 != 5) {
                                    }
                                    c2 = 6;
                                    z2 = z2;
                                } else {
                                    if (c3 == 'E' && c3 != 'e') {
                                        if (c3 != '-') {
                                            if (c3 == '.') {
                                                z2 = z2;
                                                if (c2 == 2) {
                                                    c2 = 3;
                                                    z2 = z2;
                                                }
                                            } else if (c3 < '0' || c3 > '9') {
                                                if (!G(c3)) {
                                                    c4 = 2;
                                                    if (c2 != 2) {
                                                        if (c2 != c4 || c2 == 4 || c2 == 7) {
                                                            this.j = i6;
                                                            i7 = 16;
                                                            this.h = 16;
                                                        }
                                                    } else if (z || ((j == Long.MIN_VALUE && !z2) || (j == 0 && z2 != 0))) {
                                                        c4 = 2;
                                                        if (c2 != c4) {
                                                        }
                                                        this.j = i6;
                                                        i7 = 16;
                                                        this.h = 16;
                                                    } else {
                                                        if (z2 == 0) {
                                                            j = -j;
                                                        }
                                                        this.i = j;
                                                        this.d += i6;
                                                        i7 = 15;
                                                        this.h = 15;
                                                    }
                                                }
                                            } else if (c2 == z3 || c2 == 0) {
                                                j = -(c3 - '0');
                                                z2 = z2;
                                                c2 = 2;
                                            } else {
                                                if (c2 != 2) {
                                                    z2 = z2;
                                                    if (c2 == 3) {
                                                        z2 = z2;
                                                        c2 = 4;
                                                    } else if (c2 == 5 || c2 == 6) {
                                                        z2 = z2;
                                                        c2 = 7;
                                                    }
                                                } else if (j != 0) {
                                                    z2 = z2;
                                                    long j2 = (10 * j) - ((long) (c3 - '0'));
                                                    z &= j > -922337203685477580L || (j == -922337203685477580L && j2 < j);
                                                    j = j2;
                                                }
                                                z2 = z2;
                                            }
                                        } else if (c2 == 0) {
                                            z2 = true;
                                            c2 = 1;
                                        } else {
                                            if (c2 != 5) {
                                            }
                                            c2 = 6;
                                            z2 = z2;
                                        }
                                        if (i7 != 0) {
                                            return i7;
                                        }
                                        if (!G(cArr[this.d])) {
                                            Z("Expected value");
                                            throw null;
                                        }
                                        z();
                                        this.h = 10;
                                        return 10;
                                    }
                                    z2 = z2;
                                    if (c2 != 2 || c2 == 4) {
                                        c2 = 5;
                                        z2 = z2;
                                    }
                                }
                                i6++;
                                z3 = true;
                            } else if (i6 != cArr.length) {
                                if (!D(i6 + 1)) {
                                    i4 = this.d;
                                    i5 = this.e;
                                    c3 = cArr[i4 + i6];
                                    if (c3 == '+') {
                                        if (c3 == 'E') {
                                        }
                                        z2 = z2;
                                        if (c2 != 2) {
                                        }
                                        c2 = 5;
                                        z2 = z2;
                                    } else {
                                        if (c2 != 5) {
                                        }
                                        c2 = 6;
                                        z2 = z2;
                                    }
                                    i6++;
                                    z3 = true;
                                }
                                c4 = 2;
                                if (c2 != 2) {
                                    if (c2 != c4) {
                                    }
                                    this.j = i6;
                                    i7 = 16;
                                    this.h = 16;
                                } else {
                                    if (z) {
                                    }
                                    c4 = 2;
                                    if (c2 != c4) {
                                    }
                                    this.j = i6;
                                    i7 = 16;
                                    this.h = 16;
                                }
                                if (i7 != 0) {
                                    return i7;
                                }
                                if (!G(cArr[this.d])) {
                                    Z("Expected value");
                                    throw null;
                                }
                                z();
                                this.h = 10;
                                return 10;
                            }
                            i7 = 0;
                            if (i7 != 0) {
                                return i7;
                            }
                            if (!G(cArr[this.d])) {
                                Z("Expected value");
                                throw null;
                            }
                            z();
                            this.h = 10;
                            return 10;
                        }
                    }
                    str = "false";
                    str2 = "FALSE";
                    i2 = 6;
                }
                int length = str.length();
                int i14 = 1;
                while (true) {
                    int i15 = this.d;
                    int i16 = this.e;
                    if (i14 >= length) {
                        if ((i15 + length >= i16 && !D(length + 1)) || !G(cArr[this.d + length])) {
                            this.d += length;
                            this.h = i2;
                            i3 = i2;
                            break;
                        }
                        break;
                    }
                    if ((i15 + i14 < i16 || D(i14 + 1)) && ((c = cArr[this.d + i14]) == str.charAt(i14) || c == str2.charAt(i14))) {
                        i14++;
                    }
                    i3 = 0;
                    break;
                }
                if (i3 != 0) {
                    return i3;
                }
                i4 = this.d;
                i5 = this.e;
                z = true;
                i6 = 0;
                z2 = false;
                long j3 = 0;
                c2 = 0;
                while (true) {
                    if (i4 + i6 != i5) {
                        c3 = cArr[i4 + i6];
                        if (c3 == '+') {
                            if (c3 == 'E') {
                            }
                            z2 = z2;
                            if (c2 != 2) {
                            }
                            c2 = 5;
                            z2 = z2;
                        } else {
                            if (c2 != 5) {
                            }
                            c2 = 6;
                            z2 = z2;
                        }
                        i6++;
                        z3 = true;
                    } else if (i6 != cArr.length) {
                        if (!D(i6 + 1)) {
                            i4 = this.d;
                            i5 = this.e;
                            c3 = cArr[i4 + i6];
                            if (c3 == '+') {
                                if (c3 == 'E') {
                                }
                                z2 = z2;
                                if (c2 != 2) {
                                }
                                c2 = 5;
                                z2 = z2;
                            } else {
                                if (c2 != 5) {
                                }
                                c2 = 6;
                                z2 = z2;
                            }
                            i6++;
                            z3 = true;
                        }
                        c4 = 2;
                        if (c2 != 2) {
                            if (c2 != c4) {
                            }
                            this.j = i6;
                            i7 = 16;
                            this.h = 16;
                        } else {
                            if (z) {
                            }
                            c4 = 2;
                            if (c2 != c4) {
                            }
                            this.j = i6;
                            i7 = 16;
                            this.h = 16;
                        }
                        if (i7 != 0) {
                            return i7;
                        }
                        if (!G(cArr[this.d])) {
                            Z("Expected value");
                            throw null;
                        }
                        z();
                        this.h = 10;
                        return 10;
                    }
                    i7 = 0;
                    if (i7 != 0) {
                        return i7;
                    }
                    if (!G(cArr[this.d])) {
                        Z("Expected value");
                        throw null;
                    }
                    z();
                    this.h = 10;
                    return 10;
                }
            }
            i = 1;
            if (i9 == 1) {
                this.h = 4;
                return 4;
            }
        }
        if (i9 != i && i9 != 2) {
            Z("Unexpected value");
            throw null;
        }
        z();
        this.d -= i;
        this.h = 7;
        return 7;
    }

    public final void B() {
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        if (iA != 4) {
            k3.n("Expected END_ARRAY but was ", a9.n(S()), H());
            return;
        }
        int i = this.m;
        this.m = i - 1;
        int[] iArr = this.o;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.h = 0;
    }

    public final void C() {
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        if (iA != 2) {
            k3.n("Expected END_OBJECT but was ", a9.n(S()), H());
            return;
        }
        int i = this.m;
        int i2 = i - 1;
        this.m = i2;
        this.n[i2] = null;
        int[] iArr = this.o;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.h = 0;
    }

    public final boolean D(int i) throws IOException {
        int i2;
        int i3;
        char[] cArr = this.c;
        int i4 = this.g;
        int i5 = this.d;
        this.g = i4 - i5;
        int i6 = this.e;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.e = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.e = 0;
        }
        this.d = 0;
        do {
            StringReader stringReader = this.a;
            int i8 = this.e;
            int i9 = stringReader.read(cArr, i8, cArr.length - i8);
            if (i9 == -1) {
                return false;
            }
            i2 = this.e + i9;
            this.e = i2;
            if (this.f == 0 && (i3 = this.g) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.d++;
                this.g = i3 + 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    public final String E(boolean z) {
        StringBuilder sb = new StringBuilder("$");
        int i = 0;
        while (true) {
            int i2 = this.m;
            if (i >= i2) {
                return sb.toString();
            }
            int i3 = this.l[i];
            if (i3 == 1 || i3 == 2) {
                int i4 = this.o[i];
                if (z && i4 > 0 && i == i2 - 1) {
                    i4--;
                }
                sb.append('[');
                sb.append(i4);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String str = this.n[i];
                if (str != null) {
                    sb.append(str);
                }
            }
            i++;
        }
    }

    public final boolean F() throws IOException {
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        return (iA == 2 || iA == 4 || iA == 17) ? false : true;
    }

    public final boolean G(char c) throws s9 {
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
        z();
        return false;
    }

    public final String H() {
        return " at line " + (this.f + 1) + " column " + ((this.d - this.g) + 1) + " path " + E(false);
    }

    public final boolean I() {
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        if (iA == 5) {
            this.h = 0;
            int[] iArr = this.o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iA != 6) {
            k3.n("Expected a boolean but was ", a9.n(S()), H());
            return false;
        }
        this.h = 0;
        int[] iArr2 = this.o;
        int i2 = this.m - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return false;
    }

    public final double J() throws IOException {
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        if (iA == 15) {
            this.h = 0;
            int[] iArr = this.o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return this.i;
        }
        if (iA == 16) {
            this.k = new String(this.c, this.d, this.j);
            this.d += this.j;
        } else if (iA == 8 || iA == 9) {
            this.k = P(iA == 8 ? '\'' : '\"');
        } else if (iA == 10) {
            this.k = R();
        } else if (iA != 11) {
            k3.n("Expected a double but was ", a9.n(S()), H());
            return 0.0d;
        }
        this.h = 11;
        double d = Double.parseDouble(this.k);
        if (!this.b && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new s9("JSON forbids NaN and infinities: " + d + H());
        }
        this.k = null;
        this.h = 0;
        int[] iArr2 = this.o;
        int i2 = this.m - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return d;
    }

    public final int K() {
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        if (iA == 15) {
            long j = this.i;
            int i = (int) j;
            if (j == i) {
                this.h = 0;
                int[] iArr = this.o;
                int i2 = this.m - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new NumberFormatException("Expected an int but was " + this.i + H());
        }
        if (iA == 16) {
            this.k = new String(this.c, this.d, this.j);
            this.d += this.j;
        } else {
            if (iA != 8 && iA != 9 && iA != 10) {
                k3.n("Expected an int but was ", a9.n(S()), H());
                return 0;
            }
            if (iA == 10) {
                this.k = R();
            } else {
                this.k = P(iA == 8 ? '\'' : '\"');
            }
            try {
                int i3 = Integer.parseInt(this.k);
                this.h = 0;
                int[] iArr2 = this.o;
                int i4 = this.m - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        }
        this.h = 11;
        double d = Double.parseDouble(this.k);
        int i5 = (int) d;
        if (i5 == d) {
            this.k = null;
            this.h = 0;
            int[] iArr3 = this.o;
            int i6 = this.m - 1;
            iArr3[i6] = iArr3[i6] + 1;
            return i5;
        }
        throw new NumberFormatException("Expected an int but was " + this.k + H());
    }

    public final long L() throws IOException {
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        if (iA == 15) {
            this.h = 0;
            int[] iArr = this.o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return this.i;
        }
        if (iA == 16) {
            this.k = new String(this.c, this.d, this.j);
            this.d += this.j;
        } else {
            if (iA != 8 && iA != 9 && iA != 10) {
                k3.n("Expected a long but was ", a9.n(S()), H());
                return 0L;
            }
            if (iA == 10) {
                this.k = R();
            } else {
                this.k = P(iA == 8 ? '\'' : '\"');
            }
            try {
                long j = Long.parseLong(this.k);
                this.h = 0;
                int[] iArr2 = this.o;
                int i2 = this.m - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        }
        this.h = 11;
        double d = Double.parseDouble(this.k);
        long j2 = (long) d;
        if (j2 == d) {
            this.k = null;
            this.h = 0;
            int[] iArr3 = this.o;
            int i3 = this.m - 1;
            iArr3[i3] = iArr3[i3] + 1;
            return j2;
        }
        throw new NumberFormatException("Expected a long but was " + this.k + H());
    }

    public final String M() {
        String strP;
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        if (iA == 14) {
            strP = R();
        } else if (iA == 12) {
            strP = P('\'');
        } else {
            if (iA != 13) {
                k3.n("Expected a name but was ", a9.n(S()), H());
                return null;
            }
            strP = P('\"');
        }
        this.h = 0;
        this.n[this.m - 1] = strP;
        return strP;
    }

    public final int N(boolean z) throws IOException {
        char[] cArr = this.c;
        int i = this.d;
        int i2 = this.e;
        while (true) {
            if (i == i2) {
                this.d = i;
                if (!D(1)) {
                    if (z) {
                        throw new EOFException("End of input".concat(H()));
                    }
                    return -1;
                }
                i = this.d;
                i2 = this.e;
            }
            int i3 = i + 1;
            char c = cArr[i];
            if (c == '\n') {
                this.f++;
                this.g = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.d = i3;
                    if (i3 == i2) {
                        this.d = i;
                        boolean zD = D(2);
                        this.d++;
                        if (!zD) {
                        }
                        return c;
                    }
                    z();
                    int i4 = this.d;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.d = i4 + 1;
                        while (true) {
                            if (this.d + 2 > this.e && !D(2)) {
                                Z("Unterminated comment");
                                throw null;
                            }
                            int i5 = this.d;
                            if (cArr[i5] != '\n') {
                                int i6 = 0;
                                while (true) {
                                    int i7 = this.d;
                                    if (i6 >= 2) {
                                        i = i7 + 2;
                                        i2 = this.e;
                                        break;
                                    }
                                    if (cArr[i7 + i6] != "*/".charAt(i6)) {
                                        break;
                                    }
                                    i6++;
                                }
                            } else {
                                this.f++;
                                this.g = i5 + 1;
                            }
                            this.d++;
                        }
                    } else {
                        if (c2 != '/') {
                            return c;
                        }
                        this.d = i4 + 1;
                        W();
                        i = this.d;
                        i2 = this.e;
                    }
                } else {
                    if (c != '#') {
                        this.d = i3;
                        return c;
                    }
                    this.d = i3;
                    z();
                    W();
                    i = this.d;
                    i2 = this.e;
                }
            }
            i = i3;
        }
    }

    public final void O() {
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        if (iA != 7) {
            k3.n("Expected null but was ", a9.n(S()), H());
            return;
        }
        this.h = 0;
        int[] iArr = this.o;
        int i = this.m - 1;
        iArr[i] = iArr[i] + 1;
    }

    public final String P(char c) throws s9 {
        int i;
        char[] cArr = this.c;
        StringBuilder sb = null;
        do {
            int i2 = this.d;
            int i3 = this.e;
            while (true) {
                int i4 = i3;
                i = i2;
                while (true) {
                    if (i2 < i4) {
                        int i5 = i2 + 1;
                        char c2 = cArr[i2];
                        if (c2 == c) {
                            this.d = i5;
                            int i6 = (i5 - i) - 1;
                            if (sb == null) {
                                return new String(cArr, i, i6);
                            }
                            sb.append(cArr, i, i6);
                            return sb.toString();
                        }
                        if (c2 == '\\') {
                            this.d = i5;
                            int i7 = i5 - i;
                            int i8 = i7 - 1;
                            if (sb == null) {
                                sb = new StringBuilder(Math.max(i7 * 2, 16));
                            }
                            sb.append(cArr, i, i8);
                            sb.append(U());
                            i2 = this.d;
                            i3 = this.e;
                        } else {
                            if (c2 == '\n') {
                                this.f++;
                                this.g = i5;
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
            this.d = i2;
        } while (D(1));
        Z("Unterminated string");
        throw null;
    }

    public final String Q() {
        String str;
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        if (iA == 10) {
            str = R();
        } else if (iA == 8) {
            str = P('\'');
        } else if (iA == 9) {
            str = P('\"');
        } else if (iA == 11) {
            str = this.k;
            this.k = null;
        } else if (iA == 15) {
            str = Long.toString(this.i);
        } else {
            if (iA != 16) {
                k3.n("Expected a string but was ", a9.n(S()), H());
                return null;
            }
            str = new String(this.c, this.d, this.j);
            this.d += this.j;
        }
        this.h = 0;
        int[] iArr = this.o;
        int i = this.m - 1;
        iArr[i] = iArr[i] + 1;
        return str;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    public final String R() throws s9 {
        String string;
        char[] cArr = this.c;
        StringBuilder sb = null;
        int i = 0;
        while (true) {
            int i2 = 0;
            while (true) {
                int i3 = this.d;
                if (i3 + i2 < this.e) {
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
                        z();
                    }
                    i = i2;
                } else if (i2 >= cArr.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i2, 16));
                    }
                    sb.append(cArr, this.d, i2);
                    this.d += i2;
                    if (!D(1)) {
                    }
                } else if (!D(i2 + 1)) {
                    i = i2;
                }
                if (sb == null) {
                    string = new String(cArr, this.d, i);
                } else {
                    sb.append(cArr, this.d, i);
                    string = sb.toString();
                }
                this.d += i;
                return string;
            }
        }
    }

    public final int S() {
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        switch (iA) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case ErrorCode.APP_CALL_LIMITED /* 13 */:
            case ErrorCode.INVALID_APP_KEY /* 14 */:
                return 5;
            case ErrorCode.MISSING_APP_KEY /* 15 */:
            case 16:
                return 7;
            case ErrorCode.MISSING_SIGNATURE /* 17 */:
                return 10;
            default:
                throw new AssertionError();
        }
    }

    public final void T(int i) {
        int i2 = this.m;
        int[] iArr = this.l;
        if (i2 == iArr.length) {
            int i3 = i2 * 2;
            this.l = Arrays.copyOf(iArr, i3);
            this.o = Arrays.copyOf(this.o, i3);
            this.n = (String[]) Arrays.copyOf(this.n, i3);
        }
        int[] iArr2 = this.l;
        int i4 = this.m;
        this.m = i4 + 1;
        iArr2[i4] = i;
    }

    public final char U() throws s9 {
        int i;
        char[] cArr = this.c;
        if (this.d == this.e && !D(1)) {
            Z("Unterminated escape sequence");
            throw null;
        }
        int i2 = this.d;
        int i3 = i2 + 1;
        this.d = i3;
        char c = cArr[i2];
        if (c == '\n') {
            this.f++;
            this.g = i3;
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
            Z("Invalid escape sequence");
            throw null;
        }
        if (i2 + 5 > this.e && !D(4)) {
            Z("Unterminated escape sequence");
            throw null;
        }
        int i4 = this.d;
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
                    throw new NumberFormatException("\\u".concat(new String(cArr, this.d, 4)));
                }
                i = c3 - '7';
            }
            c2 = (char) (i + c4);
            i4++;
        }
        this.d += 4;
        return c2;
    }

    public final void V(char c) throws s9 {
        char[] cArr = this.c;
        do {
            int i = this.d;
            int i2 = this.e;
            while (i < i2) {
                int i3 = i + 1;
                char c2 = cArr[i];
                if (c2 == c) {
                    this.d = i3;
                    return;
                }
                if (c2 == '\\') {
                    this.d = i3;
                    U();
                    i = this.d;
                    i2 = this.e;
                } else {
                    if (c2 == '\n') {
                        this.f++;
                        this.g = i3;
                    }
                    i = i3;
                }
            }
            this.d = i;
        } while (D(1));
        Z("Unterminated string");
        throw null;
    }

    public final void W() {
        char c;
        do {
            if (this.d >= this.e && !D(1)) {
                return;
            }
            char[] cArr = this.c;
            int i = this.d;
            int i2 = i + 1;
            this.d = i2;
            c = cArr[i];
            if (c == '\n') {
                this.f++;
                this.g = i2;
                return;
            }
        } while (c != '\r');
    }

    public final void X() throws s9 {
        do {
            int i = 0;
            while (true) {
                int i2 = this.d;
                if (i2 + i < this.e) {
                    char c = this.c[i2 + i];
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
                        z();
                    }
                    this.d += i;
                    return;
                }
                this.d = i2 + i;
            }
        } while (D(1));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void Y() throws IOException {
        int i = 0;
        do {
            int iA = this.h;
            if (iA == 0) {
                iA = A();
            }
            switch (iA) {
                case 1:
                    T(3);
                    i++;
                    this.h = 0;
                    break;
                case 2:
                    if (i == 0) {
                        this.n[this.m - 1] = null;
                    }
                    this.m--;
                    i--;
                    this.h = 0;
                    break;
                case 3:
                    T(1);
                    i++;
                    this.h = 0;
                    break;
                case 4:
                    this.m--;
                    i--;
                    this.h = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case ErrorCode.MISSING_APP_KEY /* 15 */:
                default:
                    this.h = 0;
                    break;
                case 8:
                    V('\'');
                    this.h = 0;
                    break;
                case 9:
                    V('\"');
                    this.h = 0;
                    break;
                case 10:
                    X();
                    this.h = 0;
                    break;
                case 12:
                    V('\'');
                    if (i == 0) {
                        this.n[this.m - 1] = "<skipped>";
                    }
                    this.h = 0;
                    break;
                case ErrorCode.APP_CALL_LIMITED /* 13 */:
                    V('\"');
                    if (i == 0) {
                        this.n[this.m - 1] = "<skipped>";
                    }
                    this.h = 0;
                    break;
                case ErrorCode.INVALID_APP_KEY /* 14 */:
                    X();
                    if (i == 0) {
                        this.n[this.m - 1] = "<skipped>";
                    }
                    this.h = 0;
                    break;
                case 16:
                    this.d += this.j;
                    this.h = 0;
                    break;
                case ErrorCode.MISSING_SIGNATURE /* 17 */:
                    break;
            }
            return;
        } while (i > 0);
        int[] iArr = this.o;
        int i2 = this.m - 1;
        iArr[i2] = iArr[i2] + 1;
    }

    public final void Z(String str) throws s9 {
        throw new s9(str.concat(H()));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.h = 0;
        this.l[0] = 8;
        this.m = 1;
        this.a.close();
    }

    public final String toString() {
        return v8.class.getSimpleName().concat(H());
    }

    public final void x() {
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        if (iA != 3) {
            k3.n("Expected BEGIN_ARRAY but was ", a9.n(S()), H());
            return;
        }
        T(1);
        this.o[this.m - 1] = 0;
        this.h = 0;
    }

    public final void y() {
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        if (iA != 1) {
            k3.n("Expected BEGIN_OBJECT but was ", a9.n(S()), H());
        } else {
            T(3);
            this.h = 0;
        }
    }

    public final void z() throws s9 {
        if (this.b) {
            return;
        }
        Z("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }
}
