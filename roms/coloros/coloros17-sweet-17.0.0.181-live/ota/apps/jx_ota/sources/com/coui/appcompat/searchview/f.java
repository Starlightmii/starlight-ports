package com.coui.appcompat.searchview;

import android.animation.Animator;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUISearchViewAnimate f4728a;

    public f(COUISearchViewAnimate cOUISearchViewAnimate) {
        this.f4728a = cOUISearchViewAnimate;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        String[] strArr = COUISearchViewAnimate.f4629o0;
        this.f4728a.j();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        COUISearchViewAnimate cOUISearchViewAnimate = this.f4728a;
        cOUISearchViewAnimate.H = 0;
        int i9 = cOUISearchViewAnimate.Q;
        if (i9 == 1) {
            cOUISearchViewAnimate.f4635b0 = false;
            cOUISearchViewAnimate.f4654s.setVisibility(8);
            this.f4728a.f4653r.setVisibility(8);
        } else if (i9 == 0) {
            cOUISearchViewAnimate.f4653r.setVisibility(4);
        }
        this.f4728a.j();
        this.f4728a.i();
        this.f4728a.getAnimatorHelper().f4730a.set(false);
        COUISearchView cOUISearchView = this.f4728a.f4652p;
        SearchView.SearchAutoComplete searchAutoComplete = cOUISearchView.f642a;
        searchAutoComplete.setText("");
        searchAutoComplete.setSelection(searchAutoComplete.length());
        cOUISearchView.M = "";
        this.f4728a.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        COUISearchViewAnimate cOUISearchViewAnimate = this.f4728a;
        cOUISearchViewAnimate.H = 0;
        cOUISearchViewAnimate.f4652p.getSearchAutoComplete().setText((CharSequence) null);
        cOUISearchViewAnimate.f4652p.getSearchAutoComplete().clearFocus();
        cOUISearchViewAnimate.f(false);
        cOUISearchViewAnimate.f4657v.set(0);
        cOUISearchViewAnimate.getClass();
        cOUISearchViewAnimate.getClass();
    }
}
