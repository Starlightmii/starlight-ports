package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.ListPopupWindow;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class v2 extends ListPopupWindow implements w2 {
    public s2 A;
    public final Rect B;
    public int C;
    public final /* synthetic */ AppCompatSpinner D;
    public CharSequence z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(AppCompatSpinner appCompatSpinner, Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.D = appCompatSpinner;
        this.B = new Rect();
        this.o = appCompatSpinner;
        this.x = true;
        this.y.setFocusable(true);
        t2 t2Var = new t2();
        t2Var.a = this;
        VarHandle.storeStoreFence();
        this.p = t2Var;
    }

    @Override // defpackage.w2
    public final void f(CharSequence charSequence) {
        this.z = charSequence;
    }

    @Override // defpackage.w2
    public final void j(int i) {
        this.C = i;
    }

    @Override // defpackage.w2
    public final void l(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        PopupWindow popupWindow = this.y;
        boolean zIsShowing = popupWindow.isShowing();
        q();
        int i3 = 2;
        popupWindow.setInputMethodMode(2);
        d();
        j6 j6Var = this.c;
        j6Var.setChoiceMode(1);
        j6Var.setTextDirection(i);
        j6Var.setTextAlignment(i2);
        AppCompatSpinner appCompatSpinner = this.D;
        int selectedItemPosition = appCompatSpinner.getSelectedItemPosition();
        j6 j6Var2 = this.c;
        if (popupWindow.isShowing() && j6Var2 != null) {
            j6Var2.i = false;
            j6Var2.setSelection(selectedItemPosition);
            if (j6Var2.getChoiceMode() != 0) {
                j6Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = appCompatSpinner.getViewTreeObserver()) == null) {
            return;
        }
        e1 e1Var = new e1(i3);
        e1Var.b = this;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnGlobalLayoutListener(e1Var);
        u2 u2Var = new u2();
        u2Var.b = this;
        u2Var.a = e1Var;
        VarHandle.storeStoreFence();
        popupWindow.setOnDismissListener(u2Var);
    }

    @Override // defpackage.w2
    public final CharSequence n() {
        return this.z;
    }

    @Override // androidx.appcompat.widget.ListPopupWindow, defpackage.w2
    public final void o(ListAdapter listAdapter) {
        super.o(listAdapter);
        this.A = (s2) listAdapter;
    }

    public final void q() {
        int i;
        PopupWindow popupWindow = this.y;
        Drawable background = popupWindow.getBackground();
        AppCompatSpinner appCompatSpinner = this.D;
        Rect rect = appCompatSpinner.h;
        if (background != null) {
            background.getPadding(rect);
            i = wg.a(appCompatSpinner) ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = appCompatSpinner.getPaddingLeft();
        int paddingRight = appCompatSpinner.getPaddingRight();
        int width = appCompatSpinner.getWidth();
        int i2 = appCompatSpinner.g;
        if (i2 == -2) {
            int iA = appCompatSpinner.a(this.A, popupWindow.getBackground());
            int i3 = (appCompatSpinner.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (iA > i3) {
                iA = i3;
            }
            p(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            p((width - paddingLeft) - paddingRight);
        } else {
            p(i2);
        }
        this.f = wg.a(appCompatSpinner) ? (((width - paddingRight) - this.e) - this.C) + i : paddingLeft + this.C + i;
    }
}
