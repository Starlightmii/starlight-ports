package f0;

import java.util.ArrayList;
import l.l;

/* JADX INFO: loaded from: classes.dex */
public final class e implements h0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5647b;

    public /* synthetic */ e(int i7, Object obj) {
        this.f5646a = i7;
        this.f5647b = obj;
    }

    @Override // h0.a
    public final void accept(Object obj) {
        switch (this.f5646a) {
            case 0:
                f fVar = (f) obj;
                if (fVar == null) {
                    fVar = new f(-3);
                }
                ((x1.i) this.f5647b).j(fVar);
                return;
            default:
                f fVar2 = (f) obj;
                synchronized (g.f5652c) {
                    try {
                        l lVar = g.d;
                        ArrayList arrayList = (ArrayList) lVar.getOrDefault((String) this.f5647b, null);
                        if (arrayList == null) {
                            return;
                        }
                        lVar.remove((String) this.f5647b);
                        for (int i7 = 0; i7 < arrayList.size(); i7++) {
                            ((h0.a) arrayList.get(i7)).accept(fVar2);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}
