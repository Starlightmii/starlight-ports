package com.oplus.systemui.plugins.shared.template.component.module;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.view.View;
import com.oplus.systemui.plugins.r8.T7;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends View {
    public final /* synthetic */ int b = 1;
    public final Paint c;

    public l(com.oplus.systemui.plugins.shared.template.component.model.t tVar, float f, float f2, Context context) {
        super(context);
        Paint paint = new Paint(1);
        Integer num = tVar.c;
        paint.setColor(num != null ? Integer.valueOf(T7.a(getContext(), num.intValue())).intValue() : m.w);
        paint.setStrokeWidth(f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        paint.setPathEffect(new DashPathEffect(new float[]{0.0f, f2}, 0.0f));
        this.c = paint;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.b) {
            case 0:
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                super.onDraw(canvas);
                float height = getHeight() / 2.0f;
                canvas.drawLine(0.0f, height, getWidth(), height, this.c);
                break;
            default:
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                super.onDraw(canvas);
                float height2 = getHeight() / 2.0f;
                canvas.drawLine(0.0f, height2, getWidth(), height2, this.c);
                break;
        }
    }

    public l(com.oplus.systemui.plugins.shared.template.component.model.t tVar, float f, float f2, float f3, Context context) {
        int iIntValue;
        super(context);
        Paint paint = new Paint(1);
        Integer num = tVar.c;
        if (num != null) {
            iIntValue = Integer.valueOf(T7.a(getContext(), num.intValue())).intValue();
        } else {
            iIntValue = m.w;
        }
        paint.setColor(iIntValue);
        paint.setStrokeWidth(f);
        paint.setStyle(Paint.Style.STROKE);
        paint.setPathEffect(new DashPathEffect(new float[]{f2, f3}, 0.0f));
        this.c = paint;
    }
}
