package com.google.android.gms.internal.amapi;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
final class zzbha {
    private zzbha() {
    }

    public static int zza(Parcel parcel, zzbcf zzbcfVar) {
        int iZza = zzbcfVar.zzb().zza() << 16;
        String strZzj = zzbcfVar.zzj();
        if (strZzj != null && strZzj.length() > 1000) {
            strZzj = strZzj.substring(0, 1000);
        }
        if (strZzj == null) {
            return iZza;
        }
        int i9 = iZza | 32;
        parcel.writeString(strZzj);
        return i9;
    }

    public static zzbcf zzb(int i9, Parcel parcel) {
        int i10 = i9 >> 16;
        int i11 = i9 & 32;
        zzbcf zzbcfVarZze = zzbcf.zze(i10 & 255);
        return i11 != 0 ? zzbcfVarZze.zzh(parcel.readString()) : zzbcfVarZze;
    }

    public static void zzc(Parcel parcel, int i9) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(0);
        parcel.writeInt(i9);
        parcel.setDataPosition(iDataPosition);
    }

    public static boolean zzd(int i9, int i10) {
        return (i9 & i10) != 0;
    }
}
