package z0;

import android.os.Bundle;
import androidx.lifecycle.m;
import androidx.lifecycle.n;
import androidx.lifecycle.o;
import androidx.lifecycle.s;
import androidx.lifecycle.u;
import androidx.lifecycle.w;
import androidx.savedstate.Recreator;
import java.util.Map;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f10887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f10888b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10889c;

    public e(f fVar) {
        this.f10887a = fVar;
    }

    public final void a() {
        f fVar = this.f10887a;
        o lifecycle = fVar.getLifecycle();
        if (((w) lifecycle).d != n.f1716b) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.a(new Recreator(fVar));
        final d dVar = this.f10888b;
        dVar.getClass();
        if (dVar.f10883b) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        lifecycle.a(new s() { // from class: z0.a
            @Override // androidx.lifecycle.s
            public final void a(u uVar, m mVar) {
                d dVar2 = dVar;
                i.e(dVar2, "this$0");
                if (mVar == m.ON_START) {
                    dVar2.f10886f = true;
                } else if (mVar == m.ON_STOP) {
                    dVar2.f10886f = false;
                }
            }
        });
        dVar.f10883b = true;
        this.f10889c = true;
    }

    public final void b(Bundle bundle) {
        if (!this.f10889c) {
            a();
        }
        w wVar = (w) this.f10887a.getLifecycle();
        if (wVar.d.compareTo(n.d) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + wVar.d).toString());
        }
        d dVar = this.f10888b;
        if (!dVar.f10883b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (dVar.d) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        dVar.f10884c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        dVar.d = true;
    }

    public final void c(Bundle bundle) {
        i.e(bundle, "outBundle");
        d dVar = this.f10888b;
        dVar.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = dVar.f10884c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        i.f fVar = dVar.f10882a;
        fVar.getClass();
        i.d dVar2 = new i.d(fVar);
        fVar.f6295c.put(dVar2, Boolean.FALSE);
        while (dVar2.hasNext()) {
            Map.Entry entry = (Map.Entry) dVar2.next();
            bundle2.putBundle((String) entry.getKey(), ((c) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
