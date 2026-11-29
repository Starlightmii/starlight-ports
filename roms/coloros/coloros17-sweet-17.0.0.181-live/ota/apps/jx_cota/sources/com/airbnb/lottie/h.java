package com.airbnb.lottie;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f2806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f2807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f2808c;
    public static final h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f2809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h f2810f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ h[] f2811g;

    static {
        h hVar = new h("SET_ANIMATION", 0);
        f2806a = hVar;
        h hVar2 = new h("SET_PROGRESS", 1);
        f2807b = hVar2;
        h hVar3 = new h("SET_REPEAT_MODE", 2);
        f2808c = hVar3;
        h hVar4 = new h("SET_REPEAT_COUNT", 3);
        d = hVar4;
        h hVar5 = new h("SET_IMAGE_ASSETS", 4);
        f2809e = hVar5;
        h hVar6 = new h("PLAY_OPTION", 5);
        f2810f = hVar6;
        f2811g = new h[]{hVar, hVar2, hVar3, hVar4, hVar5, hVar6};
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f2811g.clone();
    }
}
