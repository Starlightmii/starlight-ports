package q7;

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
import com.oplus.anim.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import l7.n;
import l7.p;
import org.apache.commons.lang3.StringUtils;
import p7.m;

/* JADX INFO: loaded from: classes.dex */
public final class i extends b {
    public final StringBuilder C;
    public final RectF D;
    public final Matrix E;
    public final f1.a F;
    public final f1.a G;
    public final HashMap H;
    public final l.e I;
    public final ArrayList J;
    public final l7.d K;
    public final com.oplus.anim.i L;
    public final com.oplus.anim.a M;
    public final l7.d N;
    public p O;
    public final l7.d P;
    public p Q;
    public final l7.g R;
    public p S;
    public final l7.g T;
    public p U;
    public p V;
    public p W;

    public i(com.oplus.anim.i iVar, e eVar) {
        o7.b bVar;
        o7.b bVar2;
        o7.a aVar;
        o7.a aVar2;
        super(iVar, eVar);
        this.C = new StringBuilder(2);
        this.D = new RectF();
        this.E = new Matrix();
        f1.a aVar3 = new f1.a(1, 4);
        aVar3.setStyle(Paint.Style.FILL);
        this.F = aVar3;
        f1.a aVar4 = new f1.a(1, 5);
        aVar4.setStyle(Paint.Style.STROKE);
        this.G = aVar4;
        this.H = new HashMap();
        this.I = new l.e();
        this.J = new ArrayList();
        this.L = iVar;
        this.M = eVar.f8449b;
        l7.d dVar = new l7.d(eVar.f8462q.f6489b, 2);
        this.K = dVar;
        dVar.a(this);
        d(dVar);
        t tVar = eVar.f8463r;
        if (tVar != null && (aVar2 = (o7.a) tVar.f1413b) != null) {
            l7.c cVarA = aVar2.a();
            this.N = (l7.d) cVarA;
            cVarA.a(this);
            d(cVarA);
        }
        if (tVar != null && (aVar = (o7.a) tVar.f1414c) != null) {
            l7.c cVarA2 = aVar.a();
            this.P = (l7.d) cVarA2;
            cVarA2.a(this);
            d(cVarA2);
        }
        if (tVar != null && (bVar2 = (o7.b) tVar.d) != null) {
            l7.c cVarA3 = bVar2.a();
            this.R = (l7.g) cVarA3;
            cVarA3.a(this);
            d(cVarA3);
        }
        if (tVar == null || (bVar = (o7.b) tVar.f1415e) == null) {
            return;
        }
        l7.c cVarA4 = bVar.a();
        this.T = (l7.g) cVarA4;
        cVarA4.a(this);
        d(cVarA4);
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

    public static void w(Canvas canvas, n7.b bVar, int i7, float f2) {
        PointF pointF = bVar.f7325l;
        PointF pointF2 = bVar.f7326m;
        float fC = u7.f.c();
        float f10 = (i7 * bVar.f7320f * fC) + (pointF == null ? 0.0f : (bVar.f7320f * fC) + pointF.y);
        float f11 = pointF == null ? 0.0f : pointF.x;
        float f12 = pointF2 != null ? pointF2.x : 0.0f;
        int iC = n.f.c(bVar.d);
        if (iC == 0) {
            canvas.translate(f11, f10);
        } else if (iC == 1) {
            canvas.translate((f11 + f12) - f2, f10);
        } else {
            if (iC != 2) {
                return;
            }
            canvas.translate(((f12 / 2.0f) + f11) - (f2 / 2.0f), f10);
        }
    }

    @Override // q7.b, k7.e
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        super.a(rectF, matrix, z10);
        com.oplus.anim.a aVar = this.M;
        rectF.set(0.0f, 0.0f, aVar.j.width(), aVar.j.height());
    }

    @Override // q7.b, n7.g
    public final void h(ColorFilter colorFilter, q8.b bVar) {
        super.h(colorFilter, bVar);
        PointF pointF = k.f5185a;
        if (colorFilter == 1) {
            p pVar = this.O;
            if (pVar != null) {
                p(pVar);
            }
            p pVar2 = new p(bVar, null);
            this.O = pVar2;
            pVar2.a(this);
            d(this.O);
            return;
        }
        if (colorFilter == 2) {
            p pVar3 = this.Q;
            if (pVar3 != null) {
                p(pVar3);
            }
            p pVar4 = new p(bVar, null);
            this.Q = pVar4;
            pVar4.a(this);
            d(this.Q);
            return;
        }
        if (colorFilter == k.f5196n) {
            p pVar5 = this.S;
            if (pVar5 != null) {
                p(pVar5);
            }
            p pVar6 = new p(bVar, null);
            this.S = pVar6;
            pVar6.a(this);
            d(this.S);
            return;
        }
        if (colorFilter == k.f5197o) {
            p pVar7 = this.U;
            if (pVar7 != null) {
                p(pVar7);
            }
            p pVar8 = new p(bVar, null);
            this.U = pVar8;
            pVar8.a(this);
            d(this.U);
            return;
        }
        if (colorFilter == k.A) {
            p pVar9 = this.V;
            if (pVar9 != null) {
                p(pVar9);
            }
            p pVar10 = new p(bVar, null);
            this.V = pVar10;
            pVar10.a(this);
            d(this.V);
            return;
        }
        if (colorFilter != k.H) {
            if (colorFilter == k.J) {
                l7.d dVar = this.K;
                dVar.getClass();
                dVar.k(new n(new r1.b(), bVar, new n7.b()));
                return;
            }
            return;
        }
        p pVar11 = this.W;
        if (pVar11 != null) {
            p(pVar11);
        }
        p pVar12 = new p(bVar, null);
        this.W = pVar12;
        pVar12.a(this);
        d(this.W);
    }

    /* JADX WARN: Code duplicated, block: B:127:0x035c  */
    /* JADX WARN: Code duplicated, block: B:142:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:144:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:145:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:149:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:152:0x040e  */
    /* JADX WARN: Code duplicated, block: B:155:0x0424  */
    /* JADX WARN: Code duplicated, block: B:171:0x0472  */
    /* JADX WARN: Code duplicated, block: B:174:0x0481  */
    /* JADX WARN: Code duplicated, block: B:175:0x0489  */
    /* JADX WARN: Code duplicated, block: B:177:0x0493 A[LOOP:9: B:176:0x0491->B:177:0x0493, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:181:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:182:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:203:0x0467 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x013e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0148  */
    /* JADX WARN: Code duplicated, block: B:50:0x014a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0165  */
    /* JADX WARN: Code duplicated, block: B:57:0x0184  */
    /* JADX WARN: Code duplicated, block: B:59:0x019b  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:65:0x01cc A[LOOP:4: B:64:0x01ca->B:65:0x01cc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:70:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:72:0x0220  */
    /* JADX WARN: Code duplicated, block: B:73:0x0227  */
    @Override // q7.b
    public final void k(Canvas canvas, Matrix matrix, int i7) {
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
        List listX;
        int i12;
        int i13;
        String str2;
        int length;
        int iCodePointAt;
        int iCharCount;
        n7.d dVar;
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
        List listX2;
        int i15;
        String str3;
        int i16;
        float f14;
        n7.e eVar2;
        HashMap map;
        ArrayList arrayList;
        int size2;
        ArrayList arrayList2;
        int i17;
        List list;
        int i18;
        Path pathF;
        i iVar = this;
        n7.b bVar = (n7.b) iVar.K.f();
        com.oplus.anim.a aVar = iVar.M;
        n7.d dVar2 = (n7.d) aVar.f5135e.get(bVar.f7317b);
        if (dVar2 == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        p pVar = iVar.O;
        f1.a aVar2 = iVar.F;
        if (pVar != null) {
            aVar2.setColor(((Integer) pVar.f()).intValue());
        } else {
            l7.d dVar3 = iVar.N;
            if (dVar3 != null) {
                aVar2.setColor(((Integer) dVar3.f()).intValue());
            } else {
                aVar2.setColor(bVar.f7322h);
            }
        }
        p pVar2 = iVar.Q;
        f1.a aVar3 = iVar.G;
        if (pVar2 != null) {
            aVar3.setColor(((Integer) pVar2.f()).intValue());
        } else {
            l7.d dVar4 = iVar.P;
            if (dVar4 != null) {
                aVar3.setColor(((Integer) dVar4.f()).intValue());
            } else {
                aVar3.setColor(bVar.f7323i);
            }
        }
        l7.c cVar = iVar.f8444w.j;
        int iIntValue = ((cVar == null ? 100 : ((Integer) cVar.f()).intValue()) * 255) / 100;
        aVar2.setAlpha(iIntValue);
        aVar3.setAlpha(iIntValue);
        p pVar3 = iVar.S;
        if (pVar3 != null) {
            aVar3.setStrokeWidth(((Float) pVar3.f()).floatValue());
        } else {
            l7.g gVar = iVar.R;
            if (gVar != null) {
                aVar3.setStrokeWidth(((Float) gVar.f()).floatValue());
            } else {
                aVar3.setStrokeWidth(u7.f.c() * bVar.j);
            }
        }
        com.oplus.anim.i iVar2 = iVar.L;
        Map map2 = iVar2.j;
        l7.g gVar2 = iVar.T;
        String str4 = StringUtils.LF;
        int i19 = -1;
        String str5 = dVar2.f7331c;
        String str6 = dVar2.f7329a;
        if (map2 != null || iVar2.f5161a.f5137g.f6875c <= 0) {
            p pVar4 = iVar.W;
            if (pVar4 == null || (typefaceCreateFromAsset = (Typeface) pVar4.f()) == null) {
                Map map3 = iVar2.j;
                if (map3 != null) {
                    if (map3.containsKey(str6)) {
                        typefaceCreateFromAsset = (Typeface) map3.get(str6);
                    } else {
                        String str7 = dVar2.f7330b;
                        if (map3.containsKey(str7)) {
                            typefaceCreateFromAsset = (Typeface) map3.get(str7);
                        } else {
                            String str8 = str6 + "-" + str;
                            if (map3.containsKey(str8)) {
                                str = str5;
                                typefaceCreateFromAsset = (Typeface) map3.get(str8);
                            }
                            if (typefaceCreateFromAsset == null) {
                                typefaceCreateFromAsset = dVar2.d;
                            }
                        }
                    }
                    str4 = StringUtils.LF;
                    if (typefaceCreateFromAsset == null) {
                        typefaceCreateFromAsset = dVar2.d;
                    }
                } else {
                    str = str5;
                }
                str = str5;
                f0.c cVarH = iVar2.h();
                if (cVarH != null) {
                    x1.i iVar3 = (x1.i) cVarH.f5639c;
                    iVar3.f10277c = str6;
                    iVar3.f10276b = str;
                    HashMap map4 = (HashMap) cVarH.d;
                    Typeface typeface = (Typeface) map4.get(iVar3);
                    if (typeface != null) {
                        str4 = StringUtils.LF;
                        typefaceCreateFromAsset = typeface;
                    } else {
                        HashMap map5 = (HashMap) cVarH.f5640e;
                        Typeface typeface2 = (Typeface) map5.get(str6);
                        if (typeface2 != null) {
                            typefaceCreateFromAsset = typeface2;
                        } else {
                            Typeface typeface3 = dVar2.d;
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
                        map4.put(iVar3, typefaceCreateFromAsset);
                    }
                } else {
                    str4 = StringUtils.LF;
                    typefaceCreateFromAsset = null;
                }
                if (typefaceCreateFromAsset == null) {
                    typefaceCreateFromAsset = dVar2.d;
                }
            } else {
                gVar2 = gVar2;
                str4 = StringUtils.LF;
            }
            if (typefaceCreateFromAsset != null) {
                String str9 = bVar.f7316a;
                aVar2.setTypeface(typefaceCreateFromAsset);
                p pVar5 = iVar.V;
                float fFloatValue3 = pVar5 != null ? ((Float) pVar5.f()).floatValue() : bVar.f7318c;
                aVar2.setTextSize(u7.f.c() * fFloatValue3);
                aVar3.setTypeface(aVar2.getTypeface());
                aVar3.setTextSize(aVar2.getTextSize());
                float f15 = bVar.f7319e / 10.0f;
                p pVar6 = iVar.U;
                if (pVar6 != null) {
                    fFloatValue = ((Float) pVar6.f()).floatValue();
                } else {
                    if (gVar2 != null) {
                        fFloatValue = ((Float) gVar2.f()).floatValue();
                    }
                    fC = ((u7.f.c() * f15) * fFloatValue3) / 100.0f;
                    listAsList = Arrays.asList(str9.replaceAll("\r\n", StringUtils.CR).replaceAll("\u0003", StringUtils.CR).replaceAll(str4, StringUtils.CR).split(StringUtils.CR));
                    size = listAsList.size();
                    i11 = 0;
                    while (i11 < size) {
                        String str10 = (String) listAsList.get(i11);
                        pointF = bVar.f7326m;
                        if (pointF == null) {
                            f2 = 0.0f;
                        } else {
                            f2 = pointF.x;
                        }
                        f10 = fC;
                        listX = iVar.x(str10, f2, dVar2, 0.0f, f10, false);
                        i12 = 0;
                        while (i12 < listX.size()) {
                            h hVar = (h) listX.get(i12);
                            i13 = i19 + 1;
                            canvas.save();
                            w(canvas, bVar, i13, hVar.f8471b);
                            str2 = hVar.f8470a;
                            length = 0;
                            while (length < str2.length()) {
                                iCodePointAt = str2.codePointAt(length);
                                List list2 = listX;
                                int i20 = i12;
                                iCharCount = Character.charCount(iCodePointAt) + length;
                                while (true) {
                                    if (iCharCount < str2.length()) {
                                        dVar = dVar2;
                                        break;
                                    }
                                    iCodePointAt2 = str2.codePointAt(iCharCount);
                                    dVar = dVar2;
                                    if (Character.getType(iCodePointAt2) == 16 && Character.getType(iCodePointAt2) != 27 && Character.getType(iCodePointAt2) != 6 && Character.getType(iCodePointAt2) != 28 && Character.getType(iCodePointAt2) != 8 && Character.getType(iCodePointAt2) != 19) {
                                        break;
                                    }
                                    iCharCount += Character.charCount(iCodePointAt2);
                                    iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
                                    dVar2 = dVar;
                                }
                                j = iCodePointAt;
                                eVar = iVar.I;
                                float f16 = f10;
                                if (eVar.f6847a) {
                                    eVar.b();
                                }
                                int i21 = i13;
                                if (l.d.b(eVar.f6848b, eVar.d, j) >= 0) {
                                    string = (String) eVar.c(j, null);
                                } else {
                                    sb = iVar.C;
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
                                if (bVar.f7324k) {
                                    t(string, aVar2, canvas);
                                    t(string, aVar3, canvas);
                                } else {
                                    t(string, aVar3, canvas);
                                    t(string, aVar2, canvas);
                                }
                                canvas.translate(aVar2.measureText(string) + f16, 0.0f);
                                iVar = this;
                                listX = list2;
                                i13 = i21;
                                i12 = i20;
                                dVar2 = dVar;
                                f10 = f16;
                            }
                            i19 = i13;
                            canvas.restore();
                            i12++;
                            iVar = this;
                            listX = listX;
                        }
                        i11++;
                        iVar = this;
                        fC = f10;
                    }
                }
                f15 += fFloatValue;
                fC = ((u7.f.c() * f15) * fFloatValue3) / 100.0f;
                listAsList = Arrays.asList(str9.replaceAll("\r\n", StringUtils.CR).replaceAll("\u0003", StringUtils.CR).replaceAll(str4, StringUtils.CR).split(StringUtils.CR));
                size = listAsList.size();
                i11 = 0;
                while (i11 < size) {
                    String str11 = (String) listAsList.get(i11);
                    pointF = bVar.f7326m;
                    if (pointF == null) {
                        f2 = 0.0f;
                    } else {
                        f2 = pointF.x;
                    }
                    f10 = fC;
                    listX = iVar.x(str11, f2, dVar2, 0.0f, f10, false);
                    i12 = 0;
                    while (i12 < listX.size()) {
                        h hVar2 = (h) listX.get(i12);
                        i13 = i19 + 1;
                        canvas.save();
                        w(canvas, bVar, i13, hVar2.f8471b);
                        str2 = hVar2.f8470a;
                        length = 0;
                        while (length < str2.length()) {
                            iCodePointAt = str2.codePointAt(length);
                            List list3 = listX;
                            int i22 = i12;
                            iCharCount = Character.charCount(iCodePointAt) + length;
                            while (true) {
                                if (iCharCount < str2.length()) {
                                    dVar = dVar2;
                                    break;
                                }
                                iCodePointAt2 = str2.codePointAt(iCharCount);
                                dVar = dVar2;
                                if (Character.getType(iCodePointAt2) == 16) {
                                }
                                iCharCount += Character.charCount(iCodePointAt2);
                                iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
                                dVar2 = dVar;
                            }
                            j = iCodePointAt;
                            eVar = iVar.I;
                            float f17 = f10;
                            if (eVar.f6847a) {
                                eVar.b();
                            }
                            int i23 = i13;
                            if (l.d.b(eVar.f6848b, eVar.d, j) >= 0) {
                                string = (String) eVar.c(j, null);
                            } else {
                                sb = iVar.C;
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
                            if (bVar.f7324k) {
                                t(string, aVar2, canvas);
                                t(string, aVar3, canvas);
                            } else {
                                t(string, aVar3, canvas);
                                t(string, aVar2, canvas);
                            }
                            canvas.translate(aVar2.measureText(string) + f17, 0.0f);
                            iVar = this;
                            listX = list3;
                            i13 = i23;
                            i12 = i22;
                            dVar2 = dVar;
                            f10 = f17;
                        }
                        i19 = i13;
                        canvas.restore();
                        i12++;
                        iVar = this;
                        listX = listX;
                    }
                    i11++;
                    iVar = this;
                    fC = f10;
                }
            }
            canvas2 = canvas;
        } else {
            p pVar7 = iVar.V;
            float fFloatValue4 = pVar7 != null ? ((Float) pVar7.f()).floatValue() : bVar.f7318c;
            u7.f.e(matrix);
            float f18 = fFloatValue4 / 100.0f;
            List listAsList2 = Arrays.asList(bVar.f7316a.replaceAll("\r\n", StringUtils.CR).replaceAll("\u0003", StringUtils.CR).replaceAll(StringUtils.LF, StringUtils.CR).split(StringUtils.CR));
            int size3 = listAsList2.size();
            float f19 = bVar.f7319e / 10.0f;
            p pVar8 = iVar.U;
            if (pVar8 != null) {
                fFloatValue2 = ((Float) pVar8.f()).floatValue();
            } else {
                if (gVar2 != null) {
                    fFloatValue2 = ((Float) gVar2.f()).floatValue();
                }
                f11 = f19;
                i14 = 0;
                while (i14 < size3) {
                    String str12 = (String) listAsList2.get(i14);
                    pointF2 = bVar.f7326m;
                    if (pointF2 == null) {
                        f12 = 0.0f;
                    } else {
                        f12 = pointF2.x;
                    }
                    int i24 = size3;
                    f13 = f18;
                    int i25 = i14;
                    listX2 = iVar.x(str12, f12, dVar2, f13, f11, true);
                    i15 = 0;
                    while (i15 < listX2.size()) {
                        h hVar3 = (h) listX2.get(i15);
                        List list4 = listX2;
                        int i26 = i19 + 1;
                        canvas.save();
                        int i27 = i15;
                        w(canvas, bVar, i26, hVar3.f8471b);
                        str3 = hVar3.f8470a;
                        i19 = i26;
                        i16 = 0;
                        while (i16 < str3.length()) {
                            String str13 = str3;
                            f14 = f11;
                            eVar2 = (n7.e) aVar.f5137g.b(null, n7.e.a(str3.charAt(i16), str6, str5));
                            if (eVar2 == null) {
                                i16 = i16;
                                listAsList2 = listAsList2;
                                str5 = str5;
                            } else {
                                map = iVar.H;
                                if (map.containsKey(eVar2)) {
                                    list = (List) map.get(eVar2);
                                } else {
                                    arrayList = eVar2.f7332a;
                                    size2 = arrayList.size();
                                    arrayList2 = new ArrayList(size2);
                                    i17 = 0;
                                    while (i17 < size2) {
                                        arrayList2.add(new k7.d(iVar2, iVar, (m) arrayList.get(i17), aVar));
                                        i17++;
                                        size2 = size2;
                                        arrayList = arrayList;
                                    }
                                    map.put(eVar2, arrayList2);
                                    list = arrayList2;
                                }
                                i18 = 0;
                                while (i18 < list.size()) {
                                    pathF = ((k7.d) list.get(i18)).f();
                                    pathF.computeBounds(iVar.D, false);
                                    Matrix matrix2 = iVar.E;
                                    matrix2.reset();
                                    List list5 = list;
                                    matrix2.preTranslate(0.0f, (-bVar.f7321g) * u7.f.c());
                                    matrix2.preScale(f13, f13);
                                    pathF.transform(matrix2);
                                    if (bVar.f7324k) {
                                        u(pathF, aVar2, canvas);
                                        u(pathF, aVar3, canvas);
                                    } else {
                                        u(pathF, aVar3, canvas);
                                        u(pathF, aVar2, canvas);
                                    }
                                    i18++;
                                    list = list5;
                                }
                                canvas.translate((u7.f.c() * ((float) eVar2.f7334c) * f13) + f14, 0.0f);
                            }
                            i16++;
                            str3 = str13;
                            f11 = f14;
                            listAsList2 = listAsList2;
                            str5 = str5;
                        }
                        canvas.restore();
                        i15 = i27 + 1;
                        listX2 = list4;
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
                String str14 = (String) listAsList2.get(i14);
                pointF2 = bVar.f7326m;
                if (pointF2 == null) {
                    f12 = 0.0f;
                } else {
                    f12 = pointF2.x;
                }
                int i28 = size3;
                f13 = f18;
                int i29 = i14;
                listX2 = iVar.x(str14, f12, dVar2, f13, f11, true);
                i15 = 0;
                while (i15 < listX2.size()) {
                    h hVar4 = (h) listX2.get(i15);
                    List list6 = listX2;
                    int i210 = i19 + 1;
                    canvas.save();
                    int i211 = i15;
                    w(canvas, bVar, i210, hVar4.f8471b);
                    str3 = hVar4.f8470a;
                    i19 = i210;
                    i16 = 0;
                    while (i16 < str3.length()) {
                        String str15 = str3;
                        f14 = f11;
                        eVar2 = (n7.e) aVar.f5137g.b(null, n7.e.a(str3.charAt(i16), str6, str5));
                        if (eVar2 == null) {
                            i16 = i16;
                            listAsList2 = listAsList2;
                            str5 = str5;
                        } else {
                            map = iVar.H;
                            if (map.containsKey(eVar2)) {
                                list = (List) map.get(eVar2);
                            } else {
                                arrayList = eVar2.f7332a;
                                size2 = arrayList.size();
                                arrayList2 = new ArrayList(size2);
                                i17 = 0;
                                while (i17 < size2) {
                                    arrayList2.add(new k7.d(iVar2, iVar, (m) arrayList.get(i17), aVar));
                                    i17++;
                                    size2 = size2;
                                    arrayList = arrayList;
                                }
                                map.put(eVar2, arrayList2);
                                list = arrayList2;
                            }
                            i18 = 0;
                            while (i18 < list.size()) {
                                pathF = ((k7.d) list.get(i18)).f();
                                pathF.computeBounds(iVar.D, false);
                                Matrix matrix3 = iVar.E;
                                matrix3.reset();
                                List list7 = list;
                                matrix3.preTranslate(0.0f, (-bVar.f7321g) * u7.f.c());
                                matrix3.preScale(f13, f13);
                                pathF.transform(matrix3);
                                if (bVar.f7324k) {
                                    u(pathF, aVar2, canvas);
                                    u(pathF, aVar3, canvas);
                                } else {
                                    u(pathF, aVar3, canvas);
                                    u(pathF, aVar2, canvas);
                                }
                                i18++;
                                list = list7;
                            }
                            canvas.translate((u7.f.c() * ((float) eVar2.f7334c) * f13) + f14, 0.0f);
                        }
                        i16++;
                        str3 = str15;
                        f11 = f14;
                        listAsList2 = listAsList2;
                        str5 = str5;
                    }
                    canvas.restore();
                    i15 = i211 + 1;
                    listX2 = list6;
                }
                i14 = i29 + 1;
                f18 = f13;
                size3 = i28;
            }
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    public final h v(int i7) {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size(); size < i7; size++) {
            h hVar = new h();
            hVar.f8470a = "";
            hVar.f8471b = 0.0f;
            arrayList.add(hVar);
        }
        return (h) arrayList.get(i7 - 1);
    }

    public final List x(String str, float f2, n7.d dVar, float f10, float f11, boolean z10) {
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
                n7.e eVar = (n7.e) this.M.f5137g.b(null, n7.e.a(cCharAt, dVar.f7329a, dVar.f7331c));
                if (eVar != null) {
                    fMeasureText = (u7.f.c() * ((float) eVar.f7334c) * f10) + f11;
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
                h hVarV = v(i7);
                if (i11 == i10) {
                    String strSubstring = str.substring(i10, i12);
                    String strTrim = strSubstring.trim();
                    float length = (f13 - fMeasureText) - ((strTrim.length() - strSubstring.length()) * f15);
                    hVarV.f8470a = strTrim;
                    hVarV.f8471b = length;
                    i10 = i12;
                    i11 = i10;
                    f13 = fMeasureText;
                    f14 = f13;
                } else {
                    String strSubstring2 = str.substring(i10, i11 - 1);
                    String strTrim2 = strSubstring2.trim();
                    float length2 = ((f13 - f14) - ((strSubstring2.length() - strTrim2.length()) * f15)) - f15;
                    hVarV.f8470a = strTrim2;
                    hVarV.f8471b = length2;
                    f13 = f14;
                    i10 = i11;
                }
            }
        }
        if (f13 > 0.0f) {
            i7++;
            h hVarV2 = v(i7);
            hVarV2.f8470a = str.substring(i10);
            hVarV2.f8471b = f13;
        }
        return this.J.subList(0, i7);
    }
}
