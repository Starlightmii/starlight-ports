package eh;

import android.os.IBinder;
import android.util.Log;
import gh.e;
import hd.v;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements IBinder.DeathRecipient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8768b;

    public /* synthetic */ a(Object obj, int i9) {
        this.f8767a = i9;
        this.f8768b = obj;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        switch (this.f8767a) {
            case 0:
                Log.e("IDHelper", "1029");
                if (((e) this.f8768b).f9344a != null) {
                    ((e) this.f8768b).f9344a.asBinder().unlinkToDeath(((e) this.f8768b).f9351j, 0);
                    ((e) this.f8768b).f9344a = null;
                }
                break;
            default:
                l.c("SkinThermalTemperatureUtils", "HoraeProxyUtils binderDied");
                ((v) this.f8768b).f9697a = null;
                break;
        }
    }
}
