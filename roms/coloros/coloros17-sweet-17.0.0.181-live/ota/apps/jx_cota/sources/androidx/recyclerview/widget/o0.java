package androidx.recyclerview.widget;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o0 f1998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ o0[] f1999b;

    static {
        o0 o0Var = new o0("ALLOW", 0);
        f1998a = o0Var;
        f1999b = new o0[]{o0Var, new o0("PREVENT_WHEN_EMPTY", 1), new o0("PREVENT", 2)};
    }

    public static o0 valueOf(String str) {
        return (o0) Enum.valueOf(o0.class, str);
    }

    public static o0[] values() {
        return (o0[]) f1999b.clone();
    }
}
