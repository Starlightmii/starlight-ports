package org.apache.commons.lang3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class ClassUtils$Interfaces {
    public static final ClassUtils$Interfaces EXCLUDE;
    public static final ClassUtils$Interfaces INCLUDE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ClassUtils$Interfaces[] f12344a;

    static {
        ClassUtils$Interfaces classUtils$Interfaces = new ClassUtils$Interfaces("INCLUDE", 0);
        INCLUDE = classUtils$Interfaces;
        ClassUtils$Interfaces classUtils$Interfaces2 = new ClassUtils$Interfaces("EXCLUDE", 1);
        EXCLUDE = classUtils$Interfaces2;
        f12344a = new ClassUtils$Interfaces[]{classUtils$Interfaces, classUtils$Interfaces2};
    }

    public static ClassUtils$Interfaces valueOf(String str) {
        return (ClassUtils$Interfaces) Enum.valueOf(ClassUtils$Interfaces.class, str);
    }

    public static ClassUtils$Interfaces[] values() {
        return (ClassUtils$Interfaces[]) f12344a.clone();
    }
}
