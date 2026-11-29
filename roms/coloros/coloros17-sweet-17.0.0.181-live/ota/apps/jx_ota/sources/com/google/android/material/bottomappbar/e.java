package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionMenuView;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActionMenuView f5347b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f5348e;

    public e(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i9, boolean z10) {
        this.f5348e = bottomAppBar;
        this.f5347b = actionMenuView;
        this.c = i9;
        this.d = z10;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f5346a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f5346a) {
            return;
        }
        BottomAppBar bottomAppBar = this.f5348e;
        bottomAppBar.getClass();
        bottomAppBar.w(this.f5347b, this.c, this.d, false);
    }
}
