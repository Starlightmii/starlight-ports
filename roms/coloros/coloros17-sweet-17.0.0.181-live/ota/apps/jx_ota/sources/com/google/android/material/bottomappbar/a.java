package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes.dex */
public final class a extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f5341b;

    public /* synthetic */ a(BottomAppBar bottomAppBar, int i9) {
        this.f5340a = i9;
        this.f5341b = bottomAppBar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        BottomAppBar bottomAppBar = this.f5341b;
        switch (this.f5340a) {
            case 1:
                int i9 = BottomAppBar.f5317z;
                bottomAppBar.getClass();
                bottomAppBar.d = null;
                break;
            case 2:
                int i10 = BottomAppBar.f5317z;
                bottomAppBar.getClass();
                bottomAppBar.f5327r = false;
                bottomAppBar.f5320e = null;
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        BottomAppBar bottomAppBar = this.f5341b;
        switch (this.f5340a) {
            case 0:
                if (!bottomAppBar.f5327r) {
                    bottomAppBar.s(bottomAppBar.f5321f, bottomAppBar.f5328s);
                }
                break;
            case 1:
                int i9 = BottomAppBar.f5317z;
                bottomAppBar.getClass();
                break;
            case 2:
                int i10 = BottomAppBar.f5317z;
                bottomAppBar.getClass();
                break;
            default:
                bottomAppBar.x.onAnimationStart(animator);
                FloatingActionButton floatingActionButtonO = bottomAppBar.o();
                if (floatingActionButtonO != null) {
                    floatingActionButtonO.setTranslationX(bottomAppBar.getFabTranslationX());
                }
                break;
        }
    }
}
