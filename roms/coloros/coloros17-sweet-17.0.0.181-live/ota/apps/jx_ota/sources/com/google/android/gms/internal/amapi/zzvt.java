package com.google.android.gms.internal.amapi;

import kotlinx.coroutines.a0;

/* JADX INFO: loaded from: classes.dex */
public final class zzvt {
    final /* synthetic */ zzyt zza;
    final /* synthetic */ zzvy zzb;
    final /* synthetic */ zzaji zzc;

    public zzvt(zzyt zzytVar, zzvy zzvyVar, zzaji zzajiVar) {
        this.zza = zzytVar;
        this.zzb = zzvyVar;
        this.zzc = zzajiVar;
    }

    public final void onAndroidDevicePolicyInstallConsentAccepted() {
        zzyt zzytVar = this.zza;
        if (zzytVar != null) {
            try {
                a0.p(this.zzb.zzs(), null, null, new zzvs(zzytVar, this.zzc, null), 3);
            } catch (Exception e3) {
                zzvy.zzb.zze("Failure to call environmentUpdated", e3);
            }
        }
    }
}
