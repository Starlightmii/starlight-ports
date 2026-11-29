package androidx.activity;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f241b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f242c;

    public l(boolean z10) {
        this.f240a = z10;
    }

    public abstract void a();

    public final void b() {
        Iterator it = this.f241b.iterator();
        while (it.hasNext()) {
            ((a) it.next()).cancel();
        }
    }

    public final void c(boolean z10) {
        this.f240a = z10;
        m mVar = this.f242c;
        if (mVar != null) {
            mVar.invoke();
        }
    }
}
