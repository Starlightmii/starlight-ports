package com.google.android.material.tabs;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class c implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f5764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TabLayout.TabView f5765b;

    public c(TabLayout.TabView tabView, View view) {
        this.f5765b = tabView;
        this.f5764a = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        View view2 = this.f5764a;
        if (view2.getVisibility() == 0) {
            int i17 = TabLayout.TabView.f5748r;
            this.f5765b.c(view2);
        }
    }
}
