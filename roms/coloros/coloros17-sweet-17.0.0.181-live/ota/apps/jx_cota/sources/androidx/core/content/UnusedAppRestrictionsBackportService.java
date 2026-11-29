package androidx.core.content;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import y.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class UnusedAppRestrictionsBackportService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f1269a = new h(this);

    public abstract void a();

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f1269a;
    }
}
