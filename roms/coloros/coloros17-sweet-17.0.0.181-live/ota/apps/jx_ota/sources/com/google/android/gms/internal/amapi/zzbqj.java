package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbqj extends zzavz {
    long zzb;
    final /* synthetic */ zzbrb zzc;
    private final zzbqz zzd;

    public zzbqj(zzbrb zzbrbVar, zzbqz zzbqzVar) {
        Objects.requireNonNull(zzbrbVar);
        this.zzc = zzbrbVar;
        this.zzd = zzbqzVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbcj
    public final void zza(long j2) {
        zzbrb zzbrbVar = this.zzc;
        if (zzbrbVar.zzt.zzf != null) {
            return;
        }
        synchronized (zzbrbVar.zzn) {
            try {
                if (zzbrbVar.zzt.zzf == null) {
                    zzbqz zzbqzVar = this.zzd;
                    if (!zzbqzVar.zzb) {
                        long j3 = this.zzb + j2;
                        this.zzb = j3;
                        if (j3 <= zzbrbVar.zzy) {
                            return;
                        }
                        if (j3 > zzbrbVar.zzp) {
                            zzbqzVar.zzc = true;
                        } else {
                            long jZza = zzbrbVar.zzo.zza(j3 - zzbrbVar.zzy);
                            zzbrbVar.zzy = this.zzb;
                            if (jZza > zzbrbVar.zzq) {
                                zzbqzVar.zzc = true;
                            }
                        }
                        Runnable runnableZzaf = zzbqzVar.zzc ? zzbrbVar.zzaf(zzbqzVar) : null;
                        if (runnableZzaf != null) {
                            runnableZzaf.run();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
