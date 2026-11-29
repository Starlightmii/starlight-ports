package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.plugin.process.ChangeListenerManager;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationData;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationType;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class A implements InterfaceC0750a0 {
    public final Context b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final C0792a f;
    public final boolean g;

    public A(Context context, boolean z, boolean z2, boolean z3, C0792a c0792a, boolean z4, int i) {
        z2 = (i & 4) != 0 ? false : z2;
        z3 = (i & 8) != 0 ? true : z3;
        c0792a = (i & 16) != 0 ? null : c0792a;
        z4 = (i & 32) != 0 ? true : z4;
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = c0792a;
        this.g = z4;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h k() {
        com.oplus.systemui.plugins.seedling.engine.animatorengine.k yVar;
        com.oplus.systemui.plugins.seedling.capsule.ui.model.g viewItem;
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        com.oplus.systemui.plugins.seedling.capsule.h hVarI = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.b).i(this.c);
        View view = null;
        CapsuleContainer capsuleContainerL = hVarI != null ? hVarI.l() : null;
        CapsuleView capsuleViewF = capsuleContainerL != null ? capsuleContainerL.f(capsuleContainerL.l) : null;
        if (capsuleViewF != null && (viewItem = capsuleViewF.getViewItem()) != null) {
            view = viewItem.b;
        }
        View view2 = view;
        if (capsuleContainerL == null || capsuleViewF == null || view2 == null) {
            com.oplus.systemui.plugins.common.util.o.B("Capsule", "DisappearAnimatorScene", "buildScene: capsule is null! capsuleContainer=" + capsuleContainerL + " capsuleView=" + capsuleViewF, 8);
            return hVar;
        }
        boolean z = this.d;
        C0792a c0792a = this.f;
        if (z) {
            yVar = new s(capsuleContainerL, capsuleViewF, view2, c0792a != null ? 150L : 300L);
        } else if (capsuleContainerL.j()) {
            yVar = new E(capsuleContainerL, 1);
        } else {
            yVar = new y(capsuleContainerL, capsuleViewF, view2, c0792a != null ? 150L : 300L);
        }
        StatusBarAnimationType statusBarAnimationType = StatusBarAnimationType.SHRINK_IN;
        Long[] lArr = {300L, 500L};
        Intrinsics.checkNotNullParameter(lArr, "<this>");
        long[] jArr = new long[2];
        for (int i = 0; i < 2; i++) {
            jArr[i] = lArr[i].longValue();
        }
        StatusBarAnimationData statusBarAnimationData = new StatusBarAnimationData(hVar.b, this.c, statusBarAnimationType, jArr);
        if (!this.e) {
            long[] durations = statusBarAnimationData.getDurations();
            int length = durations.length;
            Intrinsics.checkNotNullParameter(durations, "<this>");
            Arrays.fill(durations, 0, length, 0L);
        }
        ChangeListenerManager.Companion.getInstance().notifyAnimationPrepare(statusBarAnimationData);
        if (this.g) {
            hVarI.B(0, "disappear_animator_scene");
        }
        hVar.f(new z(capsuleContainerL, statusBarAnimationData, capsuleViewF, view2, hVarI));
        hVar.t(yVar);
        return hVar;
    }
}
