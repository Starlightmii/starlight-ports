package com.coui.appcompat.searchview;

import android.animation.Animator;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUISearchViewAnimate f3911a;

    public f(COUISearchViewAnimate cOUISearchViewAnimate) {
        this.f3911a = cOUISearchViewAnimate;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        String[] strArr = COUISearchViewAnimate.f3828i0;
        this.f3911a.j();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        COUISearchViewAnimate cOUISearchViewAnimate = this.f3911a;
        cOUISearchViewAnimate.B = 0;
        int i7 = cOUISearchViewAnimate.K;
        if (i7 == 1) {
            cOUISearchViewAnimate.S = false;
            cOUISearchViewAnimate.f3851m.setVisibility(8);
            this.f3911a.f3850l.setVisibility(8);
        } else if (i7 == 0) {
            cOUISearchViewAnimate.f3850l.setVisibility(4);
        }
        this.f3911a.j();
        this.f3911a.i();
        this.f3911a.getAnimatorHelper().f3913a.set(false);
        COUISearchView cOUISearchView = this.f3911a.f3849k;
        SearchView.SearchAutoComplete searchAutoComplete = cOUISearchView.f582a;
        searchAutoComplete.setText("");
        searchAutoComplete.setSelection(searchAutoComplete.length());
        cOUISearchView.G = "";
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        COUISearchViewAnimate cOUISearchViewAnimate = this.f3911a;
        cOUISearchViewAnimate.B = 0;
        cOUISearchViewAnimate.f3849k.getSearchAutoComplete().setText((CharSequence) null);
        cOUISearchViewAnimate.f3849k.getSearchAutoComplete().clearFocus();
        cOUISearchViewAnimate.f(false);
        cOUISearchViewAnimate.f3854p.set(0);
        cOUISearchViewAnimate.getClass();
        cOUISearchViewAnimate.getClass();
    }
}
