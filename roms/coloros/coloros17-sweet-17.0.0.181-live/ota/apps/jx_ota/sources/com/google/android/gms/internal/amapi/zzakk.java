package com.google.android.gms.internal.amapi;

import com.google.common.annotations.GoogleInternal;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
final class zzakk extends zzakm {
    private int zzf = 0;
    private final String zzb = "com/google/frameworks/client/data/android/binder/IoGrpcInterop$ServerLifecycle";
    private final String zzc = "get";
    private final int zzd = 76;
    private final String zze = "IoGrpcInterop.java";

    public /* synthetic */ zzakk(String str, String str2, int i9, String str3, zzakl zzaklVar) {
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzakk) {
            zzakk zzakkVar = (zzakk) obj;
            if (this.zzc.equals(zzakkVar.zzc)) {
                String str = this.zzb;
                String str2 = zzakkVar.zzb;
                if (str != str2) {
                    if (str.length() == str2.length()) {
                        for (int i9 = 0; i9 < str.length(); i9++) {
                            char cCharAt = str.charAt(i9);
                            char cCharAt2 = str2.charAt(i9);
                            if (cCharAt == cCharAt2 || ((cCharAt & (-2)) == 46 && (cCharAt ^ cCharAt2) == 1)) {
                            }
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i9 = this.zzf;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = ((this.zzc.hashCode() + 4867) * 31) + 76;
        this.zzf = iHashCode;
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.amapi.zzakm
    public final int zza() {
        return 76;
    }

    @Override // com.google.android.gms.internal.amapi.zzakm
    public final String zzb() {
        return this.zzb.replace('/', '.');
    }

    @Override // com.google.android.gms.internal.amapi.zzakm
    public final String zzc() {
        String str = this.zze;
        return str.substring(str.lastIndexOf(File.separatorChar) + 1);
    }

    @Override // com.google.android.gms.internal.amapi.zzakm
    public final String zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.amapi.zzakm
    @GoogleInternal
    public final String zze() {
        return this.zze;
    }
}
