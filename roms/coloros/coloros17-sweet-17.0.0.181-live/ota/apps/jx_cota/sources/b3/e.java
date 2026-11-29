package b3;

import s3.k;
import z2.n;
import z2.z;

/* JADX INFO: loaded from: classes.dex */
public final class e extends k {
    public n d;

    @Override // s3.k
    public final int b(Object obj) {
        z zVar = (z) obj;
        if (zVar == null) {
            return 1;
        }
        return zVar.getSize();
    }

    @Override // s3.k
    public final void c(Object obj, Object obj2) {
        z zVar = (z) obj2;
        n nVar = this.d;
        if (nVar == null || zVar == null) {
            return;
        }
        nVar.f10985e.c(zVar, true);
    }
}
