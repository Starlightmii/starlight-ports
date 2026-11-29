package r8;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends ka.j implements ja.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b0 f8523b = new b0(0, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b0 f8524c = new b0(0, 1);
    public static final b0 d = new b0(0, 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8525a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0(int i7, int i10) {
        super(i7);
        this.f8525a = i10;
    }

    @Override // ja.a
    public final Object invoke() {
        switch (this.f8525a) {
            case 0:
                return new e0();
            case 1:
                return new i0();
            default:
                return new k0();
        }
    }
}
