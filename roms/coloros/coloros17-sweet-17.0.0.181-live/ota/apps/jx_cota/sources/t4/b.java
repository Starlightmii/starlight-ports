package t4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f9375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f9376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ b[] f9377c;

    /* JADX INFO: Fake field, exist only in values array */
    b EF0;

    static {
        b bVar = new b("TYPE_NO_EFFECT", 0);
        b bVar2 = new b("TYPE_FRAMEWORK_FAB", 1);
        b bVar3 = new b("TYPE_FRAMEWORK_DISABLED_FAB", 2);
        b bVar4 = new b("TYPE_CONTENT_PRIMARY_BUTTON", 3);
        f9375a = bVar4;
        b bVar5 = new b("TYPE_CONTENT_DISABLED_PRIMARY_BUTTON", 4);
        f9376b = bVar5;
        f9377c = new b[]{bVar, bVar2, bVar3, bVar4, bVar5};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f9377c.clone();
    }
}
