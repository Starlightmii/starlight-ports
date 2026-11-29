package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class j2 extends Dialog implements v1 {
    public h2 a;
    public i2 b;

    public final x1 a() {
        if (this.a == null) {
            r3 r3Var = x1.a;
            this.a = new h2(getContext(), getWindow(), this, this);
        }
        return this.a;
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        h2 h2Var = (h2) a();
        h2Var.p();
        ((ViewGroup) h2Var.t.findViewById(R.id.content)).addView(view, layoutParams);
        h2Var.f.a.onContentChanged();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        h2 h2Var = (h2) a();
        if (h2Var.c instanceof Activity) {
            synchronized (x1.b) {
                x1.e(h2Var);
            }
        }
        if (h2Var.R) {
            h2Var.e.getDecorView().removeCallbacks(h2Var.T);
        }
        h2Var.J = false;
        h2Var.K = true;
        if (h2Var.L != -100) {
            Object obj = h2Var.c;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                h2.Y.put(h2Var.c.getClass().getName(), Integer.valueOf(h2Var.L));
            } else {
                h2.Y.remove(h2Var.c.getClass().getName());
            }
        } else {
            h2.Y.remove(h2Var.c.getClass().getName());
        }
        c2 c2Var = h2Var.P;
        if (c2Var != null) {
            c2Var.a();
        }
        c2 c2Var2 = h2Var.Q;
        if (c2Var2 != null) {
            c2Var2.a();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        getWindow().getDecorView();
        i2 i2Var = this.b;
        if (i2Var == null) {
            return false;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        h2 h2Var = (h2) a();
        h2Var.p();
        return h2Var.e.findViewById(i);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        h2 h2Var = (h2) a();
        h2Var.t();
        h2Var.u(0);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        a().a();
        super.onCreate(bundle);
        a().d();
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        h2 h2Var = (h2) a();
        h2Var.J = false;
        h2Var.t();
        ah ahVar = h2Var.g;
        if (ahVar != null) {
            ahVar.t = false;
            ug ugVar = ahVar.s;
            if (ugVar != null) {
                ugVar.a();
            }
        }
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        h2 h2Var = (h2) a();
        h2Var.p();
        ViewGroup viewGroup = (ViewGroup) h2Var.t.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        h2Var.f.a.onContentChanged();
    }

    @Override // android.app.Dialog
    public final void setTitle(int i) {
        super.setTitle(i);
        a().h(getContext().getString(i));
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        a().h(charSequence);
    }

    @Override // android.app.Dialog
    public final void setContentView(int i) {
        a().g(i);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        h2 h2Var = (h2) a();
        h2Var.p();
        ViewGroup viewGroup = (ViewGroup) h2Var.t.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        h2Var.f.a.onContentChanged();
    }
}
