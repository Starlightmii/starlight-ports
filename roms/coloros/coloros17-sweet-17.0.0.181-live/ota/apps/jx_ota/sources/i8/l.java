package i8;

import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import d8.p;
import d8.r;
import h8.m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class l extends c {
    public final StringBuilder C;
    public final RectF D;
    public final Matrix E;
    public final b8.a F;
    public final b8.a G;
    public final HashMap H;
    public final k.e I;
    public final ArrayList J;
    public final d8.f K;
    public final com.oplus.anim.i L;
    public final com.oplus.anim.a M;
    public final d8.f N;
    public r O;
    public final d8.f P;
    public r Q;
    public final d8.i R;
    public r S;
    public final d8.i T;
    public r U;
    public r V;
    public r W;

    public l(com.oplus.anim.i iVar, g gVar) {
        g8.b bVar;
        g8.b bVar2;
        g8.a aVar;
        g8.a aVar2;
        super(iVar, gVar);
        this.C = new StringBuilder(2);
        this.D = new RectF();
        this.E = new Matrix();
        b8.a aVar3 = new b8.a(1, 1);
        aVar3.setStyle(Paint.Style.FILL);
        this.F = aVar3;
        b8.a aVar4 = new b8.a(1, 2);
        aVar4.setStyle(Paint.Style.STROKE);
        this.G = aVar4;
        this.H = new HashMap();
        this.I = new k.e();
        this.J = new ArrayList();
        this.L = iVar;
        this.M = gVar.f9895b;
        d8.f fVar = new d8.f((List) gVar.f9908q.f2749b, 2);
        this.K = fVar;
        fVar.a(this);
        d(fVar);
        jc.i iVar2 = gVar.f9909r;
        if (iVar2 != null && (aVar2 = (g8.a) iVar2.f10448a) != null) {
            d8.e eVarC = aVar2.c();
            this.N = (d8.f) eVarC;
            eVarC.a(this);
            d(eVarC);
        }
        if (iVar2 != null && (aVar = (g8.a) iVar2.f10449b) != null) {
            d8.e eVarC2 = aVar.c();
            this.P = (d8.f) eVarC2;
            eVarC2.a(this);
            d(eVarC2);
        }
        if (iVar2 != null && (bVar2 = (g8.b) iVar2.c) != null) {
            d8.e eVarC3 = bVar2.c();
            this.R = (d8.i) eVarC3;
            eVarC3.a(this);
            d(eVarC3);
        }
        if (iVar2 == null || (bVar = (g8.b) iVar2.d) == null) {
            return;
        }
        d8.e eVarC4 = bVar.c();
        this.T = (d8.i) eVarC4;
        eVarC4.a(this);
        d(eVarC4);
    }

    public static void t(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    public static void u(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    public static void w(Canvas canvas, f8.b bVar, int i9, float f3) {
        PointF pointF = bVar.f8873l;
        PointF pointF2 = bVar.f8874m;
        float fC = l8.f.c();
        float f10 = (i9 * bVar.f8867f * fC) + (pointF == null ? 0.0f : (bVar.f8867f * fC) + pointF.y);
        float f11 = pointF == null ? 0.0f : pointF.x;
        float f12 = pointF2 != null ? pointF2.x : 0.0f;
        int i10 = j.f9915a[bVar.d.ordinal()];
        if (i10 == 1) {
            canvas.translate(f11, f10);
        } else if (i10 == 2) {
            canvas.translate((f11 + f12) - f3, f10);
        } else {
            if (i10 != 3) {
                return;
            }
            canvas.translate(((f12 / 2.0f) + f11) - (f3 / 2.0f), f10);
        }
    }

    @Override // i8.c, c8.e
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        super.a(rectF, matrix, z10);
        com.oplus.anim.a aVar = this.M;
        rectF.set(0.0f, 0.0f, aVar.f7244j.width(), aVar.f7244j.height());
    }

    @Override // i8.c, f8.g
    public final void g(ColorFilter colorFilter, com.oplus.drs.core.rt.c cVar) {
        super.g(colorFilter, cVar);
        PointF pointF = com.oplus.anim.k.f7282a;
        if (colorFilter == 1) {
            r rVar = this.O;
            if (rVar != null) {
                p(rVar);
            }
            r rVar2 = new r(cVar, null);
            this.O = rVar2;
            rVar2.a(this);
            d(this.O);
            return;
        }
        if (colorFilter == 2) {
            r rVar3 = this.Q;
            if (rVar3 != null) {
                p(rVar3);
            }
            r rVar4 = new r(cVar, null);
            this.Q = rVar4;
            rVar4.a(this);
            d(this.Q);
            return;
        }
        if (colorFilter == com.oplus.anim.k.f7293n) {
            r rVar5 = this.S;
            if (rVar5 != null) {
                p(rVar5);
            }
            r rVar6 = new r(cVar, null);
            this.S = rVar6;
            rVar6.a(this);
            d(this.S);
            return;
        }
        if (colorFilter == com.oplus.anim.k.f7294o) {
            r rVar7 = this.U;
            if (rVar7 != null) {
                p(rVar7);
            }
            r rVar8 = new r(cVar, null);
            this.U = rVar8;
            rVar8.a(this);
            d(this.U);
            return;
        }
        if (colorFilter == com.oplus.anim.k.A) {
            r rVar9 = this.V;
            if (rVar9 != null) {
                p(rVar9);
            }
            r rVar10 = new r(cVar, null);
            this.V = rVar10;
            rVar10.a(this);
            d(this.V);
            return;
        }
        if (colorFilter != com.oplus.anim.k.H) {
            if (colorFilter == com.oplus.anim.k.J) {
                d8.f fVar = this.K;
                fVar.getClass();
                fVar.k(new p(new m8.a(), cVar, new f8.b()));
                return;
            }
            return;
        }
        r rVar11 = this.W;
        if (rVar11 != null) {
            p(rVar11);
        }
        r rVar12 = new r(cVar, null);
        this.W = rVar12;
        rVar12.a(this);
        d(this.W);
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0376  */
    /* JADX WARN: Code duplicated, block: B:142:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:144:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:145:0x0400  */
    /* JADX WARN: Code duplicated, block: B:149:0x0414  */
    /* JADX WARN: Code duplicated, block: B:152:0x042f  */
    /* JADX WARN: Code duplicated, block: B:155:0x0445  */
    /* JADX WARN: Code duplicated, block: B:171:0x0494  */
    /* JADX WARN: Code duplicated, block: B:174:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:175:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:177:0x04b5 A[LOOP:9: B:176:0x04b3->B:177:0x04b5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:181:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:182:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:203:0x0489 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0141  */
    /* JADX WARN: Code duplicated, block: B:49:0x014c  */
    /* JADX WARN: Code duplicated, block: B:50:0x014e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0172  */
    /* JADX WARN: Code duplicated, block: B:57:0x018b  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:63:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:65:0x01d3 A[LOOP:4: B:64:0x01d1->B:65:0x01d3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:70:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:72:0x0229  */
    /* JADX WARN: Code duplicated, block: B:73:0x0230  */
    @Override // i8.c
    public final void k(Canvas canvas, Matrix matrix, int i9) {
        f8.d dVar;
        String str;
        String str2;
        Typeface typefaceCreateFromAsset;
        int i10;
        float fFloatValue;
        float fC;
        List listAsList;
        int size;
        int i11;
        PointF pointF;
        float f3;
        List listX;
        int i12;
        int i13;
        String str3;
        int length;
        int iCodePointAt;
        int iCharCount;
        f8.d dVar2;
        List list;
        long j2;
        k.e eVar;
        StringBuilder sb2;
        int iCharCount2;
        String string;
        int iCodePointAt2;
        float fFloatValue2;
        float f10;
        int i14;
        PointF pointF2;
        float f11;
        float f12;
        String str4;
        List listX2;
        int i15;
        int i16;
        String str5;
        int i17;
        f8.e eVar2;
        HashMap map;
        ArrayList arrayList;
        int size2;
        ArrayList arrayList2;
        int i18;
        List list2;
        int i19;
        float f13;
        Path pathF;
        f8.b bVar = (f8.b) this.K.f();
        com.oplus.anim.a aVar = this.M;
        f8.d dVar3 = (f8.d) aVar.f7239e.get(bVar.f8865b);
        if (dVar3 == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        r rVar = this.O;
        b8.a aVar2 = this.F;
        if (rVar != null) {
            aVar2.setColor(((Integer) rVar.f()).intValue());
        } else {
            d8.f fVar = this.N;
            if (fVar != null) {
                aVar2.setColor(((Integer) fVar.f()).intValue());
            } else {
                aVar2.setColor(bVar.f8869h);
            }
        }
        r rVar2 = this.Q;
        b8.a aVar3 = this.G;
        if (rVar2 != null) {
            aVar3.setColor(((Integer) rVar2.f()).intValue());
        } else {
            d8.f fVar2 = this.P;
            if (fVar2 != null) {
                aVar3.setColor(((Integer) fVar2.f()).intValue());
            } else {
                aVar3.setColor(bVar.f8870i);
            }
        }
        d8.e eVar3 = (d8.e) this.f9890w.f8534j;
        int iIntValue = ((eVar3 == null ? 100 : ((Integer) eVar3.f()).intValue()) * 255) / 100;
        aVar2.setAlpha(iIntValue);
        aVar3.setAlpha(iIntValue);
        r rVar3 = this.S;
        if (rVar3 != null) {
            aVar3.setStrokeWidth(((Float) rVar3.f()).floatValue());
        } else {
            d8.i iVar = this.R;
            if (iVar != null) {
                aVar3.setStrokeWidth(((Float) iVar.f()).floatValue());
            } else {
                aVar3.setStrokeWidth(l8.f.c() * bVar.f8871j);
            }
        }
        com.oplus.anim.i iVar2 = this.L;
        Map map2 = iVar2.f7273p;
        d8.i iVar3 = this.T;
        String str6 = "\u0003";
        int i20 = -1;
        String str7 = dVar3.c;
        String str8 = dVar3.f8877a;
        if (map2 != null || iVar2.f7265a.f7241g.c <= 0) {
            r rVar4 = this.W;
            if (rVar4 == null || (typefaceCreateFromAsset = (Typeface) rVar4.f()) == null) {
                Map map3 = iVar2.f7273p;
                if (map3 != null) {
                    if (map3.containsKey(str8)) {
                        typefaceCreateFromAsset = (Typeface) map3.get(str8);
                        str2 = "\n";
                        str6 = "\u0003";
                        dVar = dVar3;
                    } else {
                        dVar = dVar3;
                        String str9 = dVar.f8878b;
                        if (map3.containsKey(str9)) {
                            typefaceCreateFromAsset = (Typeface) map3.get(str9);
                        } else {
                            String strE = dc.a.e(str8, "-", str);
                            if (map3.containsKey(strE)) {
                                str = str7;
                                typefaceCreateFromAsset = (Typeface) map3.get(strE);
                            }
                        }
                        str2 = "\n";
                        str6 = "\u0003";
                    }
                    if (typefaceCreateFromAsset == null) {
                        typefaceCreateFromAsset = dVar.d;
                    }
                } else {
                    dVar = dVar3;
                    str = str7;
                }
                str = str7;
                com.oplus.ota.enterprise.download.b bVarH = iVar2.h();
                if (bVarH != null) {
                    f8.i iVar4 = (f8.i) bVarH.f8018b;
                    iVar4.f8887b = str8;
                    iVar4.c = str;
                    HashMap map4 = (HashMap) bVarH.c;
                    Typeface typeface = (Typeface) map4.get(iVar4);
                    if (typeface != null) {
                        str6 = "\u0003";
                        typefaceCreateFromAsset = typeface;
                        str2 = "\n";
                    } else {
                        HashMap map5 = (HashMap) bVarH.d;
                        Typeface typeface2 = (Typeface) map5.get(str8);
                        if (typeface2 != null) {
                            typefaceCreateFromAsset = typeface2;
                            str2 = "\n";
                        } else {
                            str2 = "\n";
                            Typeface typeface3 = dVar.d;
                            if (typeface3 != null) {
                                typefaceCreateFromAsset = typeface3;
                            } else {
                                typefaceCreateFromAsset = Typeface.createFromAsset((AssetManager) bVarH.f8019e, "fonts/" + str8 + ((String) bVarH.f8020f));
                                map5.put(str8, typefaceCreateFromAsset);
                            }
                        }
                        boolean zContains = str.contains("Italic");
                        boolean zContains2 = str.contains("Bold");
                        if (zContains && zContains2) {
                            i10 = 3;
                        } else if (zContains) {
                            i10 = 2;
                        } else {
                            i10 = zContains2 ? 1 : 0;
                        }
                        if (typefaceCreateFromAsset.getStyle() != i10) {
                            typefaceCreateFromAsset = Typeface.create(typefaceCreateFromAsset, i10);
                        }
                        map4.put(iVar4, typefaceCreateFromAsset);
                    }
                } else {
                    str2 = "\n";
                    str6 = "\u0003";
                    typefaceCreateFromAsset = null;
                }
                if (typefaceCreateFromAsset == null) {
                    typefaceCreateFromAsset = dVar.d;
                }
            } else {
                str2 = "\n";
                str6 = "\u0003";
                dVar = dVar3;
            }
            if (typefaceCreateFromAsset != null) {
                String str10 = bVar.f8864a;
                aVar2.setTypeface(typefaceCreateFromAsset);
                r rVar5 = this.V;
                float fFloatValue3 = rVar5 != null ? ((Float) rVar5.f()).floatValue() : bVar.c;
                aVar2.setTextSize(l8.f.c() * fFloatValue3);
                aVar3.setTypeface(aVar2.getTypeface());
                aVar3.setTextSize(aVar2.getTextSize());
                float f14 = bVar.f8866e / 10.0f;
                r rVar6 = this.U;
                if (rVar6 != null) {
                    fFloatValue = ((Float) rVar6.f()).floatValue();
                } else {
                    if (iVar3 != null) {
                        fFloatValue = ((Float) iVar3.f()).floatValue();
                    }
                    fC = ((l8.f.c() * f14) * fFloatValue3) / 100.0f;
                    listAsList = Arrays.asList(str10.replaceAll("\r\n", "\r").replaceAll(str6, "\r").replaceAll(str2, "\r").split("\r"));
                    size = listAsList.size();
                    for (i11 = 0; i11 < size; i11++) {
                        String str11 = (String) listAsList.get(i11);
                        pointF = bVar.f8874m;
                        if (pointF == null) {
                            f3 = 0.0f;
                        } else {
                            f3 = pointF.x;
                        }
                        listX = x(str11, f3, dVar, 0.0f, fC, false);
                        for (i12 = 0; i12 < listX.size(); i12++) {
                            k kVar = (k) listX.get(i12);
                            i13 = i20 + 1;
                            canvas.save();
                            w(canvas, bVar, i13, kVar.f9917b);
                            str3 = kVar.f9916a;
                            length = 0;
                            while (length < str3.length()) {
                                iCodePointAt = str3.codePointAt(length);
                                List list3 = listX;
                                iCharCount = Character.charCount(iCodePointAt) + length;
                                int i21 = i13;
                                while (true) {
                                    if (iCharCount < str3.length()) {
                                        dVar2 = dVar;
                                        list = listAsList;
                                        break;
                                    }
                                    iCodePointAt2 = str3.codePointAt(iCharCount);
                                    dVar2 = dVar;
                                    list = listAsList;
                                    if (Character.getType(iCodePointAt2) == 16 && Character.getType(iCodePointAt2) != 27 && Character.getType(iCodePointAt2) != 6 && Character.getType(iCodePointAt2) != 28 && Character.getType(iCodePointAt2) != 8 && Character.getType(iCodePointAt2) != 19) {
                                        break;
                                    }
                                    iCharCount += Character.charCount(iCodePointAt2);
                                    iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
                                    listAsList = list;
                                    dVar = dVar2;
                                }
                                j2 = iCodePointAt;
                                eVar = this.I;
                                if (eVar.f10562a) {
                                    eVar.c();
                                }
                                int i22 = size;
                                if (k.d.b(eVar.f10563b, eVar.d, j2) >= 0) {
                                    string = (String) eVar.d(null, j2);
                                } else {
                                    sb2 = this.C;
                                    sb2.setLength(0);
                                    iCharCount2 = length;
                                    while (iCharCount2 < iCharCount) {
                                        int i23 = iCharCount;
                                        int iCodePointAt3 = str3.codePointAt(iCharCount2);
                                        sb2.appendCodePoint(iCodePointAt3);
                                        iCharCount2 += Character.charCount(iCodePointAt3);
                                        iCharCount = i23;
                                    }
                                    string = sb2.toString();
                                    eVar.e(string, j2);
                                }
                                length += string.length();
                                if (bVar.f8872k) {
                                    t(string, aVar2, canvas);
                                    t(string, aVar3, canvas);
                                } else {
                                    t(string, aVar3, canvas);
                                    t(string, aVar2, canvas);
                                }
                                canvas.translate(aVar2.measureText(string) + fC, 0.0f);
                                listX = list3;
                                i13 = i21;
                                listAsList = list;
                                size = i22;
                                dVar = dVar2;
                            }
                            i20 = i13;
                            canvas.restore();
                        }
                    }
                }
                f14 += fFloatValue;
                fC = ((l8.f.c() * f14) * fFloatValue3) / 100.0f;
                listAsList = Arrays.asList(str10.replaceAll("\r\n", "\r").replaceAll(str6, "\r").replaceAll(str2, "\r").split("\r"));
                size = listAsList.size();
                while (i11 < size) {
                    String str12 = (String) listAsList.get(i11);
                    pointF = bVar.f8874m;
                    if (pointF == null) {
                        f3 = 0.0f;
                    } else {
                        f3 = pointF.x;
                    }
                    listX = x(str12, f3, dVar, 0.0f, fC, false);
                    while (i12 < listX.size()) {
                        k kVar2 = (k) listX.get(i12);
                        i13 = i20 + 1;
                        canvas.save();
                        w(canvas, bVar, i13, kVar2.f9917b);
                        str3 = kVar2.f9916a;
                        length = 0;
                        while (length < str3.length()) {
                            iCodePointAt = str3.codePointAt(length);
                            List list4 = listX;
                            iCharCount = Character.charCount(iCodePointAt) + length;
                            int i24 = i13;
                            while (true) {
                                if (iCharCount < str3.length()) {
                                    dVar2 = dVar;
                                    list = listAsList;
                                    break;
                                }
                                iCodePointAt2 = str3.codePointAt(iCharCount);
                                dVar2 = dVar;
                                list = listAsList;
                                if (Character.getType(iCodePointAt2) == 16) {
                                }
                                iCharCount += Character.charCount(iCodePointAt2);
                                iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
                                listAsList = list;
                                dVar = dVar2;
                            }
                            j2 = iCodePointAt;
                            eVar = this.I;
                            if (eVar.f10562a) {
                                eVar.c();
                            }
                            int i25 = size;
                            if (k.d.b(eVar.f10563b, eVar.d, j2) >= 0) {
                                string = (String) eVar.d(null, j2);
                            } else {
                                sb2 = this.C;
                                sb2.setLength(0);
                                iCharCount2 = length;
                                while (iCharCount2 < iCharCount) {
                                    int i26 = iCharCount;
                                    int iCodePointAt4 = str3.codePointAt(iCharCount2);
                                    sb2.appendCodePoint(iCodePointAt4);
                                    iCharCount2 += Character.charCount(iCodePointAt4);
                                    iCharCount = i26;
                                }
                                string = sb2.toString();
                                eVar.e(string, j2);
                            }
                            length += string.length();
                            if (bVar.f8872k) {
                                t(string, aVar2, canvas);
                                t(string, aVar3, canvas);
                            } else {
                                t(string, aVar3, canvas);
                                t(string, aVar2, canvas);
                            }
                            canvas.translate(aVar2.measureText(string) + fC, 0.0f);
                            listX = list4;
                            i13 = i24;
                            listAsList = list;
                            size = i25;
                            dVar = dVar2;
                        }
                        i20 = i13;
                        canvas.restore();
                    }
                }
            }
        } else {
            r rVar7 = this.V;
            float fFloatValue4 = rVar7 != null ? ((Float) rVar7.f()).floatValue() : bVar.c;
            l8.f.e(matrix);
            float f15 = fFloatValue4 / 100.0f;
            List listAsList2 = Arrays.asList(bVar.f8864a.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
            int size3 = listAsList2.size();
            float f16 = bVar.f8866e / 10.0f;
            r rVar8 = this.U;
            if (rVar8 != null) {
                fFloatValue2 = ((Float) rVar8.f()).floatValue();
            } else {
                if (iVar3 != null) {
                    fFloatValue2 = ((Float) iVar3.f()).floatValue();
                }
                f10 = f16;
                i14 = 0;
                while (i14 < size3) {
                    String str13 = (String) listAsList2.get(i14);
                    pointF2 = bVar.f8874m;
                    if (pointF2 == null) {
                        f11 = 0.0f;
                    } else {
                        f11 = pointF2.x;
                    }
                    f12 = f15;
                    int i27 = i14;
                    f8.d dVar4 = dVar3;
                    int i28 = size3;
                    List list5 = listAsList2;
                    f8.d dVar5 = dVar3;
                    str4 = str8;
                    listX2 = x(str13, f11, dVar4, f12, f10, true);
                    i15 = 0;
                    while (i15 < listX2.size()) {
                        k kVar3 = (k) listX2.get(i15);
                        i16 = i20 + 1;
                        canvas.save();
                        w(canvas, bVar, i16, kVar3.f9917b);
                        str5 = kVar3.f9916a;
                        i17 = 0;
                        while (i17 < str5.length()) {
                            List list6 = listX2;
                            eVar2 = (f8.e) aVar.f7241g.c(f8.e.a(str5.charAt(i17), str4, str7), null);
                            if (eVar2 == null) {
                                f13 = f12;
                                str5 = str5;
                                i16 = i16;
                                str7 = str7;
                            } else {
                                map = this.H;
                                if (map.containsKey(eVar2)) {
                                    list2 = (List) map.get(eVar2);
                                } else {
                                    arrayList = eVar2.f8879a;
                                    size2 = arrayList.size();
                                    arrayList2 = new ArrayList(size2);
                                    i18 = 0;
                                    while (i18 < size2) {
                                        arrayList2.add(new c8.d(iVar2, this, (m) arrayList.get(i18), aVar));
                                        i18++;
                                        arrayList = arrayList;
                                        size2 = size2;
                                    }
                                    map.put(eVar2, arrayList2);
                                    list2 = arrayList2;
                                }
                                i19 = 0;
                                while (i19 < list2.size()) {
                                    pathF = ((c8.d) list2.get(i19)).f();
                                    pathF.computeBounds(this.D, false);
                                    Matrix matrix2 = this.E;
                                    matrix2.reset();
                                    List list7 = list2;
                                    matrix2.preTranslate(0.0f, (-bVar.f8868g) * l8.f.c());
                                    float f17 = f12;
                                    matrix2.preScale(f17, f17);
                                    pathF.transform(matrix2);
                                    if (bVar.f8872k) {
                                        u(pathF, aVar2, canvas);
                                        u(pathF, aVar3, canvas);
                                    } else {
                                        u(pathF, aVar3, canvas);
                                        u(pathF, aVar2, canvas);
                                    }
                                    i19++;
                                    f12 = f17;
                                    list2 = list7;
                                }
                                f13 = f12;
                                canvas.translate((l8.f.c() * ((float) eVar2.c) * f13) + f10, 0.0f);
                            }
                            i17++;
                            f12 = f13;
                            str5 = str5;
                            listX2 = list6;
                            i16 = i16;
                            str7 = str7;
                        }
                        canvas.restore();
                        i15++;
                        listX2 = listX2;
                        i20 = i16;
                    }
                    i14 = i27 + 1;
                    f15 = f12;
                    str8 = str4;
                    size3 = i28;
                    listAsList2 = list5;
                    dVar3 = dVar5;
                }
            }
            f16 += fFloatValue2;
            f10 = f16;
            i14 = 0;
            while (i14 < size3) {
                String str14 = (String) listAsList2.get(i14);
                pointF2 = bVar.f8874m;
                if (pointF2 == null) {
                    f11 = 0.0f;
                } else {
                    f11 = pointF2.x;
                }
                f12 = f15;
                int i29 = i14;
                f8.d dVar6 = dVar3;
                int i210 = size3;
                List list8 = listAsList2;
                f8.d dVar7 = dVar3;
                str4 = str8;
                listX2 = x(str14, f11, dVar6, f12, f10, true);
                i15 = 0;
                while (i15 < listX2.size()) {
                    k kVar4 = (k) listX2.get(i15);
                    i16 = i20 + 1;
                    canvas.save();
                    w(canvas, bVar, i16, kVar4.f9917b);
                    str5 = kVar4.f9916a;
                    i17 = 0;
                    while (i17 < str5.length()) {
                        List list9 = listX2;
                        eVar2 = (f8.e) aVar.f7241g.c(f8.e.a(str5.charAt(i17), str4, str7), null);
                        if (eVar2 == null) {
                            f13 = f12;
                            str5 = str5;
                            i16 = i16;
                            str7 = str7;
                        } else {
                            map = this.H;
                            if (map.containsKey(eVar2)) {
                                list2 = (List) map.get(eVar2);
                            } else {
                                arrayList = eVar2.f8879a;
                                size2 = arrayList.size();
                                arrayList2 = new ArrayList(size2);
                                i18 = 0;
                                while (i18 < size2) {
                                    arrayList2.add(new c8.d(iVar2, this, (m) arrayList.get(i18), aVar));
                                    i18++;
                                    arrayList = arrayList;
                                    size2 = size2;
                                }
                                map.put(eVar2, arrayList2);
                                list2 = arrayList2;
                            }
                            i19 = 0;
                            while (i19 < list2.size()) {
                                pathF = ((c8.d) list2.get(i19)).f();
                                pathF.computeBounds(this.D, false);
                                Matrix matrix3 = this.E;
                                matrix3.reset();
                                List list10 = list2;
                                matrix3.preTranslate(0.0f, (-bVar.f8868g) * l8.f.c());
                                float f18 = f12;
                                matrix3.preScale(f18, f18);
                                pathF.transform(matrix3);
                                if (bVar.f8872k) {
                                    u(pathF, aVar2, canvas);
                                    u(pathF, aVar3, canvas);
                                } else {
                                    u(pathF, aVar3, canvas);
                                    u(pathF, aVar2, canvas);
                                }
                                i19++;
                                f12 = f18;
                                list2 = list10;
                            }
                            f13 = f12;
                            canvas.translate((l8.f.c() * ((float) eVar2.c) * f13) + f10, 0.0f);
                        }
                        i17++;
                        f12 = f13;
                        str5 = str5;
                        listX2 = list9;
                        i16 = i16;
                        str7 = str7;
                    }
                    canvas.restore();
                    i15++;
                    listX2 = listX2;
                    i20 = i16;
                }
                i14 = i29 + 1;
                f15 = f12;
                str8 = str4;
                size3 = i210;
                listAsList2 = list8;
                dVar3 = dVar7;
            }
        }
        canvas.restore();
    }

    public final k v(int i9) {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size(); size < i9; size++) {
            k kVar = new k();
            kVar.f9916a = "";
            kVar.f9917b = 0.0f;
            arrayList.add(kVar);
        }
        return (k) arrayList.get(i9 - 1);
    }

    public final List x(String str, float f3, f8.d dVar, float f10, float f11, boolean z10) {
        float fMeasureText;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        int i9 = 0;
        int i10 = 0;
        boolean z11 = false;
        int i11 = 0;
        for (int i12 = 0; i12 < str.length(); i12++) {
            char cCharAt = str.charAt(i12);
            if (z10) {
                f8.e eVar = (f8.e) this.M.f7241g.c(f8.e.a(cCharAt, dVar.f8877a, dVar.c), null);
                if (eVar != null) {
                    fMeasureText = (l8.f.c() * ((float) eVar.c) * f10) + f11;
                }
            } else {
                fMeasureText = this.F.measureText(str.substring(i12, i12 + 1)) + f11;
            }
            if (cCharAt == ' ') {
                z11 = true;
                f14 = fMeasureText;
            } else if (z11) {
                i11 = i12;
                f13 = fMeasureText;
                z11 = false;
            } else {
                f13 += fMeasureText;
            }
            f12 += fMeasureText;
            if (f3 > 0.0f && f12 >= f3 && cCharAt != ' ') {
                i9++;
                k kVarV = v(i9);
                if (i11 == i10) {
                    String strSubstring = str.substring(i10, i12);
                    String strTrim = strSubstring.trim();
                    float length = (f12 - fMeasureText) - ((strTrim.length() - strSubstring.length()) * f14);
                    kVarV.f9916a = strTrim;
                    kVarV.f9917b = length;
                    i10 = i12;
                    i11 = i10;
                    f12 = fMeasureText;
                    f13 = f12;
                } else {
                    String strSubstring2 = str.substring(i10, i11 - 1);
                    String strTrim2 = strSubstring2.trim();
                    float length2 = ((f12 - f13) - ((strSubstring2.length() - strTrim2.length()) * f14)) - f14;
                    kVarV.f9916a = strTrim2;
                    kVarV.f9917b = length2;
                    f12 = f13;
                    i10 = i11;
                }
            }
        }
        if (f12 > 0.0f) {
            i9++;
            k kVarV2 = v(i9);
            kVarV2.f9916a = str.substring(i10);
            kVarV2.f9917b = f12;
        }
        return this.J.subList(0, i9);
    }
}
