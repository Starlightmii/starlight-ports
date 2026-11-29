package z2;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements f, com.bumptech.glide.load.data.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f10894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f10895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10896c;
    public int d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public x2.f f10897e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f10898f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10899g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile d3.r f10900h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public File f10901i;
    public b0 j;

    public a0(g gVar, j jVar) {
        this.f10895b = gVar;
        this.f10894a = jVar;
    }

    @Override // z2.f
    public final boolean b() {
        List list;
        boolean z10;
        List list2;
        boolean z11;
        ArrayList arrayListC;
        ArrayList arrayListA = this.f10895b.a();
        if (arrayListA.isEmpty()) {
            return false;
        }
        g gVar = this.f10895b;
        com.bumptech.glide.h hVarA = gVar.f10927c.a();
        Class<?> cls = gVar.d.getClass();
        Class cls2 = gVar.f10930g;
        Class cls3 = gVar.f10933k;
        x1.i iVar = hVarA.f2922h;
        s3.m mVar = (s3.m) ((AtomicReference) iVar.f10276b).getAndSet(null);
        if (mVar == null) {
            mVar = new s3.m(cls, cls2, cls3);
        } else {
            mVar.f8875a = cls;
            mVar.f8876b = cls2;
            mVar.f8877c = cls3;
        }
        synchronized (((l.b) iVar.f10277c)) {
            list = (List) ((l.b) iVar.f10277c).getOrDefault(mVar, null);
        }
        ((AtomicReference) iVar.f10276b).set(mVar);
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            d3.v vVar = hVarA.f2916a;
            synchronized (vVar) {
                arrayListC = vVar.f5400a.c(cls);
            }
            int size = arrayListC.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayListC.get(i7);
                i7++;
                ArrayList arrayListJ = hVarA.f2918c.j((Class) obj, cls2);
                int size2 = arrayListJ.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj2 = arrayListJ.get(i10);
                    i10++;
                    Class cls4 = (Class) obj2;
                    if (!hVarA.f2920f.b(cls4, cls3).isEmpty() && !arrayList.contains(cls4)) {
                        arrayList.add(cls4);
                    }
                }
            }
            z10 = false;
            x1.i iVar2 = hVarA.f2922h;
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            synchronized (((l.b) iVar2.f10277c)) {
                ((l.b) iVar2.f10277c).put(new s3.m(cls, cls2, cls3), listUnmodifiableList);
            }
            list2 = arrayList;
        } else {
            z10 = false;
            list2 = list;
        }
        if (list2.isEmpty()) {
            if (File.class.equals(this.f10895b.f10933k)) {
                return z10;
            }
            throw new IllegalStateException("Failed to find any load path from " + this.f10895b.d.getClass() + " to " + this.f10895b.f10933k);
        }
        while (true) {
            List list3 = this.f10898f;
            if (list3 != null && this.f10899g < list3.size()) {
                this.f10900h = null;
                boolean z12 = z10;
                while (!z12 && this.f10899g < this.f10898f.size()) {
                    List list4 = this.f10898f;
                    int i11 = this.f10899g;
                    this.f10899g = i11 + 1;
                    d3.s sVar = (d3.s) list4.get(i11);
                    File file = this.f10901i;
                    g gVar2 = this.f10895b;
                    this.f10900h = sVar.b(file, gVar2.f10928e, gVar2.f10929f, gVar2.f10932i);
                    if (this.f10900h != null && this.f10895b.c(this.f10900h.f5398c.a()) != null) {
                        this.f10900h.f5398c.f(this.f10895b.f10937o, this);
                        z12 = true;
                    }
                }
                return z12;
            }
            int i12 = this.d + 1;
            this.d = i12;
            if (i12 >= list2.size()) {
                int i13 = this.f10896c + 1;
                this.f10896c = i13;
                if (i13 >= arrayListA.size()) {
                    return z10;
                }
                this.d = z10 ? 1 : 0;
            }
            x2.f fVar = (x2.f) arrayListA.get(this.f10896c);
            Class cls5 = (Class) list2.get(this.d);
            x2.m mVarE = this.f10895b.e(cls5);
            g gVar3 = this.f10895b;
            this.j = new b0(gVar3.f10927c.f2904a, fVar, gVar3.f10936n, gVar3.f10928e, gVar3.f10929f, mVarE, cls5, gVar3.f10932i);
            File fileJ = gVar3.f10931h.a().j(this.j);
            this.f10901i = fileJ;
            if (fileJ != null) {
                this.f10897e = fVar;
                this.f10898f = this.f10895b.f10927c.a().f(fileJ);
                z11 = false;
                this.f10899g = 0;
            } else {
                z11 = false;
            }
            z10 = z11;
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void c(Exception exc) {
        this.f10894a.c(this.j, exc, this.f10900h.f5398c, 4);
    }

    @Override // z2.f
    public final void cancel() {
        d3.r rVar = this.f10900h;
        if (rVar != null) {
            rVar.f5398c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void d(Object obj) {
        this.f10894a.a(this.f10897e, obj, this.f10900h.f5398c, 4, this.j);
    }
}
