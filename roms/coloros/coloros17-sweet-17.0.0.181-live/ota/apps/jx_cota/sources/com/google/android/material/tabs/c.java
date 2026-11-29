package com.google.android.material.tabs;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class c implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f4758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TabLayout.TabView f4759b;

    public c(TabLayout.TabView tabView, View view) {
        this.f4759b = tabView;
        this.f4758a = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i7, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        View view2 = this.f4758a;
        if (view2.getVisibility() == 0) {
            int i17 = TabLayout.TabView.f4742l;
            this.f4759b.c(view2);
        }
    }
}
