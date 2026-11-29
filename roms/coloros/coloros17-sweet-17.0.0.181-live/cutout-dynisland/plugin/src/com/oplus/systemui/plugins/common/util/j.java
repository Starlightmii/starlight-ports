package com.oplus.systemui.plugins.common.util;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.oplus.graphics.OplusOutline;
import com.oplus.graphics.OplusOutlineAdapter;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class j extends ViewOutlineProvider {
    public final Rect a;
    public final Triple b;

    public j(Rect rect, Triple cornerConfig) {
        Intrinsics.checkNotNullParameter(cornerConfig, "cornerConfig");
        this.a = rect;
        this.b = cornerConfig;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        int height;
        int width;
        int i;
        int i2;
        int i3;
        if (view != null) {
            width = view.getWidth();
            height = view.getHeight();
        } else {
            height = 0;
            width = 0;
        }
        Rect rect = this.a;
        if (rect != null) {
            int i4 = rect.left;
            int i5 = rect.top;
            width = rect.right;
            i3 = i5;
            i2 = i4;
            i = rect.bottom;
        } else {
            i = height;
            i2 = 0;
            i3 = 0;
        }
        int i6 = width;
        if (outline != null) {
            Triple triple = this.b;
            int iIntValue = ((Number) triple.d()).intValue();
            if (iIntValue == 1) {
                new OplusOutline(outline).setSmoothRoundRect(i2, i3, i6, i, ((Number) triple.e()).floatValue(), ((Number) triple.f()).floatValue());
            } else if (iIntValue != 2) {
                outline.setRoundRect(i2, i3, i6, i, ((Number) triple.e()).floatValue());
            } else {
                new OplusOutlineAdapter(outline, 1).setSmoothRoundRect(i2, i3, i6, i, ((Number) triple.e()).floatValue(), ((Number) triple.f()).floatValue());
            }
        }
    }
}
