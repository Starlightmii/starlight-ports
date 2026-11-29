package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6770a = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_cur");
    private volatile /* synthetic */ Object _cur = new m(8, false);

    public final boolean a(Runnable runnable) {
        while (true) {
            m mVar = (m) this._cur;
            int iA = mVar.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                f6770a.compareAndSet(this, mVar, mVar.e());
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            m mVar = (m) this._cur;
            if (mVar.b()) {
                return;
            } else {
                f6770a.compareAndSet(this, mVar, mVar.e());
            }
        }
    }

    public final int c() {
        return ((m) this._cur).c();
    }

    public final Object d() {
        while (true) {
            m mVar = (m) this._cur;
            Object objF = mVar.f();
            if (objF != m.f6774g) {
                return objF;
            }
            f6770a.compareAndSet(this, mVar, mVar.e());
        }
    }
}
