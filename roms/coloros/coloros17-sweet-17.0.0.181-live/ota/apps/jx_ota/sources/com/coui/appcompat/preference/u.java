package com.coui.appcompat.preference;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class u extends i6.h {
    public float E;
    public Paint F;
    public Path G;

    @Override // i6.h, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.G.reset();
        nd.b bVar = i2.a.f9742a;
        Rect bounds = getBounds();
        bVar.getClass();
        RectF rectF = new RectF(bounds);
        Path path = (Path) bVar.f11912a;
        u4.d.H(path, rectF, this.E);
        this.G = path;
        canvas.drawPath(path, this.F);
    }
}
