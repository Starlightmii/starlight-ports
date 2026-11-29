package com.oplus.systemui.plugins.shared.template.wrapper.impl;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.systemui.plugins.anim.SpringAnimWrapper;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.W7;
import com.oplus.systemui.plugins.shared.data.model.LiveAlertImmersiveCardStyle;
import com.oplus.systemui.plugins.shared.template.page.viewmodel.Q;
import com.oplus.systemui.plugins.shared.template.section.media.Y0;
import com.oplus.utrace.db.UTraceSQLiteHelperKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d extends u {
    public a v;
    public int w;
    public ViewGroup x;

    @Override // com.oplus.systemui.plugins.shared.api.c
    public final Object b(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual("immersiveFullBg", key)) {
            return this.x;
        }
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // com.oplus.systemui.plugins.shared.template.wrapper.impl.u, com.oplus.systemui.plugins.shared.api.c
    public final SpringAnimWrapper e(Bundle config) {
        Intrinsics.checkNotNullParameter(config, "config");
        com.oplus.systemui.plugins.shared.template.page.entity.g gVar = this.g;
        com.oplus.systemui.plugins.shared.template.page.entity.h hVar = gVar instanceof com.oplus.systemui.plugins.shared.template.page.entity.h ? (com.oplus.systemui.plugins.shared.template.page.entity.h) gVar : null;
        if (hVar != null) {
            return hVar.e(config);
        }
        return null;
    }

    @Override // com.oplus.systemui.plugins.shared.template.wrapper.impl.u
    public final com.oplus.systemui.plugins.shared.template.page.entity.g g(Object obj) {
        com.oplus.systemui.plugins.shared.data.model.b bVar;
        List listB;
        LiveAlertImmersiveCardStyle pageStyle = (LiveAlertImmersiveCardStyle) obj;
        Intrinsics.checkNotNullParameter(pageStyle, "pageState");
        a aVar = new a(this);
        this.v = new a(this);
        kotlinx.coroutines.flow.p pVar = this.n;
        com.heytap.log.collect.auto.d dVar = new com.heytap.log.collect.auto.d(21, pVar, this);
        kotlinx.coroutines.flow.o oVar = new kotlinx.coroutines.flow.o();
        com.oplus.systemui.plugins.shared.data.model.c cVarA = ((com.oplus.systemui.plugins.shared.data.model.g) pVar.getValue()).a(LiveAlertImmersiveCardStyle.class, this.d);
        if (cVarA == null || (listB = cVarA.b()) == null || (bVar = (com.oplus.systemui.plugins.shared.data.model.b) L6.d0(listB, 0)) == null) {
            bVar = new com.oplus.systemui.plugins.shared.data.model.b(null, 0, 0, null, kotlin.collections.a.E(), null, null, 479);
        }
        W7 coroutineScope = this.p;
        C0294jj c0294jjF = kotlinx.coroutines.flow.c.f(dVar, coroutineScope, oVar, bVar);
        C0294jj c0294jjF2 = kotlinx.coroutines.flow.c.f(new com.oplus.systemui.plugins.shared.template.page.viewmodel.s(pVar, 1), coroutineScope, new kotlinx.coroutines.flow.o(), ((com.oplus.systemui.plugins.shared.data.model.g) pVar.getValue()).b);
        a aVar2 = this.v;
        Context context = this.a;
        Q vm = new Q(context, coroutineScope, c0294jjF, c0294jjF2, this.e, aVar, aVar2);
        Intrinsics.checkNotNullParameter(context, "context");
        Context hostContext = this.b;
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(pageStyle, "pageStyle");
        Intrinsics.checkNotNullParameter(vm, "vm");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.immersive_card_page_root, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        com.oplus.systemui.plugins.shared.template.page.entity.i iVar = new com.oplus.systemui.plugins.shared.template.page.entity.i(context, hostContext, vm, (ViewGroup) viewInflate);
        a aVar3 = this.v;
        if (aVar3 != null) {
            iVar.j(aVar3);
        }
        if (this.x == null) {
            View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.immersive_bg_page_root, (ViewGroup) null);
            Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type android.view.ViewGroup");
            this.x = (ViewGroup) viewInflate2;
        }
        ViewGroup container = this.x;
        if (container != null) {
            Intrinsics.checkNotNullParameter(container, "container");
            iVar.n = container;
            Object obj2 = iVar.m.get(UTraceSQLiteHelperKt.COL_INFO);
            Y0 y0 = obj2 instanceof Y0 ? (Y0) obj2 : null;
            if (y0 != null) {
                y0.q(container);
            }
        }
        return iVar;
    }

    @Override // com.oplus.systemui.plugins.shared.template.wrapper.impl.u
    public final ViewGroup.LayoutParams i() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    @Override // com.oplus.systemui.plugins.shared.template.wrapper.impl.u
    public final Object m(com.oplus.systemui.plugins.shared.data.model.g templateData) {
        LiveAlertImmersiveCardStyle liveAlertImmersiveCardStyle;
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        com.oplus.systemui.plugins.shared.data.model.c cVarA = templateData.a(LiveAlertImmersiveCardStyle.class, this.d);
        return (cVarA == null || (liveAlertImmersiveCardStyle = (LiveAlertImmersiveCardStyle) cVarA.c()) == null) ? LiveAlertImmersiveCardStyle.b : liveAlertImmersiveCardStyle;
    }

    @Override // com.oplus.systemui.plugins.shared.template.wrapper.impl.u, com.oplus.systemui.plugins.shared.api.c
    public final void notifyConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        int i = this.w;
        int i2 = newConfig.smallestScreenWidthDp;
        if (i != i2) {
            com.oplus.systemui.plugins.common.util.o.d("Template", "ImmersiveCardWrapper", AbstractC0517rj.g(i, i2, "notifyConfigurationChanged smallestScreenWidthDp: ", "->"), null, 8);
            this.w = newConfig.smallestScreenWidthDp;
            n();
            return;
        }
        int i3 = this.q;
        int i4 = newConfig.orientation;
        if (i3 != i4) {
            StringBuilder sbN = com.heytap.log.a.n("orientation = ", i3, i3, ", orientation: ", "->");
            sbN.append(i4);
            com.oplus.systemui.plugins.common.util.o.d("Template", "ImmersiveCardWrapper", sbN.toString(), null, 8);
            this.q = newConfig.orientation;
            kotlinx.coroutines.flow.p pVar = this.e;
            pVar.g(com.oplus.systemui.plugins.shared.data.model.h.a((com.oplus.systemui.plugins.shared.data.model.h) pVar.getValue(), false, false, false, null, 0.0f, false, false, false, false, false, false, 0, false, false, 0, 0, false, false, false, false, 0, false, 0, false, false, null, 0, false, this.q, 0, false, -536870913));
            if (com.oplus.systemui.plugins.common.config.a.d()) {
                n();
            }
        }
    }
}
