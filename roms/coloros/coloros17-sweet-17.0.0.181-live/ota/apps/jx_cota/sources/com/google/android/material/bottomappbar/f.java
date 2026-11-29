package com.google.android.material.bottomappbar;

import androidx.appcompat.widget.ActionMenuView;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActionMenuView f4271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f4273c;
    public final /* synthetic */ BottomAppBar d;

    public f(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i7, boolean z10) {
        this.d = bottomAppBar;
        this.f4271a = actionMenuView;
        this.f4272b = i7;
        this.f4273c = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i7 = this.f4272b;
        boolean z10 = this.f4273c;
        BottomAppBar bottomAppBar = this.d;
        ActionMenuView actionMenuView = this.f4271a;
        actionMenuView.setTranslationX(bottomAppBar.p(actionMenuView, i7, z10));
    }
}
