package com.google.android.material.textfield;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f5879b;

    public /* synthetic */ s(TextInputLayout textInputLayout, int i9) {
        this.f5878a = i9;
        this.f5879b = textInputLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5878a) {
            case 0:
                TextInputLayout textInputLayout = this.f5879b;
                textInputLayout.f5789k0.performClick();
                textInputLayout.f5789k0.jumpDrawablesToCurrentState();
                break;
            default:
                this.f5879b.f5777e.requestLayout();
                break;
        }
    }
}
