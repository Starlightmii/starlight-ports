package com.oplus.systemui.plugins.shared.template.page.entity;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.shared.template.page.viewmodel.Q;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Ra {
    public final /* synthetic */ int b;
    public final /* synthetic */ t c;

    public /* synthetic */ s(t tVar, int i) {
        this.b = i;
        this.c = tVar;
    }

    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        int i = R.drawable.card_view_stroke;
        t tVar = this.c;
        switch (this.b) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                Resources resources = tVar.h.getResources();
                if (iIntValue != 1) {
                    i = iIntValue != 2 ? R.drawable.card_view_stroke_lite : R.drawable.card_view_stroke_new;
                }
                Drawable drawable = resources.getDrawable(i);
                GradientDrawable gradientDrawable = drawable instanceof GradientDrawable ? (GradientDrawable) drawable : null;
                tVar.k.setForeground(gradientDrawable != null ? gradientDrawable.mutate() : null);
                break;
            case 1:
                int iIntValue2 = ((Number) obj).intValue();
                int i2 = t.y;
                tVar.getClass();
                com.oplus.systemui.plugins.common.util.o.t("Template", "SingleCardPage", "updateStroke: " + iIntValue2);
                int iIntValue3 = ((Number) ((kotlinx.coroutines.flow.p) tVar.j.o.b).getValue()).intValue();
                ViewGroup viewGroup = tVar.k;
                Drawable foreground = viewGroup.getForeground();
                if ((foreground instanceof GradientDrawable ? (GradientDrawable) foreground : null) == null) {
                    Resources resources2 = tVar.h.getResources();
                    if (iIntValue3 != 1) {
                        i = iIntValue3 != 2 ? R.drawable.card_view_stroke_lite : R.drawable.card_view_stroke_new;
                    }
                    Drawable drawable2 = resources2.getDrawable(i);
                    GradientDrawable gradientDrawable2 = drawable2 instanceof GradientDrawable ? (GradientDrawable) drawable2 : null;
                    viewGroup.setForeground(gradientDrawable2 != null ? gradientDrawable2.mutate() : null);
                }
                Drawable foreground2 = viewGroup.getForeground();
                GradientDrawable gradientDrawable3 = foreground2 instanceof GradientDrawable ? (GradientDrawable) foreground2 : null;
                if (gradientDrawable3 != null) {
                    gradientDrawable3.setStroke(tVar.l, iIntValue2);
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    Q q = tVar.j;
                    com.oplus.systemui.plugins.common.util.k.c(tVar.k, null, 0.0f, com.heytap.log.strategy.f.H(tVar.h, ((Number) ((kotlinx.coroutines.flow.p) q.o.b).getValue()).intValue(), ((com.oplus.systemui.plugins.shared.data.model.h) q.g.getValue()).x), 12);
                } else {
                    ViewGroup viewGroup2 = tVar.k;
                    viewGroup2.setClipToOutline(false);
                    viewGroup2.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
                }
                break;
        }
        return Unit.a;
    }
}
