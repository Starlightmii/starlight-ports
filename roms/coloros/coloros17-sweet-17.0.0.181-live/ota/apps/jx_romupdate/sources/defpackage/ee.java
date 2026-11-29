package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class ee {
    public static final ee a;
    public static final ee b;
    public static final /* synthetic */ ee[] c;

    /* JADX INFO: Fake field, exist only in values array */
    ee EF0;

    static {
        ee eeVar = new ee("CR", 0);
        ee eeVar2 = new ee("CRLF", 1);
        a = eeVar2;
        ee eeVar3 = new ee("LF", 2);
        b = eeVar3;
        c = new ee[]{eeVar, eeVar2, eeVar3};
    }

    public static ee valueOf(String str) {
        return (ee) Enum.valueOf(ee.class, str);
    }

    public static ee[] values() {
        return (ee[]) c.clone();
    }
}
