package com.oplus.systemui.plugins.shared.template.wrapper.impl;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.systemui.plugins.anim.SpringAnimWrapper;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.W7;
import com.oplus.systemui.plugins.shared.data.model.LiveAlertCardStyle;
import com.oplus.systemui.plugins.shared.data.model.LiveAlertMiniCardStyle;
import com.oplus.systemui.plugins.shared.template.component.model.C0854j;
import com.oplus.systemui.plugins.shared.template.page.viewmodel.B;
import com.oplus.systemui.plugins.shared.template.page.viewmodel.Q;
import com.oplus.systemui.plugins.shared.template.section.entity.w;
import com.oplus.systemui.plugins.shared.template.section.media.N0;
import com.oplus.systemui.plugins.shared.template.section.media.b1;
import com.oplus.systemui.plugins.shared.template.section.media.c1;
import com.oplus.systemui.plugins.shared.template.section.media.e1;
import com.oplus.systemui.plugins.shared.template.section.media.s1;
import com.oplus.utrace.db.UTraceSQLiteHelperKt;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class h extends u {
    public final /* synthetic */ int v = 1;
    public com.oplus.systemui.plugins.shared.template.animator.page.d w;

    public /* synthetic */ h(Context context, Context context2, Handler handler, Bundle bundle, com.oplus.systemui.plugins.shared.data.model.g gVar, String str) {
        super(context, context2, handler, bundle, gVar, str);
    }

    @Override // com.oplus.systemui.plugins.shared.template.wrapper.impl.u, com.oplus.systemui.plugins.shared.api.c
    public final boolean a() {
        switch (this.v) {
            case 0:
                com.oplus.systemui.plugins.common.util.o.d("StatusBar", "MiniCardWrapper", "currentPage: " + this.g, null, 8);
                if ((this.g instanceof com.oplus.systemui.plugins.shared.template.page.entity.k) && ((com.oplus.systemui.plugins.shared.data.model.h) this.e.getValue()).r) {
                    com.oplus.systemui.plugins.shared.template.page.entity.g gVar = this.g;
                    com.oplus.systemui.plugins.shared.template.page.entity.k kVar = gVar instanceof com.oplus.systemui.plugins.shared.template.page.entity.k ? (com.oplus.systemui.plugins.shared.template.page.entity.k) gVar : null;
                    if (kVar != null) {
                        if (kVar.d != null) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("from", 211);
                            kVar.h(bundle, "onExtensionClick");
                        } else {
                            com.oplus.systemui.plugins.common.util.o.d("Template", "MiniCardPage", "requestImmersiveState FAIL, IViewStatusListener is null", null, 8);
                        }
                    }
                }
                return true;
            default:
                com.oplus.systemui.plugins.shared.template.page.entity.g gVar2 = this.g;
                return gVar2 != null && gVar2.a();
        }
    }

    @Override // com.oplus.systemui.plugins.shared.api.c
    public final Object b(String key) throws JSONException {
        Integer numB;
        Rect rect;
        int iIntValue = 0;
        int i = this.v;
        Intrinsics.checkNotNullParameter(key, "key");
        switch (i) {
            case 0:
                if (Intrinsics.areEqual("lockscreenCapsuleSweepColor", key)) {
                    com.oplus.systemui.plugins.shared.template.page.entity.g gVar = this.g;
                    if (gVar instanceof com.oplus.systemui.plugins.shared.template.page.entity.k) {
                        com.oplus.systemui.plugins.shared.template.page.entity.k kVar = gVar != null ? (com.oplus.systemui.plugins.shared.template.page.entity.k) gVar : null;
                        if (kVar == null) {
                            return null;
                        }
                        Object obj = kVar.n.get(UTraceSQLiteHelperKt.COL_INFO);
                        N0 n0 = obj instanceof N0 ? (N0) obj : null;
                        if (n0 != null) {
                            com.oplus.systemui.plugins.shared.data.media.model.i iVar = (com.oplus.systemui.plugins.shared.data.media.model.i) ((kotlinx.coroutines.flow.p) n0.b.c.b).getValue();
                            if (iVar != null && (numB = iVar.b()) != null) {
                                iIntValue = numB.intValue();
                            }
                        } else {
                            iIntValue = ((Number) ((kotlinx.coroutines.flow.p) kVar.j.p.b).getValue()).intValue();
                        }
                        return Integer.valueOf(iIntValue);
                    }
                }
                Intrinsics.checkNotNullParameter(key, "key");
                return null;
            default:
                if (!Intrinsics.areEqual(key, "getImmersiveArea")) {
                    if (!Intrinsics.areEqual(key, "contentBgColor")) {
                        return null;
                    }
                    com.oplus.systemui.plugins.shared.template.page.entity.g gVar2 = this.g;
                    com.oplus.systemui.plugins.shared.template.page.entity.t tVar = gVar2 instanceof com.oplus.systemui.plugins.shared.template.page.entity.t ? (com.oplus.systemui.plugins.shared.template.page.entity.t) gVar2 : null;
                    if (tVar == null) {
                        return null;
                    }
                    Q q = tVar.j;
                    if (!((Boolean) ((kotlinx.coroutines.flow.p) q.l.b).getValue()).booleanValue()) {
                        return null;
                    }
                    Object value = ((kotlinx.coroutines.flow.p) q.m.b).getValue();
                    C0854j c0854j = value instanceof C0854j ? (C0854j) value : null;
                    if (c0854j == null) {
                        return null;
                    }
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str = String.format("%08x", Arrays.copyOf(new Object[]{Integer.valueOf(c0854j.a)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    jSONObject.put("colors", jSONArray.put("#".concat(str)));
                    return jSONObject.toString();
                }
                com.oplus.systemui.plugins.shared.template.page.entity.g gVar3 = this.g;
                com.oplus.systemui.plugins.shared.template.page.entity.t tVar2 = gVar3 instanceof com.oplus.systemui.plugins.shared.template.page.entity.t ? (com.oplus.systemui.plugins.shared.template.page.entity.t) gVar3 : null;
                if (tVar2 == null) {
                    return null;
                }
                FrameLayout rootView = this.j;
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Rect rect2 = new Rect();
                LinkedHashMap linkedHashMap = tVar2.n;
                w wVar = (w) linkedHashMap.get(UTraceSQLiteHelperKt.COL_INFO);
                if (wVar instanceof e1) {
                    Object obj2 = linkedHashMap.get(UTraceSQLiteHelperKt.COL_INFO);
                    e1 e1Var = obj2 instanceof e1 ? (e1) obj2 : null;
                    if (e1Var == null) {
                        return new Rect();
                    }
                    Intrinsics.checkNotNullParameter(rootView, "rootView");
                    b1 b1Var = e1Var.t;
                    c1 c1VarA = b1Var.a(b1Var.a.s.getCurrentItem());
                    s1 s1Var = c1VarA != null ? c1VarA.b : null;
                    rect = s1Var != null ? s1Var.x(rootView) : new Rect();
                    com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerMultiCardPage", "getImmersiveArea rect=" + rect, null, 8);
                } else {
                    if (wVar instanceof s1) {
                        Object obj3 = linkedHashMap.get(UTraceSQLiteHelperKt.COL_INFO);
                        s1 s1Var2 = obj3 instanceof s1 ? (s1) obj3 : null;
                        return s1Var2 != null ? s1Var2.x(rootView) : new Rect();
                    }
                    if (!(wVar instanceof com.oplus.systemui.plugins.shared.template.section.entity.s)) {
                        return rect2;
                    }
                    Object obj4 = linkedHashMap.get(UTraceSQLiteHelperKt.COL_INFO);
                    com.oplus.systemui.plugins.shared.template.section.entity.s sVar = obj4 instanceof com.oplus.systemui.plugins.shared.template.section.entity.s ? (com.oplus.systemui.plugins.shared.template.section.entity.s) obj4 : null;
                    if (sVar == null) {
                        return new Rect();
                    }
                    Intrinsics.checkNotNullParameter(rootView, "rootView");
                    Rect rect3 = new Rect();
                    int[] iArr = new int[2];
                    sVar.s.getGlobalVisibleRect(rect3);
                    rootView.getLocationOnScreen(iArr);
                    int i2 = rect3.left;
                    int i3 = iArr[0];
                    int i4 = rect3.top;
                    int i5 = iArr[1];
                    rect = new Rect(i2 - i3, i4 - i5, rect3.right - i3, rect3.bottom - i5);
                    com.oplus.systemui.plugins.common.util.o.d("Template", "CardNormalSection", "getImmersiveArea rect=" + rect, null, 8);
                }
                return rect;
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.wrapper.impl.u
    public FrameLayout.LayoutParams d() {
        switch (this.v) {
            case 0:
                return new FrameLayout.LayoutParams(-1, -1);
            default:
                return super.d();
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.wrapper.impl.u, com.oplus.systemui.plugins.shared.api.c
    public SpringAnimWrapper e(Bundle config) {
        switch (this.v) {
            case 1:
                Intrinsics.checkNotNullParameter(config, "config");
                com.oplus.systemui.plugins.shared.template.page.entity.g gVar = this.g;
                com.oplus.systemui.plugins.shared.template.page.entity.h hVar = gVar instanceof com.oplus.systemui.plugins.shared.template.page.entity.h ? (com.oplus.systemui.plugins.shared.template.page.entity.h) gVar : null;
                if (hVar != null) {
                    return hVar.e(config);
                }
                return null;
            default:
                return super.e(config);
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.wrapper.impl.u
    public final com.oplus.systemui.plugins.shared.template.page.entity.g g(Object obj) {
        com.oplus.systemui.plugins.shared.data.model.b bVar;
        List listB;
        Object vm;
        com.oplus.systemui.plugins.shared.data.model.b bVar2;
        List listB2;
        com.oplus.systemui.plugins.shared.template.page.entity.c lVar;
        switch (this.v) {
            case 0:
                LiveAlertMiniCardStyle pageStyle = (LiveAlertMiniCardStyle) obj;
                Intrinsics.checkNotNullParameter(pageStyle, "pageState");
                e eVar = new e(this);
                this.w = new e(this);
                kotlinx.coroutines.flow.p pVar = this.n;
                com.heytap.log.collect.auto.d dVar = new com.heytap.log.collect.auto.d(22, pVar, this);
                kotlinx.coroutines.flow.o oVar = new kotlinx.coroutines.flow.o();
                com.oplus.systemui.plugins.shared.data.model.c cVarA = ((com.oplus.systemui.plugins.shared.data.model.g) pVar.getValue()).a(LiveAlertMiniCardStyle.class, this.d);
                if (cVarA == null || (listB = cVarA.b()) == null || (bVar = (com.oplus.systemui.plugins.shared.data.model.b) L6.d0(listB, 0)) == null) {
                    bVar = new com.oplus.systemui.plugins.shared.data.model.b(null, 0, 0, null, kotlin.collections.a.E(), null, null, 479);
                }
                W7 coroutineScope = this.p;
                C0294jj c0294jjF = kotlinx.coroutines.flow.c.f(dVar, coroutineScope, oVar, bVar);
                C0294jj c0294jjF2 = kotlinx.coroutines.flow.c.f(new com.oplus.systemui.plugins.shared.template.page.viewmodel.s(pVar, 2), coroutineScope, new kotlinx.coroutines.flow.o(), ((com.oplus.systemui.plugins.shared.data.model.g) pVar.getValue()).b);
                e eVar2 = (e) this.w;
                Context context = this.a;
                Q vm2 = new Q(context, coroutineScope, c0294jjF, c0294jjF2, this.e, eVar, eVar2);
                Intrinsics.checkNotNullParameter(context, "context");
                Context hostContext = this.b;
                Intrinsics.checkNotNullParameter(hostContext, "hostContext");
                Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
                Intrinsics.checkNotNullParameter(pageStyle, "pageStyle");
                Intrinsics.checkNotNullParameter(vm2, "vm");
                if (com.oplus.systemui.plugins.shared.template.page.factory.a.a[pageStyle.ordinal()] != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.mini_card_page_root, (ViewGroup) null);
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                com.oplus.systemui.plugins.shared.template.page.entity.k kVar = new com.oplus.systemui.plugins.shared.template.page.entity.k(context, hostContext, vm2, (ViewGroup) viewInflate);
                e eVar3 = (e) this.w;
                if (eVar3 != null) {
                    kVar.j(eVar3);
                }
                return kVar;
            default:
                LiveAlertCardStyle pageStyle2 = (LiveAlertCardStyle) obj;
                Intrinsics.checkNotNullParameter(pageStyle2, "pageState");
                l lVar2 = new l(this, 1);
                this.w = new l(this, 0);
                LiveAlertCardStyle liveAlertCardStyle = LiveAlertCardStyle.h;
                String str = this.d;
                Context context2 = this.a;
                W7 coroutineScope2 = this.p;
                kotlinx.coroutines.flow.p pVar2 = this.e;
                kotlinx.coroutines.flow.p pVar3 = this.n;
                if (pageStyle2 == liveAlertCardStyle) {
                    p pVar4 = new p(pVar3, this, 0);
                    kotlinx.coroutines.flow.o oVar2 = new kotlinx.coroutines.flow.o();
                    com.oplus.systemui.plugins.shared.data.model.c cVarA2 = ((com.oplus.systemui.plugins.shared.data.model.g) pVar3.getValue()).a(LiveAlertCardStyle.class, str);
                    if (cVarA2 == null) {
                        cVarA2 = new com.oplus.systemui.plugins.shared.data.media.parse.d();
                    }
                    vm = new B(context2, coroutineScope2, kotlinx.coroutines.flow.c.f(pVar4, coroutineScope2, oVar2, cVarA2), kotlinx.coroutines.flow.c.f(new com.oplus.systemui.plugins.shared.template.page.viewmodel.s(pVar3, 4), coroutineScope2, new kotlinx.coroutines.flow.o(), ((com.oplus.systemui.plugins.shared.data.model.g) pVar3.getValue()).b), pVar2, lVar2, this.w);
                } else {
                    p pVar5 = new p(pVar3, this, 1);
                    kotlinx.coroutines.flow.o oVar3 = new kotlinx.coroutines.flow.o();
                    com.oplus.systemui.plugins.shared.data.model.c cVarA3 = ((com.oplus.systemui.plugins.shared.data.model.g) pVar3.getValue()).a(LiveAlertCardStyle.class, str);
                    if (cVarA3 == null || (listB2 = cVarA3.b()) == null || (bVar2 = (com.oplus.systemui.plugins.shared.data.model.b) L6.d0(listB2, 0)) == null) {
                        bVar2 = new com.oplus.systemui.plugins.shared.data.model.b(null, 0, 0, null, kotlin.collections.a.E(), null, null, 479);
                    }
                    vm = new Q(context2, coroutineScope2, kotlinx.coroutines.flow.c.f(pVar5, coroutineScope2, oVar3, bVar2), kotlinx.coroutines.flow.c.f(new com.oplus.systemui.plugins.shared.template.page.viewmodel.s(pVar3, 5), coroutineScope2, new kotlinx.coroutines.flow.o(), ((com.oplus.systemui.plugins.shared.data.model.g) pVar3.getValue()).b), pVar2, lVar2, this.w);
                }
                Intrinsics.checkNotNullParameter(context2, "context");
                Context hostContext2 = this.b;
                Intrinsics.checkNotNullParameter(hostContext2, "hostContext");
                Intrinsics.checkNotNullParameter(coroutineScope2, "coroutineScope");
                Intrinsics.checkNotNullParameter(pageStyle2, "pageStyle");
                Intrinsics.checkNotNullParameter(vm, "vm");
                int iOrdinal = pageStyle2.ordinal();
                if (iOrdinal == 7) {
                    View viewInflate2 = LayoutInflater.from(context2).inflate(R.layout.multi_page_root, (ViewGroup) null);
                    Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type android.view.ViewGroup");
                    lVar = new com.oplus.systemui.plugins.shared.template.page.entity.l(context2, hostContext2, (B) vm, (ViewGroup) viewInflate2);
                } else if (iOrdinal == 8 || iOrdinal == 9) {
                    View viewInflate3 = LayoutInflater.from(context2).inflate(R.layout.media_card_page_root, (ViewGroup) null);
                    Intrinsics.checkNotNull(viewInflate3, "null cannot be cast to non-null type android.view.ViewGroup");
                    lVar = new com.oplus.systemui.plugins.shared.template.page.entity.t(context2, hostContext2, (Q) vm, (ViewGroup) viewInflate3);
                } else {
                    View viewInflate4 = LayoutInflater.from(context2).inflate(R.layout.single_card_page_root, (ViewGroup) null);
                    Intrinsics.checkNotNull(viewInflate4, "null cannot be cast to non-null type android.view.ViewGroup");
                    lVar = new com.oplus.systemui.plugins.shared.template.page.entity.t(context2, hostContext2, (Q) vm, (ViewGroup) viewInflate4);
                }
                com.oplus.systemui.plugins.common.util.o.d("Template", "NormalCardWrapper", lVar + " " + this.w, null, 8);
                com.oplus.systemui.plugins.shared.template.animator.page.d dVar2 = this.w;
                if (dVar2 != null) {
                    lVar.j(dVar2);
                }
                com.heytap.log.collect.auto.d listener = new com.heytap.log.collect.auto.d(25, lVar, this);
                Intrinsics.checkNotNullParameter(listener, "listener");
                com.oplus.systemui.plugins.shared.template.animator.transition.c cVar = (com.oplus.systemui.plugins.shared.template.animator.transition.c) lVar.c.getValue();
                cVar.getClass();
                Intrinsics.checkNotNullParameter(listener, "listener");
                cVar.c = listener;
                return lVar;
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.wrapper.impl.u
    public ViewGroup.LayoutParams i() {
        switch (this.v) {
            case 0:
                return new FrameLayout.LayoutParams(-1, -1);
            default:
                return super.i();
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.wrapper.impl.u
    public final Object m(com.oplus.systemui.plugins.shared.data.model.g templateData) {
        LiveAlertMiniCardStyle liveAlertMiniCardStyle;
        LiveAlertCardStyle liveAlertCardStyle;
        switch (this.v) {
            case 0:
                Intrinsics.checkNotNullParameter(templateData, "templateData");
                com.oplus.systemui.plugins.shared.data.model.c cVarA = templateData.a(LiveAlertMiniCardStyle.class, this.d);
                return (cVarA == null || (liveAlertMiniCardStyle = (LiveAlertMiniCardStyle) cVarA.c()) == null) ? LiveAlertMiniCardStyle.b : liveAlertMiniCardStyle;
            default:
                Intrinsics.checkNotNullParameter(templateData, "templateData");
                com.oplus.systemui.plugins.shared.data.model.c cVarA2 = templateData.a(LiveAlertCardStyle.class, this.d);
                return (cVarA2 == null || (liveAlertCardStyle = (LiveAlertCardStyle) cVarA2.c()) == null) ? LiveAlertCardStyle.b : liveAlertCardStyle;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, Context hostContext, Handler workHandler, Bundle bundle, com.oplus.systemui.plugins.shared.data.model.g initData) {
        super(context, hostContext, workHandler, bundle, initData, "card");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(workHandler, "workHandler");
        Intrinsics.checkNotNullParameter(initData, "initData");
        this.w = new l(this, 2);
    }
}
