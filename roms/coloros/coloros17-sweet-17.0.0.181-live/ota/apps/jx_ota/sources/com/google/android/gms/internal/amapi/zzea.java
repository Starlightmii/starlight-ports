package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzea extends zzarm implements zzass {
    private static final zzea zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzlp zzg;

    static {
        zzea zzeaVar = new zzea();
        zzb = zzeaVar;
        zzarm.zzaH(zzea.class, zzeaVar);
    }

    private zzea() {
    }

    public static zzdz zza() {
        return (zzdz) zzb.zzas();
    }

    public static zzea zzc() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzea zzeaVar, zzlp zzlpVar) {
        zzlpVar.getClass();
        zzeaVar.zzg = zzlpVar;
        zzeaVar.zzf |= 1;
    }

    public final zzlp zzd() {
        zzlp zzlpVar = this.zzg;
        return zzlpVar == null ? zzlp.zzc() : zzlpVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzf", "zzg"});
        }
        if (i10 == 3) {
            return new zzea();
        }
        zzfs zzfsVar = null;
        if (i10 == 4) {
            return new zzdz(zzfsVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzea.class) {
                try {
                    zzariVar = zze;
                    if (zzariVar == null) {
                        zzariVar = new zzari(zzb);
                        zze = zzariVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzariVar;
    }

    public final boolean zzg() {
        return (this.zzf & 1) != 0;
    }
}
