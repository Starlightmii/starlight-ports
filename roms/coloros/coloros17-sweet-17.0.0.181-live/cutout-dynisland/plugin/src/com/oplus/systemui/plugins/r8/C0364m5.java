package com.oplus.systemui.plugins.r8;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.oplus.graphics.OplusOutlineAdapter;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.m5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0364m5 extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public OplusOutlineAdapter b;
    public final /* synthetic */ C0448p5 c;

    public C0364m5(C0448p5 c0448p5) {
        this.c = c0448p5;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        this.b = new OplusOutlineAdapter(outline, 1);
        C0448p5 c0448p5 = this.c;
        RectF rectF = c0448p5.U;
        int i = (int) rectF.left;
        Rect rect = this.a;
        rect.left = i;
        rect.top = (int) rectF.top;
        rect.right = (int) rectF.right;
        rect.bottom = (int) rectF.bottom;
        this.b.setSmoothRoundRect(rect, (c0448p5.getScaleY() * rect.height()) / 2.0f);
    }
}
