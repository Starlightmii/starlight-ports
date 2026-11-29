package i4;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zzaf;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class s implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f9773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9774b;
    public boolean c;
    public IBinder d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f9775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ComponentName f9776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u f9777g;

    public s(u uVar, r rVar) {
        Objects.requireNonNull(uVar);
        this.f9777g = uVar;
        this.f9775e = rVar;
        this.f9773a = new HashMap();
        this.f9774b = 2;
    }

    public final ConnectionResult a(String str, Executor executor) {
        ConnectionResult connectionResult;
        try {
            Intent intentA = m.a(this.f9777g.f9783b, this.f9775e);
            this.f9774b = 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            StrictMode.setVmPolicy(r4.c.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            try {
                u uVar = this.f9777g;
                q4.a aVar = uVar.d;
                Context context = uVar.f9783b;
                r rVar = this.f9775e;
                boolean zB = aVar.b(context, str, intentA, this, executor);
                this.c = zB;
                if (zB) {
                    uVar.c.sendMessageDelayed(uVar.c.obtainMessage(1, rVar), uVar.f9785f);
                    connectionResult = ConnectionResult.f5011f;
                } else {
                    this.f9774b = 2;
                    try {
                        uVar.d.a(uVar.f9783b, this);
                    } catch (IllegalArgumentException unused) {
                    }
                    connectionResult = new ConnectionResult(16, null, null);
                }
                return connectionResult;
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (zzaf e3) {
            return e3.zza;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        u uVar = this.f9777g;
        synchronized (uVar.f9782a) {
            try {
                uVar.c.removeMessages(1, this.f9775e);
                this.d = iBinder;
                this.f9776f = componentName;
                Iterator it = this.f9773a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f9774b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        u uVar = this.f9777g;
        synchronized (uVar.f9782a) {
            try {
                uVar.c.removeMessages(1, this.f9775e);
                this.d = null;
                this.f9776f = componentName;
                Iterator it = this.f9773a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f9774b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
