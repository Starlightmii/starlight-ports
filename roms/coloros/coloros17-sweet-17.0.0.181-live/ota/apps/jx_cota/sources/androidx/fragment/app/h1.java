package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h1 implements androidx.lifecycle.i, z0.f, androidx.lifecycle.a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f1527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.z0 f1528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.lifecycle.w f1529c = null;
    public z0.e d = null;

    public h1(Fragment fragment, androidx.lifecycle.z0 z0Var) {
        this.f1527a = fragment;
        this.f1528b = z0Var;
    }

    public final void a(androidx.lifecycle.m mVar) {
        this.f1529c.e(mVar);
    }

    public final void b() {
        if (this.f1529c == null) {
            this.f1529c = new androidx.lifecycle.w(this);
            z0.e eVar = new z0.e(this);
            this.d = eVar;
            eVar.a();
            androidx.lifecycle.p0.d(this);
        }
    }

    @Override // androidx.lifecycle.i
    public final w0.b getDefaultViewModelCreationExtras() {
        Application application;
        Fragment fragment = this.f1527a;
        Context applicationContext = fragment.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        w0.c cVar = new w0.c();
        LinkedHashMap linkedHashMap = cVar.f9893a;
        if (application != null) {
            linkedHashMap.put(androidx.lifecycle.w0.f1756a, application);
        }
        linkedHashMap.put(androidx.lifecycle.p0.f1729a, this);
        linkedHashMap.put(androidx.lifecycle.p0.f1730b, this);
        if (fragment.getArguments() != null) {
            linkedHashMap.put(androidx.lifecycle.p0.f1731c, fragment.getArguments());
        }
        return cVar;
    }

    @Override // androidx.lifecycle.u
    public final androidx.lifecycle.o getLifecycle() {
        b();
        return this.f1529c;
    }

    @Override // z0.f
    public final z0.d getSavedStateRegistry() {
        b();
        return this.d.f10888b;
    }

    @Override // androidx.lifecycle.a1
    public final androidx.lifecycle.z0 getViewModelStore() {
        b();
        return this.f1528b;
    }
}
