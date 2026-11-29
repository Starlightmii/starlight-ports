package com.oplus.systemui.plugins.shared.template.section.media;

import android.view.View;
import com.oplus.systemui.plugins.shared.template.component.media.view.DirectionAwareSeekBar;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class p1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ s1 b;
    public final /* synthetic */ DirectionAwareSeekBar c;

    public p1(s1 s1Var, DirectionAwareSeekBar directionAwareSeekBar) {
        this.b = s1Var;
        this.c = directionAwareSeekBar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.c.s(((Number) ((kotlinx.coroutines.flow.p) this.b.k.r.b).getValue()).intValue(), false, false);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }
}
