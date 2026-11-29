package a0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f3a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f4b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f5c;
    public static final a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f6e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a[] f7f;

    /* JADX INFO: Fake field, exist only in values array */
    a EF1;

    static {
        a aVar = new a("CLEAR", 0);
        a aVar2 = new a("SRC", 1);
        a aVar3 = new a("DST", 2);
        a aVar4 = new a("SRC_OVER", 3);
        a aVar5 = new a("DST_OVER", 4);
        a aVar6 = new a("SRC_IN", 5);
        a aVar7 = new a("DST_IN", 6);
        a aVar8 = new a("SRC_OUT", 7);
        a aVar9 = new a("DST_OUT", 8);
        a aVar10 = new a("SRC_ATOP", 9);
        a aVar11 = new a("DST_ATOP", 10);
        a aVar12 = new a("XOR", 11);
        a aVar13 = new a("PLUS", 12);
        f3a = aVar13;
        a aVar14 = new a("MODULATE", 13);
        a aVar15 = new a("SCREEN", 14);
        f4b = aVar15;
        a aVar16 = new a("OVERLAY", 15);
        f5c = aVar16;
        a aVar17 = new a("DARKEN", 16);
        d = aVar17;
        a aVar18 = new a("LIGHTEN", 17);
        f6e = aVar18;
        f7f = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15, aVar16, aVar17, aVar18, new a("COLOR_DODGE", 18), new a("COLOR_BURN", 19), new a("HARD_LIGHT", 20), new a("SOFT_LIGHT", 21), new a("DIFFERENCE", 22), new a("EXCLUSION", 23), new a("MULTIPLY", 24), new a("HUE", 25), new a("SATURATION", 26), new a("COLOR", 27), new a("LUMINOSITY", 28)};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f7f.clone();
    }
}
