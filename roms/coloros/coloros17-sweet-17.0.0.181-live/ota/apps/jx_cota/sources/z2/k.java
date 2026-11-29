package z2;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import r8.m0;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f10968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f10969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l3.a f10970c;
    public final t8.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f10971e;

    public k(Class cls, Class cls2, Class cls3, List list, l3.a aVar, t8.a aVar2) {
        this.f10968a = cls;
        this.f10969b = list;
        this.f10970c = aVar;
        this.d = aVar2;
        this.f10971e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final z a(int i7, int i10, com.bumptech.glide.load.data.g gVar, m0 m0Var, x2.i iVar) {
        z zVarA;
        x2.m mVar;
        int i11;
        boolean z10;
        boolean z11;
        Object dVar;
        String str;
        t8.a aVar = this.d;
        List list = (List) aVar.c();
        try {
            z zVarB = b(gVar, i7, i10, iVar, list);
            aVar.E(list);
            j jVar = (j) m0Var.f8581b;
            jVar.getClass();
            Class<?> cls = zVarB.get().getClass();
            int i12 = m0Var.f8580a;
            g gVar2 = jVar.f10944a;
            x2.l lVarA = null;
            if (i12 != 4) {
                x2.m mVarE = gVar2.e(cls);
                mVar = mVarE;
                zVarA = mVarE.a(jVar.f10950h, zVarB, jVar.f10953l, jVar.f10954m);
            } else {
                zVarA = zVarB;
                mVar = null;
            }
            if (!zVarB.equals(zVarA)) {
                zVarB.d();
            }
            if (gVar2.f10927c.a().d.a(zVarA.c()) != null) {
                com.bumptech.glide.h hVarA = gVar2.f10927c.a();
                hVarA.getClass();
                lVarA = hVarA.d.a(zVarA.c());
                if (lVarA == null) {
                    throw new com.bumptech.glide.g(zVarA.c());
                }
                i11 = lVarA.i(jVar.f10956o);
            } else {
                i11 = 3;
            }
            x2.l lVar = lVarA;
            x2.f fVar = jVar.f10962u;
            ArrayList arrayListB = gVar2.b();
            int size = arrayListB.size();
            int i13 = 0;
            while (true) {
                if (i13 >= size) {
                    z10 = false;
                    break;
                }
                if (((d3.r) arrayListB.get(i13)).f5396a.equals(fVar)) {
                    z10 = true;
                    break;
                }
                i13++;
            }
            switch (jVar.f10955n.f10974a) {
                default:
                    z11 = true;
                    if (((z10 || i12 != 3) && i12 != 1) || i11 != 2) {
                    }
                case 0:
                case 1:
                    z11 = false;
                    break;
            }
            if (z11) {
                if (lVar == null) {
                    throw new com.bumptech.glide.g(zVarA.get().getClass());
                }
                int iC = n.f.c(i11);
                if (iC == 0) {
                    dVar = new d(jVar.f10962u, jVar.f10951i);
                } else {
                    if (iC != 1) {
                        if (i11 == 1) {
                            str = "SOURCE";
                        } else if (i11 != 2) {
                            str = i11 != 3 ? "null" : "NONE";
                        } else {
                            str = "TRANSFORMED";
                        }
                        throw new IllegalArgumentException("Unknown strategy: ".concat(str));
                    }
                    dVar = new b0(gVar2.f10927c.f2904a, jVar.f10962u, jVar.f10951i, jVar.f10953l, jVar.f10954m, mVar, cls, jVar.f10956o);
                }
                y yVar = (y) y.f11038e.c();
                yVar.d = false;
                yVar.f11041c = true;
                yVar.f11040b = zVarA;
                t8.a aVar2 = jVar.f10948f;
                aVar2.f9424b = dVar;
                aVar2.f9425c = lVar;
                aVar2.d = yVar;
                zVarA = yVar;
            }
            return this.f10970c.a(zVarA, iVar);
        } catch (Throwable th) {
            aVar.E(list);
            throw th;
        }
    }

    public final z b(com.bumptech.glide.load.data.g gVar, int i7, int i10, x2.i iVar, List list) throws v {
        List list2 = this.f10969b;
        int size = list2.size();
        z zVarA = null;
        for (int i11 = 0; i11 < size; i11++) {
            x2.k kVar = (x2.k) list2.get(i11);
            try {
                if (kVar.b(gVar.a(), iVar)) {
                    zVarA = kVar.a(gVar.a(), i7, i10, iVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e10) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + kVar, e10);
                }
                list.add(e10);
            }
            if (zVarA != null) {
                break;
            }
        }
        if (zVarA != null) {
            return zVarA;
        }
        throw new v(this.f10971e, new ArrayList(list));
    }

    public final String toString() {
        return "DecodePath{ dataClass=" + this.f10968a + ", decoders=" + this.f10969b + ", transcoder=" + this.f10970c + '}';
    }
}
