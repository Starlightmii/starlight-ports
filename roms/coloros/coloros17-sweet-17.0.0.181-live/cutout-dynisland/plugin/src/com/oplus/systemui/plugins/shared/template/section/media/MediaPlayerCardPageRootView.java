package com.oplus.systemui.plugins.shared.template.section.media;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.oplus.wrapper.os.Trace;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class MediaPlayerCardPageRootView extends FrameLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaPlayerCardPageRootView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerCardPageRootView", "onAttachedToWindow this=" + this, null, 8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerCardPageRootView", "onDetachedFromWindow this=" + this, null, 8);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        long j = Trace.TRACE_TAG_VIEW;
        Trace.traceBegin(j, "MediaPlayerCardPageRootView#onMeasure");
        super.onMeasure(i, i2);
        Trace.traceEnd(j);
    }
}
