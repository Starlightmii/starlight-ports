package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class s0 extends d2 implements u0 {
    public p0 A;
    public final Rect B;
    public int C;
    public final /* synthetic */ AppCompatSpinner D;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public CharSequence f858z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(AppCompatSpinner appCompatSpinner, Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7, 0);
        this.D = appCompatSpinner;
        this.B = new Rect();
        this.f696o = appCompatSpinner;
        this.f705x = true;
        this.f706y.setFocusable(true);
        this.f697p = new q0(0, this);
    }

    @Override // androidx.appcompat.widget.u0
    public final void c(CharSequence charSequence) {
        this.f858z = charSequence;
    }

    @Override // androidx.appcompat.widget.u0
    public final void f(int i7) {
        this.C = i7;
    }

    @Override // androidx.appcompat.widget.u0
    public final void h(int i7, int i10) {
        ViewTreeObserver viewTreeObserver;
        j0 j0Var = this.f706y;
        boolean zIsShowing = j0Var.isShowing();
        n();
        this.f706y.setInputMethodMode(2);
        show();
        r1 r1Var = this.f686c;
        r1Var.setChoiceMode(1);
        r1Var.setTextDirection(i7);
        r1Var.setTextAlignment(i10);
        AppCompatSpinner appCompatSpinner = this.D;
        int selectedItemPosition = appCompatSpinner.getSelectedItemPosition();
        r1 r1Var2 = this.f686c;
        if (j0Var.isShowing() && r1Var2 != null) {
            r1Var2.setListSelectionHidden(false);
            r1Var2.setSelection(selectedItemPosition);
            if (r1Var2.getChoiceMode() != 0) {
                r1Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = appCompatSpinner.getViewTreeObserver()) == null) {
            return;
        }
        y yVar = new y(2, this);
        viewTreeObserver.addOnGlobalLayoutListener(yVar);
        this.f706y.setOnDismissListener(new r0(this, yVar));
    }

    @Override // androidx.appcompat.widget.u0
    public final CharSequence j() {
        return this.f858z;
    }

    @Override // androidx.appcompat.widget.d2, androidx.appcompat.widget.u0
    public final void k(ListAdapter listAdapter) {
        super.k(listAdapter);
        this.A = (p0) listAdapter;
    }

    public final void n() {
        int i7;
        j0 j0Var = this.f706y;
        Drawable background = j0Var.getBackground();
        AppCompatSpinner appCompatSpinner = this.D;
        Rect rect = appCompatSpinner.f556h;
        if (background != null) {
            background.getPadding(rect);
            i7 = appCompatSpinner.getLayoutDirection() == 1 ? rect.right : -rect.left;
        } else {
            i7 = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = appCompatSpinner.getPaddingLeft();
        int paddingRight = appCompatSpinner.getPaddingRight();
        int width = appCompatSpinner.getWidth();
        int i10 = appCompatSpinner.f555g;
        if (i10 == -2) {
            int iA = appCompatSpinner.a(this.A, j0Var.getBackground());
            int i11 = (appCompatSpinner.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (iA > i11) {
                iA = i11;
            }
            m(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i10 == -1) {
            m((width - paddingLeft) - paddingRight);
        } else {
            m(i10);
        }
        this.f688f = appCompatSpinner.getLayoutDirection() == 1 ? (((width - paddingRight) - this.f687e) - this.C) + i7 : paddingLeft + this.C + i7;
    }
}
