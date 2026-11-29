package com.oplus.anim;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f5218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f5219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f5220c;
    public static final q d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q f5221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final q f5222f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ q[] f5223g;

    static {
        q qVar = new q("SET_ANIMATION", 0);
        f5218a = qVar;
        q qVar2 = new q("SET_PROGRESS", 1);
        f5219b = qVar2;
        q qVar3 = new q("SET_REPEAT_MODE", 2);
        f5220c = qVar3;
        q qVar4 = new q("SET_REPEAT_COUNT", 3);
        d = qVar4;
        q qVar5 = new q("SET_IMAGE_ASSETS", 4);
        f5221e = qVar5;
        q qVar6 = new q("PLAY_OPTION", 5);
        f5222f = qVar6;
        f5223g = new q[]{qVar, qVar2, qVar3, qVar4, qVar5, qVar6};
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) f5223g.clone();
    }
}
