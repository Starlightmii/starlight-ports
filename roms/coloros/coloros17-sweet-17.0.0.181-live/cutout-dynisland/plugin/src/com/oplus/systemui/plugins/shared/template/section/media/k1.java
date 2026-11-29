package com.oplus.systemui.plugins.shared.template.section.media;

import android.view.View;
import android.widget.ImageView;
import com.oplus.systemui.plugins.shared.template.component.media.view.OplusLottieAnimationView;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k1 implements Function3 {
    public final /* synthetic */ s1 b;

    public /* synthetic */ k1(s1 s1Var) {
        this.b = s1Var;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        View view = (View) obj;
        com.oplus.systemui.plugins.shared.data.media.model.o current = (com.oplus.systemui.plugins.shared.data.media.model.o) obj2;
        com.oplus.systemui.plugins.shared.data.media.model.o oVar = (com.oplus.systemui.plugins.shared.data.media.model.o) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(current, "current");
        k1 k1Var = null;
        if (oVar == null) {
            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerSection", com.heytap.log.a.j(com.heytap.log.a.o("button:[name:", current.a, " title:"), current.g, "] has no next action"), null, 8);
            if (view instanceof OplusLottieAnimationView) {
                ((OplusLottieAnimationView) view).playAnimation();
            }
        } else {
            StringBuilder sbO = com.heytap.log.a.o("button:[name:", current.a, " title:");
            sbO.append(current.g);
            sbO.append("] is clicked, show next button:[name:");
            sbO.append(oVar.a);
            sbO.append(" title:");
            String str = oVar.g;
            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerSection", com.heytap.log.a.j(sbO, str, "]"), null, 8);
            boolean z = view instanceof ImageView;
            s1 s1Var = this.b;
            if (z) {
                ImageView imageView = (ImageView) view;
                com.oplus.systemui.plugins.shared.data.media.model.A a = oVar.b.a;
                imageView.setImageDrawable(a != null ? a.a : null);
                imageView.setContentDescription(str);
            }
            if (view instanceof OplusLottieAnimationView) {
                s1Var.H((OplusLottieAnimationView) view, oVar, true);
            }
            k1 k1Var2 = s1Var.W;
            if (k1Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clickCallback");
            } else {
                k1Var = k1Var2;
            }
            s1Var.t(view, oVar, current, k1Var);
        }
        return Unit.a;
    }
}
