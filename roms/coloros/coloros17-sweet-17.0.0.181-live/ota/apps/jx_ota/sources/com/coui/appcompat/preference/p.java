package com.coui.appcompat.preference;

import android.view.View;
import androidx.preference.c0;

/* JADX INFO: loaded from: classes.dex */
public final class p implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f4326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUIMenuPreference f4327b;

    public p(COUIMenuPreference cOUIMenuPreference, c0 c0Var) {
        this.f4327b = cOUIMenuPreference;
        this.f4326a = c0Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f4326a.itemView.removeOnAttachStateChangeListener(this);
        COUIMenuPreference cOUIMenuPreference = this.f4327b;
        com.coui.appcompat.poplist.d dVar = cOUIMenuPreference.D0;
        if (dVar == null || !((com.coui.appcompat.poplist.m) dVar.c).isShowing()) {
            return;
        }
        ((com.coui.appcompat.poplist.m) cOUIMenuPreference.D0.c).dismiss();
    }
}
