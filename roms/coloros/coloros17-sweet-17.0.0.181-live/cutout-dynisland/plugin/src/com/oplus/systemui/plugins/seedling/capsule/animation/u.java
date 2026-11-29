package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.content.Context;
import android.widget.ImageView;
import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class u implements InterfaceC0750a0 {
    public final Context b;
    public final boolean c;
    public final boolean d;

    public u(Context context, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
        this.c = z;
        this.d = z2;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h k() {
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        com.oplus.systemui.plugins.seedling.capsule.h hVarI = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.b).i(this.c);
        CapsuleContainer capsuleContainerL = hVarI != null ? hVarI.l() : null;
        ImageView leftMoon = capsuleContainerL != null ? capsuleContainerL.getLeftMoon() : null;
        ImageView rightMoon = capsuleContainerL != null ? capsuleContainerL.getRightMoon() : null;
        if (capsuleContainerL != null && leftMoon != null && rightMoon != null) {
            hVar.t(new t(capsuleContainerL.getLeftMoon(), capsuleContainerL.getRightMoon(), this.d));
            hVar.f(new C0797f(capsuleContainerL, 3));
            return hVar;
        }
        com.oplus.systemui.plugins.common.util.o.B("Capsule", "CmAppearOrDisappearAnimatorScene", "buildScene is null! capsuleContainer=" + capsuleContainerL + " leftMoon=" + leftMoon + " rightMoon=" + rightMoon, 8);
        return hVar;
    }
}
