package androidx.lifecycle;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f1856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f1857b = new Handler();
    public ab.d c;

    public v0(LifecycleService lifecycleService) {
        this.f1856a = new b0(lifecycleService);
    }

    public final void a(Lifecycle$Event lifecycle$Event) {
        ab.d dVar = this.c;
        if (dVar != null) {
            dVar.run();
        }
        ab.d dVar2 = new ab.d(this.f1856a, lifecycle$Event);
        this.c = dVar2;
        this.f1857b.postAtFrontOfQueue(dVar2);
    }
}
