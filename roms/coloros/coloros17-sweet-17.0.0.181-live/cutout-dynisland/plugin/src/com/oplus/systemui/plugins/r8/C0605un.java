package com.oplus.systemui.plugins.r8;

import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.un, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0605un extends X2 {
    public final StringBuilder C;
    public final RectF D;
    public final Matrix E;
    public final C0123de F;
    public final C0123de G;
    public final HashMap H;
    public final C0179ff I;
    public final ArrayList J;
    public final O6 K;
    public final com.airbnb.lottie.b L;
    public final C0346lf M;
    public final O6 N;
    public C0719yp O;
    public final O6 P;
    public C0719yp Q;
    public final Ma R;
    public C0719yp S;
    public final Ma T;
    public C0719yp U;
    public C0719yp V;
    public C0719yp W;

    public C0605un(com.airbnb.lottie.b bVar, C0150ee c0150ee) {
        F0 f0;
        F0 f1;
        E0 e0;
        E0 e1;
        super(bVar, c0150ee);
        this.C = new StringBuilder(2);
        this.D = new RectF();
        this.E = new Matrix();
        C0123de c0123de = new C0123de(1, 1);
        c0123de.setStyle(Paint.Style.FILL);
        this.F = c0123de;
        C0123de c0123de2 = new C0123de(1, 2);
        c0123de2.setStyle(Paint.Style.STROKE);
        this.G = c0123de2;
        this.H = new HashMap();
        this.I = new C0179ff();
        this.J = new ArrayList();
        this.L = bVar;
        this.M = c0150ee.b;
        O6 o6 = new O6((List) c0150ee.q.b, 2);
        this.K = o6;
        o6.a(this);
        e(o6);
        R7 r7 = c0150ee.r;
        if (r7 != null && (e1 = (E0) r7.a) != null) {
            V2 v2A = e1.a();
            this.N = (O6) v2A;
            v2A.a(this);
            e(v2A);
        }
        if (r7 != null && (e0 = (E0) r7.b) != null) {
            V2 v2A2 = e0.a();
            this.P = (O6) v2A2;
            v2A2.a(this);
            e(v2A2);
        }
        if (r7 != null && (f1 = (F0) r7.c) != null) {
            V2 v2A3 = f1.a();
            this.R = (Ma) v2A3;
            v2A3.a(this);
            e(v2A3);
        }
        if (r7 == null || (f0 = (F0) r7.d) == null) {
            return;
        }
        V2 v2A4 = f0.a();
        this.T = (Ma) v2A4;
        v2A4.a(this);
        e(v2A4);
    }

    public static void s(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    public static void t(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    @Override // com.oplus.systemui.plugins.r8.X2, com.oplus.systemui.plugins.r8.InterfaceC0201g9
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        C0346lf c0346lf = this.M;
        rectF.set(0.0f, 0.0f, c0346lf.k.width(), c0346lf.k.height());
    }

    @Override // com.oplus.systemui.plugins.r8.X2, com.oplus.systemui.plugins.r8.Vd
    public final void d(ColorFilter colorFilter, C0667x1 c0667x1) {
        super.d(colorFilter, c0667x1);
        PointF pointF = Ef.a;
        if (colorFilter == 1) {
            C0719yp c0719yp = this.O;
            if (c0719yp != null) {
                o(c0719yp);
            }
            C0719yp c0719yp2 = new C0719yp(c0667x1, null);
            this.O = c0719yp2;
            c0719yp2.a(this);
            e(this.O);
            return;
        }
        if (colorFilter == 2) {
            C0719yp c0719yp3 = this.Q;
            if (c0719yp3 != null) {
                o(c0719yp3);
            }
            C0719yp c0719yp4 = new C0719yp(c0667x1, null);
            this.Q = c0719yp4;
            c0719yp4.a(this);
            e(this.Q);
            return;
        }
        if (colorFilter == Ef.n) {
            C0719yp c0719yp5 = this.S;
            if (c0719yp5 != null) {
                o(c0719yp5);
            }
            C0719yp c0719yp6 = new C0719yp(c0667x1, null);
            this.S = c0719yp6;
            c0719yp6.a(this);
            e(this.S);
            return;
        }
        if (colorFilter == Ef.o) {
            C0719yp c0719yp7 = this.U;
            if (c0719yp7 != null) {
                o(c0719yp7);
            }
            C0719yp c0719yp8 = new C0719yp(c0667x1, null);
            this.U = c0719yp8;
            c0719yp8.a(this);
            e(this.U);
            return;
        }
        if (colorFilter == Ef.A) {
            C0719yp c0719yp9 = this.V;
            if (c0719yp9 != null) {
                o(c0719yp9);
            }
            C0719yp c0719yp10 = new C0719yp(c0667x1, null);
            this.V = c0719yp10;
            c0719yp10.a(this);
            e(this.V);
            return;
        }
        if (colorFilter != Ef.H) {
            if (colorFilter == Ef.J) {
                O6 o6 = this.K;
                o6.getClass();
                o6.j(new C0549sn(new Af(), c0667x1, new Y8()));
                return;
            }
            return;
        }
        C0719yp c0719yp11 = this.W;
        if (c0719yp11 != null) {
            o(c0719yp11);
        }
        C0719yp c0719yp12 = new C0719yp(c0667x1, null);
        this.W = c0719yp12;
        c0719yp12.a(this);
        e(this.W);
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0361  */
    /* JADX WARN: Code duplicated, block: B:145:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:147:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:148:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:152:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:154:0x040e  */
    /* JADX WARN: Code duplicated, block: B:157:0x0417  */
    /* JADX WARN: Code duplicated, block: B:160:0x042d  */
    /* JADX WARN: Code duplicated, block: B:176:0x047b  */
    /* JADX WARN: Code duplicated, block: B:177:0x0484  */
    /* JADX WARN: Code duplicated, block: B:179:0x048f A[LOOP:9: B:178:0x048d->B:179:0x048f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:183:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:184:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:201:0x04d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x0470 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0142  */
    /* JADX WARN: Code duplicated, block: B:49:0x014c  */
    /* JADX WARN: Code duplicated, block: B:50:0x014e  */
    /* JADX WARN: Code duplicated, block: B:54:0x016b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0182  */
    /* JADX WARN: Code duplicated, block: B:59:0x018d  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01d8 A[LOOP:4: B:66:0x01d6->B:67:0x01d8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:74:0x022c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0233  */
    /* JADX WARN: Code duplicated, block: B:80:0x0260  */
    @Override // com.oplus.systemui.plugins.r8.X2
    public final void j(Canvas canvas, Matrix matrix, int i) {
        String str;
        Typeface typefaceCreateFromAsset;
        int i2;
        float fFloatValue;
        float fC;
        List listAsList;
        int size;
        int i3;
        int i4;
        PointF pointF;
        float f;
        float f2;
        List listW;
        int i5;
        C0577tn c0577tn;
        String str2;
        int length;
        int iCodePointAt;
        int iCharCount;
        Ua ua;
        long j;
        C0179ff c0179ff;
        StringBuilder sb;
        int iCharCount2;
        String string;
        int iCodePointAt2;
        float fFloatValue2;
        float f3;
        int i6;
        int i7;
        PointF pointF2;
        float f4;
        float f5;
        List listW2;
        int i8;
        C0577tn c0577tn2;
        String str3;
        int i9;
        Wa wa;
        HashMap map;
        ArrayList arrayList;
        int size2;
        ArrayList arrayList2;
        int i10;
        List list;
        int i11;
        Path pathH;
        C0605un c0605un = this;
        Canvas canvas2 = canvas;
        Y8 y8 = (Y8) c0605un.K.e();
        C0346lf c0346lf = c0605un.M;
        Ua ua2 = (Ua) c0346lf.f.get(y8.b);
        if (ua2 == null) {
            return;
        }
        canvas2.save();
        canvas.concat(matrix);
        C0719yp c0719yp = c0605un.O;
        C0123de c0123de = c0605un.F;
        if (c0719yp != null) {
            c0123de.setColor(((Integer) c0719yp.e()).intValue());
        } else {
            O6 o6 = c0605un.N;
            if (o6 != null) {
                c0123de.setColor(((Integer) o6.e()).intValue());
            } else {
                c0123de.setColor(y8.h);
            }
        }
        C0719yp c0719yp2 = c0605un.Q;
        C0123de c0123de2 = c0605un.G;
        if (c0719yp2 != null) {
            c0123de2.setColor(((Integer) c0719yp2.e()).intValue());
        } else {
            O6 o7 = c0605un.P;
            if (o7 != null) {
                c0123de2.setColor(((Integer) o7.e()).intValue());
            } else {
                c0123de2.setColor(y8.i);
            }
        }
        V2 v2 = c0605un.w.j;
        int iIntValue = ((((v2 == null ? 100 : ((Integer) v2.e()).intValue()) * 255) / 100) * i) / 255;
        c0123de.setAlpha(iIntValue);
        c0123de2.setAlpha(iIntValue);
        C0719yp c0719yp3 = c0605un.S;
        if (c0719yp3 != null) {
            c0123de2.setStrokeWidth(((Float) c0719yp3.e()).floatValue());
        } else {
            Ma ma = c0605un.R;
            if (ma != null) {
                c0123de2.setStrokeWidth(((Float) ma.e()).floatValue());
            } else {
                c0123de2.setStrokeWidth(AbstractC0579tp.c() * y8.j);
            }
        }
        com.airbnb.lottie.b bVar = c0605un.L;
        Map map2 = bVar.l;
        Ma ma2 = c0605un.T;
        String str4 = "\n";
        String str5 = ua2.c;
        String str6 = ua2.a;
        if (map2 != null || bVar.b.h.d <= 0) {
            C0719yp c0719yp4 = c0605un.W;
            if (c0719yp4 == null || (typefaceCreateFromAsset = (Typeface) c0719yp4.e()) == null) {
                Map map3 = bVar.l;
                if (map3 != null) {
                    if (map3.containsKey(str6)) {
                        typefaceCreateFromAsset = (Typeface) map3.get(str6);
                    } else {
                        String str7 = ua2.b;
                        if (map3.containsKey(str7)) {
                            typefaceCreateFromAsset = (Typeface) map3.get(str7);
                        } else {
                            String strG = com.heytap.log.a.g(str6, "-", str);
                            if (map3.containsKey(strG)) {
                                str = str5;
                                typefaceCreateFromAsset = (Typeface) map3.get(strG);
                            }
                            if (typefaceCreateFromAsset == null) {
                                typefaceCreateFromAsset = ua2.d;
                            }
                        }
                    }
                    str4 = "\n";
                    if (typefaceCreateFromAsset == null) {
                        typefaceCreateFromAsset = ua2.d;
                    }
                } else {
                    str = str5;
                }
                str = str5;
                N6 n6H = bVar.h();
                if (n6H != null) {
                    C0667x1 c0667x1 = (C0667x1) n6H.b;
                    c0667x1.c = str6;
                    c0667x1.d = str;
                    HashMap map4 = (HashMap) n6H.c;
                    Typeface typeface = (Typeface) map4.get(c0667x1);
                    if (typeface != null) {
                        str4 = "\n";
                        typefaceCreateFromAsset = typeface;
                    } else {
                        HashMap map5 = (HashMap) n6H.d;
                        Typeface typeface2 = (Typeface) map5.get(str6);
                        if (typeface2 != null) {
                            typefaceCreateFromAsset = typeface2;
                        } else {
                            Typeface typeface3 = ua2.d;
                            if (typeface3 != null) {
                                typefaceCreateFromAsset = typeface3;
                            } else {
                                typefaceCreateFromAsset = Typeface.createFromAsset((AssetManager) n6H.e, "fonts/" + str6 + ((String) n6H.f));
                                map5.put(str6, typefaceCreateFromAsset);
                            }
                        }
                        boolean zContains = str.contains("Italic");
                        boolean zContains2 = str.contains("Bold");
                        if (zContains && zContains2) {
                            i2 = 3;
                        } else if (zContains) {
                            i2 = 2;
                        } else {
                            i2 = zContains2 ? 1 : 0;
                        }
                        if (typefaceCreateFromAsset.getStyle() != i2) {
                            typefaceCreateFromAsset = Typeface.create(typefaceCreateFromAsset, i2);
                        }
                        map4.put(c0667x1, typefaceCreateFromAsset);
                    }
                } else {
                    str4 = "\n";
                    typefaceCreateFromAsset = null;
                }
                if (typefaceCreateFromAsset == null) {
                    typefaceCreateFromAsset = ua2.d;
                }
            } else {
                ma2 = ma2;
                str4 = "\n";
            }
            if (typefaceCreateFromAsset != null) {
                String str8 = y8.a;
                c0123de.setTypeface(typefaceCreateFromAsset);
                C0719yp c0719yp5 = c0605un.V;
                float fFloatValue3 = c0719yp5 != null ? ((Float) c0719yp5.e()).floatValue() : y8.c;
                c0123de.setTextSize(AbstractC0579tp.c() * fFloatValue3);
                c0123de2.setTypeface(c0123de.getTypeface());
                c0123de2.setTextSize(c0123de.getTextSize());
                float f6 = y8.e / 10.0f;
                C0719yp c0719yp6 = c0605un.U;
                if (c0719yp6 != null) {
                    fFloatValue = ((Float) c0719yp6.e()).floatValue();
                } else {
                    if (ma2 != null) {
                        fFloatValue = ((Float) ma2.e()).floatValue();
                    }
                    fC = ((AbstractC0579tp.c() * f6) * fFloatValue3) / 100.0f;
                    listAsList = Arrays.asList(str8.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll(str4, "\r").split("\r"));
                    size = listAsList.size();
                    i3 = 0;
                    i4 = -1;
                    while (i3 < size) {
                        String str9 = (String) listAsList.get(i3);
                        pointF = y8.m;
                        if (pointF == null) {
                            f = 0.0f;
                        } else {
                            f = pointF.x;
                        }
                        f2 = fC;
                        listW = c0605un.w(str9, f, ua2, 0.0f, f2, false);
                        i5 = 0;
                        while (i5 < listW.size()) {
                            c0577tn = (C0577tn) listW.get(i5);
                            i4++;
                            canvas.save();
                            if (c0605un.v(canvas, y8, i4, c0577tn.b)) {
                                str2 = c0577tn.a;
                                length = 0;
                                while (length < str2.length()) {
                                    iCodePointAt = str2.codePointAt(length);
                                    List list2 = listW;
                                    iCharCount = Character.charCount(iCodePointAt) + length;
                                    int i12 = i5;
                                    while (true) {
                                        if (iCharCount < str2.length()) {
                                            ua = ua2;
                                            break;
                                        }
                                        iCodePointAt2 = str2.codePointAt(iCharCount);
                                        ua = ua2;
                                        if (Character.getType(iCodePointAt2) == 16 && Character.getType(iCodePointAt2) != 27 && Character.getType(iCodePointAt2) != 6 && Character.getType(iCodePointAt2) != 28 && Character.getType(iCodePointAt2) != 8 && Character.getType(iCodePointAt2) != 19) {
                                            break;
                                        }
                                        iCharCount += Character.charCount(iCodePointAt2);
                                        iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
                                        ua2 = ua;
                                    }
                                    j = iCodePointAt;
                                    c0179ff = c0605un.I;
                                    if (c0179ff.c(j) >= 0) {
                                        string = (String) c0179ff.b(j);
                                    } else {
                                        sb = c0605un.C;
                                        sb.setLength(0);
                                        iCharCount2 = length;
                                        while (iCharCount2 < iCharCount) {
                                            int i13 = iCharCount;
                                            int iCodePointAt3 = str2.codePointAt(iCharCount2);
                                            sb.appendCodePoint(iCodePointAt3);
                                            iCharCount2 += Character.charCount(iCodePointAt3);
                                            iCharCount = i13;
                                        }
                                        string = sb.toString();
                                        c0179ff.e(j, string);
                                    }
                                    length += string.length();
                                    if (y8.k) {
                                        s(string, c0123de, canvas);
                                        s(string, c0123de2, canvas);
                                    } else {
                                        s(string, c0123de2, canvas);
                                        s(string, c0123de, canvas);
                                    }
                                    canvas.translate(c0123de.measureText(string) + f2, 0.0f);
                                    c0605un = this;
                                    listW = list2;
                                    f2 = f2;
                                    i5 = i12;
                                    ua2 = ua;
                                }
                            }
                            canvas.restore();
                            i5++;
                            c0605un = this;
                            listW = listW;
                            f2 = f2;
                            ua2 = ua2;
                        }
                        i3++;
                        c0605un = this;
                        fC = f2;
                    }
                }
                f6 += fFloatValue;
                fC = ((AbstractC0579tp.c() * f6) * fFloatValue3) / 100.0f;
                listAsList = Arrays.asList(str8.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll(str4, "\r").split("\r"));
                size = listAsList.size();
                i3 = 0;
                i4 = -1;
                while (i3 < size) {
                    String str10 = (String) listAsList.get(i3);
                    pointF = y8.m;
                    if (pointF == null) {
                        f = 0.0f;
                    } else {
                        f = pointF.x;
                    }
                    f2 = fC;
                    listW = c0605un.w(str10, f, ua2, 0.0f, f2, false);
                    i5 = 0;
                    while (i5 < listW.size()) {
                        c0577tn = (C0577tn) listW.get(i5);
                        i4++;
                        canvas.save();
                        if (c0605un.v(canvas, y8, i4, c0577tn.b)) {
                            str2 = c0577tn.a;
                            length = 0;
                            while (length < str2.length()) {
                                iCodePointAt = str2.codePointAt(length);
                                List list3 = listW;
                                iCharCount = Character.charCount(iCodePointAt) + length;
                                int i14 = i5;
                                while (true) {
                                    if (iCharCount < str2.length()) {
                                        ua = ua2;
                                        break;
                                    }
                                    iCodePointAt2 = str2.codePointAt(iCharCount);
                                    ua = ua2;
                                    if (Character.getType(iCodePointAt2) == 16) {
                                    }
                                    iCharCount += Character.charCount(iCodePointAt2);
                                    iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
                                    ua2 = ua;
                                }
                                j = iCodePointAt;
                                c0179ff = c0605un.I;
                                if (c0179ff.c(j) >= 0) {
                                    string = (String) c0179ff.b(j);
                                } else {
                                    sb = c0605un.C;
                                    sb.setLength(0);
                                    iCharCount2 = length;
                                    while (iCharCount2 < iCharCount) {
                                        int i15 = iCharCount;
                                        int iCodePointAt4 = str2.codePointAt(iCharCount2);
                                        sb.appendCodePoint(iCodePointAt4);
                                        iCharCount2 += Character.charCount(iCodePointAt4);
                                        iCharCount = i15;
                                    }
                                    string = sb.toString();
                                    c0179ff.e(j, string);
                                }
                                length += string.length();
                                if (y8.k) {
                                    s(string, c0123de, canvas);
                                    s(string, c0123de2, canvas);
                                } else {
                                    s(string, c0123de2, canvas);
                                    s(string, c0123de, canvas);
                                }
                                canvas.translate(c0123de.measureText(string) + f2, 0.0f);
                                c0605un = this;
                                listW = list3;
                                f2 = f2;
                                i5 = i14;
                                ua2 = ua;
                            }
                        }
                        canvas.restore();
                        i5++;
                        c0605un = this;
                        listW = listW;
                        f2 = f2;
                        ua2 = ua2;
                    }
                    i3++;
                    c0605un = this;
                    fC = f2;
                }
            }
            canvas2 = canvas;
        } else {
            C0719yp c0719yp7 = c0605un.V;
            float fFloatValue4 = c0719yp7 != null ? ((Float) c0719yp7.e()).floatValue() : y8.c;
            AbstractC0579tp.d(matrix);
            float f7 = fFloatValue4 / 100.0f;
            List listAsList2 = Arrays.asList(y8.a.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
            int size3 = listAsList2.size();
            float f8 = y8.e / 10.0f;
            C0719yp c0719yp8 = c0605un.U;
            if (c0719yp8 != null) {
                fFloatValue2 = ((Float) c0719yp8.e()).floatValue();
            } else {
                if (ma2 != null) {
                    fFloatValue2 = ((Float) ma2.e()).floatValue();
                }
                f3 = f8;
                i6 = 0;
                i7 = -1;
                while (i6 < size3) {
                    String str11 = (String) listAsList2.get(i6);
                    pointF2 = y8.m;
                    if (pointF2 == null) {
                        f4 = 0.0f;
                    } else {
                        f4 = pointF2.x;
                    }
                    f5 = f7;
                    int i16 = size3;
                    int i17 = i6;
                    listW2 = c0605un.w(str11, f4, ua2, f5, f3, true);
                    i8 = 0;
                    while (i8 < listW2.size()) {
                        c0577tn2 = (C0577tn) listW2.get(i8);
                        List list4 = listW2;
                        i7++;
                        canvas2.save();
                        int i18 = i8;
                        if (c0605un.v(canvas2, y8, i7, c0577tn2.b)) {
                            str3 = c0577tn2.a;
                            i9 = 0;
                            while (i9 < str3.length()) {
                                String str12 = str3;
                                wa = (Wa) c0346lf.h.b(Wa.a(str6, str3.charAt(i9), str5));
                                if (wa == null) {
                                    f3 = f3;
                                    i9 = i9;
                                    listAsList2 = listAsList2;
                                    str5 = str5;
                                } else {
                                    map = c0605un.H;
                                    if (map.containsKey(wa)) {
                                        list = (List) map.get(wa);
                                    } else {
                                        arrayList = wa.a;
                                        size2 = arrayList.size();
                                        arrayList2 = new ArrayList(size2);
                                        i10 = 0;
                                        while (i10 < size2) {
                                            arrayList2.add(new L7(bVar, c0605un, (Hl) arrayList.get(i10), c0346lf));
                                            i10++;
                                            size2 = size2;
                                            arrayList = arrayList;
                                        }
                                        map.put(wa, arrayList2);
                                        list = arrayList2;
                                    }
                                    i11 = 0;
                                    while (i11 < list.size()) {
                                        pathH = ((L7) list.get(i11)).h();
                                        pathH.computeBounds(c0605un.D, false);
                                        Matrix matrix2 = c0605un.E;
                                        matrix2.reset();
                                        List list5 = list;
                                        matrix2.preTranslate(0.0f, (-y8.g) * AbstractC0579tp.c());
                                        matrix2.preScale(f5, f5);
                                        pathH.transform(matrix2);
                                        if (y8.k) {
                                            t(pathH, c0123de, canvas2);
                                            t(pathH, c0123de2, canvas2);
                                        } else {
                                            t(pathH, c0123de2, canvas2);
                                            t(pathH, c0123de, canvas2);
                                        }
                                        i11++;
                                        list = list5;
                                    }
                                    canvas2.translate((AbstractC0579tp.c() * ((float) wa.c) * f5) + f3, 0.0f);
                                }
                                i9++;
                                str3 = str12;
                                f3 = f3;
                                listAsList2 = listAsList2;
                                str5 = str5;
                            }
                        }
                        float f9 = f3;
                        List list6 = listAsList2;
                        String str13 = str5;
                        canvas2.restore();
                        i8 = i18 + 1;
                        listW2 = list4;
                        f3 = f9;
                        listAsList2 = list6;
                        str5 = str13;
                    }
                    i6 = i17 + 1;
                    size3 = i16;
                    f7 = f5;
                }
            }
            f8 += fFloatValue2;
            f3 = f8;
            i6 = 0;
            i7 = -1;
            while (i6 < size3) {
                String str14 = (String) listAsList2.get(i6);
                pointF2 = y8.m;
                if (pointF2 == null) {
                    f4 = 0.0f;
                } else {
                    f4 = pointF2.x;
                }
                f5 = f7;
                int i19 = size3;
                int i110 = i6;
                listW2 = c0605un.w(str14, f4, ua2, f5, f3, true);
                i8 = 0;
                while (i8 < listW2.size()) {
                    c0577tn2 = (C0577tn) listW2.get(i8);
                    List list7 = listW2;
                    i7++;
                    canvas2.save();
                    int i111 = i8;
                    if (c0605un.v(canvas2, y8, i7, c0577tn2.b)) {
                        str3 = c0577tn2.a;
                        i9 = 0;
                        while (i9 < str3.length()) {
                            String str15 = str3;
                            wa = (Wa) c0346lf.h.b(Wa.a(str6, str3.charAt(i9), str5));
                            if (wa == null) {
                                f3 = f3;
                                i9 = i9;
                                listAsList2 = listAsList2;
                                str5 = str5;
                            } else {
                                map = c0605un.H;
                                if (map.containsKey(wa)) {
                                    list = (List) map.get(wa);
                                } else {
                                    arrayList = wa.a;
                                    size2 = arrayList.size();
                                    arrayList2 = new ArrayList(size2);
                                    i10 = 0;
                                    while (i10 < size2) {
                                        arrayList2.add(new L7(bVar, c0605un, (Hl) arrayList.get(i10), c0346lf));
                                        i10++;
                                        size2 = size2;
                                        arrayList = arrayList;
                                    }
                                    map.put(wa, arrayList2);
                                    list = arrayList2;
                                }
                                i11 = 0;
                                while (i11 < list.size()) {
                                    pathH = ((L7) list.get(i11)).h();
                                    pathH.computeBounds(c0605un.D, false);
                                    Matrix matrix3 = c0605un.E;
                                    matrix3.reset();
                                    List list8 = list;
                                    matrix3.preTranslate(0.0f, (-y8.g) * AbstractC0579tp.c());
                                    matrix3.preScale(f5, f5);
                                    pathH.transform(matrix3);
                                    if (y8.k) {
                                        t(pathH, c0123de, canvas2);
                                        t(pathH, c0123de2, canvas2);
                                    } else {
                                        t(pathH, c0123de2, canvas2);
                                        t(pathH, c0123de, canvas2);
                                    }
                                    i11++;
                                    list = list8;
                                }
                                canvas2.translate((AbstractC0579tp.c() * ((float) wa.c) * f5) + f3, 0.0f);
                            }
                            i9++;
                            str3 = str15;
                            f3 = f3;
                            listAsList2 = listAsList2;
                            str5 = str5;
                        }
                    }
                    float f10 = f3;
                    List list9 = listAsList2;
                    String str16 = str5;
                    canvas2.restore();
                    i8 = i111 + 1;
                    listW2 = list7;
                    f3 = f10;
                    listAsList2 = list9;
                    str5 = str16;
                }
                i6 = i110 + 1;
                size3 = i19;
                f7 = f5;
            }
        }
        canvas2.restore();
    }

    public final C0577tn u(int i) {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size(); size < i; size++) {
            C0577tn c0577tn = new C0577tn();
            c0577tn.a = "";
            c0577tn.b = 0.0f;
            arrayList.add(c0577tn);
        }
        return (C0577tn) arrayList.get(i - 1);
    }

    public final boolean v(Canvas canvas, Y8 y8, int i, float f) {
        PointF pointF = y8.l;
        PointF pointF2 = y8.m;
        float fC = AbstractC0579tp.c();
        float f2 = (i * y8.f * fC) + (pointF == null ? 0.0f : (y8.f * fC) + pointF.y);
        if (this.L.v && pointF2 != null && pointF != null && f2 >= pointF.y + pointF2.y + y8.c) {
            return false;
        }
        float f3 = pointF == null ? 0.0f : pointF.x;
        float f4 = pointF2 != null ? pointF2.x : 0.0f;
        int iOrdinal = y8.d.ordinal();
        if (iOrdinal == 0) {
            canvas.translate(f3, f2);
            return true;
        }
        if (iOrdinal == 1) {
            canvas.translate((f3 + f4) - f, f2);
            return true;
        }
        if (iOrdinal != 2) {
            return true;
        }
        canvas.translate(((f4 / 2.0f) + f3) - (f / 2.0f), f2);
        return true;
    }

    public final List w(String str, float f, Ua ua, float f2, float f3, boolean z) {
        float fMeasureText;
        int i = 0;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (z) {
                Wa wa = (Wa) this.M.h.b(Wa.a(ua.a, cCharAt, ua.c));
                if (wa != null) {
                    fMeasureText = (AbstractC0579tp.c() * ((float) wa.c) * f2) + f3;
                }
            } else {
                fMeasureText = this.F.measureText(str.substring(i4, i4 + 1)) + f3;
            }
            if (cCharAt == ' ') {
                z2 = true;
                f6 = fMeasureText;
            } else if (z2) {
                z2 = false;
                i3 = i4;
                f5 = fMeasureText;
            } else {
                f5 += fMeasureText;
            }
            f4 += fMeasureText;
            if (f > 0.0f && f4 >= f && cCharAt != ' ') {
                i++;
                C0577tn c0577tnU = u(i);
                if (i3 == i2) {
                    String strSubstring = str.substring(i2, i4);
                    String strTrim = strSubstring.trim();
                    float length = (f4 - fMeasureText) - ((strTrim.length() - strSubstring.length()) * f6);
                    c0577tnU.a = strTrim;
                    c0577tnU.b = length;
                    i2 = i4;
                    i3 = i2;
                    f4 = fMeasureText;
                    f5 = f4;
                } else {
                    String strSubstring2 = str.substring(i2, i3 - 1);
                    String strTrim2 = strSubstring2.trim();
                    float length2 = ((f4 - f5) - ((strSubstring2.length() - strTrim2.length()) * f6)) - f6;
                    c0577tnU.a = strTrim2;
                    c0577tnU.b = length2;
                    f4 = f5;
                    i2 = i3;
                }
            }
        }
        if (f4 > 0.0f) {
            i++;
            C0577tn c0577tnU2 = u(i);
            c0577tnU2.a = str.substring(i2);
            c0577tnU2.b = f4;
        }
        return this.J.subList(0, i);
    }
}
