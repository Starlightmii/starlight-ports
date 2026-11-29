package com.heytap.log.nx.obus;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import com.oplus.graphics.OplusBlurParam;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.common.util.j;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0797f;
import com.oplus.systemui.plugins.seedling.capsule.animation.E;
import com.oplus.systemui.plugins.seedling.capsule.animation.r;
import com.oplus.systemui.plugins.seedling.capsule.i;
import com.oplus.systemui.plugins.seedling.capsule.n;
import com.oplus.systemui.plugins.seedling.capsule.ui.model.g;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.engine.animatorengine.h;
import com.oplus.systemui.plugins.seedling.engine.animatorengine.k;
import com.oplus.systemui.plugins.seedling.util.c;
import com.oplus.systemui.plugins.seedling.util.d;
import com.oplus.systemui.plugins.seedling.util.e;
import com.oplus.view.ViewRootManager;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a implements InterfaceC0750a0 {
    public Context b;

    public a(Context context, int i) {
        switch (i) {
            case 3:
                Intrinsics.checkNotNullParameter(context, "context");
                this.b = context;
                break;
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                this.b = context;
                break;
        }
    }

    public static float[] a(int i) {
        o.d("CapsuleCard", "BackgroundUtils", AbstractC0517rj.k(com.heytap.log.a.n("r: ", Color.red(i), Color.green(i), ", g: ", ", b: "), Color.blue(i), Color.alpha(i), ", a: "), null, 8);
        return new float[]{((i >> 16) & 255) / 255.0f, ((i >> 8) & 255) / 255.0f, (i & 255) / 255.0f, ((i >> 24) & 255) / 255.0f};
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0179  */
    public void b(View view, ViewRootManager viewRootManager) {
        Drawable drawable;
        boolean z = com.oplus.systemui.plugins.common.util.a.a() || com.oplus.systemui.plugins.common.util.a.d;
        boolean zB = com.oplus.systemui.plugins.common.util.a.b();
        o.t("CapsuleCard", "BackgroundUtils", "setBackground color, enableBlur: " + z + ", enableSmoothCorner: " + zB);
        Context context = this.b;
        if (!z || viewRootManager == null) {
            Triple tripleF = c.f();
            if (view != null) {
                if (((Number) tripleF.d()).intValue() == 2) {
                    Resources resources = context.getResources();
                    if (resources != null) {
                        drawable = resources.getDrawable(R.drawable.card_view_bg_ic_smooth2);
                    } else {
                        drawable = null;
                    }
                } else if (zB) {
                    Resources resources2 = context.getResources();
                    if (resources2 != null) {
                        drawable = resources2.getDrawable(R.drawable.card_view_bg_ic);
                    } else {
                        drawable = null;
                    }
                } else {
                    Resources resources3 = context.getResources();
                    if (resources3 != null) {
                        drawable = resources3.getDrawable(R.drawable.card_view_bg_ic_lite);
                    } else {
                        drawable = null;
                    }
                }
                view.setBackgroundDrawable(drawable);
            }
            if (view != null) {
                view.setClipToOutline(true);
            }
            if (view != null) {
                view.setOutlineProvider(new j(null, tripleF));
                return;
            }
            return;
        }
        if (view != null) {
            view.setBackground(null);
        }
        if (view != null) {
            view.setOutlineProvider(null);
        }
        if (view != null) {
            view.setClipToOutline(false);
        }
        if ((view != null ? view.getBackground() : null) == null) {
            o.t("CapsuleCard", "BackgroundUtils", "background:" + viewRootManager.getBackgroundBlurDrawable() + " ");
            Drawable backgroundBlurDrawable = viewRootManager.getBackgroundBlurDrawable();
            if (backgroundBlurDrawable != null) {
                Triple tripleF2 = c.f();
                int i = ((Number) tripleF2.d()).intValue() == 2 ? 1 : 0;
                int color = context.getResources().getColor(R.color.card_background_blend_color_old);
                viewRootManager.setCornerRadius(((Number) tripleF2.e()).floatValue());
                InterfaceC0206ge interfaceC0206ge = e.a;
                if (((Boolean) interfaceC0206ge.getValue()).booleanValue()) {
                    color = context.getResources().getColor(R.color.card_background_blend_color);
                    viewRootManager.setBlurRadius(100);
                } else {
                    viewRootManager.setBlurRadius(540);
                }
                OplusBlurParam oplusBlurParam = new OplusBlurParam();
                oplusBlurParam.setBlurType(2);
                oplusBlurParam.setMaterialParams(4, a(color), a(context.getResources().getColor(R.color.card_background_mix_color, null)));
                oplusBlurParam.setSmoothCornerType(i);
                oplusBlurParam.setSmoothCornerWeight(i == 1 ? 3.0f : 1.1f);
                viewRootManager.setBlurParams(oplusBlurParam);
                if (((Boolean) interfaceC0206ge.getValue()).booleanValue()) {
                    backgroundBlurDrawable = new LayerDrawable(new Drawable[]{backgroundBlurDrawable, new d(context.getResources().getColor(R.color.card_background_gradient_top_color, null), context.getResources().getColor(R.color.card_background_gradient_middle_color, null), context.getResources().getColor(R.color.card_background_gradient_bottom_color, null), tripleF2)});
                }
                if (view != null) {
                    view.setBackground(backgroundBlurDrawable);
                }
                o.t("CapsuleCard", "BackgroundUtils", "background: " + (view != null ? view.getBackground() : null) + " ");
            }
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0
    public h k() {
        g viewItem;
        h hVar = new h(true);
        n nVar = i.e.u(this.b).c;
        View view = null;
        CapsuleContainer capsuleContainerL = nVar != null ? nVar.l() : null;
        CapsuleView capsuleViewF = capsuleContainerL != null ? capsuleContainerL.f(capsuleContainerL.l) : null;
        if (capsuleViewF != null && (viewItem = capsuleViewF.getViewItem()) != null) {
            view = viewItem.b;
        }
        View view2 = view;
        if (capsuleContainerL != null && capsuleViewF != null && view2 != null) {
            k e = capsuleContainerL.j() ? new E(capsuleContainerL, 1) : com.heytap.log.core.bean.b.K(new r(capsuleContainerL, capsuleViewF, view2, true, 8));
            nVar.B(0, "close_with_blank_animator_scene");
            hVar.f(new C0797f(capsuleContainerL, 2));
            hVar.t(e);
            return hVar;
        }
        o.B("Capsule", "CloseToBlankAnimatorScene", "buildScene: capsule is null! capsuleContainer=" + capsuleContainerL + " capsuleView=" + capsuleViewF, 8);
        return hVar;
    }
}
