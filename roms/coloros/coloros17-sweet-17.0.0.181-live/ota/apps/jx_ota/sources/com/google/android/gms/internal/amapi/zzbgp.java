package com.google.android.gms.internal.amapi;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
final class zzbgp extends zzbbi {
    private final ConcurrentLinkedQueue zza = new ConcurrentLinkedQueue();
    private final AtomicReference zzb = new AtomicReference(null);

    private final void zzg() {
        zzbbi zzbbiVar = (zzbbi) this.zzb.get();
        if (zzbbiVar == null) {
            return;
        }
        synchronized (this) {
            while (true) {
                try {
                    zzbgo zzbgoVar = (zzbgo) this.zza.poll();
                    if (zzbgoVar != null) {
                        zzbgoVar.zza(zzbbiVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbbi
    public final void zza() {
        this.zza.offer(new zzbgo() { // from class: com.google.android.gms.internal.amapi.zzbgm
            @Override // com.google.android.gms.internal.amapi.zzbgo
            public final void zza(zzbbi zzbbiVar) {
                zzbbiVar.zza();
            }
        });
        zzg();
    }

    @Override // com.google.android.gms.internal.amapi.zzbbi
    public final void zzb() {
        this.zza.offer(new zzbgo() { // from class: com.google.android.gms.internal.amapi.zzbgk
            @Override // com.google.android.gms.internal.amapi.zzbgo
            public final void zza(zzbbi zzbbiVar) {
                zzbbiVar.zzb();
            }
        });
        zzg();
    }

    @Override // com.google.android.gms.internal.amapi.zzbbi
    public final void zzc() {
        this.zza.offer(new zzbgo() { // from class: com.google.android.gms.internal.amapi.zzbgj
            @Override // com.google.android.gms.internal.amapi.zzbgo
            public final void zza(zzbbi zzbbiVar) {
                zzbbiVar.zzc();
            }
        });
        zzg();
    }

    @Override // com.google.android.gms.internal.amapi.zzbbi
    public final void zzd(final Object obj) {
        this.zza.offer(new zzbgo() { // from class: com.google.android.gms.internal.amapi.zzbgn
            @Override // com.google.android.gms.internal.amapi.zzbgo
            public final void zza(zzbbi zzbbiVar) {
                zzbbiVar.zzd(obj);
            }
        });
        zzg();
    }

    @Override // com.google.android.gms.internal.amapi.zzbbi
    public final void zze() {
        this.zza.offer(new zzbgo() { // from class: com.google.android.gms.internal.amapi.zzbgl
            @Override // com.google.android.gms.internal.amapi.zzbgo
            public final void zza(zzbbi zzbbiVar) {
                zzbbiVar.zze();
            }
        });
        zzg();
    }

    public final void zzf(zzbbj zzbbjVar, zzazu zzazuVar, zzbbk zzbbkVar) {
        try {
            this.zzb.set(zzbbkVar.zza(zzbbjVar, zzazuVar));
            zzg();
        } catch (RuntimeException e3) {
            zzbbjVar.zzc(zzbcf.zzi.zzg(e3).zzh("Failed to start server call after authorization check"), new zzazu());
        }
    }
}
