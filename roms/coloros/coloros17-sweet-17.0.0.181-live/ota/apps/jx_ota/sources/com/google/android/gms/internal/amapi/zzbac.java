package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zzbac {
    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    public static void zza(zzbad zzbadVar, zzazh zzazhVar, long j2, List list, List list2) {
        boolean z10;
        boolean z11;
        if (list != null) {
            if (list.size() == zzazhVar.zzc.size()) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        y.e("Incorrect number of required labels provided. Expected: %s", zzazhVar.zzc.size(), z10);
        if (list2 != null) {
            z11 = list2.size() == zzazhVar.zzd.size();
        }
        y.e("Incorrect number of optional labels provided. Expected: %s", zzazhVar.zzd.size(), z11);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    public static void zzb(zzbad zzbadVar, zzazi zzaziVar, long j2, List list, List list2) {
        boolean z10;
        boolean z11;
        if (list != null) {
            if (list.size() == zzaziVar.zzc.size()) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        y.e("Incorrect number of required labels provided. Expected: %s", zzaziVar.zzc.size(), z10);
        if (list2 != null) {
            z11 = list2.size() == zzaziVar.zzd.size();
        }
        y.e("Incorrect number of optional labels provided. Expected: %s", zzaziVar.zzd.size(), z11);
    }
}
