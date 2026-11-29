package com.google.android.gms.internal.amapi;

import android.os.Process;
import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
public final class zzbdm {
    public static final /* synthetic */ int zza = 0;
    private static final int zzb = Process.myUid();

    public static zzbdn zzb(zzbdn... zzbdnVarArr) {
        y.l(zzbdnVarArr, "securityPolicies");
        return new zzbdl(zzbdnVarArr);
    }

    public static zzbdn zzc() {
        return new zzbdk();
    }

    public static zzbdq zzd() {
        return new zzbdq();
    }
}
