package com.google.common.base;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class Functions$IdentityFunction implements o {
    public static final Functions$IdentityFunction INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Functions$IdentityFunction[] f6003a;

    static {
        Functions$IdentityFunction functions$IdentityFunction = new Functions$IdentityFunction("INSTANCE", 0);
        INSTANCE = functions$IdentityFunction;
        f6003a = new Functions$IdentityFunction[]{functions$IdentityFunction};
    }

    public static Functions$IdentityFunction valueOf(String str) {
        return (Functions$IdentityFunction) Enum.valueOf(Functions$IdentityFunction.class, str);
    }

    public static Functions$IdentityFunction[] values() {
        return (Functions$IdentityFunction[]) f6003a.clone();
    }

    @Override // com.google.common.base.o
    public Object apply(Object obj) {
        return obj;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Functions.identity()";
    }
}
