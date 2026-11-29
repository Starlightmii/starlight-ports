package z2;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f10972b = new l(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f10973c = new l(1);
    public static final l d = new l(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10974a;

    public /* synthetic */ l(int i7) {
        this.f10974a = i7;
    }

    public final boolean a(int i7) {
        switch (this.f10974a) {
            case 0:
                return false;
            case 1:
                return (i7 == 3 || i7 == 5) ? false : true;
            default:
                return i7 == 2;
        }
    }
}
