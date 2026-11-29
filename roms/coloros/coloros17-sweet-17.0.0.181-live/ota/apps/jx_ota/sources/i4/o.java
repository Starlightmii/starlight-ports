package i4;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.zzj;
import com.google.android.gms.common.internal.zzz;

/* JADX INFO: loaded from: classes.dex */
public final class o extends zzz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.gms.common.internal.b f9766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9767b;

    public o(com.google.android.gms.common.internal.b bVar, int i9) {
        this.f9766a = bVar;
        this.f9767b = i9;
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void onPostInitComplete(int i9, IBinder iBinder, Bundle bundle) {
        l.e(this.f9766a, "onPostInitComplete can be called only once per call to getRemoteService");
        com.google.android.gms.common.internal.b bVar = this.f9766a;
        bVar.getClass();
        p pVar = new p(bVar, i9, iBinder, bundle);
        n nVar = bVar.f5108e;
        nVar.sendMessage(nVar.obtainMessage(1, this.f9767b, -1, pVar));
        this.f9766a = null;
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void zzb(int i9, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void zzc(int i9, IBinder iBinder, zzj zzjVar) {
        com.google.android.gms.common.internal.b bVar = this.f9766a;
        l.e(bVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        l.d(zzjVar);
        bVar.f5124u = zzjVar;
        if (bVar.u()) {
            ConnectionTelemetryConfiguration connectionTelemetryConfiguration = zzjVar.d;
            c cVarA = c.a();
            RootTelemetryConfiguration rootTelemetryConfiguration = connectionTelemetryConfiguration == null ? null : connectionTelemetryConfiguration.f5075a;
            synchronized (cVarA) {
                try {
                    if (rootTelemetryConfiguration == null) {
                        rootTelemetryConfiguration = c.c;
                    } else {
                        RootTelemetryConfiguration rootTelemetryConfiguration2 = cVarA.f9748a;
                        if (rootTelemetryConfiguration2 == null || rootTelemetryConfiguration2.f5100a < rootTelemetryConfiguration.f5100a) {
                        }
                    }
                    cVarA.f9748a = rootTelemetryConfiguration;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        onPostInitComplete(i9, iBinder, zzjVar.f5138a);
    }
}
