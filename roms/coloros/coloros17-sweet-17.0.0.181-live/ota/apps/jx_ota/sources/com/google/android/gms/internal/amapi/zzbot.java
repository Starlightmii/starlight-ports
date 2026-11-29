package com.google.android.gms.internal.amapi;

import java.net.SocketAddress;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
final class zzbot {
    private final zzavg zza;
    private final SocketAddress zzb;

    public zzbot(zzavg zzavgVar, SocketAddress socketAddress) {
        this.zza = zzavgVar;
        this.zzb = socketAddress;
    }

    public static /* bridge */ /* synthetic */ zzaxd zzb(zzbot zzbotVar) {
        SocketAddress socketAddress = zzbotVar.zzb;
        return new zzaxd(Collections.singletonList(socketAddress), zzbotVar.zza);
    }
}
