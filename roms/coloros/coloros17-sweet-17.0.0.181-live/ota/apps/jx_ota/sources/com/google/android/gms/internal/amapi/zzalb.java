package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzalb {
    public static final zzalb zzc = new zzakw();
    public static final zzalb zzd = new zzakw();

    public static zzalb zzc(zzalb zzalbVar, zzalb zzalbVar2) {
        zzalb zzalbVar3;
        zzalb zzalbVar4;
        if (zzalbVar == null) {
            return zzalbVar2;
        }
        if (zzalbVar2 == null || zzalbVar == (zzalbVar3 = zzc) || zzalbVar2 == (zzalbVar4 = zzd)) {
            return zzalbVar;
        }
        return (zzalbVar2 == zzalbVar3 || zzalbVar == zzalbVar4) ? zzalbVar2 : new zzakx(zzalbVar, zzalbVar2);
    }

    public abstract void zzb();
}
