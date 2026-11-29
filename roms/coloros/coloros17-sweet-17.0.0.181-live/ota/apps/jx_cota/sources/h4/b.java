package h4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f6186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f6187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f6188c;
    public static final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ b[] f6189e;

    static {
        b bVar = new b("PRIMARY", 0);
        f6186a = bVar;
        b bVar2 = new b("SECONDARY", 1);
        f6187b = bVar2;
        b bVar3 = new b("TRANSPARENT", 2);
        f6188c = bVar3;
        b bVar4 = new b("UNKNOWN", 3);
        d = bVar4;
        f6189e = new b[]{bVar, bVar2, bVar3, bVar4};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f6189e.clone();
    }
}
