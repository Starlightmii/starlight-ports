package com.google.android.material.textfield;

/* JADX INFO: loaded from: classes.dex */
public final class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f4895b;

    public /* synthetic */ v(TextInputLayout textInputLayout, int i7) {
        this.f4894a = i7;
        this.f4895b = textInputLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4894a) {
            case 0:
                TextInputLayout textInputLayout = this.f4895b;
                textInputLayout.f4773e0.performClick();
                textInputLayout.f4773e0.jumpDrawablesToCurrentState();
                break;
            default:
                this.f4895b.f4772e.requestLayout();
                break;
        }
    }
}
