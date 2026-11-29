package com.bumptech.glide;

import d3.s;
import d3.t;
import d3.u;
import d3.v;
import d3.x;
import d3.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f2916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g1.c f2917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q8.b f2918c;
    public final l3.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.bumptech.glide.load.data.i f2919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l3.c f2920f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r7.b f2921g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final x1.i f2922h = new x1.i(9);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n3.b f2923i = new n3.b();
    public final t8.a j;

    public h() {
        t8.a aVar = new t8.a(new h0.d(20), new r2.b(27), new w6.e(27));
        this.j = aVar;
        this.f2916a = new v(aVar);
        this.f2917b = new g1.c(1);
        this.f2918c = new q8.b(10);
        this.d = new l3.c(1);
        this.f2919e = new com.bumptech.glide.load.data.i();
        this.f2920f = new l3.c(0);
        this.f2921g = new r7.b(8);
        List listAsList = Arrays.asList("Animation", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(listAsList.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        q8.b bVar = this.f2918c;
        synchronized (bVar) {
            try {
                ArrayList arrayList2 = new ArrayList((ArrayList) bVar.f8473b);
                ((ArrayList) bVar.f8473b).clear();
                int size = arrayList.size();
                int i7 = 0;
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((ArrayList) bVar.f8473b).add((String) obj);
                }
                int size2 = arrayList2.size();
                while (i7 < size2) {
                    Object obj2 = arrayList2.get(i7);
                    i7++;
                    String str = (String) obj2;
                    if (!arrayList.contains(str)) {
                        ((ArrayList) bVar.f8473b).add(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(Class cls, Class cls2, t tVar) {
        v vVar = this.f2916a;
        synchronized (vVar) {
            y yVar = vVar.f5400a;
            synchronized (yVar) {
                try {
                    x xVar = new x(cls, cls2, tVar);
                    ArrayList arrayList = yVar.f5413a;
                    arrayList.add(arrayList.size(), xVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
            ((HashMap) vVar.f5401b.f3684b).clear();
        }
    }

    public final void b(Class cls, x2.b bVar) {
        g1.c cVar = this.f2917b;
        synchronized (cVar) {
            cVar.f5873a.add(new n3.a(cls, bVar));
        }
    }

    public final void c(Class cls, x2.l lVar) {
        l3.c cVar = this.d;
        synchronized (cVar) {
            cVar.f6949a.add(new n3.d(cls, lVar));
        }
    }

    public final void d(String str, Class cls, Class cls2, x2.k kVar) {
        q8.b bVar = this.f2918c;
        synchronized (bVar) {
            bVar.i(str).add(new n3.c(cls, cls2, kVar));
        }
    }

    public final ArrayList e() {
        ArrayList arrayList;
        r7.b bVar = this.f2921g;
        synchronized (bVar) {
            arrayList = (ArrayList) bVar.f8510a;
        }
        if (arrayList.isEmpty()) {
            throw new g("Failed to find image header parser.");
        }
        return arrayList;
    }

    public final List f(Object obj) {
        List listUnmodifiableList;
        v vVar = this.f2916a;
        vVar.getClass();
        Class<?> cls = obj.getClass();
        synchronized (vVar) {
            u uVar = (u) ((HashMap) vVar.f5401b.f3684b).get(cls);
            listUnmodifiableList = uVar == null ? null : uVar.f5399a;
            if (listUnmodifiableList == null) {
                listUnmodifiableList = Collections.unmodifiableList(vVar.f5400a.b(cls));
                if (((u) ((HashMap) vVar.f5401b.f3684b).put(cls, new u(listUnmodifiableList))) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (listUnmodifiableList.isEmpty()) {
            throw new g("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }
        int size = listUnmodifiableList.size();
        List arrayList = Collections.EMPTY_LIST;
        boolean z10 = true;
        for (int i7 = 0; i7 < size; i7++) {
            s sVar = (s) listUnmodifiableList.get(i7);
            if (sVar.a(obj)) {
                if (z10) {
                    arrayList = new ArrayList(size - i7);
                    z10 = false;
                }
                arrayList.add(sVar);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        throw new g("Found ModelLoaders for model class: " + listUnmodifiableList + ", but none that handle this specific model instance: " + obj);
    }

    public final com.bumptech.glide.load.data.g g(Object obj) {
        com.bumptech.glide.load.data.g gVarB;
        com.bumptech.glide.load.data.i iVar = this.f2919e;
        synchronized (iVar) {
            try {
                s3.g.b(obj);
                com.bumptech.glide.load.data.f fVar = (com.bumptech.glide.load.data.f) ((HashMap) iVar.f2960b).get(obj.getClass());
                if (fVar == null) {
                    for (com.bumptech.glide.load.data.f fVar2 : ((HashMap) iVar.f2960b).values()) {
                        if (fVar2.a().isAssignableFrom(obj.getClass())) {
                            fVar = fVar2;
                            break;
                        }
                    }
                }
                if (fVar == null) {
                    fVar = com.bumptech.glide.load.data.i.f2958c;
                }
                gVarB = fVar.b(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVarB;
    }

    public final void h(com.bumptech.glide.load.data.f fVar) {
        com.bumptech.glide.load.data.i iVar = this.f2919e;
        synchronized (iVar) {
            ((HashMap) iVar.f2960b).put(fVar.a(), fVar);
        }
    }

    public final void i(Class cls, Class cls2, l3.a aVar) {
        l3.c cVar = this.f2920f;
        synchronized (cVar) {
            cVar.f6949a.add(new l3.b(cls, cls2, aVar));
        }
    }
}
