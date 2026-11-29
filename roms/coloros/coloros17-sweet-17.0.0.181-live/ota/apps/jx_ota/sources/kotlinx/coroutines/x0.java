package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public class x0 extends c1 implements o {
    public final boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(w0 w0Var) {
        super(true);
        boolean z10 = true;
        O(w0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c1.f11005b;
        l lVar = (l) atomicReferenceFieldUpdater.get(this);
        m mVar = lVar instanceof m ? (m) lVar : null;
        if (mVar == null) {
            z10 = false;
            break;
        }
        c1 c1VarI = mVar.i();
        while (!c1VarI.J()) {
            l lVar2 = (l) atomicReferenceFieldUpdater.get(c1VarI);
            m mVar2 = lVar2 instanceof m ? (m) lVar2 : null;
            if (mVar2 == null) {
                z10 = false;
                break;
            }
            c1VarI = mVar2.i();
        }
        this.c = z10;
    }

    @Override // kotlinx.coroutines.c1
    public final boolean J() {
        return this.c;
    }

    @Override // kotlinx.coroutines.c1
    public final boolean K() {
        return true;
    }
}
