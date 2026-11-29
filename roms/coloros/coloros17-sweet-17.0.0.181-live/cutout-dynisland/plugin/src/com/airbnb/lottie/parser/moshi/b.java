package com.airbnb.lottie.parser.moshi;

import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.r8.AbstractC0523rp;
import com.oplus.systemui.plugins.r8.C0268il;
import com.oplus.systemui.plugins.r8.C0350lj;
import com.oplus.systemui.plugins.r8.C0667x1;
import com.oplus.systemui.plugins.r8.Fh;
import java.io.EOFException;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {
    public static final ByteString m = ByteString.a("'\\");
    public static final ByteString n = ByteString.a("\"\\");
    public static final ByteString o = ByteString.a("{}[]:, \n\t\r\f/\\;#=");
    public final C0350lj g;
    public final okio.a h;
    public int i;
    public long j;
    public int k;
    public String l;

    static {
        ByteString.a("\n\r");
        ByteString.a("*/");
    }

    public b(C0350lj c0350lj) {
        this.c = new int[32];
        this.d = new String[32];
        this.e = new int[32];
        this.i = 0;
        this.g = c0350lj;
        this.h = c0350lj.b;
        H(6);
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final boolean B() throws JsonEncodingException, EOFException {
        int iN = this.i;
        if (iN == 0) {
            iN = N();
        }
        return (iN == 2 || iN == 4 || iN == 18) ? false : true;
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final boolean C() throws JsonEncodingException, EOFException {
        int iN = this.i;
        if (iN == 0) {
            iN = N();
        }
        if (iN == 5) {
            this.i = 0;
            int[] iArr = this.e;
            int i = this.b - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iN == 6) {
            this.i = 0;
            int[] iArr2 = this.e;
            int i2 = this.b - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        throw new JsonDataException("Expected a boolean but was " + G() + " at path " + A());
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final double D() throws JsonEncodingException, EOFException {
        int iN = this.i;
        if (iN == 0) {
            iN = N();
        }
        if (iN == 16) {
            this.i = 0;
            int[] iArr = this.e;
            int i = this.b - 1;
            iArr[i] = iArr[i] + 1;
            return this.j;
        }
        if (iN == 17) {
            long j = this.k;
            okio.a aVar = this.h;
            aVar.getClass();
            this.l = aVar.B(j, AbstractC0523rp.a);
        } else if (iN == 9) {
            this.l = S(n);
        } else if (iN == 8) {
            this.l = S(m);
        } else if (iN == 10) {
            this.l = T();
        } else if (iN != 11) {
            throw new JsonDataException("Expected a double but was " + G() + " at path " + A());
        }
        this.i = 11;
        try {
            double d = Double.parseDouble(this.l);
            if (Double.isNaN(d) || Double.isInfinite(d)) {
                throw new JsonEncodingException("JSON forbids NaN and infinities: " + d + " at path " + A());
            }
            this.l = null;
            this.i = 0;
            int[] iArr2 = this.e;
            int i2 = this.b - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return d;
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.l + " at path " + A());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final int E() throws JsonEncodingException, EOFException {
        int iN = this.i;
        if (iN == 0) {
            iN = N();
        }
        if (iN == 16) {
            long j = this.j;
            int i = (int) j;
            if (j == i) {
                this.i = 0;
                int[] iArr = this.e;
                int i2 = this.b - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new JsonDataException("Expected an int but was " + this.j + " at path " + A());
        }
        if (iN == 17) {
            long j2 = this.k;
            okio.a aVar = this.h;
            aVar.getClass();
            this.l = aVar.B(j2, AbstractC0523rp.a);
        } else if (iN == 9 || iN == 8) {
            String strS = iN == 9 ? S(n) : S(m);
            this.l = strS;
            try {
                int i3 = Integer.parseInt(strS);
                this.i = 0;
                int[] iArr2 = this.e;
                int i4 = this.b - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        } else if (iN != 11) {
            throw new JsonDataException("Expected an int but was " + G() + " at path " + A());
        }
        this.i = 11;
        try {
            double d = Double.parseDouble(this.l);
            int i5 = (int) d;
            if (i5 != d) {
                throw new JsonDataException("Expected an int but was " + this.l + " at path " + A());
            }
            this.l = null;
            this.i = 0;
            int[] iArr3 = this.e;
            int i6 = this.b - 1;
            iArr3[i6] = iArr3[i6] + 1;
            return i5;
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.l + " at path " + A());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final String F() throws JsonEncodingException, EOFException {
        String strB;
        int iN = this.i;
        if (iN == 0) {
            iN = N();
        }
        if (iN == 10) {
            strB = T();
        } else if (iN == 9) {
            strB = S(n);
        } else if (iN == 8) {
            strB = S(m);
        } else if (iN == 11) {
            strB = this.l;
            this.l = null;
        } else if (iN == 16) {
            strB = Long.toString(this.j);
        } else {
            if (iN != 17) {
                throw new JsonDataException("Expected a string but was " + G() + " at path " + A());
            }
            long j = this.k;
            okio.a aVar = this.h;
            aVar.getClass();
            strB = aVar.B(j, AbstractC0523rp.a);
        }
        this.i = 0;
        int[] iArr = this.e;
        int i = this.b - 1;
        iArr[i] = iArr[i] + 1;
        return strB;
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final JsonReader$Token G() throws JsonEncodingException, EOFException {
        int iN = this.i;
        if (iN == 0) {
            iN = N();
        }
        switch (iN) {
            case 1:
                return JsonReader$Token.d;
            case 2:
                return JsonReader$Token.e;
            case 3:
                return JsonReader$Token.b;
            case 4:
                return JsonReader$Token.c;
            case 5:
            case 6:
                return JsonReader$Token.i;
            case 7:
                return JsonReader$Token.j;
            case 8:
            case 9:
            case 10:
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                return JsonReader$Token.g;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
            case 14:
            case 15:
                return JsonReader$Token.f;
            case 16:
            case 17:
                return JsonReader$Token.h;
            case 18:
                return JsonReader$Token.k;
            default:
                throw new AssertionError();
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x010f A[LOOP:1: B:19:0x003c->B:75:0x010f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x00af A[SYNTHETIC] */
    @Override // com.airbnb.lottie.parser.moshi.a
    public final int I(C0667x1 c0667x1) throws JsonEncodingException, EOFException {
        int i;
        int i2;
        byte[] bArr;
        int i3;
        int iN = this.i;
        if (iN == 0) {
            iN = N();
        }
        if (iN < 12 || iN > 15) {
            return -1;
        }
        if (iN == 15) {
            return O(this.l, c0667x1);
        }
        Fh fh = (Fh) c0667x1.d;
        C0350lj c0350lj = this.g;
        if (c0350lj.d) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            okio.a aVar = c0350lj.b;
            C0268il c0268il = aVar.b;
            if (c0268il != null) {
                int i4 = c0268il.b;
                int i5 = c0268il.c;
                byte[] bArr2 = c0268il.a;
                int i6 = -1;
                C0268il c0268il2 = c0268il;
                i = -1;
                int i7 = 0;
                while (true) {
                    int i8 = i7 + 1;
                    int[] iArr = fh.c;
                    int i9 = iArr[i7];
                    int i10 = i7 + 2;
                    int i11 = iArr[i8];
                    if (i11 != i6) {
                        i = i11;
                    }
                    if (c0268il2 != null) {
                        if (i9 < 0) {
                            int i12 = (i9 * (-1)) + i10;
                            while (true) {
                                int i13 = i4 + 1;
                                int i14 = i10 + 1;
                                if ((bArr2[i4] & 255) != iArr[i10]) {
                                    break;
                                }
                                boolean z = i14 == i12;
                                if (i13 == i5) {
                                    C0268il c0268il3 = c0268il2.f;
                                    i3 = c0268il3.b;
                                    int i15 = c0268il3.c;
                                    bArr = c0268il3.a;
                                    if (c0268il3 != c0268il) {
                                        c0268il2 = c0268il3;
                                        i5 = i15;
                                    } else if (z) {
                                        i5 = i15;
                                        c0268il2 = null;
                                    }
                                } else {
                                    bArr = bArr2;
                                    i3 = i13;
                                }
                                if (z) {
                                    i2 = iArr[i14];
                                    i4 = i3;
                                    bArr2 = bArr;
                                    if (i2 >= 0) {
                                        i = i2;
                                        break;
                                    }
                                    i7 = -i2;
                                    i6 = -1;
                                } else {
                                    i4 = i3;
                                    bArr2 = bArr;
                                    i10 = i14;
                                }
                            }
                        } else {
                            int i16 = i4 + 1;
                            int i17 = bArr2[i4] & 255;
                            int i18 = i10 + i9;
                            while (true) {
                                if (i10 == i18) {
                                    break;
                                }
                                if (i17 == iArr[i10]) {
                                    int i19 = iArr[i10 + i9];
                                    if (i16 == i5) {
                                        c0268il2 = c0268il2.f;
                                        i16 = c0268il2.b;
                                        int i20 = c0268il2.c;
                                        bArr2 = c0268il2.a;
                                        if (c0268il2 == c0268il) {
                                            c0268il2 = null;
                                        }
                                        i5 = i20;
                                    }
                                    i4 = i16;
                                    i2 = i19;
                                    break;
                                }
                                i10++;
                            }
                            if (i2 >= 0) {
                                i = i2;
                                break;
                            }
                            i7 = -i2;
                            i6 = -1;
                        }
                    }
                    i = -2;
                    break;
                }
            } else {
                i = -2;
                break;
            }
            if (i != -1) {
                if (i != -2) {
                    aVar.C(fh.b[i].f());
                    break;
                }
                if (c0350lj.c.q(aVar, 8192L) == -1) {
                }
            }
            i = -1;
            break;
        }
        if (i != -1) {
            this.i = 0;
            this.d[this.b - 1] = ((String[]) c0667x1.c)[i];
            return i;
        }
        String str = this.d[this.b - 1];
        String strQ = Q();
        int iO = O(strQ, c0667x1);
        if (iO == -1) {
            this.i = 15;
            this.l = strQ;
            this.d[this.b - 1] = str;
        }
        return iO;
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void J() throws JsonEncodingException, EOFException {
        int iN = this.i;
        if (iN == 0) {
            iN = N();
        }
        if (iN == 14) {
            long jA = this.g.a(o);
            okio.a aVar = this.h;
            if (jA == -1) {
                jA = aVar.c;
            }
            aVar.C(jA);
        } else if (iN == 13) {
            V(n);
        } else if (iN == 12) {
            V(m);
        } else if (iN != 15) {
            throw new JsonDataException("Expected a name but was " + G() + " at path " + A());
        }
        this.i = 0;
        this.d[this.b - 1] = "null";
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void K() throws JsonEncodingException, EOFException {
        int i = 0;
        do {
            int iN = this.i;
            if (iN == 0) {
                iN = N();
            }
            if (iN == 3) {
                H(1);
            } else {
                if (iN == 1) {
                    H(3);
                } else if (iN == 4) {
                    i--;
                    if (i < 0) {
                        throw new JsonDataException("Expected a value but was " + G() + " at path " + A());
                    }
                    this.b--;
                } else if (iN == 2) {
                    i--;
                    if (i < 0) {
                        throw new JsonDataException("Expected a value but was " + G() + " at path " + A());
                    }
                    this.b--;
                } else {
                    okio.a aVar = this.h;
                    if (iN == 14 || iN == 10) {
                        long jA = this.g.a(o);
                        if (jA == -1) {
                            jA = aVar.c;
                        }
                        aVar.C(jA);
                    } else if (iN == 9 || iN == 13) {
                        V(n);
                    } else if (iN == 8 || iN == 12) {
                        V(m);
                    } else if (iN == 17) {
                        aVar.C(this.k);
                    } else if (iN == 18) {
                        throw new JsonDataException("Expected a value but was " + G() + " at path " + A());
                    }
                }
                this.i = 0;
            }
            i++;
            this.i = 0;
        } while (i != 0);
        int[] iArr = this.e;
        int i2 = this.b - 1;
        iArr[i2] = iArr[i2] + 1;
        this.d[i2] = "null";
    }

    public final void M() throws JsonEncodingException {
        L("Use JsonReader.setLenient(true) to accept malformed JSON");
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
    public final int N() throws JsonEncodingException, EOFException {
        int i;
        String str;
        String str2;
        long j;
        char cA;
        char c;
        int i2;
        int i3;
        int i4;
        byte bA;
        char c2;
        int[] iArr = this.c;
        int i5 = this.b - 1;
        int i6 = iArr[i5];
        okio.a aVar = this.h;
        if (i6 == 1) {
            iArr[i5] = 2;
        } else if (i6 == 2) {
            int iR = R(true);
            aVar.p();
            if (iR != 44) {
                if (iR == 59) {
                    M();
                    throw null;
                }
                if (iR == 93) {
                    this.i = 4;
                    return 4;
                }
                L("Unterminated array");
                throw null;
            }
        } else {
            if (i6 == 3 || i6 == 5) {
                iArr[i5] = 4;
                if (i6 == 5) {
                    int iR2 = R(true);
                    aVar.p();
                    if (iR2 != 44) {
                        if (iR2 == 59) {
                            M();
                            throw null;
                        }
                        if (iR2 == 125) {
                            this.i = 2;
                            return 2;
                        }
                        L("Unterminated object");
                        throw null;
                    }
                }
                int iR3 = R(true);
                if (iR3 == 34) {
                    aVar.p();
                    this.i = 13;
                    return 13;
                }
                if (iR3 == 39) {
                    aVar.p();
                    M();
                    throw null;
                }
                if (iR3 != 125) {
                    M();
                    throw null;
                }
                if (i6 == 5) {
                    L("Expected name");
                    throw null;
                }
                aVar.p();
                this.i = 2;
                return 2;
            }
            if (i6 == 4) {
                iArr[i5] = 5;
                int iR4 = R(true);
                aVar.p();
                if (iR4 != 58) {
                    if (iR4 != 61) {
                        L("Expected ':'");
                        throw null;
                    }
                    M();
                    throw null;
                }
            } else if (i6 == 6) {
                iArr[i5] = 7;
            } else {
                if (i6 == 7) {
                    if (R(false) == -1) {
                        this.i = 18;
                        return 18;
                    }
                    M();
                    throw null;
                }
                if (i6 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
            }
        }
        int iR5 = R(true);
        if (iR5 == 34) {
            aVar.p();
            this.i = 9;
            return 9;
        }
        if (iR5 == 39) {
            M();
            throw null;
        }
        if (iR5 != 44 && iR5 != 59) {
            if (iR5 == 91) {
                aVar.p();
                this.i = 3;
                return 3;
            }
            if (iR5 != 93) {
                if (iR5 == 123) {
                    aVar.p();
                    this.i = 1;
                    return 1;
                }
                byte bA2 = aVar.a(0L);
                C0350lj c0350lj = this.g;
                if (bA2 == 116 || bA2 == 84) {
                    i = 5;
                    str2 = "true";
                    str = "TRUE";
                } else {
                    if (bA2 != 102 && bA2 != 70) {
                        if (bA2 == 110 || bA2 == 78) {
                            i = 7;
                            str2 = "null";
                            str = "NULL";
                        } else {
                            j = 0;
                            i = 0;
                        }
                        if (i != 0) {
                            return i;
                        }
                        boolean z = true;
                        long j2 = j;
                        c = 0;
                        i2 = 0;
                        boolean z2 = false;
                        while (true) {
                            i3 = i2 + 1;
                            if (c0350lj.i(i3)) {
                                bA = aVar.a(i2);
                                if (bA != 43) {
                                    if (bA != 69 || bA == 101) {
                                        c2 = 6;
                                        if (c != 2 || c == 4) {
                                            c = 5;
                                            i2 = i3;
                                        } else {
                                            i4 = 0;
                                        }
                                    } else if (bA == 45) {
                                        c2 = 6;
                                        if (c == 0) {
                                            c = 1;
                                            z2 = true;
                                        } else {
                                            if (c != 5) {
                                                i4 = 0;
                                            }
                                            c = c2;
                                        }
                                        i2 = i3;
                                    } else if (bA != 46) {
                                        if (bA >= 48 && bA <= 57) {
                                            if (c == 1 || c == 0) {
                                                c2 = 6;
                                                j2 = -(bA - 48);
                                                c = 2;
                                            } else {
                                                if (c == 2) {
                                                    if (j2 != j) {
                                                        long j3 = (10 * j2) - ((long) (bA - 48));
                                                        z &= j2 > -922337203685477580L || (j2 == -922337203685477580L && j3 < j2);
                                                        j2 = j3;
                                                    }
                                                } else if (c == 3) {
                                                    c = 4;
                                                } else {
                                                    c2 = 6;
                                                    if (c == 5 || c == 6) {
                                                        c = 7;
                                                    }
                                                }
                                                c2 = 6;
                                                i2 = i3;
                                            }
                                            i2 = i3;
                                        } else if (!P(bA)) {
                                        }
                                        i4 = 0;
                                    } else {
                                        c2 = 6;
                                        if (c == 2) {
                                            c = 3;
                                            i2 = i3;
                                        } else {
                                            i4 = 0;
                                        }
                                    }
                                    if (i4 != 0) {
                                        return i4;
                                    }
                                    if (P(aVar.a(j))) {
                                        M();
                                        throw null;
                                    }
                                    L("Expected value");
                                    throw null;
                                }
                                c2 = 6;
                                if (c != 5) {
                                    i4 = 0;
                                    if (i4 != 0) {
                                        return i4;
                                    }
                                    if (P(aVar.a(j))) {
                                        L("Expected value");
                                        throw null;
                                    }
                                    M();
                                    throw null;
                                }
                                c = c2;
                                i2 = i3;
                            }
                            if (c != 2 && z && ((j2 != Long.MIN_VALUE || z2) && (j2 != j || !z2))) {
                                if (!z2) {
                                    j2 = -j2;
                                }
                                this.j = j2;
                                aVar.C(i2);
                                i4 = 16;
                                this.i = 16;
                            } else if (c != 2 || c == 4 || c == 7) {
                                this.k = i2;
                                i4 = 17;
                                this.i = 17;
                            } else {
                                i4 = 0;
                            }
                            if (i4 != 0) {
                                return i4;
                            }
                            if (P(aVar.a(j))) {
                                L("Expected value");
                                throw null;
                            }
                            M();
                            throw null;
                        }
                    }
                    i = 6;
                    str2 = "false";
                    str = "FALSE";
                }
                int length = str2.length();
                j = 0;
                int i7 = 1;
                while (true) {
                    if (i7 >= length) {
                        if (!c0350lj.i(length + 1) || !P(aVar.a(length))) {
                            aVar.C(length);
                            this.i = i;
                            break;
                        }
                    } else {
                        int i8 = i7 + 1;
                        if (c0350lj.i(i8) && ((cA = aVar.a(i7)) == str2.charAt(i7) || cA == str.charAt(i7))) {
                            i7 = i8;
                        }
                    }
                    i = 0;
                    break;
                }
                if (i != 0) {
                    return i;
                }
                boolean z3 = true;
                long j4 = j;
                c = 0;
                i2 = 0;
                boolean z4 = false;
                while (true) {
                    i3 = i2 + 1;
                    if (c0350lj.i(i3)) {
                        bA = aVar.a(i2);
                        if (bA != 43) {
                            if (bA != 69) {
                                c2 = 6;
                                if (c != 2) {
                                }
                                c = 5;
                                i2 = i3;
                            } else {
                                c2 = 6;
                                if (c != 2) {
                                }
                                c = 5;
                                i2 = i3;
                            }
                            if (i4 != 0) {
                                return i4;
                            }
                            if (P(aVar.a(j))) {
                                L("Expected value");
                                throw null;
                            }
                            M();
                            throw null;
                        }
                        c2 = 6;
                        if (c != 5) {
                            i4 = 0;
                            if (i4 != 0) {
                                return i4;
                            }
                            if (P(aVar.a(j))) {
                                L("Expected value");
                                throw null;
                            }
                            M();
                            throw null;
                        }
                        c = c2;
                        i2 = i3;
                    }
                    if (c != 2) {
                        if (c != 2) {
                        }
                        this.k = i2;
                        i4 = 17;
                        this.i = 17;
                    } else {
                        if (c != 2) {
                        }
                        this.k = i2;
                        i4 = 17;
                        this.i = 17;
                    }
                    if (i4 != 0) {
                        return i4;
                    }
                    if (P(aVar.a(j))) {
                        L("Expected value");
                        throw null;
                    }
                    M();
                    throw null;
                }
            }
            if (i6 == 1) {
                aVar.p();
                this.i = 4;
                return 4;
            }
        }
        if (i6 == 1 || i6 == 2) {
            M();
            throw null;
        }
        L("Unexpected value");
        throw null;
    }

    public final int O(String str, C0667x1 c0667x1) {
        int length = ((String[]) c0667x1.c).length;
        for (int i = 0; i < length; i++) {
            if (str.equals(((String[]) c0667x1.c)[i])) {
                this.i = 0;
                this.d[this.b - 1] = str;
                return i;
            }
        }
        return -1;
    }

    public final boolean P(int i) throws JsonEncodingException {
        if (i == 9 || i == 10 || i == 12 || i == 13 || i == 32) {
            return false;
        }
        if (i != 35) {
            if (i == 44) {
                return false;
            }
            if (i != 47 && i != 61) {
                if (i == 123 || i == 125 || i == 58) {
                    return false;
                }
                if (i != 59) {
                    switch (i) {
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
        M();
        throw null;
    }

    public final String Q() throws JsonEncodingException, EOFException {
        String strS;
        int iN = this.i;
        if (iN == 0) {
            iN = N();
        }
        if (iN == 14) {
            strS = T();
        } else if (iN == 13) {
            strS = S(n);
        } else if (iN == 12) {
            strS = S(m);
        } else {
            if (iN != 15) {
                throw new JsonDataException("Expected a name but was " + G() + " at path " + A());
            }
            strS = this.l;
        }
        this.i = 0;
        this.d[this.b - 1] = strS;
        return strS;
    }

    public final int R(boolean z) throws JsonEncodingException, EOFException {
        int i = 0;
        while (true) {
            int i2 = i + 1;
            C0350lj c0350lj = this.g;
            if (!c0350lj.i(i2)) {
                if (z) {
                    throw new EOFException("End of input");
                }
                return -1;
            }
            long j = i;
            okio.a aVar = this.h;
            byte bA = aVar.a(j);
            if (bA != 10 && bA != 32 && bA != 13 && bA != 9) {
                aVar.C(j);
                if (bA == 47) {
                    if (c0350lj.i(2L)) {
                        M();
                        throw null;
                    }
                } else if (bA == 35) {
                    M();
                    throw null;
                }
                return bA;
            }
            i = i2;
        }
    }

    public final String S(ByteString byteString) throws JsonEncodingException {
        StringBuilder sb = null;
        while (true) {
            long jA = this.g.a(byteString);
            if (jA == -1) {
                L("Unterminated string");
                throw null;
            }
            okio.a aVar = this.h;
            if (aVar.a(jA) != 92) {
                if (sb == null) {
                    String strB = aVar.B(jA, AbstractC0523rp.a);
                    aVar.p();
                    return strB;
                }
                sb.append(aVar.B(jA, AbstractC0523rp.a));
                aVar.p();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(aVar.B(jA, AbstractC0523rp.a));
            aVar.p();
            sb.append(U());
        }
    }

    public final String T() {
        long jA = this.g.a(o);
        okio.a aVar = this.h;
        aVar.getClass();
        if (jA != -1) {
            return aVar.B(jA, AbstractC0523rp.a);
        }
        try {
            return aVar.B(aVar.c, AbstractC0523rp.a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public final char U() throws JsonEncodingException, EOFException {
        int i;
        C0350lj c0350lj = this.g;
        if (!c0350lj.i(1L)) {
            L("Unterminated escape sequence");
            throw null;
        }
        okio.a aVar = this.h;
        byte bP = aVar.p();
        if (bP == 10 || bP == 34 || bP == 39 || bP == 47 || bP == 92) {
            return (char) bP;
        }
        if (bP == 98) {
            return '\b';
        }
        if (bP == 102) {
            return '\f';
        }
        if (bP == 110) {
            return '\n';
        }
        if (bP == 114) {
            return '\r';
        }
        if (bP == 116) {
            return '\t';
        }
        if (bP != 117) {
            L("Invalid escape sequence: \\" + ((char) bP));
            throw null;
        }
        if (!c0350lj.i(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + A());
        }
        char c = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            byte bA = aVar.a(i2);
            char c2 = (char) (c << 4);
            if (bA >= 48 && bA <= 57) {
                i = bA - 48;
            } else if (bA >= 97 && bA <= 102) {
                i = bA - 87;
            } else {
                if (bA < 65 || bA > 70) {
                    L("\\u".concat(aVar.B(4L, AbstractC0523rp.a)));
                    throw null;
                }
                i = bA - 55;
            }
            c = (char) (i + c2);
        }
        aVar.C(4L);
        return c;
    }

    public final void V(ByteString byteString) throws JsonEncodingException, EOFException {
        while (true) {
            long jA = this.g.a(byteString);
            if (jA == -1) {
                L("Unterminated string");
                throw null;
            }
            okio.a aVar = this.h;
            if (aVar.a(jA) != 92) {
                aVar.C(jA + 1);
                return;
            } else {
                aVar.C(jA + 1);
                U();
            }
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void a() throws JsonEncodingException, EOFException {
        int iN = this.i;
        if (iN == 0) {
            iN = N();
        }
        if (iN == 3) {
            H(1);
            this.e[this.b - 1] = 0;
            this.i = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_ARRAY but was " + G() + " at path " + A());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void b() throws JsonEncodingException, EOFException {
        int iN = this.i;
        if (iN == 0) {
            iN = N();
        }
        if (iN == 1) {
            H(3);
            this.i = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_OBJECT but was " + G() + " at path " + A());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.i = 0;
        this.c[0] = 8;
        this.b = 1;
        okio.a aVar = this.h;
        aVar.getClass();
        try {
            aVar.C(aVar.c);
            this.g.close();
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void m() throws JsonEncodingException, EOFException {
        int iN = this.i;
        if (iN == 0) {
            iN = N();
        }
        if (iN != 4) {
            throw new JsonDataException("Expected END_ARRAY but was " + G() + " at path " + A());
        }
        int i = this.b;
        this.b = i - 1;
        int[] iArr = this.e;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.i = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void p() throws JsonEncodingException, EOFException {
        int iN = this.i;
        if (iN == 0) {
            iN = N();
        }
        if (iN != 2) {
            throw new JsonDataException("Expected END_OBJECT but was " + G() + " at path " + A());
        }
        int i = this.b;
        int i2 = i - 1;
        this.b = i2;
        this.d[i2] = null;
        int[] iArr = this.e;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.i = 0;
    }

    public final String toString() {
        return "JsonReader(" + this.g + ")";
    }
}
