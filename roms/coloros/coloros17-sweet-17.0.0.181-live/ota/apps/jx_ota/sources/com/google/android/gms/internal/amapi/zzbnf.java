package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import dc.a;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
final class zzbnf extends zzbal {
    final zzbnd zza;
    final zzbaq zzb;
    final /* synthetic */ zzbnv zzc;

    public zzbnf(zzbnv zzbnvVar, zzbnd zzbndVar, zzbaq zzbaqVar) {
        Objects.requireNonNull(zzbnvVar);
        this.zzc = zzbnvVar;
        y.l(zzbndVar, "helperImpl");
        this.zza = zzbndVar;
        y.l(zzbaqVar, "resolver");
        this.zzb = zzbaqVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzc(zzbcf zzbcfVar) {
        Logger logger = zzbnv.zza;
        Level level = Level.WARNING;
        zzbnv zzbnvVar = this.zzc;
        logger.logp(level, "io.grpc.internal.ManagedChannelImpl$NameResolverListener", "handleErrorInSyncContext", "[{0}] Failed to resolve name. status={1}", new Object[]{zzbnvVar.zzc(), zzbcfVar});
        zzbnvVar.zzU.zzf();
        if (zzbnvVar.zzah != 3) {
            zzbnvVar.zzS.zzb(3, "Failed to resolve name: {0}", zzbcfVar);
            zzbnvVar.zzah = 3;
        }
        zzbnd zzbndVar = this.zza;
        if (zzbndVar != zzbnvVar.zzE) {
            return;
        }
        zzbndVar.zza.zzb(zzbcfVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzbal
    public final zzbcf zza(zzban zzbanVar) {
        zzboh zzbohVar;
        zzbnv zzbnvVar = this.zzc;
        zzbco zzbcoVar = zzbnvVar.zzd;
        zzbcoVar.zzd();
        if (zzbnvVar.zzC != this.zzb) {
            return zzbcf.zza;
        }
        zzbch zzbchVarZzd = zzbanVar.zzd();
        if (!zzbchVarZzd.zze()) {
            zzc(zzbchVarZzd.zza());
            return zzbchVarZzd.zza();
        }
        List list = (List) zzbchVarZzd.zzd();
        zzbnvVar.zzS.zzb(1, "Resolved address: {0}, config={1}", list, zzbanVar.zza());
        if (zzbnvVar.zzah != 2) {
            zzbnvVar.zzS.zzb(2, "Address resolved: {0}", list);
            zzbnvVar.zzah = 2;
        }
        zzbaj zzbajVarZzb = zzbanVar.zzb();
        zzaxx zzaxxVar = (zzaxx) zzbanVar.zza().zzc(zzaxx.zza);
        zzboh zzbohVar2 = (zzbajVarZzb == null || zzbajVarZzb.zzd() == null) ? null : (zzboh) zzbajVarZzb.zzd();
        zzbcf zzbcfVarZzc = zzbajVarZzb != null ? zzbajVarZzb.zzc() : null;
        if (zzbnvVar.zzY) {
            if (zzbohVar2 != null) {
                if (zzaxxVar != null) {
                    zzbnvVar.zzU.zzg(zzaxxVar);
                    if (zzbohVar2.zza() != null) {
                        zzbnvVar.zzS.zza(1, "Method configs in service config will be discarded due to presence ofconfig-selector");
                    }
                } else {
                    zzbnvVar.zzU.zzg(zzbohVar2.zza());
                }
            } else if (zzbnvVar.zzW != null) {
                zzbohVar2 = zzbnvVar.zzW;
                zzbnvVar.zzU.zzg(zzbohVar2.zza());
                zzbnvVar.zzS.zza(2, "Received no service config, using default service config");
            } else if (zzbcfVarZzc == null) {
                zzbohVar2 = zzbnv.zzf;
                zzbnvVar.zzU.zzg(null);
            } else {
                if (!zzbnvVar.zzX) {
                    zzbnvVar.zzS.zza(2, "Fallback to error due to invalid first service config without default config");
                    zzbcf zzbcfVarZzc2 = zzbajVarZzb.zzc();
                    y.f("the error status must not be OK", !zzbcfVarZzc2.zzm());
                    zzbcoVar.zzc(new zzbne(this, zzbcfVarZzc2));
                    zzbcoVar.zzb();
                    return zzbajVarZzb.zzc();
                }
                zzbohVar2 = zzbnvVar.zzV;
            }
            if (!zzbohVar2.equals(zzbnvVar.zzV)) {
                zzbnvVar.zzS.zzb(2, "Service config changed{0}", zzbohVar2 == zzbnv.zzf ? " to empty" : "");
                zzbnvVar.zzV = zzbohVar2;
                zzbnvVar.zzae.zza = zzbohVar2.zzc();
            }
            try {
                zzbnvVar.zzX = true;
            } catch (RuntimeException e3) {
                zzbnv.zza.logp(Level.WARNING, "io.grpc.internal.ManagedChannelImpl$NameResolverListener", "onResult2", a.u("[", String.valueOf(this.zzc.zzc()), "] Unexpected exception from parsing service config"), (Throwable) e3);
            }
            zzbohVar = zzbohVar2;
        } else {
            if (zzbohVar2 != null) {
                zzbnvVar.zzS.zza(2, "Service config from name resolver discarded by channel settings");
            }
            zzbohVar = zzbnvVar.zzW == null ? zzbnv.zzf : zzbnvVar.zzW;
            if (zzaxxVar != null) {
                zzbnvVar.zzS.zza(2, "Config selector from name resolver discarded by channel settings");
            }
            zzbnvVar.zzU.zzg(zzbohVar.zza());
        }
        zzavg zzavgVarZza = zzbanVar.zza();
        zzbnd zzbndVar = this.zza;
        if (zzbndVar != this.zzc.zzE) {
            return zzbcf.zza;
        }
        zzavd zzavdVarZzb = zzavgVarZza.zzb();
        zzavdVarZzb.zza(zzaxx.zza);
        Map mapZze = zzbohVar.zze();
        if (mapZze != null) {
            zzavdVarZzb.zzb(zzazb.zza, mapZze);
            zzavdVarZzb.zzc();
        }
        zzavg zzavgVarZzc = zzavdVarZzb.zzc();
        zzayv zzayvVarZzb = zzayw.zzb();
        zzayvVarZzb.zza((List) zzbchVarZzd.zzd());
        zzayvVarZzb.zzb(zzavgVarZzc);
        zzayvVarZzb.zzc(zzbohVar.zzd());
        return zzbndVar.zza.zza(zzayvVarZzb.zzd());
    }
}
