package kotlinx.coroutines.sync;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n1.c f6829a = new n1.c(9, "UNLOCK_FAIL");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n1.c f6830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n1.c f6831c;
    public static final a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f6832e;

    static {
        n1.c cVar = new n1.c(9, "LOCKED");
        f6830b = cVar;
        n1.c cVar2 = new n1.c(9, "UNLOCKED");
        f6831c = cVar2;
        d = new a(cVar);
        f6832e = new a(cVar2);
    }

    public static i a() {
        i iVar = new i();
        iVar._state = f6832e;
        return iVar;
    }
}
