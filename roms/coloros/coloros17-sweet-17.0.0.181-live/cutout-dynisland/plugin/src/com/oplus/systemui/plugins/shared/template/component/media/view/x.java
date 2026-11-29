package com.oplus.systemui.plugins.shared.template.component.media.view;

import android.view.ViewGroup;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public abstract class x extends TextView {
    public boolean b;

    private final boolean getHasStableWidth() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        boolean z = false;
        if (layoutParams != null && layoutParams.width == -2) {
            z = true;
        }
        return !z;
    }

    @Override // android.view.View
    public final void requestLayout() {
        if (this.b) {
            return;
        }
        super.requestLayout();
    }

    public final void startMarquee() {
        boolean z = this.b;
        this.b = getHasStableWidth();
        super.startMarquee();
        this.b = z;
    }

    public final void stopMarquee() {
        boolean z = this.b;
        this.b = getHasStableWidth();
        super.stopMarquee();
        this.b = z;
    }
}
