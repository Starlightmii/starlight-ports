package com.oplus.systemui.plugins.seedling.card.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends AnimatorListenerAdapter {
    public final /* synthetic */ u a;
    public final /* synthetic */ ViewPropertyAnimator b;
    public final /* synthetic */ View c;
    public final /* synthetic */ w d;

    public t(w wVar, u uVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.d = wVar;
        this.a = uVar;
        this.b = viewPropertyAnimator;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.b.setListener(null);
        View view = this.c;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        u uVar = this.a;
        RecyclerView.ViewHolder viewHolder = uVar.b;
        w wVar = this.d;
        wVar.dispatchChangeFinished(viewHolder, false);
        wVar.k.remove(uVar.b);
        wVar.dispatchFinishedWhenDone();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.d.dispatchChangeStarting(this.a.b, false);
    }
}
