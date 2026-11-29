package com.oplus.systemui.plugins.shared.template.page.entity;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import com.android.systemui.plugins.anim.SpringAnimWrapper;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.A6;
import com.oplus.systemui.plugins.r8.AbstractC0249i1;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.r8.V8;
import com.oplus.systemui.plugins.shared.data.model.LACardSectionStyle;
import com.oplus.systemui.plugins.shared.template.component.media.view.DirectionAwareSeekBar;
import com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a;
import com.oplus.systemui.plugins.shared.template.component.view.CustomProgressBarView;
import com.oplus.systemui.plugins.shared.template.component.view.ProgressBarSubView;
import com.oplus.systemui.plugins.shared.template.page.view.PageBackgroundView;
import com.oplus.systemui.plugins.shared.template.page.viewmodel.Q;
import com.oplus.systemui.plugins.shared.template.section.entity.w;
import com.oplus.systemui.plugins.shared.template.section.media.K0;
import com.oplus.systemui.plugins.shared.template.section.media.M;
import com.oplus.systemui.plugins.shared.template.section.media.S0;
import com.oplus.systemui.plugins.shared.template.section.media.T0;
import com.oplus.systemui.plugins.shared.template.section.media.c1;
import com.oplus.systemui.plugins.shared.template.section.media.e1;
import com.oplus.systemui.plugins.shared.template.section.media.i1;
import com.oplus.systemui.plugins.shared.template.section.media.s1;
import com.oplus.utrace.db.UTraceSQLiteHelperKt;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class t extends u implements h {
    public static final /* synthetic */ int y = 0;
    public final Context h;
    public final Context i;
    public final Q j;
    public final ViewGroup k;
    public final int l;
    public com.oplus.systemui.plugins.shared.template.common.a m;
    public final LinkedHashMap n;
    public final ViewGroup o;
    public final LinearLayout p;
    public final ViewGroup q;
    public final ViewGroup r;
    public final ViewGroup s;
    public final ViewGroup t;
    public final PageBackgroundView u;
    public final InterfaceC0206ge v;
    public final Object w;
    public int x;

    public t(Context context, Context hostContext, Q vm, ViewGroup rootView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.h = context;
        this.i = hostContext;
        this.j = vm;
        this.k = rootView;
        this.l = context.getResources().getDimensionPixelSize(R.dimen.card_stroke_width);
        PageBackgroundView pageBackgroundView = null;
        this.n = kotlin.collections.a.K(new Pair("header", null), new Pair(UTraceSQLiteHelperKt.COL_INFO, null), new Pair("assist", null), new Pair("divider", null), new Pair("extension", null));
        View viewFindViewById = rootView.findViewById(R.id.section_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        this.o = viewGroup;
        this.p = (LinearLayout) rootView.findViewById(R.id.section_info_row);
        View viewFindViewById2 = rootView.findViewById(R.id.section_info);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById2;
        this.q = viewGroup2;
        View viewFindViewById3 = rootView.findViewById(R.id.section_assist);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        ViewGroup viewGroup3 = (ViewGroup) viewFindViewById3;
        this.r = viewGroup3;
        View viewFindViewById4 = rootView.findViewById(R.id.section_divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        ViewGroup viewGroup4 = (ViewGroup) viewFindViewById4;
        this.s = viewGroup4;
        View viewFindViewById5 = rootView.findViewById(R.id.section_extension);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        ViewGroup viewGroup5 = (ViewGroup) viewFindViewById5;
        this.t = viewGroup5;
        if (com.oplus.systemui.plugins.common.util.a.b()) {
            ViewStub viewStub = (ViewStub) rootView.findViewById(R.id.page_bg_stub);
            View viewInflate = viewStub != null ? viewStub.inflate() : null;
            PageBackgroundView pageBackgroundView2 = viewInflate instanceof PageBackgroundView ? (PageBackgroundView) viewInflate : null;
            if (pageBackgroundView2 != null) {
                int iB = com.oplus.systemui.plugins.common.util.k.b();
                boolean z = ((com.oplus.systemui.plugins.shared.data.model.h) vm.g.getValue()).x;
                pageBackgroundView2.e = iB;
                pageBackgroundView2.f = z;
                pageBackgroundView2.b();
                pageBackgroundView2.setAnimationState(true);
                pageBackgroundView = pageBackgroundView2;
            }
        }
        this.u = pageBackgroundView;
        this.v = kotlin.a.b(new r(this, 0));
        this.w = kotlin.collections.a.J(new Pair("header", viewGroup), new Pair(UTraceSQLiteHelperKt.COL_INFO, viewGroup2), new Pair("assist", viewGroup3), new Pair("divider", viewGroup4), new Pair("extension", viewGroup5));
    }

    public static void n(w wVar) {
        Map mapG;
        Collection<AbstractC0863a> collectionValues;
        if (wVar == null || (mapG = wVar.g()) == null || (collectionValues = mapG.values()) == null) {
            return;
        }
        for (AbstractC0863a abstractC0863a : collectionValues) {
            com.oplus.systemui.plugins.shared.template.component.module.c cVar = abstractC0863a instanceof com.oplus.systemui.plugins.shared.template.component.module.c ? (com.oplus.systemui.plugins.shared.template.component.module.c) abstractC0863a : null;
            if (cVar != null) {
                cVar.o();
            }
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.g
    public final boolean a() {
        if (!this.j.r(this.h)) {
            Object obj = this.n.get(UTraceSQLiteHelperKt.COL_INFO);
            s1 s1Var = obj instanceof s1 ? (s1) obj : null;
            if (s1Var == null || !s1Var.k.q()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.u, com.oplus.systemui.plugins.shared.template.page.entity.g
    public final V8 b() {
        com.oplus.systemui.plugins.common.util.o.t("Template", "SingleCardPage", "card--bind, " + this.n);
        super.b();
        this.m = com.oplus.systemui.plugins.shared.template.common.b.a(this.k, Nf.a.e, new SingleCardPage$bind$1(this, null));
        if (this.v.getValue() == null) {
            return this.m;
        }
        throw new ClassCastException();
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.g
    public final AbstractC0249i1 c() {
        return this.j;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.g
    public final ViewGroup d() {
        return this.k;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.u, com.oplus.systemui.plugins.shared.template.page.entity.g
    public final void dispose() {
        com.oplus.systemui.plugins.common.util.o.t("Template", "SingleCardPage", "card--dispose, " + this.n);
        CustomProgressBarView customProgressBarViewO = o();
        if (customProgressBarViewO != null) {
            customProgressBarViewO.setOnBottomLabelVisibilityChangedListener(null);
        }
        super.dispose();
        com.oplus.systemui.plugins.shared.template.common.a aVar = this.m;
        if (aVar != null) {
            aVar.dispose();
        }
        if (this.v.getValue() != null) {
            throw new ClassCastException();
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.h
    public final SpringAnimWrapper e(Bundle config) {
        final s1 s1Var;
        T0 t0;
        Intrinsics.checkNotNullParameter(config, "config");
        int i = config.getInt("fromState", 0);
        final int i2 = config.getInt("toState", 0);
        LinkedHashMap linkedHashMap = this.n;
        com.oplus.systemui.plugins.common.util.o.t("Template", "SingleCardPage", "getSpringAnimations. _sections[info]:" + linkedHashMap.get(UTraceSQLiteHelperKt.COL_INFO));
        Object obj = linkedHashMap.get(UTraceSQLiteHelperKt.COL_INFO);
        e1 e1Var = obj instanceof e1 ? (e1) obj : null;
        if (e1Var != null) {
            c1 c1VarA = e1Var.t.a(e1Var.s.getCurrentItem());
            if (c1VarA != null && (s1Var = c1VarA.b) != null && (t0 = s1Var.a0) != null) {
                Function1 onTransitionChange = new Function1() { // from class: com.oplus.systemui.plugins.shared.template.section.media.j1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        C0086c5 c0086c5;
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        s1 s1Var2 = s1Var;
                        s1Var2.J = zBooleanValue;
                        K0 k0 = s1Var2.k;
                        if (zBooleanValue) {
                            DirectionAwareSeekBar directionAwareSeekBar = s1Var2.G;
                            A6 a6 = directionAwareSeekBar.O;
                            if (a6 != null && (c0086c5 = a6.a) != null && c0086c5.i) {
                                a6.a();
                            }
                            directionAwareSeekBar.s(((Number) ((kotlinx.coroutines.flow.p) k0.r.b).getValue()).intValue(), false, false);
                        }
                        if (!zBooleanValue && i2 == 1) {
                            s1Var2.A.d(((Boolean) ((kotlinx.coroutines.flow.p) k0.Q.b).getValue()).booleanValue());
                            s1Var2.B.d(((Boolean) ((kotlinx.coroutines.flow.p) k0.Q.b).getValue()).booleanValue());
                        }
                        return Unit.a;
                    }
                };
                i1 onEnterImmersiveBefore = new i1(s1Var, 6);
                i1 onExitImmersiveBefore = new i1(s1Var, 7);
                Intrinsics.checkNotNullParameter(onTransitionChange, "onTransitionChange");
                Intrinsics.checkNotNullParameter(onEnterImmersiveBefore, "onEnterImmersiveBefore");
                Intrinsics.checkNotNullParameter(onExitImmersiveBefore, "onExitImmersiveBefore");
                com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerImmersiveAdapter[section]", "getSpringAnimations fromState:" + i + " toState:" + i2, null, 8);
                S0 s0 = t0.m;
                s0.getClass();
                Intrinsics.checkNotNullParameter(onTransitionChange, "<set-?>");
                s0.a = onTransitionChange;
                Intrinsics.checkNotNullParameter(onEnterImmersiveBefore, "<set-?>");
                s0.b = onEnterImmersiveBefore;
                Intrinsics.checkNotNullParameter(onExitImmersiveBefore, "<set-?>");
                s0.c = onExitImmersiveBefore;
                t0.a().a(i, i2, new Bundle(), false);
                return t0.a();
            }
        }
        return null;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.u
    public final LinkedHashMap k() {
        return this.n;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.Map] */
    @Override // com.oplus.systemui.plugins.shared.template.page.entity.u
    public final void l(String sectionName) throws Throwable {
        CustomProgressBarView customProgressBarViewO;
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        if (Intrinsics.areEqual(sectionName, "extension") && (customProgressBarViewO = o()) != null) {
            customProgressBarViewO.setOnBottomLabelVisibilityChangedListener(null);
        }
        LinkedHashMap linkedHashMap = this.n;
        n((w) linkedHashMap.get(sectionName));
        ?? r2 = this.w;
        ViewGroup viewGroup = (ViewGroup) r2.get(sectionName);
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        w wVar = (w) linkedHashMap.get(sectionName);
        if (wVar != null) {
            wVar.dispose();
        }
        linkedHashMap.put(sectionName, null);
        ViewGroup viewGroup2 = (ViewGroup) r2.get(sectionName);
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        q(((Number) ((kotlinx.coroutines.flow.p) this.j.n.b).getValue()).intValue());
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.Map] */
    @Override // com.oplus.systemui.plugins.shared.template.page.entity.u
    public final void m(String name, Object obj, com.oplus.systemui.plugins.shared.template.section.viewmodel.a sectionViewModel) throws Throwable {
        com.oplus.systemui.plugins.shared.template.section.viewmodel.a k0;
        CustomProgressBarView customProgressBarView;
        CustomProgressBarView customProgressBarViewO;
        int i = 1;
        LACardSectionStyle toStyle = (LACardSectionStyle) obj;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(toStyle, "toStyle");
        Intrinsics.checkNotNullParameter(sectionViewModel, "sectionViewModel");
        LACardSectionStyle lACardSectionStyle = LACardSectionStyle.m;
        Q q = this.j;
        LACardSectionStyle lACardSectionStyle2 = (toStyle == lACardSectionStyle && ((com.oplus.systemui.plugins.shared.data.model.h) q.g.getValue()).m) ? LACardSectionStyle.n : toStyle;
        boolean z = (lACardSectionStyle2 == lACardSectionStyle || lACardSectionStyle2 == LACardSectionStyle.n) ? false : true;
        if (q.r != z) {
            q.r = z;
        }
        int iOrdinal = lACardSectionStyle2.ordinal();
        Context context = this.h;
        if (iOrdinal != 11) {
            k0 = iOrdinal != 12 ? sectionViewModel : new M(context, q.d, q.g, sectionViewModel);
        } else {
            k0 = new K0(q.d, q.g, sectionViewModel, null, AbstractC0423o8.a(Boolean.FALSE));
        }
        com.oplus.systemui.plugins.shared.template.section.factory.b bVar = com.oplus.systemui.plugins.shared.template.section.factory.b.a;
        w wVarA = com.oplus.systemui.plugins.shared.template.section.factory.b.a(context, this.i, lACardSectionStyle2, k0, this);
        if (wVarA != null) {
            LinkedHashMap linkedHashMap = this.n;
            w wVar = (w) linkedHashMap.get(name);
            ?? r5 = this.w;
            com.oplus.systemui.plugins.common.util.o.t("Template", "SingleCardPage", "card--sectionStyleChange: name: " + name + ", toStyle:" + toStyle + ", " + wVarA + ", " + r5.get(name) + " " + this.d);
            if (Intrinsics.areEqual(name, "extension") && (customProgressBarViewO = o()) != null) {
                customProgressBarViewO.setOnBottomLabelVisibilityChangedListener(null);
            }
            n(wVar);
            ViewGroup viewGroup = (ViewGroup) r5.get(name);
            if (viewGroup != null) {
                viewGroup.removeAllViews();
            }
            if (wVar != null) {
                wVar.dispose();
            }
            if (wVarA instanceof s1) {
                ((s1) wVarA).b0 = this.d;
            } else if (wVarA instanceof e1) {
                e1 e1Var = (e1) wVarA;
                e1Var.v = this.d;
                View viewInflate = ((LayoutInflater) e1Var.w.getValue()).inflate(R.layout.media_card_section, (ViewGroup) null, false);
                e1Var.x = viewInflate instanceof ViewGroup ? (ViewGroup) viewInflate : null;
            }
            linkedHashMap.put(name, wVarA);
            if (Intrinsics.areEqual(name, "extension") && lACardSectionStyle2 == LACardSectionStyle.l && (customProgressBarView = (CustomProgressBarView) wVarA.h().findViewById(R.id.custom_progress_bar_view)) != null) {
                customProgressBarView.setProgressHorizontalInset(context.getResources().getDimensionPixelSize(R.dimen.round_corner_radius_notification_card));
                customProgressBarView.setOnBottomLabelVisibilityChangedListener(new r(this, i));
            }
            ViewGroup viewGroup2 = (ViewGroup) r5.get(name);
            if (viewGroup2 != null) {
                viewGroup2.addView(wVarA.h());
            }
            ViewGroup viewGroup3 = (ViewGroup) r5.get(name);
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(0);
            }
            q(((Number) ((kotlinx.coroutines.flow.p) q.n.b).getValue()).intValue());
        }
    }

    public final CustomProgressBarView o() {
        w wVar = (w) this.n.get("extension");
        if (wVar != null && wVar.a() == LACardSectionStyle.l) {
            return (CustomProgressBarView) wVar.h().findViewById(R.id.custom_progress_bar_view);
        }
        return null;
    }

    public final void p(Map states) {
        Intrinsics.checkNotNullParameter(states, "changes");
        Q q = this.j;
        q.getClass();
        Intrinsics.checkNotNullParameter(states, "states");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : states.entrySet()) {
            if (!StringsKt.isBlank((String) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.isEmpty()) {
            return;
        }
        kotlinx.coroutines.flow.p pVar = q.q;
        LinkedHashMap linkedHashMapP = kotlin.collections.a.P((Map) pVar.getValue());
        linkedHashMapP.putAll(linkedHashMap);
        if (Intrinsics.areEqual(pVar.getValue(), linkedHashMapP)) {
            return;
        }
        pVar.g(linkedHashMapP);
    }

    /* JADX WARN: Code duplicated, block: B:98:0x0163  */
    public final void q(int i) throws Throwable {
        int dimensionPixelSize;
        int i2 = i;
        LinkedHashMap linkedHashMap = this.n;
        boolean z = linkedHashMap.get(UTraceSQLiteHelperKt.COL_INFO) instanceof s1;
        ViewGroup viewGroup = this.q;
        if (z || (linkedHashMap.get(UTraceSQLiteHelperKt.COL_INFO) instanceof e1)) {
            viewGroup.setPaddingRelative(0, 0, 0, 0);
            return;
        }
        Context context = this.h;
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.round_corner_radius_notification_card);
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.button_between_margin);
        ViewGroup viewGroup2 = this.o;
        ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
        ViewGroup viewGroup3 = this.r;
        ViewGroup.LayoutParams layoutParams5 = viewGroup3.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
        ViewGroup viewGroup4 = this.s;
        ViewGroup.LayoutParams layoutParams7 = viewGroup4.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) layoutParams7;
        ViewGroup viewGroup5 = this.t;
        ViewGroup.LayoutParams layoutParams9 = viewGroup5.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams9, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams10 = (LinearLayout.LayoutParams) layoutParams9;
        boolean z2 = viewGroup2.getChildCount() != 0 && viewGroup2.getVisibility() == 0;
        boolean z3 = viewGroup.getChildCount() != 0 && viewGroup.getVisibility() == 0;
        boolean z4 = viewGroup3.getChildCount() != 0 && viewGroup3.getVisibility() == 0;
        boolean z5 = viewGroup4.getChildCount() != 0 && viewGroup4.getVisibility() == 0;
        boolean z6 = viewGroup5.getChildCount() != 0 && viewGroup5.getVisibility() == 0;
        boolean z7 = (z2 || z5 || z6) ? false : true;
        if (z2) {
            layoutParams2.bottomMargin = i2;
            viewGroup2.setPaddingRelative(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, 0);
        } else {
            layoutParams2.bottomMargin = 0;
            viewGroup2.setPaddingRelative(0, 0, 0, 0);
        }
        layoutParams4.setMarginEnd(z4 ? dimensionPixelSize3 : 0);
        LinearLayout linearLayout = this.p;
        if (linearLayout != null) {
            linearLayout.setVisibility((z3 || z4) ? 0 : 8);
        }
        if ((z3 || z4) && linearLayout != null) {
            linearLayout.setPaddingRelative(dimensionPixelSize2, z2 ? 0 : dimensionPixelSize2, dimensionPixelSize2, (z5 || z6) ? 0 : dimensionPixelSize2);
        }
        if (z7) {
            ViewGroup.LayoutParams layoutParams11 = linearLayout != null ? linearLayout.getLayoutParams() : null;
            LinearLayout.LayoutParams layoutParams12 = layoutParams11 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams11 : null;
            if (layoutParams12 != null) {
                layoutParams12.gravity = 16;
            }
            if (layoutParams12 != null) {
                linearLayout.setLayoutParams(layoutParams12);
            }
        }
        if (z5) {
            viewGroup4.setPaddingRelative(dimensionPixelSize2, 0, dimensionPixelSize2, z6 ? 0 : dimensionPixelSize2);
            layoutParams8.topMargin = i2;
        } else {
            layoutParams8.topMargin = 0;
            viewGroup4.setPaddingRelative(0, 0, 0, 0);
        }
        if (z6) {
            if (z5) {
                i2 = 0;
            }
            layoutParams10.topMargin = i2;
            CustomProgressBarView customProgressBarViewO = o();
            if (customProgressBarViewO != null) {
                ProgressBarSubView progressBarSubView = customProgressBarViewO.b;
                if (progressBarSubView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    progressBarSubView = null;
                }
                if (progressBarSubView.D.z()) {
                    dimensionPixelSize = dimensionPixelSize2;
                } else {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.card_progress_extension_bottom_padding_no_label);
                }
            } else {
                dimensionPixelSize = dimensionPixelSize2;
            }
            viewGroup5.setPaddingRelative(0, 0, 0, dimensionPixelSize);
            w wVar = (w) linkedHashMap.get("extension");
            if (wVar != null) {
                ViewGroup.LayoutParams layoutParams13 = wVar.h().getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams13 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams13 : null;
                if (marginLayoutParams != null) {
                    if (wVar.a() == LACardSectionStyle.l) {
                        marginLayoutParams.setMarginStart(0);
                        marginLayoutParams.setMarginEnd(0);
                        wVar.h().setLayoutParams(marginLayoutParams);
                        CustomProgressBarView customProgressBarViewO2 = o();
                        if (customProgressBarViewO2 != null) {
                            customProgressBarViewO2.setProgressHorizontalInset(dimensionPixelSize2);
                        }
                    } else {
                        marginLayoutParams.setMarginStart(dimensionPixelSize2);
                        marginLayoutParams.setMarginEnd(dimensionPixelSize2);
                        wVar.h().setLayoutParams(marginLayoutParams);
                    }
                }
            }
        } else {
            layoutParams10.topMargin = 0;
            viewGroup5.setPaddingRelative(0, 0, 0, 0);
        }
        viewGroup2.setLayoutParams(layoutParams2);
        viewGroup.setLayoutParams(layoutParams4);
        viewGroup3.setLayoutParams(layoutParams6);
        viewGroup4.setLayoutParams(layoutParams8);
        viewGroup5.setLayoutParams(layoutParams10);
        viewGroup2.requestLayout();
        viewGroup.requestLayout();
        viewGroup3.requestLayout();
        viewGroup4.requestLayout();
        viewGroup5.requestLayout();
    }
}
