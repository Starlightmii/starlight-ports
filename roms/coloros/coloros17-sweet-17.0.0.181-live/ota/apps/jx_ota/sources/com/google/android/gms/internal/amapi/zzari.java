package com.google.android.gms.internal.amapi;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class zzari extends zzapu {
    private final zzarm zza;

    public zzari(zzarm zzarmVar) {
        this.zza = zzarmVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzasy
    public final /* synthetic */ Object zzb(zzaqo zzaqoVar, zzaqy zzaqyVar) throws zzasa {
        int i9 = zzarm.zzd;
        zzarm zzarmVarZzav = this.zza.zzav();
        try {
            zzate zzateVarZzb = zzata.zza().zzb(zzarmVarZzav.getClass());
            zzateVarZzb.zzh(zzarmVarZzav, zzaqp.zzq(zzaqoVar), zzaqyVar);
            zzateVarZzb.zzf(zzarmVarZzav);
            return zzarmVarZzav;
        } catch (zzasa e3) {
            if (e3.zzb()) {
                throw new zzasa(e3);
            }
            throw e3;
        } catch (zzatr e10) {
            throw e10.zza();
        } catch (IOException e11) {
            if (e11.getCause() instanceof zzasa) {
                throw ((zzasa) e11.getCause());
            }
            throw new zzasa(e11);
        } catch (RuntimeException e12) {
            if (e12.getCause() instanceof zzasa) {
                throw ((zzasa) e12.getCause());
            }
            throw e12;
        }
    }
}
