package i8;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import com.oplus.anim.b0;
import com.oplus.anim.model.content.Mask$MaskMode;
import com.oplus.anim.model.layer.Layer$MatteType;
import d8.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements c8.e, d8.a, f8.g {
    public float A;
    public BlurMaskFilter B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f9870a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix f9871b = new Matrix();
    public final Matrix c = new Matrix();
    public final b8.a d = new b8.a(1, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b8.a f9872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b8.a f9873f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b8.a f9874g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b8.a f9875h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f9876i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f9877j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RectF f9878k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RectF f9879l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final RectF f9880m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Matrix f9881n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.oplus.anim.i f9882o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final g f9883p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ta.d f9884q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final d8.i f9885r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c f9886s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public c f9887t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public List f9888u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ArrayList f9889v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final q f9890w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f9891y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public b8.a f9892z;

    public c(com.oplus.anim.i iVar, g gVar) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f9872e = new b8.a(mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f9873f = new b8.a(mode2);
        b8.a aVar = new b8.a(1, 0);
        this.f9874g = aVar;
        PorterDuff.Mode mode3 = PorterDuff.Mode.CLEAR;
        b8.a aVar2 = new b8.a();
        aVar2.setXfermode(new PorterDuffXfermode(mode3));
        this.f9875h = aVar2;
        this.f9876i = new RectF();
        this.f9877j = new RectF();
        this.f9878k = new RectF();
        this.f9879l = new RectF();
        this.f9880m = new RectF();
        this.f9881n = new Matrix();
        this.f9889v = new ArrayList();
        this.x = true;
        this.A = 0.0f;
        this.f9882o = iVar;
        this.f9883p = gVar;
        androidx.view.e.p(new StringBuilder(), gVar.c, "#draw");
        if (gVar.f9912u == Layer$MatteType.INVERT) {
            aVar.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            aVar.setXfermode(new PorterDuffXfermode(mode));
        }
        g8.d dVar = gVar.f9900i;
        dVar.getClass();
        q qVar = new q(dVar);
        this.f9890w = qVar;
        qVar.b(this);
        List list = gVar.f9899h;
        if (list != null && !list.isEmpty()) {
            ta.d dVar2 = new ta.d(list);
            this.f9884q = dVar2;
            Iterator it = ((ArrayList) dVar2.f13188b).iterator();
            while (it.hasNext()) {
                ((d8.e) it.next()).a(this);
            }
            for (d8.e eVar : (ArrayList) this.f9884q.c) {
                d(eVar);
                eVar.a(this);
            }
        }
        g gVar2 = this.f9883p;
        if (gVar2.f9911t.isEmpty()) {
            if (true != this.x) {
                this.x = true;
                this.f9882o.invalidateSelf();
                return;
            }
            return;
        }
        d8.i iVar2 = new d8.i(gVar2.f9911t);
        this.f9885r = iVar2;
        iVar2.f8495b = true;
        iVar2.a(new d8.a() { // from class: i8.a
            @Override // d8.a
            public final void b() {
                c cVar = this.f9867a;
                boolean z10 = cVar.f9885r.l() == 1.0f;
                if (z10 != cVar.x) {
                    cVar.x = z10;
                    cVar.f9882o.invalidateSelf();
                }
            }
        });
        boolean z10 = ((Float) this.f9885r.f()).floatValue() == 1.0f;
        if (z10 != this.x) {
            this.x = z10;
            this.f9882o.invalidateSelf();
        }
        d(this.f9885r);
    }

    @Override // c8.e
    public void a(RectF rectF, Matrix matrix, boolean z10) {
        this.f9876i.set(0.0f, 0.0f, 0.0f, 0.0f);
        i();
        Matrix matrix2 = this.f9881n;
        matrix2.set(matrix);
        if (z10) {
            List list = this.f9888u;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(((c) this.f9888u.get(size)).f9890w.g());
                }
            } else {
                c cVar = this.f9887t;
                if (cVar != null) {
                    matrix2.preConcat(cVar.f9890w.g());
                }
            }
        }
        matrix2.preConcat(this.f9890w.g());
    }

    @Override // d8.a
    public final void b() {
        this.f9882o.invalidateSelf();
    }

    @Override // c8.c
    public final void c(List list, List list2) {
    }

    public final void d(d8.e eVar) {
        if (eVar == null) {
            return;
        }
        this.f9889v.add(eVar);
    }

    @Override // c8.e
    public final void e(Canvas canvas, Matrix matrix, int i9) {
        float f3;
        b8.a aVar;
        char c;
        int i10;
        Integer num;
        int i11 = 1;
        if (this.x) {
            g gVar = this.f9883p;
            if (!gVar.f9913v) {
                i();
                Matrix matrix2 = this.f9871b;
                matrix2.reset();
                matrix2.set(matrix);
                for (int size = this.f9888u.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(((c) this.f9888u.get(size)).f9890w.g());
                }
                re.c.x();
                q qVar = this.f9890w;
                d8.e eVar = (d8.e) qVar.f8534j;
                int iIntValue = (int) ((((i9 / 255.0f) * ((eVar == null || (num = (Integer) eVar.f()) == null) ? 100 : num.intValue())) / 100.0f) * 255.0f);
                if (!(this.f9886s != null) && !n()) {
                    matrix2.preConcat(qVar.g());
                    k(canvas, matrix2, iIntValue);
                    re.c.x();
                    re.c.x();
                    o();
                    return;
                }
                RectF rectF = this.f9876i;
                a(rectF, matrix2, false);
                if (this.f9886s != null) {
                    if (gVar.f9912u != Layer$MatteType.INVERT) {
                        RectF rectF2 = this.f9879l;
                        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                        this.f9886s.a(rectF2, matrix, true);
                        if (!rectF.intersect(rectF2)) {
                            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                    }
                }
                matrix2.preConcat(qVar.g());
                RectF rectF3 = this.f9878k;
                rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
                boolean zN = n();
                Path path = this.f9870a;
                ta.d dVar = this.f9884q;
                int i12 = 2;
                if (zN) {
                    int size2 = ((List) dVar.d).size();
                    int i13 = 0;
                    while (true) {
                        if (i13 < size2) {
                            h8.f fVar = (h8.f) ((List) dVar.d).get(i13);
                            Path path2 = (Path) ((d8.e) ((ArrayList) dVar.f13188b).get(i13)).f();
                            if (path2 != null) {
                                path.set(path2);
                                path.transform(matrix2);
                                int i14 = b.f9869b[fVar.f9530a.ordinal()];
                                if (i14 != i11 && i14 != i12 && ((i14 != 3 && i14 != 4) || !fVar.d)) {
                                    RectF rectF4 = this.f9880m;
                                    path.computeBounds(rectF4, false);
                                    if (i13 == 0) {
                                        rectF3.set(rectF4);
                                    } else {
                                        rectF3.set(Math.min(rectF3.left, rectF4.left), Math.min(rectF3.top, rectF4.top), Math.max(rectF3.right, rectF4.right), Math.max(rectF3.bottom, rectF4.bottom));
                                        i11 = 1;
                                    }
                                }
                            }
                            i13 += i11;
                            i12 = 2;
                        } else if (!rectF.intersect(rectF3)) {
                            f3 = 0.0f;
                            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                            break;
                        }
                        f3 = 0.0f;
                        break;
                    }
                } else {
                    f3 = 0.0f;
                }
                RectF rectF5 = this.f9877j;
                rectF5.set(f3, f3, canvas.getWidth(), canvas.getHeight());
                Matrix matrix3 = this.c;
                canvas.getMatrix(matrix3);
                if (!matrix3.isIdentity()) {
                    matrix3.invert(matrix3);
                    matrix3.mapRect(rectF5);
                }
                if (!rectF.intersect(rectF5)) {
                    rectF.set(f3, f3, f3, f3);
                }
                re.c.x();
                if (rectF.width() >= 1.0f && rectF.height() >= 1.0f) {
                    b8.a aVar2 = this.d;
                    aVar2.setAlpha(255);
                    a8.b bVar = l8.f.f11410a;
                    canvas.saveLayer(rectF, aVar2);
                    re.c.x();
                    re.c.x();
                    j(canvas);
                    k(canvas, matrix2, iIntValue);
                    re.c.x();
                    if (n()) {
                        b8.a aVar3 = this.f9872e;
                        canvas.saveLayer(rectF, aVar3);
                        re.c.x();
                        re.c.x();
                        int i15 = 0;
                        while (i15 < ((List) dVar.d).size()) {
                            List list = (List) dVar.d;
                            h8.f fVar2 = (h8.f) list.get(i15);
                            ArrayList arrayList = (ArrayList) dVar.f13188b;
                            d8.e eVar2 = (d8.e) arrayList.get(i15);
                            d8.e eVar3 = (d8.e) ((ArrayList) dVar.c).get(i15);
                            ta.d dVar2 = dVar;
                            int i16 = b.f9869b[fVar2.f9530a.ordinal()];
                            if (i16 != 1) {
                                b8.a aVar4 = this.f9873f;
                                boolean z10 = fVar2.d;
                                if (i16 == 2) {
                                    if (i15 == 0) {
                                        aVar2.setColor(-16777216);
                                        aVar2.setAlpha(255);
                                        canvas.drawRect(rectF, aVar2);
                                    }
                                    if (z10) {
                                        canvas.saveLayer(rectF, aVar4);
                                        re.c.x();
                                        canvas.drawRect(rectF, aVar2);
                                        aVar4.setAlpha((int) (((Integer) eVar3.f()).intValue() * 2.55f));
                                        path.set((Path) eVar2.f());
                                        path.transform(matrix2);
                                        canvas.drawPath(path, aVar4);
                                        canvas.restore();
                                    } else {
                                        path.set((Path) eVar2.f());
                                        path.transform(matrix2);
                                        canvas.drawPath(path, aVar4);
                                    }
                                } else if (i16 != 3) {
                                    if (i16 == 4) {
                                        if (z10) {
                                            canvas.saveLayer(rectF, aVar2);
                                            re.c.x();
                                            canvas.drawRect(rectF, aVar2);
                                            path.set((Path) eVar2.f());
                                            path.transform(matrix2);
                                            aVar2.setAlpha((int) (((Integer) eVar3.f()).intValue() * 2.55f));
                                            canvas.drawPath(path, aVar4);
                                            canvas.restore();
                                        } else {
                                            path.set((Path) eVar2.f());
                                            path.transform(matrix2);
                                            aVar2.setAlpha((int) (((Integer) eVar3.f()).intValue() * 2.55f));
                                            canvas.drawPath(path, aVar2);
                                        }
                                    }
                                } else if (z10) {
                                    canvas.saveLayer(rectF, aVar3);
                                    re.c.x();
                                    canvas.drawRect(rectF, aVar2);
                                    aVar4.setAlpha((int) (((Integer) eVar3.f()).intValue() * 2.55f));
                                    path.set((Path) eVar2.f());
                                    path.transform(matrix2);
                                    canvas.drawPath(path, aVar4);
                                    canvas.restore();
                                } else {
                                    canvas.saveLayer(rectF, aVar3);
                                    re.c.x();
                                    path.set((Path) eVar2.f());
                                    path.transform(matrix2);
                                    aVar2.setAlpha((int) (((Integer) eVar3.f()).intValue() * 2.55f));
                                    canvas.drawPath(path, aVar2);
                                    canvas.restore();
                                }
                            } else {
                                if (!arrayList.isEmpty()) {
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 >= list.size()) {
                                            c = 255;
                                            i10 = 1;
                                            aVar2.setAlpha(255);
                                            canvas.drawRect(rectF, aVar2);
                                            break;
                                        }
                                        if (((h8.f) list.get(i17)).f9530a == Mask$MaskMode.MASK_MODE_NONE) {
                                            i17++;
                                        }
                                    }
                                }
                                i15 += i10;
                                dVar = dVar2;
                            }
                            c = 255;
                            i10 = 1;
                            i15 += i10;
                            dVar = dVar2;
                        }
                        canvas.restore();
                        re.c.x();
                    }
                    if (this.f9886s != null) {
                        canvas.saveLayer(rectF, this.f9874g);
                        re.c.x();
                        re.c.x();
                        j(canvas);
                        this.f9886s.e(canvas, matrix, iIntValue);
                        canvas.restore();
                        re.c.x();
                        re.c.x();
                    }
                    canvas.restore();
                    re.c.x();
                }
                if (this.f9891y && (aVar = this.f9892z) != null) {
                    aVar.setStyle(Paint.Style.STROKE);
                    this.f9892z.setColor(-251901);
                    this.f9892z.setStrokeWidth(4.0f);
                    canvas.drawRect(rectF, this.f9892z);
                    this.f9892z.setStyle(Paint.Style.FILL);
                    this.f9892z.setColor(1357638635);
                    canvas.drawRect(rectF, this.f9892z);
                }
                re.c.x();
                o();
                return;
            }
        }
        re.c.x();
    }

    @Override // f8.g
    public void g(ColorFilter colorFilter, com.oplus.drs.core.rt.c cVar) {
        this.f9890w.c(colorFilter, cVar);
    }

    @Override // f8.g
    public final void h(f8.f fVar, int i9, ArrayList arrayList, f8.f fVar2) {
        c cVar = this.f9886s;
        g gVar = this.f9883p;
        if (cVar != null) {
            String str = cVar.f9883p.c;
            fVar2.getClass();
            f8.f fVar3 = new f8.f(fVar2);
            fVar3.f8882a.add(str);
            if (fVar.a(i9, this.f9886s.f9883p.c)) {
                c cVar2 = this.f9886s;
                f8.f fVar4 = new f8.f(fVar3);
                fVar4.f8883b = cVar2;
                arrayList.add(fVar4);
            }
            if (fVar.d(i9, gVar.c)) {
                this.f9886s.q(fVar, fVar.b(i9, this.f9886s.f9883p.c) + i9, arrayList, fVar3);
            }
        }
        if (fVar.c(i9, gVar.c)) {
            String str2 = gVar.c;
            if (!"__container".equals(str2)) {
                fVar2.getClass();
                f8.f fVar5 = new f8.f(fVar2);
                fVar5.f8882a.add(str2);
                if (fVar.a(i9, str2)) {
                    f8.f fVar6 = new f8.f(fVar5);
                    fVar6.f8883b = this;
                    arrayList.add(fVar6);
                }
                fVar2 = fVar5;
            }
            if (fVar.d(i9, str2)) {
                q(fVar, fVar.b(i9, str2) + i9, arrayList, fVar2);
            }
        }
    }

    public final void i() {
        if (this.f9888u != null) {
            return;
        }
        if (this.f9887t == null) {
            this.f9888u = Collections.emptyList();
            return;
        }
        this.f9888u = new ArrayList();
        for (c cVar = this.f9887t; cVar != null; cVar = cVar.f9887t) {
            this.f9888u.add(cVar);
        }
    }

    public final void j(Canvas canvas) {
        RectF rectF = this.f9876i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f9875h);
        re.c.x();
    }

    public abstract void k(Canvas canvas, Matrix matrix, int i9);

    public j8.b l() {
        return this.f9883p.f9914w;
    }

    public sc.b m() {
        return this.f9883p.x;
    }

    public final boolean n() {
        ta.d dVar = this.f9884q;
        return (dVar == null || ((ArrayList) dVar.f13188b).isEmpty()) ? false : true;
    }

    public final void o() {
        b0 b0Var = this.f9882o.f7265a.f7237a;
        String str = this.f9883p.c;
        if (b0Var.f7252a) {
            HashMap map = b0Var.c;
            l8.d dVar = (l8.d) map.get(str);
            if (dVar == null) {
                dVar = new l8.d();
                map.put(str, dVar);
            }
            int i9 = dVar.f11408a + 1;
            dVar.f11408a = i9;
            if (i9 == Integer.MAX_VALUE) {
                dVar.f11408a = i9 / 2;
            }
            if (str.equals("__container")) {
                k.f fVar = (k.f) b0Var.f7253b.iterator();
                if (fVar.hasNext()) {
                    fVar.next().getClass();
                    throw new ClassCastException();
                }
            }
        }
    }

    public final void p(d8.e eVar) {
        this.f9889v.remove(eVar);
    }

    public void q(f8.f fVar, int i9, ArrayList arrayList, f8.f fVar2) {
    }

    public void r(boolean z10) {
        if (z10 && this.f9892z == null) {
            this.f9892z = new b8.a();
        }
        this.f9891y = z10;
    }

    public void s(float f3) {
        q qVar = this.f9890w;
        d8.e eVar = (d8.e) qVar.f8534j;
        if (eVar != null) {
            eVar.j(f3);
        }
        d8.e eVar2 = (d8.e) qVar.f8535k;
        if (eVar2 != null) {
            eVar2.j(f3);
        }
        d8.e eVar3 = (d8.e) qVar.f8536l;
        if (eVar3 != null) {
            eVar3.j(f3);
        }
        d8.e eVar4 = (d8.e) qVar.f8530f;
        if (eVar4 != null) {
            eVar4.j(f3);
        }
        d8.e eVar5 = (d8.e) qVar.f8531g;
        if (eVar5 != null) {
            eVar5.j(f3);
        }
        d8.e eVar6 = (d8.e) qVar.f8532h;
        if (eVar6 != null) {
            eVar6.j(f3);
        }
        d8.e eVar7 = (d8.e) qVar.f8533i;
        if (eVar7 != null) {
            eVar7.j(f3);
        }
        d8.i iVar = (d8.i) qVar.f8537m;
        if (iVar != null) {
            iVar.j(f3);
        }
        d8.i iVar2 = (d8.i) qVar.f8538n;
        if (iVar2 != null) {
            iVar2.j(f3);
        }
        ta.d dVar = this.f9884q;
        int i9 = 0;
        if (dVar != null) {
            int i10 = 0;
            while (true) {
                ArrayList arrayList = (ArrayList) dVar.f13188b;
                if (i10 >= arrayList.size()) {
                    break;
                }
                ((d8.e) arrayList.get(i10)).j(f3);
                i10++;
            }
        }
        d8.i iVar3 = this.f9885r;
        if (iVar3 != null) {
            iVar3.j(f3);
        }
        c cVar = this.f9886s;
        if (cVar != null) {
            cVar.s(f3);
        }
        while (true) {
            ArrayList arrayList2 = this.f9889v;
            if (i9 >= arrayList2.size()) {
                return;
            }
            ((d8.e) arrayList2.get(i9)).j(f3);
            i9++;
        }
    }
}
