package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.IdentityHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes.dex */
@ThreadSafe
public final class zzbsy {
    private static final zzbsy zza = new zzbsy(new zzbsu());
    private final IdentityHashMap zzb = new IdentityHashMap();
    private ScheduledExecutorService zzc;

    public zzbsy(zzbsu zzbsuVar) {
    }

    public static Object zza(zzbsx zzbsxVar) {
        return zza.zzb(zzbsxVar);
    }

    public static Object zzc(zzbsx zzbsxVar, Object obj) {
        zza.zzd(zzbsxVar, obj);
        return null;
    }

    public final synchronized Object zzb(zzbsx zzbsxVar) {
        zzbsw zzbswVar;
        try {
            IdentityHashMap identityHashMap = this.zzb;
            zzbswVar = (zzbsw) identityHashMap.get(zzbsxVar);
            if (zzbswVar == null) {
                zzbswVar = new zzbsw(zzbsxVar.zza());
                identityHashMap.put(zzbsxVar, zzbswVar);
            }
            ScheduledFuture scheduledFuture = zzbswVar.zzc;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                zzbswVar.zzc = null;
            }
            zzbswVar.zzb++;
        } catch (Throwable th) {
            throw th;
        }
        return zzbswVar.zza;
    }

    public final synchronized Object zzd(zzbsx zzbsxVar, Object obj) {
        try {
            zzbsw zzbswVar = (zzbsw) this.zzb.get(zzbsxVar);
            if (zzbswVar == null) {
                throw new IllegalArgumentException("No cached instance found for ".concat(String.valueOf(zzbsxVar)));
            }
            y.f("Releasing the wrong instance", obj == zzbswVar.zza);
            y.p("Refcount has already reached zero", zzbswVar.zzb > 0);
            int i9 = zzbswVar.zzb - 1;
            zzbswVar.zzb = i9;
            if (i9 == 0) {
                y.p("Destroy task already scheduled", zzbswVar.zzc == null);
                if (this.zzc == null) {
                    this.zzc = Executors.newSingleThreadScheduledExecutor(zzblf.zzc("grpc-shared-destroyer-%d", true));
                }
                zzbswVar.zzc = this.zzc.schedule(new zzbmk(new zzbsv(this, zzbswVar, zzbsxVar, obj)), 1L, TimeUnit.SECONDS);
            }
        } catch (Throwable th) {
            throw th;
        }
        return null;
    }
}
