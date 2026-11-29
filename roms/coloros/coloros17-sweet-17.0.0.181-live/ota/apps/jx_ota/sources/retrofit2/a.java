package retrofit2;

import okio.Buffer;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f12811b = new a(0);
    public static final a c = new a(1);
    public static final a d = new a(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f12812e = new a(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f12813f = new a(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f12814g = new a(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12815a;

    public /* synthetic */ a(int i9) {
        this.f12815a = i9;
    }

    @Override // retrofit2.j
    public final Object convert(Object obj) {
        switch (this.f12815a) {
            case 0:
                okhttp3.m0 m0Var = (okhttp3.m0) obj;
                try {
                    Buffer buffer = new Buffer();
                    m0Var.d().readAll(buffer);
                    return new eg.g(m0Var.b(), m0Var.a(), buffer);
                } finally {
                    m0Var.close();
                }
            case 1:
                return (okhttp3.i0) obj;
            case 2:
                return (okhttp3.m0) obj;
            case 3:
                return obj.toString();
            case 4:
                ((okhttp3.m0) obj).close();
                return kotlin.n.f10928a;
            default:
                ((okhttp3.m0) obj).close();
                return null;
        }
    }
}
