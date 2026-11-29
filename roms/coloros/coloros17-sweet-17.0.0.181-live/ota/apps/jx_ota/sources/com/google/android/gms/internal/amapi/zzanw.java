package com.google.android.gms.internal.amapi;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzanw {
    private final int zza;
    private final zzall zzb;

    public zzanw(zzall zzallVar, int i9) {
        if (zzallVar == null) {
            throw new IllegalArgumentException("format options cannot be null");
        }
        if (i9 < 0) {
            throw new IllegalArgumentException(e.f(i9, "invalid index: "));
        }
        this.zza = i9;
        this.zzb = zzallVar;
    }

    public abstract void zzb(zzanx zzanxVar, Object obj);

    public final int zzc() {
        return this.zza;
    }

    public final zzall zzd() {
        return this.zzb;
    }

    public final void zze(zzanx zzanxVar, Object[] objArr) {
        if (this.zza > 0) {
            zzanxVar.zzf();
            return;
        }
        Object obj = objArr[0];
        if (obj != null) {
            zzb(zzanxVar, obj);
        } else {
            zzanxVar.zzg();
        }
    }
}
