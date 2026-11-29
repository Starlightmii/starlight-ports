package t;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f9283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w f9284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w f9285c;
    public static final w d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ w[] f9286e;

    static {
        w wVar = new w("UNDEFINED", 0);
        f9283a = wVar;
        w wVar2 = new w("SETUP", 1);
        f9284b = wVar2;
        w wVar3 = new w("MOVING", 2);
        f9285c = wVar3;
        w wVar4 = new w("FINISHED", 3);
        d = wVar4;
        f9286e = new w[]{wVar, wVar2, wVar3, wVar4};
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) f9286e.clone();
    }
}
