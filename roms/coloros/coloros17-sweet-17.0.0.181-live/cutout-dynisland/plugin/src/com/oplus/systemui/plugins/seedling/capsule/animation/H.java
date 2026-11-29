package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.view.View;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.seedling.animatorscenes.C0784s;
import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationType;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class H implements InterfaceC0750a0 {
    public final CapsuleContainer b;
    public final CapsuleView c;
    public final CapsuleView d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final FunctionReferenceImpl h;
    public final Function0 i;

    /* JADX WARN: Multi-variable type inference failed */
    public H(CapsuleContainer capsuleContainer, CapsuleView oldCapsuleView, CapsuleView newCapsuleView, boolean z, boolean z2, boolean z3, Function1 function1, Function0 function0) {
        Intrinsics.checkNotNullParameter(capsuleContainer, "capsuleContainer");
        Intrinsics.checkNotNullParameter(oldCapsuleView, "oldCapsuleView");
        Intrinsics.checkNotNullParameter(newCapsuleView, "newCapsuleView");
        this.b = capsuleContainer;
        this.c = oldCapsuleView;
        this.d = newCapsuleView;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = (FunctionReferenceImpl) function1;
        this.i = function0;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h k() {
        int i = 1;
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        ArrayList arrayList = new ArrayList();
        CapsuleView capsuleView = this.c;
        com.oplus.systemui.plugins.seedling.capsule.ui.model.g viewItem = capsuleView.getViewItem();
        View view = viewItem != null ? viewItem.b : null;
        CapsuleContainer capsuleContainer = this.b;
        if (view != null) {
            arrayList.add(com.heytap.log.core.bean.b.K(new r(capsuleContainer, capsuleView, view, this.g, 32)).f(new G(this, 0)));
        }
        CapsuleView capsuleView2 = this.d;
        com.oplus.systemui.plugins.seedling.capsule.ui.model.g viewItem2 = capsuleView2.getViewItem();
        View view2 = viewItem2 != null ? viewItem2.b : null;
        if (view2 != null) {
            arrayList.add(com.heytap.log.core.bean.b.K(new F(capsuleContainer, capsuleView2, view2, capsuleView2.getMeasuredWidth() - capsuleView.getMeasuredWidth(), this.e, 0)).f(new G(this, i)));
        }
        hVar.u(arrayList);
        long[] jArr = {200, 200, 500};
        N n = new N(capsuleContainer, hVar.b, new K(StatusBarAnimationType.SHRINK_IN_EXPAND_OUT, jArr, F2.V(jArr), 0L), this.f, (capsuleView2.getMeasuredWidth() - capsuleView.getMeasuredWidth()) + capsuleContainer.getMeasuredWidth());
        hVar.f(new C0784s(2, this));
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar2 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        hVar2.t(hVar).R(n);
        return hVar2;
    }
}
