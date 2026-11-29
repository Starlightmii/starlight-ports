package a3;

import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q8.b f32a = new q8.b(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f33b = new f(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f34c = new HashMap();
    public final HashMap d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f35e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36f;

    public g(int i7) {
        this.f35e = i7;
    }

    public final void a(int i7, Class cls) {
        NavigableMap navigableMapF = f(cls);
        Integer num = (Integer) navigableMapF.get(Integer.valueOf(i7));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapF.remove(Integer.valueOf(i7));
                return;
            } else {
                navigableMapF.put(Integer.valueOf(i7), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i7 + ", this: " + this);
    }

    public final void b(int i7) {
        while (this.f36f > i7) {
            Object objT = this.f32a.t();
            s3.g.b(objT);
            c cVarD = d(objT.getClass());
            this.f36f -= cVarD.b() * cVarD.a(objT);
            a(cVarD.a(objT), objT.getClass());
            if (Log.isLoggable(cVarD.c(), 2)) {
                Log.v(cVarD.c(), "evicted: " + cVarD.a(objT));
            }
        }
    }

    public final synchronized Object c(int i7, Class cls) {
        e eVar;
        int i10;
        try {
            Integer num = (Integer) f(cls).ceilingKey(Integer.valueOf(i7));
            if (num == null || ((i10 = this.f36f) != 0 && this.f35e / i10 < 2 && num.intValue() > i7 * 8)) {
                f fVar = this.f33b;
                i iVarE = (i) ((ArrayDeque) fVar.f23a).poll();
                if (iVarE == null) {
                    iVarE = fVar.e();
                }
                eVar = (e) iVarE;
                eVar.f29b = i7;
                eVar.f30c = cls;
            } else {
                f fVar2 = this.f33b;
                int iIntValue = num.intValue();
                i iVarE2 = (i) ((ArrayDeque) fVar2.f23a).poll();
                if (iVarE2 == null) {
                    iVarE2 = fVar2.e();
                }
                eVar = (e) iVarE2;
                eVar.f29b = iIntValue;
                eVar.f30c = cls;
            }
        } catch (Throwable th) {
            throw th;
        }
        return e(eVar, cls);
    }

    public final c d(Class cls) {
        c cVar;
        HashMap map = this.d;
        c cVar2 = (c) map.get(cls);
        if (cVar2 != null) {
            return cVar2;
        }
        if (cls.equals(int[].class)) {
            cVar = new c(1);
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: ".concat(cls.getSimpleName()));
            }
            cVar = new c(0);
        }
        map.put(cls, cVar);
        return cVar;
    }

    public final Object e(e eVar, Class cls) {
        c cVarD = d(cls);
        Object objE = this.f32a.e(eVar);
        if (objE != null) {
            this.f36f -= cVarD.b() * cVarD.a(objE);
            a(cVarD.a(objE), cls);
        }
        if (objE != null) {
            return objE;
        }
        if (Log.isLoggable(cVarD.c(), 2)) {
            Log.v(cVarD.c(), "Allocated " + eVar.f29b + " bytes");
        }
        int i7 = eVar.f29b;
        switch (cVarD.f24a) {
            case 0:
                return new byte[i7];
            default:
                return new int[i7];
        }
    }

    public final NavigableMap f(Class cls) {
        HashMap map = this.f34c;
        NavigableMap navigableMap = (NavigableMap) map.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(cls, treeMap);
        return treeMap;
    }

    public final synchronized void g(Object obj) {
        Class<?> cls = obj.getClass();
        c cVarD = d(cls);
        int iA = cVarD.a(obj);
        int iB = cVarD.b() * iA;
        if (iB <= this.f35e / 2) {
            f fVar = this.f33b;
            i iVarE = (i) ((ArrayDeque) fVar.f23a).poll();
            if (iVarE == null) {
                iVarE = fVar.e();
            }
            e eVar = (e) iVarE;
            eVar.f29b = iA;
            eVar.f30c = cls;
            this.f32a.s(eVar, obj);
            NavigableMap navigableMapF = f(cls);
            Integer num = (Integer) navigableMapF.get(Integer.valueOf(eVar.f29b));
            Integer numValueOf = Integer.valueOf(eVar.f29b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapF.put(numValueOf, Integer.valueOf(iIntValue));
            this.f36f += iB;
            b(this.f35e);
        }
    }
}
