package com.google.common.base;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class Functions$ToStringFunction implements o {
    public static final Functions$ToStringFunction INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Functions$ToStringFunction[] f6004a;

    static {
        Functions$ToStringFunction functions$ToStringFunction = new Functions$ToStringFunction("INSTANCE", 0);
        INSTANCE = functions$ToStringFunction;
        f6004a = new Functions$ToStringFunction[]{functions$ToStringFunction};
    }

    public static Functions$ToStringFunction valueOf(String str) {
        return (Functions$ToStringFunction) Enum.valueOf(Functions$ToStringFunction.class, str);
    }

    public static Functions$ToStringFunction[] values() {
        return (Functions$ToStringFunction[]) f6004a.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Functions.toStringFunction()";
    }

    @Override // com.google.common.base.o
    public String apply(Object obj) {
        obj.getClass();
        return obj.toString();
    }
}
