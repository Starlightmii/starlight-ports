package com.google.android.gms.internal.amapi;

import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
final class zzane extends zzamt {
    private final String zza;
    private final Level zzb;
    private final Set zzc;
    private final zzamc zzd;
    private final int zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzane(String str, String str2, boolean z10, int i9, boolean z11, boolean z12) {
        super(str2);
        Level level = Level.ALL;
        Set set = zzang.zza;
        zzamc zzamcVar = zzang.zzb;
        this.zza = "";
        this.zze = 2;
        this.zzb = level;
        this.zzc = set;
        this.zzd = zzamcVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzalq
    public final void zzc(zzalo zzaloVar) {
        String strZzb = (String) zzaloVar.zzi().zzc(zzalh.zza);
        if (strZzb == null) {
            strZzb = zza();
        }
        if (strZzb == null) {
            strZzb = zzaloVar.zzf().zzb();
            int iIndexOf = strZzb.indexOf(36, strZzb.lastIndexOf(46));
            if (iIndexOf >= 0) {
                strZzb = strZzb.substring(0, iIndexOf);
            }
        }
        String str = this.zza;
        zzang.zzi(zzaloVar, zzamy.zza(str, strZzb, true), 2, this.zzb, this.zzc, this.zzd);
    }

    @Override // com.google.android.gms.internal.amapi.zzalq
    public final boolean zzd(Level level) {
        return true;
    }
}
