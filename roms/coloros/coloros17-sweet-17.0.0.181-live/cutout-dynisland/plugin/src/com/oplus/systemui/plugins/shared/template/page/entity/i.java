package com.oplus.systemui.plugins.shared.template.page.entity;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.plugins.anim.SpringAnimWrapper;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0249i1;
import com.oplus.systemui.plugins.shared.data.model.LACardSectionStyle;
import com.oplus.systemui.plugins.shared.template.page.viewmodel.Q;
import com.oplus.systemui.plugins.shared.template.section.entity.w;
import com.oplus.systemui.plugins.shared.template.section.media.C0914q;
import com.oplus.systemui.plugins.shared.template.section.media.Y0;
import com.oplus.utrace.db.UTraceSQLiteHelperKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class i extends u implements h {
    public final Context h;
    public final Context i;
    public final Q j;
    public final ViewGroup k;
    public final Map l;
    public final LinkedHashMap m;
    public ViewGroup n;
    public final LinkedHashMap o;

    public i(Context context, Context hostContext, Q vm, ViewGroup rootView) {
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
        this.l = kotlin.collections.a.I(new Pair(UTraceSQLiteHelperKt.COL_INFO, (ViewGroup) viewFindViewById));
        LinkedHashMap linkedHashMapK = kotlin.collections.a.K(new Pair(UTraceSQLiteHelperKt.COL_INFO, null));
        this.m = linkedHashMapK;
        this.o = linkedHashMapK;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.g
    public final AbstractC0249i1 c() {
        return this.j;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.g
    public final ViewGroup d() {
        return this.k;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.h
    public final SpringAnimWrapper e(Bundle config) {
        Intrinsics.checkNotNullParameter(config, "config");
        LinkedHashMap linkedHashMap = this.m;
        com.oplus.systemui.plugins.common.util.o.t("Template", "ImmersiveCardPage", "getSpringAnimations. _sections[info]:" + linkedHashMap.get(UTraceSQLiteHelperKt.COL_INFO));
        Object obj = linkedHashMap.get(UTraceSQLiteHelperKt.COL_INFO);
        Y0 y0 = obj instanceof Y0 ? (Y0) obj : null;
        if (y0 == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(config, "config");
        int i = config.getInt("fromState", 0);
        int i2 = config.getInt("toState", 0);
        Rect rect = (Rect) config.getParcelable("capsuleBounds", Rect.class);
        if (rect == null) {
            rect = new Rect();
        }
        Rect rect2 = (Rect) config.getParcelable("cardBounds", Rect.class);
        if (rect2 == null) {
            rect2 = new Rect();
        }
        Object value = ((kotlinx.coroutines.flow.p) y0.e.l.b).getValue();
        StringBuilder sbN = com.heytap.log.a.n("getSpringAnimations. fromState:", i, i2, " toState:", " capsuleBounds:");
        sbN.append(rect);
        sbN.append(", cardBounds:");
        sbN.append(rect2);
        sbN.append(", lyricUiMode: ");
        sbN.append(value);
        com.oplus.systemui.plugins.common.util.o.t("Template", "MediaPlayerImmersiveSection", sbN.toString());
        y0.t().a(i, i2, config, false);
        return y0.t();
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.u
    public final LinkedHashMap k() {
        return this.o;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.u
    public final void l(String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Map map = this.l;
        ViewGroup viewGroup = (ViewGroup) map.get(sectionName);
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        LinkedHashMap linkedHashMap = this.m;
        w wVar = (w) linkedHashMap.get(sectionName);
        if (wVar != null) {
            wVar.dispose();
        }
        linkedHashMap.put(sectionName, null);
        ViewGroup viewGroup2 = (ViewGroup) map.get(sectionName);
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.u
    public final void m(String name, Object obj, com.oplus.systemui.plugins.shared.template.section.viewmodel.a sectionViewModel) {
        LACardSectionStyle toStyle = (LACardSectionStyle) obj;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(toStyle, "toStyle");
        Intrinsics.checkNotNullParameter(sectionViewModel, "sectionViewModel");
        LACardSectionStyle lACardSectionStyle = LACardSectionStyle.p;
        Context context = this.h;
        if (toStyle == lACardSectionStyle) {
            Q q = this.j;
            sectionViewModel = new C0914q(context, q.d, q.g, sectionViewModel);
        }
        w wVarB = com.oplus.systemui.plugins.shared.template.section.factory.b.a.b(context, this.i, toStyle, sectionViewModel);
        if (wVarB != null) {
            Map map = this.l;
            com.oplus.systemui.plugins.common.util.o.t("Template", "ImmersiveCardPage", "miniCard--sectionStyleChange: name: " + name + ", toStyle:" + toStyle + ", " + wVarB + ", " + map.get(name));
            ViewGroup viewGroup = (ViewGroup) map.get(name);
            if (viewGroup != null) {
                viewGroup.removeAllViews();
            }
            this.m.put(name, wVarB);
            if (wVarB instanceof com.oplus.systemui.plugins.shared.template.section.entity.d) {
                Intrinsics.checkNotNullParameter(this, "eventDispatcher");
                ((com.oplus.systemui.plugins.shared.template.section.entity.d) wVarB).b = this;
            }
            ViewGroup viewGroup2 = (ViewGroup) map.get(name);
            if (viewGroup2 != null) {
                viewGroup2.addView(wVarB.h());
            }
            ViewGroup viewGroup3 = (ViewGroup) map.get(name);
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(0);
            }
            ViewGroup viewGroup4 = this.n;
            if (viewGroup4 != null) {
                Y0 y0 = wVarB instanceof Y0 ? (Y0) wVarB : null;
                if (y0 != null) {
                    y0.q(viewGroup4);
                }
            }
        }
    }
}
