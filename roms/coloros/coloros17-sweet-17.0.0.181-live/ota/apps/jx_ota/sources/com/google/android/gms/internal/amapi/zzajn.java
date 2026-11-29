package com.google.android.gms.internal.amapi;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
final class zzajn {
    private final long zza;
    private final String zzb;
    private final zzbxa zzc;
    private final zzcdw zzd;

    public zzajn(long j2, String versionName, zzbxa versionInfoStatus, zzcdw enabledState) {
        j.g(versionName, "versionName");
        j.g(versionInfoStatus, "versionInfoStatus");
        j.g(enabledState, "enabledState");
        this.zza = j2;
        this.zzb = versionName;
        this.zzc = versionInfoStatus;
        this.zzd = enabledState;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzajn)) {
            return false;
        }
        zzajn zzajnVar = (zzajn) obj;
        return this.zza == zzajnVar.zza && j.b(this.zzb, zzajnVar.zzb) && this.zzc == zzajnVar.zzc && this.zzd == zzajnVar.zzd;
    }

    public final int hashCode() {
        long j2 = this.zza;
        int iHashCode = this.zzb.hashCode() + (((int) (j2 ^ (j2 >>> 32))) * 31);
        int iHashCode2 = this.zzc.hashCode();
        return this.zzd.hashCode() + ((iHashCode2 + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "AppInfo(versionCode=" + this.zza + ", versionName=" + this.zzb + ", versionInfoStatus=" + this.zzc + ", enabledState=" + this.zzd + ")";
    }

    public final long zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final zzbxa zzc() {
        return this.zzc;
    }

    public final zzcdw zzd() {
        return this.zzd;
    }
}
