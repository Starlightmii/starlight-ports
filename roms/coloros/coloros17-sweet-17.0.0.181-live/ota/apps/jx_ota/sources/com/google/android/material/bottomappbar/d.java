package com.google.android.material.bottomappbar;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes.dex */
public final class d extends hg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f5345b;

    public d(BottomAppBar bottomAppBar, int i9) {
        this.f5345b = bottomAppBar;
        this.f5344a = i9;
    }

    @Override // hg.c
    public final void J(FloatingActionButton floatingActionButton) {
        int i9 = BottomAppBar.f5317z;
        floatingActionButton.setTranslationX(this.f5345b.r(this.f5344a));
        floatingActionButton.l(new c(this), true);
    }
}
