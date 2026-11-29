package androidx.constraintlayout.solver.widgets.analyzer;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class f implements d {
    public final p d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1160g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f1156a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1157b = false;
    public boolean c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public DependencyNode$Type f1158e = DependencyNode$Type.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1161h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f1162i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1163j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f1164k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f1165l = new ArrayList();

    public f(p pVar) {
        this.d = pVar;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.d
    public final void a(d dVar) {
        ArrayList<f> arrayList = this.f1165l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((f) it.next()).f1163j) {
                return;
            }
        }
        this.c = true;
        p pVar = this.f1156a;
        if (pVar != null) {
            pVar.a(this);
        }
        if (this.f1157b) {
            this.d.a(this);
            return;
        }
        f fVar = null;
        int i9 = 0;
        for (f fVar2 : arrayList) {
            if (!(fVar2 instanceof g)) {
                i9++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i9 == 1 && fVar.f1163j) {
            g gVar = this.f1162i;
            if (gVar != null) {
                if (!gVar.f1163j) {
                    return;
                } else {
                    this.f1159f = this.f1161h * gVar.f1160g;
                }
            }
            d(fVar.f1160g + this.f1159f);
        }
        p pVar2 = this.f1156a;
        if (pVar2 != null) {
            pVar2.a(this);
        }
    }

    public final void b(p pVar) {
        this.f1164k.add(pVar);
        if (this.f1163j) {
            pVar.a(pVar);
        }
    }

    public final void c() {
        this.f1165l.clear();
        this.f1164k.clear();
        this.f1163j = false;
        this.f1160g = 0;
        this.c = false;
        this.f1157b = false;
    }

    public void d(int i9) {
        if (this.f1163j) {
            return;
        }
        this.f1163j = true;
        this.f1160g = i9;
        for (d dVar : this.f1164k) {
            dVar.a(dVar);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.d.f1176b.Y);
        sb2.append(":");
        sb2.append(this.f1158e);
        sb2.append("(");
        sb2.append(this.f1163j ? Integer.valueOf(this.f1160g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f1165l.size());
        sb2.append(":d=");
        sb2.append(this.f1164k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
