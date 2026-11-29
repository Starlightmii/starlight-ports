package com.oplus.systemui.plugins.shared.template.section.media;

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.RenderEffect;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import com.oplus.graphics.OplusRenderEffect;
import com.oplus.view.OplusViewBackgroundRenderEffect;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class BackdropBlurView extends View {
    public float b;
    public float c;
    public boolean d;
    public float e;
    public float f;
    public RenderEffect g;
    public GradientDrawable h;
    public int i;
    public int j;

    public BackdropBlurView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b = 180.0f;
        this.d = true;
        this.e = 1.4f;
        this.f = 1.0f;
        a();
    }

    private final void setBackgroundRenderEffect(RenderEffect renderEffect) {
        try {
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect(renderEffect, this);
        } catch (Exception e) {
            Log.e("BackdropBlurView", "e" + e.getMessage());
        }
    }

    private final void setSaturation(float f) {
        this.f = f;
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(this.f);
        new ColorMatrixColorFilter(colorMatrix);
    }

    public final void a() {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{this.i, this.j});
        this.h = gradientDrawable;
        setBackground(gradientDrawable);
        float f = this.b;
        float f2 = this.c;
        this.b = f;
        this.c = f2;
        this.d = true;
        this.e = 1.4f;
        b();
    }

    public final void b() {
        setSaturation(this.f);
        try {
            Log.e("BackdropBlurView", "setGradientBlurRadius init");
            this.g = OplusRenderEffect.createGradientBlurEffect(this.b, this.c, this.d, this.e, 0, 0, 0, (RenderEffect) null);
        } catch (Throwable th) {
            Log.e("BackdropBlurView", "setGradientBlurRadius fail. e = " + th.getMessage());
        }
        RenderEffect renderEffect = this.g;
        if (renderEffect != null) {
            setBackgroundRenderEffect(renderEffect);
            return;
        }
        try {
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect((RenderEffect) null, this);
            Unit unit = Unit.a;
        } catch (Exception e) {
            Log.e("BackdropBlurView", "e" + e.getMessage());
        }
    }
}
