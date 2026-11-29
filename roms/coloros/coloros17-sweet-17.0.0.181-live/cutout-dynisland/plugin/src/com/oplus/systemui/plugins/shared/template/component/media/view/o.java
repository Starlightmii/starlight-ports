package com.oplus.systemui.plugins.shared.template.component.media.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends AnimatorListenerAdapter {
    public final /* synthetic */ m a;
    public final /* synthetic */ int b;
    public final /* synthetic */ LyricsRecyclerView c;
    public final /* synthetic */ Ref.IntRef d;
    public final /* synthetic */ Runnable e;

    public o(m mVar, int i, LyricsRecyclerView lyricsRecyclerView, Ref.IntRef intRef, Runnable runnable) {
        this.a = mVar;
        this.b = i;
        this.c = lyricsRecyclerView;
        this.d = intRef;
        this.e = runnable;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.a.itemView.animate().setListener(null);
        LyricsRecyclerView.f(this.b, this.c, this.d, this.e);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.a.itemView.animate().setListener(null);
        LyricsRecyclerView.f(this.b, this.c, this.d, this.e);
    }
}
