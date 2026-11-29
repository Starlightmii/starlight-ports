package i4;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f9779g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static u f9780h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static HandlerThread f9781i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f9782a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f9783b;
    public volatile com.google.android.gms.internal.common.f c;
    public final q4.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f9784e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f9785f;

    public u(Context context, Looper looper) {
        t tVar = new t(this);
        this.f9783b = context.getApplicationContext();
        com.google.android.gms.internal.common.f fVar = new com.google.android.gms.internal.common.f(looper, tVar, 0);
        Looper.getMainLooper();
        this.c = fVar;
        if (q4.a.f12641b == null) {
            synchronized (q4.a.f12640a) {
                try {
                    if (q4.a.f12641b == null) {
                        q4.a aVar = new q4.a();
                        new ConcurrentHashMap();
                        q4.a.f12641b = aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        q4.a aVar2 = q4.a.f12641b;
        l.d(aVar2);
        this.d = aVar2;
        this.f9784e = 5000L;
        this.f9785f = 300000L;
    }

    public final ConnectionResult a(r rVar, com.google.android.gms.common.internal.d dVar, String str) {
        ConnectionResult connectionResultA;
        HashMap map = this.f9782a;
        synchronized (map) {
            try {
                s sVar = (s) map.get(rVar);
                if (sVar == null) {
                    sVar = new s(this, rVar);
                    sVar.f9773a.put(dVar, dVar);
                    connectionResultA = sVar.a(str, null);
                    map.put(rVar, sVar);
                } else {
                    this.c.removeMessages(0, rVar);
                    if (sVar.f9773a.containsKey(dVar)) {
                        String string = rVar.toString();
                        StringBuilder sb2 = new StringBuilder(string.length() + 81);
                        sb2.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb2.append(string);
                        throw new IllegalStateException(sb2.toString());
                    }
                    sVar.f9773a.put(dVar, dVar);
                    int i9 = sVar.f9774b;
                    if (i9 == 1) {
                        dVar.onServiceConnected(sVar.f9776f, sVar.d);
                    } else if (i9 == 2) {
                        connectionResultA = sVar.a(str, null);
                    }
                    connectionResultA = null;
                }
                if (sVar.c) {
                    return ConnectionResult.f5011f;
                }
                if (connectionResultA == null) {
                    connectionResultA = new ConnectionResult(-1, null, null);
                }
                return connectionResultA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(String str, ServiceConnection serviceConnection, boolean z10) {
        r rVar = new r(str, z10);
        l.e(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.f9782a;
        synchronized (map) {
            try {
                s sVar = (s) map.get(rVar);
                if (sVar == null) {
                    String string = rVar.toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 50);
                    sb2.append("Nonexistent connection status for service config: ");
                    sb2.append(string);
                    throw new IllegalStateException(sb2.toString());
                }
                if (!sVar.f9773a.containsKey(serviceConnection)) {
                    String string2 = rVar.toString();
                    StringBuilder sb3 = new StringBuilder(string2.length() + 76);
                    sb3.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb3.append(string2);
                    throw new IllegalStateException(sb3.toString());
                }
                sVar.f9773a.remove(serviceConnection);
                if (sVar.f9773a.isEmpty()) {
                    this.c.sendMessageDelayed(this.c.obtainMessage(0, rVar), this.f9784e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
