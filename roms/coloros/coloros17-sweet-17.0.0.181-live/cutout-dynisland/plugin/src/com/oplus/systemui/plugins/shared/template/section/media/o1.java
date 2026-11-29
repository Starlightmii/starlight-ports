package com.oplus.systemui.plugins.shared.template.section.media;

import android.view.View;
import android.view.ViewTreeObserver$OnWindowVisibilityChangeListener;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class o1 implements View.OnAttachStateChangeListener, ViewTreeObserver$OnWindowVisibilityChangeListener {
    public final /* synthetic */ View b;
    public final /* synthetic */ s1 c;

    public o1(View view, s1 s1Var) {
        this.b = view;
        this.c = s1Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        v.getViewTreeObserver().addOnWindowVisibilityChangeListener(this);
        this.c.C(!this.b.isShown());
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        v.getViewTreeObserver().removeOnWindowVisibilityChangeListener(this);
        this.c.C(true);
    }

    public final void onWindowVisibilityChanged(int i) {
        this.c.C(!this.b.isShown());
    }
}
