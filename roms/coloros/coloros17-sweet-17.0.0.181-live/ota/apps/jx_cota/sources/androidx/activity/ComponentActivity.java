package androidx.activity;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.fragment.app.g0;
import androidx.fragment.app.i0;
import androidx.lifecycle.a1;
import androidx.lifecycle.l0;
import androidx.lifecycle.n0;
import androidx.lifecycle.p0;
import androidx.lifecycle.s;
import androidx.lifecycle.u;
import androidx.lifecycle.w;
import androidx.lifecycle.w0;
import androidx.lifecycle.z0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class ComponentActivity extends androidx.core.app.ComponentActivity implements a1, androidx.lifecycle.i, z0.f, r, androidx.activity.result.h, y.f, y.g, w.j, w.k, i0.i {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f203r = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a.a f204b = new a.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i0.m f205c = new i0.m(new b(0, this));
    public final w d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z0.e f206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public z0 f207f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f208g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f209h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.bumptech.glide.manager.o f210i;
    public final g j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CopyOnWriteArrayList f211k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CopyOnWriteArrayList f212l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CopyOnWriteArrayList f213m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final CopyOnWriteArrayList f214n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final CopyOnWriteArrayList f215o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f216p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f217q;

    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.activity.c] */
    public ComponentActivity() {
        w wVar = new w(this);
        this.d = wVar;
        z0.e eVar = new z0.e(this);
        this.f206e = eVar;
        this.f208g = new q(new a8.m(1, this));
        j jVar = new j(this);
        this.f209h = jVar;
        this.f210i = new com.bumptech.glide.manager.o(jVar, new ja.a() { // from class: androidx.activity.c
            @Override // ja.a
            public final Object invoke() {
                int i7 = ComponentActivity.f203r;
                this.f227a.reportFullyDrawn();
                return null;
            }
        });
        new AtomicInteger();
        this.j = new g(this);
        this.f211k = new CopyOnWriteArrayList();
        this.f212l = new CopyOnWriteArrayList();
        this.f213m = new CopyOnWriteArrayList();
        this.f214n = new CopyOnWriteArrayList();
        this.f215o = new CopyOnWriteArrayList();
        this.f216p = false;
        this.f217q = false;
        wVar.a(new s() { // from class: androidx.activity.ComponentActivity.3
            @Override // androidx.lifecycle.s
            public final void a(u uVar, androidx.lifecycle.m mVar) {
                if (mVar == androidx.lifecycle.m.ON_STOP) {
                    Window window = ComponentActivity.this.getWindow();
                    View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                    if (viewPeekDecorView != null) {
                        viewPeekDecorView.cancelPendingInputEvents();
                    }
                }
            }
        });
        wVar.a(new s() { // from class: androidx.activity.ComponentActivity.4
            @Override // androidx.lifecycle.s
            public final void a(u uVar, androidx.lifecycle.m mVar) {
                if (mVar == androidx.lifecycle.m.ON_DESTROY) {
                    ComponentActivity.this.f204b.f1a = null;
                    if (ComponentActivity.this.isChangingConfigurations()) {
                        return;
                    }
                    ComponentActivity.this.getViewModelStore().a();
                }
            }
        });
        wVar.a(new s() { // from class: androidx.activity.ComponentActivity.5
            @Override // androidx.lifecycle.s
            public final void a(u uVar, androidx.lifecycle.m mVar) {
                ComponentActivity componentActivity = ComponentActivity.this;
                if (componentActivity.f207f == null) {
                    i iVar = (i) componentActivity.getLastNonConfigurationInstance();
                    if (iVar != null) {
                        componentActivity.f207f = iVar.f236a;
                    }
                    if (componentActivity.f207f == null) {
                        componentActivity.f207f = new z0();
                    }
                }
                componentActivity.d.b(this);
            }
        });
        eVar.a();
        p0.d(this);
        eVar.f10888b.c("android:support:activity-result", new d(0, this));
        p(new e(this, 0));
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q();
        this.f209h.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // i0.i
    public final void addMenuProvider(i0.o oVar) {
        i0.m mVar = this.f205c;
        mVar.f6327b.add(oVar);
        mVar.f6326a.run();
    }

    @Override // y.g
    public final void f(g0 g0Var) {
        this.f212l.remove(g0Var);
    }

    @Override // w.k
    public final void g(g0 g0Var) {
        this.f215o.remove(g0Var);
    }

    @Override // androidx.lifecycle.i
    public final w0.b getDefaultViewModelCreationExtras() {
        w0.c cVar = new w0.c();
        Application application = getApplication();
        LinkedHashMap linkedHashMap = cVar.f9893a;
        if (application != null) {
            linkedHashMap.put(w0.f1756a, getApplication());
        }
        linkedHashMap.put(p0.f1729a, this);
        linkedHashMap.put(p0.f1730b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(p0.f1731c, getIntent().getExtras());
        }
        return cVar;
    }

    @Override // androidx.core.app.ComponentActivity, androidx.lifecycle.u
    public final androidx.lifecycle.o getLifecycle() {
        return this.d;
    }

    @Override // androidx.activity.r
    public final q getOnBackPressedDispatcher() {
        return this.f208g;
    }

    @Override // z0.f
    public final z0.d getSavedStateRegistry() {
        return this.f206e.f10888b;
    }

    @Override // androidx.lifecycle.a1
    public final z0 getViewModelStore() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this.f207f == null) {
            i iVar = (i) getLastNonConfigurationInstance();
            if (iVar != null) {
                this.f207f = iVar.f236a;
            }
            if (this.f207f == null) {
                this.f207f = new z0();
            }
        }
        return this.f207f;
    }

    @Override // y.f
    public final void h(h0.a aVar) {
        this.f211k.add(aVar);
    }

    @Override // y.f
    public final void i(g0 g0Var) {
        this.f211k.remove(g0Var);
    }

    @Override // androidx.activity.result.h
    public final androidx.activity.result.g j() {
        return this.j;
    }

    @Override // y.g
    public final void k(g0 g0Var) {
        this.f212l.add(g0Var);
    }

    @Override // w.k
    public final void l(g0 g0Var) {
        this.f215o.add(g0Var);
    }

    @Override // w.j
    public final void m(g0 g0Var) {
        this.f214n.remove(g0Var);
    }

    @Override // w.j
    public final void n(g0 g0Var) {
        this.f214n.add(g0Var);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i7, int i10, Intent intent) {
        if (this.j.a(i7, i10, intent)) {
            return;
        }
        super.onActivityResult(i7, i10, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        this.f208g.b();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.f211k.iterator();
        while (it.hasNext()) {
            ((h0.a) it.next()).accept(configuration);
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f206e.b(bundle);
        a.a aVar = this.f204b;
        aVar.getClass();
        aVar.f1a = this;
        Iterator it = ((CopyOnWriteArraySet) aVar.f2b).iterator();
        while (it.hasNext()) {
            ((a.b) it.next()).a();
        }
        super.onCreate(bundle);
        int i7 = n0.f1720a;
        l0.b(this);
        int i10 = e0.b.f5530a;
        q qVar = this.f208g;
        OnBackInvokedDispatcher onBackInvokedDispatcherA = h.a(this);
        qVar.getClass();
        ka.i.e(onBackInvokedDispatcherA, "invoker");
        qVar.f253e = onBackInvokedDispatcherA;
        qVar.c();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i7, Menu menu) {
        if (i7 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i7, menu);
        MenuInflater menuInflater = getMenuInflater();
        Iterator it = this.f205c.f6327b.iterator();
        while (it.hasNext()) {
            ((i0) ((i0.o) it.next())).f1533a.j(menu, menuInflater);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i7, MenuItem menuItem) {
        if (super.onMenuItemSelected(i7, menuItem)) {
            return true;
        }
        if (i7 == 0) {
            return this.f205c.a(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z10) {
        if (this.f216p) {
            return;
        }
        Iterator it = this.f214n.iterator();
        while (it.hasNext()) {
            ((h0.a) it.next()).accept(new w.i(z10));
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.f213m.iterator();
        while (it.hasNext()) {
            ((h0.a) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i7, Menu menu) {
        Iterator it = this.f205c.f6327b.iterator();
        while (it.hasNext()) {
            ((i0) ((i0.o) it.next())).f1533a.p(menu);
        }
        super.onPanelClosed(i7, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z10) {
        if (this.f217q) {
            return;
        }
        Iterator it = this.f215o.iterator();
        while (it.hasNext()) {
            ((h0.a) it.next()).accept(new w.l(z10));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i7, View view, Menu menu) {
        if (i7 != 0) {
            return true;
        }
        super.onPreparePanel(i7, view, menu);
        Iterator it = this.f205c.f6327b.iterator();
        while (it.hasNext()) {
            ((i0) ((i0.o) it.next())).f1533a.s(menu);
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i7, String[] strArr, int[] iArr) {
        if (this.j.a(i7, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i7, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        i iVar;
        z0 z0Var = this.f207f;
        if (z0Var == null && (iVar = (i) getLastNonConfigurationInstance()) != null) {
            z0Var = iVar.f236a;
        }
        if (z0Var == null) {
            return null;
        }
        i iVar2 = new i();
        iVar2.f236a = z0Var;
        return iVar2;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        w wVar = this.d;
        if (wVar != null) {
            wVar.g();
        }
        super.onSaveInstanceState(bundle);
        this.f206e.c(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i7) {
        super.onTrimMemory(i7);
        Iterator it = this.f212l.iterator();
        while (it.hasNext()) {
            ((h0.a) it.next()).accept(Integer.valueOf(i7));
        }
    }

    public final void p(a.b bVar) {
        a.a aVar = this.f204b;
        aVar.getClass();
        if (((ComponentActivity) aVar.f1a) != null) {
            bVar.a();
        }
        ((CopyOnWriteArraySet) aVar.f2b).add(bVar);
    }

    public final void q() {
        p0.f(getWindow().getDecorView(), this);
        View decorView = getWindow().getDecorView();
        ka.i.e(decorView, "<this>");
        decorView.setTag(androidx.lifecycle.viewmodel.R$id.view_tree_view_model_store_owner, this);
        com.bumptech.glide.d.u(getWindow().getDecorView(), this);
        x1.j.m(getWindow().getDecorView(), this);
        View decorView2 = getWindow().getDecorView();
        ka.i.e(decorView2, "<this>");
        decorView2.setTag(R$id.report_drawn, this);
    }

    @Override // i0.i
    public final void removeMenuProvider(i0.o oVar) {
        this.f205c.b(oVar);
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (x1.d.u()) {
                Trace.beginSection("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            com.bumptech.glide.manager.o oVar = this.f210i;
            synchronized (oVar.f2993c) {
                try {
                    oVar.f2992b = true;
                    ArrayList arrayList = (ArrayList) oVar.d;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        ((ja.a) obj).invoke();
                    }
                    ((ArrayList) oVar.d).clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i7) {
        q();
        this.f209h.a(getWindow().getDecorView());
        super.setContentView(i7);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z10, Configuration configuration) {
        this.f216p = true;
        try {
            super.onMultiWindowModeChanged(z10, configuration);
            this.f216p = false;
            for (h0.a aVar : this.f214n) {
                ka.i.e(configuration, "newConfig");
                aVar.accept(new w.i(z10));
            }
        } catch (Throwable th) {
            this.f216p = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z10, Configuration configuration) {
        this.f217q = true;
        try {
            super.onPictureInPictureModeChanged(z10, configuration);
            this.f217q = false;
            for (h0.a aVar : this.f215o) {
                ka.i.e(configuration, "newConfig");
                aVar.accept(new w.l(z10));
            }
        } catch (Throwable th) {
            this.f217q = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        q();
        this.f209h.a(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q();
        this.f209h.a(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }
}
