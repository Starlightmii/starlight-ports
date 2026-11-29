package com.bumptech.glide;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f2912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f2913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f2914c;
    public static final f d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ f[] f2915e;

    static {
        f fVar = new f("IMMEDIATE", 0);
        f2912a = fVar;
        f fVar2 = new f("HIGH", 1);
        f2913b = fVar2;
        f fVar3 = new f("NORMAL", 2);
        f2914c = fVar3;
        f fVar4 = new f("LOW", 3);
        d = fVar4;
        f2915e = new f[]{fVar, fVar2, fVar3, fVar4};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f2915e.clone();
    }
}
