package y;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e implements androidx.core.util.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13627b;

    public /* synthetic */ e(Object obj, int i9) {
        this.f13626a = i9;
        this.f13627b = obj;
    }

    @Override // androidx.core.util.a
    public final void accept(Object obj) {
        switch (this.f13626a) {
            case 0:
                f fVar = (f) obj;
                if (fVar == null) {
                    fVar = new f(-3);
                }
                ((aa.g) this.f13627b).q(fVar);
                return;
            default:
                f fVar2 = (f) obj;
                synchronized (g.c) {
                    try {
                        k.j jVar = g.d;
                        ArrayList arrayList = (ArrayList) jVar.getOrDefault((String) this.f13627b, null);
                        if (arrayList == null) {
                            return;
                        }
                        jVar.remove((String) this.f13627b);
                        for (int i9 = 0; i9 < arrayList.size(); i9++) {
                            ((androidx.core.util.a) arrayList.get(i9)).accept(fVar2);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}
