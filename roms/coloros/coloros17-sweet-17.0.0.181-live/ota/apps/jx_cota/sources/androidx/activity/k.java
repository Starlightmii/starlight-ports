package androidx.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.p0;
import androidx.lifecycle.u;
import androidx.lifecycle.w;

/* JADX INFO: loaded from: classes.dex */
public class k extends Dialog implements u, r, z0.f {
    private w _lifecycleRegistry;
    private final q onBackPressedDispatcher;
    private final z0.e savedStateRegistryController;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, int i7) {
        super(context, i7);
        ka.i.e(context, "context");
        this.savedStateRegistryController = new z0.e(this);
        this.onBackPressedDispatcher = new q(new b(2, this));
    }

    public static void a(k kVar) {
        ka.i.e(kVar, "this$0");
        super.onBackPressed();
    }

    public static /* synthetic */ void getOnBackPressedDispatcher$annotations() {
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        ka.i.e(view, "view");
        b();
        super.addContentView(view, layoutParams);
    }

    public final void b() {
        Window window = getWindow();
        ka.i.b(window);
        View decorView = window.getDecorView();
        ka.i.d(decorView, "window!!.decorView");
        p0.f(decorView, this);
        Window window2 = getWindow();
        ka.i.b(window2);
        View decorView2 = window2.getDecorView();
        ka.i.d(decorView2, "window!!.decorView");
        x1.j.m(decorView2, this);
        Window window3 = getWindow();
        ka.i.b(window3);
        View decorView3 = window3.getDecorView();
        ka.i.d(decorView3, "window!!.decorView");
        com.bumptech.glide.d.u(decorView3, this);
    }

    @Override // androidx.lifecycle.u
    public androidx.lifecycle.o getLifecycle() {
        w wVar = this._lifecycleRegistry;
        if (wVar != null) {
            return wVar;
        }
        w wVar2 = new w(this);
        this._lifecycleRegistry = wVar2;
        return wVar2;
    }

    @Override // androidx.activity.r
    public final q getOnBackPressedDispatcher() {
        return this.onBackPressedDispatcher;
    }

    @Override // z0.f
    public z0.d getSavedStateRegistry() {
        return this.savedStateRegistryController.f10888b;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.onBackPressedDispatcher.b();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        q qVar = this.onBackPressedDispatcher;
        OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
        ka.i.d(onBackInvokedDispatcher, "onBackInvokedDispatcher");
        qVar.getClass();
        qVar.f253e = onBackInvokedDispatcher;
        qVar.c();
        this.savedStateRegistryController.b(bundle);
        w wVar = this._lifecycleRegistry;
        if (wVar == null) {
            wVar = new w(this);
            this._lifecycleRegistry = wVar;
        }
        wVar.e(androidx.lifecycle.m.ON_CREATE);
    }

    @Override // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        ka.i.d(bundleOnSaveInstanceState, "super.onSaveInstanceState()");
        this.savedStateRegistryController.c(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        w wVar = this._lifecycleRegistry;
        if (wVar == null) {
            wVar = new w(this);
            this._lifecycleRegistry = wVar;
        }
        wVar.e(androidx.lifecycle.m.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        w wVar = this._lifecycleRegistry;
        if (wVar == null) {
            wVar = new w(this);
            this._lifecycleRegistry = wVar;
        }
        wVar.e(androidx.lifecycle.m.ON_DESTROY);
        this._lifecycleRegistry = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i7) {
        b();
        super.setContentView(i7);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        ka.i.e(view, "view");
        b();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        ka.i.e(view, "view");
        b();
        super.setContentView(view, layoutParams);
    }
}
