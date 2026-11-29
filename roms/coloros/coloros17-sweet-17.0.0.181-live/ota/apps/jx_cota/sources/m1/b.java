package m1;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import com.airbnb.lottie.e0;
import com.airbnb.lottie.x;
import h1.k;
import h1.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements g1.f, h1.a, j1.f {
    public float A;
    public BlurMaskFilter B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f7095a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix f7096b = new Matrix();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f7097c = new Matrix();
    public final f1.a d = new f1.a(1 == true ? 1 : 0, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f1.a f7098e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f1.a f7099f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f1.a f7100g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f1.a f7101h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f7102i;
    public final RectF j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RectF f7103k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RectF f7104l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final RectF f7105m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Matrix f7106n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final x f7107o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final e f7108p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final k f7109q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final h1.h f7110r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public b f7111s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public b f7112t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public List f7113u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ArrayList f7114v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final q f7115w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f7116x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f7117y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public f1.a f7118z;

    public b(x xVar, e eVar) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f7098e = new f1.a(0, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f7099f = new f1.a(0, mode2);
        f1.a aVar = new f1.a(1 == true ? 1 : 0, 0);
        this.f7100g = aVar;
        PorterDuff.Mode mode3 = PorterDuff.Mode.CLEAR;
        f1.a aVar2 = new f1.a(0);
        aVar2.setXfermode(new PorterDuffXfermode(mode3));
        this.f7101h = aVar2;
        this.f7102i = new RectF();
        this.j = new RectF();
        this.f7103k = new RectF();
        this.f7104l = new RectF();
        this.f7105m = new RectF();
        this.f7106n = new Matrix();
        this.f7114v = new ArrayList();
        this.f7116x = true;
        this.A = 0.0f;
        this.f7107o = xVar;
        this.f7108p = eVar;
        if (eVar.f7137u == 3) {
            aVar.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            aVar.setXfermode(new PorterDuffXfermode(mode));
        }
        k1.d dVar = eVar.f7126i;
        dVar.getClass();
        q qVar = new q(dVar);
        this.f7115w = qVar;
        qVar.b(this);
        List list = eVar.f7125h;
        if (list != null && !list.isEmpty()) {
            k kVar = new k(list, 0);
            this.f7109q = kVar;
            ArrayList arrayList = kVar.f6139a;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                ((h1.d) obj).a(this);
            }
            ArrayList arrayList2 = this.f7109q.f6140b;
            int size2 = arrayList2.size();
            int i10 = 0;
            while (i10 < size2) {
                Object obj2 = arrayList2.get(i10);
                i10++;
                h1.d dVar2 = (h1.d) obj2;
                d(dVar2);
                dVar2.a(this);
            }
        }
        e eVar2 = this.f7108p;
        if (eVar2.f7136t.isEmpty()) {
            if (true != this.f7116x) {
                this.f7116x = true;
                this.f7107o.invalidateSelf();
                return;
            }
            return;
        }
        h1.h hVar = new h1.h(eVar2.f7136t);
        this.f7110r = hVar;
        hVar.f6124b = true;
        hVar.a(new h1.a() { // from class: m1.a
            @Override // h1.a
            public final void b() {
                b bVar = this.f7094a;
                boolean z10 = bVar.f7110r.k() == 1.0f;
                if (z10 != bVar.f7116x) {
                    bVar.f7116x = z10;
                    bVar.f7107o.invalidateSelf();
                }
            }
        });
        boolean z10 = ((Float) this.f7110r.e()).floatValue() == 1.0f;
        if (z10 != this.f7116x) {
            this.f7116x = z10;
            this.f7107o.invalidateSelf();
        }
        d(this.f7110r);
    }

    @Override // g1.f
    public void a(RectF rectF, Matrix matrix, boolean z10) {
        this.f7102i.set(0.0f, 0.0f, 0.0f, 0.0f);
        i();
        Matrix matrix2 = this.f7106n;
        matrix2.set(matrix);
        if (z10) {
            List list = this.f7113u;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(((b) this.f7113u.get(size)).f7115w.e());
                }
            } else {
                b bVar = this.f7112t;
                if (bVar != null) {
                    matrix2.preConcat(bVar.f7115w.e());
                }
            }
        }
        matrix2.preConcat(this.f7115w.e());
    }

    @Override // h1.a
    public final void b() {
        this.f7107o.invalidateSelf();
    }

    @Override // g1.d
    public final void c(List list, List list2) {
    }

    public final void d(h1.d dVar) {
        if (dVar == null) {
            return;
        }
        this.f7114v.add(dVar);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0105  */
    /* JADX WARN: Code duplicated, block: B:56:0x0109  */
    @Override // g1.f
    public final void e(Canvas canvas, Matrix matrix, int i7) {
        int i10;
        float f2;
        RectF rectF;
        f1.a aVar;
        char c5;
        Integer num;
        int i11 = 1;
        if (this.f7116x) {
            e eVar = this.f7108p;
            if (eVar.f7138v) {
                return;
            }
            i();
            Matrix matrix2 = this.f7096b;
            matrix2.reset();
            matrix2.set(matrix);
            for (int size = this.f7113u.size() - 1; size >= 0; size--) {
                matrix2.preConcat(((b) this.f7113u.get(size)).f7115w.e());
            }
            q qVar = this.f7115w;
            h1.d dVar = qVar.j;
            int iIntValue = (int) ((((i7 / 255.0f) * ((dVar == null || (num = (Integer) dVar.e()) == null) ? 100 : num.intValue())) / 100.0f) * 255.0f);
            if (!(this.f7111s != null) && !m()) {
                matrix2.preConcat(qVar.e());
                j(canvas, matrix2, iIntValue);
                n();
                return;
            }
            RectF rectF2 = this.f7102i;
            a(rectF2, matrix2, false);
            int i12 = 3;
            if (this.f7111s != null && eVar.f7137u != 3) {
                RectF rectF3 = this.f7104l;
                rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
                this.f7111s.a(rectF3, matrix, true);
                if (!rectF2.intersect(rectF3)) {
                    rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                }
            }
            matrix2.preConcat(qVar.e());
            RectF rectF4 = this.f7103k;
            rectF4.set(0.0f, 0.0f, 0.0f, 0.0f);
            boolean zM = m();
            Path path = this.f7095a;
            k kVar = this.f7109q;
            int i13 = 2;
            if (zM) {
                int size2 = kVar.f6141c.size();
                int i14 = 0;
                while (true) {
                    if (i14 < size2) {
                        l1.f fVar = (l1.f) kVar.f6141c.get(i14);
                        Path path2 = (Path) ((h1.d) kVar.f6139a.get(i14)).e();
                        if (path2 != null) {
                            path.set(path2);
                            path.transform(matrix2);
                            int iC = n.f.c(fVar.f6900a);
                            if (iC != 0) {
                                if (iC != i11) {
                                    if (iC != i13) {
                                        if (iC == i12) {
                                        }
                                        rectF = this.f7105m;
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
                            rectF = this.f7105m;
                            path.computeBounds(rectF, false);
                            if (i14 == 0) {
                                rectF4.set(rectF);
                            } else {
                                rectF4.set(Math.min(rectF4.left, rectF.left), Math.min(rectF4.top, rectF.top), Math.max(rectF4.right, rectF.right), Math.max(rectF4.bottom, rectF.bottom));
                            }
                        }
                        i14++;
                        i11 = i11;
                        i13 = 2;
                        i12 = 3;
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
                f2 = 0.0f;
                i10 = 1;
            }
            RectF rectF5 = this.j;
            rectF5.set(f2, f2, canvas.getWidth(), canvas.getHeight());
            Matrix matrix3 = this.f7097c;
            canvas.getMatrix(matrix3);
            if (!matrix3.isIdentity()) {
                matrix3.invert(matrix3);
                matrix3.mapRect(rectF5);
            }
            if (!rectF2.intersect(rectF5)) {
                rectF2.set(f2, f2, f2, f2);
            }
            if (rectF2.width() >= 1.0f && rectF2.height() >= 1.0f) {
                f1.a aVar2 = this.d;
                aVar2.setAlpha(255);
                na.b bVar = q1.g.f8410a;
                canvas.saveLayer(rectF2, aVar2);
                canvas.drawRect(rectF2.left - 1.0f, rectF2.top - 1.0f, rectF2.right + 1.0f, rectF2.bottom + 1.0f, this.f7101h);
                j(canvas, matrix2, iIntValue);
                if (m()) {
                    f1.a aVar3 = this.f7098e;
                    canvas.saveLayer(rectF2, aVar3);
                    int i15 = 0;
                    while (i15 < kVar.f6141c.size()) {
                        List list = kVar.f6141c;
                        l1.f fVar2 = (l1.f) list.get(i15);
                        ArrayList arrayList = kVar.f6139a;
                        h1.d dVar2 = (h1.d) arrayList.get(i15);
                        h1.d dVar3 = (h1.d) kVar.f6140b.get(i15);
                        int iC2 = n.f.c(fVar2.f6900a);
                        int i16 = i15;
                        f1.a aVar4 = this.f7099f;
                        boolean z10 = fVar2.d;
                        if (iC2 == 0) {
                            c5 = 255;
                            if (z10) {
                                na.b bVar2 = q1.g.f8410a;
                                canvas.saveLayer(rectF2, aVar2);
                                canvas.drawRect(rectF2, aVar2);
                                path.set((Path) dVar2.e());
                                path.transform(matrix2);
                                aVar2.setAlpha((int) (((Integer) dVar3.e()).intValue() * 2.55f));
                                canvas.drawPath(path, aVar4);
                                canvas.restore();
                            } else {
                                path.set((Path) dVar2.e());
                                path.transform(matrix2);
                                aVar2.setAlpha((int) (((Integer) dVar3.e()).intValue() * 2.55f));
                                canvas.drawPath(path, aVar2);
                            }
                        } else if (iC2 != i10) {
                            if (iC2 != 2) {
                                if (iC2 == 3 && !arrayList.isEmpty()) {
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 >= list.size()) {
                                            aVar2.setAlpha(255);
                                            canvas.drawRect(rectF2, aVar2);
                                            break;
                                        } else if (((l1.f) list.get(i17)).f6900a != 4) {
                                            break;
                                        } else {
                                            i17++;
                                        }
                                    }
                                }
                            } else if (z10) {
                                na.b bVar3 = q1.g.f8410a;
                                canvas.saveLayer(rectF2, aVar3);
                                canvas.drawRect(rectF2, aVar2);
                                aVar4.setAlpha((int) (((Integer) dVar3.e()).intValue() * 2.55f));
                                path.set((Path) dVar2.e());
                                path.transform(matrix2);
                                canvas.drawPath(path, aVar4);
                                canvas.restore();
                            } else {
                                na.b bVar4 = q1.g.f8410a;
                                canvas.saveLayer(rectF2, aVar3);
                                path.set((Path) dVar2.e());
                                path.transform(matrix2);
                                aVar2.setAlpha((int) (((Integer) dVar3.e()).intValue() * 2.55f));
                                canvas.drawPath(path, aVar2);
                                canvas.restore();
                            }
                            c5 = 255;
                        } else {
                            if (i16 == 0) {
                                aVar2.setColor(-16777216);
                                c5 = 255;
                                aVar2.setAlpha(255);
                                canvas.drawRect(rectF2, aVar2);
                            } else {
                                c5 = 255;
                            }
                            if (z10) {
                                na.b bVar5 = q1.g.f8410a;
                                canvas.saveLayer(rectF2, aVar4);
                                canvas.drawRect(rectF2, aVar2);
                                aVar4.setAlpha((int) (((Integer) dVar3.e()).intValue() * 2.55f));
                                path.set((Path) dVar2.e());
                                path.transform(matrix2);
                                canvas.drawPath(path, aVar4);
                                canvas.restore();
                            } else {
                                path.set((Path) dVar2.e());
                                path.transform(matrix2);
                                canvas.drawPath(path, aVar4);
                            }
                        }
                        i10 = 1;
                        i15 = i16 + 1;
                    }
                    canvas.restore();
                }
                if (this.f7111s != null) {
                    canvas.saveLayer(rectF2, this.f7100g);
                    canvas.drawRect(rectF2.left - 1.0f, rectF2.top - 1.0f, rectF2.right + 1.0f, rectF2.bottom + 1.0f, this.f7101h);
                    this.f7111s.e(canvas, matrix, iIntValue);
                    canvas.restore();
                }
                canvas.restore();
            }
            if (this.f7117y && (aVar = this.f7118z) != null) {
                aVar.setStyle(Paint.Style.STROKE);
                this.f7118z.setColor(-251901);
                this.f7118z.setStrokeWidth(4.0f);
                canvas.drawRect(rectF2, this.f7118z);
                this.f7118z.setStyle(Paint.Style.FILL);
                this.f7118z.setColor(1357638635);
                canvas.drawRect(rectF2, this.f7118z);
            }
            n();
        }
    }

    @Override // j1.f
    public void g(ColorFilter colorFilter, q8.b bVar) {
        this.f7115w.c(colorFilter, bVar);
    }

    @Override // j1.f
    public final void h(j1.e eVar, int i7, ArrayList arrayList, j1.e eVar2) {
        b bVar = this.f7111s;
        e eVar3 = this.f7108p;
        if (bVar != null) {
            String str = bVar.f7108p.f7121c;
            j1.e eVar4 = new j1.e(eVar2);
            eVar4.f6433a.add(str);
            if (eVar.a(i7, this.f7111s.f7108p.f7121c)) {
                b bVar2 = this.f7111s;
                j1.e eVar5 = new j1.e(eVar4);
                eVar5.f6434b = bVar2;
                arrayList.add(eVar5);
            }
            if (eVar.d(i7, eVar3.f7121c)) {
                this.f7111s.p(eVar, eVar.b(i7, this.f7111s.f7108p.f7121c) + i7, arrayList, eVar4);
            }
        }
        if (eVar.c(i7, eVar3.f7121c)) {
            String str2 = eVar3.f7121c;
            if (!"__container".equals(str2)) {
                j1.e eVar6 = new j1.e(eVar2);
                eVar6.f6433a.add(str2);
                if (eVar.a(i7, str2)) {
                    j1.e eVar7 = new j1.e(eVar6);
                    eVar7.f6434b = this;
                    arrayList.add(eVar7);
                }
                eVar2 = eVar6;
            }
            if (eVar.d(i7, str2)) {
                p(eVar, eVar.b(i7, str2) + i7, arrayList, eVar2);
            }
        }
    }

    public final void i() {
        if (this.f7113u != null) {
            return;
        }
        if (this.f7112t == null) {
            this.f7113u = Collections.EMPTY_LIST;
            return;
        }
        this.f7113u = new ArrayList();
        for (b bVar = this.f7112t; bVar != null; bVar = bVar.f7112t) {
            this.f7113u.add(bVar);
        }
    }

    public abstract void j(Canvas canvas, Matrix matrix, int i7);

    public n1.d k() {
        return this.f7108p.f7139w;
    }

    public f0.c l() {
        return this.f7108p.f7140x;
    }

    public final boolean m() {
        k kVar = this.f7109q;
        return (kVar == null || kVar.f6139a.isEmpty()) ? false : true;
    }

    public final void n() {
        e0 e0Var = this.f7107o.f2861a.f2814a;
        String str = this.f7108p.f7121c;
        if (e0Var.f2797a) {
            HashMap map = e0Var.f2799c;
            q1.e eVar = (q1.e) map.get(str);
            if (eVar == null) {
                eVar = new q1.e();
                map.put(str, eVar);
            }
            int i7 = eVar.f8408a + 1;
            eVar.f8408a = i7;
            if (i7 == Integer.MAX_VALUE) {
                eVar.f8408a = i7 / 2;
            }
            if (str.equals("__container")) {
                l.g gVar = (l.g) e0Var.f2798b.iterator();
                if (gVar.hasNext()) {
                    gVar.next().getClass();
                    throw new ClassCastException();
                }
            }
        }
    }

    public final void o(h1.d dVar) {
        this.f7114v.remove(dVar);
    }

    public void p(j1.e eVar, int i7, ArrayList arrayList, j1.e eVar2) {
    }

    public void q(boolean z10) {
        if (z10 && this.f7118z == null) {
            this.f7118z = new f1.a(0);
        }
        this.f7117y = z10;
    }

    public void r(float f2) {
        q qVar = this.f7115w;
        h1.d dVar = qVar.j;
        if (dVar != null) {
            dVar.i(f2);
        }
        h1.d dVar2 = qVar.f6169m;
        if (dVar2 != null) {
            dVar2.i(f2);
        }
        h1.d dVar3 = qVar.f6170n;
        if (dVar3 != null) {
            dVar3.i(f2);
        }
        h1.d dVar4 = qVar.f6163f;
        if (dVar4 != null) {
            dVar4.i(f2);
        }
        h1.d dVar5 = qVar.f6164g;
        if (dVar5 != null) {
            dVar5.i(f2);
        }
        h1.d dVar6 = qVar.f6165h;
        if (dVar6 != null) {
            dVar6.i(f2);
        }
        h1.d dVar7 = qVar.f6166i;
        if (dVar7 != null) {
            dVar7.i(f2);
        }
        h1.h hVar = qVar.f6167k;
        if (hVar != null) {
            hVar.i(f2);
        }
        h1.h hVar2 = qVar.f6168l;
        if (hVar2 != null) {
            hVar2.i(f2);
        }
        k kVar = this.f7109q;
        if (kVar != null) {
            int i7 = 0;
            while (true) {
                ArrayList arrayList = kVar.f6139a;
                if (i7 >= arrayList.size()) {
                    break;
                }
                ((h1.d) arrayList.get(i7)).i(f2);
                i7++;
            }
        }
        h1.h hVar3 = this.f7110r;
        if (hVar3 != null) {
            hVar3.i(f2);
        }
        b bVar = this.f7111s;
        if (bVar != null) {
            bVar.r(f2);
        }
        ArrayList arrayList2 = this.f7114v;
        arrayList2.size();
        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
            ((h1.d) arrayList2.get(i10)).i(f2);
        }
        arrayList2.size();
    }
}
