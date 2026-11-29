package m1;

import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.emoji2.text.t;
import com.airbnb.lottie.a0;
import com.airbnb.lottie.x;
import h1.p;
import h1.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import l1.m;
import org.apache.commons.lang3.StringUtils;
import r8.y;

/* JADX INFO: loaded from: classes.dex */
public final class j extends b {
    public final StringBuilder C;
    public final RectF D;
    public final Matrix E;
    public final f1.a F;
    public final f1.a G;
    public final HashMap H;
    public final l.e I;
    public final ArrayList J;
    public final h1.e K;
    public final x L;
    public final com.airbnb.lottie.j M;
    public final h1.e N;
    public r O;
    public final h1.e P;
    public r Q;
    public final h1.h R;
    public r S;
    public final h1.h T;
    public r U;
    public r V;
    public r W;

    public j(x xVar, e eVar) {
        k1.b bVar;
        k1.b bVar2;
        k1.a aVar;
        k1.a aVar2;
        super(xVar, eVar);
        this.C = new StringBuilder(2);
        this.D = new RectF();
        this.E = new Matrix();
        f1.a aVar3 = new f1.a(1, 2);
        aVar3.setStyle(Paint.Style.FILL);
        this.F = aVar3;
        f1.a aVar4 = new f1.a(1, 3);
        aVar4.setStyle(Paint.Style.STROKE);
        this.G = aVar4;
        this.H = new HashMap();
        this.I = new l.e();
        this.J = new ArrayList();
        this.L = xVar;
        this.M = eVar.f7120b;
        h1.e eVar2 = new h1.e(eVar.f7133q.f6489b, 2);
        this.K = eVar2;
        eVar2.a(this);
        d(eVar2);
        t tVar = eVar.f7134r;
        if (tVar != null && (aVar2 = (k1.a) tVar.f1413b) != null) {
            h1.d dVarA = aVar2.a();
            this.N = (h1.e) dVarA;
            dVarA.a(this);
            d(dVarA);
        }
        if (tVar != null && (aVar = (k1.a) tVar.f1414c) != null) {
            h1.d dVarA2 = aVar.a();
            this.P = (h1.e) dVarA2;
            dVarA2.a(this);
            d(dVarA2);
        }
        if (tVar != null && (bVar2 = (k1.b) tVar.d) != null) {
            h1.d dVarA3 = bVar2.a();
            this.R = (h1.h) dVarA3;
            dVarA3.a(this);
            d(dVarA3);
        }
        if (tVar == null || (bVar = (k1.b) tVar.f1415e) == null) {
            return;
        }
        h1.d dVarA4 = bVar.a();
        this.T = (h1.h) dVarA4;
        dVarA4.a(this);
        d(dVarA4);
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

    @Override // m1.b, g1.f
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        super.a(rectF, matrix, z10);
        com.airbnb.lottie.j jVar = this.M;
        rectF.set(0.0f, 0.0f, jVar.f2822k.width(), jVar.f2822k.height());
    }

    @Override // m1.b, j1.f
    public final void g(ColorFilter colorFilter, q8.b bVar) {
        super.g(colorFilter, bVar);
        PointF pointF = a0.f2762a;
        if (colorFilter == 1) {
            r rVar = this.O;
            if (rVar != null) {
                o(rVar);
            }
            r rVar2 = new r(bVar, null);
            this.O = rVar2;
            rVar2.a(this);
            d(this.O);
            return;
        }
        if (colorFilter == 2) {
            r rVar3 = this.Q;
            if (rVar3 != null) {
                o(rVar3);
            }
            r rVar4 = new r(bVar, null);
            this.Q = rVar4;
            rVar4.a(this);
            d(this.Q);
            return;
        }
        if (colorFilter == a0.f2773n) {
            r rVar5 = this.S;
            if (rVar5 != null) {
                o(rVar5);
            }
            r rVar6 = new r(bVar, null);
            this.S = rVar6;
            rVar6.a(this);
            d(this.S);
            return;
        }
        if (colorFilter == a0.f2774o) {
            r rVar7 = this.U;
            if (rVar7 != null) {
                o(rVar7);
            }
            r rVar8 = new r(bVar, null);
            this.U = rVar8;
            rVar8.a(this);
            d(this.U);
            return;
        }
        if (colorFilter == a0.A) {
            r rVar9 = this.V;
            if (rVar9 != null) {
                o(rVar9);
            }
            r rVar10 = new r(bVar, null);
            this.V = rVar10;
            rVar10.a(this);
            d(this.V);
            return;
        }
        if (colorFilter != a0.H) {
            if (colorFilter == a0.J) {
                h1.e eVar = this.K;
                eVar.getClass();
                eVar.j(new p(new r1.b(), bVar, new j1.b()));
                return;
            }
            return;
        }
        r rVar11 = this.W;
        if (rVar11 != null) {
            o(rVar11);
        }
        r rVar12 = new r(bVar, null);
        this.W = rVar12;
        rVar12.a(this);
        d(this.W);
    }

    /* JADX WARN: Code duplicated, block: B:131:0x036d  */
    /* JADX WARN: Code duplicated, block: B:146:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:148:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:149:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:153:0x0404  */
    /* JADX WARN: Code duplicated, block: B:155:0x0419  */
    /* JADX WARN: Code duplicated, block: B:158:0x0422  */
    /* JADX WARN: Code duplicated, block: B:161:0x0438  */
    /* JADX WARN: Code duplicated, block: B:177:0x0486  */
    /* JADX WARN: Code duplicated, block: B:180:0x0495  */
    /* JADX WARN: Code duplicated, block: B:181:0x049d  */
    /* JADX WARN: Code duplicated, block: B:183:0x04a7 A[LOOP:9: B:182:0x04a5->B:183:0x04a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:187:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:188:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:205:0x04eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x047b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0142  */
    /* JADX WARN: Code duplicated, block: B:49:0x014c  */
    /* JADX WARN: Code duplicated, block: B:50:0x014e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0169  */
    /* JADX WARN: Code duplicated, block: B:56:0x0180  */
    /* JADX WARN: Code duplicated, block: B:59:0x018b  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:67:0x01d3 A[LOOP:4: B:66:0x01d1->B:67:0x01d3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:74:0x0227  */
    /* JADX WARN: Code duplicated, block: B:75:0x022e  */
    /* JADX WARN: Code duplicated, block: B:80:0x025b  */
    @Override // m1.b
    public final void j(Canvas canvas, Matrix matrix, int i7) {
        String str;
        Typeface typefaceCreateFromAsset;
        int i10;
        float fFloatValue;
        float fC;
        List listAsList;
        int size;
        int i11;
        PointF pointF;
        float f2;
        float f10;
        List listW;
        int i12;
        i iVar;
        int i13;
        String str2;
        int length;
        int iCodePointAt;
        int iCharCount;
        j1.c cVar;
        long j;
        l.e eVar;
        StringBuilder sb;
        int iCharCount2;
        String string;
        int iCodePointAt2;
        Canvas canvas2;
        float fFloatValue2;
        float f11;
        int i14;
        PointF pointF2;
        float f12;
        float f13;
        List listW2;
        int i15;
        i iVar2;
        String str3;
        int i16;
        float f14;
        j1.d dVar;
        HashMap map;
        ArrayList arrayList;
        int size2;
        ArrayList arrayList2;
        int i17;
        List list;
        int i18;
        Path pathF;
        j jVar = this;
        j1.b bVar = (j1.b) jVar.K.e();
        com.airbnb.lottie.j jVar2 = jVar.M;
        j1.c cVar2 = (j1.c) jVar2.f2818f.get(bVar.f6415b);
        if (cVar2 == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        r rVar = jVar.O;
        f1.a aVar = jVar.F;
        if (rVar != null) {
            aVar.setColor(((Integer) rVar.e()).intValue());
        } else {
            h1.e eVar2 = jVar.N;
            if (eVar2 != null) {
                aVar.setColor(((Integer) eVar2.e()).intValue());
            } else {
                aVar.setColor(bVar.f6420h);
            }
        }
        r rVar2 = jVar.Q;
        f1.a aVar2 = jVar.G;
        if (rVar2 != null) {
            aVar2.setColor(((Integer) rVar2.e()).intValue());
        } else {
            h1.e eVar3 = jVar.P;
            if (eVar3 != null) {
                aVar2.setColor(((Integer) eVar3.e()).intValue());
            } else {
                aVar2.setColor(bVar.f6421i);
            }
        }
        h1.d dVar2 = jVar.f7115w.j;
        int iIntValue = ((((dVar2 == null ? 100 : ((Integer) dVar2.e()).intValue()) * 255) / 100) * i7) / 255;
        aVar.setAlpha(iIntValue);
        aVar2.setAlpha(iIntValue);
        r rVar3 = jVar.S;
        if (rVar3 != null) {
            aVar2.setStrokeWidth(((Float) rVar3.e()).floatValue());
        } else {
            h1.h hVar = jVar.R;
            if (hVar != null) {
                aVar2.setStrokeWidth(((Float) hVar.e()).floatValue());
            } else {
                aVar2.setStrokeWidth(q1.g.c() * bVar.j);
            }
        }
        x xVar = jVar.L;
        Map map2 = xVar.j;
        h1.h hVar2 = jVar.T;
        String str4 = StringUtils.LF;
        int i19 = -1;
        String str5 = cVar2.f6427c;
        String str6 = cVar2.f6425a;
        if (map2 != null || xVar.f2861a.f2820h.f6875c <= 0) {
            r rVar4 = jVar.W;
            if (rVar4 == null || (typefaceCreateFromAsset = (Typeface) rVar4.e()) == null) {
                Map map3 = xVar.j;
                if (map3 != null) {
                    if (map3.containsKey(str6)) {
                        typefaceCreateFromAsset = (Typeface) map3.get(str6);
                    } else {
                        String str7 = cVar2.f6426b;
                        if (map3.containsKey(str7)) {
                            typefaceCreateFromAsset = (Typeface) map3.get(str7);
                        } else {
                            String str8 = str6 + "-" + str;
                            if (map3.containsKey(str8)) {
                                str = str5;
                                typefaceCreateFromAsset = (Typeface) map3.get(str8);
                            }
                            if (typefaceCreateFromAsset == null) {
                                typefaceCreateFromAsset = cVar2.d;
                            }
                        }
                    }
                    str4 = StringUtils.LF;
                    if (typefaceCreateFromAsset == null) {
                        typefaceCreateFromAsset = cVar2.d;
                    }
                } else {
                    str = str5;
                }
                str = str5;
                f0.c cVarH = xVar.h();
                if (cVarH != null) {
                    y yVar = (y) cVarH.f5639c;
                    yVar.f8691b = str6;
                    yVar.f8692c = str;
                    HashMap map4 = (HashMap) cVarH.d;
                    Typeface typeface = (Typeface) map4.get(yVar);
                    if (typeface != null) {
                        str4 = StringUtils.LF;
                        typefaceCreateFromAsset = typeface;
                    } else {
                        HashMap map5 = (HashMap) cVarH.f5640e;
                        Typeface typeface2 = (Typeface) map5.get(str6);
                        if (typeface2 != null) {
                            typefaceCreateFromAsset = typeface2;
                        } else {
                            Typeface typeface3 = cVar2.d;
                            if (typeface3 != null) {
                                typefaceCreateFromAsset = typeface3;
                            } else {
                                typefaceCreateFromAsset = Typeface.createFromAsset((AssetManager) cVarH.f5641f, "fonts/" + str6 + ((String) cVarH.f5638b));
                                map5.put(str6, typefaceCreateFromAsset);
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
                        map4.put(yVar, typefaceCreateFromAsset);
                    }
                } else {
                    str4 = StringUtils.LF;
                    typefaceCreateFromAsset = null;
                }
                if (typefaceCreateFromAsset == null) {
                    typefaceCreateFromAsset = cVar2.d;
                }
            } else {
                hVar2 = hVar2;
                str4 = StringUtils.LF;
            }
            if (typefaceCreateFromAsset != null) {
                String str9 = bVar.f6414a;
                aVar.setTypeface(typefaceCreateFromAsset);
                r rVar5 = jVar.V;
                float fFloatValue3 = rVar5 != null ? ((Float) rVar5.e()).floatValue() : bVar.f6416c;
                aVar.setTextSize(q1.g.c() * fFloatValue3);
                aVar2.setTypeface(aVar.getTypeface());
                aVar2.setTextSize(aVar.getTextSize());
                float f15 = bVar.f6417e / 10.0f;
                r rVar6 = jVar.U;
                if (rVar6 != null) {
                    fFloatValue = ((Float) rVar6.e()).floatValue();
                } else {
                    if (hVar2 != null) {
                        fFloatValue = ((Float) hVar2.e()).floatValue();
                    }
                    fC = ((q1.g.c() * f15) * fFloatValue3) / 100.0f;
                    listAsList = Arrays.asList(str9.replaceAll("\r\n", StringUtils.CR).replaceAll("\u0003", StringUtils.CR).replaceAll(str4, StringUtils.CR).split(StringUtils.CR));
                    size = listAsList.size();
                    i11 = 0;
                    while (i11 < size) {
                        String str10 = (String) listAsList.get(i11);
                        pointF = bVar.f6424m;
                        if (pointF == null) {
                            f2 = 0.0f;
                        } else {
                            f2 = pointF.x;
                        }
                        f10 = fC;
                        listW = jVar.w(str10, f2, cVar2, 0.0f, f10, false);
                        i12 = 0;
                        while (i12 < listW.size()) {
                            iVar = (i) listW.get(i12);
                            i13 = i19 + 1;
                            canvas.save();
                            if (jVar.v(canvas, bVar, i13, iVar.f7143b)) {
                                str2 = iVar.f7142a;
                                length = 0;
                                while (length < str2.length()) {
                                    iCodePointAt = str2.codePointAt(length);
                                    List list2 = listW;
                                    int i20 = i12;
                                    iCharCount = Character.charCount(iCodePointAt) + length;
                                    while (true) {
                                        if (iCharCount < str2.length()) {
                                            cVar = cVar2;
                                            break;
                                        }
                                        iCodePointAt2 = str2.codePointAt(iCharCount);
                                        cVar = cVar2;
                                        if (Character.getType(iCodePointAt2) == 16 && Character.getType(iCodePointAt2) != 27 && Character.getType(iCodePointAt2) != 6 && Character.getType(iCodePointAt2) != 28 && Character.getType(iCodePointAt2) != 8 && Character.getType(iCodePointAt2) != 19) {
                                            break;
                                        }
                                        iCharCount += Character.charCount(iCodePointAt2);
                                        iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
                                        cVar2 = cVar;
                                    }
                                    j = iCodePointAt;
                                    eVar = jVar.I;
                                    float f16 = f10;
                                    if (eVar.f6847a) {
                                        eVar.b();
                                    }
                                    int i21 = i13;
                                    if (l.d.b(eVar.f6848b, eVar.d, j) >= 0) {
                                        string = (String) eVar.c(j, null);
                                    } else {
                                        sb = jVar.C;
                                        sb.setLength(0);
                                        iCharCount2 = length;
                                        while (iCharCount2 < iCharCount) {
                                            int iCodePointAt3 = str2.codePointAt(iCharCount2);
                                            sb.appendCodePoint(iCodePointAt3);
                                            iCharCount2 += Character.charCount(iCodePointAt3);
                                        }
                                        string = sb.toString();
                                        eVar.e(string, j);
                                    }
                                    length += string.length();
                                    if (bVar.f6422k) {
                                        s(string, aVar, canvas);
                                        s(string, aVar2, canvas);
                                    } else {
                                        s(string, aVar2, canvas);
                                        s(string, aVar, canvas);
                                    }
                                    canvas.translate(aVar.measureText(string) + f16, 0.0f);
                                    jVar = this;
                                    listW = list2;
                                    i13 = i21;
                                    i12 = i20;
                                    cVar2 = cVar;
                                    f10 = f16;
                                }
                            }
                            i19 = i13;
                            canvas.restore();
                            i12++;
                            jVar = this;
                            listW = listW;
                            cVar2 = cVar2;
                            f10 = f10;
                        }
                        i11++;
                        jVar = this;
                        fC = f10;
                    }
                }
                f15 += fFloatValue;
                fC = ((q1.g.c() * f15) * fFloatValue3) / 100.0f;
                listAsList = Arrays.asList(str9.replaceAll("\r\n", StringUtils.CR).replaceAll("\u0003", StringUtils.CR).replaceAll(str4, StringUtils.CR).split(StringUtils.CR));
                size = listAsList.size();
                i11 = 0;
                while (i11 < size) {
                    String str11 = (String) listAsList.get(i11);
                    pointF = bVar.f6424m;
                    if (pointF == null) {
                        f2 = 0.0f;
                    } else {
                        f2 = pointF.x;
                    }
                    f10 = fC;
                    listW = jVar.w(str11, f2, cVar2, 0.0f, f10, false);
                    i12 = 0;
                    while (i12 < listW.size()) {
                        iVar = (i) listW.get(i12);
                        i13 = i19 + 1;
                        canvas.save();
                        if (jVar.v(canvas, bVar, i13, iVar.f7143b)) {
                            str2 = iVar.f7142a;
                            length = 0;
                            while (length < str2.length()) {
                                iCodePointAt = str2.codePointAt(length);
                                List list3 = listW;
                                int i22 = i12;
                                iCharCount = Character.charCount(iCodePointAt) + length;
                                while (true) {
                                    if (iCharCount < str2.length()) {
                                        cVar = cVar2;
                                        break;
                                    }
                                    iCodePointAt2 = str2.codePointAt(iCharCount);
                                    cVar = cVar2;
                                    if (Character.getType(iCodePointAt2) == 16) {
                                    }
                                    iCharCount += Character.charCount(iCodePointAt2);
                                    iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
                                    cVar2 = cVar;
                                }
                                j = iCodePointAt;
                                eVar = jVar.I;
                                float f17 = f10;
                                if (eVar.f6847a) {
                                    eVar.b();
                                }
                                int i23 = i13;
                                if (l.d.b(eVar.f6848b, eVar.d, j) >= 0) {
                                    string = (String) eVar.c(j, null);
                                } else {
                                    sb = jVar.C;
                                    sb.setLength(0);
                                    iCharCount2 = length;
                                    while (iCharCount2 < iCharCount) {
                                        int iCodePointAt4 = str2.codePointAt(iCharCount2);
                                        sb.appendCodePoint(iCodePointAt4);
                                        iCharCount2 += Character.charCount(iCodePointAt4);
                                    }
                                    string = sb.toString();
                                    eVar.e(string, j);
                                }
                                length += string.length();
                                if (bVar.f6422k) {
                                    s(string, aVar, canvas);
                                    s(string, aVar2, canvas);
                                } else {
                                    s(string, aVar2, canvas);
                                    s(string, aVar, canvas);
                                }
                                canvas.translate(aVar.measureText(string) + f17, 0.0f);
                                jVar = this;
                                listW = list3;
                                i13 = i23;
                                i12 = i22;
                                cVar2 = cVar;
                                f10 = f17;
                            }
                        }
                        i19 = i13;
                        canvas.restore();
                        i12++;
                        jVar = this;
                        listW = listW;
                        cVar2 = cVar2;
                        f10 = f10;
                    }
                    i11++;
                    jVar = this;
                    fC = f10;
                }
            }
            canvas2 = canvas;
        } else {
            r rVar7 = jVar.V;
            float fFloatValue4 = rVar7 != null ? ((Float) rVar7.e()).floatValue() : bVar.f6416c;
            q1.g.d(matrix);
            float f18 = fFloatValue4 / 100.0f;
            List listAsList2 = Arrays.asList(bVar.f6414a.replaceAll("\r\n", StringUtils.CR).replaceAll("\u0003", StringUtils.CR).replaceAll(StringUtils.LF, StringUtils.CR).split(StringUtils.CR));
            int size3 = listAsList2.size();
            float f19 = bVar.f6417e / 10.0f;
            r rVar8 = jVar.U;
            if (rVar8 != null) {
                fFloatValue2 = ((Float) rVar8.e()).floatValue();
            } else {
                if (hVar2 != null) {
                    fFloatValue2 = ((Float) hVar2.e()).floatValue();
                }
                f11 = f19;
                i14 = 0;
                while (i14 < size3) {
                    String str12 = (String) listAsList2.get(i14);
                    pointF2 = bVar.f6424m;
                    if (pointF2 == null) {
                        f12 = 0.0f;
                    } else {
                        f12 = pointF2.x;
                    }
                    int i24 = size3;
                    f13 = f18;
                    int i25 = i14;
                    listW2 = jVar.w(str12, f12, cVar2, f13, f11, true);
                    i15 = 0;
                    while (i15 < listW2.size()) {
                        iVar2 = (i) listW2.get(i15);
                        List list4 = listW2;
                        i19++;
                        canvas.save();
                        int i26 = i15;
                        if (jVar.v(canvas, bVar, i19, iVar2.f7143b)) {
                            str3 = iVar2.f7142a;
                            i16 = 0;
                            while (i16 < str3.length()) {
                                String str13 = str3;
                                f14 = f11;
                                dVar = (j1.d) jVar2.f2820h.b(null, j1.d.a(str3.charAt(i16), str6, str5));
                                if (dVar == null) {
                                    i16 = i16;
                                    listAsList2 = listAsList2;
                                    str5 = str5;
                                } else {
                                    map = jVar.H;
                                    if (map.containsKey(dVar)) {
                                        list = (List) map.get(dVar);
                                    } else {
                                        arrayList = dVar.f6428a;
                                        size2 = arrayList.size();
                                        arrayList2 = new ArrayList(size2);
                                        i17 = 0;
                                        while (i17 < size2) {
                                            arrayList2.add(new g1.e(xVar, jVar, (m) arrayList.get(i17), jVar2));
                                            i17++;
                                            size2 = size2;
                                            arrayList = arrayList;
                                        }
                                        map.put(dVar, arrayList2);
                                        list = arrayList2;
                                    }
                                    i18 = 0;
                                    while (i18 < list.size()) {
                                        pathF = ((g1.e) list.get(i18)).f();
                                        pathF.computeBounds(jVar.D, false);
                                        Matrix matrix2 = jVar.E;
                                        matrix2.reset();
                                        List list5 = list;
                                        matrix2.preTranslate(0.0f, (-bVar.f6419g) * q1.g.c());
                                        matrix2.preScale(f13, f13);
                                        pathF.transform(matrix2);
                                        if (bVar.f6422k) {
                                            t(pathF, aVar, canvas);
                                            t(pathF, aVar2, canvas);
                                        } else {
                                            t(pathF, aVar2, canvas);
                                            t(pathF, aVar, canvas);
                                        }
                                        i18++;
                                        list = list5;
                                    }
                                    canvas.translate((q1.g.c() * ((float) dVar.f6430c) * f13) + f14, 0.0f);
                                }
                                i16++;
                                str3 = str13;
                                f11 = f14;
                                listAsList2 = listAsList2;
                                str5 = str5;
                            }
                        }
                        float f20 = f11;
                        List list6 = listAsList2;
                        String str14 = str5;
                        canvas.restore();
                        i15 = i26 + 1;
                        listW2 = list4;
                        f11 = f20;
                        listAsList2 = list6;
                        str5 = str14;
                    }
                    i14 = i25 + 1;
                    f18 = f13;
                    size3 = i24;
                }
                canvas2 = canvas;
            }
            f19 += fFloatValue2;
            f11 = f19;
            i14 = 0;
            while (i14 < size3) {
                String str15 = (String) listAsList2.get(i14);
                pointF2 = bVar.f6424m;
                if (pointF2 == null) {
                    f12 = 0.0f;
                } else {
                    f12 = pointF2.x;
                }
                int i27 = size3;
                f13 = f18;
                int i28 = i14;
                listW2 = jVar.w(str15, f12, cVar2, f13, f11, true);
                i15 = 0;
                while (i15 < listW2.size()) {
                    iVar2 = (i) listW2.get(i15);
                    List list7 = listW2;
                    i19++;
                    canvas.save();
                    int i29 = i15;
                    if (jVar.v(canvas, bVar, i19, iVar2.f7143b)) {
                        str3 = iVar2.f7142a;
                        i16 = 0;
                        while (i16 < str3.length()) {
                            String str16 = str3;
                            f14 = f11;
                            dVar = (j1.d) jVar2.f2820h.b(null, j1.d.a(str3.charAt(i16), str6, str5));
                            if (dVar == null) {
                                i16 = i16;
                                listAsList2 = listAsList2;
                                str5 = str5;
                            } else {
                                map = jVar.H;
                                if (map.containsKey(dVar)) {
                                    list = (List) map.get(dVar);
                                } else {
                                    arrayList = dVar.f6428a;
                                    size2 = arrayList.size();
                                    arrayList2 = new ArrayList(size2);
                                    i17 = 0;
                                    while (i17 < size2) {
                                        arrayList2.add(new g1.e(xVar, jVar, (m) arrayList.get(i17), jVar2));
                                        i17++;
                                        size2 = size2;
                                        arrayList = arrayList;
                                    }
                                    map.put(dVar, arrayList2);
                                    list = arrayList2;
                                }
                                i18 = 0;
                                while (i18 < list.size()) {
                                    pathF = ((g1.e) list.get(i18)).f();
                                    pathF.computeBounds(jVar.D, false);
                                    Matrix matrix3 = jVar.E;
                                    matrix3.reset();
                                    List list8 = list;
                                    matrix3.preTranslate(0.0f, (-bVar.f6419g) * q1.g.c());
                                    matrix3.preScale(f13, f13);
                                    pathF.transform(matrix3);
                                    if (bVar.f6422k) {
                                        t(pathF, aVar, canvas);
                                        t(pathF, aVar2, canvas);
                                    } else {
                                        t(pathF, aVar2, canvas);
                                        t(pathF, aVar, canvas);
                                    }
                                    i18++;
                                    list = list8;
                                }
                                canvas.translate((q1.g.c() * ((float) dVar.f6430c) * f13) + f14, 0.0f);
                            }
                            i16++;
                            str3 = str16;
                            f11 = f14;
                            listAsList2 = listAsList2;
                            str5 = str5;
                        }
                    }
                    float f21 = f11;
                    List list9 = listAsList2;
                    String str17 = str5;
                    canvas.restore();
                    i15 = i29 + 1;
                    listW2 = list7;
                    f11 = f21;
                    listAsList2 = list9;
                    str5 = str17;
                }
                i14 = i28 + 1;
                f18 = f13;
                size3 = i27;
            }
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    public final i u(int i7) {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size(); size < i7; size++) {
            i iVar = new i();
            iVar.f7142a = "";
            iVar.f7143b = 0.0f;
            arrayList.add(iVar);
        }
        return (i) arrayList.get(i7 - 1);
    }

    public final boolean v(Canvas canvas, j1.b bVar, int i7, float f2) {
        PointF pointF = bVar.f6423l;
        PointF pointF2 = bVar.f6424m;
        float fC = q1.g.c();
        float f10 = (i7 * bVar.f6418f * fC) + (pointF == null ? 0.0f : (bVar.f6418f * fC) + pointF.y);
        if (this.L.f2878t && pointF2 != null && pointF != null && f10 >= pointF.y + pointF2.y + bVar.f6416c) {
            return false;
        }
        float f11 = pointF == null ? 0.0f : pointF.x;
        float f12 = pointF2 != null ? pointF2.x : 0.0f;
        int iC = n.f.c(bVar.d);
        if (iC == 0) {
            canvas.translate(f11, f10);
            return true;
        }
        if (iC == 1) {
            canvas.translate((f11 + f12) - f2, f10);
            return true;
        }
        if (iC != 2) {
            return true;
        }
        canvas.translate(((f12 / 2.0f) + f11) - (f2 / 2.0f), f10);
        return true;
    }

    public final List w(String str, float f2, j1.c cVar, float f10, float f11, boolean z10) {
        float f12;
        float fMeasureText;
        int i7 = 0;
        int i10 = 0;
        boolean z11 = false;
        int i11 = 0;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        for (int i12 = 0; i12 < str.length(); i12++) {
            char cCharAt = str.charAt(i12);
            if (z10) {
                f12 = 0.0f;
                j1.d dVar = (j1.d) this.M.f2820h.b(null, j1.d.a(cCharAt, cVar.f6425a, cVar.f6427c));
                if (dVar != null) {
                    fMeasureText = (q1.g.c() * ((float) dVar.f6430c) * f10) + f11;
                }
            } else {
                f12 = 0.0f;
                fMeasureText = this.F.measureText(str.substring(i12, i12 + 1)) + f11;
            }
            if (cCharAt == ' ') {
                z11 = true;
                f15 = fMeasureText;
            } else if (z11) {
                z11 = false;
                i11 = i12;
                f14 = fMeasureText;
            } else {
                f14 += fMeasureText;
            }
            f13 += fMeasureText;
            if (f2 > f12 && f13 >= f2 && cCharAt != ' ') {
                i7++;
                i iVarU = u(i7);
                if (i11 == i10) {
                    String strSubstring = str.substring(i10, i12);
                    String strTrim = strSubstring.trim();
                    float length = (f13 - fMeasureText) - ((strTrim.length() - strSubstring.length()) * f15);
                    iVarU.f7142a = strTrim;
                    iVarU.f7143b = length;
                    i10 = i12;
                    i11 = i10;
                    f13 = fMeasureText;
                    f14 = f13;
                } else {
                    String strSubstring2 = str.substring(i10, i11 - 1);
                    String strTrim2 = strSubstring2.trim();
                    float length2 = ((f13 - f14) - ((strSubstring2.length() - strTrim2.length()) * f15)) - f15;
                    iVarU.f7142a = strTrim2;
                    iVarU.f7143b = length2;
                    f13 = f14;
                    i10 = i11;
                }
            }
        }
        if (f13 > 0.0f) {
            i7++;
            i iVarU2 = u(i7);
            iVarU2.f7142a = str.substring(i10);
            iVarU2.f7143b = f13;
        }
        return this.J.subList(0, i7);
    }
}
