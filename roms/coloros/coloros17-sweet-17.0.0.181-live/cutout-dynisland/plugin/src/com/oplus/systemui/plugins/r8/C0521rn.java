package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ShapeDrawable;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.rn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0521rn extends ShapeDrawable {
    public Context a;
    public Paint b;
    public String c;
    public int d;
    public int e;
    public int f;
    public int g;

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Rect bounds = getBounds();
        int iSave = canvas.save();
        canvas.translate(bounds.left, bounds.top);
        Paint paint = this.b;
        float f = this.f;
        paint.setTextSize(f);
        boolean z = this.a.getResources().getConfiguration().getLayoutDirection() == 1;
        int i = this.g;
        String str = this.c;
        if (z) {
            canvas.drawText(str, i, f, paint);
        } else {
            canvas.drawText(str, 144 - i, f, paint);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.d + this.e;
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return 144;
    }
}
