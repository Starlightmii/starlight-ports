package com.coui.appcompat.animation.touchanimation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class COUITouchMotionAnimator$AnimationParamsType {
    public static final COUITouchMotionAnimator$AnimationParamsType MAX;
    public static final COUITouchMotionAnimator$AnimationParamsType MID;
    public static final COUITouchMotionAnimator$AnimationParamsType MIN;
    public static final COUITouchMotionAnimator$AnimationParamsType SLIDE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ COUITouchMotionAnimator$AnimationParamsType[] f3300a;

    static {
        COUITouchMotionAnimator$AnimationParamsType cOUITouchMotionAnimator$AnimationParamsType = new COUITouchMotionAnimator$AnimationParamsType("MIN", 0);
        MIN = cOUITouchMotionAnimator$AnimationParamsType;
        COUITouchMotionAnimator$AnimationParamsType cOUITouchMotionAnimator$AnimationParamsType2 = new COUITouchMotionAnimator$AnimationParamsType("MID", 1);
        MID = cOUITouchMotionAnimator$AnimationParamsType2;
        COUITouchMotionAnimator$AnimationParamsType cOUITouchMotionAnimator$AnimationParamsType3 = new COUITouchMotionAnimator$AnimationParamsType("MAX", 2);
        MAX = cOUITouchMotionAnimator$AnimationParamsType3;
        COUITouchMotionAnimator$AnimationParamsType cOUITouchMotionAnimator$AnimationParamsType4 = new COUITouchMotionAnimator$AnimationParamsType("SLIDE", 3);
        SLIDE = cOUITouchMotionAnimator$AnimationParamsType4;
        f3300a = new COUITouchMotionAnimator$AnimationParamsType[]{cOUITouchMotionAnimator$AnimationParamsType, cOUITouchMotionAnimator$AnimationParamsType2, cOUITouchMotionAnimator$AnimationParamsType3, cOUITouchMotionAnimator$AnimationParamsType4};
    }

    public static COUITouchMotionAnimator$AnimationParamsType valueOf(String str) {
        return (COUITouchMotionAnimator$AnimationParamsType) Enum.valueOf(COUITouchMotionAnimator$AnimationParamsType.class, str);
    }

    public static COUITouchMotionAnimator$AnimationParamsType[] values() {
        return (COUITouchMotionAnimator$AnimationParamsType[]) f3300a.clone();
    }
}
