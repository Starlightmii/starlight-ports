package com.oplus.systemui.plugins.shared.template.page.view;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.heytap.log.strategy.f;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.shared.template.animator.drawable.b;
import com.oplus.systemui.plugins.shared.template.component.model.F;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class PageBackgroundView extends FrameLayout {
    public final a b;
    public boolean c;
    public boolean d;
    public int e;
    public boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageBackgroundView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        a aVar = new a(context);
        this.b = aVar;
        setLayerType(2, null);
        setBackground(aVar);
    }

    public final void a() {
        boolean zIsAttachedToWindow = isAttachedToWindow();
        boolean z = this.d;
        boolean z2 = this.c;
        StringBuilder sbN = AbstractC0517rj.n("updateLightAnimation: ", zIsAttachedToWindow, "/", z, "/");
        sbN.append(z2);
        o.t("Template", "PageBackgroundView", sbN.toString());
        boolean z3 = isAttachedToWindow() && this.d && this.c;
        a aVar = this.b;
        if (aVar.d != z3) {
            aVar.d = z3;
            aVar.a();
        }
        if (z3) {
            Intrinsics.checkNotNullParameter("dumpPageLight", "reason");
            aVar.c.d("dumpPageLight");
        }
    }

    public final void b() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Triple tripleH = f.H(context, this.e, this.f);
        float fFloatValue = ((Number) tripleH.e()).floatValue();
        Float f = (Float) tripleH.f();
        this.b.c.m(null, Float.valueOf(fFloatValue), f);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        a aVar = this.b;
        aVar.b.a();
        aVar.c.i();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        if (this.d != z) {
            this.d = z;
            a();
        }
    }

    public final void setAnimationState(boolean z) {
        com.heytap.log.a.u("setAnimationState: ", "Template", "PageBackgroundView", z);
        this.c = z;
        a();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        Drawable background = getBackground();
        if (background != null && !Intrinsics.areEqual(background, drawable)) {
            o.t("Template", "PageBackgroundView", "setBackground: " + background + " -> " + drawable);
            a aVar = background instanceof a ? (a) background : null;
            if (aVar != null) {
                aVar.b.a();
                aVar.c.i();
            }
        }
        super.setBackground(drawable);
    }

    public final void setMultiLightParams(List<F> params) {
        F fPrevious;
        Intrinsics.checkNotNullParameter(params, "params");
        a aVar = this.b;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        o.t("Template", "PageLightDrawable", "setMultiLightParams: " + params);
        ListIterator<F> listIterator = params.listIterator(params.size());
        do {
            if (!listIterator.hasPrevious()) {
                fPrevious = null;
                break;
            }
            fPrevious = listIterator.previous();
        } while (fPrevious.b != 0);
        F f = fPrevious;
        ArrayList arrayList = new ArrayList();
        for (Object obj : params) {
            if (((F) obj).b != 0) {
                arrayList.add(obj);
            }
        }
        aVar.e = (f == null || f.g == 0 || f.c == 0 || !(f != null && f.f)) ? false : true;
        int i = f != null ? f.c : 0;
        b bVar = aVar.b;
        bVar.b.setColor(i);
        bVar.invalidateSelf();
        bVar.j = f != null ? f.g : 0;
        if (!aVar.e) {
            bVar.a();
        }
        aVar.c.b(arrayList);
        aVar.a();
        aVar.invalidateSelf();
        a();
    }
}
