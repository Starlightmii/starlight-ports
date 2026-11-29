package bb;

import android.os.IBinder;
import android.util.Log;
import db.f;

/* JADX INFO: loaded from: classes.dex */
public final class b implements IBinder.DeathRecipient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f2653a;

    public b(f fVar) {
        this.f2653a = fVar;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        Log.e("IDHelper", "1029");
        if (this.f2653a.f5516a != null) {
            this.f2653a.f5516a.asBinder().unlinkToDeath(this.f2653a.j, 0);
            this.f2653a.f5516a = null;
        }
    }
}
