package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzalp {
    public static /* synthetic */ boolean zza(int i9, zzakm zzakmVar, StringBuilder sb2) {
        if (i9 - 1 != 0 || zzakmVar == zzakm.zza) {
            return false;
        }
        sb2.append(zzakmVar.zzb());
        sb2.append('.');
        sb2.append(zzakmVar.zzd());
        sb2.append(':');
        sb2.append(zzakmVar.zza());
        return true;
    }
}
