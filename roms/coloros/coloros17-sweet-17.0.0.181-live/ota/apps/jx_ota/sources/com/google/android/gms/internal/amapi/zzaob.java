package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzaob {
    private final zzams zza;
    private int zzb = 0;
    private int zzc = -1;

    public zzaob(zzams zzamsVar) {
        zzaog.zza(zzamsVar, "context");
        this.zza = zzamsVar;
    }

    public abstract Object zza();

    public abstract void zzc(int i9, int i10, zzanw zzanwVar);

    public final int zzh() {
        return this.zzc + 1;
    }

    public final zzaoc zzi() {
        return this.zza.zza();
    }

    public final Object zzj() {
        zzams zzamsVar = this.zza;
        zzamsVar.zza().zzc(this);
        int i9 = this.zzb;
        if (((i9 + 1) & i9) != 0 || (this.zzc > 31 && i9 != -1)) {
            throw zzaod.zzb(String.format("unreferenced arguments [first missing index=%d]", Integer.valueOf(Integer.numberOfTrailingZeros(~i9))), zzamsVar.zzb());
        }
        return zza();
    }

    public final String zzk() {
        return this.zza.zzb();
    }

    public final void zzl(int i9, int i10, zzanw zzanwVar) {
        if (zzanwVar.zzc() < 32) {
            this.zzb |= 1 << zzanwVar.zzc();
        }
        this.zzc = Math.max(this.zzc, zzanwVar.zzc());
        zzc(i9, i10, zzanwVar);
    }
}
