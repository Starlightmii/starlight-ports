package n;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class l extends f {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public f[] f11764g0 = new f[4];

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f11765h0 = 0;

    public final void C(f fVar) {
        if (fVar == this || fVar == null) {
            return;
        }
        int i9 = this.f11765h0 + 1;
        f[] fVarArr = this.f11764g0;
        if (i9 > fVarArr.length) {
            this.f11764g0 = (f[]) Arrays.copyOf(fVarArr, fVarArr.length * 2);
        }
        f[] fVarArr2 = this.f11764g0;
        int i10 = this.f11765h0;
        fVarArr2[i10] = fVar;
        this.f11765h0 = i10 + 1;
    }

    public void D() {
    }

    @Override // n.f
    public void f(f fVar, HashMap map) {
        super.f(fVar, map);
        l lVar = (l) fVar;
        this.f11765h0 = 0;
        int i9 = lVar.f11765h0;
        for (int i10 = 0; i10 < i9; i10++) {
            C((f) map.get(lVar.f11764g0[i10]));
        }
    }
}
