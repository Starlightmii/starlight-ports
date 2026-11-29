package com.oplus.systemui.plugins.r8;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.a3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0028a3 implements R2, Wd, InterfaceC0201g9 {
    public final com.airbnb.lottie.b e;
    public final X2 f;
    public final float[] h;
    public final C0123de i;
    public final Ma j;
    public final O6 k;
    public final ArrayList l;
    public final Ma m;
    public C0719yp n;
    public V2 o;
    public float p;
    public final C0424o9 q;
    public final PathMeasure a = new PathMeasure();
    public final Path b = new Path();
    public final Path c = new Path();
    public final RectF d = new RectF();
    public final ArrayList g = new ArrayList();

    public AbstractC0028a3(com.airbnb.lottie.b bVar, X2 x2, Paint.Cap cap, Paint.Join join, float f, E0 e0, F0 f0, ArrayList arrayList, F0 f1) {
        C0123de c0123de = new C0123de(1, 0);
        this.i = c0123de;
        this.p = 0.0f;
        this.e = bVar;
        this.f = x2;
        c0123de.setStyle(Paint.Style.STROKE);
        c0123de.setStrokeCap(cap);
        c0123de.setStrokeJoin(join);
        c0123de.setStrokeMiter(f);
        this.k = (O6) e0.a();
        this.j = (Ma) f0.a();
        if (f1 == null) {
            this.m = null;
        } else {
            this.m = (Ma) f1.a();
        }
        this.l = new ArrayList(arrayList.size());
        this.h = new float[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            this.l.add(((F0) arrayList.get(i)).a());
        }
        x2.e(this.k);
        x2.e(this.j);
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            x2.e((V2) this.l.get(i2));
        }
        Ma ma = this.m;
        if (ma != null) {
            x2.e(ma);
        }
        this.k.a(this);
        this.j.a(this);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((V2) this.l.get(i3)).a(this);
        }
        Ma ma2 = this.m;
        if (ma2 != null) {
            ma2.a(this);
        }
        if (x2.k() != null) {
            V2 v2A = ((F0) x2.k().c).a();
            this.o = v2A;
            v2A.a(this);
            x2.e(this.o);
        }
        if (x2.l() != null) {
            this.q = new C0424o9(this, x2, x2.l());
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0201g9
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.b;
        path.reset();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                RectF rectF2 = this.d;
                path.computeBounds(rectF2, false);
                float fK = this.j.k() / 2.0f;
                rectF2.set(rectF2.left - fK, rectF2.top - fK, rectF2.right + fK, rectF2.bottom + fK);
                rectF.set(rectF2);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            }
            Z2 z2 = (Z2) arrayList.get(i);
            for (int i2 = 0; i2 < z2.a.size(); i2++) {
                path.addPath(((InterfaceC0099ci) z2.a.get(i2)).h(), matrix);
            }
            i++;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.R2
    public final void b() {
        this.e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0051  */
    /* JADX WARN: Code duplicated, block: B:25:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:39:0x0063 A[SYNTHETIC] */
    @Override // com.oplus.systemui.plugins.r8.I7
    public final void c(List list, List list2) {
        ShapeTrimPath$Type shapeTrimPath$Type;
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) list;
        int size = arrayList2.size() - 1;
        Z2 z2 = null;
        C0662wo c0662wo = null;
        while (true) {
            shapeTrimPath$Type = ShapeTrimPath$Type.c;
            if (size < 0) {
                break;
            }
            I7 i7 = (I7) arrayList2.get(size);
            if (i7 instanceof C0662wo) {
                C0662wo c0662wo2 = (C0662wo) i7;
                if (c0662wo2.c == shapeTrimPath$Type) {
                    c0662wo = c0662wo2;
                }
            }
            size--;
        }
        if (c0662wo != null) {
            c0662wo.d(this);
        }
        int size2 = list2.size();
        while (true) {
            size2--;
            arrayList = this.g;
            if (size2 < 0) {
                break;
            }
            I7 i8 = (I7) list2.get(size2);
            if (i8 instanceof C0662wo) {
                C0662wo c0662wo3 = (C0662wo) i8;
                if (c0662wo3.c == shapeTrimPath$Type) {
                    if (z2 != null) {
                        arrayList.add(z2);
                    }
                    Z2 z3 = new Z2(c0662wo3);
                    c0662wo3.d(this);
                    z2 = z3;
                } else if (!(i8 instanceof InterfaceC0099ci)) {
                    if (z2 == null) {
                        z2 = new Z2(c0662wo);
                    }
                    z2.a.add((InterfaceC0099ci) i8);
                }
            } else if (!(i8 instanceof InterfaceC0099ci)) {
                if (z2 == null) {
                    z2 = new Z2(c0662wo);
                }
                z2.a.add((InterfaceC0099ci) i8);
            }
        }
        if (z2 != null) {
            arrayList.add(z2);
        }
    }

    public void d(ColorFilter colorFilter, C0667x1 c0667x1) {
        PointF pointF = Ef.a;
        if (colorFilter == 4) {
            this.k.j(c0667x1);
            return;
        }
        if (colorFilter == Ef.n) {
            this.j.j(c0667x1);
            return;
        }
        ColorFilter colorFilter2 = Ef.F;
        X2 x2 = this.f;
        if (colorFilter == colorFilter2) {
            C0719yp c0719yp = this.n;
            if (c0719yp != null) {
                x2.o(c0719yp);
            }
            C0719yp c0719yp2 = new C0719yp(c0667x1, null);
            this.n = c0719yp2;
            c0719yp2.a(this);
            x2.e(this.n);
            return;
        }
        if (colorFilter == Ef.e) {
            V2 v2 = this.o;
            if (v2 != null) {
                v2.j(c0667x1);
                return;
            }
            C0719yp c0719yp3 = new C0719yp(c0667x1, null);
            this.o = c0719yp3;
            c0719yp3.a(this);
            x2.e(this.o);
            return;
        }
        C0424o9 c0424o9 = this.q;
        if (colorFilter == 5 && c0424o9 != null) {
            c0424o9.b.j(c0667x1);
            return;
        }
        if (colorFilter == Ef.B && c0424o9 != null) {
            c0424o9.c(c0667x1);
            return;
        }
        if (colorFilter == Ef.C && c0424o9 != null) {
            c0424o9.d.j(c0667x1);
            return;
        }
        if (colorFilter == Ef.D && c0424o9 != null) {
            c0424o9.e.j(c0667x1);
        } else {
            if (colorFilter != Ef.E || c0424o9 == null) {
                return;
            }
            c0424o9.f.j(c0667x1);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Vd
    public final void f(Ud ud, int i, ArrayList arrayList, Ud ud2) {
        Fg.f(ud, i, arrayList, ud2, this);
    }

    /* JADX WARN: Code duplicated, block: B:80:0x020b  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void g(Canvas canvas, Matrix matrix, int i) {
        int i2;
        float f;
        BlurMaskFilter blurMaskFilter;
        float[] fArr;
        AbstractC0028a3 abstractC0028a3 = this;
        int i3 = 1;
        float[] fArr2 = (float[]) AbstractC0579tp.d.get();
        boolean z = false;
        fArr2[0] = 0.0f;
        fArr2[1] = 0.0f;
        fArr2[2] = 37394.73f;
        fArr2[3] = 39575.234f;
        matrix.mapPoints(fArr2);
        if (fArr2[0] == fArr2[2] || fArr2[1] == fArr2[3]) {
            return;
        }
        O6 o6 = abstractC0028a3.k;
        float fK = (i / 255.0f) * o6.k(o6.c.i(), o6.c());
        float f2 = 100.0f;
        PointF pointF = Fg.a;
        int iMax = Math.max(0, Math.min(255, (int) ((fK / 100.0f) * 255.0f)));
        C0123de c0123de = abstractC0028a3.i;
        c0123de.setAlpha(iMax);
        c0123de.setStrokeWidth(AbstractC0579tp.d(matrix) * abstractC0028a3.j.k());
        if (c0123de.getStrokeWidth() <= 0.0f) {
            return;
        }
        ArrayList arrayList = abstractC0028a3.l;
        if (!arrayList.isEmpty()) {
            float fD = AbstractC0579tp.d(matrix);
            int i4 = 0;
            while (true) {
                int size = arrayList.size();
                fArr = abstractC0028a3.h;
                if (i4 >= size) {
                    break;
                }
                float fFloatValue = ((Float) ((V2) arrayList.get(i4)).e()).floatValue();
                fArr[i4] = fFloatValue;
                if (i4 % 2 == 0) {
                    if (fFloatValue < 1.0f) {
                        fArr[i4] = 1.0f;
                    }
                } else if (fFloatValue < 0.1f) {
                    fArr[i4] = 0.1f;
                }
                fArr[i4] = fArr[i4] * fD;
                i4++;
            }
            Ma ma = abstractC0028a3.m;
            c0123de.setPathEffect(new DashPathEffect(fArr, ma == null ? 0.0f : ((Float) ma.e()).floatValue() * fD));
        }
        C0719yp c0719yp = abstractC0028a3.n;
        if (c0719yp != null) {
            c0123de.setColorFilter((ColorFilter) c0719yp.e());
        }
        V2 v2 = abstractC0028a3.o;
        if (v2 != null) {
            float fFloatValue2 = ((Float) v2.e()).floatValue();
            if (fFloatValue2 == 0.0f) {
                c0123de.setMaskFilter(null);
            } else if (fFloatValue2 != abstractC0028a3.p) {
                X2 x2 = abstractC0028a3.f;
                if (x2.A == fFloatValue2) {
                    blurMaskFilter = x2.B;
                } else {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(fFloatValue2 / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    x2.B = blurMaskFilter2;
                    x2.A = fFloatValue2;
                    blurMaskFilter = blurMaskFilter2;
                }
                c0123de.setMaskFilter(blurMaskFilter);
            }
            abstractC0028a3.p = fFloatValue2;
        }
        C0424o9 c0424o9 = abstractC0028a3.q;
        if (c0424o9 != null) {
            c0424o9.a(c0123de);
        }
        int i5 = 0;
        while (true) {
            ArrayList arrayList2 = abstractC0028a3.g;
            if (i5 >= arrayList2.size()) {
                return;
            }
            Z2 z2 = (Z2) arrayList2.get(i5);
            C0662wo c0662wo = z2.b;
            Path path = abstractC0028a3.b;
            ArrayList arrayList3 = z2.a;
            if (c0662wo != null) {
                path.reset();
                for (int size2 = arrayList3.size() - i3; size2 >= 0; size2--) {
                    path.addPath(((InterfaceC0099ci) arrayList3.get(size2)).h(), matrix);
                }
                C0662wo c0662wo2 = z2.b;
                float fFloatValue3 = ((Float) c0662wo2.d.e()).floatValue() / f2;
                float fFloatValue4 = ((Float) c0662wo2.e.e()).floatValue() / f2;
                float fFloatValue5 = ((Float) c0662wo2.f.e()).floatValue() / 360.0f;
                if (fFloatValue3 >= 0.01f || fFloatValue4 <= 0.99f) {
                    PathMeasure pathMeasure = abstractC0028a3.a;
                    pathMeasure.setPath(path, z);
                    float length = pathMeasure.getLength();
                    while (pathMeasure.nextContour()) {
                        length = pathMeasure.getLength() + length;
                    }
                    float f3 = fFloatValue5 * length;
                    float f4 = (fFloatValue3 * length) + f3;
                    float fMin = Math.min((fFloatValue4 * length) + f3, (f4 + length) - 1.0f);
                    int size3 = arrayList3.size() - i3;
                    float f5 = 0.0f;
                    while (size3 >= 0) {
                        int i6 = i3;
                        Path path2 = abstractC0028a3.c;
                        path2.set(((InterfaceC0099ci) arrayList3.get(size3)).h());
                        path2.transform(matrix);
                        pathMeasure.setPath(path2, z);
                        float length2 = pathMeasure.getLength();
                        if (fMin > length) {
                            float f6 = fMin - length;
                            if (f6 >= f5 + length2 || f5 >= f6) {
                                f = f5 + length2;
                                if (f < f4 && f5 <= fMin) {
                                    if (f > fMin || f4 >= f5) {
                                        AbstractC0579tp.a(path2, f4 < f5 ? 0.0f : (f4 - f5) / length2, fMin > f ? 1.0f : (fMin - f5) / length2, 0.0f);
                                        canvas.drawPath(path2, c0123de);
                                    } else {
                                        canvas.drawPath(path2, c0123de);
                                    }
                                }
                            } else {
                                AbstractC0579tp.a(path2, f4 > length ? (f4 - length) / length2 : 0.0f, Math.min(f6 / length2, 1.0f), 0.0f);
                                canvas.drawPath(path2, c0123de);
                            }
                        } else {
                            f = f5 + length2;
                            if (f < f4) {
                            }
                        }
                        f5 += length2;
                        size3--;
                        abstractC0028a3 = this;
                        i3 = i6;
                        z = false;
                    }
                } else {
                    canvas.drawPath(path, c0123de);
                }
                i2 = i3;
            } else {
                i2 = i3;
                path.reset();
                for (int size4 = arrayList3.size() - 1; size4 >= 0; size4--) {
                    path.addPath(((InterfaceC0099ci) arrayList3.get(size4)).h(), matrix);
                }
                canvas.drawPath(path, c0123de);
            }
            i5++;
            abstractC0028a3 = this;
            i3 = i2;
            z = false;
            f2 = 100.0f;
        }
    }
}
