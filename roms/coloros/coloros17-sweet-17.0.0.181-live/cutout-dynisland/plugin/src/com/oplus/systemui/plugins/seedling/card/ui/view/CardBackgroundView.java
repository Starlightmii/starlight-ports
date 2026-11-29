package com.oplus.systemui.plugins.seedling.card.ui.view;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.C0645w7;
import com.oplus.view.ViewRootManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class CardBackgroundView extends View {
    public final boolean b;
    public ViewRootManager c;
    public Rect d;
    public boolean e;
    public final C0645w7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardBackgroundView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = com.oplus.systemui.plugins.common.util.a.a() || com.oplus.systemui.plugins.common.util.a.d;
        this.f = new C0645w7(4096);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Rect rect;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        boolean z = this.b;
        if (z && this.e && (rect = this.d) != null) {
            setLeftTopRightBottom(rect.left, rect.top, rect.right, rect.bottom);
        }
        if (!z || canvas.isHardwareAccelerated()) {
            super.draw(canvas);
        } else {
            o.B("CapsuleCard", "CardBackgroundView", " Drawing BackgroundBlurDrawable requires hardware acceleration ", 8);
        }
    }

    public final boolean getBlockViewState() {
        return this.e;
    }

    public final Rect getBounds() {
        return this.d;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b) {
            this.c = new ViewRootManager(this);
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        new com.heytap.log.nx.obus.a(context, 3).b(this, this.c);
        this.f.b(getContext().getResources());
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        boolean zB = this.f.b(getContext().getResources());
        com.heytap.log.a.u("onConfigChanged: configChanged=", "CapsuleCard", "CardBackgroundView", zB);
        if (zB) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            new com.heytap.log.nx.obus.a(context, 3).b(this, this.c);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setBackground(null);
        this.c = null;
    }

    public final void setBlockViewState(boolean z) {
        this.e = z;
    }

    public final void setBlurRadiusFollowAlpha(float f) {
        ViewRootManager viewRootManager;
        if (!this.b || (viewRootManager = this.c) == null) {
            return;
        }
        Drawable background = getBackground();
        if (background != null) {
            background.setAlpha((int) (255 * f));
        }
        viewRootManager.setBlurRadius((int) ((((Boolean) com.oplus.systemui.plugins.seedling.util.e.a.getValue()).booleanValue() ? 100 : 540) * f));
    }

    public final void setBounds(Rect rect) {
        this.d = rect;
    }

    public final void setLeftTopRightBottom(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        if (this.b) {
            setLeftTopRightBottom(rect.left, rect.top, rect.right, rect.bottom);
            this.d = rect;
        }
    }
}
