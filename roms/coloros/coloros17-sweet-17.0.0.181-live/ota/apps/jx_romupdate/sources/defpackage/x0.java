package defpackage;

import androidx.appcompat.widget.b;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class x0 implements na {
    public /* synthetic */ b a;

    @Override // defpackage.na
    public void a(ba baVar, boolean z) {
        if (baVar instanceof ie) {
            ((ie) baVar).z.k().c(false);
        }
        na naVar = this.a.e;
        if (naVar != null) {
            naVar.a(baVar, z);
        }
    }

    @Override // defpackage.na
    public boolean e(ba baVar) {
        b bVar = this.a;
        if (baVar == bVar.c) {
            return false;
        }
        ((ie) baVar).A.getClass();
        na naVar = bVar.e;
        if (naVar != null) {
            return naVar.e(baVar);
        }
        return false;
    }
}
