package com.google.android.gms.internal.amapi;

import androidx.view.e;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class zzask {
    private final zzasj zza;

    private zzask(zzauf zzaufVar, Object obj, zzauf zzaufVar2, Object obj2) {
        this.zza = new zzasj(zzaufVar, "", zzaufVar2, obj2);
    }

    public static int zzb(zzasj zzasjVar, Object obj, Object obj2) {
        return zzard.zza(zzasjVar.zza, 1, obj) + zzard.zza(zzasjVar.zzc, 2, obj2);
    }

    public static zzask zzd(zzauf zzaufVar, Object obj, zzauf zzaufVar2, Object obj2) {
        return new zzask(zzaufVar, "", zzaufVar2, obj2);
    }

    public static void zze(zzaqt zzaqtVar, zzasj zzasjVar, Object obj, Object obj2) throws IOException {
        zzard.zzi(zzaqtVar, zzasjVar.zza, 1, obj);
        zzard.zzi(zzaqtVar, zzasjVar.zzc, 2, obj2);
    }

    public final int zza(int i9, Object obj, Object obj2) {
        zzasj zzasjVar = this.zza;
        int iZzy = zzaqt.zzy(i9 << 3);
        int iZzb = zzb(zzasjVar, obj, obj2);
        return e.c(iZzb, iZzb, iZzy);
    }

    public final zzasj zzc() {
        return this.zza;
    }
}
