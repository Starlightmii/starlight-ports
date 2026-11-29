package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.r8.C0299jo;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.seedling.animatorscenes.C0753c;
import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationType;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.capsule.animation.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0796e implements InterfaceC0750a0 {
    public final CapsuleContainer b;
    public final CapsuleView c;
    public final CapsuleView d;
    public final boolean e;
    public final boolean f;
    public final C0753c g;

    public C0796e(Context context, CapsuleContainer capsuleContainer, CapsuleView oldCapsuleView, CapsuleView newCapsuleView, boolean z, boolean z2, C0753c c0753c) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(capsuleContainer, "capsuleContainer");
        Intrinsics.checkNotNullParameter(oldCapsuleView, "oldCapsuleView");
        Intrinsics.checkNotNullParameter(newCapsuleView, "newCapsuleView");
        this.b = capsuleContainer;
        this.c = oldCapsuleView;
        this.d = newCapsuleView;
        this.e = z;
        this.f = z2;
        this.g = c0753c;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h k() {
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        ArrayList arrayList = new ArrayList();
        CapsuleView capsuleView = this.c;
        com.oplus.systemui.plugins.seedling.capsule.ui.model.g viewItem = capsuleView.getViewItem();
        View view = viewItem != null ? viewItem.b : null;
        CapsuleContainer capsuleContainer = this.b;
        if (view != null) {
            arrayList.add(com.heytap.log.core.bean.b.K(new s(capsuleContainer, capsuleView, view, 0)).f(new C0299jo(7, this, view)));
        }
        CapsuleView capsuleView2 = this.d;
        com.oplus.systemui.plugins.seedling.capsule.ui.model.g viewItem2 = capsuleView2.getViewItem();
        View view2 = viewItem2 != null ? viewItem2.b : null;
        if (view2 != null) {
            arrayList.add(com.heytap.log.core.bean.b.K(new F(capsuleContainer, capsuleView2, view2, capsuleView2.getMeasuredWidth() - capsuleView.getMeasuredWidth(), this.e, 1)).f(new C0795d(this, 0)));
        }
        long[] jArr = {200, 200, 500};
        N n = new N(capsuleContainer, hVar.b, new K(StatusBarAnimationType.SHRINK_IN_EXPAND_OUT, jArr, F2.V(jArr), 50L), this.f, (capsuleView2.getMeasuredWidth() - capsuleView.getMeasuredWidth()) + capsuleContainer.getMeasuredWidth());
        hVar.f(new C0795d(this, 1));
        hVar.u(arrayList);
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar2 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        hVar2.t(hVar).R(n);
        return hVar2;
    }
}
