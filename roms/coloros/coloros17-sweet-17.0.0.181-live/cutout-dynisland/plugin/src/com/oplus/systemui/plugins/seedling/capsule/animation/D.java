package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.plugin.process.ChangeListenerManager;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationData;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class D implements InterfaceC0750a0 {
    public final Context b;

    public D(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h k() {
        com.oplus.systemui.plugins.seedling.capsule.ui.model.g viewItem;
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        com.heytap.log.core.bean.c cVar = com.oplus.systemui.plugins.seedling.capsule.i.e;
        Context context = this.b;
        com.oplus.systemui.plugins.seedling.capsule.n nVar = cVar.u(context).c;
        CapsuleContainer capsuleContainerL = nVar != null ? nVar.l() : null;
        CapsuleView capsuleViewF = capsuleContainerL != null ? capsuleContainerL.f(capsuleContainerL.l) : null;
        View view = (capsuleViewF == null || (viewItem = capsuleViewF.getViewItem()) == null) ? null : viewItem.b;
        FrameLayout miniView = capsuleContainerL != null ? capsuleContainerL.getMiniView() : null;
        if (capsuleContainerL != null && capsuleViewF != null && view != null && miniView != null) {
            B b = new B(capsuleContainerL, capsuleViewF, view);
            StatusBarAnimationData statusBarAnimationData = new StatusBarAnimationData(hVar.b, false, StatusBarAnimationType.EXPAND_OUT, new long[]{300, 500});
            nVar.B(capsuleContainerL.getCapsuleViewNum() > 1 ? capsuleContainerL.getMeasuredWidth() : (int) (capsuleContainerL.getMeasuredWidth() - (2 * (context.getResources().getDimension(R.dimen.capsule_moon_gap) + context.getResources().getDimension(R.dimen.capsule_moon_width)))), "expand_animator_scene");
            ChangeListenerManager.Companion.getInstance().notifyAnimationPrepare(statusBarAnimationData);
            hVar.f(new C(statusBarAnimationData, capsuleContainerL, capsuleViewF));
            hVar.t(b);
        }
        return hVar;
    }
}
