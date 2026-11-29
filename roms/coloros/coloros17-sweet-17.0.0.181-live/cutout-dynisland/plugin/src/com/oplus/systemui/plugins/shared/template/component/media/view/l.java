package com.oplus.systemui.plugins.shared.template.component.media.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ LyricsRecyclerView b;
    public final /* synthetic */ int c;
    public final /* synthetic */ m d;

    public l(int i, LyricsRecyclerView lyricsRecyclerView, int i2, m mVar) {
        this.a = i;
        this.b = lyricsRecyclerView;
        this.c = i2;
        this.d = mVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.d.b = null;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        LyricsRecyclerView lyricsRecyclerView = this.b;
        int i = lyricsRecyclerView.u;
        int i2 = this.c;
        int i3 = this.a;
        if (i3 != i) {
            com.oplus.systemui.plugins.common.util.o.d("Template", "LyricsRecyclerView", AbstractC0517rj.g(i2, i3, "onAnimationEnd return pos=", " gen="), null, 8);
            return;
        }
        m mVar = this.d;
        mVar.b = null;
        lyricsRecyclerView.g(mVar, i2);
        if (i3 != lyricsRecyclerView.u) {
            return;
        }
        h hVar = lyricsRecyclerView.z;
        hVar.a = -1;
        hVar.b = -1;
    }
}
