package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f1715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f1716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f1717c;
    public static final n d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n f1718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ n[] f1719f;

    static {
        n nVar = new n("DESTROYED", 0);
        f1715a = nVar;
        n nVar2 = new n("INITIALIZED", 1);
        f1716b = nVar2;
        n nVar3 = new n("CREATED", 2);
        f1717c = nVar3;
        n nVar4 = new n("STARTED", 3);
        d = nVar4;
        n nVar5 = new n("RESUMED", 4);
        f1718e = nVar5;
        f1719f = new n[]{nVar, nVar2, nVar3, nVar4, nVar5};
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f1719f.clone();
    }
}
