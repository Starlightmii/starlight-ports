package androidx.activity;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.u;
import androidx.lifecycle.w;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x9.i f251b = new x9.i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f252c = new m(this, 0);
    public final OnBackInvokedCallback d = o.f247a.a(new m(this, 1));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OnBackInvokedDispatcher f253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f254f;

    public q(Runnable runnable) {
        this.f250a = runnable;
    }

    public final void a(u uVar, l lVar) {
        ka.i.e(lVar, "onBackPressedCallback");
        androidx.lifecycle.o lifecycle = uVar.getLifecycle();
        if (((w) lifecycle).d == androidx.lifecycle.n.f1715a) {
            return;
        }
        lVar.f241b.add(new OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(this, lifecycle, lVar));
        c();
        lVar.f242c = this.f252c;
    }

    public final void b() {
        Object objPrevious;
        x9.i iVar = this.f251b;
        ListIterator listIterator = iVar.listIterator(iVar.a());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((l) objPrevious).f240a);
        l lVar = (l) objPrevious;
        if (lVar != null) {
            lVar.a();
        } else {
            this.f250a.run();
        }
    }

    public final void c() {
        boolean z10;
        OnBackInvokedCallback onBackInvokedCallback;
        x9.i iVar = this.f251b;
        if (iVar != null && iVar.isEmpty()) {
            z10 = false;
            break;
        }
        Iterator it = iVar.iterator();
        while (true) {
            if (!it.hasNext()) {
                z10 = false;
                break;
            } else if (((l) it.next()).f240a) {
                z10 = true;
                break;
            }
        }
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f253e;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.d) == null) {
            return;
        }
        o oVar = o.f247a;
        if (z10 && !this.f254f) {
            oVar.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f254f = true;
        } else {
            if (z10 || !this.f254f) {
                return;
            }
            oVar.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f254f = false;
        }
    }
}
