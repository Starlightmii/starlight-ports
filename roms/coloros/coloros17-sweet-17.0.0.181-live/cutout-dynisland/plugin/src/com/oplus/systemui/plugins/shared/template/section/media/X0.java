package com.oplus.systemui.plugins.shared.template.section.media;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.shared.template.component.media.view.LyricsRecyclerView;
import com.oplus.wrapper.os.Trace;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class X0 implements com.oplus.systemui.plugins.shared.template.animator.immersive.e {
    public final /* synthetic */ Y0 a;

    public X0(Y0 y0) {
        this.a = y0;
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.e
    public final void a(int i, int i2) {
        com.oplus.systemui.plugins.common.util.o.t("Template", "MediaPlayerImmersiveSection", AbstractC0517rj.g(i, i2, "[onTransitionStart] fromState:", " toState:"));
        Y0 y0 = this.a;
        if (y0.I == null) {
            String strG = AbstractC0517rj.g(i, i2, "MPImmersivePageTransition#", "_");
            y0.I = strG;
            Trace.asyncTraceBegin(Trace.TRACE_TAG_VIEW, strG, y0.hashCode());
        }
        y0.t.a = true;
        Y0.n(y0);
        if (i2 == 2) {
            y0.x.a();
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.e
    public final void b(int i, int i2) {
        com.oplus.systemui.plugins.common.util.o.t("Template", "MediaPlayerImmersiveSection", AbstractC0517rj.g(i, i2, "[onTransitionEnd] fromState:", " toState:"));
        Y0 y0 = this.a;
        String str = y0.I;
        if (str != null) {
            Trace.asyncTraceEnd(Trace.TRACE_TAG_VIEW, str, y0.hashCode());
            y0.I = null;
        }
        y0.t.a = false;
        Y0.n(y0);
        if (i2 == 2) {
            com.oplus.systemui.plugins.shared.template.section.model.media.h hVar = y0.w;
            if (hVar == null) {
                return;
            }
            y0.w = null;
            y0.w(hVar);
            return;
        }
        y0.w = null;
        y0.x.b();
        LyricsRecyclerView lyricsRecyclerView = y0.n;
        Intrinsics.checkNotNullParameter(lyricsRecyclerView, "<this>");
        com.oplus.systemui.plugins.common.util.o.s(lyricsRecyclerView).c = -1.0f;
        lyricsRecyclerView.setRenderEffect(null);
    }
}
