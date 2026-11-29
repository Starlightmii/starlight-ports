package b4;

/* JADX INFO: loaded from: classes.dex */
public final class g extends androidx.appcompat.app.b {
    public final /* synthetic */ b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f2554e;

    public g(b bVar, h hVar) {
        this.d = bVar;
        this.f2554e = hVar;
    }

    @Override // androidx.appcompat.app.b
    public final float d(Object obj) {
        float f2;
        switch (this.d.f2541a) {
            case 0:
                f2 = ((e) obj).f2551q;
                break;
            case 1:
                f2 = ((e) obj).f2552r;
                break;
            case 2:
                f2 = ((k) obj).f2571o;
                break;
            case 3:
                f2 = ((n) obj).f2583p;
                break;
            default:
                f2 = ((n) obj).f2584q;
                break;
        }
        return Float.valueOf(f2).floatValue();
    }

    @Override // androidx.appcompat.app.b
    public final void n(Object obj, float f2) {
        this.f2554e.d(obj, f2);
    }
}
