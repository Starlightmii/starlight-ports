package com.oplus.systemui.plugins.r8;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class J9 extends AbstractC0324kl {
    public final I9 w;

    public J9(TextView textView) {
        this.w = new I9(textView);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0324kl
    public final boolean A() {
        return this.w.y;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0324kl
    public final void L(boolean z) {
        if (C0675x9.j != null) {
            this.w.L(z);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0324kl
    public final void M(boolean z) {
        boolean z2 = C0675x9.j != null;
        I9 i9 = this.w;
        if (z2) {
            i9.M(z);
        } else {
            i9.y = z;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0324kl
    public final TransformationMethod Q(TransformationMethod transformationMethod) {
        return !(C0675x9.j != null) ? transformationMethod : this.w.Q(transformationMethod);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0324kl
    public final InputFilter[] s(InputFilter[] inputFilterArr) {
        return !(C0675x9.j != null) ? inputFilterArr : this.w.s(inputFilterArr);
    }
}
