package p;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import q.n;

/* JADX INFO: loaded from: classes.dex */
public class j extends e {

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public e[] f8097u0 = new e[4];

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f8098v0 = 0;

    public final void S(e eVar) {
        if (eVar == this || eVar == null) {
            return;
        }
        int i7 = this.f8098v0 + 1;
        e[] eVarArr = this.f8097u0;
        if (i7 > eVarArr.length) {
            this.f8097u0 = (e[]) Arrays.copyOf(eVarArr, eVarArr.length * 2);
        }
        e[] eVarArr2 = this.f8097u0;
        int i10 = this.f8098v0;
        eVarArr2[i10] = eVar;
        this.f8098v0 = i10 + 1;
    }

    public final void T(int i7, ArrayList arrayList, n nVar) {
        for (int i10 = 0; i10 < this.f8098v0; i10++) {
            e eVar = this.f8097u0[i10];
            ArrayList arrayList2 = nVar.f8346a;
            if (!arrayList2.contains(eVar)) {
                arrayList2.add(eVar);
            }
        }
        for (int i11 = 0; i11 < this.f8098v0; i11++) {
            q.h.b(this.f8097u0[i11], i7, arrayList, nVar);
        }
    }

    public void U() {
    }

    @Override // p.e
    public void g(e eVar, HashMap map) {
        super.g(eVar, map);
        j jVar = (j) eVar;
        this.f8098v0 = 0;
        int i7 = jVar.f8098v0;
        for (int i10 = 0; i10 < i7; i10++) {
            S((e) map.get(jVar.f8097u0[i10]));
        }
    }
}
