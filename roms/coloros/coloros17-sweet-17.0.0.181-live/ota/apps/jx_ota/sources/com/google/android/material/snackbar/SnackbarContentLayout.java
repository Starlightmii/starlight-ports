package com.google.android.material.snackbar;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.f0;
import androidx.core.view.t0;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f5721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Button f5722b;
    public int c;

    public SnackbarContentLayout(Context context) {
        this(context, null);
    }

    public final boolean a(int i9, int i10, int i11) {
        boolean z10;
        if (i9 != getOrientation()) {
            setOrientation(i9);
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f5721a.getPaddingTop() == i10 && this.f5721a.getPaddingBottom() == i11) {
            return z10;
        }
        TextView textView = this.f5721a;
        WeakHashMap weakHashMap = t0.f1408a;
        if (f0.g(textView)) {
            f0.k(textView, f0.f(textView), i10, f0.e(textView), i11);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i10, textView.getPaddingRight(), i11);
        return true;
    }

    public Button getActionView() {
        return this.f5722b;
    }

    public TextView getMessageView() {
        return this.f5721a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f5721a = (TextView) findViewById(R$id.snackbar_text);
        this.f5722b = (Button) findViewById(R$id.snackbar_action);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.design_snackbar_padding_vertical);
        boolean z10 = this.f5721a.getLayout().getLineCount() > 1;
        if (!z10 || this.c <= 0 || this.f5722b.getMeasuredWidth() <= this.c) {
            if (!z10) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!a(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!a(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i9, i10);
    }

    public void setMaxInlineActionWidth(int i9) {
        this.c = i9;
    }

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
