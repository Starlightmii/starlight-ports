package com.oplus.anim.parser.moshi;

import java.io.EOFException;
import java.io.IOException;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Options;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final ByteString f7331r = ByteString.encodeUtf8("'\\");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final ByteString f7332s = ByteString.encodeUtf8("\"\\");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final ByteString f7333t = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BufferedSource f7334f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Buffer f7335g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7336h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f7337i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f7338j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f7339p;

    static {
        ByteString.encodeUtf8("\n\r");
        ByteString.encodeUtf8("*/");
    }

    public b(BufferedSource bufferedSource) {
        this.f7330b = new int[32];
        this.c = new String[32];
        this.d = new int[32];
        this.f7336h = 0;
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        this.f7334f = bufferedSource;
        this.f7335g = bufferedSource.getBufferField();
        l(6);
    }

    @Override // com.oplus.anim.parser.moshi.a
    public final void a() throws JsonEncodingException, EOFException {
        int iR = this.f7336h;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 3) {
            l(1);
            this.d[this.f7329a - 1] = 0;
            this.f7336h = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_ARRAY but was " + k() + " at path " + e());
        }
    }

    @Override // com.oplus.anim.parser.moshi.a
    public final void b() throws JsonEncodingException, EOFException {
        int iR = this.f7336h;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 1) {
            l(3);
            this.f7336h = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_OBJECT but was " + k() + " at path " + e());
        }
    }

    @Override // com.oplus.anim.parser.moshi.a
    public final void c() throws JsonEncodingException, EOFException {
        int iR = this.f7336h;
        if (iR == 0) {
            iR = r();
        }
        if (iR != 4) {
            throw new JsonDataException("Expected END_ARRAY but was " + k() + " at path " + e());
        }
        int i9 = this.f7329a;
        this.f7329a = i9 - 1;
        int[] iArr = this.d;
        int i10 = i9 - 2;
        iArr[i10] = iArr[i10] + 1;
        this.f7336h = 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f7336h = 0;
        this.f7330b[0] = 8;
        this.f7329a = 1;
        this.f7335g.clear();
        this.f7334f.close();
    }

    @Override // com.oplus.anim.parser.moshi.a
    public final void d() throws JsonEncodingException, EOFException {
        int iR = this.f7336h;
        if (iR == 0) {
            iR = r();
        }
        if (iR != 2) {
            throw new JsonDataException("Expected END_OBJECT but was " + k() + " at path " + e());
        }
        int i9 = this.f7329a;
        int i10 = i9 - 1;
        this.f7329a = i10;
        this.c[i10] = null;
        int[] iArr = this.d;
        int i11 = i9 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f7336h = 0;
    }

    @Override // com.oplus.anim.parser.moshi.a
    public final boolean f() throws JsonEncodingException, EOFException {
        int iR = this.f7336h;
        if (iR == 0) {
            iR = r();
        }
        return (iR == 2 || iR == 4 || iR == 18) ? false : true;
    }

    @Override // com.oplus.anim.parser.moshi.a
    public final boolean g() throws JsonEncodingException, EOFException {
        int iR = this.f7336h;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 5) {
            this.f7336h = 0;
            int[] iArr = this.d;
            int i9 = this.f7329a - 1;
            iArr[i9] = iArr[i9] + 1;
            return true;
        }
        if (iR == 6) {
            this.f7336h = 0;
            int[] iArr2 = this.d;
            int i10 = this.f7329a - 1;
            iArr2[i10] = iArr2[i10] + 1;
            return false;
        }
        throw new JsonDataException("Expected a boolean but was " + k() + " at path " + e());
    }

    @Override // com.oplus.anim.parser.moshi.a
    public final double h() throws JsonEncodingException, EOFException {
        int iR = this.f7336h;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 16) {
            this.f7336h = 0;
            int[] iArr = this.d;
            int i9 = this.f7329a - 1;
            iArr[i9] = iArr[i9] + 1;
            return this.f7337i;
        }
        if (iR == 17) {
            this.f7339p = this.f7335g.readUtf8(this.f7338j);
        } else if (iR == 9) {
            this.f7339p = w(f7332s);
        } else if (iR == 8) {
            this.f7339p = w(f7331r);
        } else if (iR == 10) {
            this.f7339p = x();
        } else if (iR != 11) {
            throw new JsonDataException("Expected a double but was " + k() + " at path " + e());
        }
        this.f7336h = 11;
        try {
            double d = Double.parseDouble(this.f7339p);
            if (Double.isNaN(d) || Double.isInfinite(d)) {
                throw new JsonEncodingException("JSON forbids NaN and infinities: " + d + " at path " + e());
            }
            this.f7339p = null;
            this.f7336h = 0;
            int[] iArr2 = this.d;
            int i10 = this.f7329a - 1;
            iArr2[i10] = iArr2[i10] + 1;
            return d;
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.f7339p + " at path " + e());
        }
    }

    @Override // com.oplus.anim.parser.moshi.a
    public final int i() throws JsonEncodingException, EOFException {
        int iR = this.f7336h;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 16) {
            long j2 = this.f7337i;
            int i9 = (int) j2;
            if (j2 == i9) {
                this.f7336h = 0;
                int[] iArr = this.d;
                int i10 = this.f7329a - 1;
                iArr[i10] = iArr[i10] + 1;
                return i9;
            }
            throw new JsonDataException("Expected an int but was " + this.f7337i + " at path " + e());
        }
        if (iR == 17) {
            this.f7339p = this.f7335g.readUtf8(this.f7338j);
        } else if (iR == 9 || iR == 8) {
            String strW = iR == 9 ? w(f7332s) : w(f7331r);
            this.f7339p = strW;
            try {
                int i11 = Integer.parseInt(strW);
                this.f7336h = 0;
                int[] iArr2 = this.d;
                int i12 = this.f7329a - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return i11;
            } catch (NumberFormatException unused) {
            }
        } else if (iR != 11) {
            throw new JsonDataException("Expected an int but was " + k() + " at path " + e());
        }
        this.f7336h = 11;
        try {
            double d = Double.parseDouble(this.f7339p);
            int i13 = (int) d;
            if (i13 != d) {
                throw new JsonDataException("Expected an int but was " + this.f7339p + " at path " + e());
            }
            this.f7339p = null;
            this.f7336h = 0;
            int[] iArr3 = this.d;
            int i14 = this.f7329a - 1;
            iArr3[i14] = iArr3[i14] + 1;
            return i13;
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.f7339p + " at path " + e());
        }
    }

    @Override // com.oplus.anim.parser.moshi.a
    public final String j() throws IOException {
        String utf8;
        int iR = this.f7336h;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 10) {
            utf8 = x();
        } else if (iR == 9) {
            utf8 = w(f7332s);
        } else if (iR == 8) {
            utf8 = w(f7331r);
        } else if (iR == 11) {
            utf8 = this.f7339p;
            this.f7339p = null;
        } else if (iR == 16) {
            utf8 = Long.toString(this.f7337i);
        } else {
            if (iR != 17) {
                throw new JsonDataException("Expected a string but was " + k() + " at path " + e());
            }
            utf8 = this.f7335g.readUtf8(this.f7338j);
        }
        this.f7336h = 0;
        int[] iArr = this.d;
        int i9 = this.f7329a - 1;
        iArr[i9] = iArr[i9] + 1;
        return utf8;
    }

    @Override // com.oplus.anim.parser.moshi.a
    public final JsonReader$Token k() throws JsonEncodingException, EOFException {
        int iR = this.f7336h;
        if (iR == 0) {
            iR = r();
        }
        switch (iR) {
            case 1:
                return JsonReader$Token.BEGIN_OBJECT;
            case 2:
                return JsonReader$Token.END_OBJECT;
            case 3:
                return JsonReader$Token.BEGIN_ARRAY;
            case 4:
                return JsonReader$Token.END_ARRAY;
            case 5:
            case 6:
                return JsonReader$Token.BOOLEAN;
            case 7:
                return JsonReader$Token.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader$Token.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return JsonReader$Token.NAME;
            case 16:
            case 17:
                return JsonReader$Token.NUMBER;
            case 18:
                return JsonReader$Token.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // com.oplus.anim.parser.moshi.a
    public final int m(a8.d dVar) throws IOException {
        int iR = this.f7336h;
        if (iR == 0) {
            iR = r();
        }
        if (iR < 12 || iR > 15) {
            return -1;
        }
        if (iR == 15) {
            return s(dVar, this.f7339p);
        }
        int iSelect = this.f7334f.select((Options) dVar.c);
        if (iSelect != -1) {
            this.f7336h = 0;
            this.c[this.f7329a - 1] = ((String[]) dVar.f167b)[iSelect];
            return iSelect;
        }
        String str = this.c[this.f7329a - 1];
        String strU = u();
        int iS = s(dVar, strU);
        if (iS == -1) {
            this.f7336h = 15;
            this.f7339p = strU;
            this.c[this.f7329a - 1] = str;
        }
        return iS;
    }

    @Override // com.oplus.anim.parser.moshi.a
    public final void n() throws IOException {
        int iR = this.f7336h;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 14) {
            long jIndexOfElement = this.f7334f.indexOfElement(f7333t);
            Buffer buffer = this.f7335g;
            if (jIndexOfElement == -1) {
                jIndexOfElement = buffer.size();
            }
            buffer.skip(jIndexOfElement);
        } else if (iR == 13) {
            z(f7332s);
        } else if (iR == 12) {
            z(f7331r);
        } else if (iR != 15) {
            throw new JsonDataException("Expected a name but was " + k() + " at path " + e());
        }
        this.f7336h = 0;
        this.c[this.f7329a - 1] = "null";
    }

    @Override // com.oplus.anim.parser.moshi.a
    public final void o() throws IOException {
        int i9 = 0;
        do {
            int iR = this.f7336h;
            if (iR == 0) {
                iR = r();
            }
            if (iR == 3) {
                l(1);
            } else {
                if (iR == 1) {
                    l(3);
                } else if (iR == 4) {
                    i9--;
                    if (i9 < 0) {
                        throw new JsonDataException("Expected a value but was " + k() + " at path " + e());
                    }
                    this.f7329a--;
                } else if (iR == 2) {
                    i9--;
                    if (i9 < 0) {
                        throw new JsonDataException("Expected a value but was " + k() + " at path " + e());
                    }
                    this.f7329a--;
                } else {
                    Buffer buffer = this.f7335g;
                    if (iR == 14 || iR == 10) {
                        long jIndexOfElement = this.f7334f.indexOfElement(f7333t);
                        if (jIndexOfElement == -1) {
                            jIndexOfElement = buffer.size();
                        }
                        buffer.skip(jIndexOfElement);
                    } else if (iR == 9 || iR == 13) {
                        z(f7332s);
                    } else if (iR == 8 || iR == 12) {
                        z(f7331r);
                    } else if (iR == 17) {
                        buffer.skip(this.f7338j);
                    } else if (iR == 18) {
                        throw new JsonDataException("Expected a value but was " + k() + " at path " + e());
                    }
                }
                this.f7336h = 0;
            }
            i9++;
            this.f7336h = 0;
        } while (i9 != 0);
        int[] iArr = this.d;
        int i10 = this.f7329a - 1;
        iArr[i10] = iArr[i10] + 1;
        this.c[i10] = "null";
    }

    public final void q() throws JsonEncodingException {
        p("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:137:0x019c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x01bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:163:0x01df  */
    /* JADX WARN: Code duplicated, block: B:165:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:168:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:173:0x01f4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:174:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:176:0x0201  */
    /* JADX WARN: Code duplicated, block: B:178:0x0208  */
    /* JADX WARN: Code duplicated, block: B:180:0x020d  */
    /* JADX WARN: Code duplicated, block: B:182:0x0213 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:183:0x0215  */
    /* JADX WARN: Code duplicated, block: B:185:0x021c  */
    /* JADX WARN: Code duplicated, block: B:194:0x0234  */
    /* JADX WARN: Code duplicated, block: B:196:0x0239  */
    /* JADX WARN: Code duplicated, block: B:231:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x019a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x00b9 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x0088  */
    /* JADX WARN: Code duplicated, block: B:48:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:88:0x0111 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:89:0x0112  */
    /* JADX WARN: Code duplicated, block: B:93:0x0122  */
    /* JADX WARN: Code duplicated, block: B:95:0x012b  */
    /* JADX WARN: Code duplicated, block: B:97:0x012f  */
    public final int r() throws JsonEncodingException, EOFException {
        int iV;
        byte b4;
        BufferedSource bufferedSource;
        int i9;
        String str;
        String str2;
        int length;
        int i10;
        int i11;
        char c;
        char c4;
        int i12;
        int i13;
        int i14;
        int i15;
        byte b6;
        char c6;
        int[] iArr = this.f7330b;
        int i16 = this.f7329a - 1;
        int i17 = iArr[i16];
        Buffer buffer = this.f7335g;
        if (i17 == 1) {
            iArr[i16] = 2;
        } else if (i17 == 2) {
            int iV2 = v(true);
            buffer.readByte();
            if (iV2 != 44) {
                if (iV2 == 59) {
                    q();
                    throw null;
                }
                if (iV2 == 93) {
                    this.f7336h = 4;
                    return 4;
                }
                p("Unterminated array");
                throw null;
            }
        } else {
            if (i17 == 3 || i17 == 5) {
                iArr[i16] = 4;
                if (i17 == 5) {
                    int iV3 = v(true);
                    buffer.readByte();
                    if (iV3 != 44) {
                        if (iV3 == 59) {
                            q();
                            throw null;
                        }
                        if (iV3 == 125) {
                            this.f7336h = 2;
                            return 2;
                        }
                        p("Unterminated object");
                        throw null;
                    }
                }
                int iV4 = v(true);
                if (iV4 == 34) {
                    buffer.readByte();
                    this.f7336h = 13;
                    return 13;
                }
                if (iV4 == 39) {
                    buffer.readByte();
                    q();
                    throw null;
                }
                if (iV4 != 125) {
                    q();
                    throw null;
                }
                if (i17 == 5) {
                    p("Expected name");
                    throw null;
                }
                buffer.readByte();
                this.f7336h = 2;
                return 2;
            }
            if (i17 != 4) {
                if (i17 == 6) {
                    iArr[i16] = 7;
                } else {
                    if (i17 == 7) {
                        if (v(false) == -1) {
                            this.f7336h = 18;
                            return 18;
                        }
                        q();
                        throw null;
                    }
                    if (i17 == 8) {
                        throw new IllegalStateException("JsonReader is closed");
                    }
                }
                iV = v(true);
                if (iV != 34) {
                    buffer.readByte();
                    this.f7336h = 9;
                    return 9;
                }
                if (iV != 39) {
                    q();
                    throw null;
                }
                if (iV != 44 && iV != 59) {
                    if (iV != 91) {
                        buffer.readByte();
                        this.f7336h = 3;
                        return 3;
                    }
                    if (iV != 93) {
                        if (iV != 123) {
                            buffer.readByte();
                            this.f7336h = 1;
                            return 1;
                        }
                        b4 = buffer.getByte(0L);
                        bufferedSource = this.f7334f;
                        if (b4 != 116 || b4 == 84) {
                            i9 = 5;
                            str2 = "true";
                            str = "TRUE";
                        } else {
                            if (b4 != 102 && b4 != 70) {
                                if (b4 != 110 && b4 != 78) {
                                    i9 = 0;
                                    break;
                                }
                                i9 = 7;
                                str2 = "null";
                                str = "NULL";
                                if (i9 != 0) {
                                    return i9;
                                }
                                long j2 = 0;
                                boolean z10 = true;
                                c4 = 0;
                                i12 = 0;
                                boolean z11 = false;
                                while (true) {
                                    i13 = i12 + 1;
                                    if (bufferedSource.request(i13)) {
                                        b6 = buffer.getByte(i12);
                                        if (b6 != 43) {
                                            if (b6 != 69 || b6 == 101) {
                                                if (c4 != 2 || c4 == 4) {
                                                    c4 = 5;
                                                    i12 = i13;
                                                } else {
                                                    i15 = 0;
                                                }
                                            } else if (b6 == 45) {
                                                c6 = 6;
                                                if (c4 == 0) {
                                                    c4 = 1;
                                                    z11 = true;
                                                } else {
                                                    if (c4 != 5) {
                                                        i15 = 0;
                                                    }
                                                    c4 = c6;
                                                }
                                                i12 = i13;
                                            } else if (b6 != 46) {
                                                if (b6 >= 48 && b6 <= 57) {
                                                    if (c4 == 1 || c4 == 0) {
                                                        j2 = -(b6 - 48);
                                                        c4 = 2;
                                                    } else {
                                                        if (c4 == 2) {
                                                            if (j2 != 0) {
                                                                long j3 = (10 * j2) - ((long) (b6 - 48));
                                                                z10 &= j2 > okio.internal.Buffer.OVERFLOW_ZONE || (j2 == okio.internal.Buffer.OVERFLOW_ZONE && j3 < j2);
                                                                j2 = j3;
                                                            }
                                                        } else if (c4 == 3) {
                                                            c4 = 4;
                                                        } else if (c4 == 5 || c4 == 6) {
                                                            c4 = 7;
                                                        }
                                                        i12 = i13;
                                                    }
                                                    i12 = i13;
                                                } else if (!t(b6)) {
                                                }
                                                i15 = 0;
                                            } else if (c4 == 2) {
                                                c4 = 3;
                                                i12 = i13;
                                            } else {
                                                i15 = 0;
                                            }
                                            if (i15 != 0) {
                                                return i15;
                                            }
                                            if (t(buffer.getByte(0L))) {
                                                q();
                                                throw null;
                                            }
                                            p("Expected value");
                                            throw null;
                                        }
                                        c6 = 6;
                                        if (c4 != 5) {
                                            i15 = 0;
                                            if (i15 != 0) {
                                                return i15;
                                            }
                                            if (t(buffer.getByte(0L))) {
                                                p("Expected value");
                                                throw null;
                                            }
                                            q();
                                            throw null;
                                        }
                                        c4 = c6;
                                        i12 = i13;
                                    }
                                    if (c4 == 2 || !z10 || ((j2 == Long.MIN_VALUE && !z11) || (j2 == 0 && z11))) {
                                        if (c4 != 2 || c4 == 4 || c4 == 7) {
                                            this.f7338j = i12;
                                            i14 = 17;
                                            this.f7336h = 17;
                                        } else {
                                            i15 = 0;
                                        }
                                        if (i15 != 0) {
                                            return i15;
                                        }
                                        if (t(buffer.getByte(0L))) {
                                            p("Expected value");
                                            throw null;
                                        }
                                        q();
                                        throw null;
                                    }
                                    if (!z11) {
                                        j2 = -j2;
                                    }
                                    this.f7337i = j2;
                                    buffer.skip(i12);
                                    i14 = 16;
                                    this.f7336h = 16;
                                    i15 = i14;
                                    if (i15 != 0) {
                                        return i15;
                                    }
                                    if (t(buffer.getByte(0L))) {
                                        p("Expected value");
                                        throw null;
                                    }
                                    q();
                                    throw null;
                                }
                            }
                            i9 = 6;
                            str2 = "false";
                            str = "FALSE";
                        }
                        length = str2.length();
                        i10 = 1;
                        while (true) {
                            if (i10 >= length) {
                                if (bufferedSource.request(length + 1) || !t(buffer.getByte(length))) {
                                    buffer.skip(length);
                                    this.f7336h = i9;
                                    break;
                                }
                            } else {
                                i11 = i10 + 1;
                                if (!bufferedSource.request(i11) && ((c = buffer.getByte(i10)) == str2.charAt(i10) || c == str.charAt(i10))) {
                                    i10 = i11;
                                }
                            }
                            i9 = 0;
                            break;
                        }
                        if (i9 != 0) {
                            return i9;
                        }
                        long j4 = 0;
                        boolean z12 = true;
                        c4 = 0;
                        i12 = 0;
                        boolean z13 = false;
                        while (true) {
                            i13 = i12 + 1;
                            if (bufferedSource.request(i13)) {
                                b6 = buffer.getByte(i12);
                                if (b6 != 43) {
                                    if (b6 != 69) {
                                        if (c4 != 2) {
                                        }
                                        c4 = 5;
                                        i12 = i13;
                                    } else {
                                        if (c4 != 2) {
                                        }
                                        c4 = 5;
                                        i12 = i13;
                                    }
                                    if (i15 != 0) {
                                        return i15;
                                    }
                                    if (t(buffer.getByte(0L))) {
                                        p("Expected value");
                                        throw null;
                                    }
                                    q();
                                    throw null;
                                }
                                c6 = 6;
                                if (c4 != 5) {
                                    i15 = 0;
                                    if (i15 != 0) {
                                        return i15;
                                    }
                                    if (t(buffer.getByte(0L))) {
                                        p("Expected value");
                                        throw null;
                                    }
                                    q();
                                    throw null;
                                }
                                c4 = c6;
                                i12 = i13;
                            }
                            if (c4 == 2) {
                                if (c4 != 2) {
                                }
                                this.f7338j = i12;
                                i14 = 17;
                                this.f7336h = 17;
                            } else {
                                if (c4 != 2) {
                                }
                                this.f7338j = i12;
                                i14 = 17;
                                this.f7336h = 17;
                            }
                            i15 = i14;
                            if (i15 != 0) {
                                return i15;
                            }
                            if (t(buffer.getByte(0L))) {
                                p("Expected value");
                                throw null;
                            }
                            q();
                            throw null;
                        }
                    }
                    if (i17 == 1) {
                        buffer.readByte();
                        this.f7336h = 4;
                        return 4;
                    }
                }
                if (i17 != 1 || i17 == 2) {
                    q();
                    throw null;
                }
                p("Unexpected value");
                throw null;
            }
            iArr[i16] = 5;
            int iV5 = v(true);
            buffer.readByte();
            if (iV5 != 58) {
                if (iV5 != 61) {
                    p("Expected ':'");
                    throw null;
                }
                q();
                throw null;
            }
        }
        iV = v(true);
        if (iV != 34) {
            buffer.readByte();
            this.f7336h = 9;
            return 9;
        }
        if (iV != 39) {
            q();
            throw null;
        }
        if (iV != 44) {
            if (iV != 91) {
                buffer.readByte();
                this.f7336h = 3;
                return 3;
            }
            if (iV != 93) {
                if (iV != 123) {
                    buffer.readByte();
                    this.f7336h = 1;
                    return 1;
                }
                b4 = buffer.getByte(0L);
                bufferedSource = this.f7334f;
                if (b4 != 116) {
                    i9 = 5;
                    str2 = "true";
                    str = "TRUE";
                    length = str2.length();
                    i10 = 1;
                    while (true) {
                        if (i10 >= length) {
                            if (bufferedSource.request(length + 1)) {
                            }
                            buffer.skip(length);
                            this.f7336h = i9;
                            break;
                        }
                        i11 = i10 + 1;
                        if (!bufferedSource.request(i11)) {
                            i10 = i11;
                        }
                    }
                    if (i9 != 0) {
                        return i9;
                    }
                    long j10 = 0;
                    boolean z14 = true;
                    c4 = 0;
                    i12 = 0;
                    boolean z15 = false;
                    while (true) {
                        i13 = i12 + 1;
                        if (bufferedSource.request(i13)) {
                            b6 = buffer.getByte(i12);
                            if (b6 != 43) {
                                if (b6 != 69) {
                                    if (c4 != 2) {
                                    }
                                    c4 = 5;
                                    i12 = i13;
                                } else {
                                    if (c4 != 2) {
                                    }
                                    c4 = 5;
                                    i12 = i13;
                                }
                                if (i15 != 0) {
                                    return i15;
                                }
                                if (t(buffer.getByte(0L))) {
                                    p("Expected value");
                                    throw null;
                                }
                                q();
                                throw null;
                            }
                            c6 = 6;
                            if (c4 != 5) {
                                i15 = 0;
                                if (i15 != 0) {
                                    return i15;
                                }
                                if (t(buffer.getByte(0L))) {
                                    p("Expected value");
                                    throw null;
                                }
                                q();
                                throw null;
                            }
                            c4 = c6;
                            i12 = i13;
                        }
                        if (c4 == 2) {
                            if (c4 != 2) {
                            }
                            this.f7338j = i12;
                            i14 = 17;
                            this.f7336h = 17;
                        } else {
                            if (c4 != 2) {
                            }
                            this.f7338j = i12;
                            i14 = 17;
                            this.f7336h = 17;
                        }
                        i15 = i14;
                        if (i15 != 0) {
                            return i15;
                        }
                        if (t(buffer.getByte(0L))) {
                            p("Expected value");
                            throw null;
                        }
                        q();
                        throw null;
                    }
                }
                i9 = 5;
                str2 = "true";
                str = "TRUE";
                length = str2.length();
                i10 = 1;
                while (true) {
                    if (i10 >= length) {
                        if (bufferedSource.request(length + 1)) {
                        }
                        buffer.skip(length);
                        this.f7336h = i9;
                        break;
                    }
                    i11 = i10 + 1;
                    if (!bufferedSource.request(i11)) {
                        i10 = i11;
                    }
                }
                if (i9 != 0) {
                    return i9;
                }
                long j11 = 0;
                boolean z16 = true;
                c4 = 0;
                i12 = 0;
                boolean z17 = false;
                while (true) {
                    i13 = i12 + 1;
                    if (bufferedSource.request(i13)) {
                        b6 = buffer.getByte(i12);
                        if (b6 != 43) {
                            if (b6 != 69) {
                                if (c4 != 2) {
                                }
                                c4 = 5;
                                i12 = i13;
                            } else {
                                if (c4 != 2) {
                                }
                                c4 = 5;
                                i12 = i13;
                            }
                            if (i15 != 0) {
                                return i15;
                            }
                            if (t(buffer.getByte(0L))) {
                                p("Expected value");
                                throw null;
                            }
                            q();
                            throw null;
                        }
                        c6 = 6;
                        if (c4 != 5) {
                            i15 = 0;
                            if (i15 != 0) {
                                return i15;
                            }
                            if (t(buffer.getByte(0L))) {
                                p("Expected value");
                                throw null;
                            }
                            q();
                            throw null;
                        }
                        c4 = c6;
                        i12 = i13;
                    }
                    if (c4 == 2) {
                        if (c4 != 2) {
                        }
                        this.f7338j = i12;
                        i14 = 17;
                        this.f7336h = 17;
                    } else {
                        if (c4 != 2) {
                        }
                        this.f7338j = i12;
                        i14 = 17;
                        this.f7336h = 17;
                    }
                    i15 = i14;
                    if (i15 != 0) {
                        return i15;
                    }
                    if (t(buffer.getByte(0L))) {
                        p("Expected value");
                        throw null;
                    }
                    q();
                    throw null;
                }
                i9 = 0;
                if (i9 != 0) {
                    return i9;
                }
                long j12 = 0;
                boolean z18 = true;
                c4 = 0;
                i12 = 0;
                boolean z19 = false;
                while (true) {
                    i13 = i12 + 1;
                    if (bufferedSource.request(i13)) {
                        b6 = buffer.getByte(i12);
                        if (b6 != 43) {
                            if (b6 != 69) {
                                if (c4 != 2) {
                                }
                                c4 = 5;
                                i12 = i13;
                            } else {
                                if (c4 != 2) {
                                }
                                c4 = 5;
                                i12 = i13;
                            }
                            if (i15 != 0) {
                                return i15;
                            }
                            if (t(buffer.getByte(0L))) {
                                p("Expected value");
                                throw null;
                            }
                            q();
                            throw null;
                        }
                        c6 = 6;
                        if (c4 != 5) {
                            i15 = 0;
                            if (i15 != 0) {
                                return i15;
                            }
                            if (t(buffer.getByte(0L))) {
                                p("Expected value");
                                throw null;
                            }
                            q();
                            throw null;
                        }
                        c4 = c6;
                        i12 = i13;
                    }
                    if (c4 == 2) {
                        if (c4 != 2) {
                        }
                        this.f7338j = i12;
                        i14 = 17;
                        this.f7336h = 17;
                    } else {
                        if (c4 != 2) {
                        }
                        this.f7338j = i12;
                        i14 = 17;
                        this.f7336h = 17;
                    }
                    i15 = i14;
                    if (i15 != 0) {
                        return i15;
                    }
                    if (t(buffer.getByte(0L))) {
                        p("Expected value");
                        throw null;
                    }
                    q();
                    throw null;
                }
            }
            if (i17 == 1) {
                buffer.readByte();
                this.f7336h = 4;
                return 4;
            }
        }
        if (i17 != 1) {
        }
        q();
        throw null;
    }

    public final int s(a8.d dVar, String str) {
        int length = ((String[]) dVar.f167b).length;
        for (int i9 = 0; i9 < length; i9++) {
            if (str.equals(((String[]) dVar.f167b)[i9])) {
                this.f7336h = 0;
                this.c[this.f7329a - 1] = str;
                return i9;
            }
        }
        return -1;
    }

    public final boolean t(int i9) throws JsonEncodingException {
        if (i9 == 9 || i9 == 10 || i9 == 12 || i9 == 13 || i9 == 32) {
            return false;
        }
        if (i9 != 35) {
            if (i9 == 44) {
                return false;
            }
            if (i9 != 47 && i9 != 61) {
                if (i9 == 123 || i9 == 125 || i9 == 58) {
                    return false;
                }
                if (i9 != 59) {
                    switch (i9) {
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
        q();
        throw null;
    }

    public final String toString() {
        return "JsonReader(" + this.f7334f + ")";
    }

    public final String u() throws IOException {
        String strW;
        int iR = this.f7336h;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 14) {
            strW = x();
        } else if (iR == 13) {
            strW = w(f7332s);
        } else if (iR == 12) {
            strW = w(f7331r);
        } else {
            if (iR != 15) {
                throw new JsonDataException("Expected a name but was " + k() + " at path " + e());
            }
            strW = this.f7339p;
        }
        this.f7336h = 0;
        this.c[this.f7329a - 1] = strW;
        return strW;
    }

    public final int v(boolean z10) throws JsonEncodingException, EOFException {
        int i9 = 0;
        while (true) {
            int i10 = i9 + 1;
            BufferedSource bufferedSource = this.f7334f;
            if (!bufferedSource.request(i10)) {
                if (z10) {
                    throw new EOFException("End of input");
                }
                return -1;
            }
            long j2 = i9;
            Buffer buffer = this.f7335g;
            byte b4 = buffer.getByte(j2);
            if (b4 != 10 && b4 != 32 && b4 != 13 && b4 != 9) {
                buffer.skip(j2);
                if (b4 == 47) {
                    if (!bufferedSource.request(2L)) {
                        return b4;
                    }
                    q();
                    throw null;
                }
                if (b4 != 35) {
                    return b4;
                }
                q();
                throw null;
            }
            i9 = i10;
        }
    }

    public final String w(ByteString byteString) throws IOException {
        StringBuilder sb2 = null;
        while (true) {
            long jIndexOfElement = this.f7334f.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                p("Unterminated string");
                throw null;
            }
            Buffer buffer = this.f7335g;
            if (buffer.getByte(jIndexOfElement) != 92) {
                if (sb2 == null) {
                    String utf8 = buffer.readUtf8(jIndexOfElement);
                    buffer.readByte();
                    return utf8;
                }
                sb2.append(buffer.readUtf8(jIndexOfElement));
                buffer.readByte();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            sb2.append(buffer.readUtf8(jIndexOfElement));
            buffer.readByte();
            sb2.append(y());
        }
    }

    public final String x() throws IOException {
        long jIndexOfElement = this.f7334f.indexOfElement(f7333t);
        Buffer buffer = this.f7335g;
        return jIndexOfElement != -1 ? buffer.readUtf8(jIndexOfElement) : buffer.readUtf8();
    }

    public final char y() throws JsonEncodingException, EOFException {
        int i9;
        BufferedSource bufferedSource = this.f7334f;
        if (!bufferedSource.request(1L)) {
            p("Unterminated escape sequence");
            throw null;
        }
        Buffer buffer = this.f7335g;
        byte b4 = buffer.readByte();
        if (b4 == 10 || b4 == 34 || b4 == 39 || b4 == 47 || b4 == 92) {
            return (char) b4;
        }
        if (b4 == 98) {
            return '\b';
        }
        if (b4 == 102) {
            return '\f';
        }
        if (b4 == 110) {
            return '\n';
        }
        if (b4 == 114) {
            return '\r';
        }
        if (b4 == 116) {
            return '\t';
        }
        if (b4 != 117) {
            p("Invalid escape sequence: \\" + ((char) b4));
            throw null;
        }
        if (!bufferedSource.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + e());
        }
        char c = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            byte b6 = buffer.getByte(i10);
            char c4 = (char) (c << 4);
            if (b6 >= 48 && b6 <= 57) {
                i9 = b6 - 48;
            } else if (b6 >= 97 && b6 <= 102) {
                i9 = b6 - 87;
            } else {
                if (b6 < 65 || b6 > 70) {
                    p("\\u" + buffer.readUtf8(4L));
                    throw null;
                }
                i9 = b6 - 55;
            }
            c = (char) (i9 + c4);
        }
        buffer.skip(4L);
        return c;
    }

    public final void z(ByteString byteString) throws IOException {
        while (true) {
            long jIndexOfElement = this.f7334f.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                p("Unterminated string");
                throw null;
            }
            Buffer buffer = this.f7335g;
            if (buffer.getByte(jIndexOfElement) != 92) {
                buffer.skip(jIndexOfElement + 1);
                return;
            } else {
                buffer.skip(jIndexOfElement + 1);
                y();
            }
        }
    }
}
