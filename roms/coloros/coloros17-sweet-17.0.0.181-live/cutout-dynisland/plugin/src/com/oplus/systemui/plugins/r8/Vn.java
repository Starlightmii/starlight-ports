package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.graphics.Rect;
import android.util.TypedValue;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator$DeformAnchor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class Vn {
    public Rect a;
    public COUITouchMotionAnimator$DeformAnchor b;
    public boolean c;

    public static final int a(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) Math.rint(TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics()));
    }
}
