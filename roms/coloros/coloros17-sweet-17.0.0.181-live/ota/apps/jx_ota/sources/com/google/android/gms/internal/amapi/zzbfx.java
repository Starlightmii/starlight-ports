package com.google.android.gms.internal.amapi;

import androidx.view.e;
import java.io.InputStream;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class zzbfx implements zzbsn {
    private final zzbfe zza;
    private final zzbge zzb;
    private final zzavg zzc;

    public zzbfx(zzbfe zzbfeVar, zzbge zzbgeVar, zzavg zzavgVar) {
        this.zza = zzbfeVar;
        this.zzb = zzbgeVar;
        this.zzc = zzavgVar;
    }

    public final String toString() {
        return e.m("MultiMessageServerStream[", this.zza.toString(), "/", this.zzb.toString(), "]");
    }

    @Override // com.google.android.gms.internal.amapi.zzbsn
    public final zzavg zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.amapi.zzbsn
    public final zzbtb zzb() {
        return this.zzb.zzf();
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.amapi.zzbsn
    @Nullable
    public final String zzd() {
        return (String) this.zzc.zzc(zzber.zzb);
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zze() {
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zzf(int i9) {
        zzbfe zzbfeVar = this.zza;
        synchronized (zzbfeVar) {
            zzbfeVar.zzo(i9);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zzg(zzawe zzaweVar) {
    }

    @Override // com.google.android.gms.internal.amapi.zzbsn
    public final void zzh(zzbcf zzbcfVar) {
        zzbfe zzbfeVar = this.zza;
        synchronized (zzbfeVar) {
            zzbfeVar.zzi(zzbcfVar);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbsn
    public final void zzi(zzbcf zzbcfVar, zzazu zzazuVar) {
        try {
            zzbge zzbgeVar = this.zzb;
            synchronized (zzbgeVar) {
                zzbgeVar.zzc(zzbcfVar, zzazuVar);
            }
            zzbfe zzbfeVar = this.zza;
            synchronized (zzbfeVar) {
                zzbfeVar.zzf(zzbcfVar);
            }
        } catch (zzbcg e3) {
            zzbfe zzbfeVar2 = this.zza;
            synchronized (zzbfeVar2) {
                zzbfeVar2.zzh(e3.zzb());
            }
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbsn
    public final void zzj(zzbso zzbsoVar) {
        zzbfe zzbfeVar = this.zza;
        synchronized (zzbfeVar) {
            zzbfeVar.zzl(this.zzb, zzbsoVar);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbsn
    public final void zzk(zzazu zzazuVar, boolean z10) {
        try {
            zzbge zzbgeVar = this.zzb;
            synchronized (zzbgeVar) {
                zzbgeVar.zzd(zzazuVar);
            }
        } catch (zzbcg e3) {
            zzbfe zzbfeVar = this.zza;
            synchronized (zzbfeVar) {
                zzbfeVar.zzh(e3.zzb());
            }
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zzm(InputStream inputStream) {
        try {
            zzbge zzbgeVar = this.zzb;
            synchronized (zzbgeVar) {
                zzbgeVar.zzg(inputStream);
                zzbgeVar.zzj();
            }
        } catch (zzbcg e3) {
            zzbfe zzbfeVar = this.zza;
            synchronized (zzbfeVar) {
                zzbfeVar.zzh(e3.zzb());
            }
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final boolean zzn() {
        return this.zzb.zzl();
    }
}
