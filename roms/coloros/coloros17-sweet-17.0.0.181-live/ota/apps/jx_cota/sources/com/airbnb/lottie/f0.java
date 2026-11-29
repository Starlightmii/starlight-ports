package com.airbnb.lottie;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f0 f2803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f0 f2804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f0 f2805c;
    public static final /* synthetic */ f0[] d;

    static {
        f0 f0Var = new f0("AUTOMATIC", 0);
        f2803a = f0Var;
        f0 f0Var2 = new f0("HARDWARE", 1);
        f2804b = f0Var2;
        f0 f0Var3 = new f0("SOFTWARE", 2);
        f2805c = f0Var3;
        d = new f0[]{f0Var, f0Var2, f0Var3};
    }

    public static f0 valueOf(String str) {
        return (f0) Enum.valueOf(f0.class, str);
    }

    public static f0[] values() {
        return (f0[]) d.clone();
    }
}
