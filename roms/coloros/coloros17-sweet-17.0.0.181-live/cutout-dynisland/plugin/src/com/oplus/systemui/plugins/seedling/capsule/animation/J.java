package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.plugin.process.ChangeListenerManager;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationData;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class J implements InterfaceC0750a0 {
    public final Context b;

    public J(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h k() {
        com.oplus.systemui.plugins.seedling.capsule.ui.model.g viewItem;
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.b).c;
        CapsuleContainer capsuleContainerL = nVar != null ? nVar.l() : null;
        CapsuleView capsuleViewF = capsuleContainerL != null ? capsuleContainerL.f(capsuleContainerL.l) : null;
        View view = (capsuleViewF == null || (viewItem = capsuleViewF.getViewItem()) == null) ? null : viewItem.b;
        FrameLayout miniView = capsuleContainerL != null ? capsuleContainerL.getMiniView() : null;
        if (capsuleContainerL != null && capsuleViewF != null && view != null && miniView != null) {
            C0801j c0801j = new C0801j(capsuleContainerL, capsuleViewF, view, 1);
            StatusBarAnimationData statusBarAnimationData = new StatusBarAnimationData(hVar.b, false, StatusBarAnimationType.SHRINK_IN, new long[]{300, 500});
            nVar.B((capsuleContainerL.getBlankWidth() - capsuleViewF.getMeasuredWidth()) + capsuleContainerL.getMeasuredWidth(), "shrink_animator_scene");
            ChangeListenerManager.Companion.getInstance().notifyAnimationPrepare(statusBarAnimationData);
            hVar.f(new I(capsuleContainerL, statusBarAnimationData, capsuleViewF, view));
            hVar.t(c0801j);
        }
        return hVar;
    }
}
