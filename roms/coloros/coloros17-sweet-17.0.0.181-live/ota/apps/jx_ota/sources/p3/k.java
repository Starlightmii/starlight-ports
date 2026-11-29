package p3;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f12544b;
    public Object c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f12545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f12546f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f12547g;

    public static String a(k kVar, String str) {
        try {
            return com.platform.account.net.utils.b.b(str, kVar.f12543a, kVar.f12544b);
        } catch (Exception e3) {
            ne.a.a("SecurityKey", "encrypt" + e3);
            return null;
        }
    }
}
