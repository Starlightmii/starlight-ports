package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzasi {
    private static final zzasp zza = new zzasg();
    private final zzasp zzb;

    public zzasi() {
        zzarg zzargVarZza = zzarg.zza();
        zzasp zzaspVar = zza;
        int i9 = zzapw.zza;
        this.zzb = new zzash(zzargVarZza, zzaspVar);
    }

    public final zzate zza(Class cls) {
        int i9 = zzatf.zza;
        if (!zzarm.class.isAssignableFrom(cls)) {
            int i10 = zzapw.zza;
        }
        zzaso zzasoVarZzb = this.zzb.zzb(cls);
        if (zzasoVarZzb.zzb()) {
            int i11 = zzapw.zza;
            return zzasv.zzc(zzatf.zzm(), zzarb.zza(), zzasoVarZzb.zza());
        }
        int i12 = zzapw.zza;
        return zzasu.zzm(cls, zzasoVarZzb, zzasx.zza(), zzase.zza(), zzatf.zzm(), zzasoVarZzb.zzc() + (-1) != 1 ? zzarb.zza() : null, zzasn.zza());
    }
}
