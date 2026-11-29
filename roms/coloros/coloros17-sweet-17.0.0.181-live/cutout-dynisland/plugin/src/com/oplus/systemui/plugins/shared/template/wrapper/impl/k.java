package com.oplus.systemui.plugins.shared.template.wrapper.impl;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.W7;
import com.oplus.systemui.plugins.shared.data.model.LiveAlertCapsuleStyle;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import com.oplus.systemui.plugins.shared.template.page.viewmodel.v;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k extends u {
    public com.heytap.log.collect.auto.d v;
    public FrameLayout w;

    @Override // com.oplus.systemui.plugins.shared.template.wrapper.impl.u, com.oplus.systemui.plugins.shared.api.c
    public final boolean a() {
        com.oplus.systemui.plugins.shared.template.page.entity.g gVar = this.g;
        return gVar != null && gVar.a();
    }

    @Override // com.oplus.systemui.plugins.shared.api.c
    public final Object b(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual("getStaticBubbleImageView", key)) {
            return this.w;
        }
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // com.oplus.systemui.plugins.shared.template.wrapper.impl.u, com.oplus.systemui.plugins.shared.api.c
    public final void f(com.oplus.systemui.plugins.shared.api.b statusListener) {
        Intrinsics.checkNotNullParameter(statusListener, "statusListener");
        Intrinsics.checkNotNullParameter(statusListener, "statusListener");
        this.r = statusListener;
        com.heytap.log.collect.auto.d dVar = new com.heytap.log.collect.auto.d(24, this, statusListener);
        this.v = dVar;
        com.oplus.systemui.plugins.shared.template.page.entity.g gVar = this.g;
        com.oplus.systemui.plugins.shared.template.page.entity.c cVar = gVar instanceof com.oplus.systemui.plugins.shared.template.page.entity.c ? (com.oplus.systemui.plugins.shared.template.page.entity.c) gVar : null;
        if (cVar != null) {
            cVar.j(dVar);
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.wrapper.impl.u
    public final com.oplus.systemui.plugins.shared.template.page.entity.g g(Object obj) {
        com.oplus.systemui.plugins.shared.data.model.b bVar;
        List listB;
        LiveAlertCapsuleStyle pageStyle = (LiveAlertCapsuleStyle) obj;
        Intrinsics.checkNotNullParameter(pageStyle, "pageState");
        com.oplus.systemui.plugins.baseservice.common.d dVar = new com.oplus.systemui.plugins.baseservice.common.d(26, this);
        kotlinx.coroutines.flow.p pVar = this.n;
        com.heytap.log.collect.auto.d dVar2 = new com.heytap.log.collect.auto.d(23, pVar, this);
        kotlinx.coroutines.flow.o oVar = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.model.c cVarA = ((com.oplus.systemui.plugins.shared.data.model.g) pVar.getValue()).a(LiveAlertCapsuleStyle.class, this.d);
        if (cVarA == null || (listB = cVarA.b()) == null || (bVar = (com.oplus.systemui.plugins.shared.data.model.b) L6.d0(listB, 0)) == null) {
            bVar = new com.oplus.systemui.plugins.shared.data.model.b(null, 0, 0, null, kotlin.collections.a.E(), null, null, 479);
        }
        W7 coroutineScope = this.p;
        C0294jj c0294jjF = kotlinx.coroutines.flow.c.f(dVar2, coroutineScope, oVar, bVar);
        C0294jj c0294jjF2 = kotlinx.coroutines.flow.c.f(new com.oplus.systemui.plugins.shared.template.page.viewmodel.s(pVar, 3), coroutineScope, new kotlinx.coroutines.flow.o(), ((com.oplus.systemui.plugins.shared.data.model.g) pVar.getValue()).b);
        com.heytap.log.collect.auto.d dVar3 = this.v;
        Context context = this.a;
        v vm = new v(context, coroutineScope, c0294jjF, c0294jjF2, this.e, dVar, dVar3);
        Intrinsics.checkNotNullParameter(context, "context");
        Context hostContext = this.b;
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(pageStyle, "pageStyle");
        Intrinsics.checkNotNullParameter(vm, "vm");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.capsule_page_root, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        com.oplus.systemui.plugins.shared.template.page.entity.f fVar = new com.oplus.systemui.plugins.shared.template.page.entity.f(context, hostContext, vm, (ViewGroup) viewInflate);
        com.heytap.log.collect.auto.d dVar4 = this.v;
        if (dVar4 != null) {
            fVar.j(dVar4);
        }
        if (this.w == null) {
            View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.normal_capsule_bubble_view, (ViewGroup) null);
            Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type android.widget.FrameLayout");
            this.w = (FrameLayout) viewInflate2;
        }
        FrameLayout frameLayout = this.w;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        fVar.o = frameLayout;
        View viewInflate3 = LayoutInflater.from(fVar.h).inflate(R.layout.normal_capsule_bubble_icon, (ViewGroup) frameLayout, false);
        CustomLottieView customLottieView = viewInflate3 instanceof CustomLottieView ? (CustomLottieView) viewInflate3 : null;
        fVar.p = customLottieView;
        if (customLottieView != null && frameLayout != null) {
            frameLayout.addView(customLottieView);
        }
        return fVar;
    }

    @Override // com.oplus.systemui.plugins.shared.template.wrapper.impl.u
    public final ViewGroup.LayoutParams i() {
        ViewGroup viewGroupD;
        ViewGroup.LayoutParams layoutParams;
        com.oplus.systemui.plugins.shared.template.page.entity.g gVar = this.g;
        return (gVar == null || (viewGroupD = gVar.d()) == null || (layoutParams = viewGroupD.getLayoutParams()) == null) ? new ViewGroup.LayoutParams(-1, com.heytap.log.core.bean.b.r(this.a)) : layoutParams;
    }

    @Override // com.oplus.systemui.plugins.shared.template.wrapper.impl.u
    public final Object m(com.oplus.systemui.plugins.shared.data.model.g templateData) {
        LiveAlertCapsuleStyle liveAlertCapsuleStyle;
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        com.oplus.systemui.plugins.shared.data.model.c cVarA = templateData.a(LiveAlertCapsuleStyle.class, this.d);
        return (cVarA == null || (liveAlertCapsuleStyle = (LiveAlertCapsuleStyle) cVarA.c()) == null) ? LiveAlertCapsuleStyle.b : liveAlertCapsuleStyle;
    }
}
