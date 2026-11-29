package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class z8 {
    private static final /* synthetic */ z8[] $VALUES;
    public static final z8 ON_ANY;
    public static final z8 ON_CREATE;
    public static final z8 ON_DESTROY;
    public static final z8 ON_PAUSE;
    public static final z8 ON_RESUME;
    public static final z8 ON_START;
    public static final z8 ON_STOP;

    static {
        z8 z8Var = new z8("ON_CREATE", 0);
        ON_CREATE = z8Var;
        z8 z8Var2 = new z8("ON_START", 1);
        ON_START = z8Var2;
        z8 z8Var3 = new z8("ON_RESUME", 2);
        ON_RESUME = z8Var3;
        z8 z8Var4 = new z8("ON_PAUSE", 3);
        ON_PAUSE = z8Var4;
        z8 z8Var5 = new z8("ON_STOP", 4);
        ON_STOP = z8Var5;
        z8 z8Var6 = new z8("ON_DESTROY", 5);
        ON_DESTROY = z8Var6;
        z8 z8Var7 = new z8("ON_ANY", 6);
        ON_ANY = z8Var7;
        $VALUES = new z8[]{z8Var, z8Var2, z8Var3, z8Var4, z8Var5, z8Var6, z8Var7};
    }

    public static z8 valueOf(String str) {
        return (z8) Enum.valueOf(z8.class, str);
    }

    public static z8[] values() {
        return (z8[]) $VALUES.clone();
    }
}
