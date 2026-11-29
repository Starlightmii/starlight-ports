package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes.dex */
public final class a extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f4262b;

    public /* synthetic */ a(BottomAppBar bottomAppBar, int i7) {
        this.f4261a = i7;
        this.f4262b = bottomAppBar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        BottomAppBar bottomAppBar = this.f4262b;
        switch (this.f4261a) {
            case 1:
                int i7 = BottomAppBar.f4237t;
                bottomAppBar.d = null;
                break;
            case 2:
                int i10 = BottomAppBar.f4237t;
                bottomAppBar.getClass();
                bottomAppBar.f4247l = false;
                bottomAppBar.f4241e = null;
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        BottomAppBar bottomAppBar = this.f4262b;
        switch (this.f4261a) {
            case 0:
                if (!bottomAppBar.f4247l) {
                    bottomAppBar.r(bottomAppBar.f4242f, bottomAppBar.f4248m);
                }
                break;
            case 1:
                int i7 = BottomAppBar.f4237t;
                break;
            case 2:
                int i10 = BottomAppBar.f4237t;
                bottomAppBar.getClass();
                break;
            default:
                bottomAppBar.f4253r.onAnimationStart(animator);
                View viewO = bottomAppBar.o();
                FloatingActionButton floatingActionButton = viewO instanceof FloatingActionButton ? (FloatingActionButton) viewO : null;
                if (floatingActionButton != null) {
                    floatingActionButton.setTranslationX(bottomAppBar.getFabTranslationX());
                }
                break;
        }
    }
}
