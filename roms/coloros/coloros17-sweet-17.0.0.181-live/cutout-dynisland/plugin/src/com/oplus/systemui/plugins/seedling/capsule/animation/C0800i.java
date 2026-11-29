package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.animatorscenes.Z;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.plugin.process.ChangeListenerManager;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationData;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.capsule.animation.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0800i implements InterfaceC0750a0 {
    public final Context b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final Function0 f;

    public C0800i(Context context, boolean z, boolean z2, Function0 function0, int i) {
        boolean z3 = (i & 4) != 0;
        z2 = (i & 8) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
        this.c = z;
        this.d = z3;
        this.e = z2;
        this.f = function0;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h k() {
        com.oplus.systemui.plugins.seedling.capsule.ui.model.g viewItem;
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        com.oplus.systemui.plugins.seedling.capsule.h hVarI = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.b).i(this.c);
        View view = null;
        CapsuleContainer capsuleContainerL = hVarI != null ? hVarI.l() : null;
        CapsuleView capsuleViewF = capsuleContainerL != null ? capsuleContainerL.f(capsuleContainerL.l) : null;
        if (capsuleViewF != null && (viewItem = capsuleViewF.getViewItem()) != null) {
            view = viewItem.b;
        }
        if (capsuleContainerL == null || capsuleViewF == null || view == null) {
            com.oplus.systemui.plugins.common.util.o.B("StatusBar", "AppearAnimatorScene", "buildScene: capsuleController=" + hVarI + " capsuleView=" + capsuleViewF + " capsuleContainer=" + capsuleContainerL, 8);
            Unit unit = Unit.a;
            return hVar;
        }
        com.oplus.systemui.plugins.seedling.engine.animatorengine.l lVarF = com.heytap.log.core.bean.b.K(this.e ? new s(capsuleContainerL, capsuleViewF, view, 2) : new C0798g(capsuleContainerL, capsuleViewF, view)).f(new C0797f(capsuleContainerL, 1));
        StatusBarAnimationType statusBarAnimationType = StatusBarAnimationType.EXPAND_OUT;
        Long[] lArr = {300L, 500L};
        Intrinsics.checkNotNullParameter(lArr, "<this>");
        long[] jArr = new long[2];
        for (int i = 0; i < 2; i++) {
            jArr[i] = lArr[i].longValue();
        }
        StatusBarAnimationData statusBarAnimationData = new StatusBarAnimationData(hVar.b, this.c, statusBarAnimationType, jArr);
        if (this.d) {
            ChangeListenerManager.Companion.getInstance().notifyAnimationPrepare(statusBarAnimationData);
        }
        hVarI.B(capsuleContainerL.getMeasuredWidth(), "appear_animator_scene");
        hVar.f(new C0799h(this, statusBarAnimationData, capsuleContainerL));
        hVar.t(lVarF).R(new Z(850L, 0L, 350L, this.f));
        return hVar;
    }
}
