package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R$attr;

/* JADX INFO: loaded from: classes.dex */
public class n0 extends androidx.activity.k implements p {
    private w mDelegate;
    private final i0.h mKeyDispatcher;

    public n0(Context context, int i7) {
        int i10;
        if (i7 == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R$attr.dialogTheme, typedValue, true);
            i10 = typedValue.resourceId;
        } else {
            i10 = i7;
        }
        super(context, i10);
        this.mKeyDispatcher = new i0.h() { // from class: androidx.appcompat.app.m0
            @Override // i0.h
            public final boolean c(KeyEvent keyEvent) {
                return this.f401a.superDispatchKeyEvent(keyEvent);
            }
        };
        w delegate = getDelegate();
        if (i7 == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R$attr.dialogTheme, typedValue2, true);
            i7 = typedValue2.resourceId;
        }
        ((l0) delegate).R = i7;
        delegate.c();
    }

    @Override // androidx.activity.k, android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        l0 l0Var = (l0) getDelegate();
        l0Var.s();
        ((ViewGroup) l0Var.f398y.findViewById(R.id.content)).addView(view, layoutParams);
        l0Var.f384k.a(l0Var.j.getCallback());
    }

    public final void c() {
        androidx.lifecycle.p0.f(getWindow().getDecorView(), this);
        com.bumptech.glide.d.u(getWindow().getDecorView(), this);
        x1.j.m(getWindow().getDecorView(), this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        getDelegate().d();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        getWindow().getDecorView();
        i0.h hVar = this.mKeyDispatcher;
        if (hVar == null) {
            return false;
        }
        return hVar.c(keyEvent);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i7) {
        l0 l0Var = (l0) getDelegate();
        l0Var.s();
        return (T) l0Var.j.findViewById(i7);
    }

    public w getDelegate() {
        if (this.mDelegate == null) {
            u uVar = w.f427a;
            this.mDelegate = new l0(getContext(), getWindow(), this, this);
        }
        return this.mDelegate;
    }

    public c getSupportActionBar() {
        l0 l0Var = (l0) getDelegate();
        l0Var.w();
        return l0Var.f386m;
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        l0 l0Var = (l0) getDelegate();
        if (l0Var.f386m != null) {
            l0Var.w();
            l0Var.f386m.getClass();
            l0Var.x(0);
        }
    }

    @Override // androidx.activity.k, android.app.Dialog
    public void onCreate(Bundle bundle) {
        getDelegate().a();
        super.onCreate(bundle);
        getDelegate().c();
    }

    @Override // androidx.activity.k, android.app.Dialog
    public void onStop() {
        super.onStop();
        l0 l0Var = (l0) getDelegate();
        l0Var.w();
        w0 w0Var = l0Var.f386m;
        if (w0Var != null) {
            w0Var.f452u = false;
            g.j jVar = w0Var.f451t;
            if (jVar != null) {
                jVar.a();
            }
        }
    }

    @Override // androidx.appcompat.app.p
    public void onSupportActionModeFinished(g.b bVar) {
    }

    @Override // androidx.appcompat.app.p
    public void onSupportActionModeStarted(g.b bVar) {
    }

    @Override // androidx.appcompat.app.p
    public g.b onWindowStartingSupportActionMode(g.a aVar) {
        return null;
    }

    @Override // androidx.activity.k, android.app.Dialog
    public void setContentView(int i7) {
        c();
        getDelegate().g(i7);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        getDelegate().j(charSequence);
    }

    public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean supportRequestWindowFeature(int i7) {
        return getDelegate().f(i7);
    }

    @Override // androidx.activity.k, android.app.Dialog
    public void setContentView(View view) {
        c();
        getDelegate().h(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i7) {
        super.setTitle(i7);
        getDelegate().j(getContext().getString(i7));
    }

    @Override // androidx.activity.k, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        getDelegate().i(view, layoutParams);
    }
}
