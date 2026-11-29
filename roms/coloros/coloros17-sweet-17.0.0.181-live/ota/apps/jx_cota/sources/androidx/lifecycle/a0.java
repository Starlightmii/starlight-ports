package androidx.lifecycle;

import android.os.Looper;
import android.util.Log;
import android.view.View;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class a0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object f1675k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1676a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i.f f1677b = new i.f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1678c = 0;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f1679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Object f1680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1681g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1682h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1683i;
    public final a8.m j;

    public a0() {
        Object obj = f1675k;
        this.f1680f = obj;
        this.j = new a8.m(3, this);
        this.f1679e = obj;
        this.f1681g = -1;
    }

    public static void a(String str) {
        h.a.q().f6111a.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(a0.c.o("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(z zVar) {
        if (zVar.f1763b) {
            if (!zVar.d()) {
                zVar.b(false);
                return;
            }
            int i7 = zVar.f1764c;
            int i10 = this.f1681g;
            if (i7 >= i10) {
                return;
            }
            zVar.f1764c = i10;
            c0 c0Var = zVar.f1762a;
            Object obj = this.f1679e;
            androidx.fragment.app.u uVar = (androidx.fragment.app.u) c0Var;
            uVar.getClass();
            if (((u) obj) != null) {
                androidx.fragment.app.q qVar = (androidx.fragment.app.q) uVar.f1601b;
                if (qVar.mShowsDialog) {
                    View viewRequireView = qVar.requireView();
                    if (viewRequireView.getParent() != null) {
                        throw new IllegalStateException("DialogFragment can not be attached to a container view");
                    }
                    if (qVar.mDialog != null) {
                        if (androidx.fragment.app.p0.G(3)) {
                            Log.d("FragmentManager", "DialogFragment " + uVar + " setting the content view on " + qVar.mDialog);
                        }
                        qVar.mDialog.setContentView(viewRequireView);
                    }
                }
            }
        }
    }

    public final void c(z zVar) {
        if (this.f1682h) {
            this.f1683i = true;
            return;
        }
        this.f1682h = true;
        do {
            this.f1683i = false;
            if (zVar != null) {
                b(zVar);
                zVar = null;
            } else {
                i.f fVar = this.f1677b;
                fVar.getClass();
                i.d dVar = new i.d(fVar);
                fVar.f6295c.put(dVar, Boolean.FALSE);
                while (dVar.hasNext()) {
                    b((z) ((Map.Entry) dVar.next()).getValue());
                    if (this.f1683i) {
                        break;
                    }
                }
            }
        } while (this.f1683i);
        this.f1682h = false;
    }

    public final void d(c0 c0Var) {
        Object obj;
        a("observeForever");
        y yVar = new y(this, c0Var);
        i.f fVar = this.f1677b;
        i.c cVarA = fVar.a(c0Var);
        if (cVarA != null) {
            obj = cVarA.f6288b;
        } else {
            i.c cVar = new i.c(c0Var, yVar);
            fVar.d++;
            i.c cVar2 = fVar.f6294b;
            if (cVar2 == null) {
                fVar.f6293a = cVar;
                fVar.f6294b = cVar;
            } else {
                cVar2.f6289c = cVar;
                cVar.d = cVar2;
                fVar.f6294b = cVar;
            }
            obj = null;
        }
        z zVar = (z) obj;
        if (zVar instanceof LiveData$LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (zVar != null) {
            return;
        }
        yVar.b(true);
    }

    public abstract void e(Object obj);
}
