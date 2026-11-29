package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzary {
    protected volatile zzasr zza;
    private final zzasr zzb;
    private volatile zzaqj zzc;
    private volatile boolean zzd;

    public zzary(zzasr zzasrVar) {
        if (zzasrVar == null) {
            throw new IllegalArgumentException("message cannot be null");
        }
        this.zza = zzasrVar;
        this.zzb = zzasrVar.zzaN();
        int i9 = zzaqy.zzb;
        int i10 = zzapw.zza;
        this.zzc = null;
        this.zzd = false;
    }

    public final boolean equals(Object obj) {
        return zzc().equals(obj);
    }

    public final int hashCode() {
        return zzc().hashCode();
    }

    public final String toString() {
        return zzc().toString();
    }

    public final int zza() {
        return this.zzc != null ? this.zzc.zzd() : this.zza.zzar();
    }

    public final zzaqj zzb() {
        if (this.zzc != null) {
            return this.zzc;
        }
        synchronized (this) {
            try {
                if (this.zzc != null) {
                    return this.zzc;
                }
                this.zzc = this.zza.zzan();
                return this.zzc;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final zzasr zzc() {
        return this.zza == null ? this.zzb : this.zza;
    }
}
