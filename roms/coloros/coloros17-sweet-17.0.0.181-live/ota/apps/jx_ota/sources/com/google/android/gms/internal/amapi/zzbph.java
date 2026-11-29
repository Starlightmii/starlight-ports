package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
final class zzbph extends zzazb {
    private final zzayr zzf;
    private zzayx zzg;
    private zzawi zzh = zzawi.IDLE;

    public zzbph(zzayr zzayrVar) {
        y.l(zzayrVar, "helper");
        this.zzf = zzayrVar;
    }

    public static /* bridge */ /* synthetic */ void zzf(zzbph zzbphVar, zzayx zzayxVar, zzawj zzawjVar) {
        zzayy zzayqVar;
        zzawi zzawiVarZza = zzawjVar.zza();
        if (zzawiVarZza == zzawi.SHUTDOWN) {
            return;
        }
        zzawi zzawiVar = zzawi.TRANSIENT_FAILURE;
        if (zzawiVarZza == zzawiVar || zzawiVarZza == zzawi.IDLE) {
            zzbphVar.zzf.zzd();
        }
        if (zzbphVar.zzh == zzawiVar) {
            if (zzawiVarZza == zzawi.CONNECTING) {
                return;
            }
            if (zzawiVarZza == zzawi.IDLE) {
                zzbphVar.zzc();
                return;
            }
        }
        int iOrdinal = zzawiVarZza.ordinal();
        if (iOrdinal != 0) {
            zzbpg zzbpgVar = null;
            if (iOrdinal == 1) {
                zzayqVar = new zzayq(zzayt.zzd(zzayxVar, null));
            } else if (iOrdinal == 2) {
                zzayqVar = new zzayq(zzayt.zzb(zzawjVar.zzd()));
            } else {
                if (iOrdinal != 3) {
                    throw new IllegalArgumentException("Unsupported state:".concat(String.valueOf(zzawiVarZza)));
                }
                zzayqVar = new zzbpf(zzbphVar, zzbpgVar);
            }
        } else {
            zzayqVar = new zzayq(zzayt.zzc());
        }
        zzbphVar.zzg(zzawiVarZza, zzayqVar);
    }

    private final void zzg(zzawi zzawiVar, zzayy zzayyVar) {
        this.zzh = zzawiVar;
        this.zzf.zze(zzawiVar, zzayyVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzazb
    public final zzbcf zza(zzayw zzaywVar) {
        Boolean bool;
        List listZze = zzaywVar.zze();
        if (listZze.isEmpty()) {
            zzbcf zzbcfVarZzh = zzbcf.zzj.zzh("NameResolver returned no usable address. addrs=" + String.valueOf(zzaywVar.zze()) + ", attrs=" + String.valueOf(zzaywVar.zza()));
            zzb(zzbcfVarZzh);
            return zzbcfVarZzh;
        }
        if ((zzaywVar.zzd() instanceof zzbpd) && (bool = ((zzbpd) zzaywVar.zzd()).zza) != null && bool.booleanValue()) {
            listZze = zzbpb.zzg(listZze, new Random());
        }
        zzayx zzayxVar = this.zzg;
        if (zzayxVar == null) {
            zzayr zzayrVar = this.zzf;
            zzaym zzaymVarZzb = zzayo.zzb();
            zzaymVarZzb.zzb(listZze);
            zzayx zzayxVarZza = zzayrVar.zza(zzaymVarZzb.zzc());
            zzayxVarZza.zzd(new zzbpc(this, zzayxVarZza));
            this.zzg = zzayxVarZza;
            zzg(zzawi.CONNECTING, new zzayq(zzayt.zzc()));
            zzayxVarZza.zzb();
        } else {
            zzayxVar.zze(listZze);
        }
        return zzbcf.zza;
    }

    @Override // com.google.android.gms.internal.amapi.zzazb
    public final void zzb(zzbcf zzbcfVar) {
        zzayx zzayxVar = this.zzg;
        if (zzayxVar != null) {
            zzayxVar.zzc();
            this.zzg = null;
        }
        zzg(zzawi.TRANSIENT_FAILURE, new zzayq(zzayt.zzb(zzbcfVar)));
    }

    @Override // com.google.android.gms.internal.amapi.zzazb
    public final void zzc() {
        zzayx zzayxVar = this.zzg;
        if (zzayxVar != null) {
            zzayxVar.zzb();
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzazb
    public final void zzd() {
        zzayx zzayxVar = this.zzg;
        if (zzayxVar != null) {
            zzayxVar.zzc();
        }
    }
}
