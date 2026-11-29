package com.coui.appcompat.animation.touchanimation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class COUITouchMotionAnimator$DeformAnchor {
    public static final COUITouchMotionAnimator$DeformAnchor BOTTOM_CENTER;
    public static final COUITouchMotionAnimator$DeformAnchor CENTER;
    public static final COUITouchMotionAnimator$DeformAnchor LEFT_CENTER;
    public static final COUITouchMotionAnimator$DeformAnchor RIGHT_CENTER;
    public static final COUITouchMotionAnimator$DeformAnchor TOP_CENTER;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ COUITouchMotionAnimator$DeformAnchor[] f3301a;

    static {
        COUITouchMotionAnimator$DeformAnchor cOUITouchMotionAnimator$DeformAnchor = new COUITouchMotionAnimator$DeformAnchor("TOP_CENTER", 0);
        TOP_CENTER = cOUITouchMotionAnimator$DeformAnchor;
        COUITouchMotionAnimator$DeformAnchor cOUITouchMotionAnimator$DeformAnchor2 = new COUITouchMotionAnimator$DeformAnchor("LEFT_CENTER", 1);
        LEFT_CENTER = cOUITouchMotionAnimator$DeformAnchor2;
        COUITouchMotionAnimator$DeformAnchor cOUITouchMotionAnimator$DeformAnchor3 = new COUITouchMotionAnimator$DeformAnchor("BOTTOM_CENTER", 2);
        BOTTOM_CENTER = cOUITouchMotionAnimator$DeformAnchor3;
        COUITouchMotionAnimator$DeformAnchor cOUITouchMotionAnimator$DeformAnchor4 = new COUITouchMotionAnimator$DeformAnchor("CENTER", 3);
        CENTER = cOUITouchMotionAnimator$DeformAnchor4;
        COUITouchMotionAnimator$DeformAnchor cOUITouchMotionAnimator$DeformAnchor5 = new COUITouchMotionAnimator$DeformAnchor("RIGHT_CENTER", 4);
        RIGHT_CENTER = cOUITouchMotionAnimator$DeformAnchor5;
        f3301a = new COUITouchMotionAnimator$DeformAnchor[]{cOUITouchMotionAnimator$DeformAnchor, cOUITouchMotionAnimator$DeformAnchor2, cOUITouchMotionAnimator$DeformAnchor3, cOUITouchMotionAnimator$DeformAnchor4, cOUITouchMotionAnimator$DeformAnchor5};
    }

    public static COUITouchMotionAnimator$DeformAnchor valueOf(String str) {
        return (COUITouchMotionAnimator$DeformAnchor) Enum.valueOf(COUITouchMotionAnimator$DeformAnchor.class, str);
    }

    public static COUITouchMotionAnimator$DeformAnchor[] values() {
        return (COUITouchMotionAnimator$DeformAnchor[]) f3301a.clone();
    }
}
