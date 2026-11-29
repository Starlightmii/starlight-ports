package p000if;

import ka.e;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9962b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d(Object obj, int i9, boolean z10) {
        this.f9961a = i9;
        this.c = obj;
        this.f9962b = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9961a) {
            case 0:
                ((e) this.c).f9964a.onHomePage(this.f9962b);
                break;
            default:
                try {
                    v8.d.j("BizTrackDailyStats-Sched", "triggerDebugAsync result: " + ((e) this.c).b(this.f9962b, true));
                } catch (Throwable th) {
                    v8.d.d(5, "BizTrackDailyStats-Sched", "triggerDebugAsync failed", th);
                }
                break;
        }
    }
}
