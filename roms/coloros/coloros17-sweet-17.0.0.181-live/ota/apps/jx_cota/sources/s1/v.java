package s1;

/* JADX INFO: loaded from: classes.dex */
public abstract class v implements i {
    public static final long d = b2.q.s(com.heytap.mcssdk.constant.b.f5034b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b0 f8842c;

    public v(String str, boolean z10) {
        this.f8840a = str;
        long jS = b2.q.s(str);
        this.f8841b = jS;
        if (z10) {
            if (jS == d) {
                this.f8842c = l.f8811g;
            } else {
                if (jS != 5614464919154503228L) {
                    throw new h0("unsupported funciton : ".concat(str));
                }
                this.f8842c = l.f8810f;
            }
        }
    }

    public final Object b(g0 g0Var, Object obj, Object obj2) {
        b0 b0Var = this.f8842c;
        return b0Var != null ? b0Var.a(g0Var, obj, obj2) : g0Var.h(obj2, this.f8840a, this.f8841b);
    }
}
