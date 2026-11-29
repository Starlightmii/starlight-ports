package com.oplus.systemui.plugins.shared.template.page.entity;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.plugins.anim.SpringAnimWrapper;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0249i1;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.r8.V8;
import com.oplus.systemui.plugins.shared.data.model.LACardSectionStyle;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import com.oplus.systemui.plugins.shared.template.page.viewmodel.Q;
import com.oplus.systemui.plugins.shared.template.section.entity.w;
import com.oplus.systemui.plugins.shared.template.section.media.F;
import com.oplus.systemui.plugins.shared.template.section.media.N0;
import com.oplus.utrace.db.UTraceSQLiteHelperKt;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k extends u implements h {
    public final Context h;
    public final Context i;
    public final Q j;
    public final ViewGroup k;
    public com.oplus.systemui.plugins.shared.template.common.a l;
    public final Object m;
    public final LinkedHashMap n;
    public final LinkedHashMap o;
    public final boolean p;

    public k(Context context, Context hostContext, Q vm, ViewGroup rootView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.h = context;
        this.i = hostContext;
        this.j = vm;
        this.k = rootView;
        View viewFindViewById = rootView.findViewById(R.id.section_info);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = rootView.findViewById(R.id.section_assist);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.m = kotlin.collections.a.J(new Pair(UTraceSQLiteHelperKt.COL_INFO, (ViewGroup) viewFindViewById), new Pair("assist", (ViewGroup) viewFindViewById2));
        LinkedHashMap linkedHashMapK = kotlin.collections.a.K(new Pair(UTraceSQLiteHelperKt.COL_INFO, null), new Pair("assist", null));
        this.n = linkedHashMapK;
        this.o = linkedHashMapK;
        this.p = true;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.g
    public final boolean a() throws PendingIntent.CanceledException {
        if (!this.j.r(this.h)) {
            Object obj = this.n.get(UTraceSQLiteHelperKt.COL_INFO);
            N0 n0 = obj instanceof N0 ? (N0) obj : null;
            if (n0 == null) {
                return false;
            }
            F f = n0.b;
            PendingIntent pendingIntent = (PendingIntent) ((kotlinx.coroutines.flow.p) f.k.b).getValue();
            if (pendingIntent == null) {
                return false;
            }
            if (!pendingIntent.isActivity()) {
                pendingIntent.send();
                return true;
            }
            com.oplus.systemui.plugins.shared.template.action.a aVarC = f.b.c();
            if (aVarC == null || !aVarC.f(pendingIntent)) {
                pendingIntent.send();
                return true;
            }
        }
        return true;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.u, com.oplus.systemui.plugins.shared.template.page.entity.g
    public final V8 b() {
        super.b();
        com.oplus.systemui.plugins.shared.template.common.a aVarA = com.oplus.systemui.plugins.shared.template.common.b.a(this.k, Nf.a.e, new MiniCardPage$bind$1(this, null));
        this.l = aVarA;
        return aVarA;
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
        super.dispose();
        com.oplus.systemui.plugins.shared.template.common.a aVar = this.l;
        if (aVar != null) {
            aVar.dispose();
        }
        this.l = null;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.h
    public final SpringAnimWrapper e(Bundle config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return null;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.c
    public final boolean i() {
        return this.p;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.u
    public final LinkedHashMap k() {
        return this.o;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // com.oplus.systemui.plugins.shared.template.page.entity.u
    public final void l(String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        ?? r0 = this.m;
        ViewGroup viewGroup = (ViewGroup) r0.get(sectionName);
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        LinkedHashMap linkedHashMap = this.n;
        w wVar = (w) linkedHashMap.get(sectionName);
        if (wVar != null) {
            wVar.dispose();
        }
        linkedHashMap.put(sectionName, null);
        ViewGroup viewGroup2 = (ViewGroup) r0.get(sectionName);
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.Map] */
    @Override // com.oplus.systemui.plugins.shared.template.page.entity.u
    public final void m(String name, Object obj, com.oplus.systemui.plugins.shared.template.section.viewmodel.a sectionViewModel) {
        LACardSectionStyle toStyle = (LACardSectionStyle) obj;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(toStyle, "toStyle");
        Intrinsics.checkNotNullParameter(sectionViewModel, "sectionViewModel");
        LACardSectionStyle lACardSectionStyle = LACardSectionStyle.o;
        Q q = this.j;
        if (toStyle == lACardSectionStyle) {
            this.k.setPadding(0, 0, 0, 0);
            sectionViewModel = new F(q.d, q.g, sectionViewModel);
        }
        com.oplus.systemui.plugins.shared.template.section.factory.b bVar = com.oplus.systemui.plugins.shared.template.section.factory.b.a;
        Context context = this.h;
        w wVarB = bVar.b(context, this.i, toStyle, sectionViewModel);
        if (wVarB != null) {
            ?? r0 = this.m;
            com.oplus.systemui.plugins.common.util.o.t("Template", "MiniCardPage", "miniCard--sectionStyleChange: name: " + name + ", toStyle:" + toStyle + ", " + wVarB + ", " + r0.get(name));
            ViewGroup viewGroup = (ViewGroup) r0.get(name);
            if (viewGroup != null) {
                viewGroup.removeAllViews();
            }
            this.n.put(name, wVarB);
            for (Object obj2 : wVarB.g().values()) {
                if (obj2 instanceof com.oplus.systemui.plugins.shared.template.action.b) {
                    ((com.oplus.systemui.plugins.shared.template.action.b) obj2).a(((com.oplus.systemui.plugins.shared.data.model.h) q.g.getValue()).p, ((com.oplus.systemui.plugins.shared.data.model.h) q.g.getValue()).q);
                }
            }
            if (wVarB instanceof com.oplus.systemui.plugins.shared.template.section.entity.s) {
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.mini_card_mark_icon_margin);
                com.oplus.systemui.plugins.shared.template.section.entity.s sVar = (com.oplus.systemui.plugins.shared.template.section.entity.s) wVarB;
                CustomLottieView customLottieView = sVar.t;
                ViewGroup.LayoutParams layoutParams = customLottieView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMarginStart(dimensionPixelSize);
                marginLayoutParams.topMargin = dimensionPixelSize;
                customLottieView.setLayoutParams(marginLayoutParams);
                sVar.m.setMinimumHeight(0);
            }
            ViewGroup.LayoutParams layoutParams2 = wVarB.h().getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = -1;
            }
            if (layoutParams2 != null) {
                layoutParams2.width = -1;
            }
            wVarB.h().setLayoutParams(layoutParams2);
            ViewGroup viewGroup2 = (ViewGroup) r0.get(name);
            if (viewGroup2 != null) {
                viewGroup2.addView(wVarB.h());
            }
            ViewGroup viewGroup3 = (ViewGroup) r0.get(name);
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(0);
            }
        }
    }
}
