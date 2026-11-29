package com.oplus.systemui.plugins.r8;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.util.Property;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import com.oplus.systemui.plugins.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class W5 extends Property {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ W5(Class cls, String str, int i) {
        super(cls, str);
        this.a = i;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return Float.valueOf(((SwitchCompat) obj).A);
            case 6:
                return Float.valueOf(((View) obj).getTransitionAlpha());
            case 7:
                return ((View) obj).getClipBounds();
            default:
                View view = (View) obj;
                Intrinsics.checkNotNullParameter(view, "view");
                Object tag = view.getTag(R.id.tag_blur_radius);
                Float f = tag instanceof Float ? (Float) tag : null;
                return Float.valueOf(f != null ? f.floatValue() : 0.0f);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Z5 z5 = (Z5) obj;
                PointF pointF = (PointF) obj2;
                z5.getClass();
                z5.a = Math.round(pointF.x);
                int iRound = Math.round(pointF.y);
                z5.b = iRound;
                int i = z5.f + 1;
                z5.f = i;
                if (i == z5.g) {
                    int i2 = z5.a;
                    int i3 = z5.c;
                    int i4 = z5.d;
                    W5 w5 = AbstractC0636vq.a;
                    z5.e.setLeftTopRightBottom(i2, iRound, i3, i4);
                    z5.f = 0;
                    z5.g = 0;
                }
                break;
            case 1:
                Z5 z6 = (Z5) obj;
                PointF pointF2 = (PointF) obj2;
                z6.getClass();
                z6.c = Math.round(pointF2.x);
                int iRound2 = Math.round(pointF2.y);
                z6.d = iRound2;
                int i5 = z6.g + 1;
                z6.g = i5;
                if (z6.f == i5) {
                    int i6 = z6.a;
                    int i7 = z6.b;
                    int i8 = z6.c;
                    W5 w6 = AbstractC0636vq.a;
                    z6.e.setLeftTopRightBottom(i6, i7, i8, iRound2);
                    z6.f = 0;
                    z6.g = 0;
                }
                break;
            case 2:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                int left = view.getLeft();
                int top = view.getTop();
                int iRound3 = Math.round(pointF3.x);
                int iRound4 = Math.round(pointF3.y);
                W5 w7 = AbstractC0636vq.a;
                view.setLeftTopRightBottom(left, top, iRound3, iRound4);
                break;
            case 3:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                int iRound5 = Math.round(pointF4.x);
                int iRound6 = Math.round(pointF4.y);
                int right = view2.getRight();
                int bottom = view2.getBottom();
                W5 w8 = AbstractC0636vq.a;
                view2.setLeftTopRightBottom(iRound5, iRound6, right, bottom);
                break;
            case 4:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int iRound7 = Math.round(pointF5.x);
                int iRound8 = Math.round(pointF5.y);
                int width = view3.getWidth() + iRound7;
                int height = view3.getHeight() + iRound8;
                W5 w9 = AbstractC0636vq.a;
                view3.setLeftTopRightBottom(iRound7, iRound8, width, height);
                break;
            case 5:
                ((SwitchCompat) obj).setThumbPosition(((Float) obj2).floatValue());
                break;
            case 6:
                ((View) obj).setTransitionAlpha(((Float) obj2).floatValue());
                break;
            case 7:
                ((View) obj).setClipBounds((Rect) obj2);
                break;
            default:
                View view4 = (View) obj;
                float fFloatValue = ((Number) obj2).floatValue();
                Intrinsics.checkNotNullParameter(view4, "view");
                view4.setTag(R.id.tag_blur_radius, Float.valueOf(fFloatValue));
                view4.setRenderEffect(fFloatValue > 0.0f ? RenderEffect.createBlurEffect(fFloatValue, fFloatValue, Shader.TileMode.CLAMP) : null);
                break;
        }
    }
}
