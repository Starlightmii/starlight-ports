package t7;

import a1.c;
import java.io.EOFException;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Options;
import org.apache.commons.lang3.CharUtils;
import x1.i;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ByteString f9413l = ByteString.encodeUtf8("'\\");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ByteString f9414m = ByteString.encodeUtf8("\"\\");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ByteString f9415n = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BufferedSource f9416f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Buffer f9417g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9418h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f9419i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f9420k;

    static {
        ByteString.encodeUtf8("\n\r");
        ByteString.encodeUtf8("*/");
    }

    public b(BufferedSource bufferedSource) {
        this.f9411b = new int[32];
        this.f9412c = new String[32];
        this.d = new int[32];
        this.f9418h = 0;
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        this.f9416f = bufferedSource;
        this.f9417g = bufferedSource.buffer();
        K(6);
    }

    @Override // t7.a
    public final boolean E() throws p1.a, EOFException {
        int iQ = this.f9418h;
        if (iQ == 0) {
            iQ = Q();
        }
        return (iQ == 2 || iQ == 4 || iQ == 18) ? false : true;
    }

    @Override // t7.a
    public final boolean F() throws p1.a, EOFException {
        int iQ = this.f9418h;
        if (iQ == 0) {
            iQ = Q();
        }
        if (iQ == 5) {
            this.f9418h = 0;
            int[] iArr = this.d;
            int i7 = this.f9410a - 1;
            iArr[i7] = iArr[i7] + 1;
            return true;
        }
        if (iQ == 6) {
            this.f9418h = 0;
            int[] iArr2 = this.d;
            int i10 = this.f9410a - 1;
            iArr2[i10] = iArr2[i10] + 1;
            return false;
        }
        throw new c("Expected a boolean but was " + okio.a.x(J()) + " at path " + D());
    }

    @Override // t7.a
    public final double G() {
        int iQ = this.f9418h;
        if (iQ == 0) {
            iQ = Q();
        }
        if (iQ == 16) {
            this.f9418h = 0;
            int[] iArr = this.d;
            int i7 = this.f9410a - 1;
            iArr[i7] = iArr[i7] + 1;
            return this.f9419i;
        }
        if (iQ == 17) {
            this.f9420k = this.f9417g.readUtf8(this.j);
        } else if (iQ == 9) {
            this.f9420k = V(f9414m);
        } else if (iQ == 8) {
            this.f9420k = V(f9413l);
        } else if (iQ == 10) {
            this.f9420k = W();
        } else if (iQ != 11) {
            throw new c("Expected a double but was " + okio.a.x(J()) + " at path " + D());
        }
        this.f9418h = 11;
        try {
            double d = Double.parseDouble(this.f9420k);
            if (Double.isNaN(d) || Double.isInfinite(d)) {
                throw new p1.a("JSON forbids NaN and infinities: " + d + " at path " + D());
            }
            this.f9420k = null;
            this.f9418h = 0;
            int[] iArr2 = this.d;
            int i10 = this.f9410a - 1;
            iArr2[i10] = iArr2[i10] + 1;
            return d;
        } catch (NumberFormatException unused) {
            throw new c("Expected a double but was " + this.f9420k + " at path " + D());
        }
    }

    @Override // t7.a
    public final int H() {
        int iQ = this.f9418h;
        if (iQ == 0) {
            iQ = Q();
        }
        if (iQ == 16) {
            long j = this.f9419i;
            int i7 = (int) j;
            if (j == i7) {
                this.f9418h = 0;
                int[] iArr = this.d;
                int i10 = this.f9410a - 1;
                iArr[i10] = iArr[i10] + 1;
                return i7;
            }
            throw new c("Expected an int but was " + this.f9419i + " at path " + D());
        }
        if (iQ == 17) {
            this.f9420k = this.f9417g.readUtf8(this.j);
        } else if (iQ == 9 || iQ == 8) {
            String strV = iQ == 9 ? V(f9414m) : V(f9413l);
            this.f9420k = strV;
            try {
                int i11 = Integer.parseInt(strV);
                this.f9418h = 0;
                int[] iArr2 = this.d;
                int i12 = this.f9410a - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return i11;
            } catch (NumberFormatException unused) {
            }
        } else if (iQ != 11) {
            throw new c("Expected an int but was " + okio.a.x(J()) + " at path " + D());
        }
        this.f9418h = 11;
        try {
            double d = Double.parseDouble(this.f9420k);
            int i13 = (int) d;
            if (i13 != d) {
                throw new c("Expected an int but was " + this.f9420k + " at path " + D());
            }
            this.f9420k = null;
            this.f9418h = 0;
            int[] iArr3 = this.d;
            int i14 = this.f9410a - 1;
            iArr3[i14] = iArr3[i14] + 1;
            return i13;
        } catch (NumberFormatException unused2) {
            throw new c("Expected an int but was " + this.f9420k + " at path " + D());
        }
    }

    @Override // t7.a
    public final String I() {
        String utf8;
        int iQ = this.f9418h;
        if (iQ == 0) {
            iQ = Q();
        }
        if (iQ == 10) {
            utf8 = W();
        } else if (iQ == 9) {
            utf8 = V(f9414m);
        } else if (iQ == 8) {
            utf8 = V(f9413l);
        } else if (iQ == 11) {
            utf8 = this.f9420k;
            this.f9420k = null;
        } else if (iQ == 16) {
            utf8 = Long.toString(this.f9419i);
        } else {
            if (iQ != 17) {
                throw new c("Expected a string but was " + okio.a.x(J()) + " at path " + D());
            }
            utf8 = this.f9417g.readUtf8(this.j);
        }
        this.f9418h = 0;
        int[] iArr = this.d;
        int i7 = this.f9410a - 1;
        iArr[i7] = iArr[i7] + 1;
        return utf8;
    }

    @Override // t7.a
    public final int J() throws p1.a, EOFException {
        int iQ = this.f9418h;
        if (iQ == 0) {
            iQ = Q();
        }
        switch (iQ) {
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
            case 13:
            case 14:
            case 15:
                return 5;
            case 16:
            case 17:
                return 7;
            case 18:
                return 10;
            default:
                throw new AssertionError();
        }
    }

    @Override // t7.a
    public final int L(i iVar) {
        int iQ = this.f9418h;
        if (iQ == 0) {
            iQ = Q();
        }
        if (iQ < 12 || iQ > 15) {
            return -1;
        }
        if (iQ == 15) {
            return R(this.f9420k, iVar);
        }
        int iSelect = this.f9416f.select((Options) iVar.f10277c);
        if (iSelect != -1) {
            this.f9418h = 0;
            this.f9412c[this.f9410a - 1] = ((String[]) iVar.f10276b)[iSelect];
            return iSelect;
        }
        String str = this.f9412c[this.f9410a - 1];
        String strT = T();
        int iR = R(strT, iVar);
        if (iR == -1) {
            this.f9418h = 15;
            this.f9420k = strT;
            this.f9412c[this.f9410a - 1] = str;
        }
        return iR;
    }

    @Override // t7.a
    public final void M() {
        int iQ = this.f9418h;
        if (iQ == 0) {
            iQ = Q();
        }
        if (iQ == 14) {
            long jIndexOfElement = this.f9416f.indexOfElement(f9415n);
            Buffer buffer = this.f9417g;
            if (jIndexOfElement == -1) {
                jIndexOfElement = buffer.size();
            }
            buffer.skip(jIndexOfElement);
        } else if (iQ == 13) {
            Y(f9414m);
        } else if (iQ == 12) {
            Y(f9413l);
        } else if (iQ != 15) {
            throw new c("Expected a name but was " + okio.a.x(J()) + " at path " + D());
        }
        this.f9418h = 0;
        this.f9412c[this.f9410a - 1] = "null";
    }

    @Override // t7.a
    public final void N() {
        int i7 = 0;
        do {
            int iQ = this.f9418h;
            if (iQ == 0) {
                iQ = Q();
            }
            if (iQ == 3) {
                K(1);
            } else {
                if (iQ == 1) {
                    K(3);
                } else if (iQ == 4) {
                    i7--;
                    if (i7 < 0) {
                        throw new c("Expected a value but was " + okio.a.x(J()) + " at path " + D());
                    }
                    this.f9410a--;
                } else if (iQ == 2) {
                    i7--;
                    if (i7 < 0) {
                        throw new c("Expected a value but was " + okio.a.x(J()) + " at path " + D());
                    }
                    this.f9410a--;
                } else {
                    Buffer buffer = this.f9417g;
                    if (iQ == 14 || iQ == 10) {
                        long jIndexOfElement = this.f9416f.indexOfElement(f9415n);
                        if (jIndexOfElement == -1) {
                            jIndexOfElement = buffer.size();
                        }
                        buffer.skip(jIndexOfElement);
                    } else if (iQ == 9 || iQ == 13) {
                        Y(f9414m);
                    } else if (iQ == 8 || iQ == 12) {
                        Y(f9413l);
                    } else if (iQ == 17) {
                        buffer.skip(this.j);
                    } else if (iQ == 18) {
                        throw new c("Expected a value but was " + okio.a.x(J()) + " at path " + D());
                    }
                }
                this.f9418h = 0;
            }
            i7++;
            this.f9418h = 0;
        } while (i7 != 0);
        int[] iArr = this.d;
        int i10 = this.f9410a - 1;
        iArr[i10] = iArr[i10] + 1;
        this.f9412c[i10] = "null";
    }

    public final void P() throws p1.a {
        O("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x01b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:162:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:164:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:167:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:172:0x01ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:173:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:175:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:177:0x0200  */
    /* JADX WARN: Code duplicated, block: B:230:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x0197 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0115 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x0116  */
    /* JADX WARN: Code duplicated, block: B:92:0x0127  */
    /* JADX WARN: Code duplicated, block: B:94:0x0130  */
    public final int Q() throws p1.a, EOFException {
        int i7;
        String str;
        String str2;
        long j;
        char c5;
        char c10;
        int i10;
        int i11;
        int i12;
        byte b10;
        char c11;
        int[] iArr = this.f9411b;
        int i13 = this.f9410a - 1;
        int i14 = iArr[i13];
        Buffer buffer = this.f9417g;
        if (i14 == 1) {
            iArr[i13] = 2;
        } else if (i14 == 2) {
            int iU = U(true);
            buffer.readByte();
            if (iU != 44) {
                if (iU == 59) {
                    P();
                    throw null;
                }
                if (iU == 93) {
                    this.f9418h = 4;
                    return 4;
                }
                O("Unterminated array");
                throw null;
            }
        } else {
            if (i14 == 3 || i14 == 5) {
                iArr[i13] = 4;
                if (i14 == 5) {
                    int iU2 = U(true);
                    buffer.readByte();
                    if (iU2 != 44) {
                        if (iU2 == 59) {
                            P();
                            throw null;
                        }
                        if (iU2 == 125) {
                            this.f9418h = 2;
                            return 2;
                        }
                        O("Unterminated object");
                        throw null;
                    }
                }
                int iU3 = U(true);
                if (iU3 == 34) {
                    buffer.readByte();
                    this.f9418h = 13;
                    return 13;
                }
                if (iU3 == 39) {
                    buffer.readByte();
                    P();
                    throw null;
                }
                if (iU3 != 125) {
                    P();
                    throw null;
                }
                if (i14 == 5) {
                    O("Expected name");
                    throw null;
                }
                buffer.readByte();
                this.f9418h = 2;
                return 2;
            }
            if (i14 == 4) {
                iArr[i13] = 5;
                int iU4 = U(true);
                buffer.readByte();
                if (iU4 != 58) {
                    if (iU4 != 61) {
                        O("Expected ':'");
                        throw null;
                    }
                    P();
                    throw null;
                }
            } else if (i14 == 6) {
                iArr[i13] = 7;
            } else {
                if (i14 == 7) {
                    if (U(false) == -1) {
                        this.f9418h = 18;
                        return 18;
                    }
                    P();
                    throw null;
                }
                if (i14 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
            }
        }
        int iU5 = U(true);
        if (iU5 == 34) {
            buffer.readByte();
            this.f9418h = 9;
            return 9;
        }
        if (iU5 == 39) {
            P();
            throw null;
        }
        if (iU5 != 44 && iU5 != 59) {
            if (iU5 == 91) {
                buffer.readByte();
                this.f9418h = 3;
                return 3;
            }
            if (iU5 != 93) {
                if (iU5 == 123) {
                    buffer.readByte();
                    this.f9418h = 1;
                    return 1;
                }
                byte b11 = buffer.getByte(0L);
                BufferedSource bufferedSource = this.f9416f;
                if (b11 == 116 || b11 == 84) {
                    i7 = 5;
                    str2 = "true";
                    str = "TRUE";
                } else {
                    if (b11 != 102 && b11 != 70) {
                        if (b11 == 110 || b11 == 78) {
                            i7 = 7;
                            str2 = "null";
                            str = "NULL";
                        } else {
                            j = 0;
                            i7 = 0;
                        }
                        if (i7 != 0) {
                            return i7;
                        }
                        boolean z10 = true;
                        long j3 = j;
                        c10 = 0;
                        i10 = 0;
                        boolean z11 = false;
                        while (true) {
                            i11 = i10 + 1;
                            if (bufferedSource.request(i11)) {
                                b10 = buffer.getByte(i10);
                                if (b10 != 43) {
                                    if (b10 != 69 || b10 == 101) {
                                        c11 = 6;
                                        if (c10 != 2 || c10 == 4) {
                                            c10 = 5;
                                            i10 = i11;
                                        } else {
                                            i12 = 0;
                                        }
                                    } else if (b10 == 45) {
                                        c11 = 6;
                                        if (c10 == 0) {
                                            c10 = 1;
                                            z11 = true;
                                        } else {
                                            if (c10 != 5) {
                                                i12 = 0;
                                            }
                                            c10 = c11;
                                        }
                                        i10 = i11;
                                    } else if (b10 != 46) {
                                        if (b10 >= 48 && b10 <= 57) {
                                            if (c10 == 1 || c10 == 0) {
                                                c11 = 6;
                                                j3 = -(b10 - 48);
                                                c10 = 2;
                                            } else {
                                                if (c10 == 2) {
                                                    if (j3 != j) {
                                                        long j4 = (10 * j3) - ((long) (b10 - 48));
                                                        z10 &= j3 > okio.internal.Buffer.OVERFLOW_ZONE || (j3 == okio.internal.Buffer.OVERFLOW_ZONE && j4 < j3);
                                                        j3 = j4;
                                                    }
                                                } else if (c10 == 3) {
                                                    c10 = 4;
                                                } else {
                                                    c11 = 6;
                                                    if (c10 == 5 || c10 == 6) {
                                                        c10 = 7;
                                                    }
                                                }
                                                c11 = 6;
                                                i10 = i11;
                                            }
                                            i10 = i11;
                                        } else if (!S(b10)) {
                                        }
                                        i12 = 0;
                                    } else {
                                        c11 = 6;
                                        if (c10 == 2) {
                                            c10 = 3;
                                            i10 = i11;
                                        } else {
                                            i12 = 0;
                                        }
                                    }
                                    if (i12 != 0) {
                                        return i12;
                                    }
                                    if (S(buffer.getByte(j))) {
                                        P();
                                        throw null;
                                    }
                                    O("Expected value");
                                    throw null;
                                }
                                c11 = 6;
                                if (c10 != 5) {
                                    i12 = 0;
                                    if (i12 != 0) {
                                        return i12;
                                    }
                                    if (S(buffer.getByte(j))) {
                                        O("Expected value");
                                        throw null;
                                    }
                                    P();
                                    throw null;
                                }
                                c10 = c11;
                                i10 = i11;
                            }
                            if (c10 != 2 && z10 && ((j3 != Long.MIN_VALUE || z11) && (j3 != j || !z11))) {
                                if (!z11) {
                                    j3 = -j3;
                                }
                                this.f9419i = j3;
                                buffer.skip(i10);
                                i12 = 16;
                                this.f9418h = 16;
                            } else if (c10 != 2 || c10 == 4 || c10 == 7) {
                                this.j = i10;
                                i12 = 17;
                                this.f9418h = 17;
                            } else {
                                i12 = 0;
                            }
                            if (i12 != 0) {
                                return i12;
                            }
                            if (S(buffer.getByte(j))) {
                                O("Expected value");
                                throw null;
                            }
                            P();
                            throw null;
                        }
                    }
                    i7 = 6;
                    str2 = "false";
                    str = "FALSE";
                }
                int length = str2.length();
                j = 0;
                int i15 = 1;
                while (true) {
                    if (i15 >= length) {
                        if (!bufferedSource.request(length + 1) || !S(buffer.getByte(length))) {
                            buffer.skip(length);
                            this.f9418h = i7;
                            break;
                        }
                    } else {
                        int i16 = i15 + 1;
                        if (bufferedSource.request(i16) && ((c5 = buffer.getByte(i15)) == str2.charAt(i15) || c5 == str.charAt(i15))) {
                            i15 = i16;
                        }
                    }
                    i7 = 0;
                    break;
                }
                if (i7 != 0) {
                    return i7;
                }
                boolean z12 = true;
                long j6 = j;
                c10 = 0;
                i10 = 0;
                boolean z13 = false;
                while (true) {
                    i11 = i10 + 1;
                    if (bufferedSource.request(i11)) {
                        b10 = buffer.getByte(i10);
                        if (b10 != 43) {
                            if (b10 != 69) {
                                c11 = 6;
                                if (c10 != 2) {
                                }
                                c10 = 5;
                                i10 = i11;
                            } else {
                                c11 = 6;
                                if (c10 != 2) {
                                }
                                c10 = 5;
                                i10 = i11;
                            }
                            if (i12 != 0) {
                                return i12;
                            }
                            if (S(buffer.getByte(j))) {
                                O("Expected value");
                                throw null;
                            }
                            P();
                            throw null;
                        }
                        c11 = 6;
                        if (c10 != 5) {
                            i12 = 0;
                            if (i12 != 0) {
                                return i12;
                            }
                            if (S(buffer.getByte(j))) {
                                O("Expected value");
                                throw null;
                            }
                            P();
                            throw null;
                        }
                        c10 = c11;
                        i10 = i11;
                    }
                    if (c10 != 2) {
                        if (c10 != 2) {
                        }
                        this.j = i10;
                        i12 = 17;
                        this.f9418h = 17;
                    } else {
                        if (c10 != 2) {
                        }
                        this.j = i10;
                        i12 = 17;
                        this.f9418h = 17;
                    }
                    if (i12 != 0) {
                        return i12;
                    }
                    if (S(buffer.getByte(j))) {
                        O("Expected value");
                        throw null;
                    }
                    P();
                    throw null;
                }
            }
            if (i14 == 1) {
                buffer.readByte();
                this.f9418h = 4;
                return 4;
            }
        }
        if (i14 == 1 || i14 == 2) {
            P();
            throw null;
        }
        O("Unexpected value");
        throw null;
    }

    public final int R(String str, i iVar) {
        int length = ((String[]) iVar.f10276b).length;
        for (int i7 = 0; i7 < length; i7++) {
            if (str.equals(((String[]) iVar.f10276b)[i7])) {
                this.f9418h = 0;
                this.f9412c[this.f9410a - 1] = str;
                return i7;
            }
        }
        return -1;
    }

    public final boolean S(int i7) throws p1.a {
        if (i7 == 9 || i7 == 10 || i7 == 12 || i7 == 13 || i7 == 32) {
            return false;
        }
        if (i7 != 35) {
            if (i7 == 44) {
                return false;
            }
            if (i7 != 47 && i7 != 61) {
                if (i7 == 123 || i7 == 125 || i7 == 58) {
                    return false;
                }
                if (i7 != 59) {
                    switch (i7) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        P();
        throw null;
    }

    public final String T() throws p1.a, EOFException {
        String strV;
        int iQ = this.f9418h;
        if (iQ == 0) {
            iQ = Q();
        }
        if (iQ == 14) {
            strV = W();
        } else if (iQ == 13) {
            strV = V(f9414m);
        } else if (iQ == 12) {
            strV = V(f9413l);
        } else {
            if (iQ != 15) {
                throw new c("Expected a name but was " + okio.a.x(J()) + " at path " + D());
            }
            strV = this.f9420k;
        }
        this.f9418h = 0;
        this.f9412c[this.f9410a - 1] = strV;
        return strV;
    }

    public final int U(boolean z10) throws p1.a, EOFException {
        int i7 = 0;
        while (true) {
            int i10 = i7 + 1;
            BufferedSource bufferedSource = this.f9416f;
            if (!bufferedSource.request(i10)) {
                if (z10) {
                    throw new EOFException("End of input");
                }
                return -1;
            }
            long j = i7;
            Buffer buffer = this.f9417g;
            byte b10 = buffer.getByte(j);
            if (b10 != 10 && b10 != 32 && b10 != 13 && b10 != 9) {
                buffer.skip(j);
                if (b10 == 47) {
                    if (bufferedSource.request(2L)) {
                        P();
                        throw null;
                    }
                } else if (b10 == 35) {
                    P();
                    throw null;
                }
                return b10;
            }
            i7 = i10;
        }
    }

    public final String V(ByteString byteString) throws p1.a, EOFException {
        StringBuilder sb = null;
        while (true) {
            long jIndexOfElement = this.f9416f.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                O("Unterminated string");
                throw null;
            }
            Buffer buffer = this.f9417g;
            if (buffer.getByte(jIndexOfElement) != 92) {
                if (sb == null) {
                    String utf8 = buffer.readUtf8(jIndexOfElement);
                    buffer.readByte();
                    return utf8;
                }
                sb.append(buffer.readUtf8(jIndexOfElement));
                buffer.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(buffer.readUtf8(jIndexOfElement));
            buffer.readByte();
            sb.append(X());
        }
    }

    public final String W() {
        long jIndexOfElement = this.f9416f.indexOfElement(f9415n);
        Buffer buffer = this.f9417g;
        return jIndexOfElement != -1 ? buffer.readUtf8(jIndexOfElement) : buffer.readUtf8();
    }

    public final char X() throws p1.a, EOFException {
        int i7;
        BufferedSource bufferedSource = this.f9416f;
        if (!bufferedSource.request(1L)) {
            O("Unterminated escape sequence");
            throw null;
        }
        Buffer buffer = this.f9417g;
        byte b10 = buffer.readByte();
        if (b10 == 10 || b10 == 34 || b10 == 39 || b10 == 47 || b10 == 92) {
            return (char) b10;
        }
        if (b10 == 98) {
            return '\b';
        }
        if (b10 == 102) {
            return '\f';
        }
        if (b10 == 110) {
            return '\n';
        }
        if (b10 == 114) {
            return CharUtils.CR;
        }
        if (b10 == 116) {
            return '\t';
        }
        if (b10 != 117) {
            O("Invalid escape sequence: \\" + ((char) b10));
            throw null;
        }
        if (!bufferedSource.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + D());
        }
        char c5 = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            byte b11 = buffer.getByte(i10);
            char c10 = (char) (c5 << 4);
            if (b11 >= 48 && b11 <= 57) {
                i7 = b11 - 48;
            } else if (b11 >= 97 && b11 <= 102) {
                i7 = b11 - 87;
            } else {
                if (b11 < 65 || b11 > 70) {
                    O("\\u" + buffer.readUtf8(4L));
                    throw null;
                }
                i7 = b11 - 55;
            }
            c5 = (char) (i7 + c10);
        }
        buffer.skip(4L);
        return c5;
    }

    public final void Y(ByteString byteString) throws p1.a, EOFException {
        while (true) {
            long jIndexOfElement = this.f9416f.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                O("Unterminated string");
                throw null;
            }
            Buffer buffer = this.f9417g;
            if (buffer.getByte(jIndexOfElement) != 92) {
                buffer.skip(jIndexOfElement + 1);
                return;
            } else {
                buffer.skip(jIndexOfElement + 1);
                X();
            }
        }
    }

    @Override // t7.a
    public final void b() {
        int iQ = this.f9418h;
        if (iQ == 0) {
            iQ = Q();
        }
        if (iQ == 3) {
            K(1);
            this.d[this.f9410a - 1] = 0;
            this.f9418h = 0;
        } else {
            throw new c("Expected BEGIN_ARRAY but was " + okio.a.x(J()) + " at path " + D());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws EOFException {
        this.f9418h = 0;
        this.f9411b[0] = 8;
        this.f9410a = 1;
        this.f9417g.clear();
        this.f9416f.close();
    }

    @Override // t7.a
    public final void j() {
        int iQ = this.f9418h;
        if (iQ == 0) {
            iQ = Q();
        }
        if (iQ == 1) {
            K(3);
            this.f9418h = 0;
        } else {
            throw new c("Expected BEGIN_OBJECT but was " + okio.a.x(J()) + " at path " + D());
        }
    }

    @Override // t7.a
    public final void n() {
        int iQ = this.f9418h;
        if (iQ == 0) {
            iQ = Q();
        }
        if (iQ != 4) {
            throw new c("Expected END_ARRAY but was " + okio.a.x(J()) + " at path " + D());
        }
        int i7 = this.f9410a;
        this.f9410a = i7 - 1;
        int[] iArr = this.d;
        int i10 = i7 - 2;
        iArr[i10] = iArr[i10] + 1;
        this.f9418h = 0;
    }

    @Override // t7.a
    public final void o() {
        int iQ = this.f9418h;
        if (iQ == 0) {
            iQ = Q();
        }
        if (iQ != 2) {
            throw new c("Expected END_OBJECT but was " + okio.a.x(J()) + " at path " + D());
        }
        int i7 = this.f9410a;
        int i10 = i7 - 1;
        this.f9410a = i10;
        this.f9412c[i10] = null;
        int[] iArr = this.d;
        int i11 = i7 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f9418h = 0;
    }

    public final String toString() {
        return "JsonReader(" + this.f9416f + ")";
    }
}
