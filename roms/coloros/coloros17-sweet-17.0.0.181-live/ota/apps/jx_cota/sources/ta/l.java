package ta;

/* JADX INFO: loaded from: classes.dex */
public final class l extends ka.j implements ja.p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f9454b = new l(2, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f9455c = new l(2, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9456a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(int i7, int i10) {
        super(i7);
        this.f9456a = i10;
    }

    @Override // ja.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f9456a) {
            case 0:
                return ((aa.k) obj).D((aa.i) obj2);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            default:
                return ((aa.k) obj).D((aa.i) obj2);
        }
    }
}
