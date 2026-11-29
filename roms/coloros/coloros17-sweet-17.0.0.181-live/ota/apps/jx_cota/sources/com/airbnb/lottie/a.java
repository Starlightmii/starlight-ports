package com.airbnb.lottie;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f2760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ a[] f2761c;

    static {
        a aVar = new a("AUTOMATIC", 0);
        f2759a = aVar;
        a aVar2 = new a("ENABLED", 1);
        f2760b = aVar2;
        f2761c = new a[]{aVar, aVar2, new a("DISABLED", 2)};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f2761c.clone();
    }
}
