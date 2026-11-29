package com.oplus.systemui.livealert.seedling.origin;

import android.animation.Animator;
import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import com.android.systemui.plugins.anim.SpringAnimWrapper;
import com.oplus.seedling.sdk.seedling.ISeedling;
import com.oplus.seedling.sdk.seedling.ISeedlingKt;
import com.oplus.seedling.sdk.seedling.IViewStatusListener;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;
import com.oplus.systemui.plugins.livealert.lib.ViewStatus;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.r8.C0253i5;
import com.oplus.systemui.plugins.r8.Pa;
import com.oplus.wrapper.os.Trace;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import pantanal.app.Card;
import pantanal.app.SeedlingCard;

/* JADX INFO: loaded from: classes.dex */
public final class F extends com.oplus.systemui.plugins.livealert.lib.a implements com.oplus.systemui.plugins.livealert.lib.h, IViewStatusListener, com.oplus.systemui.plugins.livealert.lib.f {
    public final v b;
    public final ViewSize c;
    public com.oplus.systemui.plugins.livealert.lib.i d;
    public com.oplus.systemui.plugins.livealert.lib.k e;
    public boolean f;
    public boolean g;
    public boolean h;
    public String i;
    public boolean j;
    public boolean k;
    public final com.oplus.systemui.livealert.classic.origin.n l;

    public F(v seedlingDataModel, ViewSize viewSize) {
        Intrinsics.checkNotNullParameter(seedlingDataModel, "seedlingDataModel");
        Intrinsics.checkNotNullParameter(viewSize, "viewSize");
        this.b = seedlingDataModel;
        this.c = viewSize;
        this.j = true;
        this.l = new com.oplus.systemui.livealert.classic.origin.n(2, this);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void A(int i) throws JSONException {
        v vVar = this.b;
        if (vVar.d == EntryType.ENTRY_NOTIFICATION) {
            if (this.c == ViewSize.c) {
                return;
            }
        }
        Card card = vVar.E;
        SeedlingCard seedlingCard = card instanceof SeedlingCard ? (SeedlingCard) card : null;
        View viewF = f(true);
        if (seedlingCard == null || viewF == null) {
            return;
        }
        Bundle it = new Bundle();
        Intrinsics.checkNotNullParameter(it, "it");
        it.putInt("lockImmersiveState", i);
        Unit unit = Unit.a;
        seedlingCard.setDynamicConfiguration(viewF, it);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void B(boolean z) throws JSONException {
        if (this.c == ViewSize.c) {
            View viewF = f(true);
            if (viewF != null) {
                this.k = z;
                ISeedling iSeedling = this.b.F;
                if (iSeedling != null) {
                    iSeedling.notifyCanStartAnimation(viewF, this.j && !z);
                }
            }
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void E() {
        ISeedling iSeedling = this.b.F;
        if (iSeedling != null) {
            iSeedling.notifyLiteReload();
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void F(int i) {
        v vVar = this.b;
        if (vVar.d == EntryType.ENTRY_NOTIFICATION) {
            if (this.c == ViewSize.c) {
                return;
            }
        }
        Card card = vVar.E;
        SeedlingCard seedlingCard = card instanceof SeedlingCard ? (SeedlingCard) card : null;
        View viewF = f(true);
        if (seedlingCard == null || viewF == null) {
            return;
        }
        Bundle it = new Bundle();
        Intrinsics.checkNotNullParameter(it, "it");
        it.putInt("setDisplayMode", i);
        Unit unit = Unit.a;
        seedlingCard.setDynamicConfiguration(viewF, it);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void G(boolean z) {
        J(new com.oplus.systemui.livealert.classic.origin.g(20, z));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void H(int i) {
        ISeedling iSeedling;
        v vVar = this.b;
        Card card = vVar.E;
        SeedlingCard seedlingCard = card instanceof SeedlingCard ? (SeedlingCard) card : null;
        View viewF = f(true);
        if (viewF != null) {
            int iOrdinal = vVar.i().ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                ISeedling iSeedling2 = vVar.F;
                if (iSeedling2 != null) {
                    iSeedling2.setMaxHeight(viewF, i);
                    return;
                }
                return;
            }
            Object viewProperty = seedlingCard != null ? seedlingCard.getViewProperty(viewF, "capsuleState") : null;
            Integer num = viewProperty instanceof Integer ? (Integer) viewProperty : null;
            if ((num != null ? num.intValue() : -1) != 0 || (iSeedling = vVar.F) == null) {
                return;
            }
            iSeedling.setMaxHeight(viewF, i);
        }
    }

    public final void I(Context context) {
        v vVar = this.b;
        if (vVar.d != EntryType.ENTRY_NOTIFICATION) {
            com.oplus.systemui.plugins.common.util.o.d("Notification", "SeedlingViewWrapper", "notification hide - return.", null, 8);
            return;
        }
        com.oplus.systemui.plugins.common.util.o.d("Notification", "SeedlingViewWrapper", "notification hide. viewSize:" + this.c, null, 8);
        Card card = vVar.E;
        if ((card instanceof SeedlingCard ? (SeedlingCard) card : null) == null || !this.g) {
            return;
        }
        this.g = false;
        vVar.z.onHide();
        boolean z = ((com.oplus.systemui.plugins.seedling.state.q) ((com.oplus.systemui.plugins.baseservice.d) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.d.class))).c.b;
        StringBuilder sb = new StringBuilder("notification onHide - ");
        String str = vVar.C;
        sb.append(str);
        com.oplus.systemui.plugins.common.util.o.t("Track", "SeedlingViewWrapper", sb.toString());
        com.heytap.log.core.bean.c cVar = com.oplus.systemui.plugins.common.track.k.g;
        com.oplus.systemui.plugins.common.track.k kVarR = cVar.r();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", str);
        Unit unit = Unit.a;
        kVarR.h(context, this.b, 5, z, jSONObject.toString());
        com.oplus.systemui.plugins.common.track.k kVarR2 = cVar.r();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("key", str);
        kVarR2.h(context, this.b, 4, z, jSONObject2.toString());
    }

    public final void J(Function1 function1) {
        v vVar = this.b;
        if (vVar.d == EntryType.ENTRY_NOTIFICATION) {
            if (this.c == ViewSize.c) {
                return;
            }
        }
        Card card = vVar.E;
        SeedlingCard seedlingCard = card instanceof SeedlingCard ? (SeedlingCard) card : null;
        View viewF = f(true);
        if (seedlingCard == null || viewF == null) {
            return;
        }
        Bundle bundle = new Bundle();
        function1.invoke(bundle);
        seedlingCard.setDynamicConfiguration(viewF, bundle);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.f
    public final EmptyList a(Bundle config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return EmptyList.b;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.h
    public final Object b(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        View viewF = f(true);
        if (viewF == null) {
            return null;
        }
        Card card = this.b.E;
        SeedlingCard seedlingCard = card instanceof SeedlingCard ? (SeedlingCard) card : null;
        Object viewProperty = seedlingCard != null ? seedlingCard.getViewProperty(viewF, key) : null;
        if (Intrinsics.areEqual(key, "contentBgColor")) {
            this.i = viewProperty instanceof String ? (String) viewProperty : null;
        }
        return viewProperty;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.h
    public final ViewSize d() {
        return this.c;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.f
    public final void e(ViewStatus targetStatus) {
        Intrinsics.checkNotNullParameter(targetStatus, "targetStatus");
        J(new E(targetStatus, 1));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.h
    public final View f(boolean z) throws JSONException {
        View viewBySize;
        Object viewProperty;
        List<View> viewListBySize;
        v vVar = this.b;
        EntryType entryType = vVar.d;
        EntryType entryType2 = EntryType.ENTRY_STATUS_BAR;
        ViewSize viewSize = this.c;
        View viewBySize2 = null;
        if (entryType == entryType2) {
            ISeedling iSeedling = vVar.F;
            if (iSeedling != null && (viewListBySize = iSeedling.getViewListBySize(com.heytap.log.core.bean.b.P(viewSize))) != null) {
                viewBySize2 = viewListBySize.size() > 0 ? viewListBySize.get(0) : null;
            }
        } else if (entryType == EntryType.ENTRY_NOTIFICATION) {
            ISeedling iSeedling2 = vVar.F;
            if (iSeedling2 == null || (viewBySize = iSeedling2.getViewBySize(9)) == null) {
                ISeedling iSeedling3 = vVar.F;
                viewBySize = iSeedling3 != null ? iSeedling3.getViewBySize(8) : null;
            }
            if (viewSize == ViewSize.c && viewBySize != null) {
                ISeedling iSeedling4 = vVar.F;
                if (iSeedling4 != null) {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("lockscreenCapsuleTextColor", z ? "#FFFFFFFF" : "#E5000000");
                    jSONObject2.put("isDark", z ? "true" : "false");
                    Unit unit = Unit.a;
                    jSONObject.put("lockscreenCapsuleView", jSONObject2);
                    String string = jSONObject.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    viewProperty = iSeedling4.getViewProperty(viewBySize, string);
                } else {
                    viewProperty = null;
                }
                viewBySize2 = viewProperty instanceof View ? (View) viewProperty : null;
                com.oplus.systemui.plugins.common.util.o.t("StatusBar", "SeedlingViewWrapper", "getView() ,isDark = " + z + " largCard = " + viewBySize + "  capsuleCard = " + viewBySize2);
            } else if (viewSize == ViewSize.f) {
                viewBySize2 = viewBySize;
            } else {
                ISeedling iSeedling5 = vVar.F;
                if (iSeedling5 != null) {
                    viewBySize2 = iSeedling5.getViewBySize(com.heytap.log.core.bean.b.P(viewSize));
                }
            }
        } else {
            ISeedling iSeedling6 = vVar.F;
            if (iSeedling6 != null) {
                viewBySize2 = iSeedling6.getViewBySize(com.heytap.log.core.bean.b.P(viewSize));
            }
        }
        EntryType entryType3 = vVar.d;
        if (viewBySize2 != null && entryType3 == EntryType.ENTRY_NOTIFICATION && !this.h && (viewSize == ViewSize.e || viewSize == ViewSize.d)) {
            viewBySize2.addOnAttachStateChangeListener(this.l);
            this.h = true;
        }
        if (viewBySize2 == null) {
            com.oplus.systemui.plugins.common.util.o.B("StatusBar", "SeedlingViewWrapper", "getView null, " + entryType3 + "  " + viewSize + "  " + vVar.A, 8);
        }
        return viewBySize2;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.h
    public final void g(com.oplus.systemui.plugins.livealert.lib.k kVar) {
        this.e = kVar;
        View viewF = f(true);
        if (viewF != null) {
            Card card = this.b.E;
            SeedlingCard seedlingCard = card instanceof SeedlingCard ? (SeedlingCard) card : null;
            if (seedlingCard != null) {
                seedlingCard.setViewStatusListener(viewF, this);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.f
    public final void h(boolean z) throws JSONException {
        View viewF = f(true);
        if (viewF != null) {
            this.j = z;
            ISeedling iSeedling = this.b.F;
            if (iSeedling != null) {
                iSeedling.notifyCanStartAnimation(viewF, z && !this.k);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.f
    public final void i() {
        J(new com.oplus.systemui.livealert.classic.origin.m(7));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    @Override // com.oplus.systemui.plugins.livealert.lib.f
    public final Animator j(String key) throws JSONException {
        Object viewProperty;
        Intrinsics.checkNotNullParameter(key, "key");
        View viewF = f(true);
        if (viewF != null) {
            Card card = this.b.E;
            SeedlingCard seedlingCard = card instanceof SeedlingCard ? (SeedlingCard) card : null;
            if (seedlingCard != null) {
                viewProperty = seedlingCard.getViewProperty(viewF, key);
            } else {
                viewProperty = null;
            }
        } else {
            viewProperty = null;
        }
        if (viewProperty instanceof Animator) {
            return (Animator) viewProperty;
        }
        return null;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.f
    public final void k(ViewStatus startStatus) {
        Intrinsics.checkNotNullParameter(startStatus, "startStatus");
        J(new E(startStatus, 0));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.h
    public final void m(com.oplus.systemui.plugins.livealert.lib.i iVar) {
        this.d = iVar;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.f
    public final SpringAnimWrapper n(Bundle config) {
        Intrinsics.checkNotNullParameter(config, "config");
        int i = config.getInt("animType");
        int i2 = config.getInt("fromState", 0);
        int i3 = config.getInt("toState", 0);
        int i4 = config.getInt("cardSize", 1);
        if (i != 1 || i2 != 2 || i4 != 3) {
            return null;
        }
        com.oplus.systemui.plugins.common.util.o.d("Notification", "SeedlingViewWrapper", AbstractC0517rj.k(com.heytap.log.a.n("[getImmersiveSpringAnimation] animType = ", i, i2, ", fromState = ", ", toState = "), i3, i4, ", cardSize = "), null, 8);
        C0020f c0020f = new C0020f();
        C0086c5 animation = new C0086c5(new Pa());
        C0253i5 c0253i5 = new C0253i5();
        c0253i5.a(0.0f);
        c0253i5.b(0.4f);
        animation.h(0.00390625f);
        c0253i5.i = 0.0f;
        animation.z = c0253i5;
        animation.c = 0.0f;
        animation.j(1.0f);
        Intrinsics.checkNotNullParameter(animation, "animation");
        ArrayList arrayList = c0020f.a;
        if (!arrayList.contains(animation)) {
            com.oplus.systemui.plugins.common.util.o.d("Template", "DefaultSpringWrapper", "[manageAnimation] " + animation + ", running: " + animation.i + ", internal: " + c0020f.c, null, 8);
            arrayList.add(animation);
            if (animation.i && !c0020f.c) {
                c0020f.c = true;
                c0020f.b();
            }
            animation.a(new C0019e(0, animation, c0020f));
        }
        return c0020f;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void o(boolean z) throws JSONException {
        v vVar = this.b;
        if (vVar.d == EntryType.ENTRY_NOTIFICATION) {
            if (this.c == ViewSize.c) {
                return;
            }
        }
        Card card = vVar.E;
        SeedlingCard seedlingCard = card instanceof SeedlingCard ? (SeedlingCard) card : null;
        View viewF = f(true);
        if (seedlingCard == null || viewF == null) {
            return;
        }
        Bundle it = new Bundle();
        Intrinsics.checkNotNullParameter(it, "it");
        it.putBoolean("blockViewUpdate", z);
        Unit unit = Unit.a;
        seedlingCard.setDynamicConfiguration(viewF, it);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.oplus.seedling.sdk.seedling.IViewStatusListener
    public final void onStatusChanged(String str, Bundle bundle) {
        com.oplus.systemui.plugins.livealert.lib.k kVar;
        com.oplus.systemui.plugins.livealert.lib.k kVar2;
        com.oplus.systemui.plugins.livealert.lib.k kVar3;
        com.oplus.systemui.plugins.livealert.lib.k kVar4;
        if (bundle == null) {
            com.oplus.systemui.plugins.common.util.o.B("StatusBar", "SeedlingViewWrapper", "onStatusChanged params or view null", 8);
            return;
        }
        com.oplus.systemui.plugins.common.util.o.t("StatusBar", "SeedlingViewWrapper", "onStatusChanged event:" + str);
        long j = Trace.TRACE_TAG_VIEW;
        Trace.traceBegin(j, "onStatusChanged " + str);
        if (str != null) {
            switch (str.hashCode()) {
                case -1948534917:
                    if (str.equals("StrokeColorChange") && (kVar = this.e) != null) {
                        kVar.m(bundle);
                    }
                    break;
                case -455139192:
                    if (str.equals("SizeChangeAnimationEnd") && (kVar2 = this.e) != null) {
                        kVar2.q(bundle);
                    }
                    break;
                case 711009487:
                    if (str.equals("SizeChangeAnimationStart")) {
                        com.oplus.systemui.plugins.common.util.o.d("StatusBar", "SeedlingViewWrapper", "onStatusChanged SizeChangeAnimationStart: " + bundle, null, 8);
                        com.oplus.systemui.plugins.livealert.lib.k kVar5 = this.e;
                        if (kVar5 != null) {
                            kVar5.x(bundle);
                        }
                    }
                    break;
                case 814100552:
                    if (str.equals("onExtensionClick") && (kVar3 = this.e) != null) {
                        kVar3.p(bundle);
                    }
                    break;
                case 956962056:
                    if (str.equals("EngineUpdateDataFinish")) {
                        com.oplus.systemui.plugins.common.util.n.a(new x(1, this));
                    }
                    break;
                case 1984957126:
                    if (str.equals("SizeChangeAnimationProcessing") && (kVar4 = this.e) != null) {
                        kVar4.d(bundle);
                    }
                    break;
            }
        }
        Trace.traceEnd(j);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void p(Bundle currentUiConfig) throws JSONException {
        Intrinsics.checkNotNullParameter(currentUiConfig, "currentUiConfig");
        if (currentUiConfig.isEmpty()) {
            return;
        }
        v vVar = this.b;
        if (vVar.d == EntryType.ENTRY_NOTIFICATION) {
            if (this.c == ViewSize.c) {
                return;
            }
        }
        Card card = vVar.E;
        SeedlingCard seedlingCard = card instanceof SeedlingCard ? (SeedlingCard) card : null;
        View viewF = f(true);
        if (seedlingCard == null || viewF == null) {
            return;
        }
        Bundle it = new Bundle();
        Intrinsics.checkNotNullParameter(it, "it");
        it.putAll(currentUiConfig);
        Unit unit = Unit.a;
        seedlingCard.setDynamicConfiguration(viewF, it);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.h
    public final Boolean performClick(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        linkedHashMap.put(ISeedlingKt.PARAM_KEY_CARD_SIZE, Integer.valueOf(com.heytap.log.core.bean.b.P(this.c)));
        ISeedling iSeedling = this.b.F;
        if (iSeedling != null) {
            return Boolean.valueOf(iSeedling.performCardClickAction(linkedHashMap));
        }
        return null;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void s(RectF rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        J(new com.oplus.systemui.livealert.classic.origin.i(rect, 2));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void t(int i) {
        J(new com.oplus.systemui.livealert.classic.origin.f(i, 8));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void u(int i) throws JSONException {
        v vVar = this.b;
        if (vVar.d == EntryType.ENTRY_NOTIFICATION) {
            if (this.c == ViewSize.c) {
                return;
            }
        }
        Card card = vVar.E;
        SeedlingCard seedlingCard = card instanceof SeedlingCard ? (SeedlingCard) card : null;
        View viewF = f(true);
        if (seedlingCard == null || viewF == null) {
            return;
        }
        Bundle it = new Bundle();
        Intrinsics.checkNotNullParameter(it, "it");
        it.putInt("enableLight", i);
        Unit unit = Unit.a;
        seedlingCard.setDynamicConfiguration(viewF, it);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void v(boolean z) {
        v vVar = this.b;
        if (vVar.d == EntryType.ENTRY_NOTIFICATION) {
            if (this.c == ViewSize.c) {
                return;
            }
        }
        Card card = vVar.E;
        SeedlingCard seedlingCard = card instanceof SeedlingCard ? (SeedlingCard) card : null;
        View viewF = f(true);
        if (seedlingCard == null || viewF == null) {
            return;
        }
        Bundle it = new Bundle();
        Intrinsics.checkNotNullParameter(it, "it");
        it.putBoolean("isDark", z);
        Unit unit = Unit.a;
        seedlingCard.setDynamicConfiguration(viewF, it);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void w(String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        v vVar = this.b;
        if (vVar.d == EntryType.ENTRY_NOTIFICATION) {
            if (this.c == ViewSize.c) {
                return;
            }
        }
        Card card = vVar.E;
        SeedlingCard seedlingCard = card instanceof SeedlingCard ? (SeedlingCard) card : null;
        View viewF = f(true);
        if (seedlingCard == null || viewF == null) {
            return;
        }
        Bundle it = new Bundle();
        Intrinsics.checkNotNullParameter(it, "it");
        it.putString("lockscreenCapsuleTextColor", color);
        Unit unit = Unit.a;
        seedlingCard.setDynamicConfiguration(viewF, it);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void x(float f) {
        J(new com.oplus.systemui.livealert.classic.origin.l(f, 2));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void y(boolean z) {
        v vVar = this.b;
        if (vVar.d == EntryType.ENTRY_NOTIFICATION) {
            if (this.c == ViewSize.c) {
                return;
            }
        }
        Card card = vVar.E;
        SeedlingCard seedlingCard = card instanceof SeedlingCard ? (SeedlingCard) card : null;
        View viewF = f(true);
        if (seedlingCard == null || viewF == null) {
            return;
        }
        Bundle it = new Bundle();
        Intrinsics.checkNotNullParameter(it, "it");
        it.putBoolean("needDisplayStroke", z);
        Unit unit = Unit.a;
        seedlingCard.setDynamicConfiguration(viewF, it);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void z(boolean z) throws JSONException {
        v vVar = this.b;
        if (vVar.d == EntryType.ENTRY_NOTIFICATION) {
            if (this.c == ViewSize.c) {
                return;
            }
        }
        Card card = vVar.E;
        SeedlingCard seedlingCard = card instanceof SeedlingCard ? (SeedlingCard) card : null;
        View viewF = f(true);
        if (seedlingCard == null || viewF == null) {
            return;
        }
        Bundle it = new Bundle();
        Intrinsics.checkNotNullParameter(it, "it");
        it.putBoolean("isAlwaysOnDisplayMode", z);
        Unit unit = Unit.a;
        seedlingCard.setDynamicConfiguration(viewF, it);
    }
}
