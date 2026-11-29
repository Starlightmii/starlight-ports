package com.google.android.material.textfield;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class h extends p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4836e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(TextInputLayout textInputLayout, int i7, int i10) {
        super(textInputLayout, i7);
        this.f4836e = i10;
    }

    @Override // com.google.android.material.textfield.p
    public final void a() {
        switch (this.f4836e) {
            case 0:
                int i7 = this.d;
                TextInputLayout textInputLayout = this.f4857a;
                textInputLayout.setEndIconDrawable(i7);
                textInputLayout.setEndIconOnClickListener(null);
                textInputLayout.setEndIconOnLongClickListener(null);
                break;
            default:
                TextInputLayout textInputLayout2 = this.f4857a;
                textInputLayout2.setEndIconOnClickListener(null);
                textInputLayout2.setEndIconDrawable((Drawable) null);
                textInputLayout2.setEndIconContentDescription((CharSequence) null);
                break;
        }
    }
}
