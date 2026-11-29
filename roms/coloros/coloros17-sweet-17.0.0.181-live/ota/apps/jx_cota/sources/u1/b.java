package u1;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9531c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f9532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f9533f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9534g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f9535h;

    public b(int i7, b bVar) {
        this.f9529a = i7;
        this.f9530b = bVar.f9530b;
        this.f9531c = bVar.f9531c;
        this.d = bVar.d;
        this.f9532e = bVar.f9532e;
        this.f9533f = bVar.f9533f;
        this.f9534g = bVar.f9534g;
    }

    public final void a(int i7, String str, String str2, String str3) {
        this.f9530b = i7;
        this.d = str;
        this.f9532e = str2;
        this.f9533f = str3;
        if (i7 != 1 && i7 != 7 && i7 != 8) {
            if (i7 == 12) {
                this.f9534g = ((str2.hashCode() * str.hashCode()) + i7) & Integer.MAX_VALUE;
                return;
            } else if (i7 != 13) {
                this.f9534g = ((str3.hashCode() * str2.hashCode() * str.hashCode()) + i7) & Integer.MAX_VALUE;
                return;
            }
        }
        this.f9534g = (str.hashCode() + i7) & Integer.MAX_VALUE;
    }
}
