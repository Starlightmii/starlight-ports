package com.oplus.systemui.plugins.shared.template.component.media.view;

import android.animation.AnimatorSet;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class m extends RecyclerView.ViewHolder {
    public final AppCompatTextView a;
    public AnimatorSet b;
    public final /* synthetic */ LyricsRecyclerView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(LyricsRecyclerView lyricsRecyclerView, AppCompatTextView textView) {
        super(textView);
        Intrinsics.checkNotNullParameter(textView, "textView");
        this.c = lyricsRecyclerView;
        this.a = textView;
        com.oplus.systemui.plugins.seedling.capsule.g gVar = new com.oplus.systemui.plugins.seedling.capsule.g(3, this);
        if (lyricsRecyclerView.f == 4) {
            textView.setGravity(49);
        }
        textView.removeOnLayoutChangeListener(gVar);
        textView.addOnLayoutChangeListener(gVar);
    }

    public final void a(com.oplus.systemui.plugins.shared.data.media.model.r lyricLine, int i) {
        Intrinsics.checkNotNullParameter(lyricLine, "lyricLine");
        AnimatorSet animatorSet = this.b;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.b = null;
        String str = lyricLine.b;
        AppCompatTextView appCompatTextView = this.a;
        appCompatTextView.setText(str);
        LyricsRecyclerView lyricsRecyclerView = this.c;
        if (lyricsRecyclerView.w == LyricsRecyclerView.LyricsSwitchPhase.b) {
            appCompatTextView.setAlpha(1.0f);
        }
        lyricsRecyclerView.g(this, i);
    }
}
