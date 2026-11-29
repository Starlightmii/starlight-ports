package k5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f6544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f6545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f6546c;
    public static final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f6547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b[] f6548f;

    static {
        b bVar = new b("TYPE_CAPSULE_1", 0);
        f6544a = bVar;
        b bVar2 = new b("TYPE_CAPSULE_2", 1);
        f6545b = bVar2;
        b bVar3 = new b("TYPE_CIRCLE_1", 2);
        f6546c = bVar3;
        b bVar4 = new b("TYPE_ROUNDRECT_1", 3);
        d = bVar4;
        b bVar5 = new b("TYPE_SWITCH", 4);
        f6547e = bVar5;
        f6548f = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, new b("TYPE_SEEKBAR", 5), new b("TYPE_CHIP_TAB", 6), new b("TYPE_BOTTOM_NAVIGATION", 7), new b("TYPE_FAB", 8)};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f6548f.clone();
    }
}
