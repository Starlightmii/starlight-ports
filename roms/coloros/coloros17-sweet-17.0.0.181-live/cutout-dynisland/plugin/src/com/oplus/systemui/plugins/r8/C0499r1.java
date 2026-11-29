package com.oplus.systemui.plugins.r8;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.r1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0499r1 {
    public final TextView a;
    public final Wg b;

    public C0499r1(TextView textView) {
        this.a = textView;
        this.b = new Wg(textView);
    }

    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return ((AbstractC0324kl) this.b.c).s(inputFilterArr);
    }

    public final void b(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = this.a.getContext().obtainStyledAttributes(attributeSet, AbstractC0239hj.i, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            d(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void c(boolean z) {
        ((AbstractC0324kl) this.b.c).L(z);
    }

    public final void d(boolean z) {
        ((AbstractC0324kl) this.b.c).M(z);
    }
}
