package com.google.android.gms.internal.amapi;

import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzajx extends zzaki implements zzaks {
    public zzajx(Level level, boolean z10) {
        super(level, false);
    }

    @Override // com.google.android.gms.internal.amapi.zzaki
    public final zzaoc zza() {
        return zzaoa.zzb();
    }

    @Override // com.google.android.gms.internal.amapi.zzaki
    public final boolean zzb(zzakn zzaknVar) {
        zzalu zzaluVarZzi = zzi();
        int iZza = zzaluVarZzi.zza();
        for (int i9 = 0; i9 < iZza; i9++) {
            if (zzaluVarZzi.zzb(i9).zzf() == "eye3tag") {
                if (zzaluVarZzi.zzc(zzakg.zza) != null) {
                    break;
                }
                zzakv zzakvVar = zzakg.zzi;
                if (zzaluVarZzi.zzc(zzakvVar) != null) {
                    break;
                }
                zzm(zzakvVar, zzalg.SMALL);
                break;
            }
        }
        return super.zzb(zzaknVar);
    }
}
