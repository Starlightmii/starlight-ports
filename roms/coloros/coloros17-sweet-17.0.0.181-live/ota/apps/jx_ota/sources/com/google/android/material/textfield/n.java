package com.google.android.material.textfield;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f5845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f5846b;
    public final CheckableImageButton c;
    public final int d;

    public n(TextInputLayout textInputLayout, int i9) {
        this.f5845a = textInputLayout;
        this.f5846b = textInputLayout.getContext();
        this.c = textInputLayout.getEndIconView();
        this.d = i9;
    }

    public abstract void a();

    public boolean b(int i9) {
        return true;
    }

    public void c(boolean z10) {
    }
}
