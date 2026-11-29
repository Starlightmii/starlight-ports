package q7;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import com.oplus.anim.y;
import h1.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import l7.o;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements k7.e, l7.a, n7.g {
    public float A;
    public BlurMaskFilter B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f8424a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix f8425b = new Matrix();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f8426c = new Matrix();
    public final f1.a d = new f1.a(1 == true ? 1 : 0, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f1.a f8427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f1.a f8428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f1.a f8429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f1.a f8430h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f8431i;
    public final RectF j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RectF f8432k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RectF f8433l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final RectF f8434m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Matrix f8435n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.oplus.anim.i f8436o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final e f8437p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final k f8438q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final l7.g f8439r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public b f8440s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public b f8441t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public List f8442u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ArrayList f8443v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final o f8444w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f8445x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f8446y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public f1.a f8447z;

    public b(com.oplus.anim.i iVar, e eVar) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f8427e = new f1.a(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f8428f = new f1.a(1, mode2);
        f1.a aVar = new f1.a(1 == true ? 1 : 0, 1);
        this.f8429g = aVar;
        PorterDuff.Mode mode3 = PorterDuff.Mode.CLEAR;
        f1.a aVar2 = new f1.a(1);
        aVar2.setXfermode(new PorterDuffXfermode(mode3));
        this.f8430h = aVar2;
        this.f8431i = new RectF();
        this.j = new RectF();
        this.f8432k = new RectF();
        this.f8433l = new RectF();
        this.f8434m = new RectF();
        this.f8435n = new Matrix();
        this.f8443v = new ArrayList();
        this.f8445x = true;
        this.A = 0.0f;
        this.f8436o = iVar;
        this.f8437p = eVar;
        a0.c.q(new StringBuilder(), eVar.f8450c, "#draw");
        if (eVar.f8466u == 3) {
            aVar.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            aVar.setXfermode(new PorterDuffXfermode(mode));
        }
        o7.d dVar = eVar.f8455i;
        dVar.getClass();
        o oVar = new o(dVar);
        this.f8444w = oVar;
        oVar.b(this);
        List list = eVar.f8454h;
        if (list != null && !list.isEmpty()) {
            k kVar = new k(list, 1);
            this.f8438q = kVar;
            ArrayList arrayList = kVar.f6139a;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                ((l7.c) obj).a(this);
            }
            ArrayList arrayList2 = this.f8438q.f6140b;
            int size2 = arrayList2.size();
            int i10 = 0;
            while (i10 < size2) {
                Object obj2 = arrayList2.get(i10);
                i10++;
                l7.c cVar = (l7.c) obj2;
                d(cVar);
                cVar.a(this);
            }
        }
        e eVar2 = this.f8437p;
        if (eVar2.f8465t.isEmpty()) {
            if (true != this.f8445x) {
                this.f8445x = true;
                this.f8436o.invalidateSelf();
                return;
            }
            return;
        }
        l7.g gVar = new l7.g(eVar2.f8465t);
        this.f8439r = gVar;
        gVar.f7008b = true;
        gVar.a(new l7.a() { // from class: q7.a
            @Override // l7.a
            public final void b() {
                b bVar = this.f8423a;
                boolean z10 = bVar.f8439r.l() == 1.0f;
                if (z10 != bVar.f8445x) {
                    bVar.f8445x = z10;
                    bVar.f8436o.invalidateSelf();
                }
            }
        });
        boolean z10 = ((Float) this.f8439r.f()).floatValue() == 1.0f;
        if (z10 != this.f8445x) {
            this.f8445x = z10;
            this.f8436o.invalidateSelf();
        }
        d(this.f8439r);
    }

    @Override // k7.e
    public void a(RectF rectF, Matrix matrix, boolean z10) {
        this.f8431i.set(0.0f, 0.0f, 0.0f, 0.0f);
        i();
        Matrix matrix2 = this.f8435n;
        matrix2.set(matrix);
        if (z10) {
            List list = this.f8442u;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(((b) this.f8442u.get(size)).f8444w.e());
                }
            } else {
                b bVar = this.f8441t;
                if (bVar != null) {
                    matrix2.preConcat(bVar.f8444w.e());
                }
            }
        }
        matrix2.preConcat(this.f8444w.e());
    }

    @Override // l7.a
    public final void b() {
        this.f8436o.invalidateSelf();
    }

    @Override // k7.c
    public final void c(List list, List list2) {
    }

    public final void d(l7.c cVar) {
        if (cVar == null) {
            return;
        }
        this.f8443v.add(cVar);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x010e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0112  */
    @Override // k7.e
    public final void e(Canvas canvas, Matrix matrix, int i7) {
        int i10;
        float f2;
        RectF rectF;
        f1.a aVar;
        Integer num;
        int i11 = 1;
        if (this.f8445x) {
            e eVar = this.f8437p;
            if (!eVar.f8467v) {
                i();
                Matrix matrix2 = this.f8425b;
                matrix2.reset();
                matrix2.set(matrix);
                for (int size = this.f8442u.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(((b) this.f8442u.get(size)).f8444w.e());
                }
                pa.d.e();
                o oVar = this.f8444w;
                l7.c cVar = oVar.j;
                int iIntValue = (int) ((((i7 / 255.0f) * ((cVar == null || (num = (Integer) cVar.f()) == null) ? 100 : num.intValue())) / 100.0f) * 255.0f);
                if (!(this.f8440s != null) && !n()) {
                    matrix2.preConcat(oVar.e());
                    k(canvas, matrix2, iIntValue);
                    pa.d.e();
                    pa.d.e();
                    o();
                    return;
                }
                RectF rectF2 = this.f8431i;
                a(rectF2, matrix2, false);
                int i12 = 3;
                if (this.f8440s != null && eVar.f8466u != 3) {
                    RectF rectF3 = this.f8433l;
                    rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
                    this.f8440s.a(rectF3, matrix, true);
                    if (!rectF2.intersect(rectF3)) {
                        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                }
                matrix2.preConcat(oVar.e());
                RectF rectF4 = this.f8432k;
                rectF4.set(0.0f, 0.0f, 0.0f, 0.0f);
                boolean zN = n();
                Path path = this.f8424a;
                k kVar = this.f8438q;
                int i13 = 2;
                if (zN) {
                    int size2 = kVar.f6141c.size();
                    int i14 = 0;
                    while (true) {
                        if (i14 < size2) {
                            p7.f fVar = (p7.f) kVar.f6141c.get(i14);
                            Path path2 = (Path) ((l7.c) kVar.f6139a.get(i14)).f();
                            if (path2 != null) {
                                path.set(path2);
                                path.transform(matrix2);
                                int iC = n.f.c(fVar.f8242a);
                                if (iC != 0) {
                                    if (iC != i11) {
                                        if (iC != i13) {
                                            if (iC == i12) {
                                            }
                                            rectF = this.f8434m;
                                            path.computeBounds(rectF, false);
                                            if (i14 == 0) {
                                                rectF4.set(rectF);
                                            } else {
                                                rectF4.set(Math.min(rectF4.left, rectF.left), Math.min(rectF4.top, rectF.top), Math.max(rectF4.right, rectF.right), Math.max(rectF4.bottom, rectF.bottom));
                                            }
                                        }
                                    }
                                    i10 = i11;
                                }
                                if (fVar.d) {
                                    i10 = i11;
                                }
                                rectF = this.f8434m;
                                path.computeBounds(rectF, false);
                                if (i14 == 0) {
                                    rectF4.set(rectF);
                                } else {
                                    rectF4.set(Math.min(rectF4.left, rectF.left), Math.min(rectF4.top, rectF.top), Math.max(rectF4.right, rectF.right), Math.max(rectF4.bottom, rectF.bottom));
                                }
                            }
                            i14++;
                            i11 = i11;
                            i12 = 3;
                            i13 = 2;
                        } else {
                            i10 = i11;
                            if (!rectF2.intersect(rectF4)) {
                                f2 = 0.0f;
                                rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                        }
                        f2 = 0.0f;
                    }
                } else {
                    i10 = 1;
                    f2 = 0.0f;
                }
                RectF rectF5 = this.j;
                rectF5.set(f2, f2, canvas.getWidth(), canvas.getHeight());
                Matrix matrix3 = this.f8426c;
                canvas.getMatrix(matrix3);
                if (!matrix3.isIdentity()) {
                    matrix3.invert(matrix3);
                    matrix3.mapRect(rectF5);
                }
                if (!rectF2.intersect(rectF5)) {
                    rectF2.set(f2, f2, f2, f2);
                }
                pa.d.e();
                if (rectF2.width() >= 1.0f && rectF2.height() >= 1.0f) {
                    f1.a aVar2 = this.d;
                    aVar2.setAlpha(255);
                    na.b bVar = u7.f.f9683a;
                    canvas.saveLayer(rectF2, aVar2);
                    pa.d.e();
                    pa.d.e();
                    j(canvas);
                    k(canvas, matrix2, iIntValue);
                    pa.d.e();
                    if (n()) {
                        f1.a aVar3 = this.f8427e;
                        canvas.saveLayer(rectF2, aVar3);
                        pa.d.e();
                        pa.d.e();
                        int i15 = 0;
                        while (i15 < kVar.f6141c.size()) {
                            List list = kVar.f6141c;
                            p7.f fVar2 = (p7.f) list.get(i15);
                            ArrayList arrayList = kVar.f6139a;
                            l7.c cVar2 = (l7.c) arrayList.get(i15);
                            l7.c cVar3 = (l7.c) kVar.f6140b.get(i15);
                            int iC2 = n.f.c(fVar2.f8242a);
                            int i16 = i15;
                            f1.a aVar4 = this.f8428f;
                            boolean z10 = fVar2.d;
                            if (iC2 != 0) {
                                if (iC2 == i10) {
                                    if (i16 == 0) {
                                        aVar2.setColor(-16777216);
                                        aVar2.setAlpha(255);
                                        canvas.drawRect(rectF2, aVar2);
                                    }
                                    if (z10) {
                                        canvas.saveLayer(rectF2, aVar4);
                                        pa.d.e();
                                        canvas.drawRect(rectF2, aVar2);
                                        aVar4.setAlpha((int) (((Integer) cVar3.f()).intValue() * 2.55f));
                                        path.set((Path) cVar2.f());
                                        path.transform(matrix2);
                                        canvas.drawPath(path, aVar4);
                                        canvas.restore();
                                    } else {
                                        path.set((Path) cVar2.f());
                                        path.transform(matrix2);
                                        canvas.drawPath(path, aVar4);
                                    }
                                } else if (iC2 != 2) {
                                    if (iC2 == 3 && !arrayList.isEmpty()) {
                                        int i17 = 0;
                                        while (true) {
                                            if (i17 >= list.size()) {
                                                aVar2.setAlpha(255);
                                                canvas.drawRect(rectF2, aVar2);
                                                break;
                                            } else if (((p7.f) list.get(i17)).f8242a != 4) {
                                                break;
                                            } else {
                                                i17++;
                                            }
                                        }
                                    }
                                } else if (z10) {
                                    canvas.saveLayer(rectF2, aVar3);
                                    pa.d.e();
                                    canvas.drawRect(rectF2, aVar2);
                                    aVar4.setAlpha((int) (((Integer) cVar3.f()).intValue() * 2.55f));
                                    path.set((Path) cVar2.f());
                                    path.transform(matrix2);
                                    canvas.drawPath(path, aVar4);
                                    canvas.restore();
                                } else {
                                    canvas.saveLayer(rectF2, aVar3);
                                    pa.d.e();
                                    path.set((Path) cVar2.f());
                                    path.transform(matrix2);
                                    aVar2.setAlpha((int) (((Integer) cVar3.f()).intValue() * 2.55f));
                                    canvas.drawPath(path, aVar2);
                                    canvas.restore();
                                }
                            } else if (z10) {
                                canvas.saveLayer(rectF2, aVar2);
                                pa.d.e();
                                canvas.drawRect(rectF2, aVar2);
                                path.set((Path) cVar2.f());
                                path.transform(matrix2);
                                aVar2.setAlpha((int) (((Integer) cVar3.f()).intValue() * 2.55f));
                                canvas.drawPath(path, aVar4);
                                canvas.restore();
                            } else {
                                path.set((Path) cVar2.f());
                                path.transform(matrix2);
                                aVar2.setAlpha((int) (((Integer) cVar3.f()).intValue() * 2.55f));
                                canvas.drawPath(path, aVar2);
                            }
                            i10 = 1;
                            i15 = i16 + 1;
                        }
                        canvas.restore();
                        pa.d.e();
                    }
                    if (this.f8440s != null) {
                        canvas.saveLayer(rectF2, this.f8429g);
                        pa.d.e();
                        pa.d.e();
                        j(canvas);
                        this.f8440s.e(canvas, matrix, iIntValue);
                        canvas.restore();
                        pa.d.e();
                        pa.d.e();
                    }
                    canvas.restore();
                    pa.d.e();
                }
                if (this.f8446y && (aVar = this.f8447z) != null) {
                    aVar.setStyle(Paint.Style.STROKE);
                    this.f8447z.setColor(-251901);
                    this.f8447z.setStrokeWidth(4.0f);
                    canvas.drawRect(rectF2, this.f8447z);
                    this.f8447z.setStyle(Paint.Style.FILL);
                    this.f8447z.setColor(1357638635);
                    canvas.drawRect(rectF2, this.f8447z);
                }
                pa.d.e();
                o();
                return;
            }
        }
        pa.d.e();
    }

    @Override // n7.g
    public final void g(n7.f fVar, int i7, ArrayList arrayList, n7.f fVar2) {
        b bVar = this.f8440s;
        e eVar = this.f8437p;
        if (bVar != null) {
            String str = bVar.f8437p.f8450c;
            n7.f fVar3 = new n7.f(fVar2);
            fVar3.f7337a.add(str);
            if (fVar.a(i7, this.f8440s.f8437p.f8450c)) {
                b bVar2 = this.f8440s;
                n7.f fVar4 = new n7.f(fVar3);
                fVar4.f7338b = bVar2;
                arrayList.add(fVar4);
            }
            if (fVar.d(i7, eVar.f8450c)) {
                this.f8440s.q(fVar, fVar.b(i7, this.f8440s.f8437p.f8450c) + i7, arrayList, fVar3);
            }
        }
        if (fVar.c(i7, eVar.f8450c)) {
            String str2 = eVar.f8450c;
            if (!"__container".equals(str2)) {
                n7.f fVar5 = new n7.f(fVar2);
                fVar5.f7337a.add(str2);
                if (fVar.a(i7, str2)) {
                    n7.f fVar6 = new n7.f(fVar5);
                    fVar6.f7338b = this;
                    arrayList.add(fVar6);
                }
                fVar2 = fVar5;
            }
            if (fVar.d(i7, str2)) {
                q(fVar, fVar.b(i7, str2) + i7, arrayList, fVar2);
            }
        }
    }

    @Override // n7.g
    public void h(ColorFilter colorFilter, q8.b bVar) {
        this.f8444w.c(colorFilter, bVar);
    }

    public final void i() {
        if (this.f8442u != null) {
            return;
        }
        if (this.f8441t == null) {
            this.f8442u = Collections.EMPTY_LIST;
            return;
        }
        this.f8442u = new ArrayList();
        for (b bVar = this.f8441t; bVar != null; bVar = bVar.f8441t) {
            this.f8442u.add(bVar);
        }
    }

    public final void j(Canvas canvas) {
        RectF rectF = this.f8431i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f8430h);
        pa.d.e();
    }

    public abstract void k(Canvas canvas, Matrix matrix, int i7);

    public r7.c l() {
        return this.f8437p.f8468w;
    }

    public f0.c m() {
        return this.f8437p.f8469x;
    }

    public final boolean n() {
        k kVar = this.f8438q;
        return (kVar == null || kVar.f6139a.isEmpty()) ? false : true;
    }

    public final void o() {
        y yVar = this.f8436o.f5161a.f5132a;
        String str = this.f8437p.f8450c;
        if (yVar.f5237a) {
            HashMap map = yVar.f5239c;
            u7.d dVar = (u7.d) map.get(str);
            if (dVar == null) {
                dVar = new u7.d();
                map.put(str, dVar);
            }
            int i7 = dVar.f9681a + 1;
            dVar.f9681a = i7;
            if (i7 == Integer.MAX_VALUE) {
                dVar.f9681a = i7 / 2;
            }
            if (str.equals("__container")) {
                l.g gVar = (l.g) yVar.f5238b.iterator();
                if (gVar.hasNext()) {
                    gVar.next().getClass();
                    throw new ClassCastException();
                }
            }
        }
    }

    public final void p(l7.c cVar) {
        this.f8443v.remove(cVar);
    }

    public void q(n7.f fVar, int i7, ArrayList arrayList, n7.f fVar2) {
    }

    public void r(boolean z10) {
        if (z10 && this.f8447z == null) {
            this.f8447z = new f1.a(1);
        }
        this.f8446y = z10;
    }

    public void s(float f2) {
        o oVar = this.f8444w;
        l7.c cVar = oVar.j;
        if (cVar != null) {
            cVar.j(f2);
        }
        l7.c cVar2 = oVar.f7048m;
        if (cVar2 != null) {
            cVar2.j(f2);
        }
        l7.c cVar3 = oVar.f7049n;
        if (cVar3 != null) {
            cVar3.j(f2);
        }
        l7.c cVar4 = oVar.f7042f;
        if (cVar4 != null) {
            cVar4.j(f2);
        }
        l7.c cVar5 = oVar.f7043g;
        if (cVar5 != null) {
            cVar5.j(f2);
        }
        l7.c cVar6 = oVar.f7044h;
        if (cVar6 != null) {
            cVar6.j(f2);
        }
        l7.c cVar7 = oVar.f7045i;
        if (cVar7 != null) {
            cVar7.j(f2);
        }
        l7.g gVar = oVar.f7046k;
        if (gVar != null) {
            gVar.j(f2);
        }
        l7.g gVar2 = oVar.f7047l;
        if (gVar2 != null) {
            gVar2.j(f2);
        }
        k kVar = this.f8438q;
        int i7 = 0;
        if (kVar != null) {
            int i10 = 0;
            while (true) {
                ArrayList arrayList = kVar.f6139a;
                if (i10 >= arrayList.size()) {
                    break;
                }
                ((l7.c) arrayList.get(i10)).j(f2);
                i10++;
            }
        }
        l7.g gVar3 = this.f8439r;
        if (gVar3 != null) {
            gVar3.j(f2);
        }
        b bVar = this.f8440s;
        if (bVar != null) {
            bVar.s(f2);
        }
        while (true) {
            ArrayList arrayList2 = this.f8443v;
            if (i7 >= arrayList2.size()) {
                return;
            }
            ((l7.c) arrayList2.get(i7)).j(f2);
            i7++;
        }
    }
}
