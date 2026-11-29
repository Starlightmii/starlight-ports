package s7;

import androidx.view.e;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;
import okio.Segment;
import okio.internal.Buffer;

/* JADX INFO: loaded from: classes.dex */
public class b implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Reader f13012a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f13018i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13019j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f13020p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int[] f13021r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String[] f13023t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int[] f13024u;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13013b = false;
    public final char[] c = new char[Segment.SHARE_MINIMUM];
    public int d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13014e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13015f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13016g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13017h = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f13022s = 1;

    static {
        a.f13011a = new a();
    }

    public b(Reader reader) {
        int[] iArr = new int[32];
        this.f13021r = iArr;
        iArr[0] = 6;
        this.f13023t = new String[32];
        this.f13024u = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.f13012a = reader;
    }

    public final void A(char c) throws MalformedJsonException {
        do {
            int i9 = this.d;
            int i10 = this.f13014e;
            while (i9 < i10) {
                int i11 = i9 + 1;
                char c4 = this.c[i9];
                if (c4 == c) {
                    this.d = i11;
                    return;
                }
                if (c4 == '\\') {
                    this.d = i11;
                    z();
                    i9 = this.d;
                    i10 = this.f13014e;
                } else {
                    if (c4 == '\n') {
                        this.f13015f++;
                        this.f13016g = i11;
                    }
                    i9 = i11;
                }
            }
            this.d = i9;
        } while (g(1));
        E("Unterminated string");
        throw null;
    }

    public final void B() {
        char c;
        do {
            if (this.d >= this.f13014e && !g(1)) {
                return;
            }
            int i9 = this.d;
            int i10 = i9 + 1;
            this.d = i10;
            c = this.c[i9];
            if (c == '\n') {
                this.f13015f++;
                this.f13016g = i10;
                return;
            }
        } while (c != '\r');
    }

    public final void C() throws MalformedJsonException {
        do {
            int i9 = 0;
            while (true) {
                int i10 = this.d;
                if (i10 + i9 < this.f13014e) {
                    char c = this.c[i10 + i9];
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
                                                    i9++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        c();
                    }
                    this.d += i9;
                    return;
                }
                this.d = i10 + i9;
            }
        } while (g(1));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void D() throws IOException {
        int i9 = 0;
        do {
            int iD = this.f13017h;
            if (iD == 0) {
                iD = d();
            }
            switch (iD) {
                case 1:
                    y(3);
                    i9++;
                    this.f13017h = 0;
                    break;
                case 2:
                    if (i9 == 0) {
                        this.f13023t[this.f13022s - 1] = null;
                    }
                    this.f13022s--;
                    i9--;
                    this.f13017h = 0;
                    break;
                case 3:
                    y(1);
                    i9++;
                    this.f13017h = 0;
                    break;
                case 4:
                    this.f13022s--;
                    i9--;
                    this.f13017h = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                default:
                    this.f13017h = 0;
                    break;
                case 8:
                    A('\'');
                    this.f13017h = 0;
                    break;
                case 9:
                    A('\"');
                    this.f13017h = 0;
                    break;
                case 10:
                    C();
                    this.f13017h = 0;
                    break;
                case 12:
                    A('\'');
                    if (i9 == 0) {
                        this.f13023t[this.f13022s - 1] = "<skipped>";
                    }
                    this.f13017h = 0;
                    break;
                case 13:
                    A('\"');
                    if (i9 == 0) {
                        this.f13023t[this.f13022s - 1] = "<skipped>";
                    }
                    this.f13017h = 0;
                    break;
                case 14:
                    C();
                    if (i9 == 0) {
                        this.f13023t[this.f13022s - 1] = "<skipped>";
                    }
                    this.f13017h = 0;
                    break;
                case 16:
                    this.d += this.f13019j;
                    this.f13017h = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i9 > 0);
        int[] iArr = this.f13024u;
        int i10 = this.f13022s - 1;
        iArr[i10] = iArr[i10] + 1;
    }

    public final void E(String str) throws MalformedJsonException {
        StringBuilder sbS = e.s(str);
        sbS.append(m());
        throw new MalformedJsonException(sbS.toString());
    }

    public void a() throws IOException {
        int iD = this.f13017h;
        if (iD == 0) {
            iD = d();
        }
        if (iD == 3) {
            y(1);
            this.f13024u[this.f13022s - 1] = 0;
            this.f13017h = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + x() + m());
        }
    }

    public void b() throws IOException {
        int iD = this.f13017h;
        if (iD == 0) {
            iD = d();
        }
        if (iD == 1) {
            y(3);
            this.f13017h = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + x() + m());
        }
    }

    public final void c() throws MalformedJsonException {
        if (this.f13013b) {
            return;
        }
        E("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f13017h = 0;
        this.f13021r[0] = 8;
        this.f13022s = 1;
        this.f13012a.close();
    }

    /* JADX WARN: Code duplicated, block: B:115:0x017b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:116:0x017c  */
    /* JADX WARN: Code duplicated, block: B:119:0x018b  */
    /* JADX WARN: Code duplicated, block: B:122:0x0191  */
    /* JADX WARN: Code duplicated, block: B:125:0x019c  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a2 A[PHI: r2 r4
      0x01a2: PHI (r2v50 int) = (r2v49 int), (r2v52 int) binds: [B:118:0x0189, B:125:0x019c] A[DONT_GENERATE, DONT_INLINE]
      0x01a2: PHI (r4v10 int) = (r4v9 int), (r4v12 int) binds: [B:118:0x0189, B:125:0x019c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:128:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:130:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:170:0x0215  */
    /* JADX WARN: Code duplicated, block: B:171:0x0217  */
    /* JADX WARN: Code duplicated, block: B:183:0x0238 A[DONT_INVERT, PHI: r1
      0x0238: PHI (r1v65 int) = (r1v64 int), (r1v68 int) binds: [B:169:0x0213, B:175:0x0220] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:184:0x023a  */
    /* JADX WARN: Code duplicated, block: B:198:0x025b  */
    /* JADX WARN: Code duplicated, block: B:200:0x0261  */
    /* JADX WARN: Code duplicated, block: B:203:0x0266  */
    /* JADX WARN: Code duplicated, block: B:208:0x0276 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:209:0x0277  */
    /* JADX WARN: Code duplicated, block: B:211:0x0281  */
    /* JADX WARN: Code duplicated, block: B:213:0x0289  */
    /* JADX WARN: Code duplicated, block: B:223:0x029f  */
    /* JADX WARN: Code duplicated, block: B:232:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:234:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:277:0x018e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x018e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00e8  */
    public final int d() throws IOException {
        int i9;
        int iS;
        int i10;
        int iS2;
        int i11;
        String str;
        String str2;
        int i12;
        char c;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z10;
        char c4;
        int i17;
        int i18;
        int i19;
        int[] iArr = this.f13021r;
        int i20 = 1;
        int i21 = this.f13022s - 1;
        int i22 = iArr[i21];
        char[] cArr = this.c;
        if (i22 == 1) {
            iArr[i21] = 2;
        } else {
            if (i22 != 2) {
                if (i22 == 3) {
                    i9 = 4;
                } else if (i22 == 5) {
                    i9 = 4;
                } else {
                    if (i22 != 4) {
                        if (i22 == 6) {
                            if (this.f13013b) {
                                s(true);
                                int i23 = this.d;
                                this.d = i23 - 1;
                                if (i23 + 4 <= this.f13014e || g(5)) {
                                    int i24 = this.d;
                                    if (cArr[i24] == ')' && cArr[i24 + 1] == ']' && cArr[i24 + 2] == '}' && cArr[i24 + 3] == '\'' && cArr[i24 + 4] == '\n') {
                                        this.d = i24 + 5;
                                    }
                                }
                            }
                            this.f13021r[this.f13022s - 1] = 7;
                        } else if (i22 == 7) {
                            i10 = 0;
                            if (s(false) == -1) {
                                this.f13017h = 17;
                                return 17;
                            }
                            c();
                            this.d--;
                        } else {
                            i10 = 0;
                            if (i22 == 8) {
                                throw new IllegalStateException("JsonReader is closed");
                            }
                        }
                        iS2 = s(true);
                        if (iS2 != 34) {
                            this.f13017h = 9;
                            return 9;
                        }
                        if (iS2 != 39) {
                            c();
                            this.f13017h = 8;
                            return 8;
                        }
                        if (iS2 != 44 || iS2 == 59) {
                            i11 = 1;
                        } else {
                            if (iS2 == 91) {
                                this.f13017h = 3;
                                return 3;
                            }
                            if (iS2 != 93) {
                                if (iS2 == 123) {
                                    this.f13017h = 1;
                                    return 1;
                                }
                                int i25 = this.d - 1;
                                this.d = i25;
                                char c6 = cArr[i25];
                                if (c6 == 't' || c6 == 'T') {
                                    str = "true";
                                    str2 = "TRUE";
                                    i12 = 5;
                                } else {
                                    if (c6 != 'f' && c6 != 'F') {
                                        if (c6 != 'n' && c6 != 'N') {
                                            i12 = i10;
                                            break;
                                        }
                                        str = "null";
                                        str2 = "NULL";
                                        i12 = 7;
                                        if (i12 != 0) {
                                            return i12;
                                        }
                                        i13 = this.d;
                                        i14 = this.f13014e;
                                        i15 = i10;
                                        i16 = i15;
                                        int i26 = i16;
                                        z10 = true;
                                        long j2 = 0;
                                        while (true) {
                                            if (i13 + i16 != i14) {
                                                c4 = cArr[i13 + i16];
                                                if (c4 != '+') {
                                                    if (c4 != 'E' || c4 == 'e') {
                                                        i17 = i14;
                                                        if (i15 != 2 || i15 == 4) {
                                                            i15 = 5;
                                                            i16++;
                                                            i14 = i17;
                                                            i20 = 1;
                                                        }
                                                    } else if (c4 == '-') {
                                                        i17 = i14;
                                                        if (i15 == 0) {
                                                            i15 = 1;
                                                            i26 = 1;
                                                        } else {
                                                            if (i15 != 5) {
                                                            }
                                                            i15 = 6;
                                                        }
                                                        i16++;
                                                        i14 = i17;
                                                        i20 = 1;
                                                    } else if (c4 == '.') {
                                                        i17 = i14;
                                                        if (i15 == 2) {
                                                            i15 = 3;
                                                            i16++;
                                                            i14 = i17;
                                                            i20 = 1;
                                                        }
                                                    } else if (c4 >= '0' && c4 <= '9') {
                                                        if (i15 == i20 || i15 == 0) {
                                                            i17 = i14;
                                                            j2 = -(c4 - '0');
                                                            i15 = 2;
                                                        } else if (i15 != 2) {
                                                            i17 = i14;
                                                            if (i15 == 3) {
                                                                i15 = 4;
                                                            } else if (i15 == 5 || i15 == 6) {
                                                                i15 = 7;
                                                            }
                                                        } else if (j2 != 0) {
                                                            i17 = i14;
                                                            long j3 = (10 * j2) - ((long) (c4 - '0'));
                                                            z10 &= j2 > Buffer.OVERFLOW_ZONE || (j2 == Buffer.OVERFLOW_ZONE && j3 < j2);
                                                            j2 = j3;
                                                        }
                                                        i16++;
                                                        i14 = i17;
                                                        i20 = 1;
                                                    } else if (!l(c4)) {
                                                        i19 = 2;
                                                        if (i15 != 2) {
                                                            if (i15 != i19 || i15 == 4 || i15 == 7) {
                                                                this.f13019j = i16;
                                                                i18 = 16;
                                                                this.f13017h = 16;
                                                            }
                                                        } else if (z10 || ((j2 == Long.MIN_VALUE && i26 == 0) || (j2 == 0 && i26 != 0))) {
                                                            i19 = 2;
                                                            if (i15 != i19) {
                                                            }
                                                            this.f13019j = i16;
                                                            i18 = 16;
                                                            this.f13017h = 16;
                                                        } else {
                                                            if (i26 == 0) {
                                                                j2 = -j2;
                                                            }
                                                            this.f13018i = j2;
                                                            this.d += i16;
                                                            i18 = 15;
                                                            this.f13017h = 15;
                                                        }
                                                    }
                                                    if (i18 != 0) {
                                                        return i18;
                                                    }
                                                    if (l(cArr[this.d])) {
                                                        E("Expected value");
                                                        throw null;
                                                    }
                                                    c();
                                                    this.f13017h = 10;
                                                    return 10;
                                                }
                                                i17 = i14;
                                                if (i15 != 5) {
                                                }
                                                i15 = 6;
                                                i16++;
                                                i14 = i17;
                                                i20 = 1;
                                            } else if (i16 != cArr.length) {
                                                if (!g(i16 + 1)) {
                                                    int i27 = this.d;
                                                    i14 = this.f13014e;
                                                    i13 = i27;
                                                    c4 = cArr[i13 + i16];
                                                    if (c4 != '+') {
                                                        if (c4 != 'E') {
                                                            i17 = i14;
                                                            if (i15 != 2) {
                                                            }
                                                            i15 = 5;
                                                            i16++;
                                                            i14 = i17;
                                                            i20 = 1;
                                                        } else {
                                                            i17 = i14;
                                                            if (i15 != 2) {
                                                            }
                                                            i15 = 5;
                                                            i16++;
                                                            i14 = i17;
                                                            i20 = 1;
                                                        }
                                                        if (i18 != 0) {
                                                            return i18;
                                                        }
                                                        if (l(cArr[this.d])) {
                                                            E("Expected value");
                                                            throw null;
                                                        }
                                                        c();
                                                        this.f13017h = 10;
                                                        return 10;
                                                    }
                                                    i17 = i14;
                                                    if (i15 != 5) {
                                                    }
                                                    i15 = 6;
                                                    i16++;
                                                    i14 = i17;
                                                    i20 = 1;
                                                }
                                                i19 = 2;
                                                if (i15 != 2) {
                                                    if (i15 != i19) {
                                                    }
                                                    this.f13019j = i16;
                                                    i18 = 16;
                                                    this.f13017h = 16;
                                                } else {
                                                    if (z10) {
                                                    }
                                                    i19 = 2;
                                                    if (i15 != i19) {
                                                    }
                                                    this.f13019j = i16;
                                                    i18 = 16;
                                                    this.f13017h = 16;
                                                }
                                                if (i18 != 0) {
                                                    return i18;
                                                }
                                                if (l(cArr[this.d])) {
                                                    E("Expected value");
                                                    throw null;
                                                }
                                                c();
                                                this.f13017h = 10;
                                                return 10;
                                            }
                                            i18 = 0;
                                            if (i18 != 0) {
                                                return i18;
                                            }
                                            if (l(cArr[this.d])) {
                                                E("Expected value");
                                                throw null;
                                            }
                                            c();
                                            this.f13017h = 10;
                                            return 10;
                                        }
                                    }
                                    str = "false";
                                    str2 = "FALSE";
                                    i12 = 6;
                                }
                                int length = str.length();
                                int i28 = 1;
                                while (true) {
                                    if (i28 >= length) {
                                        if ((this.d + length >= this.f13014e && !g(length + 1)) || !l(cArr[this.d + length])) {
                                            this.d += length;
                                            this.f13017h = i12;
                                            break;
                                        }
                                        break;
                                    }
                                    if ((this.d + i28 < this.f13014e || g(i28 + 1)) && ((c = cArr[this.d + i28]) == str.charAt(i28) || c == str2.charAt(i28))) {
                                        i28++;
                                    }
                                    i12 = i10;
                                    break;
                                }
                                if (i12 != 0) {
                                    return i12;
                                }
                                i13 = this.d;
                                i14 = this.f13014e;
                                i15 = i10;
                                i16 = i15;
                                int i29 = i16;
                                z10 = true;
                                long j4 = 0;
                                while (true) {
                                    if (i13 + i16 != i14) {
                                        c4 = cArr[i13 + i16];
                                        if (c4 != '+') {
                                            if (c4 != 'E') {
                                                i17 = i14;
                                                if (i15 != 2) {
                                                }
                                                i15 = 5;
                                                i16++;
                                                i14 = i17;
                                                i20 = 1;
                                            } else {
                                                i17 = i14;
                                                if (i15 != 2) {
                                                }
                                                i15 = 5;
                                                i16++;
                                                i14 = i17;
                                                i20 = 1;
                                            }
                                            if (i18 != 0) {
                                                return i18;
                                            }
                                            if (l(cArr[this.d])) {
                                                E("Expected value");
                                                throw null;
                                            }
                                            c();
                                            this.f13017h = 10;
                                            return 10;
                                        }
                                        i17 = i14;
                                        if (i15 != 5) {
                                        }
                                        i15 = 6;
                                        i16++;
                                        i14 = i17;
                                        i20 = 1;
                                    } else if (i16 != cArr.length) {
                                        if (!g(i16 + 1)) {
                                            int i210 = this.d;
                                            i14 = this.f13014e;
                                            i13 = i210;
                                            c4 = cArr[i13 + i16];
                                            if (c4 != '+') {
                                                if (c4 != 'E') {
                                                    i17 = i14;
                                                    if (i15 != 2) {
                                                    }
                                                    i15 = 5;
                                                    i16++;
                                                    i14 = i17;
                                                    i20 = 1;
                                                } else {
                                                    i17 = i14;
                                                    if (i15 != 2) {
                                                    }
                                                    i15 = 5;
                                                    i16++;
                                                    i14 = i17;
                                                    i20 = 1;
                                                }
                                                if (i18 != 0) {
                                                    return i18;
                                                }
                                                if (l(cArr[this.d])) {
                                                    E("Expected value");
                                                    throw null;
                                                }
                                                c();
                                                this.f13017h = 10;
                                                return 10;
                                            }
                                            i17 = i14;
                                            if (i15 != 5) {
                                            }
                                            i15 = 6;
                                            i16++;
                                            i14 = i17;
                                            i20 = 1;
                                        }
                                        i19 = 2;
                                        if (i15 != 2) {
                                            if (i15 != i19) {
                                            }
                                            this.f13019j = i16;
                                            i18 = 16;
                                            this.f13017h = 16;
                                        } else {
                                            if (z10) {
                                            }
                                            i19 = 2;
                                            if (i15 != i19) {
                                            }
                                            this.f13019j = i16;
                                            i18 = 16;
                                            this.f13017h = 16;
                                        }
                                        if (i18 != 0) {
                                            return i18;
                                        }
                                        if (l(cArr[this.d])) {
                                            E("Expected value");
                                            throw null;
                                        }
                                        c();
                                        this.f13017h = 10;
                                        return 10;
                                    }
                                    i18 = 0;
                                    if (i18 != 0) {
                                        return i18;
                                    }
                                    if (l(cArr[this.d])) {
                                        E("Expected value");
                                        throw null;
                                    }
                                    c();
                                    this.f13017h = 10;
                                    return 10;
                                }
                            }
                            i11 = 1;
                            if (i22 == 1) {
                                this.f13017h = 4;
                                return 4;
                            }
                        }
                        if (i22 == i11 && i22 != 2) {
                            E("Unexpected value");
                            throw null;
                        }
                        c();
                        this.d -= i11;
                        this.f13017h = 7;
                        return 7;
                    }
                    iArr[i21] = 5;
                    int iS3 = s(true);
                    if (iS3 != 58) {
                        if (iS3 != 61) {
                            E("Expected ':'");
                            throw null;
                        }
                        c();
                        if (this.d < this.f13014e || g(1)) {
                            int i30 = this.d;
                            if (cArr[i30] == '>') {
                                this.d = i30 + 1;
                            }
                        }
                    }
                }
                iArr[i21] = i9;
                if (i22 == 5 && (iS = s(true)) != 44) {
                    if (iS != 59) {
                        if (iS == 125) {
                            this.f13017h = 2;
                            return 2;
                        }
                        E("Unterminated object");
                        throw null;
                    }
                    c();
                }
                int iS4 = s(true);
                if (iS4 == 34) {
                    this.f13017h = 13;
                    return 13;
                }
                if (iS4 == 39) {
                    c();
                    this.f13017h = 12;
                    return 12;
                }
                if (iS4 == 125) {
                    if (i22 != 5) {
                        this.f13017h = 2;
                        return 2;
                    }
                    E("Expected name");
                    throw null;
                }
                c();
                this.d--;
                if (l((char) iS4)) {
                    this.f13017h = 14;
                    return 14;
                }
                E("Expected name");
                throw null;
            }
            int iS5 = s(true);
            if (iS5 != 44) {
                if (iS5 != 59) {
                    if (iS5 == 93) {
                        this.f13017h = 4;
                        return 4;
                    }
                    E("Unterminated array");
                    throw null;
                }
                c();
            }
        }
        i10 = 0;
        iS2 = s(true);
        if (iS2 != 34) {
            this.f13017h = 9;
            return 9;
        }
        if (iS2 != 39) {
            c();
            this.f13017h = 8;
            return 8;
        }
        if (iS2 != 44) {
            i11 = 1;
        } else {
            i11 = 1;
        }
        if (i22 == i11) {
        }
        c();
        this.d -= i11;
        this.f13017h = 7;
        return 7;
    }

    public void e() throws IOException {
        int iD = this.f13017h;
        if (iD == 0) {
            iD = d();
        }
        if (iD != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + x() + m());
        }
        int i9 = this.f13022s;
        this.f13022s = i9 - 1;
        int[] iArr = this.f13024u;
        int i10 = i9 - 2;
        iArr[i10] = iArr[i10] + 1;
        this.f13017h = 0;
    }

    public void f() throws IOException {
        int iD = this.f13017h;
        if (iD == 0) {
            iD = d();
        }
        if (iD != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + x() + m());
        }
        int i9 = this.f13022s;
        int i10 = i9 - 1;
        this.f13022s = i10;
        this.f13023t[i10] = null;
        int[] iArr = this.f13024u;
        int i11 = i9 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f13017h = 0;
    }

    public final boolean g(int i9) throws IOException {
        int i10;
        int i11;
        int i12 = this.f13016g;
        int i13 = this.d;
        this.f13016g = i12 - i13;
        int i14 = this.f13014e;
        char[] cArr = this.c;
        if (i14 != i13) {
            int i15 = i14 - i13;
            this.f13014e = i15;
            System.arraycopy(cArr, i13, cArr, 0, i15);
        } else {
            this.f13014e = 0;
        }
        this.d = 0;
        do {
            int i16 = this.f13014e;
            int i17 = this.f13012a.read(cArr, i16, cArr.length - i16);
            if (i17 == -1) {
                return false;
            }
            i10 = this.f13014e + i17;
            this.f13014e = i10;
            if (this.f13015f == 0 && (i11 = this.f13016g) == 0 && i10 > 0 && cArr[0] == 65279) {
                this.d++;
                this.f13016g = i11 + 1;
                i9++;
            }
        } while (i10 < i9);
        return true;
    }

    public String h() {
        return i(false);
    }

    public final String i(boolean z10) {
        StringBuilder sb2 = new StringBuilder("$");
        int i9 = 0;
        while (true) {
            int i10 = this.f13022s;
            if (i9 >= i10) {
                return sb2.toString();
            }
            int i11 = this.f13021r[i9];
            if (i11 == 1 || i11 == 2) {
                int i12 = this.f13024u[i9];
                if (z10 && i12 > 0 && i9 == i10 - 1) {
                    i12--;
                }
                sb2.append('[');
                sb2.append(i12);
                sb2.append(']');
            } else if (i11 == 3 || i11 == 4 || i11 == 5) {
                sb2.append('.');
                String str = this.f13023t[i9];
                if (str != null) {
                    sb2.append(str);
                }
            }
            i9++;
        }
    }

    public String j() {
        return i(true);
    }

    public boolean k() throws IOException {
        int iD = this.f13017h;
        if (iD == 0) {
            iD = d();
        }
        return (iD == 2 || iD == 4 || iD == 17) ? false : true;
    }

    public final boolean l(char c) throws MalformedJsonException {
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
        c();
        return false;
    }

    final String m() {
        StringBuilder sbT = e.t(" at line ", this.f13015f + 1, " column ", (this.d - this.f13016g) + 1, " path ");
        sbT.append(h());
        return sbT.toString();
    }

    public boolean n() throws IOException {
        int iD = this.f13017h;
        if (iD == 0) {
            iD = d();
        }
        if (iD == 5) {
            this.f13017h = 0;
            int[] iArr = this.f13024u;
            int i9 = this.f13022s - 1;
            iArr[i9] = iArr[i9] + 1;
            return true;
        }
        if (iD != 6) {
            throw new IllegalStateException("Expected a boolean but was " + x() + m());
        }
        this.f13017h = 0;
        int[] iArr2 = this.f13024u;
        int i10 = this.f13022s - 1;
        iArr2[i10] = iArr2[i10] + 1;
        return false;
    }

    public double o() throws IOException {
        int iD = this.f13017h;
        if (iD == 0) {
            iD = d();
        }
        if (iD == 15) {
            this.f13017h = 0;
            int[] iArr = this.f13024u;
            int i9 = this.f13022s - 1;
            iArr[i9] = iArr[i9] + 1;
            return this.f13018i;
        }
        if (iD == 16) {
            this.f13020p = new String(this.c, this.d, this.f13019j);
            this.d += this.f13019j;
        } else if (iD == 8 || iD == 9) {
            this.f13020p = u(iD == 8 ? '\'' : '\"');
        } else if (iD == 10) {
            this.f13020p = w();
        } else if (iD != 11) {
            throw new IllegalStateException("Expected a double but was " + x() + m());
        }
        this.f13017h = 11;
        double d = Double.parseDouble(this.f13020p);
        if (!this.f13013b && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + d + m());
        }
        this.f13020p = null;
        this.f13017h = 0;
        int[] iArr2 = this.f13024u;
        int i10 = this.f13022s - 1;
        iArr2[i10] = iArr2[i10] + 1;
        return d;
    }

    public int p() throws IOException {
        int iD = this.f13017h;
        if (iD == 0) {
            iD = d();
        }
        if (iD == 15) {
            long j2 = this.f13018i;
            int i9 = (int) j2;
            if (j2 != i9) {
                throw new NumberFormatException("Expected an int but was " + this.f13018i + m());
            }
            this.f13017h = 0;
            int[] iArr = this.f13024u;
            int i10 = this.f13022s - 1;
            iArr[i10] = iArr[i10] + 1;
            return i9;
        }
        if (iD == 16) {
            this.f13020p = new String(this.c, this.d, this.f13019j);
            this.d += this.f13019j;
        } else {
            if (iD != 8 && iD != 9 && iD != 10) {
                throw new IllegalStateException("Expected an int but was " + x() + m());
            }
            if (iD == 10) {
                this.f13020p = w();
            } else {
                this.f13020p = u(iD == 8 ? '\'' : '\"');
            }
            try {
                int i11 = Integer.parseInt(this.f13020p);
                this.f13017h = 0;
                int[] iArr2 = this.f13024u;
                int i12 = this.f13022s - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return i11;
            } catch (NumberFormatException unused) {
            }
        }
        this.f13017h = 11;
        double d = Double.parseDouble(this.f13020p);
        int i13 = (int) d;
        if (i13 != d) {
            throw new NumberFormatException("Expected an int but was " + this.f13020p + m());
        }
        this.f13020p = null;
        this.f13017h = 0;
        int[] iArr3 = this.f13024u;
        int i14 = this.f13022s - 1;
        iArr3[i14] = iArr3[i14] + 1;
        return i13;
    }

    public long q() throws IOException {
        int iD = this.f13017h;
        if (iD == 0) {
            iD = d();
        }
        if (iD == 15) {
            this.f13017h = 0;
            int[] iArr = this.f13024u;
            int i9 = this.f13022s - 1;
            iArr[i9] = iArr[i9] + 1;
            return this.f13018i;
        }
        if (iD == 16) {
            this.f13020p = new String(this.c, this.d, this.f13019j);
            this.d += this.f13019j;
        } else {
            if (iD != 8 && iD != 9 && iD != 10) {
                throw new IllegalStateException("Expected a long but was " + x() + m());
            }
            if (iD == 10) {
                this.f13020p = w();
            } else {
                this.f13020p = u(iD == 8 ? '\'' : '\"');
            }
            try {
                long j2 = Long.parseLong(this.f13020p);
                this.f13017h = 0;
                int[] iArr2 = this.f13024u;
                int i10 = this.f13022s - 1;
                iArr2[i10] = iArr2[i10] + 1;
                return j2;
            } catch (NumberFormatException unused) {
            }
        }
        this.f13017h = 11;
        double d = Double.parseDouble(this.f13020p);
        long j3 = (long) d;
        if (j3 != d) {
            throw new NumberFormatException("Expected a long but was " + this.f13020p + m());
        }
        this.f13020p = null;
        this.f13017h = 0;
        int[] iArr3 = this.f13024u;
        int i11 = this.f13022s - 1;
        iArr3[i11] = iArr3[i11] + 1;
        return j3;
    }

    public String r() throws IOException {
        String strU;
        int iD = this.f13017h;
        if (iD == 0) {
            iD = d();
        }
        if (iD == 14) {
            strU = w();
        } else if (iD == 12) {
            strU = u('\'');
        } else {
            if (iD != 13) {
                throw new IllegalStateException("Expected a name but was " + x() + m());
            }
            strU = u('\"');
        }
        this.f13017h = 0;
        this.f13023t[this.f13022s - 1] = strU;
        return strU;
    }

    public final int s(boolean z10) throws IOException {
        int i9 = this.d;
        int i10 = this.f13014e;
        while (true) {
            if (i9 == i10) {
                this.d = i9;
                if (!g(1)) {
                    if (!z10) {
                        return -1;
                    }
                    throw new EOFException("End of input" + m());
                }
                i9 = this.d;
                i10 = this.f13014e;
            }
            int i11 = i9 + 1;
            char[] cArr = this.c;
            char c = cArr[i9];
            if (c == '\n') {
                this.f13015f++;
                this.f13016g = i11;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.d = i11;
                    if (i11 == i10) {
                        this.d = i9;
                        boolean zG = g(2);
                        this.d++;
                        if (!zG) {
                            return c;
                        }
                    }
                    c();
                    int i12 = this.d;
                    char c4 = cArr[i12];
                    if (c4 == '*') {
                        this.d = i12 + 1;
                        while (true) {
                            if (this.d + 2 > this.f13014e && !g(2)) {
                                E("Unterminated comment");
                                throw null;
                            }
                            int i13 = this.d;
                            if (cArr[i13] != '\n') {
                                int i14 = 0;
                                while (true) {
                                    if (i14 >= 2) {
                                        i9 = this.d + 2;
                                        i10 = this.f13014e;
                                        break;
                                    }
                                    if (cArr[this.d + i14] != "*/".charAt(i14)) {
                                        break;
                                    }
                                    i14++;
                                }
                            } else {
                                this.f13015f++;
                                this.f13016g = i13 + 1;
                            }
                            this.d++;
                        }
                    } else {
                        if (c4 != '/') {
                            return c;
                        }
                        this.d = i12 + 1;
                        B();
                        i9 = this.d;
                        i10 = this.f13014e;
                    }
                } else {
                    if (c != '#') {
                        this.d = i11;
                        return c;
                    }
                    this.d = i11;
                    c();
                    B();
                    i9 = this.d;
                    i10 = this.f13014e;
                }
            }
            i9 = i11;
        }
    }

    public void t() {
        int iD = this.f13017h;
        if (iD == 0) {
            iD = d();
        }
        if (iD != 7) {
            throw new IllegalStateException("Expected null but was " + x() + m());
        }
        this.f13017h = 0;
        int[] iArr = this.f13024u;
        int i9 = this.f13022s - 1;
        iArr[i9] = iArr[i9] + 1;
    }

    public String toString() {
        return getClass().getSimpleName() + m();
    }

    public final String u(char c) throws MalformedJsonException {
        int i9;
        char[] cArr;
        StringBuilder sb2 = null;
        do {
            int i10 = this.d;
            int i11 = this.f13014e;
            while (true) {
                int i12 = i11;
                i9 = i10;
                while (true) {
                    cArr = this.c;
                    if (i10 < i12) {
                        int i13 = i10 + 1;
                        char c4 = cArr[i10];
                        if (c4 == c) {
                            this.d = i13;
                            int i14 = (i13 - i9) - 1;
                            if (sb2 == null) {
                                return new String(cArr, i9, i14);
                            }
                            sb2.append(cArr, i9, i14);
                            return sb2.toString();
                        }
                        if (c4 == '\\') {
                            this.d = i13;
                            int i15 = i13 - i9;
                            int i16 = i15 - 1;
                            if (sb2 == null) {
                                sb2 = new StringBuilder(Math.max(i15 * 2, 16));
                            }
                            sb2.append(cArr, i9, i16);
                            sb2.append(z());
                            i10 = this.d;
                            i11 = this.f13014e;
                        } else {
                            if (c4 == '\n') {
                                this.f13015f++;
                                this.f13016g = i13;
                            }
                            i10 = i13;
                        }
                    }
                }
            }
            if (sb2 == null) {
                sb2 = new StringBuilder(Math.max((i10 - i9) * 2, 16));
            }
            sb2.append(cArr, i9, i10 - i9);
            this.d = i10;
        } while (g(1));
        E("Unterminated string");
        throw null;
    }

    public String v() throws IOException {
        String str;
        int iD = this.f13017h;
        if (iD == 0) {
            iD = d();
        }
        if (iD == 10) {
            str = w();
        } else if (iD == 8) {
            str = u('\'');
        } else if (iD == 9) {
            str = u('\"');
        } else if (iD == 11) {
            str = this.f13020p;
            this.f13020p = null;
        } else if (iD == 15) {
            str = Long.toString(this.f13018i);
        } else {
            if (iD != 16) {
                throw new IllegalStateException("Expected a string but was " + x() + m());
            }
            str = new String(this.c, this.d, this.f13019j);
            this.d += this.f13019j;
        }
        this.f13017h = 0;
        int[] iArr = this.f13024u;
        int i9 = this.f13022s - 1;
        iArr[i9] = iArr[i9] + 1;
        return str;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    public final String w() throws MalformedJsonException {
        String string;
        StringBuilder sb2 = null;
        int i9 = 0;
        while (true) {
            int i10 = 0;
            while (true) {
                int i11 = this.d;
                int i12 = i11 + i10;
                int i13 = this.f13014e;
                char[] cArr = this.c;
                if (i12 < i13) {
                    char c = cArr[i11 + i10];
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
                                                    i10++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        c();
                    }
                    i9 = i10;
                } else if (i10 >= cArr.length) {
                    if (sb2 == null) {
                        sb2 = new StringBuilder(Math.max(i10, 16));
                    }
                    sb2.append(cArr, this.d, i10);
                    this.d += i10;
                    if (!g(1)) {
                    }
                } else if (!g(i10 + 1)) {
                    i9 = i10;
                }
                if (sb2 == null) {
                    string = new String(cArr, this.d, i9);
                } else {
                    sb2.append(cArr, this.d, i9);
                    string = sb2.toString();
                }
                this.d += i9;
                return string;
            }
        }
    }

    public JsonToken x() {
        int iD = this.f13017h;
        if (iD == 0) {
            iD = d();
        }
        switch (iD) {
            case 1:
                return JsonToken.BEGIN_OBJECT;
            case 2:
                return JsonToken.END_OBJECT;
            case 3:
                return JsonToken.BEGIN_ARRAY;
            case 4:
                return JsonToken.END_ARRAY;
            case 5:
            case 6:
                return JsonToken.BOOLEAN;
            case 7:
                return JsonToken.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonToken.STRING;
            case 12:
            case 13:
            case 14:
                return JsonToken.NAME;
            case 15:
            case 16:
                return JsonToken.NUMBER;
            case 17:
                return JsonToken.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final void y(int i9) {
        int i10 = this.f13022s;
        int[] iArr = this.f13021r;
        if (i10 == iArr.length) {
            int i11 = i10 * 2;
            this.f13021r = Arrays.copyOf(iArr, i11);
            this.f13024u = Arrays.copyOf(this.f13024u, i11);
            this.f13023t = (String[]) Arrays.copyOf(this.f13023t, i11);
        }
        int[] iArr2 = this.f13021r;
        int i12 = this.f13022s;
        this.f13022s = i12 + 1;
        iArr2[i12] = i9;
    }

    public final char z() throws MalformedJsonException {
        int i9;
        if (this.d == this.f13014e && !g(1)) {
            E("Unterminated escape sequence");
            throw null;
        }
        int i10 = this.d;
        int i11 = i10 + 1;
        this.d = i11;
        char[] cArr = this.c;
        char c = cArr[i10];
        if (c == '\n') {
            this.f13015f++;
            this.f13016g = i11;
        } else if (c != '\"' && c != '\'' && c != '/' && c != '\\') {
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
                E("Invalid escape sequence");
                throw null;
            }
            if (i10 + 5 > this.f13014e && !g(4)) {
                E("Unterminated escape sequence");
                throw null;
            }
            int i12 = this.d;
            int i13 = i12 + 4;
            char c4 = 0;
            while (i12 < i13) {
                char c6 = cArr[i12];
                char c10 = (char) (c4 << 4);
                if (c6 >= '0' && c6 <= '9') {
                    i9 = c6 - '0';
                } else if (c6 >= 'a' && c6 <= 'f') {
                    i9 = c6 - 'W';
                } else {
                    if (c6 < 'A' || c6 > 'F') {
                        throw new NumberFormatException("\\u".concat(new String(cArr, this.d, 4)));
                    }
                    i9 = c6 - '7';
                }
                c4 = (char) (i9 + c10);
                i12++;
            }
            this.d += 4;
            return c4;
        }
        return c;
    }
}
