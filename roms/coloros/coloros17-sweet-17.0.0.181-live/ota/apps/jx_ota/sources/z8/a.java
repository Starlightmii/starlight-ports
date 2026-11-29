package z8;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f13795b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ta.d d;

    public /* synthetic */ a(ta.d dVar, String str, int i9, int i10) {
        this.f13794a = i10;
        this.d = dVar;
        this.f13795b = str;
        this.c = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13794a) {
            case 0:
                StringBuilder sb2 = new StringBuilder("RETRY_");
                int i9 = this.c;
                sb2.append(i9 + 1);
                ta.d.a(this.d, this.f13795b, i9, sb2.toString());
                break;
            default:
                StringBuilder sb3 = new StringBuilder("NETWORK_RESUME_");
                int i10 = this.c;
                sb3.append(i10 + 1);
                ta.d.a(this.d, this.f13795b, i10, sb3.toString());
                break;
        }
    }
}
