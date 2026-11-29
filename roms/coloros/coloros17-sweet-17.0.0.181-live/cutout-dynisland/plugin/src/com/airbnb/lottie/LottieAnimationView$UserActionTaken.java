package com.airbnb.lottie;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class LottieAnimationView$UserActionTaken {
    public static final LottieAnimationView$UserActionTaken b;
    public static final LottieAnimationView$UserActionTaken c;
    public static final LottieAnimationView$UserActionTaken d;
    public static final LottieAnimationView$UserActionTaken e;
    public static final LottieAnimationView$UserActionTaken f;
    public static final LottieAnimationView$UserActionTaken g;
    public static final /* synthetic */ LottieAnimationView$UserActionTaken[] h;

    static {
        LottieAnimationView$UserActionTaken lottieAnimationView$UserActionTaken = new LottieAnimationView$UserActionTaken("SET_ANIMATION", 0);
        b = lottieAnimationView$UserActionTaken;
        LottieAnimationView$UserActionTaken lottieAnimationView$UserActionTaken2 = new LottieAnimationView$UserActionTaken("SET_PROGRESS", 1);
        c = lottieAnimationView$UserActionTaken2;
        LottieAnimationView$UserActionTaken lottieAnimationView$UserActionTaken3 = new LottieAnimationView$UserActionTaken("SET_REPEAT_MODE", 2);
        d = lottieAnimationView$UserActionTaken3;
        LottieAnimationView$UserActionTaken lottieAnimationView$UserActionTaken4 = new LottieAnimationView$UserActionTaken("SET_REPEAT_COUNT", 3);
        e = lottieAnimationView$UserActionTaken4;
        LottieAnimationView$UserActionTaken lottieAnimationView$UserActionTaken5 = new LottieAnimationView$UserActionTaken("SET_IMAGE_ASSETS", 4);
        f = lottieAnimationView$UserActionTaken5;
        LottieAnimationView$UserActionTaken lottieAnimationView$UserActionTaken6 = new LottieAnimationView$UserActionTaken("PLAY_OPTION", 5);
        g = lottieAnimationView$UserActionTaken6;
        h = new LottieAnimationView$UserActionTaken[]{lottieAnimationView$UserActionTaken, lottieAnimationView$UserActionTaken2, lottieAnimationView$UserActionTaken3, lottieAnimationView$UserActionTaken4, lottieAnimationView$UserActionTaken5, lottieAnimationView$UserActionTaken6};
    }

    public static LottieAnimationView$UserActionTaken valueOf(String str) {
        return (LottieAnimationView$UserActionTaken) Enum.valueOf(LottieAnimationView$UserActionTaken.class, str);
    }

    public static LottieAnimationView$UserActionTaken[] values() {
        return (LottieAnimationView$UserActionTaken[]) h.clone();
    }
}
