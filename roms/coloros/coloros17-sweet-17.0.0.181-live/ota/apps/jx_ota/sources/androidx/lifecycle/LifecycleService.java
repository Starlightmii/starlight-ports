package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public class LifecycleService extends Service implements y {
    private final v0 mDispatcher = new v0(this);

    @Override // androidx.lifecycle.y
    public r getLifecycle() {
        return this.mDispatcher.f1856a;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        this.mDispatcher.a(Lifecycle$Event.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.mDispatcher.a(Lifecycle$Event.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        v0 v0Var = this.mDispatcher;
        v0Var.a(Lifecycle$Event.ON_STOP);
        v0Var.a(Lifecycle$Event.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i9) {
        this.mDispatcher.a(Lifecycle$Event.ON_START);
        super.onStart(intent, i9);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i9, int i10) {
        return super.onStartCommand(intent, i9, i10);
    }
}
