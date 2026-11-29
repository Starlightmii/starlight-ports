package i0;

import android.view.MenuItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f6326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f6327b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f6328c = new HashMap();

    public m(Runnable runnable) {
        this.f6326a = runnable;
    }

    public final boolean a(MenuItem menuItem) {
        Iterator it = this.f6327b.iterator();
        while (it.hasNext()) {
            if (((androidx.fragment.app.i0) ((o) it.next())).f1533a.o(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void b(o oVar) {
        this.f6327b.remove(oVar);
        l lVar = (l) this.f6328c.remove(oVar);
        if (lVar != null) {
            lVar.f6324a.b(lVar.f6325b);
            lVar.f6325b = null;
        }
        this.f6326a.run();
    }
}
