package com.coui.appcompat.anim.ability;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class COUIPopupTouchMotionAnimator$AnimationType {
    public static final COUIPopupTouchMotionAnimator$AnimationType DISMISS;
    public static final COUIPopupTouchMotionAnimator$AnimationType NONE;
    public static final COUIPopupTouchMotionAnimator$AnimationType POPUP;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ COUIPopupTouchMotionAnimator$AnimationType[] f3183a;

    static {
        COUIPopupTouchMotionAnimator$AnimationType cOUIPopupTouchMotionAnimator$AnimationType = new COUIPopupTouchMotionAnimator$AnimationType("NONE", 0);
        NONE = cOUIPopupTouchMotionAnimator$AnimationType;
        COUIPopupTouchMotionAnimator$AnimationType cOUIPopupTouchMotionAnimator$AnimationType2 = new COUIPopupTouchMotionAnimator$AnimationType("POPUP", 1);
        POPUP = cOUIPopupTouchMotionAnimator$AnimationType2;
        COUIPopupTouchMotionAnimator$AnimationType cOUIPopupTouchMotionAnimator$AnimationType3 = new COUIPopupTouchMotionAnimator$AnimationType("DISMISS", 2);
        DISMISS = cOUIPopupTouchMotionAnimator$AnimationType3;
        f3183a = new COUIPopupTouchMotionAnimator$AnimationType[]{cOUIPopupTouchMotionAnimator$AnimationType, cOUIPopupTouchMotionAnimator$AnimationType2, cOUIPopupTouchMotionAnimator$AnimationType3};
    }

    public static COUIPopupTouchMotionAnimator$AnimationType valueOf(String str) {
        return (COUIPopupTouchMotionAnimator$AnimationType) Enum.valueOf(COUIPopupTouchMotionAnimator$AnimationType.class, str);
    }

    public static COUIPopupTouchMotionAnimator$AnimationType[] values() {
        return (COUIPopupTouchMotionAnimator$AnimationType[]) f3183a.clone();
    }
}
