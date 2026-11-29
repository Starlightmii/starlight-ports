package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzvf extends zzarm implements zzass {
    private static final zzvf zzb;
    private static volatile zzasy zze;
    private int zzf;
    private String zzg = "";

    static {
        zzvf zzvfVar = new zzvf();
        zzb = zzvfVar;
        zzarm.zzaH(zzvf.class, zzvfVar);
    }

    private zzvf() {
    }

    public static zzve zzb() {
        return (zzve) zzb.zzas();
    }

    public static /* synthetic */ void zzg(zzvf zzvfVar, String str) {
        str.getClass();
        zzvfVar.zzg = str;
    }

    public final int zza() {
        return this.zzf;
    }

    public final String zzd() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002Ȉ", new Object[]{"zzf", "zzg"});
        }
        if (i10 == 3) {
            return new zzvf();
        }
        zzvg zzvgVar = null;
        if (i10 == 4) {
            return new zzve(zzvgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzvf.class) {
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
}
