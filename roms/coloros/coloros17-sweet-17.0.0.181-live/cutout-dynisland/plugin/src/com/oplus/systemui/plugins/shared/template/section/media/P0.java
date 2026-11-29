package com.oplus.systemui.plugins.shared.template.section.media;

import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.r8.S7;
import com.oplus.systemui.plugins.shared.template.component.media.view.OplusLottieAnimationView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes.dex */
public final class P0 implements Ra {
    public final /* synthetic */ int b;
    public final /* synthetic */ T0 c;

    public /* synthetic */ P0(T0 t0, int i) {
        this.b = i;
        this.c = t0;
    }

    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        switch (this.b) {
            case 0:
                this.c.f.setClickable(((Boolean) obj).booleanValue());
                break;
            case 1:
                this.c.a().f = ((Boolean) obj).booleanValue();
                break;
            default:
                com.oplus.systemui.plugins.shared.template.section.model.media.m mVar = (com.oplus.systemui.plugins.shared.template.section.model.media.m) obj;
                T0 t0 = this.c;
                com.oplus.systemui.plugins.common.util.o.t("Template", "MediaPlayerImmersiveAdapter[section]", "isNotificationCard: " + ((kotlinx.coroutines.flow.p) t0.c.U.b).getValue() + ", lyricIconModel=" + mVar);
                OplusLottieAnimationView oplusLottieAnimationView = t0.f;
                boolean z = oplusLottieAnimationView.getVisibility() == 0;
                boolean z2 = mVar instanceof com.oplus.systemui.plugins.shared.template.section.model.media.i;
                K0 k0 = t0.c;
                if (z2) {
                    oplusLottieAnimationView.setVisibility(0);
                    if (((Boolean) ((kotlinx.coroutines.flow.p) k0.Q.b).getValue()).booleanValue()) {
                        oplusLottieAnimationView.setAlpha(1.0f);
                        oplusLottieAnimationView.setScaleX(1.0f);
                        oplusLottieAnimationView.setScaleY(1.0f);
                    }
                    oplusLottieAnimationView.setImageDrawable(S7.b(t0.a, ((com.oplus.systemui.plugins.shared.template.section.model.media.i) mVar).a()));
                } else {
                    oplusLottieAnimationView.setVisibility(8);
                    oplusLottieAnimationView.setOnClickListener(null);
                }
                if (z != (oplusLottieAnimationView.getVisibility() == 0)) {
                    t0.b();
                }
                if (mVar instanceof com.oplus.systemui.plugins.shared.template.section.model.media.k) {
                    oplusLottieAnimationView.setOnClickListener(new O0(t0, 1));
                } else {
                    oplusLottieAnimationView.setOnClickListener(null);
                }
                oplusLottieAnimationView.setClickable(((Boolean) ((kotlinx.coroutines.flow.p) k0.Q.b).getValue()).booleanValue());
                break;
        }
        return Unit.a;
    }
}
