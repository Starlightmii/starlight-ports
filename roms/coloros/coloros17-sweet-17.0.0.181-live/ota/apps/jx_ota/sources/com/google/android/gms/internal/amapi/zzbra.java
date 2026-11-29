package com.google.android.gms.internal.amapi;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
final class zzbra {
    final int zza;
    final int zzb;
    final int zzc;
    final AtomicInteger zzd;

    public zzbra(float f3, float f10) {
        AtomicInteger atomicInteger = new AtomicInteger();
        this.zzd = atomicInteger;
        this.zzc = (int) (f10 * 1000.0f);
        int i9 = (int) (f3 * 1000.0f);
        this.zza = i9;
        this.zzb = i9 / 2;
        atomicInteger.set(i9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbra)) {
            return false;
        }
        zzbra zzbraVar = (zzbra) obj;
        return this.zza == zzbraVar.zza && this.zzc == zzbraVar.zzc;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.zza), Integer.valueOf(this.zzc));
    }

    public final boolean zza() {
        return this.zzd.get() > this.zzb;
    }

    public final boolean zzb() {
        AtomicInteger atomicInteger;
        int i9;
        int i10;
        do {
            atomicInteger = this.zzd;
            i9 = atomicInteger.get();
            if (i9 == 0) {
                return false;
            }
            i10 = i9 - 1000;
        } while (!atomicInteger.compareAndSet(i9, Math.max(i10, 0)));
        return i10 > this.zzb;
    }
}
