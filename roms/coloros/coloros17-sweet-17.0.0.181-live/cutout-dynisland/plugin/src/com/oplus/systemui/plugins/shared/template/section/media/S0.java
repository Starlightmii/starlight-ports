package com.oplus.systemui.plugins.shared.template.section.media;

import android.view.View;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.shared.template.component.media.view.RotatableImageView;
import com.oplus.wrapper.os.Trace;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class S0 implements com.oplus.systemui.plugins.shared.template.animator.immersive.e {
    public Function1 a = new N(8);
    public Function0 b = new com.oplus.systemui.plugins.seedling.notification.rule.c(21);
    public Function0 c = new com.oplus.systemui.plugins.seedling.notification.rule.c(22);
    public final /* synthetic */ T0 d;

    public S0(T0 t0) {
        this.d = t0;
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.e
    public final void a(int i, int i2) {
        com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerImmersiveAdapter[section]", AbstractC0517rj.g(i, i2, "[onTransitionStart] fromState:", " toState:"), null, 8);
        T0 t0 = this.d;
        if (t0.l == null) {
            String strG = AbstractC0517rj.g(i, i2, "MPPageTransition#", "_");
            t0.l = strG;
            Trace.asyncTraceBegin(Trace.TRACE_TAG_VIEW, strG, t0.hashCode());
        }
        if (i2 == 0) {
            this.c.invoke();
            t0.i.b(true, new R0(this, 2), new R0(this, 3));
        } else {
            if (i2 != 2) {
                return;
            }
            this.b.invoke();
            t0.i.a(i == 0, t0.a().f && !t0.a().e, new R0(this, 0), new R0(this, 1));
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.e
    public final void b(int i, int i2) {
        com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerImmersiveAdapter[section]", AbstractC0517rj.g(i, i2, "[onTransitionEnd] fromState:", " toState:"), null, 8);
        T0 t0 = this.d;
        String str = t0.l;
        if (str != null) {
            Trace.asyncTraceEnd(Trace.TRACE_TAG_VIEW, str, t0.hashCode());
            t0.l = null;
        }
        if (i2 == 1) {
            t0.i.b(false, new R0(this, 4), new R0(this, 5));
            RotatableImageView rotatableImageView = t0.e;
            rotatableImageView.setAlpha(1.0f);
            rotatableImageView.setScaleX(1.0f);
            rotatableImageView.setScaleY(1.0f);
            t0.i.f(1.0f);
            View view = t0.j;
            if (view != null) {
                view.setAlpha(1.0f);
            }
        }
    }
}
