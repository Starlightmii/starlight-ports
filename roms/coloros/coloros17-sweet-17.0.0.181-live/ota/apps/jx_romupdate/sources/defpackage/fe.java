package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.oplus.romupdate.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class fe extends ia implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public Context b;
    public ba c;
    public y9 d;
    public boolean e;
    public int f;
    public int g;
    public ma h;
    public e1 i;
    public q4 j;
    public PopupWindow.OnDismissListener k;
    public View l;
    public View m;
    public na n;
    public ViewTreeObserver o;
    public boolean p;
    public boolean q;
    public int r;
    public int s;
    public boolean t;

    @Override // defpackage.oa
    public final void a(ba baVar, boolean z) {
        if (baVar != this.c) {
            return;
        }
        dismiss();
        na naVar = this.n;
        if (naVar != null) {
            naVar.a(baVar, z);
        }
    }

    @Override // defpackage.xd
    public final boolean b() {
        return !this.p && this.h.y.isShowing();
    }

    @Override // defpackage.xd
    public final void d() {
        View view;
        ba baVar = this.c;
        Context context = this.b;
        y9 y9Var = this.d;
        ma maVar = this.h;
        if (b()) {
            return;
        }
        if (this.p || (view = this.l) == null) {
            k3.k("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.m = view;
        PopupWindow popupWindow = maVar.y;
        PopupWindow popupWindow2 = maVar.y;
        popupWindow.setOnDismissListener(this);
        maVar.p = this;
        maVar.x = true;
        popupWindow2.setFocusable(true);
        View view2 = this.m;
        boolean z = this.o == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.o = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.i);
        }
        view2.addOnAttachStateChangeListener(this.j);
        maVar.o = view2;
        maVar.l = this.s;
        if (!this.q) {
            this.r = ia.m(y9Var, context, this.f);
            this.q = true;
        }
        maVar.p(this.r);
        popupWindow2.setInputMethodMode(2);
        Rect rect = this.a;
        maVar.w = rect != null ? new Rect(rect) : null;
        maVar.d();
        j6 j6Var = maVar.c;
        j6Var.setOnKeyListener(this);
        if (this.t && baVar.m != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) j6Var, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            if (textView != null) {
                textView.setText(baVar.m);
            }
            frameLayout.setEnabled(false);
            j6Var.addHeaderView(frameLayout, null, false);
        }
        maVar.o(y9Var);
        maVar.d();
    }

    @Override // defpackage.xd
    public final void dismiss() {
        if (b()) {
            this.h.dismiss();
        }
    }

    @Override // defpackage.oa
    public final void e(na naVar) {
        this.n = naVar;
    }

    @Override // defpackage.oa
    public final void g() {
        this.q = false;
        y9 y9Var = this.d;
        if (y9Var != null) {
            y9Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.xd
    public final j6 h() {
        return this.h.c;
    }

    @Override // defpackage.oa
    public final boolean j(ie ieVar) {
        boolean z;
        if (ieVar.hasVisibleItems()) {
            ka kaVar = new ka(this.b, ieVar, this.m, this.e, this.g, 0);
            na naVar = this.n;
            kaVar.h = naVar;
            ia iaVar = kaVar.i;
            if (iaVar != null) {
                iaVar.e(naVar);
            }
            int size = ieVar.f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = ieVar.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            kaVar.g = z;
            ia iaVar2 = kaVar.i;
            if (iaVar2 != null) {
                iaVar2.o(z);
            }
            kaVar.j = this.k;
            this.k = null;
            this.c.c(false);
            ma maVar = this.h;
            int width = maVar.f;
            int iM = maVar.m();
            int i2 = this.s;
            View view = this.l;
            WeakHashMap weakHashMap = ng.a;
            if ((Gravity.getAbsoluteGravity(i2, view.getLayoutDirection()) & 7) == 5) {
                width += this.l.getWidth();
            }
            if (!kaVar.b()) {
                if (kaVar.e != null) {
                    kaVar.d(width, iM, true, true);
                }
            }
            na naVar2 = this.n;
            if (naVar2 != null) {
                naVar2.e(ieVar);
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.oa
    public final boolean k() {
        return false;
    }

    @Override // defpackage.ia
    public final void l(ba baVar) {
    }

    @Override // defpackage.ia
    public final void n(View view) {
        this.l = view;
    }

    @Override // defpackage.ia
    public final void o(boolean z) {
        this.d.c = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.p = true;
        this.c.c(true);
        ViewTreeObserver viewTreeObserver = this.o;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.o = this.m.getViewTreeObserver();
            }
            this.o.removeGlobalOnLayoutListener(this.i);
            this.o = null;
        }
        this.m.removeOnAttachStateChangeListener(this.j);
        PopupWindow.OnDismissListener onDismissListener = this.k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.ia
    public final void p(int i) {
        this.s = i;
    }

    @Override // defpackage.ia
    public final void q(int i) {
        this.h.f = i;
    }

    @Override // defpackage.ia
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.k = onDismissListener;
    }

    @Override // defpackage.ia
    public final void s(boolean z) {
        this.t = z;
    }

    @Override // defpackage.ia
    public final void t(int i) {
        this.h.i(i);
    }
}
