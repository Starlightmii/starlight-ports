package com.oplus.systemui.plugins.r8;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.core.graphics.BlendModeCompat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Ha implements InterfaceC0201g9, R2, Wd {
    public final Path a;
    public final C0123de b;
    public final X2 c;
    public final String d;
    public final boolean e;
    public final ArrayList f;
    public final O6 g;
    public final O6 h;
    public C0719yp i;
    public final com.airbnb.lottie.b j;
    public V2 k;
    public float l;
    public final C0424o9 m;

    public Ha(com.airbnb.lottie.b bVar, X2 x2, Fl fl) {
        BlendModeCompat blendModeCompat;
        Path path = new Path();
        this.a = path;
        C0123de c0123de = new C0123de(1, 0);
        this.b = c0123de;
        this.f = new ArrayList();
        this.c = x2;
        this.d = fl.c;
        this.e = fl.f;
        this.j = bVar;
        if (x2.k() != null) {
            V2 v2A = ((F0) x2.k().c).a();
            this.k = v2A;
            v2A.a(this);
            x2.e(this.k);
        }
        if (x2.l() != null) {
            this.m = new C0424o9(this, x2, x2.l());
        }
        E0 e0 = fl.d;
        if (e0 == null) {
            this.g = null;
            this.h = null;
            return;
        }
        E0 e1 = fl.e;
        int iOrdinal = x2.p.y.ordinal();
        if (iOrdinal == 2) {
            blendModeCompat = BlendModeCompat.c;
        } else if (iOrdinal == 3) {
            blendModeCompat = BlendModeCompat.d;
        } else if (iOrdinal == 4) {
            blendModeCompat = BlendModeCompat.e;
        } else if (iOrdinal != 5) {
            blendModeCompat = iOrdinal != 16 ? null : BlendModeCompat.b;
        } else {
            blendModeCompat = BlendModeCompat.f;
        }
        int i = Jh.a;
        Ih.a(c0123de, blendModeCompat != null ? AbstractC0251i3.a(blendModeCompat) : null);
        path.setFillType(fl.b);
        V2 v2A2 = e0.a();
        this.g = (O6) v2A2;
        v2A2.a(this);
        x2.e(v2A2);
        V2 v2A3 = e1.a();
        this.h = (O6) v2A3;
        v2A3.a(this);
        x2.e(v2A3);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0201g9
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.a;
        path.reset();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((InterfaceC0099ci) arrayList.get(i)).h(), matrix);
                i++;
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.R2
    public final void b() {
        this.j.invalidateSelf();
    }

    @Override // com.oplus.systemui.plugins.r8.I7
    public final void c(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            I7 i7 = (I7) list2.get(i);
            if (i7 instanceof InterfaceC0099ci) {
                this.f.add((InterfaceC0099ci) i7);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Vd
    public final void d(ColorFilter colorFilter, C0667x1 c0667x1) {
        PointF pointF = Ef.a;
        if (colorFilter == 1) {
            this.g.j(c0667x1);
            return;
        }
        if (colorFilter == 4) {
            this.h.j(c0667x1);
            return;
        }
        ColorFilter colorFilter2 = Ef.F;
        X2 x2 = this.c;
        if (colorFilter == colorFilter2) {
            C0719yp c0719yp = this.i;
            if (c0719yp != null) {
                x2.o(c0719yp);
            }
            C0719yp c0719yp2 = new C0719yp(c0667x1, null);
            this.i = c0719yp2;
            c0719yp2.a(this);
            x2.e(this.i);
            return;
        }
        if (colorFilter == Ef.e) {
            V2 v2 = this.k;
            if (v2 != null) {
                v2.j(c0667x1);
                return;
            }
            C0719yp c0719yp3 = new C0719yp(c0667x1, null);
            this.k = c0719yp3;
            c0719yp3.a(this);
            x2.e(this.k);
            return;
        }
        C0424o9 c0424o9 = this.m;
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
    @Override // com.oplus.systemui.plugins.r8.InterfaceC0201g9
    public final void g(Canvas canvas, Matrix matrix, int i) {
        BlurMaskFilter blurMaskFilter;
        if (this.e) {
            return;
        }
        O6 o6 = this.g;
        int iK = o6.k(o6.c.i(), o6.c());
        int iIntValue = (int) ((((i / 255.0f) * ((Integer) this.h.e()).intValue()) / 100.0f) * 255.0f);
        PointF pointF = Fg.a;
        int i2 = 0;
        int iMax = (Math.max(0, Math.min(255, iIntValue)) << 24) | (iK & 16777215);
        C0123de c0123de = this.b;
        c0123de.setColor(iMax);
        C0719yp c0719yp = this.i;
        if (c0719yp != null) {
            c0123de.setColorFilter((ColorFilter) c0719yp.e());
        }
        V2 v2 = this.k;
        if (v2 != null) {
            float fFloatValue = ((Float) v2.e()).floatValue();
            if (fFloatValue == 0.0f) {
                c0123de.setMaskFilter(null);
            } else if (fFloatValue != this.l) {
                X2 x2 = this.c;
                if (x2.A == fFloatValue) {
                    blurMaskFilter = x2.B;
                } else {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(fFloatValue / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    x2.B = blurMaskFilter2;
                    x2.A = fFloatValue;
                    blurMaskFilter = blurMaskFilter2;
                }
                c0123de.setMaskFilter(blurMaskFilter);
            }
            this.l = fFloatValue;
        }
        C0424o9 c0424o9 = this.m;
        if (c0424o9 != null) {
            c0424o9.a(c0123de);
        }
        Path path = this.a;
        path.reset();
        while (true) {
            ArrayList arrayList = this.f;
            if (i2 >= arrayList.size()) {
                canvas.drawPath(path, c0123de);
                return;
            } else {
                path.addPath(((InterfaceC0099ci) arrayList.get(i2)).h(), matrix);
                i2++;
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.I7
    public final String getName() {
        return this.d;
    }
}
