package aa;

import ja.p;
import java.io.Serializable;
import ka.m;

/* JADX INFO: loaded from: classes.dex */
public final class e implements k, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f196b;

    public e(i iVar, k kVar) {
        ka.i.e(kVar, "left");
        ka.i.e(iVar, "element");
        this.f195a = kVar;
        this.f196b = iVar;
    }

    private final Object writeReplace() {
        int iA = a();
        k[] kVarArr = new k[iA];
        m mVar = new m();
        j(w9.k.f10214a, new d(kVarArr, mVar));
        if (mVar.f6746a == iA) {
            return new b(kVarArr);
        }
        throw new IllegalStateException("Check failed.");
    }

    @Override // aa.k
    public final k D(k kVar) {
        return v1.h.n(this, kVar);
    }

    public final int a() {
        int i7 = 2;
        while (true) {
            k kVar = this.f195a;
            this = kVar instanceof e ? (e) kVar : null;
            if (this == null) {
                return i7;
            }
            i7++;
        }
    }

    public final boolean equals(Object obj) {
        boolean zA;
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (eVar.a() == a()) {
                while (true) {
                    i iVar = this.f196b;
                    if (!ka.i.a(eVar.o(iVar.getKey()), iVar)) {
                        zA = false;
                        break;
                    }
                    k kVar = this.f195a;
                    if (!(kVar instanceof e)) {
                        ka.i.c(kVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                        i iVar2 = (i) kVar;
                        zA = ka.i.a(eVar.o(iVar2.getKey()), iVar2);
                        break;
                    }
                    this = (e) kVar;
                }
                if (zA) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f196b.hashCode() + this.f195a.hashCode();
    }

    @Override // aa.k
    public final Object j(Object obj, p pVar) {
        return pVar.invoke(this.f195a.j(obj, pVar), this.f196b);
    }

    @Override // aa.k
    public final k n(j jVar) {
        ka.i.e(jVar, "key");
        i iVar = this.f196b;
        i iVarO = iVar.o(jVar);
        k kVar = this.f195a;
        if (iVarO != null) {
            return kVar;
        }
        k kVarN = kVar.n(jVar);
        if (kVarN == kVar) {
            return this;
        }
        return kVarN == l.f198a ? iVar : new e(iVar, kVarN);
    }

    @Override // aa.k
    public final i o(j jVar) {
        ka.i.e(jVar, "key");
        while (true) {
            i iVarO = this.f196b.o(jVar);
            if (iVarO != null) {
                return iVarO;
            }
            k kVar = this.f195a;
            if (!(kVar instanceof e)) {
                return kVar.o(jVar);
            }
            this = (e) kVar;
        }
    }

    public final String toString() {
        return "[" + ((String) j("", c.f190b)) + ']';
    }
}
