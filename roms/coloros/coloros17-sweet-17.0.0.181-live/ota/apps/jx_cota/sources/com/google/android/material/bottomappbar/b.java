package com.google.android.material.bottomappbar;

import android.animation.AnimatorSet;
import android.view.View;
import com.google.android.material.internal.ViewUtils;
import i0.i1;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ViewUtils.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f4263a;

    public b(BottomAppBar bottomAppBar) {
        this.f4263a = bottomAppBar;
    }

    @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
    public final i1 onApplyWindowInsets(View view, i1 i1Var, ViewUtils.RelativePadding relativePadding) {
        boolean z10;
        BottomAppBar bottomAppBar = this.f4263a;
        if (bottomAppBar.f4245i) {
            bottomAppBar.f4250o = i1Var.a();
        }
        boolean z11 = false;
        if (bottomAppBar.j) {
            z10 = bottomAppBar.f4252q != i1Var.b();
            bottomAppBar.f4252q = i1Var.b();
        } else {
            z10 = false;
        }
        if (bottomAppBar.f4246k) {
            boolean z12 = bottomAppBar.f4251p != i1Var.c();
            bottomAppBar.f4251p = i1Var.c();
            z11 = z12;
        }
        if (!z10 && !z11) {
            return i1Var;
        }
        AnimatorSet animatorSet = bottomAppBar.f4241e;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = bottomAppBar.d;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        bottomAppBar.t();
        bottomAppBar.s();
        return i1Var;
    }
}
