package com.google.android.gms.internal.amapi;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzbvx extends zzazd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f5203a = 0;

    @Override // com.google.android.gms.internal.amapi.zzayp
    public final zzazb zza(zzayr zzayrVar) {
        return new zzbvw(zzayrVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzazd
    public final int zzb() {
        return 5;
    }

    @Override // com.google.android.gms.internal.amapi.zzazd
    public final zzbaj zzc(Map map) {
        return zzbaj.zza("no service config");
    }

    @Override // com.google.android.gms.internal.amapi.zzazd
    public final String zzd() {
        return "round_robin";
    }

    @Override // com.google.android.gms.internal.amapi.zzazd
    public final boolean zze() {
        return true;
    }
}
