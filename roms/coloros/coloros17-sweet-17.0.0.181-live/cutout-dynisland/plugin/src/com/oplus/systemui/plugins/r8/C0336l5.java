package com.oplus.systemui.plugins.r8;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.l5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0336l5 extends Drawable implements InterfaceC0538sc {
    public final com.heytap.log.collect.b b;
    public final Paint c;
    public final Path d;
    public final Km e;
    public RectF f;
    public float g;
    public float h;
    public final boolean i;

    public C0336l5(Context context) {
        com.heytap.log.collect.b bVar = new com.heytap.log.collect.b();
        SparseIntArray sparseIntArray = new SparseIntArray();
        bVar.c = sparseIntArray;
        bVar.a = true;
        bVar.b = 0;
        bVar.d = "COUIStrokeDrawable";
        bVar.e = this;
        sparseIntArray.put(R.attr.state_focused, 2);
        sparseIntArray.put(R.attr.state_hovered, 4);
        sparseIntArray.put(1, 1);
        sparseIntArray.put(R.attr.state_selected, 8);
        sparseIntArray.put(R.attr.state_pressed, 16);
        sparseIntArray.put(R.attr.state_enabled, 32);
        this.b = bVar;
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Path();
        this.i = true;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(context.getResources().getDimensionPixelOffset(com.oplus.systemui.plugins.R.dimen.default_focus_stroke_radius) * 2);
        Km km = new Km(this, null, "focus", fr.r(context, com.oplus.systemui.plugins.R.attr.couiColorFocusOutline));
        this.e = km;
        km.b();
        km.g.z.a(0.0f);
        km.b();
        km.g.z.b(0.3f);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        if (!this.b.a || (i = this.e.c) == 0) {
            return;
        }
        Paint paint = this.c;
        paint.setColor(i);
        canvas.save();
        RectF rectF = this.f;
        Path path = this.d;
        if (rectF != null) {
            path.reset();
            path.addRoundRect(this.f, this.g, this.h, Path.Direction.CCW);
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, paint);
        } else {
            Rect bounds = getBounds();
            float fMax = Math.max(0, Math.min(bounds.width(), bounds.height())) / 2.0f;
            path.reset();
            path.addRoundRect(bounds.left, bounds.top, bounds.right, bounds.bottom, fMax, fMax, Path.Direction.CCW);
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, paint);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        this.b.getClass();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        com.heytap.log.collect.b bVar = this.b;
        bVar.a(iArr, R.attr.state_enabled);
        bVar.a(iArr, R.attr.state_focused);
        bVar.a(iArr, R.attr.state_hovered);
        bVar.a(iArr, R.attr.state_selected);
        bVar.a(iArr, R.attr.state_pressed);
        return super.onStateChange(iArr);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0538sc
    public final void reset() {
        this.e.a(0.0f, false);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
