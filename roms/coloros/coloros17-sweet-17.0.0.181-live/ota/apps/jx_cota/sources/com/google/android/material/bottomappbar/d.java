package com.google.android.material.bottomappbar;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes.dex */
public final class d extends pa.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4265k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f4266l;

    public d(BottomAppBar bottomAppBar, int i7) {
        this.f4266l = bottomAppBar;
        this.f4265k = i7;
    }

    @Override // pa.d
    public final void n(FloatingActionButton floatingActionButton) {
        int i7 = BottomAppBar.f4237t;
        floatingActionButton.setTranslationX(this.f4266l.q(this.f4265k));
        floatingActionButton.k(new c(this), true);
    }
}
