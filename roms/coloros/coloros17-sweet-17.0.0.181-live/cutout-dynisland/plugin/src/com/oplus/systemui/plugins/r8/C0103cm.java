package com.oplus.systemui.plugins.r8;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.cm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0103cm extends X2 {
    public final RectF C;
    public final C0123de D;
    public final float[] E;
    public final Path F;
    public final C0150ee G;
    public C0719yp H;
    public C0719yp I;

    public C0103cm(com.airbnb.lottie.b bVar, C0150ee c0150ee) {
        super(bVar, c0150ee);
        this.C = new RectF();
        C0123de c0123de = new C0123de();
        this.D = c0123de;
        this.E = new float[8];
        this.F = new Path();
        this.G = c0150ee;
        c0123de.setAlpha(0);
        c0123de.setStyle(Paint.Style.FILL);
        c0123de.setColor(c0150ee.l);
    }

    @Override // com.oplus.systemui.plugins.r8.X2, com.oplus.systemui.plugins.r8.InterfaceC0201g9
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        RectF rectF2 = this.C;
        C0150ee c0150ee = this.G;
        rectF2.set(0.0f, 0.0f, c0150ee.j, c0150ee.k);
        this.n.mapRect(rectF2);
        rectF.set(rectF2);
    }

    @Override // com.oplus.systemui.plugins.r8.X2, com.oplus.systemui.plugins.r8.Vd
    public final void d(ColorFilter colorFilter, C0667x1 c0667x1) {
        super.d(colorFilter, c0667x1);
        if (colorFilter == Ef.F) {
            this.H = new C0719yp(c0667x1, null);
        } else if (colorFilter == 1) {
            this.I = new C0719yp(c0667x1, null);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.X2
    public final void j(Canvas canvas, Matrix matrix, int i) {
        C0150ee c0150ee = this.G;
        int iAlpha = Color.alpha(c0150ee.l);
        if (iAlpha == 0) {
            return;
        }
        C0719yp c0719yp = this.I;
        Integer num = c0719yp == null ? null : (Integer) c0719yp.e();
        C0123de c0123de = this.D;
        if (num != null) {
            c0123de.setColor(num.intValue());
        } else {
            c0123de.setColor(c0150ee.l);
        }
        V2 v2 = this.w.j;
        int iIntValue = (int) ((((iAlpha / 255.0f) * (v2 == null ? 100 : ((Integer) v2.e()).intValue())) / 100.0f) * (i / 255.0f) * 255.0f);
        c0123de.setAlpha(iIntValue);
        C0719yp c0719yp2 = this.H;
        if (c0719yp2 != null) {
            c0123de.setColorFilter((ColorFilter) c0719yp2.e());
        }
        if (iIntValue > 0) {
            float[] fArr = this.E;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            float f = c0150ee.j;
            fArr[2] = f;
            fArr[3] = 0.0f;
            fArr[4] = f;
            float f2 = c0150ee.k;
            fArr[5] = f2;
            fArr[6] = 0.0f;
            fArr[7] = f2;
            matrix.mapPoints(fArr);
            Path path = this.F;
            path.reset();
            path.moveTo(fArr[0], fArr[1]);
            path.lineTo(fArr[2], fArr[3]);
            path.lineTo(fArr[4], fArr[5]);
            path.lineTo(fArr[6], fArr[7]);
            path.lineTo(fArr[0], fArr[1]);
            path.close();
            canvas.drawPath(path, c0123de);
        }
    }
}
