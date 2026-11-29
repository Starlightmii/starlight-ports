package defpackage;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ce {
    public static final boolean a;
    public static final s3 b;
    public static final s3 c;
    public static final s3 d;

    static {
        boolean z;
        try {
            Class.forName("java.sql.Date");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        a = z;
        if (z) {
            b = ae.c;
            c = ae.d;
            d = be.c;
        } else {
            b = null;
            c = null;
            d = null;
        }
    }
}
