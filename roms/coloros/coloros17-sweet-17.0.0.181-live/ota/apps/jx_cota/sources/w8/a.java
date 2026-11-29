package w8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f10202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f10203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f10204c;
    public static final /* synthetic */ a[] d;

    static {
        a aVar = new a("NONE", 0);
        f10202a = aVar;
        a aVar2 = new a("START", 1);
        f10203b = aVar2;
        a aVar3 = new a("PAUSE", 2);
        a aVar4 = new a("ERROR", 3);
        f10204c = aVar4;
        d = new a[]{aVar, aVar2, aVar3, aVar4, new a("FINISH", 4)};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) d.clone();
    }
}
