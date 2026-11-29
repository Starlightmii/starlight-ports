package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes.dex */
@ThreadSafe
public final class zzbtb {
    public static final zzbtb zza = new zzbtb(new zzbcj[0]);
    private final zzbcj[] zzb;
    private final AtomicBoolean zzc = new AtomicBoolean(false);

    public zzbtb(zzbcj[] zzbcjVarArr) {
        this.zzb = zzbcjVarArr;
    }

    public static zzbtb zzb(zzavz[] zzavzVarArr, zzavg zzavgVar, zzazu zzazuVar) {
        zzbtb zzbtbVar = new zzbtb(zzavzVarArr);
        for (zzavz zzavzVar : zzavzVarArr) {
        }
        return zzbtbVar;
    }

    public static zzbtb zzc(List list, String str, zzazu zzazuVar) {
        if (list.isEmpty()) {
            return zza;
        }
        int size = list.size();
        zzbcj[] zzbcjVarArr = new zzbcj[size];
        for (int i9 = 0; i9 < size; i9++) {
            zzbcjVarArr[i9] = ((zzbbr) list.get(i9)).zza();
        }
        return new zzbtb(zzbcjVarArr);
    }

    public final zzawu zza(zzawu zzawuVar) {
        y.l(zzawuVar, "context");
        zzbcj[] zzbcjVarArr = this.zzb;
        if (zzbcjVarArr.length <= 0) {
            return zzawuVar;
        }
        throw null;
    }

    public final void zzd(zzazu zzazuVar) {
        int i9 = 0;
        while (true) {
            zzbcj[] zzbcjVarArr = this.zzb;
            if (i9 >= zzbcjVarArr.length) {
                return;
            }
            i9++;
        }
    }

    public final void zze(zzazu zzazuVar) {
        int i9 = 0;
        while (true) {
            zzbcj[] zzbcjVarArr = this.zzb;
            if (i9 >= zzbcjVarArr.length) {
                return;
            }
            i9++;
        }
    }

    public final void zzf() {
        int i9 = 0;
        while (true) {
            zzbcj[] zzbcjVarArr = this.zzb;
            if (i9 >= zzbcjVarArr.length) {
                return;
            }
            i9++;
        }
    }

    public final void zzg(int i9) {
        int i10 = 0;
        while (true) {
            zzbcj[] zzbcjVarArr = this.zzb;
            if (i10 >= zzbcjVarArr.length) {
                return;
            }
            zzbcj zzbcjVar = zzbcjVarArr[i10];
            i10++;
        }
    }

    public final void zzh(int i9, long j2, long j3) {
        int i10 = 0;
        while (true) {
            zzbcj[] zzbcjVarArr = this.zzb;
            if (i10 >= zzbcjVarArr.length) {
                return;
            }
            zzbcj zzbcjVar = zzbcjVarArr[i10];
            i10++;
        }
    }

    public final void zzi(long j2) {
        int i9 = 0;
        while (true) {
            zzbcj[] zzbcjVarArr = this.zzb;
            if (i9 >= zzbcjVarArr.length) {
                return;
            }
            zzbcj zzbcjVar = zzbcjVarArr[i9];
            i9++;
        }
    }

    public final void zzj(long j2) {
        int i9 = 0;
        while (true) {
            zzbcj[] zzbcjVarArr = this.zzb;
            if (i9 >= zzbcjVarArr.length) {
                return;
            }
            zzbcj zzbcjVar = zzbcjVarArr[i9];
            i9++;
        }
    }

    public final void zzk(int i9) {
        int i10 = 0;
        while (true) {
            zzbcj[] zzbcjVarArr = this.zzb;
            if (i10 >= zzbcjVarArr.length) {
                return;
            }
            zzbcj zzbcjVar = zzbcjVarArr[i10];
            i10++;
        }
    }

    public final void zzl(int i9, long j2, long j3) {
        int i10 = 0;
        while (true) {
            zzbcj[] zzbcjVarArr = this.zzb;
            if (i10 >= zzbcjVarArr.length) {
                return;
            }
            zzbcj zzbcjVar = zzbcjVarArr[i10];
            i10++;
        }
    }

    public final void zzm(long j2) {
        int i9 = 0;
        while (true) {
            zzbcj[] zzbcjVarArr = this.zzb;
            if (i9 >= zzbcjVarArr.length) {
                return;
            }
            zzbcj zzbcjVar = zzbcjVarArr[i9];
            i9++;
        }
    }

    public final void zzn(long j2) {
        int i9 = 0;
        while (true) {
            zzbcj[] zzbcjVarArr = this.zzb;
            if (i9 >= zzbcjVarArr.length) {
                return;
            }
            zzbcjVarArr[i9].zza(j2);
            i9++;
        }
    }

    public final void zzo(zzbbs zzbbsVar) {
        zzbcj[] zzbcjVarArr = this.zzb;
        if (zzbcjVarArr.length <= 0) {
            return;
        }
        throw null;
    }

    public final void zzp(zzbcf zzbcfVar) {
        if (this.zzc.compareAndSet(false, true)) {
            for (zzbcj zzbcjVar : this.zzb) {
            }
        }
    }
}
