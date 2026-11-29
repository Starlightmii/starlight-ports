package androidx.appcompat.app;

import android.R;
import android.app.Dialog;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.R$attr;
import androidx.lifecycle.Lifecycle$Event;

/* JADX INFO: loaded from: classes.dex */
public abstract class h0 extends Dialog implements m, androidx.lifecycle.y, androidx.view.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.lifecycle.b0 f474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.view.n f475b;
    public f0 c;
    public final g0 d;

    public h0(ContextThemeWrapper context, int i9) {
        int i10;
        if (i9 == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R$attr.dialogTheme, typedValue, true);
            i10 = typedValue.resourceId;
        } else {
            i10 = i9;
        }
        kotlin.jvm.internal.j.g(context, "context");
        super(context, i10);
        this.f475b = new androidx.view.n(new androidx.view.b(this, 1));
        this.d = new g0(this);
        q qVarC = c();
        if (i9 == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R$attr.dialogTheme, typedValue2, true);
            i9 = typedValue2.resourceId;
        }
        ((f0) qVarC).X = i9;
        qVarC.d();
    }

    public static void a(h0 h0Var) {
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        f0 f0Var = (f0) c();
        f0Var.t();
        ((ViewGroup) f0Var.E.findViewById(R.id.content)).addView(view, layoutParams);
        f0Var.f441p.a(f0Var.f438j.getCallback());
    }

    public final q c() {
        if (this.c == null) {
            m0 m0Var = q.f493a;
            this.c = new f0(getContext(), getWindow(), this, this);
        }
        return this.c;
    }

    public final androidx.lifecycle.b0 d() {
        androidx.lifecycle.b0 b0Var = this.f474a;
        if (b0Var != null) {
            return b0Var;
        }
        androidx.lifecycle.b0 b0Var2 = new androidx.lifecycle.b0(this);
        this.f474a = b0Var2;
        return b0Var2;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        c().e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        getWindow().getDecorView();
        g0 g0Var = this.d;
        if (g0Var == null) {
            return false;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final void e(Bundle bundle) {
        super.onCreate(bundle);
        OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
        androidx.view.n nVar = this.f475b;
        nVar.f347e = onBackInvokedDispatcher;
        nVar.c();
        d().e(Lifecycle$Event.ON_CREATE);
    }

    public final void f() {
        d().e(Lifecycle$Event.ON_DESTROY);
        this.f474a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public final View findViewById(int i9) {
        f0 f0Var = (f0) c();
        f0Var.t();
        return f0Var.f438j.findViewById(i9);
    }

    @Override // androidx.lifecycle.y
    public final androidx.lifecycle.r getLifecycle() {
        return d();
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        c().b();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f475b.b();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        c().a();
        e(bundle);
        c().d();
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        d().e(Lifecycle$Event.ON_RESUME);
    }

    @Override // android.app.Dialog
    public final void onStop() {
        f();
        f0 f0Var = (f0) c();
        f0Var.x();
        o9.e eVar = f0Var.f443s;
        if (eVar != null) {
            eVar.f0(false);
        }
    }

    @Override // android.app.Dialog
    public final void setContentView(int i9) {
        c().h(i9);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        c().k(charSequence);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        c().i(view);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c().j(view, layoutParams);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i9) {
        super.setTitle(i9);
        c().k(getContext().getString(i9));
    }
}
