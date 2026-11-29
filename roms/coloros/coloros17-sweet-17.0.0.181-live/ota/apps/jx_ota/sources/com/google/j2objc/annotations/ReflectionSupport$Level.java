package com.google.j2objc.annotations;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ReflectionSupport$Level {
    public static final ReflectionSupport$Level FULL;
    public static final ReflectionSupport$Level NATIVE_ONLY;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ReflectionSupport$Level[] f7098a;

    static {
        ReflectionSupport$Level reflectionSupport$Level = new ReflectionSupport$Level("NATIVE_ONLY", 0);
        NATIVE_ONLY = reflectionSupport$Level;
        ReflectionSupport$Level reflectionSupport$Level2 = new ReflectionSupport$Level("FULL", 1);
        FULL = reflectionSupport$Level2;
        f7098a = new ReflectionSupport$Level[]{reflectionSupport$Level, reflectionSupport$Level2};
    }

    public static ReflectionSupport$Level valueOf(String str) {
        return (ReflectionSupport$Level) Enum.valueOf(ReflectionSupport$Level.class, str);
    }

    public static ReflectionSupport$Level[] values() {
        return (ReflectionSupport$Level[]) f7098a.clone();
    }
}
