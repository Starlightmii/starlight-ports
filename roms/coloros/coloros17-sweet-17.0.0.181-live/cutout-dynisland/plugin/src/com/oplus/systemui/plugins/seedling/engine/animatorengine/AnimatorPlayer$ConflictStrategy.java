package com.oplus.systemui.plugins.seedling.engine.animatorengine;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class AnimatorPlayer$ConflictStrategy {
    public static final AnimatorPlayer$ConflictStrategy b;
    public static final AnimatorPlayer$ConflictStrategy c;
    public static final AnimatorPlayer$ConflictStrategy d;
    public static final /* synthetic */ AnimatorPlayer$ConflictStrategy[] e;

    static {
        AnimatorPlayer$ConflictStrategy animatorPlayer$ConflictStrategy = new AnimatorPlayer$ConflictStrategy("EXCLUSIVE", 0);
        b = animatorPlayer$ConflictStrategy;
        AnimatorPlayer$ConflictStrategy animatorPlayer$ConflictStrategy2 = new AnimatorPlayer$ConflictStrategy("AFTER", 1);
        c = animatorPlayer$ConflictStrategy2;
        AnimatorPlayer$ConflictStrategy animatorPlayer$ConflictStrategy3 = new AnimatorPlayer$ConflictStrategy("TOGETHER", 2);
        d = animatorPlayer$ConflictStrategy3;
        AnimatorPlayer$ConflictStrategy[] animatorPlayer$ConflictStrategyArr = {animatorPlayer$ConflictStrategy, animatorPlayer$ConflictStrategy2, animatorPlayer$ConflictStrategy3};
        e = animatorPlayer$ConflictStrategyArr;
        kotlin.enums.a.a(animatorPlayer$ConflictStrategyArr);
    }

    public static AnimatorPlayer$ConflictStrategy valueOf(String str) {
        return (AnimatorPlayer$ConflictStrategy) Enum.valueOf(AnimatorPlayer$ConflictStrategy.class, str);
    }

    public static AnimatorPlayer$ConflictStrategy[] values() {
        return (AnimatorPlayer$ConflictStrategy[]) e.clone();
    }
}
