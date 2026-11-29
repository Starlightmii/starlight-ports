package com.google.android.material.snackbar;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import i0.o0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f4709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Button f4710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4711c;

    public SnackbarContentLayout(Context context) {
        this(context, null);
    }

    public final boolean a(int i7, int i10, int i11) {
        boolean z10;
        if (i7 != getOrientation()) {
            setOrientation(i7);
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f4709a.getPaddingTop() == i10 && this.f4709a.getPaddingBottom() == i11) {
            return z10;
        }
        TextView textView = this.f4709a;
        WeakHashMap weakHashMap = o0.f6329a;
        if (textView.isPaddingRelative()) {
            textView.setPaddingRelative(textView.getPaddingStart(), i10, textView.getPaddingEnd(), i11);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i10, textView.getPaddingRight(), i11);
        return true;
    }

    public Button getActionView() {
        return this.f4710b;
    }

    public TextView getMessageView() {
        return this.f4709a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f4709a = (TextView) findViewById(R$id.snackbar_text);
        this.f4710b = (Button) findViewById(R$id.snackbar_action);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        super.onMeasure(i7, i10);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.design_snackbar_padding_vertical);
        boolean z10 = this.f4709a.getLayout().getLineCount() > 1;
        if (!z10 || this.f4711c <= 0 || this.f4710b.getMeasuredWidth() <= this.f4711c) {
            if (!z10) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!a(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!a(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i7, i10);
    }

    public void setMaxInlineActionWidth(int i7) {
        this.f4711c = i7;
    }

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
