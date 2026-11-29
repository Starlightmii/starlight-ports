package androidx.core.view;

import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f1402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f1403b = new CopyOnWriteArrayList();
    public final HashMap c = new HashMap();

    public o(Runnable runnable) {
        this.f1402a = runnable;
    }

    public final void a() {
        this.f1403b.remove((Object) null);
        n nVar = (n) this.c.remove(null);
        if (nVar != null) {
            nVar.f1398a.b(nVar.f1399b);
            nVar.f1399b = null;
        }
        this.f1402a.run();
    }
}
