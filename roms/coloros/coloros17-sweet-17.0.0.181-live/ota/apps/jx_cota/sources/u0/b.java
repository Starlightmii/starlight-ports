package u0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f9505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f9506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f9507c;
    public static final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f9508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f9509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ b[] f9510g;

    /* JADX INFO: Fake field, exist only in values array */
    b EF0;

    static {
        b bVar = new b("PENALTY_LOG", 0);
        b bVar2 = new b("PENALTY_DEATH", 1);
        b bVar3 = new b("DETECT_FRAGMENT_REUSE", 2);
        f9505a = bVar3;
        b bVar4 = new b("DETECT_FRAGMENT_TAG_USAGE", 3);
        f9506b = bVar4;
        b bVar5 = new b("DETECT_RETAIN_INSTANCE_USAGE", 4);
        f9507c = bVar5;
        b bVar6 = new b("DETECT_SET_USER_VISIBLE_HINT", 5);
        d = bVar6;
        b bVar7 = new b("DETECT_TARGET_FRAGMENT_USAGE", 6);
        f9508e = bVar7;
        b bVar8 = new b("DETECT_WRONG_FRAGMENT_CONTAINER", 7);
        f9509f = bVar8;
        f9510g = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f9510g.clone();
    }
}
