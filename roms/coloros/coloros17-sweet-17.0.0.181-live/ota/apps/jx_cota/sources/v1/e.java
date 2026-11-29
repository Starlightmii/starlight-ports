package v1;

import java.io.Closeable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import okio.internal.Buffer;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.CharUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements d, Closeable {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final ThreadLocal f9749o = new ThreadLocal();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f9750p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9753c;
    public char d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public char[] f9755f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9756g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9757h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9758i;
    public Calendar j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TimeZone f9759k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Locale f9760l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9761m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f9762n;

    static {
        ("\"" + s1.a.f8770c + "\":\"").toCharArray();
        f9750p = new int[103];
        for (int i7 = 48; i7 <= 57; i7++) {
            f9750p[i7] = i7 - 48;
        }
        for (int i10 = 97; i10 <= 102; i10++) {
            f9750p[i10] = i10 - 87;
        }
        for (int i11 = 65; i11 <= 70; i11++) {
            f9750p[i11] = i11 - 55;
        }
    }

    public static boolean L(char c5) {
        if (c5 <= ' ') {
            return c5 == ' ' || c5 == '\n' || c5 == '\r' || c5 == '\t' || c5 == '\f' || c5 == '\b';
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0102  */
    public static String W(int i7, char[] cArr) {
        char c5;
        int i10;
        char c10 = 5;
        char[] cArr2 = new char[i7];
        int i11 = 0;
        int i12 = 0;
        while (i11 < i7) {
            char c11 = cArr[i11];
            if (c11 != '\\') {
                cArr2[i12] = c11;
                c5 = c10;
                i12++;
            } else {
                int i13 = i11 + 1;
                char c12 = cArr[i13];
                if (c12 == '\"') {
                    c5 = c10;
                    i10 = i12 + 1;
                    cArr2[i12] = '\"';
                } else if (c12 == '\'') {
                    c5 = c10;
                    i10 = i12 + 1;
                    cArr2[i12] = '\'';
                } else if (c12 == 'F') {
                    c5 = c10;
                    i10 = i12 + 1;
                    cArr2[i12] = '\f';
                } else if (c12 == '\\') {
                    c5 = c10;
                    i10 = i12 + 1;
                    cArr2[i12] = IOUtils.DIR_SEPARATOR_WINDOWS;
                } else if (c12 == 'b') {
                    c5 = c10;
                    i10 = i12 + 1;
                    cArr2[i12] = '\b';
                } else if (c12 == 'f') {
                    c5 = c10;
                    i10 = i12 + 1;
                    cArr2[i12] = '\f';
                } else if (c12 == 'n') {
                    c5 = c10;
                    i10 = i12 + 1;
                    cArr2[i12] = '\n';
                } else if (c12 == 'r') {
                    c5 = c10;
                    i10 = i12 + 1;
                    cArr2[i12] = CharUtils.CR;
                } else if (c12 != 'x') {
                    switch (c12) {
                        case '/':
                            c5 = c10;
                            i10 = i12 + 1;
                            cArr2[i12] = IOUtils.DIR_SEPARATOR_UNIX;
                            break;
                        case '0':
                            c5 = c10;
                            i10 = i12 + 1;
                            cArr2[i12] = 0;
                            break;
                        case '1':
                            c5 = c10;
                            i10 = i12 + 1;
                            cArr2[i12] = 1;
                            break;
                        case '2':
                            c5 = c10;
                            i10 = i12 + 1;
                            cArr2[i12] = 2;
                            break;
                        case '3':
                            c5 = c10;
                            i10 = i12 + 1;
                            cArr2[i12] = 3;
                            break;
                        case '4':
                            c5 = c10;
                            i10 = i12 + 1;
                            cArr2[i12] = 4;
                            break;
                        case '5':
                            c5 = c10;
                            i10 = i12 + 1;
                            cArr2[i12] = c5;
                            break;
                        case '6':
                            c5 = c10;
                            i10 = i12 + 1;
                            cArr2[i12] = 6;
                            break;
                        case '7':
                            c5 = c10;
                            i10 = i12 + 1;
                            cArr2[i12] = 7;
                            break;
                        default:
                            switch (c12) {
                                case 't':
                                    c5 = c10;
                                    i10 = i12 + 1;
                                    cArr2[i12] = '\t';
                                    break;
                                case 'u':
                                    char c13 = cArr[i11 + 2];
                                    char c14 = cArr[i11 + 3];
                                    char c15 = cArr[i11 + 4];
                                    i11 += c10;
                                    c5 = c10;
                                    cArr2[i12] = (char) Integer.parseInt(new String(new char[]{c13, c14, c15, cArr[i11]}), 16);
                                    i12++;
                                    break;
                                case 'v':
                                    cArr2[i12] = 11;
                                    c5 = c10;
                                    i12++;
                                    i11 = i13;
                                    break;
                                default:
                                    throw new s1.d("unclosed.str.lit");
                            }
                            break;
                    }
                } else {
                    c5 = c10;
                    char c16 = cArr[i11 + 2];
                    int[] iArr = f9750p;
                    i11 += 3;
                    cArr2[i12] = (char) ((iArr[c16] * 16) + iArr[cArr[i11]]);
                    i12++;
                }
                i12 = i10;
                i11 = i13;
            }
            i11++;
            c10 = c5;
        }
        return new String(cArr2, 0, i12);
    }

    public final float D() {
        char cCharAt;
        String strT = T();
        float f2 = Float.parseFloat(strT);
        if ((f2 == 0.0f || f2 == Float.POSITIVE_INFINITY) && (cCharAt = strT.charAt(0)) > '0' && cCharAt <= '9') {
            throw new s1.d("float overflow : ".concat(strT));
        }
        return f2;
    }

    public final char E() {
        return this.d;
    }

    public abstract String F();

    public final int G() {
        int i7;
        boolean z10;
        int i10 = 0;
        if (this.f9757h == -1) {
            this.f9757h = 0;
        }
        int i11 = this.f9757h;
        int i12 = this.f9756g + i11;
        if (j(i11) == '-') {
            i11++;
            i7 = Integer.MIN_VALUE;
            z10 = true;
        } else {
            i7 = -2147483647;
            z10 = false;
        }
        if (i11 < i12) {
            i10 = -(j(i11) - '0');
            i11++;
        }
        while (i11 < i12) {
            int i13 = i11 + 1;
            char cJ = j(i11);
            if (cJ == 'L' || cJ == 'S' || cJ == 'B') {
                i11 = i13;
                break;
            }
            int i14 = cJ - '0';
            if (i10 < -214748364) {
                throw new NumberFormatException(T());
            }
            int i15 = i10 * 10;
            if (i15 < i7 + i14) {
                throw new NumberFormatException(T());
            }
            i10 = i15 - i14;
            i11 = i13;
        }
        if (!z10) {
            return -i10;
        }
        if (i11 > this.f9757h + 1) {
            return i10;
        }
        throw new NumberFormatException(T());
    }

    public final Number H() {
        char c5;
        long j;
        long j3;
        boolean z10 = false;
        if (this.f9757h == -1) {
            this.f9757h = 0;
        }
        int i7 = this.f9757h;
        int i10 = this.f9756g + i7;
        char cJ = j(i10 - 1);
        if (cJ == 'B') {
            i10--;
            c5 = 'B';
        } else if (cJ == 'L') {
            i10--;
            c5 = 'L';
        } else if (cJ != 'S') {
            c5 = ' ';
        } else {
            i10--;
            c5 = 'S';
        }
        if (j(this.f9757h) == '-') {
            i7++;
            j = Long.MIN_VALUE;
            z10 = true;
        } else {
            j = -9223372036854775807L;
        }
        if (i7 < i10) {
            j3 = -(j(i7) - '0');
            i7++;
        } else {
            j3 = 0;
        }
        while (i7 < i10) {
            int i11 = i7 + 1;
            int iJ = j(i7) - '0';
            if (j3 < Buffer.OVERFLOW_ZONE) {
                return new BigInteger(T(), 10);
            }
            long j4 = j3 * 10;
            long j6 = iJ;
            if (j4 < j + j6) {
                return new BigInteger(T(), 10);
            }
            j3 = j4 - j6;
            i7 = i11;
        }
        if (!z10) {
            long j7 = -j3;
            if (j7 > 2147483647L || c5 == 'L') {
                return Long.valueOf(j7);
            }
            if (c5 == 'S') {
                return Short.valueOf((short) j7);
            }
            return c5 == 'B' ? Byte.valueOf((byte) j7) : Integer.valueOf((int) j7);
        }
        if (i7 <= this.f9757h + 1) {
            throw new s1.d("illegal number format : " + T());
        }
        if (j3 < -2147483648L || c5 == 'L') {
            return Long.valueOf(j3);
        }
        if (c5 == 'S') {
            return Short.valueOf((short) j3);
        }
        return c5 == 'B' ? Byte.valueOf((byte) j3) : Integer.valueOf((int) j3);
    }

    public abstract boolean I();

    public final boolean J(int i7) {
        return (this.f9753c & i7) != 0;
    }

    public final boolean K(c cVar) {
        return J(cVar.f9748a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    /* JADX WARN: Code duplicated, block: B:32:0x0075  */
    /* JADX WARN: Code duplicated, block: B:34:0x007a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x007b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0085  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x005c -> B:11:0x002e). Please report as a decompilation issue!!! */
    public final long M() {
        long j;
        long j3;
        int i7;
        char cJ;
        boolean z10 = false;
        if (this.f9757h == -1) {
            this.f9757h = 0;
        }
        int i10 = this.f9757h;
        int i11 = this.f9756g + i10;
        if (j(i10) == '-') {
            i10++;
            j = Long.MIN_VALUE;
            z10 = true;
        } else {
            j = -9223372036854775807L;
        }
        if (i10 >= i11) {
            j3 = 0;
            if (i10 < i11) {
                i7 = i10 + 1;
                cJ = j(i10);
                if (cJ != 'L' || cJ == 'S' || cJ == 'B') {
                    i10 = i7;
                } else {
                    int i12 = cJ - '0';
                    if (j3 < Buffer.OVERFLOW_ZONE) {
                        throw new NumberFormatException(T());
                    }
                    long j4 = j3 * 10;
                    long j6 = i12;
                    if (j4 < j + j6) {
                        throw new NumberFormatException(T());
                    }
                    j3 = j4 - j6;
                }
            }
            if (z10) {
                return -j3;
            }
            if (i10 > this.f9757h + 1) {
                return j3;
            }
            throw new NumberFormatException(T());
        }
        i7 = i10 + 1;
        j3 = -(j(i10) - '0');
        i10 = i7;
        if (i10 < i11) {
            i7 = i10 + 1;
            cJ = j(i10);
            if (cJ != 'L') {
            }
            i10 = i7;
        }
        if (z10) {
            return -j3;
        }
        if (i10 > this.f9757h + 1) {
            return j3;
        }
        throw new NumberFormatException(T());
    }

    public final boolean N(char[] cArr) {
        while (!b(cArr)) {
            if (!L(this.d)) {
                return false;
            }
            O();
        }
        int length = this.f9754e + cArr.length;
        this.f9754e = length;
        char cJ = j(length);
        this.d = cJ;
        if (cJ == '{') {
            O();
            this.f9751a = 12;
            return true;
        }
        if (cJ == '[') {
            O();
            this.f9751a = 14;
            return true;
        }
        if (cJ != 'S' || j(this.f9754e + 1) != 'e' || j(this.f9754e + 2) != 't' || j(this.f9754e + 3) != '[') {
            P();
            return true;
        }
        int i7 = this.f9754e + 3;
        this.f9754e = i7;
        this.d = j(i7);
        this.f9751a = 21;
        return true;
    }

    public abstract char O();

    /* JADX WARN: Code duplicated, block: B:249:0x03ae  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void P() {
        char c5;
        Object[] objArr;
        char cO;
        boolean z10 = true;
        this.f9756g = 0;
        while (true) {
            this.f9752b = this.f9754e;
            char c10 = this.d;
            if (c10 == '/') {
                q0();
            } else {
                if (c10 == '\"') {
                    m0();
                    return;
                }
                if (c10 == ',') {
                    O();
                    this.f9751a = 16;
                    return;
                }
                if (c10 >= '0' && c10 <= '9') {
                    l0();
                    return;
                }
                if (c10 != '-') {
                    char c11 = 2;
                    char c12 = 3;
                    char c13 = 'A';
                    char c14 = '\'';
                    char c15 = 26;
                    char c16 = '\f';
                    switch (c10) {
                        case '\b':
                        case '\t':
                        case '\n':
                        case '\f':
                        case '\r':
                        case ' ':
                            O();
                            break;
                        case '\'':
                            if (!J(c.AllowSingleQuotes.f9748a)) {
                                throw new s1.d("Feature.AllowSingleQuotes is false");
                            }
                            this.f9757h = this.f9754e;
                            this.f9758i = false;
                            while (true) {
                                char cO2 = O();
                                if (cO2 == c14) {
                                    this.f9751a = 4;
                                    O();
                                    return;
                                }
                                if (cO2 != c15) {
                                    if (cO2 == '\\') {
                                        if (!this.f9758i) {
                                            this.f9758i = z10;
                                            int i7 = this.f9756g;
                                            char[] cArr = this.f9755f;
                                            if (i7 > cArr.length) {
                                                char[] cArr2 = new char[i7 * 2];
                                                System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                                                this.f9755f = cArr2;
                                            }
                                            int i10 = this.f9757h + (z10 ? 1 : 0);
                                            ((g) this).f9763q.getChars(i10, this.f9756g + i10, this.f9755f, 0);
                                        }
                                        char cO3 = O();
                                        if (cO3 != '\"') {
                                            if (cO3 != c14) {
                                                if (cO3 != 'F') {
                                                    if (cO3 == '\\') {
                                                        V(IOUtils.DIR_SEPARATOR_WINDOWS);
                                                    } else if (cO3 == 'b') {
                                                        V('\b');
                                                    } else if (cO3 != 'f') {
                                                        if (cO3 == 'n') {
                                                            V('\n');
                                                        } else if (cO3 == 'r') {
                                                            Object[] objArr2 = z10 ? 1 : 0;
                                                            V(CharUtils.CR);
                                                        } else if (cO3 != 'x') {
                                                            switch (cO3) {
                                                                case '/':
                                                                    V(IOUtils.DIR_SEPARATOR_UNIX);
                                                                    break;
                                                                case '0':
                                                                    V((char) 0);
                                                                    break;
                                                                case '1':
                                                                    V(z10 ? (char) 1 : (char) 0);
                                                                    break;
                                                                case '2':
                                                                    V(c11);
                                                                    break;
                                                                case '3':
                                                                    V(c12);
                                                                    break;
                                                                case '4':
                                                                    V((char) 4);
                                                                    break;
                                                                case '5':
                                                                    V((char) 5);
                                                                    break;
                                                                case '6':
                                                                    V((char) 6);
                                                                    break;
                                                                case '7':
                                                                    V((char) 7);
                                                                    break;
                                                                default:
                                                                    switch (cO3) {
                                                                        case 't':
                                                                            V('\t');
                                                                            break;
                                                                        case 'u':
                                                                            char cO4 = O();
                                                                            char cO5 = O();
                                                                            char cO6 = O();
                                                                            char cO7 = O();
                                                                            char[] cArr3 = new char[4];
                                                                            cArr3[0] = cO4;
                                                                            cArr3[z10 ? 1 : 0] = cO5;
                                                                            cArr3[c11] = cO6;
                                                                            cArr3[c12] = cO7;
                                                                            V((char) Integer.parseInt(new String(cArr3), 16));
                                                                            break;
                                                                        case 'v':
                                                                            V((char) 11);
                                                                            break;
                                                                        default:
                                                                            this.d = cO3;
                                                                            throw new s1.d("unclosed single-quote string");
                                                                    }
                                                                    break;
                                                            }
                                                            c16 = '\f';
                                                        } else {
                                                            char c17 = c12;
                                                            char cO8 = O();
                                                            Object[] objArr3 = z10 ? 1 : 0;
                                                            char cO9 = O();
                                                            Object[] objArr4 = ((cO8 < '0' || cO8 > '9') && (cO8 < 'a' || cO8 > 'f') && (cO8 < c13 || cO8 > 'F')) ? null : objArr3 == true ? 1 : 0;
                                                            if ((cO9 >= '0' && cO9 <= '9') || (cO9 >= 'a' && cO9 <= 'f')) {
                                                                objArr = objArr3 == true ? 1 : 0;
                                                            } else if (cO9 < c13 || cO9 > 'F') {
                                                                objArr = null;
                                                            } else {
                                                                objArr = objArr3 == true ? 1 : 0;
                                                            }
                                                            if (objArr4 == null || objArr == null) {
                                                                throw new s1.d("invalid escape character \\x" + cO8 + cO9);
                                                            }
                                                            int[] iArr = f9750p;
                                                            V((char) ((iArr[cO8] * 16) + iArr[cO9]));
                                                            c12 = c17;
                                                            z10 = objArr3 == true ? 1 : 0;
                                                        }
                                                        c16 = '\f';
                                                    } else {
                                                        c5 = '\f';
                                                    }
                                                    z10 = z10 ? 1 : 0;
                                                    c16 = '\f';
                                                } else {
                                                    c5 = '\f';
                                                }
                                                V(c5);
                                                c12 = c12;
                                            } else {
                                                z10 = z10 ? 1 : 0;
                                                c5 = '\f';
                                                V(c14);
                                            }
                                            c16 = c5;
                                            z10 = z10;
                                        } else {
                                            Object[] objArr5 = z10 ? 1 : 0;
                                            V('\"');
                                            c16 = '\f';
                                            z10 = objArr5 == true ? 1 : 0;
                                            c14 = '\'';
                                        }
                                        c15 = 26;
                                        c11 = 2;
                                    } else {
                                        c16 = c16;
                                        char c18 = c12;
                                        c11 = c11;
                                        z10 = z10 ? 1 : 0;
                                        if (this.f9758i) {
                                            int i11 = this.f9756g;
                                            char[] cArr4 = this.f9755f;
                                            if (i11 == cArr4.length) {
                                                V(cO2);
                                            } else {
                                                this.f9756g = i11 + 1;
                                                cArr4[i11] = cO2;
                                            }
                                            c14 = '\'';
                                            c13 = 'A';
                                        } else {
                                            this.f9756g++;
                                            c14 = '\'';
                                        }
                                        c12 = c18;
                                    }
                                    c15 = 26;
                                } else {
                                    if (I()) {
                                        throw new s1.d("unclosed single-quote string");
                                    }
                                    V(c15);
                                }
                            }
                            break;
                        case '(':
                            O();
                            this.f9751a = 10;
                            return;
                        case ')':
                            O();
                            this.f9751a = 11;
                            return;
                        case '+':
                            O();
                            l0();
                            return;
                        case '.':
                            O();
                            this.f9751a = 25;
                            return;
                        case ':':
                            O();
                            this.f9751a = 17;
                            return;
                        case ';':
                            O();
                            this.f9751a = 24;
                            return;
                        case 'N':
                        case 'S':
                        case 'T':
                        case 'u':
                            j0();
                            return;
                        case '[':
                            O();
                            this.f9751a = 14;
                            return;
                        case ']':
                            O();
                            this.f9751a = 15;
                            return;
                        case 'f':
                            if (c10 != 'f') {
                                throw new s1.d("error parse false");
                            }
                            O();
                            if (this.d != 'a') {
                                throw new s1.d("error parse false");
                            }
                            O();
                            if (this.d != 'l') {
                                throw new s1.d("error parse false");
                            }
                            O();
                            if (this.d != 's') {
                                throw new s1.d("error parse false");
                            }
                            O();
                            if (this.d != 'e') {
                                throw new s1.d("error parse false");
                            }
                            O();
                            char c19 = this.d;
                            if (c19 != ' ' && c19 != ',' && c19 != '}' && c19 != ']' && c19 != '\n' && c19 != '\r' && c19 != '\t' && c19 != 26 && c19 != '\f' && c19 != '\b' && c19 != ':' && c19 != '/') {
                                throw new s1.d("scan false error");
                            }
                            this.f9751a = 7;
                            return;
                        case 'n':
                            k0(true);
                            return;
                        case 't':
                            if (c10 != 't') {
                                throw new s1.d("error parse true");
                            }
                            O();
                            if (this.d != 'r') {
                                throw new s1.d("error parse true");
                            }
                            O();
                            if (this.d != 'u') {
                                throw new s1.d("error parse true");
                            }
                            O();
                            if (this.d != 'e') {
                                throw new s1.d("error parse true");
                            }
                            O();
                            char c20 = this.d;
                            if (c20 != ' ' && c20 != ',' && c20 != '}' && c20 != ']' && c20 != '\n' && c20 != '\r' && c20 != '\t' && c20 != 26 && c20 != '\f' && c20 != '\b' && c20 != ':' && c20 != '/') {
                                throw new s1.d("scan true error");
                            }
                            this.f9751a = 6;
                            return;
                        case 'x':
                            if (c10 != 'x') {
                                throw new s1.d("illegal state. " + this.d);
                            }
                            O();
                            if (this.d != '\'') {
                                throw new s1.d("illegal state. " + this.d);
                            }
                            this.f9757h = this.f9754e;
                            O();
                            if (this.d == '\'') {
                                O();
                                this.f9751a = 26;
                                return;
                            }
                            while (true) {
                                cO = O();
                                if ((cO >= '0' && cO <= '9') || (cO >= 'A' && cO <= 'F')) {
                                    this.f9756g++;
                                }
                            }
                            if (cO != '\'') {
                                throw new s1.d("illegal state. " + cO);
                            }
                            this.f9756g++;
                            O();
                            this.f9751a = 26;
                            return;
                        case '{':
                            O();
                            this.f9751a = 12;
                            return;
                        case '}':
                            O();
                            this.f9751a = 13;
                            return;
                        default:
                            if (I()) {
                                if (this.f9751a == 20) {
                                    throw new s1.d("EOF error");
                                }
                                this.f9751a = 20;
                                this.f9752b = this.f9754e;
                                return;
                            }
                            char c21 = this.d;
                            if (c21 > 31 && c21 != 127) {
                                String.valueOf((int) c21);
                                this.f9751a = 1;
                                O();
                                return;
                            }
                            O();
                            break;
                            break;
                    }
                } else {
                    l0();
                    return;
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:120:0x007b A[SYNTHETIC] */
    public final void Q(int i7) {
        this.f9756g = 0;
        while (true) {
            if (i7 == 2) {
                char c5 = this.d;
                if (c5 >= '0' && c5 <= '9') {
                    this.f9752b = this.f9754e;
                    l0();
                    return;
                }
                if (c5 == '\"') {
                    this.f9752b = this.f9754e;
                    m0();
                    return;
                } else if (c5 == '[') {
                    this.f9751a = 14;
                    O();
                    return;
                } else if (c5 == '{') {
                    this.f9751a = 12;
                    O();
                    return;
                }
            } else if (i7 == 4) {
                char c10 = this.d;
                if (c10 == '\"') {
                    this.f9752b = this.f9754e;
                    m0();
                    return;
                }
                if (c10 >= '0' && c10 <= '9') {
                    this.f9752b = this.f9754e;
                    l0();
                    return;
                } else if (c10 == '[') {
                    this.f9751a = 14;
                    O();
                    return;
                } else if (c10 == '{') {
                    this.f9751a = 12;
                    O();
                    return;
                }
            } else if (i7 == 12) {
                char c11 = this.d;
                if (c11 == '{') {
                    this.f9751a = 12;
                    O();
                    return;
                } else if (c11 == '[') {
                    this.f9751a = 14;
                    O();
                    return;
                }
            } else {
                if (i7 == 18) {
                    while (L(this.d)) {
                        O();
                    }
                    char c12 = this.d;
                    if (c12 == '_' || c12 == '$' || Character.isLetter(c12)) {
                        j0();
                        return;
                    } else {
                        P();
                        return;
                    }
                }
                if (i7 != 20) {
                    switch (i7) {
                        case 14:
                            char c13 = this.d;
                            if (c13 == '[') {
                                this.f9751a = 14;
                                O();
                            } else if (c13 == '{') {
                                this.f9751a = 12;
                                O();
                            }
                            break;
                        case 15:
                            if (this.d == ']') {
                                this.f9751a = 15;
                                O();
                            }
                            if (this.d == 26) {
                                this.f9751a = 20;
                            }
                            break;
                        case 16:
                            char c14 = this.d;
                            if (c14 == ',') {
                                this.f9751a = 16;
                                O();
                            } else if (c14 == '}') {
                                this.f9751a = 13;
                                O();
                            } else if (c14 == ']') {
                                this.f9751a = 15;
                                O();
                            } else if (c14 == 26) {
                                this.f9751a = 20;
                            } else if (c14 == 'n') {
                                k0(false);
                            }
                            break;
                    }
                    return;
                }
                if (this.d == 26) {
                    this.f9751a = 20;
                    return;
                }
            }
            char c15 = this.d;
            if (c15 != ' ' && c15 != '\n' && c15 != '\r' && c15 != '\t' && c15 != '\f' && c15 != '\b') {
                P();
                return;
            }
            O();
        }
    }

    public final void R() {
        this.f9756g = 0;
        while (true) {
            char c5 = this.d;
            if (c5 == ':') {
                O();
                P();
                return;
            }
            if (c5 != ' ' && c5 != '\n' && c5 != '\r' && c5 != '\t' && c5 != '\f' && c5 != '\b') {
                throw new s1.d("not match : - " + this.d + ", info : " + F());
            }
            O();
        }
    }

    public final void S() {
        R();
    }

    public abstract String T();

    public final int U() {
        return this.f9752b;
    }

    public final void V(char c5) {
        int i7 = this.f9756g;
        char[] cArr = this.f9755f;
        if (i7 >= cArr.length) {
            int length = cArr.length * 2;
            if (length < i7) {
                length = i7 + 1;
            }
            char[] cArr2 = new char[length];
            System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
            this.f9755f = cArr2;
        }
        char[] cArr3 = this.f9755f;
        int i10 = this.f9756g;
        this.f9756g = i10 + 1;
        cArr3[i10] = c5;
    }

    public final BigInteger X(char[] cArr) {
        int i7;
        char cJ;
        long j;
        boolean z10;
        int length;
        int iA;
        BigInteger bigInteger;
        this.f9761m = 0;
        if (!b(cArr)) {
            this.f9761m = -2;
            return null;
        }
        int length2 = cArr.length;
        int i10 = length2 + 1;
        char cJ2 = j(this.f9754e + length2);
        boolean z11 = cJ2 == '\"';
        if (z11) {
            cJ2 = j(this.f9754e + i10);
            i10 = length2 + 2;
        }
        boolean z12 = cJ2 == '-';
        if (z12) {
            cJ2 = j(this.f9754e + i10);
            i10++;
        }
        char c5 = '0';
        if (cJ2 >= '0') {
            char c10 = '9';
            if (cJ2 <= '9') {
                long j3 = cJ2 - '0';
                while (true) {
                    i7 = i10 + 1;
                    cJ = j(this.f9754e + i10);
                    if (cJ < c5 || cJ > c10) {
                        j = j3;
                        z10 = false;
                        break;
                    }
                    j = j3;
                    j3 = (10 * j3) + ((long) (cJ - '0'));
                    if (j3 < j) {
                        z10 = true;
                        break;
                    }
                    i10 = i7;
                    c10 = '9';
                    c5 = '0';
                }
                if (!z11) {
                    int i11 = this.f9754e;
                    length = cArr.length + i11;
                    iA = a0.c.A(i11, i7, length, 1);
                } else {
                    if (cJ != '\"') {
                        this.f9761m = -1;
                        return null;
                    }
                    int i12 = i10 + 2;
                    cJ = j(this.f9754e + i7);
                    int i13 = this.f9754e;
                    length = cArr.length + i13 + 1;
                    iA = a0.c.A(i13, i12, length, 2);
                    i7 = i12;
                }
                if (!z10 && (iA < 20 || (z12 && iA < 21))) {
                    long j4 = j;
                    if (z12) {
                        j4 = -j4;
                    }
                    bigInteger = BigInteger.valueOf(j4);
                } else {
                    if (iA > 65535) {
                        throw new s1.d("scanInteger overflow");
                    }
                    bigInteger = new BigInteger(t0(length, iA), 10);
                }
                if (cJ == ',') {
                    int i14 = this.f9754e + i7;
                    this.f9754e = i14;
                    this.d = j(i14);
                    this.f9761m = 3;
                    this.f9751a = 16;
                    return bigInteger;
                }
                if (cJ != '}') {
                    this.f9761m = -1;
                    return null;
                }
                int i15 = i7 + 1;
                char cJ3 = j(this.f9754e + i7);
                if (cJ3 == ',') {
                    this.f9751a = 16;
                    int i16 = this.f9754e + i15;
                    this.f9754e = i16;
                    this.d = j(i16);
                } else if (cJ3 == ']') {
                    this.f9751a = 15;
                    int i17 = this.f9754e + i15;
                    this.f9754e = i17;
                    this.d = j(i17);
                } else if (cJ3 == '}') {
                    this.f9751a = 13;
                    int i18 = this.f9754e + i15;
                    this.f9754e = i18;
                    this.d = j(i18);
                } else {
                    if (cJ3 != 26) {
                        this.f9761m = -1;
                        return null;
                    }
                    this.f9751a = 20;
                    this.f9754e += i7;
                    this.d = (char) 26;
                }
                this.f9761m = 4;
                return bigInteger;
            }
        }
        if (cJ2 != 'n' || j(this.f9754e + i10) != 'u' || j(this.f9754e + i10 + 1) != 'l' || j(this.f9754e + i10 + 2) != 'l') {
            this.f9761m = -1;
            return null;
        }
        this.f9761m = 5;
        int i19 = i10 + 4;
        char cJ4 = j(this.f9754e + i10 + 3);
        if (z11 && cJ4 == '\"') {
            cJ4 = j(this.f9754e + i19);
            i19 = i10 + 5;
        }
        while (cJ4 != ',') {
            if (cJ4 == '}') {
                int i20 = this.f9754e + i19;
                this.f9754e = i20;
                this.d = j(i20);
                this.f9761m = 5;
                this.f9751a = 13;
                return null;
            }
            if (!L(cJ4)) {
                this.f9761m = -1;
                return null;
            }
            cJ4 = j(this.f9754e + i19);
            i19++;
        }
        int i21 = this.f9754e + i19;
        this.f9754e = i21;
        this.d = j(i21);
        this.f9761m = 5;
        this.f9751a = 16;
        return null;
    }

    public abstract boolean Y(char[] cArr);

    public abstract Date Z(char[] cArr);

    public final BigDecimal a0(char[] cArr) {
        int i7;
        char cJ;
        int length;
        int i10;
        int iA;
        this.f9761m = 0;
        if (!b(cArr)) {
            this.f9761m = -2;
            return null;
        }
        int length2 = cArr.length;
        int i11 = length2 + 1;
        char cJ2 = j(this.f9754e + length2);
        boolean z10 = cJ2 == '\"';
        if (z10) {
            cJ2 = j(this.f9754e + i11);
            i11 = length2 + 2;
        }
        if (cJ2 == '-') {
            cJ2 = j(this.f9754e + i11);
            i11++;
        }
        if (cJ2 < '0' || cJ2 > '9') {
            if (cJ2 != 'n' || j(this.f9754e + i11) != 'u' || j(this.f9754e + i11 + 1) != 'l' || j(this.f9754e + i11 + 2) != 'l') {
                this.f9761m = -1;
                return null;
            }
            this.f9761m = 5;
            int i12 = i11 + 4;
            char cJ3 = j(this.f9754e + i11 + 3);
            if (z10 && cJ3 == '\"') {
                cJ3 = j(this.f9754e + i12);
                i12 = i11 + 5;
            }
            while (cJ3 != ',') {
                if (cJ3 == '}') {
                    int i13 = this.f9754e + i12;
                    this.f9754e = i13;
                    this.d = j(i13);
                    this.f9761m = 5;
                    this.f9751a = 13;
                    return null;
                }
                if (!L(cJ3)) {
                    this.f9761m = -1;
                    return null;
                }
                cJ3 = j(this.f9754e + i12);
                i12++;
            }
            int i14 = this.f9754e + i12;
            this.f9754e = i14;
            this.d = j(i14);
            this.f9761m = 5;
            this.f9751a = 16;
            return null;
        }
        while (true) {
            i7 = i11 + 1;
            cJ = j(this.f9754e + i11);
            if (cJ < '0' || cJ > '9') {
                break;
            }
            i11 = i7;
        }
        if (cJ == '.') {
            int i15 = i11 + 2;
            char cJ4 = j(this.f9754e + i7);
            if (cJ4 < '0' || cJ4 > '9') {
                this.f9761m = -1;
                return null;
            }
            while (true) {
                i7 = i15 + 1;
                cJ = j(this.f9754e + i15);
                if (cJ < '0' || cJ > '9') {
                    break;
                }
                i15 = i7;
            }
        }
        if (cJ == 'e' || cJ == 'E') {
            int i16 = i7 + 1;
            cJ = j(this.f9754e + i7);
            if (cJ == '+' || cJ == '-') {
                i7 += 2;
                cJ = j(this.f9754e + i16);
            } else {
                i7 = i16;
            }
            while (cJ >= '0' && cJ <= '9') {
                char cJ5 = j(this.f9754e + i7);
                i7++;
                cJ = cJ5;
            }
        }
        int i17 = i7;
        if (!z10) {
            int i18 = this.f9754e;
            length = cArr.length + i18;
            int iA2 = a0.c.A(i18, i17, length, 1);
            i10 = i17;
            iA = iA2;
        } else {
            if (cJ != '\"') {
                this.f9761m = -1;
                return null;
            }
            i10 = i17 + 1;
            cJ = j(this.f9754e + i17);
            int i19 = this.f9754e;
            length = cArr.length + i19 + 1;
            iA = a0.c.A(i19, i10, length, 2);
        }
        if (iA > 65535) {
            throw new s1.d("scan decimal overflow");
        }
        char[] cArrU0 = u0(length, iA);
        BigDecimal bigDecimal = new BigDecimal(cArrU0, 0, cArrU0.length, MathContext.UNLIMITED);
        if (cJ == ',') {
            int i20 = this.f9754e + i10;
            this.f9754e = i20;
            this.d = j(i20);
            this.f9761m = 3;
            this.f9751a = 16;
            return bigDecimal;
        }
        if (cJ != '}') {
            this.f9761m = -1;
            return null;
        }
        int i21 = i10 + 1;
        char cJ6 = j(this.f9754e + i10);
        if (cJ6 == ',') {
            this.f9751a = 16;
            int i22 = this.f9754e + i21;
            this.f9754e = i22;
            this.d = j(i22);
        } else if (cJ6 == ']') {
            this.f9751a = 15;
            int i23 = this.f9754e + i21;
            this.f9754e = i23;
            this.d = j(i23);
        } else if (cJ6 == '}') {
            this.f9751a = 13;
            int i24 = this.f9754e + i21;
            this.f9754e = i24;
            this.d = j(i24);
        } else {
            if (cJ6 != 26) {
                this.f9761m = -1;
                return null;
            }
            this.f9751a = 20;
            this.f9754e += i10;
            this.d = (char) 26;
        }
        this.f9761m = 4;
        return bigDecimal;
    }

    public abstract boolean b(char[] cArr);

    public final double b0(char[] cArr) {
        int i7;
        char cJ;
        int i10;
        long j;
        int i11;
        int length;
        int i12;
        int iA;
        double d;
        this.f9761m = 0;
        if (!b(cArr)) {
            this.f9761m = -2;
            return 0.0d;
        }
        int length2 = cArr.length;
        int i13 = length2 + 1;
        char cJ2 = j(this.f9754e + length2);
        boolean z10 = cJ2 == '\"';
        if (z10) {
            cJ2 = j(this.f9754e + i13);
            i13 = length2 + 2;
        }
        boolean z11 = cJ2 == '-';
        if (z11) {
            cJ2 = j(this.f9754e + i13);
            i13++;
        }
        if (cJ2 < '0' || cJ2 > '9') {
            if (cJ2 != 'n' || j(this.f9754e + i13) != 'u' || j(this.f9754e + i13 + 1) != 'l' || j(this.f9754e + i13 + 2) != 'l') {
                this.f9761m = -1;
                return 0.0d;
            }
            this.f9761m = 5;
            int i14 = i13 + 4;
            char cJ3 = j(this.f9754e + i13 + 3);
            if (z10 && cJ3 == '\"') {
                cJ3 = j(this.f9754e + i14);
                i14 = i13 + 5;
            }
            while (cJ3 != ',') {
                if (cJ3 == '}') {
                    int i15 = this.f9754e + i14;
                    this.f9754e = i15;
                    this.d = j(i15);
                    this.f9761m = 5;
                    this.f9751a = 13;
                    return 0.0d;
                }
                if (!L(cJ3)) {
                    this.f9761m = -1;
                    return 0.0d;
                }
                cJ3 = j(this.f9754e + i14);
                i14++;
            }
            int i16 = this.f9754e + i14;
            this.f9754e = i16;
            this.d = j(i16);
            this.f9761m = 5;
            this.f9751a = 16;
            return 0.0d;
        }
        boolean z12 = z11;
        long j3 = cJ2 - '0';
        while (true) {
            i7 = i13 + 1;
            cJ = j(this.f9754e + i13);
            if (cJ < '0' || cJ > '9') {
                break;
            }
            j3 = (j3 * 10) + ((long) (cJ - '0'));
            i13 = i7;
        }
        if (cJ == '.') {
            int i17 = i13 + 2;
            char cJ4 = j(this.f9754e + i7);
            if (cJ4 < '0' || cJ4 > '9') {
                this.f9761m = -1;
                return 0.0d;
            }
            i10 = 1;
            j3 = (j3 * 10) + ((long) (cJ4 - '0'));
            j = 10;
            while (true) {
                i7 = i17 + 1;
                cJ = j(this.f9754e + i17);
                if (cJ < '0' || cJ > '9') {
                    break;
                }
                j3 = (j3 * 10) + ((long) (cJ - '0'));
                j *= 10;
                i17 = i7;
            }
        } else {
            i10 = 1;
            j = 1;
        }
        int i18 = (cJ == 'e' || cJ == 'E') ? i10 : 0;
        if (i18 != 0) {
            int i19 = i7 + 1;
            cJ = j(this.f9754e + i7);
            i11 = i10;
            if (cJ == '+' || cJ == '-') {
                i7 += 2;
                cJ = j(this.f9754e + i19);
            } else {
                i7 = i19;
            }
            while (cJ >= '0' && cJ <= '9') {
                char cJ5 = j(this.f9754e + i7);
                i7++;
                cJ = cJ5;
            }
        } else {
            i11 = i10;
        }
        int i20 = i7;
        if (!z10) {
            int i21 = this.f9754e;
            length = cArr.length + i21;
            int iA2 = a0.c.A(i21, i20, length, i11);
            i12 = i20;
            iA = iA2;
        } else {
            if (cJ != '\"') {
                this.f9761m = -1;
                return 0.0d;
            }
            i12 = i20 + 1;
            cJ = j(this.f9754e + i20);
            int i22 = this.f9754e;
            length = cArr.length + i22 + 1;
            iA = a0.c.A(i22, i12, length, 2);
        }
        if (i18 != 0 || iA >= 17) {
            d = Double.parseDouble(t0(length, iA));
        } else {
            d = j3 / j;
            if (z12) {
                d = -d;
            }
        }
        if (cJ == ',') {
            int i23 = this.f9754e + i12;
            this.f9754e = i23;
            this.d = j(i23);
            this.f9761m = 3;
            this.f9751a = 16;
            return d;
        }
        if (cJ != '}') {
            this.f9761m = -1;
            return 0.0d;
        }
        int i24 = i12 + 1;
        char cJ6 = j(this.f9754e + i12);
        if (cJ6 == ',') {
            this.f9751a = 16;
            int i25 = this.f9754e + i24;
            this.f9754e = i25;
            this.d = j(i25);
        } else if (cJ6 == ']') {
            this.f9751a = 15;
            int i26 = this.f9754e + i24;
            this.f9754e = i26;
            this.d = j(i26);
        } else if (cJ6 == '}') {
            this.f9751a = 13;
            int i27 = this.f9754e + i24;
            this.f9754e = i27;
            this.d = j(i27);
        } else {
            if (cJ6 != 26) {
                this.f9761m = -1;
                return 0.0d;
            }
            this.f9751a = 20;
            this.f9754e += i12;
            this.d = (char) 26;
        }
        this.f9761m = 4;
        return d;
    }

    public final float c0(char[] cArr) {
        int i7;
        char cJ;
        boolean z10;
        long j;
        int i10;
        int length;
        int i11;
        int iA;
        float f2;
        this.f9761m = 0;
        if (!b(cArr)) {
            this.f9761m = -2;
            return 0.0f;
        }
        int length2 = cArr.length;
        int i12 = length2 + 1;
        char cJ2 = j(this.f9754e + length2);
        boolean z11 = cJ2 == '\"';
        if (z11) {
            cJ2 = j(this.f9754e + i12);
            i12 = length2 + 2;
        }
        boolean z12 = cJ2 == '-';
        if (z12) {
            cJ2 = j(this.f9754e + i12);
            i12++;
        }
        if (cJ2 < '0' || cJ2 > '9') {
            if (cJ2 != 'n' || j(this.f9754e + i12) != 'u' || j(this.f9754e + i12 + 1) != 'l' || j(this.f9754e + i12 + 2) != 'l') {
                this.f9761m = -1;
                return 0.0f;
            }
            this.f9761m = 5;
            int i13 = i12 + 4;
            char cJ3 = j(this.f9754e + i12 + 3);
            if (z11 && cJ3 == '\"') {
                cJ3 = j(this.f9754e + i13);
                i13 = i12 + 5;
            }
            while (cJ3 != ',') {
                if (cJ3 == '}') {
                    int i14 = this.f9754e + i13;
                    this.f9754e = i14;
                    this.d = j(i14);
                    this.f9761m = 5;
                    this.f9751a = 13;
                    return 0.0f;
                }
                if (!L(cJ3)) {
                    this.f9761m = -1;
                    return 0.0f;
                }
                cJ3 = j(this.f9754e + i13);
                i13++;
            }
            int i15 = this.f9754e + i13;
            this.f9754e = i15;
            this.d = j(i15);
            this.f9761m = 5;
            this.f9751a = 16;
            return 0.0f;
        }
        long j3 = cJ2 - '0';
        while (true) {
            i7 = i12 + 1;
            cJ = j(this.f9754e + i12);
            if (cJ < '0' || cJ > '9') {
                break;
            }
            j3 = (j3 * 10) + ((long) (cJ - '0'));
            i12 = i7;
        }
        if (cJ == '.') {
            int i16 = i12 + 2;
            char cJ4 = j(this.f9754e + i7);
            if (cJ4 < '0' || cJ4 > '9') {
                this.f9761m = -1;
                return 0.0f;
            }
            z10 = z12;
            j3 = (j3 * 10) + ((long) (cJ4 - '0'));
            j = 10;
            while (true) {
                i7 = i16 + 1;
                cJ = j(this.f9754e + i16);
                if (cJ < '0' || cJ > '9') {
                    break;
                }
                j3 = (j3 * 10) + ((long) (cJ - '0'));
                j *= 10;
                i16 = i7;
            }
        } else {
            z10 = z12;
            j = 1;
        }
        boolean z13 = cJ == 'e' || cJ == 'E';
        if (z13) {
            int i17 = i7 + 1;
            cJ = j(this.f9754e + i7);
            i10 = 1;
            if (cJ == '+' || cJ == '-') {
                i7 += 2;
                cJ = j(this.f9754e + i17);
            } else {
                i7 = i17;
            }
            while (cJ >= '0' && cJ <= '9') {
                char cJ5 = j(this.f9754e + i7);
                i7++;
                cJ = cJ5;
            }
        } else {
            i10 = 1;
        }
        int i18 = i7;
        if (!z11) {
            int i19 = this.f9754e;
            length = cArr.length + i19;
            int iA2 = a0.c.A(i19, i18, length, i10);
            i11 = i18;
            iA = iA2;
        } else {
            if (cJ != '\"') {
                this.f9761m = -1;
                return 0.0f;
            }
            i11 = i18 + 1;
            cJ = j(this.f9754e + i18);
            int i20 = this.f9754e;
            length = cArr.length + i20 + 1;
            iA = a0.c.A(i20, i11, length, 2);
        }
        if (z13 || iA >= 17) {
            f2 = Float.parseFloat(t0(length, iA));
        } else {
            f2 = (float) (j3 / j);
            if (z10) {
                f2 = -f2;
            }
        }
        if (cJ == ',') {
            int i21 = this.f9754e + i11;
            this.f9754e = i21;
            this.d = j(i21);
            this.f9761m = 3;
            this.f9751a = 16;
            return f2;
        }
        if (cJ != '}') {
            this.f9761m = -1;
            return 0.0f;
        }
        int i22 = i11 + 1;
        char cJ6 = j(this.f9754e + i11);
        if (cJ6 == ',') {
            this.f9751a = 16;
            int i23 = this.f9754e + i22;
            this.f9754e = i23;
            this.d = j(i23);
        } else if (cJ6 == ']') {
            this.f9751a = 15;
            int i24 = this.f9754e + i22;
            this.f9754e = i24;
            this.d = j(i24);
        } else if (cJ6 == '}') {
            this.f9751a = 13;
            int i25 = this.f9754e + i22;
            this.f9754e = i25;
            this.d = j(i25);
        } else {
            if (cJ6 != 26) {
                this.f9761m = -1;
                return 0.0f;
            }
            this.f9754e += i11;
            this.f9751a = 20;
            this.d = (char) 26;
        }
        this.f9761m = 4;
        return f2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        char[] cArr = this.f9755f;
        if (cArr.length <= 8192) {
            f9749o.set(cArr);
        }
        this.f9755f = null;
    }

    public final float[] d0(char[] cArr) {
        int i7;
        char cJ;
        int i10;
        float f2;
        this.f9761m = 0;
        float[] fArr = null;
        if (!b(cArr)) {
            this.f9761m = -2;
            return null;
        }
        int length = cArr.length;
        int i11 = length + 1;
        if (j(this.f9754e + length) != '[') {
            this.f9761m = -2;
            return null;
        }
        int i12 = length + 2;
        char cJ2 = j(this.f9754e + i11);
        float[] fArr2 = new float[16];
        int i13 = 0;
        while (true) {
            int i14 = this.f9754e + i12;
            int i15 = i14 - 1;
            boolean z10 = cJ2 == '-';
            if (z10) {
                i12++;
                cJ2 = j(i14);
            }
            if (cJ2 < '0' || cJ2 > '9') {
                break;
            }
            int i16 = cJ2 - '0';
            while (true) {
                i7 = i12 + 1;
                cJ = j(this.f9754e + i12);
                if (cJ < '0' || cJ > '9') {
                    break;
                }
                i16 = (i16 * 10) + (cJ - '0');
                i12 = i7;
            }
            float[] fArr3 = fArr;
            if (cJ == '.') {
                int i17 = i12 + 2;
                char cJ3 = j(this.f9754e + i7);
                if (cJ3 < '0' || cJ3 > '9') {
                    this.f9761m = -1;
                    return fArr3;
                }
                i16 = (cJ3 - '0') + (i16 * 10);
                i10 = 10;
                while (true) {
                    i7 = i17 + 1;
                    cJ = j(this.f9754e + i17);
                    if (cJ < '0' || cJ > '9') {
                        break;
                    }
                    i16 = (i16 * 10) + (cJ - '0');
                    i10 *= 10;
                    i17 = i7;
                }
            } else {
                i10 = 1;
            }
            boolean z11 = cJ == 'e' || cJ == 'E';
            if (z11) {
                int i18 = i7 + 1;
                cJ = j(this.f9754e + i7);
                if (cJ == '+' || cJ == '-') {
                    i7 += 2;
                    cJ = j(this.f9754e + i18);
                } else {
                    i7 = i18;
                }
                while (cJ >= '0' && cJ <= '9') {
                    cJ = j(this.f9754e + i7);
                    i7++;
                }
            }
            int i19 = i7;
            int iA = a0.c.A(this.f9754e, i19, i15, 1);
            if (z11 || iA >= 10) {
                f2 = Float.parseFloat(t0(i15, iA));
            } else {
                f2 = i16 / i10;
                if (z10) {
                    f2 = -f2;
                }
            }
            if (i13 >= fArr2.length) {
                float[] fArr4 = new float[(fArr2.length * 3) / 2];
                System.arraycopy(fArr2, 0, fArr4, 0, i13);
                fArr2 = fArr4;
            }
            int i20 = i13 + 1;
            fArr2[i13] = f2;
            if (cJ == ',') {
                cJ = j(this.f9754e + i19);
                i12 = i19 + 1;
            } else {
                if (cJ == ']') {
                    int i21 = i19 + 1;
                    char cJ4 = j(this.f9754e + i19);
                    if (i20 != fArr2.length) {
                        float[] fArr5 = new float[i20];
                        System.arraycopy(fArr2, 0, fArr5, 0, i20);
                        fArr2 = fArr5;
                    }
                    if (cJ4 == ',') {
                        this.f9754e += i19;
                        O();
                        this.f9761m = 3;
                        this.f9751a = 16;
                        return fArr2;
                    }
                    if (cJ4 != '}') {
                        this.f9761m = -1;
                        return fArr3;
                    }
                    char cJ5 = j(this.f9754e + i21);
                    if (cJ5 == ',') {
                        this.f9751a = 16;
                        this.f9754e = i21 + this.f9754e;
                        O();
                    } else if (cJ5 == ']') {
                        this.f9751a = 15;
                        this.f9754e = i21 + this.f9754e;
                        O();
                    } else if (cJ5 == '}') {
                        this.f9751a = 13;
                        this.f9754e = i21 + this.f9754e;
                        O();
                    } else {
                        if (cJ5 != 26) {
                            this.f9761m = -1;
                            return fArr3;
                        }
                        this.f9754e = i21 + this.f9754e;
                        this.f9751a = 20;
                        this.d = (char) 26;
                    }
                    this.f9761m = 4;
                    return fArr2;
                }
                i12 = i19;
            }
            i13 = i20;
            cJ2 = cJ;
            fArr = fArr3;
        }
        float[] fArr6 = fArr;
        this.f9761m = -1;
        return fArr6;
    }

    public final float[][] e0(char[] cArr) {
        float[][] fArr;
        int i7;
        int i10;
        char cJ;
        int i11;
        int i12;
        float f2;
        int i13;
        int i14;
        int i15;
        char cJ2;
        char cJ3;
        int i16 = 0;
        this.f9761m = 0;
        float[][] fArr2 = null;
        if (!b(cArr)) {
            this.f9761m = -2;
            return null;
        }
        int length = cArr.length;
        int i17 = length + 1;
        char c5 = '[';
        if (j(this.f9754e + length) != '[') {
            this.f9761m = -2;
            return null;
        }
        int i18 = length + 2;
        char cJ4 = j(this.f9754e + i17);
        int i19 = 16;
        float[][] fArr3 = new float[16][];
        int i20 = 0;
        while (true) {
            int i21 = -1;
            if (cJ4 != c5) {
                fArr = fArr2;
                i7 = 3;
                break;
            }
            int i22 = i18 + 1;
            char cJ5 = j(this.f9754e + i18);
            float[] fArr4 = new float[i19];
            int i23 = i16;
            fArr = fArr2;
            while (true) {
                int i24 = this.f9754e + i22;
                int i25 = i24 - 1;
                int i26 = cJ5 == '-' ? 1 : i16;
                if (i26 != 0) {
                    i22++;
                    cJ5 = j(i24);
                }
                if (cJ5 >= '0') {
                    i7 = 3;
                    if (cJ5 <= '9') {
                        int i27 = cJ5 - '0';
                        while (true) {
                            i10 = i22 + 1;
                            cJ = j(this.f9754e + i22);
                            if (cJ < '0' || cJ > '9') {
                                break;
                            }
                            i27 = (i27 * 10) + (cJ - '0');
                            i22 = i10;
                        }
                        if (cJ == '.') {
                            int i28 = i22 + 2;
                            char cJ6 = j(this.f9754e + i10);
                            if (cJ6 < '0' || cJ6 > '9') {
                                this.f9761m = i21;
                                return fArr;
                            }
                            i27 = (cJ6 - '0') + (i27 * 10);
                            int i29 = 10;
                            while (true) {
                                i10 = i28 + 1;
                                cJ3 = j(this.f9754e + i28);
                                if (cJ3 < '0' || cJ3 > '9') {
                                    break;
                                }
                                i27 = (i27 * 10) + (cJ3 - '0');
                                i29 *= 10;
                                i28 = i10;
                            }
                            i11 = i29;
                            cJ = cJ3;
                        } else {
                            i11 = 1;
                        }
                        boolean z10 = cJ == 'e' || cJ == 'E';
                        if (z10) {
                            int i30 = i10 + 1;
                            cJ = j(this.f9754e + i10);
                            if (cJ == '+' || cJ == '-') {
                                i10 += 2;
                                cJ = j(this.f9754e + i30);
                            } else {
                                i10 = i30;
                            }
                            while (cJ >= '0' && cJ <= '9') {
                                char cJ7 = j(this.f9754e + i10);
                                i10++;
                                cJ = cJ7;
                            }
                        }
                        i12 = i10;
                        int iA = a0.c.A(this.f9754e, i12, i25, 1);
                        if (z10 || iA >= 10) {
                            f2 = Float.parseFloat(t0(i25, iA));
                        } else {
                            f2 = i27 / i11;
                            if (i26 != 0) {
                                f2 = -f2;
                            }
                        }
                        if (i23 >= fArr4.length) {
                            float[] fArr5 = new float[(fArr4.length * 3) / 2];
                            System.arraycopy(fArr4, 0, fArr5, 0, i23);
                            fArr4 = fArr5;
                        }
                        i13 = i23 + 1;
                        fArr4[i23] = f2;
                        if (cJ == ',') {
                            cJ2 = j(this.f9754e + i12);
                            i22 = i12 + 1;
                        } else {
                            if (cJ == ']') {
                                break;
                            }
                            i22 = i12;
                            cJ2 = cJ;
                        }
                        i23 = i13;
                        i21 = -1;
                        cJ5 = cJ2;
                        i16 = 0;
                    }
                }
                this.f9761m = i21;
                return fArr;
            }
            int i31 = i12 + 1;
            char cJ8 = j(this.f9754e + i12);
            if (i13 != fArr4.length) {
                float[] fArr6 = new float[i13];
                i14 = 0;
                System.arraycopy(fArr4, 0, fArr6, 0, i13);
                fArr4 = fArr6;
            } else {
                i14 = 0;
            }
            if (i20 >= fArr3.length) {
                fArr3 = new float[(fArr3.length * 3) / 2][];
                System.arraycopy(fArr4, i14, fArr3, i14, i13);
            }
            int i32 = i20 + 1;
            fArr3[i20] = fArr4;
            if (cJ8 == ',') {
                i15 = i12 + 2;
                cJ8 = j(this.f9754e + i31);
            } else {
                if (cJ8 == ']') {
                    i20 = i32;
                    i18 = i12 + 2;
                    cJ4 = j(this.f9754e + i31);
                    break;
                }
                i15 = i31;
            }
            cJ4 = cJ8;
            i20 = i32;
            i18 = i15;
            fArr2 = fArr;
            i16 = 0;
            i19 = 16;
            c5 = '[';
        }
        if (i20 != fArr3.length) {
            float[][] fArr7 = new float[i20][];
            System.arraycopy(fArr3, 0, fArr7, 0, i20);
            fArr3 = fArr7;
        }
        if (cJ4 == ',') {
            this.f9754e = (i18 - 1) + this.f9754e;
            O();
            this.f9761m = i7;
            this.f9751a = 16;
            return fArr3;
        }
        if (cJ4 != '}') {
            this.f9761m = -1;
            return fArr;
        }
        char cJ9 = j(this.f9754e + i18);
        if (cJ9 == ',') {
            this.f9751a = 16;
            this.f9754e += i18;
            O();
        } else if (cJ9 == ']') {
            this.f9751a = 15;
            this.f9754e += i18;
            O();
        } else if (cJ9 == '}') {
            this.f9751a = 13;
            this.f9754e += i18;
            O();
        } else {
            if (cJ9 != 26) {
                this.f9761m = -1;
                return fArr;
            }
            this.f9754e += i18;
            this.f9751a = 20;
            this.d = (char) 26;
        }
        this.f9761m = 4;
        return fArr3;
    }

    public abstract int f0(char[] cArr);

    public final int[] g0(char[] cArr) {
        boolean z10;
        int[] iArr;
        int i7;
        char cJ;
        int i10;
        char cJ2;
        int i11;
        this.f9761m = 0;
        int[] iArr2 = null;
        if (!b(cArr)) {
            this.f9761m = -2;
            return null;
        }
        int length = cArr.length;
        int i12 = length + 1;
        if (j(this.f9754e + length) != '[') {
            this.f9761m = -2;
            return null;
        }
        int i13 = length + 2;
        char cJ3 = j(this.f9754e + i12);
        int[] iArr3 = new int[16];
        if (cJ3 == ']') {
            i11 = length + 3;
            cJ2 = j(this.f9754e + i13);
            i10 = 0;
            iArr = null;
        } else {
            int i14 = 0;
            while (true) {
                if (cJ3 == '-') {
                    cJ3 = j(this.f9754e + i13);
                    i13++;
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (cJ3 < '0' || cJ3 > '9') {
                    int[] iArr4 = iArr2;
                    this.f9761m = -1;
                    return iArr4;
                }
                int i15 = cJ3 - '0';
                iArr = iArr2;
                while (true) {
                    i7 = i13 + 1;
                    cJ = j(this.f9754e + i13);
                    if (cJ < '0' || cJ > '9') {
                        break;
                    }
                    i15 = (i15 * 10) + (cJ - '0');
                    i13 = i7;
                }
                if (i14 >= iArr3.length) {
                    int[] iArr5 = new int[(iArr3.length * 3) / 2];
                    System.arraycopy(iArr3, 0, iArr5, 0, i14);
                    iArr3 = iArr5;
                }
                i10 = i14 + 1;
                if (z10) {
                    i15 = -i15;
                }
                iArr3[i14] = i15;
                if (cJ == ',') {
                    i13 += 2;
                    cJ3 = j(this.f9754e + i7);
                } else {
                    if (cJ == ']') {
                        cJ2 = j(this.f9754e + i7);
                        i11 = i13 + 2;
                        break;
                    }
                    cJ3 = cJ;
                    i13 = i7;
                }
                i14 = i10;
                iArr2 = iArr;
            }
        }
        if (i10 != iArr3.length) {
            int[] iArr6 = new int[i10];
            System.arraycopy(iArr3, 0, iArr6, 0, i10);
            iArr3 = iArr6;
        }
        if (cJ2 == ',') {
            this.f9754e = (i11 - 1) + this.f9754e;
            O();
            this.f9761m = 3;
            this.f9751a = 16;
            return iArr3;
        }
        if (cJ2 != '}') {
            this.f9761m = -1;
            return iArr;
        }
        char cJ4 = j(this.f9754e + i11);
        if (cJ4 == ',') {
            this.f9751a = 16;
            this.f9754e += i11;
            O();
        } else if (cJ4 == ']') {
            this.f9751a = 15;
            this.f9754e += i11;
            O();
        } else if (cJ4 == '}') {
            this.f9751a = 13;
            this.f9754e += i11;
            O();
        } else {
            if (cJ4 != 26) {
                this.f9761m = -1;
                return iArr;
            }
            this.f9754e += i11;
            this.f9751a = 20;
            this.d = (char) 26;
        }
        this.f9761m = 4;
        return iArr3;
    }

    public abstract long h0(char[] cArr);

    public abstract String i0(char[] cArr);

    public abstract char j(int i7);

    public final void j0() {
        this.f9757h = this.f9754e - 1;
        this.f9758i = false;
        do {
            this.f9756g++;
            O();
        } while (Character.isLetterOrDigit(this.d));
        String strS0 = s0();
        if ("null".equalsIgnoreCase(strS0)) {
            this.f9751a = 8;
            return;
        }
        if ("new".equals(strS0)) {
            this.f9751a = 9;
            return;
        }
        if ("true".equals(strS0)) {
            this.f9751a = 6;
            return;
        }
        if ("false".equals(strS0)) {
            this.f9751a = 7;
            return;
        }
        if ("undefined".equals(strS0)) {
            this.f9751a = 23;
            return;
        }
        if ("Set".equals(strS0)) {
            this.f9751a = 21;
        } else if ("TreeSet".equals(strS0)) {
            this.f9751a = 22;
        } else {
            this.f9751a = 18;
        }
    }

    public final void k0(boolean z10) {
        if (this.d != 'n') {
            throw new s1.d("error parse null or new");
        }
        O();
        char c5 = this.d;
        if (c5 != 'u') {
            if (c5 != 'e') {
                throw new s1.d("error parse new");
            }
            O();
            if (this.d != 'w') {
                throw new s1.d("error parse new");
            }
            O();
            char c10 = this.d;
            if (c10 != ' ' && c10 != ',' && c10 != '}' && c10 != ']' && c10 != '\n' && c10 != '\r' && c10 != '\t' && c10 != 26 && c10 != '\f' && c10 != '\b') {
                throw new s1.d("scan new error");
            }
            this.f9751a = 9;
            return;
        }
        O();
        if (this.d != 'l') {
            throw new s1.d("error parse null");
        }
        O();
        if (this.d != 'l') {
            throw new s1.d("error parse null");
        }
        O();
        char c11 = this.d;
        if (c11 != ' ' && c11 != ',' && c11 != '}' && c11 != ']' && c11 != '\n' && c11 != '\r' && c11 != '\t' && c11 != 26 && ((c11 != ':' || !z10) && c11 != '\f' && c11 != '\b')) {
            throw new s1.d("scan null error");
        }
        this.f9751a = 8;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c6  */
    public final void l0() {
        char c5;
        boolean z10;
        char c10;
        this.f9757h = this.f9754e;
        boolean z11 = true;
        if (this.d == '-') {
            this.f9756g++;
            O();
        }
        while (true) {
            c5 = this.d;
            if (c5 < '0' || c5 > '9') {
                break;
            }
            this.f9756g++;
            O();
        }
        if (c5 == '.') {
            this.f9756g++;
            O();
            while (true) {
                char c11 = this.d;
                if (c11 < '0' || c11 > '9') {
                    break;
                }
                this.f9756g++;
                O();
            }
            z10 = true;
        } else {
            z10 = false;
        }
        int i7 = this.f9756g;
        if (i7 > 65535) {
            throw new s1.d("scanNumber overflow");
        }
        char c12 = this.d;
        if (c12 != 'L' && c12 != 'S' && c12 != 'B') {
            if (c12 == 'F' || c12 == 'D') {
                this.f9756g = i7 + 1;
                O();
            } else if (c12 == 'e' || c12 == 'E') {
                this.f9756g = i7 + 1;
                O();
                char c13 = this.d;
                if (c13 == '+' || c13 == '-') {
                    this.f9756g++;
                    O();
                }
                while (true) {
                    c10 = this.d;
                    if (c10 < '0' || c10 > '9') {
                        break;
                    }
                    this.f9756g++;
                    O();
                }
                if (c10 == 'D' || c10 == 'F') {
                    this.f9756g++;
                    O();
                }
            }
            if (z11) {
                this.f9751a = 3;
            } else {
                this.f9751a = 2;
            }
        }
        this.f9756g = i7 + 1;
        O();
        z11 = z10;
        if (z11) {
            this.f9751a = 3;
        } else {
            this.f9751a = 2;
        }
    }

    public final void m0() {
        this.f9757h = this.f9754e;
        this.f9758i = false;
        while (true) {
            char cO = O();
            if (cO == '\"') {
                this.f9751a = 4;
                this.d = O();
                return;
            }
            if (cO == 26) {
                if (I()) {
                    throw new s1.d("unclosed string : " + cO);
                }
                V((char) 26);
            } else if (cO == '\\') {
                if (!this.f9758i) {
                    this.f9758i = true;
                    int i7 = this.f9756g;
                    char[] cArr = this.f9755f;
                    if (i7 >= cArr.length) {
                        int length = cArr.length * 2;
                        if (i7 <= length) {
                            i7 = length;
                        }
                        char[] cArr2 = new char[i7];
                        System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                        this.f9755f = cArr2;
                    }
                    int i10 = this.f9757h + 1;
                    ((g) this).f9763q.getChars(i10, this.f9756g + i10, this.f9755f, 0);
                }
                char cO2 = O();
                if (cO2 == '\"') {
                    V('\"');
                } else if (cO2 != '\'') {
                    if (cO2 != 'F') {
                        if (cO2 == '\\') {
                            V(IOUtils.DIR_SEPARATOR_WINDOWS);
                        } else if (cO2 == 'b') {
                            V('\b');
                        } else if (cO2 != 'f') {
                            if (cO2 == 'n') {
                                V('\n');
                            } else if (cO2 == 'r') {
                                V(CharUtils.CR);
                            } else if (cO2 != 'x') {
                                switch (cO2) {
                                    case '/':
                                        V(IOUtils.DIR_SEPARATOR_UNIX);
                                        break;
                                    case '0':
                                        V((char) 0);
                                        break;
                                    case '1':
                                        V((char) 1);
                                        break;
                                    case '2':
                                        V((char) 2);
                                        break;
                                    case '3':
                                        V((char) 3);
                                        break;
                                    case '4':
                                        V((char) 4);
                                        break;
                                    case '5':
                                        V((char) 5);
                                        break;
                                    case '6':
                                        V((char) 6);
                                        break;
                                    case '7':
                                        V((char) 7);
                                        break;
                                    default:
                                        switch (cO2) {
                                            case 't':
                                                V('\t');
                                                break;
                                            case 'u':
                                                V((char) Integer.parseInt(new String(new char[]{O(), O(), O(), O()}), 16));
                                                break;
                                            case 'v':
                                                V((char) 11);
                                                break;
                                            default:
                                                this.d = cO2;
                                                throw new s1.d("unclosed string : " + cO2);
                                        }
                                        break;
                                }
                            } else {
                                char cO3 = O();
                                char cO4 = O();
                                boolean z10 = (cO3 >= '0' && cO3 <= '9') || (cO3 >= 'a' && cO3 <= 'f') || (cO3 >= 'A' && cO3 <= 'F');
                                boolean z11 = (cO4 >= '0' && cO4 <= '9') || (cO4 >= 'a' && cO4 <= 'f') || (cO4 >= 'A' && cO4 <= 'F');
                                if (!z10 || !z11) {
                                    throw new s1.d("invalid escape character \\x" + cO3 + cO4);
                                }
                                int[] iArr = f9750p;
                                V((char) ((iArr[cO3] * 16) + iArr[cO4]));
                            }
                        }
                    }
                    V('\f');
                } else {
                    V('\'');
                }
            } else if (this.f9758i) {
                int i11 = this.f9756g;
                char[] cArr3 = this.f9755f;
                if (i11 == cArr3.length) {
                    V(cO);
                } else {
                    this.f9756g = i11 + 1;
                    cArr3[i11] = cO;
                }
            } else {
                this.f9756g++;
            }
        }
    }

    public final Number n(boolean z10) {
        char cJ = j((this.f9757h + this.f9756g) - 1);
        try {
            if (cJ == 'F') {
                return Float.valueOf(Float.parseFloat(T()));
            }
            if (cJ != 'D' && z10) {
                return o();
            }
            return Double.valueOf(Double.parseDouble(T()));
        } catch (NumberFormatException e10) {
            throw new s1.d(e10.getMessage() + ", " + F());
        }
    }

    public final String n0(m mVar) {
        r0();
        char c5 = this.d;
        if (c5 == '\"') {
            return o0(mVar, '\"');
        }
        if (c5 == '\'') {
            if (J(c.AllowSingleQuotes.f9748a)) {
                return o0(mVar, '\'');
            }
            throw new s1.d("syntax error");
        }
        if (c5 == '}') {
            O();
            this.f9751a = 13;
            return null;
        }
        if (c5 == ',') {
            O();
            this.f9751a = 16;
            return null;
        }
        if (c5 == 26) {
            this.f9751a = 20;
            return null;
        }
        if (J(c.AllowUnQuotedFieldNames.f9748a)) {
            return p0(mVar);
        }
        throw new s1.d("syntax error");
    }

    public abstract BigDecimal o();

    public final String o0(m mVar, char c5) {
        String str;
        char c10;
        this.f9757h = this.f9754e;
        char c11 = 0;
        this.f9756g = 0;
        boolean z10 = false;
        int i7 = 0;
        while (true) {
            char cO = O();
            if (cO == c5) {
                this.f9751a = 4;
                if (z10) {
                    char[] cArr = this.f9755f;
                    int i10 = this.f9756g;
                    int i11 = mVar.f9791a & i7;
                    String[] strArr = (String[]) mVar.f9792b;
                    String str2 = strArr[i11];
                    if (str2 == null) {
                        String strIntern = new String(cArr, (int) c11, i10).intern();
                        strArr[i11] = strIntern;
                        str = strIntern;
                    } else if (i7 == str2.hashCode() && i10 == str2.length()) {
                        int i12 = c11;
                        while (true) {
                            if (i12 >= i10) {
                                str = str2;
                            } else if (cArr[i12] != str2.charAt(i12)) {
                                str = new String(cArr, (int) c11, i10);
                            } else {
                                i12++;
                            }
                        }
                    } else {
                        str = new String(cArr, (int) c11, i10);
                    }
                } else {
                    int i13 = this.f9757h;
                    str = mVar.a(i13 == -1 ? c11 : i13 + 1, this.f9756g, i7, ((g) this).f9763q);
                }
                this.f9756g = c11;
                O();
                return str;
            }
            if (cO == 26) {
                throw new s1.d("unclosed.str");
            }
            if (cO == '\\') {
                if (!z10) {
                    int i14 = this.f9756g;
                    char[] cArr2 = this.f9755f;
                    if (i14 >= cArr2.length) {
                        int length = cArr2.length * 2;
                        if (i14 <= length) {
                            i14 = length;
                        }
                        char[] cArr3 = new char[i14];
                        System.arraycopy(cArr2, c11, cArr3, c11, cArr2.length);
                        this.f9755f = cArr3;
                    }
                    int i15 = this.f9757h + 1;
                    ((g) this).f9763q.getChars(i15, this.f9756g + i15, this.f9755f, c11);
                    z10 = true;
                }
                char cO2 = O();
                if (cO2 == '\"') {
                    i7 = (i7 * 31) + 34;
                    V('\"');
                } else if (cO2 != '\'') {
                    if (cO2 != 'F') {
                        if (cO2 == '\\') {
                            i7 = (i7 * 31) + 92;
                            V(IOUtils.DIR_SEPARATOR_WINDOWS);
                        } else if (cO2 == 'b') {
                            i7 = (i7 * 31) + 8;
                            V('\b');
                        } else if (cO2 != 'f') {
                            if (cO2 == 'n') {
                                i7 = (i7 * 31) + 10;
                                V('\n');
                            } else if (cO2 == 'r') {
                                i7 = (i7 * 31) + 13;
                                V(CharUtils.CR);
                            } else if (cO2 != 'x') {
                                switch (cO2) {
                                    case '/':
                                        i7 = (i7 * 31) + 47;
                                        V(IOUtils.DIR_SEPARATOR_UNIX);
                                        continue;
                                    case '0':
                                        i7 = (i7 * 31) + cO2;
                                        V(c11);
                                        continue;
                                    case '1':
                                        i7 = (i7 * 31) + cO2;
                                        V((char) 1);
                                        continue;
                                    case '2':
                                        i7 = (i7 * 31) + cO2;
                                        V((char) 2);
                                        continue;
                                    case '3':
                                        i7 = (i7 * 31) + cO2;
                                        V((char) 3);
                                        continue;
                                    case '4':
                                        i7 = (i7 * 31) + cO2;
                                        V((char) 4);
                                        continue;
                                    case '5':
                                        c10 = c11;
                                        i7 = (i7 * 31) + cO2;
                                        V((char) 5);
                                        break;
                                    case '6':
                                        c10 = c11;
                                        i7 = (i7 * 31) + cO2;
                                        V((char) 6);
                                        break;
                                    case '7':
                                        c10 = c11;
                                        i7 = (i7 * 31) + cO2;
                                        V((char) 7);
                                        break;
                                    default:
                                        switch (cO2) {
                                            case 't':
                                                c10 = c11;
                                                i7 = (i7 * 31) + 9;
                                                V('\t');
                                                break;
                                            case 'u':
                                                char cO3 = O();
                                                char cO4 = O();
                                                char cO5 = O();
                                                char cO6 = O();
                                                c10 = c11;
                                                char[] cArr4 = new char[4];
                                                cArr4[c10] = cO3;
                                                cArr4[1] = cO4;
                                                cArr4[2] = cO5;
                                                cArr4[3] = cO6;
                                                int i16 = Integer.parseInt(new String(cArr4), 16);
                                                i7 = (i7 * 31) + i16;
                                                V((char) i16);
                                                break;
                                            case 'v':
                                                i7 = (i7 * 31) + 11;
                                                V((char) 11);
                                                continue;
                                            default:
                                                this.d = cO2;
                                                throw new s1.d("unclosed.str.lit");
                                        }
                                        break;
                                }
                                c11 = c10;
                            } else {
                                char cO7 = O();
                                this.d = cO7;
                                char cO8 = O();
                                this.d = cO8;
                                int[] iArr = f9750p;
                                char c12 = (char) ((iArr[cO7] * 16) + iArr[cO8]);
                                i7 = (i7 * 31) + c12;
                                V(c12);
                            }
                        }
                    }
                    i7 = (i7 * 31) + 12;
                    V('\f');
                } else {
                    i7 = (i7 * 31) + 39;
                    V('\'');
                }
            } else {
                i7 = (i7 * 31) + cO;
                if (z10) {
                    int i17 = this.f9756g;
                    char[] cArr5 = this.f9755f;
                    if (i17 == cArr5.length) {
                        V(cO);
                    } else {
                        this.f9756g = i17 + 1;
                        cArr5[i17] = cO;
                    }
                } else {
                    this.f9756g++;
                }
            }
        }
    }

    public final String p0(m mVar) {
        if (this.f9751a == 1 && this.f9752b == 0 && this.f9754e == 1) {
            this.f9754e = 0;
        }
        boolean[] zArr = b2.g.f2461c;
        int i7 = this.d;
        if (i7 < zArr.length && !zArr[i7]) {
            throw new s1.d("illegal identifier : " + this.d + F());
        }
        boolean[] zArr2 = b2.g.d;
        this.f9757h = this.f9754e;
        this.f9756g = 1;
        while (true) {
            char cO = O();
            if (cO < zArr2.length && !zArr2[cO]) {
                break;
            }
            i7 = (i7 * 31) + cO;
            this.f9756g++;
        }
        this.d = j(this.f9754e);
        this.f9751a = 18;
        if (this.f9756g == 4 && i7 == 3392903 && j(this.f9757h) == 'n' && j(this.f9757h + 1) == 'u' && j(this.f9757h + 2) == 'l' && j(this.f9757h + 3) == 'l') {
            return null;
        }
        return mVar == null ? t0(this.f9757h, this.f9756g) : mVar.a(this.f9757h, this.f9756g, i7, ((g) this).f9763q);
    }

    public final void q0() {
        char c5;
        O();
        char c10 = this.d;
        if (c10 == '/') {
            do {
                O();
                c5 = this.d;
                if (c5 == '\n') {
                    O();
                    return;
                }
            } while (c5 != 26);
            return;
        }
        if (c10 != '*') {
            throw new s1.d("invalid comment");
        }
        O();
        while (true) {
            char c11 = this.d;
            if (c11 == 26) {
                return;
            }
            if (c11 == '*') {
                O();
                if (this.d == '/') {
                    O();
                    return;
                }
            } else {
                O();
            }
        }
    }

    public final void r0() {
        while (true) {
            char c5 = this.d;
            if (c5 > '/') {
                return;
            }
            if (c5 == ' ' || c5 == '\r' || c5 == '\n' || c5 == '\t' || c5 == '\f' || c5 == '\b') {
                O();
            } else if (c5 != '/') {
                return;
            } else {
                q0();
            }
        }
    }

    public abstract String s0();

    public abstract String t0(int i7, int i10);

    public abstract char[] u0(int i7, int i10);

    public final int v0() {
        return this.f9751a;
    }
}
