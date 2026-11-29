package com.oplus.anim;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f5240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z f5241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z f5242c;
    public static final /* synthetic */ z[] d;

    static {
        z zVar = new z("AUTOMATIC", 0);
        f5240a = zVar;
        z zVar2 = new z("HARDWARE", 1);
        f5241b = zVar2;
        z zVar3 = new z("SOFTWARE", 2);
        f5242c = zVar3;
        d = new z[]{zVar, zVar2, zVar3};
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) d.clone();
    }
}
