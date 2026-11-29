package z2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f10925a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f10926b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.bumptech.glide.e f10927c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Class f10930g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a.a f10931h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public x2.i f10932i;
    public s3.c j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Class f10933k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f10934l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f10935m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public x2.f f10936n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.bumptech.glide.f f10937o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public l f10938p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f10939q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f10940r;

    public final ArrayList a() {
        boolean z10 = this.f10935m;
        ArrayList arrayList = this.f10926b;
        if (!z10) {
            this.f10935m = true;
            arrayList.clear();
            ArrayList arrayListB = b();
            int size = arrayListB.size();
            for (int i7 = 0; i7 < size; i7++) {
                d3.r rVar = (d3.r) arrayListB.get(i7);
                if (!arrayList.contains(rVar.f5396a)) {
                    arrayList.add(rVar.f5396a);
                }
                int i10 = 0;
                while (true) {
                    List list = rVar.f5397b;
                    if (i10 < list.size()) {
                        if (!arrayList.contains(list.get(i10))) {
                            arrayList.add(list.get(i10));
                        }
                        i10++;
                    }
                }
            }
        }
        return arrayList;
    }

    public final ArrayList b() {
        boolean z10 = this.f10934l;
        ArrayList arrayList = this.f10925a;
        if (!z10) {
            this.f10934l = true;
            arrayList.clear();
            List listF = this.f10927c.a().f(this.d);
            int size = listF.size();
            for (int i7 = 0; i7 < size; i7++) {
                d3.r rVarB = ((d3.s) listF.get(i7)).b(this.d, this.f10928e, this.f10929f, this.f10932i);
                if (rVarB != null) {
                    arrayList.add(rVarB);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final x c(Class cls) {
        x xVar;
        Class cls2;
        Class cls3;
        Class cls4;
        x xVar2;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i7;
        l3.a aVar;
        Class cls5 = cls;
        com.bumptech.glide.h hVarA = this.f10927c.a();
        Class cls6 = this.f10930g;
        Class cls7 = this.f10933k;
        n3.b bVar = hVarA.f2923i;
        s3.m mVar = (s3.m) bVar.f7229b.getAndSet(null);
        if (mVar == null) {
            mVar = new s3.m();
        }
        mVar.f8875a = cls5;
        mVar.f8876b = cls6;
        mVar.f8877c = cls7;
        synchronized (bVar.f7228a) {
            xVar = (x) bVar.f7228a.getOrDefault(mVar, null);
        }
        bVar.f7229b.set(mVar);
        hVarA.f2923i.getClass();
        if (n3.b.f7227c.equals(xVar)) {
            return null;
        }
        if (xVar != null) {
            return xVar;
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayListJ = hVarA.f2918c.j(cls5, cls6);
        int size = arrayListJ.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            Class<?> cls8 = (Class) arrayListJ.get(i10);
            ArrayList arrayListB = hVarA.f2920f.b(cls8, cls7);
            int size2 = arrayListB.size();
            int i12 = 0;
            while (i12 < size2) {
                int i13 = i12 + 1;
                Class cls9 = (Class) arrayListB.get(i12);
                q8.b bVar2 = hVarA.f2918c;
                synchronized (bVar2) {
                    arrayList = new ArrayList();
                    ArrayList arrayList4 = (ArrayList) bVar2.f8473b;
                    int size3 = arrayList4.size();
                    arrayList2 = arrayListB;
                    int i14 = 0;
                    while (i14 < size3) {
                        Object obj = arrayList4.get(i14);
                        int i15 = i14 + 1;
                        String str = (String) obj;
                        int i16 = size2;
                        List list = (List) ((HashMap) bVar2.f8474c).get(str);
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                n3.c cVar = (n3.c) it.next();
                                Iterator it2 = it;
                                if (cVar.f7230a.isAssignableFrom(cls5) && cls8.isAssignableFrom(cVar.f7231b)) {
                                    arrayList.add(cVar.f7232c);
                                }
                                it = it2;
                            }
                        }
                        size2 = i16;
                        i14 = i15;
                    }
                    i7 = size2;
                }
                l3.c cVar2 = hVarA.f2920f;
                synchronized (cVar2) {
                    if (cls9.isAssignableFrom(cls8)) {
                        aVar = l3.d.f6950b;
                    } else {
                        ArrayList arrayList5 = cVar2.f6949a;
                        int size4 = arrayList5.size();
                        int i17 = 0;
                        while (true) {
                            if (i17 >= size4) {
                                throw new IllegalArgumentException("No transcoder registered to transcode from " + cls8 + " to " + cls9);
                            }
                            Object obj2 = arrayList5.get(i17);
                            i17++;
                            l3.b bVar3 = (l3.b) obj2;
                            ArrayList arrayList6 = arrayList5;
                            if (bVar3.f6946a.isAssignableFrom(cls8) && cls9.isAssignableFrom(bVar3.f6947b)) {
                                aVar = bVar3.f6948c;
                                break;
                            }
                            cls5 = cls;
                            arrayList5 = arrayList6;
                        }
                    }
                }
                arrayList3.add(new k(cls5, cls8, cls9, arrayList, aVar, hVarA.j));
                cls5 = cls;
                i12 = i13;
                arrayListB = arrayList2;
                size2 = i7;
            }
            cls5 = cls;
            i10 = i11;
        }
        if (arrayList3.isEmpty()) {
            cls2 = cls;
            cls3 = cls6;
            cls4 = cls7;
            xVar2 = null;
        } else {
            cls2 = cls;
            cls3 = cls6;
            cls4 = cls7;
            xVar2 = new x(cls2, cls3, cls4, arrayList3, hVarA.j);
        }
        n3.b bVar4 = hVarA.f2923i;
        synchronized (bVar4.f7228a) {
            bVar4.f7228a.put(new s3.m(cls2, cls3, cls4), xVar2 != null ? xVar2 : n3.b.f7227c);
        }
        return xVar2;
    }

    public final x2.b d(Object obj) {
        x2.b bVar;
        g1.c cVar = this.f10927c.a().f2917b;
        Class<?> cls = obj.getClass();
        synchronized (cVar) {
            ArrayList arrayList = cVar.f5873a;
            int size = arrayList.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size) {
                    bVar = null;
                    break;
                }
                Object obj2 = arrayList.get(i7);
                i7++;
                n3.a aVar = (n3.a) obj2;
                if (aVar.f7225a.isAssignableFrom(cls)) {
                    bVar = aVar.f7226b;
                    break;
                }
            }
        }
        if (bVar != null) {
            return bVar;
        }
        throw new com.bumptech.glide.g("Failed to find source encoder for data class: " + obj.getClass());
    }

    public final x2.m e(Class cls) {
        x2.m mVar = (x2.m) this.j.getOrDefault(cls, null);
        if (mVar == null) {
            for (Map.Entry entry : (l.h) this.j.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    mVar = (x2.m) entry.getValue();
                    break;
                }
            }
        }
        if (mVar != null) {
            return mVar;
        }
        if (!this.j.isEmpty() || !this.f10939q) {
            return f3.c.f5666b;
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }
}
