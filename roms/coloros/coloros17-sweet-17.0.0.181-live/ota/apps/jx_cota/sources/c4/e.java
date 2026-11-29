package c4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f2683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f2684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f2685c;
    public static final /* synthetic */ e[] d;

    static {
        e eVar = new e("X", 0);
        f2683a = eVar;
        e eVar2 = new e("Y", 1);
        f2684b = eVar2;
        e eVar3 = new e("XY", 2);
        f2685c = eVar3;
        d = new e[]{eVar, eVar2, eVar3};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) d.clone();
    }
}
