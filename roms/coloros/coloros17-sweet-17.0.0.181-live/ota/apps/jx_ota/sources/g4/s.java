package g4;

import android.os.SystemClock;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.zzj;

/* JADX INFO: loaded from: classes.dex */
public final class s implements a5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f9129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9130b;
    public final a c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f9131e;

    public s(e eVar, int i9, a aVar, long j2, long j3) {
        this.f9129a = eVar;
        this.f9130b = i9;
        this.c = aVar;
        this.d = j2;
        this.f9131e = j3;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0031 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0032 A[RETURN] */
    public static ConnectionTelemetryConfiguration a(n nVar, com.google.android.gms.common.internal.b bVar, int i9) {
        zzj zzjVar = bVar.f5124u;
        ConnectionTelemetryConfiguration connectionTelemetryConfiguration = zzjVar == null ? null : zzjVar.d;
        if (connectionTelemetryConfiguration != null && connectionTelemetryConfiguration.f5076b) {
            int[] iArr = connectionTelemetryConfiguration.d;
            int i10 = 0;
            if (iArr == null) {
                int[] iArr2 = connectionTelemetryConfiguration.f5078f;
                if (iArr2 != null) {
                    while (i10 < iArr2.length) {
                        if (iArr2[i10] != i9) {
                            i10++;
                        }
                    }
                }
                if (nVar.f9120l < connectionTelemetryConfiguration.f5077e) {
                    return connectionTelemetryConfiguration;
                }
                return null;
            }
            while (i10 < iArr.length) {
                if (iArr[i10] == i9) {
                    if (nVar.f9120l < connectionTelemetryConfiguration.f5077e) {
                        return connectionTelemetryConfiguration;
                    }
                    return null;
                }
                i10++;
            }
        }
        return null;
    }

    @Override // a5.a
    public final void c(a5.b bVar) {
        int i9;
        int i10;
        int i11;
        int i12;
        int iElapsedRealtime;
        long j2;
        long j3;
        e eVar = this.f9129a;
        if (eVar.a()) {
            RootTelemetryConfiguration rootTelemetryConfiguration = i4.c.a().f9748a;
            if (rootTelemetryConfiguration == null || rootTelemetryConfiguration.f5101b) {
                n nVar = (n) eVar.f9100j.get(this.c);
                if (nVar != null) {
                    com.google.android.gms.common.api.c cVar = nVar.f9112b;
                    if (cVar instanceof com.google.android.gms.common.internal.b) {
                        com.google.android.gms.common.internal.b bVar2 = (com.google.android.gms.common.internal.b) cVar;
                        long j4 = this.d;
                        int i13 = 0;
                        boolean z10 = true;
                        boolean z11 = j4 > 0;
                        int i14 = bVar2.f5119p;
                        if (rootTelemetryConfiguration != null) {
                            z11 &= rootTelemetryConfiguration.c;
                            boolean z12 = bVar2.f5124u != null;
                            i9 = rootTelemetryConfiguration.d;
                            i11 = rootTelemetryConfiguration.f5100a;
                            if (!z12 || bVar2.f()) {
                                i10 = rootTelemetryConfiguration.f5102e;
                            } else {
                                ConnectionTelemetryConfiguration connectionTelemetryConfigurationA = a(nVar, bVar2, this.f9130b);
                                if (connectionTelemetryConfigurationA == null) {
                                    return;
                                }
                                z11 = connectionTelemetryConfigurationA.c && j4 > 0;
                                i10 = connectionTelemetryConfigurationA.f5077e;
                            }
                        } else {
                            i9 = 5000;
                            i10 = 100;
                            i11 = 0;
                        }
                        int i15 = i9;
                        a5.i iVar = (a5.i) bVar;
                        synchronized (iVar.f152a) {
                            try {
                                if (!iVar.c || iVar.f154e != null) {
                                    z10 = false;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (z10) {
                            i12 = 0;
                        } else {
                            Exception excA = bVar.a();
                            if (excA instanceof ApiException) {
                                Status status = ((ApiException) excA).getStatus();
                                i13 = status.f5033a;
                                ConnectionResult connectionResult = status.d;
                                if (connectionResult != null) {
                                    i12 = connectionResult.f5013b;
                                }
                            } else {
                                i13 = 101;
                            }
                            i12 = -1;
                        }
                        if (z11) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - this.f9131e);
                            j2 = j4;
                            j3 = jCurrentTimeMillis;
                        } else {
                            iElapsedRealtime = -1;
                            j2 = 0;
                            j3 = 0;
                        }
                        t tVar = new t(new MethodInvocation(this.f9130b, i13, i12, j2, j3, null, null, i14, iElapsedRealtime), i11, i15, i10);
                        com.google.android.gms.internal.common.f fVar = eVar.f9103m;
                        fVar.sendMessage(fVar.obtainMessage(18, tVar));
                    }
                }
            }
        }
    }
}
