package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import com.oplus.systemui.plugins.R;

/* JADX INFO: loaded from: classes2.dex */
public final class L1 extends Je implements O1 {
    public CharSequence A;
    public I1 B;
    public final Rect C;
    public int D;
    public final /* synthetic */ P1 E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L1(P1 p1, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle);
        this.E = p1;
        this.C = new Rect();
        this.p = p1;
        this.y = true;
        this.z.setFocusable(true);
        this.q = new J1(0, this);
    }

    @Override // com.oplus.systemui.plugins.r8.O1
    public final void g(CharSequence charSequence) {
        this.A = charSequence;
    }

    @Override // com.oplus.systemui.plugins.r8.O1
    public final void j(int i) {
        this.D = i;
    }

    @Override // com.oplus.systemui.plugins.r8.O1
    public final void l(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        C0639w1 c0639w1 = this.z;
        boolean zIsShowing = c0639w1.isShowing();
        s();
        this.z.setInputMethodMode(2);
        d();
        C0340l9 c0340l9 = this.d;
        c0340l9.setChoiceMode(1);
        F1.d(c0340l9, i);
        F1.c(c0340l9, i2);
        P1 p1 = this.E;
        int selectedItemPosition = p1.getSelectedItemPosition();
        C0340l9 c0340l10 = this.d;
        if (c0639w1.isShowing() && c0340l10 != null) {
            c0340l10.setListSelectionHidden(false);
            c0340l10.setSelection(selectedItemPosition);
            if (c0340l10.getChoiceMode() != 0) {
                c0340l10.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = p1.getViewTreeObserver()) == null) {
            return;
        }
        D1 d1 = new D1(1, this);
        viewTreeObserver.addOnGlobalLayoutListener(d1);
        this.z.setOnDismissListener(new K1(this, d1));
    }

    @Override // com.oplus.systemui.plugins.r8.O1
    public final CharSequence p() {
        return this.A;
    }

    @Override // com.oplus.systemui.plugins.r8.Je, com.oplus.systemui.plugins.r8.O1
    public final void q(ListAdapter listAdapter) {
        super.q(listAdapter);
        this.B = (I1) listAdapter;
    }

    public final void s() {
        int i;
        C0639w1 c0639w1 = this.z;
        Drawable background = c0639w1.getBackground();
        P1 p1 = this.E;
        if (background != null) {
            background.getPadding(p1.i);
            boolean zA = AbstractC0664wq.a(p1);
            Rect rect = p1.i;
            i = zA ? rect.right : -rect.left;
        } else {
            Rect rect2 = p1.i;
            rect2.right = 0;
            rect2.left = 0;
            i = 0;
        }
        int paddingLeft = p1.getPaddingLeft();
        int paddingRight = p1.getPaddingRight();
        int width = p1.getWidth();
        int i2 = p1.h;
        if (i2 == -2) {
            int iA = p1.a(this.B, c0639w1.getBackground());
            int i3 = p1.getContext().getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = p1.i;
            int i4 = (i3 - rect3.left) - rect3.right;
            if (iA > i4) {
                iA = i4;
            }
            r(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i2);
        }
        this.g = AbstractC0664wq.a(p1) ? (((width - paddingRight) - this.f) - this.D) + i : paddingLeft + this.D + i;
    }
}
