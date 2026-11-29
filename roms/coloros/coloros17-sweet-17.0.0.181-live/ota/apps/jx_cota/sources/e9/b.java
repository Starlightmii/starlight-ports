package e9;

import androidx.emoji2.text.t;
import b2.o;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Modifier;
import okhttp3.HttpUrl;
import okio.Utf8;
import org.apache.commons.compress.harmony.unpack200.AttributeLayout;
import u1.d;
import u1.f;
import u1.g;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f5631c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f5632e;

    public b(InputStream inputStream) throws IOException {
        int i7;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i10 = inputStream.read(bArr);
            i7 = 0;
            if (i10 == -1) {
                break;
            } else if (i10 > 0) {
                byteArrayOutputStream.write(bArr, 0, i10);
            }
        }
        inputStream.close();
        this.f5631c = byteArrayOutputStream.toByteArray();
        int iE = e(8);
        this.d = new int[iE];
        this.f5632e = new String[iE];
        int i11 = 10;
        int i12 = 1;
        while (i12 < iE) {
            int i13 = i11 + 1;
            ((int[]) this.d)[i12] = i13;
            byte b10 = ((byte[]) this.f5631c)[i11];
            int iE2 = 3;
            if (b10 == 1) {
                iE2 = 3 + e(i13);
                if (iE2 > i7) {
                    i7 = iE2;
                }
            } else if (b10 != 15) {
                iE2 = 5;
                if (b10 != 18 && b10 != 3 && b10 != 4) {
                    if (b10 != 5 && b10 != 6) {
                        switch (b10) {
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                                break;
                            default:
                                continue;
                        }
                    } else {
                        i12++;
                        iE2 = 9;
                    }
                }
            } else {
                iE2 = 4;
            }
            i11 += iE2;
            i12++;
        }
        this.f5629a = i7;
        this.f5630b = i11;
    }

    public void a(g gVar) {
        int i7;
        boolean z10;
        char c5;
        int i10;
        int i11;
        d dVar;
        int i12;
        boolean z11;
        char[] cArr = new char[this.f5629a];
        int i13 = this.f5630b;
        int iE = e(i13 + 6);
        int i14 = i13 + 8;
        for (int i15 = 0; i15 < iE; i15++) {
            i14 += 2;
        }
        int iC = i14 + 2;
        int iC2 = iC;
        for (int iE2 = e(i14); iE2 > 0; iE2--) {
            iC2 += 8;
            for (int iE3 = e(iC2 + 6); iE3 > 0; iE3--) {
                iC2 += c(iC2 + 2) + 6;
            }
        }
        int i16 = 2;
        int iC3 = iC2 + 2;
        for (int iE4 = e(iC2); iE4 > 0; iE4--) {
            iC3 += 8;
            for (int iE5 = e(iC3 + 6); iE5 > 0; iE5--) {
                iC3 += c(iC3 + 2) + 6;
            }
        }
        int iC4 = iC3 + 2;
        for (int iE6 = e(iC3); iE6 > 0; iE6--) {
            iC4 += c(iC4 + 2) + 6;
        }
        for (int iE7 = e(i14); iE7 > 0; iE7--) {
            iC += 8;
            for (int iE8 = e(iC + 6); iE8 > 0; iE8--) {
                iC += c(iC + 2) + 6;
            }
        }
        int iE9 = e(iC);
        int i17 = iC + 2;
        while (iE9 > 0) {
            int iE10 = e(i17);
            String strD = d(i17 + 2, cArr);
            String strD2 = d(i17 + 4, cArr);
            i17 += 8;
            int i18 = 0;
            for (int iE11 = e(i17 + 6); iE11 > 0; iE11--) {
                String strD3 = d(i17, cArr);
                int iC5 = c(i17 + 2);
                int i19 = i17 + 6;
                if (strD3.equals(AttributeLayout.ATTRIBUTE_CODE)) {
                    i18 = i19;
                }
                i17 = i19 + iC5;
            }
            int i20 = 10;
            if (gVar.f9564c == null && strD.equals(gVar.f9562a)) {
                char[] charArray = strD2.toCharArray();
                int i21 = 1;
                int i22 = 0;
                while (true) {
                    int i23 = i21 + 1;
                    char c10 = charArray[i21];
                    i7 = i16;
                    z10 = true;
                    z10 = true;
                    if (c10 == ')') {
                        break;
                    }
                    int i24 = iE9;
                    int i25 = i20;
                    if (c10 == 'L') {
                        while (true) {
                            i12 = i23 + 1;
                            if (charArray[i23] == ';') {
                                break;
                            } else {
                                i23 = i12;
                            }
                        }
                        i22++;
                        i21 = i12;
                    } else {
                        if (c10 != '[') {
                            i22++;
                        }
                        i21 = i23;
                    }
                    i16 = i7;
                    i20 = i25;
                    iE9 = i24;
                }
                f[] fVarArr = new f[i22];
                int i26 = 1;
                int i27 = 0;
                for (c5 = ')'; charArray[i26] != c5; c5 = ')') {
                    f fVarB = f.b(i26, charArray);
                    fVarArr[i27] = fVarB;
                    i26 += fVarB.d + (fVarB.f9559a == i20 ? i7 : 0);
                    i27++;
                }
                int i28 = 0;
                for (int i29 = 0; i29 < i22; i29++) {
                    String strA = fVarArr[i29].a();
                    if (strA.equals("long") || strA.equals("double")) {
                        i28++;
                    }
                }
                Class[] clsArr = gVar.f9563b;
                if (i22 == clsArr.length) {
                    int i30 = 0;
                    while (true) {
                        if (i30 >= i22) {
                            i10 = iE9;
                            i11 = 0;
                            dVar = new d(!Modifier.isStatic(iE10) ? 1 : 0, i22 + i28);
                            gVar.f9564c = dVar;
                            break;
                        }
                        f fVar = fVarArr[i30];
                        int i31 = i20;
                        String name = clsArr[i30].getName();
                        String strA2 = fVar.a();
                        StringBuilder sb = new StringBuilder();
                        while (strA2.endsWith(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI)) {
                            sb.append('[');
                            strA2 = strA2.substring(0, strA2.length() - 2);
                            iE9 = iE9;
                        }
                        i10 = iE9;
                        i11 = 0;
                        if (sb.length() != 0) {
                            o oVar = g.d;
                            if (oVar.containsKey(strA2)) {
                                sb.append((String) oVar.get(strA2));
                                strA2 = sb.toString();
                            } else {
                                sb.append('L');
                                sb.append(strA2);
                                sb.append(';');
                                strA2 = sb.toString();
                            }
                        }
                        if (strA2.equals(name)) {
                            i30++;
                            i20 = i31;
                            iE9 = i10;
                        }
                    }
                } else {
                    i10 = iE9;
                    i11 = 0;
                }
                dVar = null;
                break;
            } else {
                i10 = iE9;
                i7 = i16;
                i11 = 0;
                dVar = null;
                z10 = true;
            }
            if (dVar != null && i18 != 0) {
                int iC6 = i18 + 8 + c(i18 + 4);
                int i32 = iC6 + 2;
                for (int iE12 = e(iC6); iE12 > 0; iE12--) {
                    i32 += 8;
                }
                int iC7 = i32 + 2;
                int i33 = i11;
                int i34 = i33;
                for (int iE13 = e(i32); iE13 > 0; iE13--) {
                    String strD4 = d(iC7, cArr);
                    if (strD4.equals(AttributeLayout.ATTRIBUTE_LOCAL_VARIABLE_TABLE)) {
                        i33 = iC7 + 6;
                    } else if (strD4.equals(AttributeLayout.ATTRIBUTE_LOCAL_VARIABLE_TYPE_TABLE)) {
                        i34 = iC7 + 6;
                    }
                    iC7 += c(iC7 + 2) + 6;
                }
                if (i33 != 0) {
                    if (i34 != 0) {
                        int iE14 = e(i34) * 3;
                        int i35 = i34 + 2;
                        int[] iArr = new int[iE14];
                        while (iE14 > 0) {
                            iArr[iE14 - 1] = i35 + 6;
                            iArr[iE14 - 2] = e(i35 + 8);
                            iE14 -= 3;
                            iArr[iE14] = e(i35);
                            i35 += 10;
                        }
                    }
                    int iE15 = e(i33);
                    int i36 = i33 + 2;
                    while (iE15 > 0) {
                        int iE16 = e(i36 + 8);
                        String strD5 = d(i36 + 4, cArr);
                        int i37 = dVar.f9540b;
                        if (iE16 < i37 || iE16 >= i37 + dVar.f9539a) {
                            z11 = z10;
                        } else {
                            z11 = z10;
                            if (!strD5.equals("arg" + dVar.f9541c)) {
                                dVar.f9542e = z11;
                            }
                            StringBuilder sb2 = dVar.d;
                            sb2.append(',');
                            sb2.append(strD5);
                            dVar.f9541c += z11 ? 1 : 0;
                        }
                        i36 += 10;
                        iE15--;
                        z10 = z11;
                    }
                }
            }
            iE9 = i10 - 1;
            i16 = i7;
        }
    }

    public void b(f9.a aVar) {
        int i7 = this.f5630b;
        if (i7 <= 0) {
            return;
        }
        f9.a aVar2 = aVar.f5766a;
        if (aVar2 != null) {
            aVar2.f5767b = aVar.f5767b;
        }
        f9.a aVar3 = aVar.f5767b;
        if (aVar3 != null) {
            aVar3.f5766a = aVar2;
        }
        if (aVar == ((f9.a) this.d)) {
            this.d = aVar3;
        }
        t tVar = aVar.f5768c;
        t tVar2 = (t) tVar.d;
        if (tVar2 != null) {
            tVar2.f1415e = (t) tVar.f1415e;
        }
        t tVar3 = (t) tVar.f1415e;
        if (tVar3 != null) {
            tVar3.d = tVar2;
        }
        a aVar4 = aVar.f5775l;
        if (tVar == aVar4.f5617h) {
            aVar4.f5617h = tVar3;
        }
        tVar.d = null;
        tVar.f1415e = null;
        t tVar4 = aVar.d;
        t tVar5 = (t) tVar4.d;
        if (tVar5 != null) {
            tVar5.f1415e = (t) tVar4.f1415e;
        }
        t tVar6 = (t) tVar4.f1415e;
        if (tVar6 != null) {
            tVar6.d = tVar5;
        }
        a aVar5 = aVar.f5776m;
        if (tVar4 == aVar5.f5617h) {
            aVar5.f5617h = tVar6;
        }
        tVar4.d = null;
        tVar4.f1415e = null;
        this.f5630b = i7 - 1;
    }

    public int c(int i7) {
        byte[] bArr = (byte[]) this.f5631c;
        return (bArr[i7 + 3] & 255) | ((bArr[i7] & 255) << 24) | ((bArr[i7 + 1] & 255) << 16) | ((bArr[i7 + 2] & 255) << 8);
    }

    public String d(int i7, char[] cArr) {
        int i10;
        int iE = e(i7);
        String[] strArr = (String[]) this.f5632e;
        String str = strArr[iE];
        if (str != null) {
            return str;
        }
        int i11 = ((int[]) this.d)[iE];
        int i12 = i11 + 2;
        int iE2 = e(i11) + i12;
        int i13 = 0;
        char c5 = 0;
        char c10 = 0;
        while (i12 < iE2) {
            int i14 = i12 + 1;
            byte b10 = ((byte[]) this.f5631c)[i12];
            if (c5 == 0) {
                int i15 = b10 & 255;
                if (i15 < 128) {
                    cArr[i13] = (char) i15;
                    i13++;
                } else if (i15 >= 224 || i15 <= 191) {
                    c10 = (char) (b10 & 15);
                    c5 = 2;
                } else {
                    i10 = b10 & 31;
                    c10 = (char) i10;
                    c5 = 1;
                }
            } else if (c5 == 1) {
                cArr[i13] = (char) ((b10 & Utf8.REPLACEMENT_BYTE) | (c10 << 6));
                i13++;
                c5 = 0;
            } else if (c5 == 2) {
                i10 = (b10 & Utf8.REPLACEMENT_BYTE) | (c10 << 6);
                c10 = (char) i10;
                c5 = 1;
            }
            i12 = i14;
        }
        String str2 = new String(cArr, 0, i13);
        strArr[iE] = str2;
        return str2;
    }

    public int e(int i7) {
        byte[] bArr = (byte[]) this.f5631c;
        return (bArr[i7 + 1] & 255) | ((bArr[i7] & 255) << 8);
    }

    public b() {
        this.f5632e = new b4.d();
        this.f5631c = null;
        this.d = null;
        this.f5629a = 0;
        this.f5630b = 0;
    }
}
