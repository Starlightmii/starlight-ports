package m;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f11493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f11494b;

    public g(h hVar) {
        this.f11494b = hVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f11493a.f11500b - ((i) obj).f11500b;
    }

    public final String toString() {
        String string = "[ ";
        if (this.f11493a != null) {
            for (int i9 = 0; i9 < 9; i9++) {
                StringBuilder sbS = androidx.view.e.s(string);
                sbS.append(this.f11493a.f11504h[i9]);
                sbS.append(" ");
                string = sbS.toString();
            }
        }
        StringBuilder sbU = androidx.view.e.u(string, "] ");
        sbU.append(this.f11493a);
        return sbU.toString();
    }
}
