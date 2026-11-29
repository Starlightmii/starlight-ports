package com.coui.appcompat.preference;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import w6.h;

/* JADX INFO: loaded from: classes.dex */
public final class c extends h {
    public Path A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f3504y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Paint f3505z;

    @Override // w6.h, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.A.reset();
        y8.c cVar = b5.a.f2621a;
        Rect bounds = getBounds();
        cVar.getClass();
        RectF rectF = new RectF(bounds);
        Path path = (Path) cVar.f10811b;
        b5.b.a(path, rectF, this.f3504y);
        this.A = path;
        canvas.drawPath(path, this.f3505z);
    }
}
