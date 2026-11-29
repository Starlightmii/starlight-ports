package h5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f6210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f6211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f6212c;
    public static final /* synthetic */ b[] d;

    static {
        b bVar = new b("EDGE_STYLE_0", 0);
        f6210a = bVar;
        b bVar2 = new b("EDGE_STYLE_1", 1);
        f6211b = bVar2;
        b bVar3 = new b("EDGE_STYLE_2", 2);
        f6212c = bVar3;
        d = new b[]{bVar, bVar2, bVar3};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) d.clone();
    }
}
