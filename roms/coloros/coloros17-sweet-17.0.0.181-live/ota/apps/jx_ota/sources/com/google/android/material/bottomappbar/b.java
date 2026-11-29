package com.google.android.material.bottomappbar;

import android.animation.AnimatorSet;
import android.view.View;
import androidx.core.view.n1;
import com.google.android.material.internal.ViewUtils;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ViewUtils.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f5342a;

    public b(BottomAppBar bottomAppBar) {
        this.f5342a = bottomAppBar;
    }

    @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
    public final n1 onApplyWindowInsets(View view, n1 n1Var, ViewUtils.RelativePadding relativePadding) {
        boolean z10;
        BottomAppBar bottomAppBar = this.f5342a;
        if (bottomAppBar.f5324i) {
            bottomAppBar.f5330u = n1Var.a();
        }
        boolean z11 = false;
        if (bottomAppBar.f5325j) {
            z10 = bottomAppBar.f5332w != n1Var.b();
            bottomAppBar.f5332w = n1Var.b();
        } else {
            z10 = false;
        }
        if (bottomAppBar.f5326p) {
            boolean z12 = bottomAppBar.f5331v != n1Var.c();
            bottomAppBar.f5331v = n1Var.c();
            z11 = z12;
        }
        if (z10 || z11) {
            AnimatorSet animatorSet = bottomAppBar.f5320e;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = bottomAppBar.d;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            bottomAppBar.u();
            bottomAppBar.t();
        }
        return n1Var;
    }
}
