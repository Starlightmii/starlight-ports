package com.google.android.gms.internal.amapi;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
abstract class zzats {
    private static volatile int zza = 100;

    public abstract Object zza(Object obj);

    public abstract Object zzb();

    public abstract Object zzc(Object obj);

    public abstract void zzd(Object obj, int i9, int i10);

    public abstract void zze(Object obj, int i9, long j2);

    public abstract void zzf(Object obj, int i9, Object obj2);

    public abstract void zzg(Object obj, int i9, zzaqj zzaqjVar);

    public abstract void zzh(Object obj, int i9, long j2);

    public abstract void zzi(Object obj);

    public abstract void zzj(Object obj, Object obj2);

    public final boolean zzk(Object obj, zzatd zzatdVar, int i9) throws IOException {
        int iZzd = zzatdVar.zzd();
        int i10 = iZzd >>> 3;
        int i11 = iZzd & 7;
        if (i11 == 0) {
            zzh(obj, i10, zzatdVar.zzl());
            return true;
        }
        if (i11 == 1) {
            zze(obj, i10, zzatdVar.zzk());
            return true;
        }
        if (i11 == 2) {
            zzg(obj, i10, zzatdVar.zzp());
            return true;
        }
        if (i11 != 3) {
            if (i11 == 4) {
                if (i9 != 0) {
                    return false;
                }
                throw new zzasa("Protocol message end-group tag did not match expected tag.");
            }
            if (i11 != 5) {
                throw new zzarz("Protocol message tag had invalid wire type.");
            }
            zzd(obj, i10, zzatdVar.zzf());
            return true;
        }
        Object objZzb = zzb();
        int i12 = i10 << 3;
        int i13 = i9 + 1;
        if (i13 >= zza) {
            throw new zzasa("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (zzatdVar.zzc() != Integer.MAX_VALUE && zzk(objZzb, zzatdVar, i13)) {
        }
        if ((i12 | 4) != zzatdVar.zzd()) {
            throw new zzasa("Protocol message end-group tag did not match expected tag.");
        }
        zzf(obj, i10, zzc(objZzb));
        return true;
    }
}
