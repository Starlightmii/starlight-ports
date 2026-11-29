package com.google.android.material.textfield;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f4857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f4858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CheckableImageButton f4859c;
    public final int d;

    public p(TextInputLayout textInputLayout, int i7) {
        this.f4857a = textInputLayout;
        this.f4858b = textInputLayout.getContext();
        this.f4859c = textInputLayout.getEndIconView();
        this.d = i7;
    }

    public abstract void a();

    public boolean b(int i7) {
        return true;
    }

    public void c(boolean z10) {
    }
}
