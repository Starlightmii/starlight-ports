package com.google.android.gms.internal.amapi;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class zzbjy implements zzbia {
    private final zzbia zza;
    private volatile boolean zzb;
    private List zzc = new ArrayList();

    public zzbjy(zzbia zzbiaVar) {
        this.zza = zzbiaVar;
    }

    private final void zzc(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.zzb) {
                    runnable.run();
                } else {
                    this.zzc.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzb() {
        List list;
        List arrayList = new ArrayList();
        while (true) {
            synchronized (this) {
                try {
                    if (this.zzc.isEmpty()) {
                        this.zzc = null;
                        this.zzb = true;
                        return;
                    } else {
                        list = this.zzc;
                        this.zzc = arrayList;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            list.clear();
            arrayList = list;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbia
    public final void zzd(zzbcf zzbcfVar, zzbhz zzbhzVar, zzazu zzazuVar) {
        zzc(new zzbjx(this, zzbcfVar, zzbhzVar, zzazuVar));
    }

    @Override // com.google.android.gms.internal.amapi.zzbia
    public final void zze(zzazu zzazuVar) {
        zzc(new zzbjw(this, zzazuVar));
    }

    @Override // com.google.android.gms.internal.amapi.zzbte
    public final void zzf(zzbtd zzbtdVar) {
        if (this.zzb) {
            this.zza.zzf(zzbtdVar);
        } else {
            zzc(new zzbju(this, zzbtdVar));
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbte
    public final void zzg() {
        if (this.zzb) {
            this.zza.zzg();
        } else {
            zzc(new zzbjv(this));
        }
    }
}
