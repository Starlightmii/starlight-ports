package com.oplus.anim;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class EffectiveAnimationDrawable$OnVisibleAction {
    public static final EffectiveAnimationDrawable$OnVisibleAction NONE;
    public static final EffectiveAnimationDrawable$OnVisibleAction PLAY;
    public static final EffectiveAnimationDrawable$OnVisibleAction RESUME;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EffectiveAnimationDrawable$OnVisibleAction[] f7215a;

    static {
        EffectiveAnimationDrawable$OnVisibleAction effectiveAnimationDrawable$OnVisibleAction = new EffectiveAnimationDrawable$OnVisibleAction("NONE", 0);
        NONE = effectiveAnimationDrawable$OnVisibleAction;
        EffectiveAnimationDrawable$OnVisibleAction effectiveAnimationDrawable$OnVisibleAction2 = new EffectiveAnimationDrawable$OnVisibleAction("PLAY", 1);
        PLAY = effectiveAnimationDrawable$OnVisibleAction2;
        EffectiveAnimationDrawable$OnVisibleAction effectiveAnimationDrawable$OnVisibleAction3 = new EffectiveAnimationDrawable$OnVisibleAction("RESUME", 2);
        RESUME = effectiveAnimationDrawable$OnVisibleAction3;
        f7215a = new EffectiveAnimationDrawable$OnVisibleAction[]{effectiveAnimationDrawable$OnVisibleAction, effectiveAnimationDrawable$OnVisibleAction2, effectiveAnimationDrawable$OnVisibleAction3};
    }

    public static EffectiveAnimationDrawable$OnVisibleAction valueOf(String str) {
        return (EffectiveAnimationDrawable$OnVisibleAction) Enum.valueOf(EffectiveAnimationDrawable$OnVisibleAction.class, str);
    }

    public static EffectiveAnimationDrawable$OnVisibleAction[] values() {
        return (EffectiveAnimationDrawable$OnVisibleAction[]) f7215a.clone();
    }
}
