package com.oplus.systemui.plugins.shared.template.component.media.view;

import android.animation.AnimatorSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class p implements RecyclerView.OnChildAttachStateChangeListener {
    public final /* synthetic */ LyricsRecyclerView a;

    public p(LyricsRecyclerView lyricsRecyclerView) {
        this.a = lyricsRecyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public final void onChildViewAttachedToWindow(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (this.a.w != LyricsRecyclerView.LyricsSwitchPhase.b) {
            child.setAlpha(0.0f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public final void onChildViewDetachedFromWindow(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        RecyclerView.ViewHolder childViewHolder = this.a.getChildViewHolder(child);
        m mVar = childViewHolder instanceof m ? (m) childViewHolder : null;
        if (mVar != null) {
            AnimatorSet animatorSet = mVar.b;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            mVar.b = null;
            mVar.a.setAlpha(1.0f);
        }
    }
}
