package com.google.android.gms.internal.amapi;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class zzbiy extends zzavq {
    private final zzavq zza;
    private volatile boolean zzb;
    private List zzc = new ArrayList();

    public zzbiy(zzavq zzavqVar) {
        this.zza = zzavqVar;
    }

    private final void zzg(Runnable runnable) {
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

    @Override // com.google.android.gms.internal.amapi.zzavq
    public final void zza(zzbcf zzbcfVar, zzazu zzazuVar) {
        zzg(new zzbiw(this, zzbcfVar, zzazuVar));
    }

    @Override // com.google.android.gms.internal.amapi.zzavq
    public final void zzb(zzazu zzazuVar) {
        if (this.zzb) {
            this.zza.zzb(zzazuVar);
        } else {
            zzg(new zzbiu(this, zzazuVar));
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzavq
    public final void zzc(Object obj) {
        if (this.zzb) {
            this.zza.zzc(obj);
        } else {
            zzg(new zzbiv(this, obj));
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzavq
    public final void zzd() {
        if (this.zzb) {
            this.zza.zzd();
        } else {
            zzg(new zzbix(this));
        }
    }

    public final void zzf() {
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
}
