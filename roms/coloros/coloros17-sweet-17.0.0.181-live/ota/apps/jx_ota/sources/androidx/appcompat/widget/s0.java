package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class s0 extends d2 implements u0 {
    public CharSequence F;
    public p0 G;
    public final Rect H;
    public int I;
    public final /* synthetic */ AppCompatSpinner J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(AppCompatSpinner appCompatSpinner, Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9, 0);
        this.J = appCompatSpinner;
        this.H = new Rect();
        this.f739u = appCompatSpinner;
        this.D = true;
        this.E.setFocusable(true);
        this.f740v = new q0(this, 0);
    }

    @Override // androidx.appcompat.widget.u0
    public final void c(CharSequence charSequence) {
        this.F = charSequence;
    }

    @Override // androidx.appcompat.widget.u0
    public final void f(int i9) {
        this.I = i9;
    }

    @Override // androidx.appcompat.widget.u0
    public final void h(int i9, int i10) {
        ViewTreeObserver viewTreeObserver;
        h0 h0Var = this.E;
        boolean zIsShowing = h0Var.isShowing();
        n();
        this.E.setInputMethodMode(2);
        show();
        r1 r1Var = this.c;
        r1Var.setChoiceMode(1);
        m0.d(r1Var, i9);
        m0.c(r1Var, i10);
        AppCompatSpinner appCompatSpinner = this.J;
        int selectedItemPosition = appCompatSpinner.getSelectedItemPosition();
        r1 r1Var2 = this.c;
        if (h0Var.isShowing() && r1Var2 != null) {
            r1Var2.setListSelectionHidden(false);
            r1Var2.setSelection(selectedItemPosition);
            if (r1Var2.getChoiceMode() != 0) {
                r1Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = appCompatSpinner.getViewTreeObserver()) == null) {
            return;
        }
        w wVar = new w(this, 2);
        viewTreeObserver.addOnGlobalLayoutListener(wVar);
        this.E.setOnDismissListener(new r0(this, wVar));
    }

    @Override // androidx.appcompat.widget.u0
    public final CharSequence j() {
        return this.F;
    }

    @Override // androidx.appcompat.widget.d2, androidx.appcompat.widget.u0
    public final void k(ListAdapter listAdapter) {
        super.k(listAdapter);
        this.G = (p0) listAdapter;
    }

    public final void n() {
        int i9;
        h0 h0Var = this.E;
        Drawable background = h0Var.getBackground();
        AppCompatSpinner appCompatSpinner = this.J;
        if (background != null) {
            background.getPadding(appCompatSpinner.f620h);
            boolean zA = c4.a(appCompatSpinner);
            Rect rect = appCompatSpinner.f620h;
            i9 = zA ? rect.right : -rect.left;
        } else {
            Rect rect2 = appCompatSpinner.f620h;
            rect2.right = 0;
            rect2.left = 0;
            i9 = 0;
        }
        int paddingLeft = appCompatSpinner.getPaddingLeft();
        int paddingRight = appCompatSpinner.getPaddingRight();
        int width = appCompatSpinner.getWidth();
        int i10 = appCompatSpinner.f619g;
        if (i10 == -2) {
            int iA = appCompatSpinner.a(this.G, h0Var.getBackground());
            int i11 = appCompatSpinner.getContext().getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = appCompatSpinner.f620h;
            int i12 = (i11 - rect3.left) - rect3.right;
            if (iA > i12) {
                iA = i12;
            }
            m(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i10 == -1) {
            m((width - paddingLeft) - paddingRight);
        } else {
            m(i10);
        }
        this.f730f = c4.a(appCompatSpinner) ? (((width - paddingRight) - this.f729e) - this.I) + i9 : paddingLeft + this.I + i9;
    }
}
