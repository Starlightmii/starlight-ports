package androidx.view;

import a2.k;
import a5.g;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.ReportFragment;
import androidx.lifecycle.SavedStateHandleAttacher;
import androidx.lifecycle.b0;
import androidx.lifecycle.o;
import androidx.lifecycle.r;
import androidx.lifecycle.runtime.R$id;
import androidx.lifecycle.t0;
import androidx.lifecycle.w;
import androidx.lifecycle.x0;
import androidx.lifecycle.y;
import androidx.lifecycle.y0;
import androidx.lifecycle.z;
import androidx.lifecycle.z0;
import androidx.p001savedstate.b;
import androidx.p001savedstate.c;
import b.a;
import i.f;
import i6.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import r.j;

/* JADX INFO: loaded from: classes.dex */
public class ComponentActivity extends androidx.core.app.ComponentActivity implements z0, o, c, o, j {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f311w = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f312b = new a();
    public final androidx.core.view.o c = new androidx.core.view.o(new b(this, 0));
    public final b0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public y0 f314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n f315g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicInteger f316h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g f317i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CopyOnWriteArrayList f318j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final CopyOnWriteArrayList f319p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final CopyOnWriteArrayList f320r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final CopyOnWriteArrayList f321s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final CopyOnWriteArrayList f322t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f323u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f324v;

    public ComponentActivity() {
        b bVar;
        String str;
        b0 b0Var = new b0(this);
        this.d = b0Var;
        g gVar = new g(this);
        this.f313e = gVar;
        this.f315g = new n(new k(this, 4));
        this.f316h = new AtomicInteger();
        this.f317i = new g(this);
        this.f318j = new CopyOnWriteArrayList();
        this.f319p = new CopyOnWriteArrayList();
        this.f320r = new CopyOnWriteArrayList();
        this.f321s = new CopyOnWriteArrayList();
        this.f322t = new CopyOnWriteArrayList();
        this.f323u = false;
        this.f324v = false;
        b0Var.a(new w() { // from class: androidx.activity.ComponentActivity.3
            @Override // androidx.lifecycle.w
            public final void onStateChanged(y yVar, Lifecycle$Event lifecycle$Event) {
                if (lifecycle$Event == Lifecycle$Event.ON_STOP) {
                    Window window = ComponentActivity.this.getWindow();
                    View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                    if (viewPeekDecorView != null) {
                        viewPeekDecorView.cancelPendingInputEvents();
                    }
                }
            }
        });
        b0Var.a(new w() { // from class: androidx.activity.ComponentActivity.4
            @Override // androidx.lifecycle.w
            public final void onStateChanged(y yVar, Lifecycle$Event lifecycle$Event) {
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    ComponentActivity.this.f312b.f2573b = null;
                    if (ComponentActivity.this.isChangingConfigurations()) {
                        return;
                    }
                    ComponentActivity.this.Q().a();
                }
            }
        });
        b0Var.a(new w() { // from class: androidx.activity.ComponentActivity.5
            @Override // androidx.lifecycle.w
            public final void onStateChanged(y yVar, Lifecycle$Event lifecycle$Event) {
                ComponentActivity componentActivity = ComponentActivity.this;
                if (componentActivity.f314f == null) {
                    i iVar = (i) componentActivity.getLastNonConfigurationInstance();
                    if (iVar != null) {
                        componentActivity.f314f = iVar.f338a;
                    }
                    if (componentActivity.f314f == null) {
                        componentActivity.f314f = new y0();
                    }
                }
                componentActivity.d.b(this);
            }
        });
        gVar.c();
        Lifecycle$State lifecycle$State = b0Var.c;
        kotlin.jvm.internal.j.f(lifecycle$State, "lifecycle.currentState");
        if (lifecycle$State != Lifecycle$State.INITIALIZED && lifecycle$State != Lifecycle$State.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        androidx.appcompat.widget.b0 b0Var2 = (androidx.appcompat.widget.b0) gVar.d;
        b0Var2.getClass();
        Iterator it = ((f) b0Var2.f701f).iterator();
        do {
            i.b bVar2 = (i.b) it;
            if (!bVar2.hasNext()) {
                bVar = null;
                break;
            }
            Map.Entry components = (Map.Entry) bVar2.next();
            kotlin.jvm.internal.j.f(components, "components");
            str = (String) components.getKey();
            bVar = (b) components.getValue();
        } while (!kotlin.jvm.internal.j.b(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        if (bVar == null) {
            t0 t0Var = new t0((androidx.appcompat.widget.b0) this.f313e.d, this);
            ((androidx.appcompat.widget.b0) this.f313e.d).e("androidx.lifecycle.internal.SavedStateHandlesProvider", t0Var);
            this.d.a(new SavedStateHandleAttacher(t0Var));
        }
        ((androidx.appcompat.widget.b0) this.f313e.d).e("android:support:activity-result", new b() { // from class: androidx.activity.c
            @Override // androidx.p001savedstate.b
            public final Bundle a() {
                int i9 = ComponentActivity.f311w;
                ComponentActivity componentActivity = this.f333a;
                componentActivity.getClass();
                Bundle bundle = new Bundle();
                g gVar2 = componentActivity.f317i;
                gVar2.getClass();
                HashMap map = gVar2.c;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(map.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(map.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(gVar2.f363e));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) gVar2.f366h.clone());
                bundle.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", gVar2.f361a);
                return bundle;
            }
        });
        f0(new b.b() { // from class: androidx.activity.d
            @Override // b.b
            public final void a() {
                ComponentActivity componentActivity = this.f334a;
                Bundle bundleC = ((androidx.appcompat.widget.b0) componentActivity.f313e.d).c("android:support:activity-result");
                if (bundleC != null) {
                    g gVar2 = componentActivity.f317i;
                    gVar2.getClass();
                    ArrayList<Integer> integerArrayList = bundleC.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = bundleC.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList == null || integerArrayList == null) {
                        return;
                    }
                    gVar2.f363e = bundleC.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                    gVar2.f361a = (Random) bundleC.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
                    Bundle bundle = bundleC.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                    Bundle bundle2 = gVar2.f366h;
                    bundle2.putAll(bundle);
                    for (int i9 = 0; i9 < stringArrayList.size(); i9++) {
                        String str2 = stringArrayList.get(i9);
                        HashMap map = gVar2.c;
                        boolean zContainsKey = map.containsKey(str2);
                        HashMap map2 = gVar2.f362b;
                        if (zContainsKey) {
                            Integer num = (Integer) map.remove(str2);
                            if (!bundle2.containsKey(str2)) {
                                map2.remove(num);
                            }
                        }
                        Integer num2 = integerArrayList.get(i9);
                        num2.intValue();
                        String str3 = stringArrayList.get(i9);
                        map2.put(num2, str3);
                        map.put(str3, num2);
                    }
                }
            }
        });
    }

    @Override // androidx.lifecycle.z0
    public final y0 Q() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this.f314f == null) {
            i iVar = (i) getLastNonConfigurationInstance();
            if (iVar != null) {
                this.f314f = iVar.f338a;
            }
            if (this.f314f == null) {
                this.f314f = new y0();
            }
        }
        return this.f314f;
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        g0();
        super.addContentView(view, layoutParams);
    }

    @Override // androidx.p001savedstate.c
    public final androidx.appcompat.widget.b0 b() {
        return (androidx.appcompat.widget.b0) this.f313e.d;
    }

    public final void f0(b.b bVar) {
        a aVar = this.f312b;
        if (aVar.f2573b != null) {
            bVar.a();
        }
        aVar.f2572a.add(bVar);
    }

    public final void g0() {
        getWindow().getDecorView().setTag(R$id.view_tree_lifecycle_owner, this);
        getWindow().getDecorView().setTag(androidx.lifecycle.viewmodel.R$id.view_tree_view_model_store_owner, this);
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.j.g(decorView, "<this>");
        decorView.setTag(androidx.p001savedstate.R$id.view_tree_saved_state_registry_owner, this);
        View decorView2 = getWindow().getDecorView();
        kotlin.jvm.internal.j.g(decorView2, "<this>");
        decorView2.setTag(R$id.view_tree_on_back_pressed_dispatcher_owner, this);
    }

    @Override // androidx.core.app.ComponentActivity, androidx.lifecycle.y
    public final r getLifecycle() {
        return this.d;
    }

    @Override // android.app.Activity
    public void onActivityResult(int i9, int i10, Intent intent) {
        if (this.f317i.a(i9, i10, intent)) {
            return;
        }
        super.onActivityResult(i9, i10, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        this.f315g.b();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.f318j.iterator();
        while (it.hasNext()) {
            ((androidx.core.util.a) it.next()).accept(configuration);
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f313e.d(bundle);
        a aVar = this.f312b;
        aVar.f2573b = this;
        Iterator it = aVar.f2572a.iterator();
        while (it.hasNext()) {
            ((b.b) it.next()).a();
        }
        super.onCreate(bundle);
        ReportFragment.b(this);
        n nVar = this.f315g;
        nVar.f347e = h.a(this);
        nVar.c();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i9, Menu menu) {
        if (i9 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i9, menu);
        getMenuInflater();
        Iterator it = this.c.f1403b.iterator();
        if (it.hasNext()) {
            throw e.e(it);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i9, MenuItem menuItem) {
        if (super.onMenuItemSelected(i9, menuItem)) {
            return true;
        }
        if (i9 != 0) {
            return false;
        }
        Iterator it = this.c.f1403b.iterator();
        if (it.hasNext()) {
            throw e.e(it);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z10) {
        if (this.f323u) {
            return;
        }
        Iterator it = this.f321s.iterator();
        while (it.hasNext()) {
            ((androidx.core.util.a) it.next()).accept(new e(24));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.f320r.iterator();
        while (it.hasNext()) {
            ((androidx.core.util.a) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i9, Menu menu) {
        Iterator it = this.c.f1403b.iterator();
        if (it.hasNext()) {
            e.y(it.next());
            throw null;
        }
        super.onPanelClosed(i9, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z10) {
        if (this.f324v) {
            return;
        }
        Iterator it = this.f322t.iterator();
        while (it.hasNext()) {
            ((androidx.core.util.a) it.next()).accept(new k9.a(24));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i9, View view, Menu menu) {
        if (i9 != 0) {
            return true;
        }
        super.onPreparePanel(i9, view, menu);
        Iterator it = this.c.f1403b.iterator();
        if (it.hasNext()) {
            throw e.e(it);
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i9, String[] strArr, int[] iArr) {
        if (this.f317i.a(i9, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i9, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        i iVar;
        y0 y0Var = this.f314f;
        if (y0Var == null && (iVar = (i) getLastNonConfigurationInstance()) != null) {
            y0Var = iVar.f338a;
        }
        if (y0Var == null) {
            return null;
        }
        i iVar2 = new i();
        iVar2.f338a = y0Var;
        return iVar2;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        b0 b0Var = this.d;
        if (b0Var != null) {
            Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
            b0Var.d("setCurrentState");
            b0Var.f(lifecycle$State);
        }
        super.onSaveInstanceState(bundle);
        this.f313e.e(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i9) {
        super.onTrimMemory(i9);
        Iterator it = this.f319p.iterator();
        while (it.hasNext()) {
            ((androidx.core.util.a) it.next()).accept(Integer.valueOf(i9));
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (s4.a.E()) {
                Trace.beginSection("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i9) {
        g0();
        super.setContentView(i9);
    }

    @Override // androidx.lifecycle.o
    public final h0.b v() {
        h0.c cVar = new h0.c(h0.a.f9362b);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = cVar.f9363a;
        if (application != null) {
            linkedHashMap.put(x0.f1860a, getApplication());
        }
        linkedHashMap.put(z.f1863a, this);
        linkedHashMap.put(z.f1864b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(z.c, getIntent().getExtras());
        }
        return cVar;
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        g0();
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        g0();
        super.setContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z10, Configuration configuration) {
        this.f323u = true;
        try {
            super.onMultiWindowModeChanged(z10, configuration);
            this.f323u = false;
            Iterator it = this.f321s.iterator();
            while (it.hasNext()) {
                ((androidx.core.util.a) it.next()).accept(new e(24));
            }
        } catch (Throwable th) {
            this.f323u = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z10, Configuration configuration) {
        this.f324v = true;
        try {
            super.onPictureInPictureModeChanged(z10, configuration);
            this.f324v = false;
            Iterator it = this.f322t.iterator();
            while (it.hasNext()) {
                ((androidx.core.util.a) it.next()).accept(new k9.a(24));
            }
        } catch (Throwable th) {
            this.f324v = false;
            throw th;
        }
    }
}
