package com.google.android.gms.internal.amapi;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
final class zzbby implements Comparator {
    final /* synthetic */ zzbbz zza;

    public zzbby(zzbbz zzbbzVar) {
        this.zza = zzbbzVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        zzbbz zzbbzVar = this.zza;
        int iZza = zzbbzVar.zza(obj) - zzbbzVar.zza(obj2);
        return iZza != 0 ? iZza : obj.getClass().getName().compareTo(obj2.getClass().getName());
    }
}
