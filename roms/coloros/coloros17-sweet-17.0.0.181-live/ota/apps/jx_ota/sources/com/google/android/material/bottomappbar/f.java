package com.google.android.material.bottomappbar;

import androidx.appcompat.widget.ActionMenuView;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActionMenuView f5349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5350b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ BottomAppBar d;

    public f(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i9, boolean z10) {
        this.d = bottomAppBar;
        this.f5349a = actionMenuView;
        this.f5350b = i9;
        this.c = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f5350b;
        boolean z10 = this.c;
        BottomAppBar bottomAppBar = this.d;
        ActionMenuView actionMenuView = this.f5349a;
        actionMenuView.setTranslationX(bottomAppBar.q(actionMenuView, i9, z10));
    }
}
