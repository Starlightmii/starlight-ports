package com.coui.appcompat.animation.touchanimation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class COUITouchMotionAnimator$DeformAnchor {
    public static final COUITouchMotionAnimator$DeformAnchor b;
    public static final /* synthetic */ COUITouchMotionAnimator$DeformAnchor[] c;

    /* JADX INFO: Fake field, exist only in values array */
    COUITouchMotionAnimator$DeformAnchor EF0;

    static {
        COUITouchMotionAnimator$DeformAnchor cOUITouchMotionAnimator$DeformAnchor = new COUITouchMotionAnimator$DeformAnchor("TOP_CENTER", 0);
        COUITouchMotionAnimator$DeformAnchor cOUITouchMotionAnimator$DeformAnchor2 = new COUITouchMotionAnimator$DeformAnchor("LEFT_CENTER", 1);
        COUITouchMotionAnimator$DeformAnchor cOUITouchMotionAnimator$DeformAnchor3 = new COUITouchMotionAnimator$DeformAnchor("BOTTOM_CENTER", 2);
        COUITouchMotionAnimator$DeformAnchor cOUITouchMotionAnimator$DeformAnchor4 = new COUITouchMotionAnimator$DeformAnchor("CENTER", 3);
        b = cOUITouchMotionAnimator$DeformAnchor4;
        c = new COUITouchMotionAnimator$DeformAnchor[]{cOUITouchMotionAnimator$DeformAnchor, cOUITouchMotionAnimator$DeformAnchor2, cOUITouchMotionAnimator$DeformAnchor3, cOUITouchMotionAnimator$DeformAnchor4, new COUITouchMotionAnimator$DeformAnchor("RIGHT_CENTER", 4)};
    }

    public static COUITouchMotionAnimator$DeformAnchor valueOf(String str) {
        return (COUITouchMotionAnimator$DeformAnchor) Enum.valueOf(COUITouchMotionAnimator$DeformAnchor.class, str);
    }

    public static COUITouchMotionAnimator$DeformAnchor[] values() {
        return (COUITouchMotionAnimator$DeformAnchor[]) c.clone();
    }
}
