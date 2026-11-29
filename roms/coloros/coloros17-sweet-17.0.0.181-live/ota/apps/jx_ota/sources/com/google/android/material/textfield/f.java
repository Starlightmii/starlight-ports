package com.google.android.material.textfield;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class f extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5824e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(TextInputLayout textInputLayout, int i9, int i10) {
        super(textInputLayout, i9);
        this.f5824e = i10;
    }

    @Override // com.google.android.material.textfield.n
    public final void a() {
        switch (this.f5824e) {
            case 0:
                int i9 = this.d;
                TextInputLayout textInputLayout = this.f5845a;
                textInputLayout.setEndIconDrawable(i9);
                textInputLayout.setEndIconOnClickListener(null);
                textInputLayout.setEndIconOnLongClickListener(null);
                break;
            default:
                TextInputLayout textInputLayout2 = this.f5845a;
                textInputLayout2.setEndIconOnClickListener(null);
                textInputLayout2.setEndIconDrawable((Drawable) null);
                textInputLayout2.setEndIconContentDescription((CharSequence) null);
                break;
        }
    }
}
