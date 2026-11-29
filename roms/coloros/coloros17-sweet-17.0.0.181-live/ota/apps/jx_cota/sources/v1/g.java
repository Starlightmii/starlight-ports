package v1;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Calendar;
import java.util.Date;
import java.util.Properties;
import java.util.SimpleTimeZone;
import java.util.TimeZone;
import okhttp3.internal.http2.Settings;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;

/* JADX INFO: loaded from: classes.dex */
public final class g extends e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f9763q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f9764r;

    public g(String str) {
        this(str, s1.a.f8772f);
    }

    public static boolean x0(String str, int i7, char[] cArr) {
        int length = cArr.length;
        if (length + i7 > str.length()) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (cArr[i10] != str.charAt(i7 + i10)) {
                return false;
            }
        }
        return true;
    }

    public static boolean y0(char c5, char c10, char c11, char c12, char c13, char c14, int i7, int i10) {
        if (c5 >= '0' && c5 <= '9' && c10 >= '0' && c10 <= '9' && c11 >= '0' && c11 <= '9' && c12 >= '0' && c12 <= '9') {
            if (c13 == '0') {
                if (c14 < '1' || c14 > '9') {
                    return false;
                }
            } else if (c13 != '1' || (c14 != '0' && c14 != '1' && c14 != '2')) {
                return false;
            }
            if (i7 == 48) {
                return i10 >= 49 && i10 <= 57;
            }
            if (i7 != 49 && i7 != 50) {
                return i7 == 51 && (i10 == 48 || i10 == 49);
            }
            if (i10 >= 48 && i10 <= 57) {
                return true;
            }
        }
        return false;
    }

    public static boolean z0(char c5, char c10, char c11, char c12, char c13, char c14) {
        if (c5 == '0') {
            if (c10 < '0' || c10 > '9') {
                return false;
            }
        } else if (c5 == '1') {
            if (c10 < '0' || c10 > '9') {
                return false;
            }
        } else if (c5 != '2' || c10 < '0' || c10 > '4') {
            return false;
        }
        if (c11 < '0' || c11 > '5') {
            if (c11 != '6' || c12 != '0') {
                return false;
            }
        } else if (c12 < '0' || c12 > '9') {
            return false;
        }
        if (c13 < '0' || c13 > '5') {
            return c13 == '6' && c14 == '0';
        }
        return c14 >= '0' && c14 <= '9';
    }

    public final boolean A0(int i7, boolean z10) {
        char c5;
        char c10;
        char c11;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        char c12;
        char cJ;
        char c13;
        char c14;
        char c15;
        int iH;
        char c16;
        int i15;
        int i16;
        int i17;
        char cJ2;
        char c17;
        char c18;
        char c19;
        int i18;
        int i19;
        char cB;
        char cB2;
        char cB3;
        char cJ3;
        if (i7 < 8) {
            return false;
        }
        char cJ4 = j(this.f9754e);
        char cJ5 = j(this.f9754e + 1);
        char cJ6 = j(this.f9754e + 2);
        char cJ7 = j(this.f9754e + 3);
        char cJ8 = j(this.f9754e + 4);
        char cJ9 = j(this.f9754e + 5);
        char cJ10 = j(this.f9754e + 6);
        char cJ11 = j(this.f9754e + 7);
        if (!z10 && i7 > 13) {
            char cJ12 = j((this.f9754e + i7) - 1);
            char cJ13 = j((this.f9754e + i7) - 2);
            if (cJ4 == '/' && cJ5 == 'D' && cJ6 == 'a' && cJ7 == 't' && cJ8 == 'e' && cJ9 == '(' && cJ12 == '/' && cJ13 == ')') {
                int i20 = -1;
                for (int i21 = 6; i21 < i7; i21++) {
                    char cJ14 = j(this.f9754e + i21);
                    if (cJ14 != '+') {
                        if (cJ14 < '0' || cJ14 > '9') {
                            break;
                        }
                    } else {
                        i20 = i21;
                    }
                }
                if (i20 == -1) {
                    return false;
                }
                int i22 = this.f9754e;
                int i23 = i22 + 6;
                long j = Long.parseLong(t0(i23, (i22 + i20) - i23));
                Calendar calendar = Calendar.getInstance(this.f9759k, this.f9760l);
                this.j = calendar;
                calendar.setTimeInMillis(j);
                this.f9751a = 5;
                return true;
            }
        }
        char c20 = ' ';
        if (i7 == 8 || i7 == 14 || ((i7 == 16 && ((cJ3 = j(this.f9754e + 10)) == 'T' || cJ3 == ' ')) || (i7 == 17 && j(this.f9754e + 6) != '-'))) {
            if (z10) {
                return false;
            }
            char cJ15 = j(this.f9754e + 8);
            boolean z11 = cJ8 == '-' && cJ11 == '-';
            boolean z12 = z11 && i7 == 16;
            boolean z13 = z11 && i7 == 17;
            if (z13 || z12) {
                cJ4 = cJ4;
                cJ11 = j(this.f9754e + 9);
                c5 = cJ9;
                cJ9 = cJ10;
                c10 = cJ15;
                c20 = ' ';
                c11 = '0';
                i10 = 13;
            } else {
                if (cJ8 == '-' && cJ10 == '-') {
                    c5 = '0';
                    c10 = '0';
                    c11 = '0';
                } else {
                    c5 = cJ8;
                    c10 = cJ10;
                    c11 = '0';
                }
                i10 = 13;
            }
            char c21 = c5;
            char c22 = cJ9;
            char c23 = c10;
            char c24 = cJ11;
            if (!y0(cJ4, cJ5, cJ6, cJ7, c5, cJ9, c10, cJ11)) {
                return false;
            }
            char c25 = c11;
            char c26 = c20;
            char c27 = cJ4;
            int i24 = i10;
            E0(c27, cJ5, cJ6, cJ7, c21, c22, c23, c24);
            if (i7 != 8) {
                char cJ16 = j(this.f9754e + 9);
                char cJ17 = j(this.f9754e + 10);
                char cJ18 = j(this.f9754e + 11);
                char cJ19 = j(this.f9754e + 12);
                char cJ20 = j(this.f9754e + i24);
                if ((z13 && cJ17 == 'T' && cJ20 == ':' && j(this.f9754e + 16) == 'Z') || (z12 && ((cJ17 == c26 || cJ17 == 'T') && cJ20 == ':'))) {
                    cJ17 = j(this.f9754e + 14);
                    cJ = j(this.f9754e + 15);
                    c15 = cJ18;
                    c12 = cJ19;
                    c14 = c25;
                    c13 = c14;
                } else {
                    c12 = cJ16;
                    cJ = cJ18;
                    c13 = cJ20;
                    c14 = cJ19;
                    c15 = cJ15;
                }
                char c28 = cJ17;
                char c29 = c15;
                char c30 = c12;
                char c31 = cJ;
                char c32 = c14;
                char c33 = c13;
                if (!z0(c15, c12, c28, cJ, c14, c13)) {
                    return false;
                }
                if (i7 != 17 || z13) {
                    iH = 0;
                } else {
                    char cJ21 = j(this.f9754e + 14);
                    char cJ22 = j(this.f9754e + 15);
                    char cJ23 = j(this.f9754e + 16);
                    if (cJ21 < c25 || cJ21 > '9' || cJ22 < c25 || cJ22 > '9' || cJ23 < c25 || cJ23 > '9') {
                        return false;
                    }
                    iH = (cJ23 - c25) + a0.c.h(cJ22, c25, 10, (cJ21 - c25) * 100);
                }
                int i25 = (c30 - '0') + ((c29 - '0') * 10);
                i12 = (c31 - '0') + ((c28 - '0') * 10);
                i13 = (c33 - '0') + ((c32 - '0') * 10);
                int i26 = iH;
                i14 = i25;
                i11 = i26;
            } else {
                i11 = 0;
                i12 = 0;
                i13 = 0;
                i14 = 0;
            }
            this.j.set(11, i14);
            this.j.set(12, i12);
            this.j.set(i24, i13);
            this.j.set(14, i11);
            this.f9751a = 5;
            return true;
        }
        if (i7 < 9) {
            return false;
        }
        cJ11 = j(this.f9754e + 8);
        char cJ24 = j(this.f9754e + 9);
        if ((cJ8 == '-' && cJ11 == '-') || (cJ8 == '/' && cJ11 == '/')) {
            if (cJ24 == ' ') {
                cJ4 = cJ4;
                cJ6 = cJ6;
                cJ7 = cJ7;
                c16 = cJ9;
                cJ11 = cJ11;
                cJ9 = cJ10;
                cJ5 = cJ5;
                i15 = 9;
                cJ11 = '0';
            } else {
                cJ4 = cJ4;
                cJ6 = cJ6;
                cJ7 = cJ7;
                c16 = cJ9;
                cJ11 = cJ11;
                cJ9 = cJ10;
                cJ11 = cJ24;
                cJ5 = cJ5;
                i15 = 10;
            }
        } else if (cJ8 == '-' && cJ10 == '-') {
            if (cJ11 == ' ') {
                i15 = 8;
                c16 = '0';
                cJ11 = '0';
            } else {
                i15 = 9;
                c16 = '0';
            }
        } else if ((cJ6 == '.' && cJ9 == '.') || (cJ6 == '-' && cJ9 == '-')) {
            cJ11 = cJ4;
            cJ9 = cJ8;
            c16 = cJ7;
            cJ5 = cJ11;
            cJ6 = cJ11;
            cJ4 = cJ10;
            cJ7 = cJ24;
            cJ11 = cJ5;
            i15 = 10;
        } else if (cJ11 == 'T') {
            cJ4 = cJ4;
            c16 = cJ8;
            cJ6 = cJ6;
            cJ7 = cJ7;
            cJ11 = cJ11;
            cJ9 = cJ9;
            cJ11 = cJ10;
            cJ5 = cJ5;
            i15 = 8;
        } else {
            if (cJ8 != 24180 && cJ8 != 45380) {
                return false;
            }
            if (cJ11 != 26376 && cJ11 != 50900) {
                if (cJ10 != 26376 && cJ10 != 50900) {
                    return false;
                }
                if (cJ11 == 26085 || cJ11 == 51068) {
                    i15 = 10;
                    c16 = '0';
                    cJ11 = '0';
                } else {
                    if (cJ24 != 26085 && cJ24 != 51068) {
                        return false;
                    }
                    i15 = 10;
                    c16 = '0';
                }
            } else if (cJ24 == 26085 || cJ24 == 51068) {
                cJ4 = cJ4;
                cJ6 = cJ6;
                cJ7 = cJ7;
                c16 = cJ9;
                cJ11 = cJ11;
                cJ9 = cJ10;
                cJ5 = cJ5;
                i15 = 10;
                cJ11 = '0';
            } else {
                if (j(this.f9754e + 10) != 26085 && j(this.f9754e + 10) != 51068) {
                    return false;
                }
                cJ4 = cJ4;
                cJ6 = cJ6;
                cJ7 = cJ7;
                c16 = cJ9;
                cJ11 = cJ11;
                cJ9 = cJ10;
                cJ11 = cJ24;
                cJ5 = cJ5;
                i15 = 11;
            }
        }
        char c34 = cJ4;
        char c35 = cJ5;
        char c36 = cJ6;
        char c37 = cJ7;
        char c38 = c16;
        char c39 = cJ9;
        char c40 = cJ11;
        char c41 = cJ11;
        if (!y0(cJ4, cJ5, cJ6, cJ7, c16, cJ9, cJ11, cJ11)) {
            return false;
        }
        E0(c34, c35, c36, c37, c38, c39, c40, c41);
        char cJ25 = j(this.f9754e + i15);
        if (cJ25 == 'T' && i7 == 16 && i15 == 8 && j(this.f9754e + 15) == 'Z') {
            char cB4 = okio.a.b(this.f9754e, i15, 1, this);
            char cB5 = okio.a.b(this.f9754e, i15, 2, this);
            char cB6 = okio.a.b(this.f9754e, i15, 3, this);
            char cB7 = okio.a.b(this.f9754e, i15, 4, this);
            char cB8 = okio.a.b(this.f9754e, i15, 5, this);
            char cB9 = okio.a.b(this.f9754e, i15, 6, this);
            if (!z0(cB4, cB5, cB6, cB7, cB8, cB9)) {
                return false;
            }
            F0(cB4, cB5, cB6, cB7, cB8, cB9);
            this.j.set(14, 0);
            if (this.j.getTimeZone().getRawOffset() != 0) {
                String[] availableIDs = TimeZone.getAvailableIDs(0);
                if (availableIDs.length > 0) {
                    this.j.setTimeZone(TimeZone.getTimeZone(availableIDs[0]));
                }
            }
            this.f9751a = 5;
            return true;
        }
        if (cJ25 != 'T' && (cJ25 != ' ' || z10)) {
            if (cJ25 == '\"' || cJ25 == 26 || cJ25 == 26085 || cJ25 == 51068) {
                this.j.set(11, 0);
                this.j.set(12, 0);
                this.j.set(13, 0);
                this.j.set(14, 0);
                int i27 = this.f9754e + i15;
                this.f9754e = i27;
                this.d = j(i27);
                this.f9751a = 5;
                return true;
            }
            if (cJ25 != '+' && cJ25 != '-') {
                return false;
            }
            if (this.f9764r != i15 + 6 || okio.a.b(this.f9754e, i15, 3, this) != ':' || okio.a.b(this.f9754e, i15, 4, this) != '0' || okio.a.b(this.f9754e, i15, 5, this) != '0') {
                return false;
            }
            F0('0', '0', '0', '0', '0', '0');
            this.j.set(14, 0);
            G0(cJ25, okio.a.b(this.f9754e, i15, 1, this), okio.a.b(this.f9754e, i15, 2, this), '0', '0');
            return true;
        }
        if (i7 < i15 + 9 || okio.a.b(this.f9754e, i15, 3, this) != ':' || okio.a.b(this.f9754e, i15, 6, this) != ':') {
            return false;
        }
        char cB10 = okio.a.b(this.f9754e, i15, 1, this);
        char cB11 = okio.a.b(this.f9754e, i15, 2, this);
        char cB12 = okio.a.b(this.f9754e, i15, 4, this);
        char cB13 = okio.a.b(this.f9754e, i15, 5, this);
        char cB14 = okio.a.b(this.f9754e, i15, 7, this);
        char cB15 = okio.a.b(this.f9754e, i15, 8, this);
        if (!z0(cB10, cB11, cB12, cB13, cB14, cB15)) {
            return false;
        }
        F0(cB10, cB11, cB12, cB13, cB14, cB15);
        if (okio.a.b(this.f9754e, i15, 9, this) == '.') {
            int i28 = i15 + 11;
            if (i7 < i28 || (cB = okio.a.b(this.f9754e, i15, 10, this)) < '0' || cB > '9') {
                return false;
            }
            i17 = cB - '0';
            if (i7 <= i28 || (cB3 = okio.a.b(this.f9754e, i15, 11, this)) < '0' || cB3 > '9') {
                i16 = 1;
            } else {
                i17 = (cB3 - '0') + (i17 * 10);
                i16 = 2;
            }
            if (i16 == 2 && (cB2 = okio.a.b(this.f9754e, i15, 12, this)) >= '0' && cB2 <= '9') {
                i17 = (cB2 - '0') + (i17 * 10);
                i16 = 3;
            }
        } else {
            i16 = -1;
            i17 = 0;
        }
        this.j.set(14, i17);
        char cJ26 = j(this.f9754e + i15 + 10 + i16);
        if (cJ26 == ' ') {
            i16++;
            cJ26 = j(this.f9754e + i15 + 10 + i16);
        }
        int i29 = i16;
        char c42 = cJ26;
        if (c42 == '+' || c42 == '-') {
            char cJ27 = j(this.f9754e + i15 + 10 + i29 + 1);
            if (cJ27 < '0' || cJ27 > '1' || (cJ2 = j(this.f9754e + i15 + 10 + i29 + 2)) < '0' || cJ2 > '9') {
                return false;
            }
            char cJ28 = j(this.f9754e + i15 + 10 + i29 + 3);
            if (cJ28 == ':') {
                char cJ29 = j(this.f9754e + i15 + 10 + i29 + 4);
                char cJ30 = j(this.f9754e + i15 + 10 + i29 + 5);
                if (cJ29 == '4' && cJ30 == '5') {
                    if (cJ27 != '1' || (cJ2 != '2' && cJ2 != '3')) {
                        if (cJ27 != '0') {
                            return false;
                        }
                        if (cJ2 != '5' && cJ2 != '8') {
                            return false;
                        }
                    }
                } else if ((cJ29 != '0' && cJ29 != '3') || cJ30 != '0') {
                    return false;
                }
                c17 = cJ2;
                c18 = cJ29;
                c19 = cJ30;
                i18 = 6;
            } else {
                if (cJ28 == '0') {
                    char cJ31 = j(this.f9754e + i15 + 10 + i29 + 4);
                    if (cJ31 != '0' && cJ31 != '3') {
                        return false;
                    }
                    c18 = cJ31;
                    c17 = cJ2;
                } else if (cJ28 == '3' && j(this.f9754e + i15 + 10 + i29 + 4) == '0') {
                    c17 = cJ2;
                    c18 = '3';
                } else if (cJ28 == '4' && j(this.f9754e + i15 + 10 + i29 + 4) == '5') {
                    c17 = cJ2;
                    c18 = '4';
                    i18 = 5;
                    c19 = '5';
                } else {
                    c17 = cJ2;
                    c18 = '0';
                    c19 = '0';
                    i18 = 3;
                }
                c19 = '0';
                i18 = 5;
            }
            G0(c42, cJ27, c17, c18, c19);
            i19 = i18;
        } else if (c42 == 'Z') {
            if (this.j.getTimeZone().getRawOffset() != 0) {
                String[] availableIDs2 = TimeZone.getAvailableIDs(0);
                if (availableIDs2.length > 0) {
                    this.j.setTimeZone(TimeZone.getTimeZone(availableIDs2[0]));
                }
            }
            i19 = 1;
        } else {
            i19 = 0;
        }
        int i30 = i15 + 10 + i29 + i19;
        char cJ32 = j(this.f9754e + i30);
        if (cJ32 != 26 && cJ32 != '\"') {
            return false;
        }
        int i31 = this.f9754e + i30;
        this.f9754e = i31;
        this.d = j(i31);
        this.f9751a = 5;
        return true;
    }

    public final boolean B0(boolean z10) {
        return A0(this.f9764r - this.f9754e, z10);
    }

    public final int C0(char c5) {
        int i7;
        char cJ;
        this.f9761m = 0;
        int i10 = this.f9754e;
        int i11 = i10 + 1;
        char cJ2 = j(i10);
        while (e.L(cJ2)) {
            cJ2 = j(i11);
            i11++;
        }
        boolean z10 = cJ2 == '\"';
        if (z10) {
            cJ2 = j(i11);
            i11++;
        }
        boolean z11 = cJ2 == '-';
        if (z11) {
            cJ2 = j(i11);
            i11++;
        }
        if (cJ2 < '0' || cJ2 > '9') {
            if (cJ2 == 'n') {
                int i12 = i11 + 1;
                if (j(i11) == 'u') {
                    int i13 = i11 + 2;
                    if (j(i12) == 'l') {
                        int i14 = i11 + 3;
                        if (j(i13) == 'l') {
                            this.f9761m = 5;
                            int i15 = i11 + 4;
                            char cJ3 = j(i14);
                            if (z10 && cJ3 == '\"') {
                                cJ3 = j(i15);
                                i15 = i11 + 5;
                            }
                            while (cJ3 != ',') {
                                if (cJ3 == ']') {
                                    this.f9754e = i15;
                                    this.d = j(i15);
                                    this.f9761m = 5;
                                    this.f9751a = 15;
                                    return 0;
                                }
                                if (!e.L(cJ3)) {
                                    this.f9761m = -1;
                                    return 0;
                                }
                                char cJ4 = j(i15);
                                i15++;
                                cJ3 = cJ4;
                            }
                            this.f9754e = i15;
                            this.d = j(i15);
                            this.f9761m = 5;
                            this.f9751a = 16;
                            return 0;
                        }
                    }
                }
            }
            this.f9761m = -1;
            return 0;
        }
        int i16 = cJ2 - '0';
        while (true) {
            i7 = i11 + 1;
            cJ = j(i11);
            if (cJ < '0' || cJ > '9') {
                break;
            }
            int i17 = i16 * 10;
            if (i17 < i16) {
                throw new s1.d("parseInt error : " + t0(i10, i11));
            }
            i16 = (cJ - '0') + i17;
            i11 = i7;
        }
        if (cJ == '.') {
            this.f9761m = -1;
            return 0;
        }
        if (z10) {
            if (cJ != '\"') {
                this.f9761m = -1;
                return 0;
            }
            cJ = j(i7);
            i7 = i11 + 2;
        }
        if (i16 < 0) {
            this.f9761m = -1;
            return 0;
        }
        while (cJ != c5) {
            if (!e.L(cJ)) {
                this.f9761m = -1;
                if (z11) {
                    return -i16;
                }
                return i16;
            }
            cJ = j(i7);
            i7++;
        }
        this.f9754e = i7;
        this.d = j(i7);
        this.f9761m = 3;
        this.f9751a = 16;
        if (z11) {
            return -i16;
        }
        return i16;
    }

    public final long D0(char c5) {
        int i7;
        char cJ;
        this.f9761m = 0;
        int i10 = this.f9754e;
        int i11 = i10 + 1;
        char cJ2 = j(i10);
        boolean z10 = cJ2 == '\"';
        if (z10) {
            cJ2 = j(i11);
            i11 = i10 + 2;
        }
        boolean z11 = cJ2 == '-';
        if (z11) {
            cJ2 = j(i11);
            i11++;
        }
        if (cJ2 >= '0' && cJ2 <= '9') {
            long j = cJ2 - '0';
            while (true) {
                i7 = i11 + 1;
                cJ = j(i11);
                if (cJ < '0' || cJ > '9') {
                    break;
                }
                j = (j * 10) + ((long) (cJ - '0'));
                i11 = i7;
            }
            if (cJ == '.') {
                this.f9761m = -1;
                return 0L;
            }
            if (z10) {
                if (cJ != '\"') {
                    this.f9761m = -1;
                    return 0L;
                }
                cJ = j(i7);
                i7 = i11 + 2;
            }
            if (j < 0 && (j != Long.MIN_VALUE || !z11)) {
                this.f9761m = -1;
                return 0L;
            }
            while (cJ != c5) {
                if (!e.L(cJ)) {
                    this.f9761m = -1;
                    return j;
                }
                cJ = j(i7);
                i7++;
            }
            this.f9754e = i7;
            this.d = j(i7);
            this.f9761m = 3;
            this.f9751a = 16;
            return z11 ? -j : j;
        }
        if (cJ2 == 'n') {
            int i12 = i11 + 1;
            if (j(i11) == 'u') {
                int i13 = i11 + 2;
                if (j(i12) == 'l') {
                    int i14 = i11 + 3;
                    if (j(i13) == 'l') {
                        this.f9761m = 5;
                        int i15 = i11 + 4;
                        char cJ3 = j(i14);
                        if (z10 && cJ3 == '\"') {
                            cJ3 = j(i15);
                            i15 = i11 + 5;
                        }
                        while (cJ3 != ',') {
                            if (cJ3 == ']') {
                                this.f9754e = i15;
                                this.d = j(i15);
                                this.f9761m = 5;
                                this.f9751a = 15;
                                return 0L;
                            }
                            if (!e.L(cJ3)) {
                                this.f9761m = -1;
                                return 0L;
                            }
                            char cJ4 = j(i15);
                            i15++;
                            cJ3 = cJ4;
                        }
                        this.f9754e = i15;
                        this.d = j(i15);
                        this.f9761m = 5;
                        this.f9751a = 16;
                        return 0L;
                    }
                }
            }
        }
        this.f9761m = -1;
        return 0L;
    }

    public final void E0(char c5, char c10, char c11, char c12, char c13, char c14, char c15, char c16) {
        Calendar calendar = Calendar.getInstance(this.f9759k, this.f9760l);
        this.j = calendar;
        calendar.set(1, (c12 - '0') + a0.c.h(c11, 48, 10, a0.c.h(c10, 48, 100, (c5 - '0') * TarArchiveEntry.MILLIS_PER_SECOND)));
        Calendar calendar2 = this.j;
        calendar2.set(2, ((c14 - '0') + ((c13 - '0') * 10)) - 1);
        Calendar calendar3 = this.j;
        calendar3.set(5, (c16 - '0') + ((c15 - '0') * 10));
    }

    @Override // v1.e
    public final String F() {
        String str;
        StringBuilder sb = new StringBuilder();
        int i7 = 1;
        int i10 = 1;
        int i11 = 0;
        while (true) {
            int i12 = this.f9754e;
            str = this.f9763q;
            if (i11 >= i12) {
                break;
            }
            if (str.charAt(i11) == '\n') {
                i7++;
                i10 = 1;
            }
            i11++;
            i10++;
        }
        sb.append("pos ");
        okio.a.t(sb, this.f9754e, ", line ", i7, ", column ");
        sb.append(i10);
        if (str.length() < 65535) {
            sb.append(str);
        } else {
            sb.append(str.substring(0, Settings.DEFAULT_INITIAL_WINDOW_SIZE));
        }
        return sb.toString();
    }

    public final void F0(char c5, char c10, char c11, char c12, char c13, char c14) {
        this.j.set(11, (c10 - '0') + ((c5 - '0') * 10));
        this.j.set(12, (c12 - '0') + ((c11 - '0') * 10));
        this.j.set(13, (c14 - '0') + ((c13 - '0') * 10));
    }

    public final void G0(char c5, char c10, char c11, char c12, char c13) {
        int i7 = (((c13 - '0') + ((c12 - '0') * 10)) * 60000) + (((c11 - '0') + ((c10 - '0') * 10)) * 3600000);
        if (c5 == '-') {
            i7 = -i7;
        }
        if (this.j.getTimeZone().getRawOffset() != i7) {
            this.j.setTimeZone(new SimpleTimeZone(i7, Integer.toString(i7)));
        }
    }

    @Override // v1.e
    public final boolean I() {
        int i7 = this.f9754e;
        int i10 = this.f9764r;
        return i7 == i10 || (this.d == 26 && i7 + 1 >= i10);
    }

    @Override // v1.e
    public final char O() {
        int i7 = this.f9754e + 1;
        this.f9754e = i7;
        char cCharAt = i7 >= this.f9764r ? (char) 26 : this.f9763q.charAt(i7);
        this.d = cCharAt;
        return cCharAt;
    }

    @Override // v1.e
    public final String T() {
        char cJ = j((this.f9757h + this.f9756g) - 1);
        int i7 = this.f9756g;
        if (cJ == 'L' || cJ == 'S' || cJ == 'B' || cJ == 'F' || cJ == 'D') {
            i7--;
        }
        return t0(this.f9757h, i7);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0165  */
    /* JADX WARN: Code duplicated, block: B:104:0x016b A[LOOP:0: B:78:0x00ed->B:104:0x016b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x0176 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0104  */
    /* JADX WARN: Code duplicated, block: B:87:0x0121  */
    /* JADX WARN: Code duplicated, block: B:90:0x0135 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0147  */
    /* JADX WARN: Code duplicated, block: B:97:0x0152  */
    /* JADX WARN: Code duplicated, block: B:99:0x0158 A[LOOP:1: B:85:0x0111->B:99:0x0158, LOOP_END] */
    @Override // v1.e
    public final boolean Y(char[] cArr) {
        char cJ;
        boolean z10;
        char cJ2;
        this.f9761m = 0;
        if (!x0(this.f9763q, this.f9754e, cArr)) {
            this.f9761m = -2;
            return false;
        }
        int i7 = this.f9754e;
        int length = cArr.length + i7;
        int i10 = length + 1;
        char cJ3 = j(length);
        boolean z11 = cJ3 == '\"';
        if (z11) {
            cJ3 = j(i10);
            i10 = length + 2;
        }
        if (cJ3 != 't') {
            if (cJ3 == 'f') {
                int i11 = i10 + 1;
                if (j(i10) != 'a') {
                    this.f9761m = -1;
                    return false;
                }
                int i12 = i10 + 2;
                if (j(i11) != 'l') {
                    this.f9761m = -1;
                    return false;
                }
                int i13 = i10 + 3;
                if (j(i12) != 's') {
                    this.f9761m = -1;
                    return false;
                }
                int i14 = i10 + 4;
                if (j(i13) != 'e') {
                    this.f9761m = -1;
                    return false;
                }
                if (z11) {
                    int i15 = i10 + 5;
                    if (j(i14) != '\"') {
                        this.f9761m = -1;
                        return false;
                    }
                    i14 = i15;
                }
                this.f9754e = i14;
                cJ = j(i14);
            } else if (cJ3 == '1') {
                if (z11) {
                    int i16 = i10 + 1;
                    if (j(i10) != '\"') {
                        this.f9761m = -1;
                        return false;
                    }
                    i10 = i16;
                }
                this.f9754e = i10;
                cJ = j(i10);
            } else {
                if (cJ3 != '0') {
                    this.f9761m = -1;
                    return false;
                }
                if (z11) {
                    int i17 = i10 + 1;
                    if (j(i10) != '\"') {
                        this.f9761m = -1;
                        return false;
                    }
                    i10 = i17;
                }
                this.f9754e = i10;
                cJ = j(i10);
            }
            z10 = false;
            while (cJ != ',') {
                if (cJ == '}') {
                    int i18 = this.f9754e + 1;
                    this.f9754e = i18;
                    cJ2 = j(i18);
                    while (cJ2 != ',') {
                        if (cJ2 == ']') {
                            this.f9751a = 15;
                            int i19 = this.f9754e + 1;
                            this.f9754e = i19;
                            this.d = j(i19);
                        } else if (cJ2 == '}') {
                            this.f9751a = 13;
                            int i20 = this.f9754e + 1;
                            this.f9754e = i20;
                            this.d = j(i20);
                        } else if (cJ2 == 26) {
                            this.f9751a = 20;
                        } else {
                            if (e.L(cJ2)) {
                                this.f9761m = -1;
                                return false;
                            }
                            int i21 = this.f9754e + 1;
                            this.f9754e = i21;
                            cJ2 = j(i21);
                        }
                        this.f9761m = 4;
                        return z10;
                    }
                    this.f9751a = 16;
                    int i22 = this.f9754e + 1;
                    this.f9754e = i22;
                    this.d = j(i22);
                    this.f9761m = 4;
                    return z10;
                }
                if (e.L(cJ)) {
                    this.f9754e = i7;
                    j(i7);
                    this.f9761m = -1;
                    return false;
                }
                int i23 = this.f9754e + 1;
                this.f9754e = i23;
                cJ = j(i23);
            }
            int i24 = this.f9754e + 1;
            this.f9754e = i24;
            this.d = j(i24);
            this.f9761m = 3;
            this.f9751a = 16;
            return z10;
        }
        int i25 = i10 + 1;
        if (j(i10) != 'r') {
            this.f9761m = -1;
            return false;
        }
        int i26 = i10 + 2;
        if (j(i25) != 'u') {
            this.f9761m = -1;
            return false;
        }
        int i27 = i10 + 3;
        if (j(i26) != 'e') {
            this.f9761m = -1;
            return false;
        }
        if (z11) {
            int i28 = i10 + 4;
            if (j(i27) != '\"') {
                this.f9761m = -1;
                return false;
            }
            i27 = i28;
        }
        this.f9754e = i27;
        cJ = j(i27);
        z10 = true;
        while (cJ != ',') {
            if (cJ == '}') {
                int i110 = this.f9754e + 1;
                this.f9754e = i110;
                cJ2 = j(i110);
                while (cJ2 != ',') {
                    if (cJ2 == ']') {
                        this.f9751a = 15;
                        int i111 = this.f9754e + 1;
                        this.f9754e = i111;
                        this.d = j(i111);
                    } else if (cJ2 == '}') {
                        this.f9751a = 13;
                        int i29 = this.f9754e + 1;
                        this.f9754e = i29;
                        this.d = j(i29);
                    } else if (cJ2 == 26) {
                        this.f9751a = 20;
                    } else {
                        if (e.L(cJ2)) {
                            this.f9761m = -1;
                            return false;
                        }
                        int i210 = this.f9754e + 1;
                        this.f9754e = i210;
                        cJ2 = j(i210);
                    }
                    this.f9761m = 4;
                    return z10;
                }
                this.f9751a = 16;
                int i211 = this.f9754e + 1;
                this.f9754e = i211;
                this.d = j(i211);
                this.f9761m = 4;
                return z10;
            }
            if (e.L(cJ)) {
                this.f9754e = i7;
                j(i7);
                this.f9761m = -1;
                return false;
            }
            int i212 = this.f9754e + 1;
            this.f9754e = i212;
            cJ = j(i212);
        }
        int i213 = this.f9754e + 1;
        this.f9754e = i213;
        this.d = j(i213);
        this.f9761m = 3;
        this.f9751a = 16;
        return z10;
    }

    @Override // v1.e
    public final Date Z(char[] cArr) {
        Date date;
        long j;
        char cJ;
        long j3;
        Date date2;
        char cJ2;
        boolean z10 = false;
        this.f9761m = 0;
        int i7 = this.f9754e;
        char c5 = this.d;
        String str = this.f9763q;
        Date date3 = null;
        if (!x0(str, i7, cArr)) {
            this.f9761m = -2;
            return null;
        }
        int length = this.f9754e + cArr.length;
        int i10 = length + 1;
        char cJ3 = j(length);
        boolean z11 = true;
        if (cJ3 == '\"') {
            int iIndexOf = str.indexOf(34, i10);
            if (iIndexOf == -1) {
                throw new s1.d("unclosed str");
            }
            this.f9754e = i10;
            if (!A0(iIndexOf - i10, false)) {
                this.f9754e = i7;
                this.f9761m = -1;
                return null;
            }
            date2 = this.j.getTime();
            cJ2 = j(iIndexOf + 1);
            this.f9754e = i7;
            while (cJ2 != ',' && cJ2 != '}') {
                if (!e.L(cJ2)) {
                    this.f9761m = -1;
                    return null;
                }
                int i11 = iIndexOf + 1;
                char cJ4 = j(iIndexOf + 2);
                iIndexOf = i11;
                cJ2 = cJ4;
            }
            this.f9754e = iIndexOf + 1;
            this.d = cJ2;
            date = null;
        } else {
            char c10 = '0';
            if (cJ3 != '-' && (cJ3 < '0' || cJ3 > '9')) {
                this.f9761m = -1;
                return null;
            }
            if (cJ3 == '-') {
                cJ3 = j(i10);
                i10 = length + 2;
                z10 = true;
            }
            if (cJ3 < '0' || cJ3 > '9') {
                date = null;
                j = 0;
                cJ = cJ3;
                j3 = 0;
            } else {
                j = 0;
                j3 = cJ3 - '0';
                while (true) {
                    int i12 = i10 + 1;
                    date = date3;
                    cJ = j(i10);
                    if (cJ < c10 || cJ > '9') {
                        break;
                    }
                    j3 = (j3 * 10) + ((long) (cJ - '0'));
                    z11 = z11;
                    i10 = i12;
                    date3 = date;
                    c10 = '0';
                }
                if (cJ == ',' || cJ == '}') {
                    this.f9754e = i10;
                }
            }
            if (j3 < j) {
                this.f9761m = -1;
                return date;
            }
            if (z10) {
                j3 = -j3;
            }
            date2 = new Date(j3);
            cJ2 = cJ;
        }
        if (cJ2 == ',') {
            int i13 = this.f9754e + 1;
            this.f9754e = i13;
            this.d = j(i13);
            this.f9761m = 3;
            this.f9751a = 16;
            return date2;
        }
        int i14 = this.f9754e + 1;
        this.f9754e = i14;
        char cJ5 = j(i14);
        if (cJ5 == ',') {
            this.f9751a = 16;
            int i15 = this.f9754e + 1;
            this.f9754e = i15;
            this.d = j(i15);
        } else if (cJ5 == ']') {
            this.f9751a = 15;
            int i16 = this.f9754e + 1;
            this.f9754e = i16;
            this.d = j(i16);
        } else if (cJ5 == '}') {
            this.f9751a = 13;
            int i17 = this.f9754e + 1;
            this.f9754e = i17;
            this.d = j(i17);
        } else {
            if (cJ5 != 26) {
                this.f9754e = i7;
                this.d = c5;
                this.f9761m = -1;
                return date;
            }
            this.f9751a = 20;
        }
        this.f9761m = 4;
        return date2;
    }

    @Override // v1.e
    public final boolean b(char[] cArr) {
        return x0(this.f9763q, this.f9754e, cArr);
    }

    @Override // v1.e
    public final int f0(char[] cArr) {
        int i7;
        char cJ;
        this.f9761m = 0;
        int i10 = this.f9754e;
        char c5 = this.d;
        if (!x0(this.f9763q, i10, cArr)) {
            this.f9761m = -2;
            return 0;
        }
        int length = this.f9754e + cArr.length;
        int i11 = length + 1;
        char cJ2 = j(length);
        boolean z10 = cJ2 == '\"';
        if (z10) {
            cJ2 = j(i11);
            i11 = length + 2;
        }
        boolean z11 = cJ2 == '-';
        if (z11) {
            cJ2 = j(i11);
            i11++;
        }
        if (cJ2 < '0' || cJ2 > '9') {
            this.f9761m = -1;
            return 0;
        }
        int i12 = cJ2 - '0';
        while (true) {
            i7 = i11 + 1;
            cJ = j(i11);
            if (cJ < '0' || cJ > '9') {
                break;
            }
            int i13 = i12 * 10;
            if (i13 < i12) {
                this.f9761m = -1;
                return 0;
            }
            i12 = (cJ - '0') + i13;
            i11 = i7;
        }
        if (cJ == '.') {
            this.f9761m = -1;
            return 0;
        }
        if (i12 < 0) {
            this.f9761m = -1;
            return 0;
        }
        if (z10) {
            if (cJ != '\"') {
                this.f9761m = -1;
                return 0;
            }
            int i14 = i11 + 2;
            cJ = j(i7);
            i7 = i14;
        }
        while (cJ != ',' && cJ != '}') {
            if (!e.L(cJ)) {
                this.f9761m = -1;
                return 0;
            }
            int i15 = i7 + 1;
            cJ = j(i7);
            i7 = i15;
        }
        this.f9754e = i7 - 1;
        if (cJ == ',') {
            this.f9754e = i7;
            this.d = j(i7);
            this.f9761m = 3;
            this.f9751a = 16;
            if (z11) {
                return -i12;
            }
        } else {
            if (cJ == '}') {
                this.f9754e = i7;
                char cJ3 = j(i7);
                while (true) {
                    if (cJ3 == ',') {
                        this.f9751a = 16;
                        int i16 = this.f9754e + 1;
                        this.f9754e = i16;
                        this.d = j(i16);
                        break;
                    }
                    if (cJ3 == ']') {
                        this.f9751a = 15;
                        int i17 = this.f9754e + 1;
                        this.f9754e = i17;
                        this.d = j(i17);
                        break;
                    }
                    if (cJ3 == '}') {
                        this.f9751a = 13;
                        int i18 = this.f9754e + 1;
                        this.f9754e = i18;
                        this.d = j(i18);
                        break;
                    }
                    if (cJ3 == 26) {
                        this.f9751a = 20;
                        break;
                    }
                    if (!e.L(cJ3)) {
                        this.f9754e = i10;
                        this.d = c5;
                        this.f9761m = -1;
                        return 0;
                    }
                    int i19 = this.f9754e + 1;
                    this.f9754e = i19;
                    cJ3 = j(i19);
                }
                this.f9761m = 4;
            }
            if (z11) {
                return -i12;
            }
        }
        return i12;
    }

    @Override // v1.e
    public final long h0(char[] cArr) {
        int i7;
        long j;
        char cJ;
        boolean z10 = false;
        this.f9761m = 0;
        int i10 = this.f9754e;
        char c5 = this.d;
        long j3 = 0;
        if (!x0(this.f9763q, i10, cArr)) {
            this.f9761m = -2;
            return 0L;
        }
        int length = this.f9754e + cArr.length;
        int i11 = length + 1;
        char cJ2 = j(length);
        boolean z11 = cJ2 == '\"';
        if (z11) {
            cJ2 = j(i11);
            i11 = length + 2;
        }
        if (cJ2 == '-') {
            cJ2 = j(i11);
            i11++;
            z10 = true;
        }
        if (cJ2 < '0' || cJ2 > '9') {
            this.f9754e = i10;
            this.d = c5;
            this.f9761m = -1;
            return 0L;
        }
        long j4 = cJ2 - '0';
        while (true) {
            i7 = i11 + 1;
            j = j3;
            cJ = j(i11);
            if (cJ < '0' || cJ > '9') {
                break;
            }
            j4 = (j4 * 10) + ((long) (cJ - '0'));
            i11 = i7;
            j3 = j;
        }
        if (cJ == '.') {
            this.f9761m = -1;
            return j;
        }
        if (z11) {
            if (cJ != '\"') {
                this.f9761m = -1;
                return j;
            }
            cJ = j(i7);
            i7 = i11 + 2;
        }
        if (cJ == ',' || cJ == '}') {
            this.f9754e = i7 - 1;
        }
        if (j4 < j && (j4 != Long.MIN_VALUE || !z10)) {
            this.f9754e = i10;
            this.d = c5;
            this.f9761m = -1;
            return j;
        }
        while (cJ != ',') {
            if (cJ == '}') {
                int i12 = this.f9754e + 1;
                this.f9754e = i12;
                char cJ3 = j(i12);
                while (true) {
                    if (cJ3 == ',') {
                        this.f9751a = 16;
                        int i13 = this.f9754e + 1;
                        this.f9754e = i13;
                        this.d = j(i13);
                        break;
                    }
                    if (cJ3 == ']') {
                        this.f9751a = 15;
                        int i14 = this.f9754e + 1;
                        this.f9754e = i14;
                        this.d = j(i14);
                        break;
                    }
                    if (cJ3 == '}') {
                        this.f9751a = 13;
                        int i15 = this.f9754e + 1;
                        this.f9754e = i15;
                        this.d = j(i15);
                        break;
                    }
                    if (cJ3 == 26) {
                        this.f9751a = 20;
                        break;
                    }
                    if (!e.L(cJ3)) {
                        this.f9754e = i10;
                        this.d = c5;
                        this.f9761m = -1;
                        return j;
                    }
                    int i16 = this.f9754e + 1;
                    this.f9754e = i16;
                    cJ3 = j(i16);
                }
                this.f9761m = 4;
                if (z10) {
                    return -j4;
                }
                return j4;
            }
            if (!e.L(cJ)) {
                this.f9761m = -1;
                return j;
            }
            this.f9754e = i7;
            char cJ4 = j(i7);
            i7++;
            cJ = cJ4;
        }
        int i17 = this.f9754e + 1;
        this.f9754e = i17;
        this.d = j(i17);
        this.f9761m = 3;
        this.f9751a = 16;
        if (z10) {
            return -j4;
        }
        return j4;
    }

    @Override // v1.e
    public final String i0(char[] cArr) {
        this.f9761m = 0;
        int i7 = this.f9754e;
        char c5 = this.d;
        while (true) {
            int i10 = this.f9754e;
            String str = this.f9763q;
            boolean zX0 = x0(str, i10, cArr);
            String str2 = this.f9762n;
            if (zX0) {
                int length = this.f9754e + cArr.length;
                int i11 = length + 1;
                char cJ = j(length);
                int i12 = 0;
                if (cJ != '\"') {
                    while (e.L(cJ)) {
                        i12++;
                        int i13 = i11 + 1;
                        char cJ2 = j(i11);
                        i11 = i13;
                        cJ = cJ2;
                    }
                    if (cJ != '\"') {
                        this.f9761m = -1;
                        return str2;
                    }
                }
                int iIndexOf = str.indexOf(34, i11);
                if (iIndexOf == -1) {
                    throw new s1.d("unclosed str");
                }
                String strT0 = t0(i11, iIndexOf - i11);
                if (strT0.indexOf(92) != -1) {
                    while (true) {
                        int i14 = 0;
                        for (int i15 = iIndexOf - 1; i15 >= 0 && j(i15) == '\\'; i15--) {
                            i14++;
                        }
                        if (i14 % 2 == 0) {
                            break;
                        }
                        iIndexOf = str.indexOf(34, iIndexOf + 1);
                    }
                    int i16 = this.f9754e;
                    int length2 = iIndexOf - (((cArr.length + i16) + 1) + i12);
                    strT0 = e.W(length2, u0(i16 + cArr.length + 1 + i12, length2));
                }
                if ((c.TrimStringFieldValue.f9748a & this.f9753c) != 0) {
                    strT0 = strT0.trim();
                }
                char cJ3 = j(iIndexOf + 1);
                while (cJ3 != ',' && cJ3 != '}') {
                    if (!e.L(cJ3)) {
                        this.f9761m = -1;
                        return str2;
                    }
                    char cJ4 = j(iIndexOf + 2);
                    iIndexOf++;
                    cJ3 = cJ4;
                }
                this.f9754e = iIndexOf + 1;
                this.d = cJ3;
                if (cJ3 == ',') {
                    int i17 = iIndexOf + 2;
                    this.f9754e = i17;
                    this.d = j(i17);
                    this.f9761m = 3;
                    return strT0;
                }
                int i18 = iIndexOf + 2;
                this.f9754e = i18;
                char cJ5 = j(i18);
                if (cJ5 == ',') {
                    this.f9751a = 16;
                    int i19 = this.f9754e + 1;
                    this.f9754e = i19;
                    this.d = j(i19);
                } else if (cJ5 == ']') {
                    this.f9751a = 15;
                    int i20 = this.f9754e + 1;
                    this.f9754e = i20;
                    this.d = j(i20);
                } else if (cJ5 == '}') {
                    this.f9751a = 13;
                    int i21 = this.f9754e + 1;
                    this.f9754e = i21;
                    this.d = j(i21);
                } else {
                    if (cJ5 != 26) {
                        this.f9754e = i7;
                        this.d = c5;
                        this.f9761m = -1;
                        return str2;
                    }
                    this.f9751a = 20;
                }
                this.f9761m = 4;
                return strT0;
            }
            if (!e.L(this.d)) {
                this.f9761m = -2;
                return str2;
            }
            O();
            while (e.L(this.d)) {
                O();
            }
        }
    }

    @Override // v1.e
    public final char j(int i7) {
        if (i7 >= this.f9764r) {
            return (char) 26;
        }
        return this.f9763q.charAt(i7);
    }

    @Override // v1.e
    public final BigDecimal o() {
        char cJ = j((this.f9757h + this.f9756g) - 1);
        int i7 = this.f9756g;
        if (cJ == 'L' || cJ == 'S' || cJ == 'B' || cJ == 'F' || cJ == 'D') {
            i7--;
        }
        if (i7 > 65535) {
            throw new s1.d("decimal overflow");
        }
        int i10 = this.f9757h;
        char[] cArr = this.f9755f;
        int length = cArr.length;
        String str = this.f9763q;
        if (i7 < length) {
            str.getChars(i10, i10 + i7, cArr, 0);
            return new BigDecimal(this.f9755f, 0, i7, MathContext.UNLIMITED);
        }
        char[] cArr2 = new char[i7];
        str.getChars(i10, i10 + i7, cArr2, 0);
        return new BigDecimal(cArr2, 0, i7, MathContext.UNLIMITED);
    }

    @Override // v1.e
    public final String s0() {
        return !this.f9758i ? t0(this.f9757h + 1, this.f9756g) : new String(this.f9755f, 0, this.f9756g);
    }

    @Override // v1.e
    public final String t0(int i7, int i10) {
        boolean z10 = b2.c.f2440a;
        String str = this.f9763q;
        if (!z10) {
            return str.substring(i7, i10 + i7);
        }
        char[] cArr = this.f9755f;
        if (i10 < cArr.length) {
            str.getChars(i7, i7 + i10, cArr, 0);
            return new String(this.f9755f, 0, i10);
        }
        char[] cArr2 = new char[i10];
        str.getChars(i7, i10 + i7, cArr2, 0);
        return new String(cArr2);
    }

    @Override // v1.e
    public final char[] u0(int i7, int i10) {
        boolean z10 = b2.c.f2440a;
        String str = this.f9763q;
        if (z10) {
            char[] cArr = this.f9755f;
            if (i10 < cArr.length) {
                str.getChars(i7, i10 + i7, cArr, 0);
                return this.f9755f;
            }
        }
        char[] cArr2 = new char[i10];
        str.getChars(i7, i10 + i7, cArr2, 0);
        return cArr2;
    }

    public final byte[] w0() {
        int[] iArr;
        int i7 = this.f9751a;
        String str = this.f9763q;
        char c5 = 2;
        boolean z10 = true;
        if (i7 == 26) {
            int i10 = this.f9757h + 1;
            int i11 = this.f9756g;
            if (i11 % 2 != 0) {
                throw new s1.d(okio.a.f(i11, "illegal state. "));
            }
            int i12 = i11 / 2;
            byte[] bArr = new byte[i12];
            for (int i13 = 0; i13 < i12; i13++) {
                int i14 = (i13 * 2) + i10;
                char cCharAt = str.charAt(i14);
                char cCharAt2 = str.charAt(i14 + 1);
                char c10 = '7';
                int i15 = cCharAt - (cCharAt <= '9' ? '0' : '7');
                if (cCharAt2 <= '9') {
                    c10 = '0';
                }
                bArr[i13] = (byte) ((cCharAt2 - c10) | (i15 << 4));
            }
            return bArr;
        }
        if (this.f9758i) {
            return b2.g.b(new String(this.f9755f, 0, this.f9756g));
        }
        int i16 = this.f9757h + 1;
        int i17 = this.f9756g;
        if (i17 == 0) {
            Properties properties = b2.g.f2459a;
            return new byte[0];
        }
        int i18 = (i16 + i17) - 1;
        while (true) {
            iArr = b2.g.f2472p;
            if (i16 >= i18 || iArr[str.charAt(i16)] >= 0) {
                break;
            }
            i16++;
        }
        while (i18 > 0 && iArr[str.charAt(i18)] < 0) {
            i18--;
        }
        int i19 = str.charAt(i18) == '=' ? str.charAt(i18 + (-1)) == '=' ? 2 : 1 : 0;
        int i20 = (i18 - i16) + 1;
        int i21 = i17 > 76 ? (str.charAt(76) == '\r' ? i20 / 78 : 0) << 1 : 0;
        int i22 = (((i20 - i21) * 6) >> 3) - i19;
        byte[] bArr2 = new byte[i22];
        int i23 = (i22 / 3) * 3;
        int i24 = 0;
        int i25 = 0;
        while (i24 < i23) {
            char c11 = c5;
            int i26 = i16 + 4;
            int i27 = (iArr[str.charAt(i16 + 2)] << 6) | (iArr[str.charAt(i16)] << 18) | (iArr[str.charAt(i16 + 1)] << 12) | iArr[str.charAt(i16 + 3)];
            boolean z11 = z10;
            bArr2[i24] = (byte) (i27 >> 16);
            int i28 = i24 + 2;
            bArr2[i24 + 1] = (byte) (i27 >> 8);
            i24 += 3;
            bArr2[i28] = (byte) i27;
            if (i21 <= 0 || (i25 = i25 + 1) != 19) {
                i16 = i26;
            } else {
                i16 += 6;
                i25 = 0;
            }
            c5 = c11;
            z10 = z11;
        }
        if (i24 < i22) {
            int i29 = 0;
            int i30 = 0;
            while (i16 <= i18 - i19) {
                i29 |= iArr[str.charAt(i16)] << (18 - (i30 * 6));
                i30++;
                i16++;
            }
            int i31 = 16;
            while (i24 < i22) {
                bArr2[i24] = (byte) (i29 >> i31);
                i31 -= 8;
                i24++;
            }
        }
        return bArr2;
    }

    public g(String str, int i7) {
        this.j = null;
        this.f9759k = s1.a.f8768a;
        this.f9760l = s1.a.f8769b;
        this.f9761m = 0;
        this.f9762n = null;
        this.f9753c = i7;
        if ((i7 & c.InitStringFieldAsEmpty.f9748a) != 0) {
            this.f9762n = "";
        }
        char[] cArr = (char[]) e.f9749o.get();
        this.f9755f = cArr;
        if (cArr == null) {
            this.f9755f = new char[512];
        }
        this.f9763q = str;
        this.f9764r = str.length();
        this.f9754e = -1;
        O();
        if (this.d == 65279) {
            O();
        }
    }
}
