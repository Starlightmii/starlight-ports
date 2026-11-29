package b2;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t8.a[] f2473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2474b;

    public h(int i7) {
        this.f2474b = i7 - 1;
        this.f2473a = new t8.a[i7];
    }

    public final Object a(Type type) {
        for (t8.a aVar = this.f2473a[System.identityHashCode(type) & this.f2474b]; aVar != null; aVar = (t8.a) aVar.d) {
            if (type == ((Type) aVar.f9424b)) {
                return aVar.f9425c;
            }
        }
        return null;
    }

    public final boolean b(Object obj, Type type) {
        int iIdentityHashCode = System.identityHashCode(type) & this.f2474b;
        t8.a[] aVarArr = this.f2473a;
        for (t8.a aVar = aVarArr[iIdentityHashCode]; aVar != null; aVar = (t8.a) aVar.d) {
            if (type == ((Type) aVar.f9424b)) {
                aVar.f9425c = obj;
                return true;
            }
        }
        aVarArr[iIdentityHashCode] = new t8.a(type, obj, aVarArr[iIdentityHashCode], 4);
        return false;
    }
}
