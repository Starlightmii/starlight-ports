package androidx.core.app;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import be.e;
import java.util.HashMap;
import q.f;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class JobIntentService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f1347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f1348b;

    static {
        new HashMap();
    }

    public abstract void a();

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        f fVar = this.f1347a;
        if (fVar != null) {
            return fVar.getBinder();
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.f1347a = new f(this);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i9, int i10) {
        return 2;
    }
}
