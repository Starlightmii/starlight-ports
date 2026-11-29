package com.google.android.gms.internal.amapi;

import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzbpi extends zzazd {
    static final boolean zza;
    public static final /* synthetic */ int zzb = 0;

    static {
        Charset charset = zzblf.zza;
        zza = zzayb.zza("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST", false);
    }

    @Override // com.google.android.gms.internal.amapi.zzayp
    public final zzazb zza(zzayr zzayrVar) {
        return zza ? new zzbpb(zzayrVar) : new zzbph(zzayrVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzazd
    public final int zzb() {
        return 5;
    }

    @Override // com.google.android.gms.internal.amapi.zzazd
    public final zzbaj zzc(Map map) {
        try {
            Boolean boolZza = zzbmj.zza(map, "shuffleAddressList");
            return zzbaj.zza(zza ? new zzbov(boolZza, null) : new zzbpd(boolZza, null));
        } catch (RuntimeException e3) {
            return zzbaj.zzb(zzbcf.zzj.zzg(e3).zzh("Failed parsing configuration for pick_first"));
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzazd
    public final String zzd() {
        return "pick_first";
    }

    @Override // com.google.android.gms.internal.amapi.zzazd
    public final boolean zze() {
        return true;
    }
}
