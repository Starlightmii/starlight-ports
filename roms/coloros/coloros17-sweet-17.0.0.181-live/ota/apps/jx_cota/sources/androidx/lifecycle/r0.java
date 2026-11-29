package androidx.lifecycle;

import android.os.Bundle;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class r0 implements z0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z0.d f1735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f1737c;
    public final w9.i d;

    public r0(z0.d dVar, a1 a1Var) {
        ka.i.e(dVar, "savedStateRegistry");
        this.f1735a = dVar;
        this.d = x1.j.l(new q0(0, a1Var));
    }

    @Override // z0.c
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f1737c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((s0) this.d.getValue()).d.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleA = ((o0) entry.getValue()).f1726e.a();
            if (!ka.i.a(bundleA, Bundle.EMPTY)) {
                bundle.putBundle(str, bundleA);
            }
        }
        this.f1736b = false;
        return bundle;
    }

    public final void b() {
        if (this.f1736b) {
            return;
        }
        Bundle bundleA = this.f1735a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f1737c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (bundleA != null) {
            bundle.putAll(bundleA);
        }
        this.f1737c = bundle;
        this.f1736b = true;
    }
}
