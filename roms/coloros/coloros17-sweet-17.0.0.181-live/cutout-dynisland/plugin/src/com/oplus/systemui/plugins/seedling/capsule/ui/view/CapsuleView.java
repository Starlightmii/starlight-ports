package com.oplus.systemui.plugins.seedling.capsule.ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.oplus.systemui.livealert.seedling.origin.x;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.seedling.base.m;
import com.oplus.systemui.plugins.seedling.capsule.ui.model.g;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.B;
import com.oplus.systemui.plugins.seedling.util.f;
import com.oplus.view.OplusSmoothRoundedManager;
import com.oplus.wrapper.os.Debug;
import com.oplus.wrapper.os.Trace;
import java.io.PrintWriter;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class CapsuleView extends FrameLayout implements m, com.oplus.systemui.plugins.seedling.capsule.data.model.e {
    public static final /* synthetic */ int m = 0;
    public B b;
    public boolean c;
    public float d;
    public int e;
    public GradientDrawable f;
    public g g;
    public boolean h;
    public int i;
    public boolean j;
    public boolean k;
    public final boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CapsuleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = context.getResources().getColor(R.color.capsule_stroke_default_color);
        boolean z = false;
        this.l = ((Boolean) com.oplus.systemui.plugins.common.config.a.i.getValue()).booleanValue() && com.oplus.systemui.plugins.common.config.b.d.q().b;
        if (OplusSmoothRoundedManager.isSmoothRadiusOn() && com.oplus.systemui.plugins.common.util.a.b()) {
            z = true;
        }
        int i = z ? R.drawable.capsule_view_smooth_bg_ic : R.drawable.capsule_view_bg_ic;
        int i2 = z ? R.drawable.capsule_view_smooth_fg_ic : R.drawable.capsule_view_fg_ic;
        setBackground(context.getResources().getDrawable(i, null));
        setForeground(context.getResources().getDrawable(i2, null));
    }

    @Override // com.oplus.systemui.plugins.seedling.base.m
    public final void a(boolean z) {
        View view;
        com.oplus.systemui.plugins.seedling.capsule.data.model.d dVar;
        g gVar = this.g;
        if (gVar == null || (view = gVar.b) == null || gVar == null || (dVar = gVar.f) == null) {
            return;
        }
        ((com.oplus.systemui.plugins.seedling.capsule.data.repo.e) dVar).b(view, !z);
    }

    @Override // com.oplus.systemui.plugins.seedling.base.m
    public final void b(float f) {
        float f2 = f <= 0.13f ? 0.0f : 1.0f;
        this.d = f2;
        GradientDrawable gradientDrawable = null;
        if (f2 <= 0.0f) {
            GradientDrawable gradientDrawable2 = this.f;
            if (gradientDrawable2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("foregroundDrawable");
            } else {
                gradientDrawable = gradientDrawable2;
            }
            gradientDrawable.setStroke(getContext().getResources().getDimensionPixelSize(R.dimen.capsule_stroke_width), this.e);
            return;
        }
        GradientDrawable gradientDrawable3 = this.f;
        if (gradientDrawable3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("foregroundDrawable");
        } else {
            gradientDrawable = gradientDrawable3;
        }
        gradientDrawable.setStroke(0, this.e);
    }

    @Override // com.oplus.systemui.plugins.seedling.base.m
    public final void c(boolean z) {
        g gVar = this.g;
        o.t("Capsule", "CapsuleView", "blockUpdateView: " + z + ", " + (gVar != null ? gVar.b : null) + ", " + (gVar != null ? gVar.f : null));
        this.j = z;
        g gVar2 = this.g;
        if (gVar2 != null) {
            View view = gVar2.b;
            com.oplus.systemui.plugins.seedling.capsule.data.model.d dVar = gVar2.f;
            if (dVar != null) {
                Intrinsics.checkNotNullParameter(view, "view");
                Object objF = ((com.oplus.systemui.plugins.seedling.capsule.data.repo.e) dVar).a.F(view);
                if (objF instanceof com.oplus.systemui.plugins.livealert.lib.a) {
                    ((com.oplus.systemui.plugins.livealert.lib.a) objF).q("fluid_scene", z);
                }
            }
        }
    }

    public final void d(PrintWriter pw) {
        Intrinsics.checkNotNullParameter(pw, "pw");
        pw.println("CapsuleView  state: ");
        g gVar = this.g;
        pw.println("\t currentItem: " + (gVar != null ? gVar.a : null));
        pw.println("\t isHidden: " + this.c + " vis: " + getVisibility() + " alpha: " + getAlpha());
        float f = this.d;
        StringBuilder sb = new StringBuilder("\t darkIntensity: ");
        sb.append(f);
        pw.println(sb.toString());
        com.heytap.log.a.t("\t strokeColor: ", this.e, pw);
        pw.println("\t blockViewState: " + this.j);
        pw.println("\t isLeftCornerCutout: " + this.l);
        pw.println("\t widthChanging: " + this.h + " capsuleDrawableWidth=" + this.i);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int width = getWidth();
        int height = getHeight();
        StringBuilder sbN = com.heytap.log.a.n("\t measureWidth: ", measuredWidth, measuredHeight, " measureHeight=", " width=");
        sbN.append(width);
        sbN.append(" height=");
        sbN.append(height);
        pw.println(sbN.toString());
    }

    public final int getCapsuleDrawableWidth() {
        return this.i;
    }

    public List<String> getShowingKeyList() {
        return EmptyList.b;
    }

    public final g getViewItem() {
        return this.g;
    }

    public final boolean getWidthChanging() {
        return this.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        com.heytap.log.collect.auto.d dVar;
        g gVar = this.g;
        if (gVar != null && (dVar = gVar.g) != null) {
            dVar.I();
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        com.heytap.log.collect.auto.d dVar;
        g gVar = this.g;
        if (gVar != null && (dVar = gVar.g) != null) {
            dVar.E();
        }
        c(false);
        setCapsuleWidthChanged(false);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (!this.h || (i = this.i) <= 0) {
            return;
        }
        setCapsuleDrawableWidth(i);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        if (f.a) {
            post(new x(20, this));
        }
        Drawable foreground = getForeground();
        Intrinsics.checkNotNull(foreground, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        this.f = (GradientDrawable) foreground;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int dimensionPixelOffset;
        int size = View.MeasureSpec.getSize(i);
        if (com.oplus.systemui.plugins.common.config.a.d()) {
            dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.capsule_view_max_width_tablet);
        } else {
            dimensionPixelOffset = this.l ? getContext().getResources().getDimensionPixelOffset(R.dimen.capsule_view_max_width_left_corner) : getContext().getResources().getDimensionPixelOffset(R.dimen.capsule_view_max_width);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(size, dimensionPixelOffset), Integer.MIN_VALUE), i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        if (this.j && !this.k && com.oplus.systemui.plugins.common.config.b.d.q().c) {
            String callers = Debug.getCallers(30);
            long j = Trace.TRACE_TAG_VIEW;
            Trace.traceBegin(j, "blockState and requestLayout!: trace=" + callers);
            o.t("Capsule", "CapsuleView", "requestLayout: blockState and requestLayout!: trace=" + callers);
            Trace.traceEnd(j);
        }
    }

    public final void setCapsuleDrawableWidth(int i) {
        this.i = i;
        int measuredWidth = (getMeasuredWidth() - i) / 2;
        int i2 = i + measuredWidth;
        getBackground().setBounds(measuredWidth, 0, i2, getMeasuredHeight());
        getForeground().setBounds(measuredWidth, 0, i2, getMeasuredHeight());
    }

    public final void setCapsuleWidthChanged(boolean z) {
        if (this.h != z) {
            this.h = z;
            this.i = 0;
        }
    }

    public final void setHidden(boolean z) {
        com.oplus.systemui.plugins.seedling.capsule.data.model.d dVar;
        if (z != this.c) {
            g gVar = this.g;
            if ((gVar != null ? gVar.b : null) != null && gVar != null && (dVar = gVar.f) != null) {
                ((com.oplus.systemui.plugins.seedling.capsule.data.repo.e) dVar).d(gVar != null ? gVar.b : null, z ? null : this);
            }
        }
        boolean z2 = this.c != z;
        this.c = z;
        setVisibility(z ? 4 : 0);
        if (z2) {
            this.k = true;
            requestLayout();
            this.k = false;
        }
    }
}
