package com.oplus.vfxsdk.common;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class AnimatorType {
    public static final AnimatorType b;
    public static final AnimatorType c;
    public static final /* synthetic */ AnimatorType[] d;

    static {
        AnimatorType animatorType = new AnimatorType("Animator", 0);
        b = animatorType;
        AnimatorType animatorType2 = new AnimatorType("Slot", 1);
        c = animatorType2;
        AnimatorType[] animatorTypeArr = {animatorType, animatorType2};
        d = animatorTypeArr;
        kotlin.enums.a.a(animatorTypeArr);
    }

    public static AnimatorType valueOf(String str) {
        return (AnimatorType) Enum.valueOf(AnimatorType.class, str);
    }

    public static AnimatorType[] values() {
        return (AnimatorType[]) d.clone();
    }
}
