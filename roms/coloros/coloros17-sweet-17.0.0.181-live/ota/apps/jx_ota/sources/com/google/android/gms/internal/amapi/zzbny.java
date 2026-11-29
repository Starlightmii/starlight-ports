package com.google.android.gms.internal.amapi;

import java.net.SocketAddress;
import java.net.URI;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
final class zzbny extends zzbar {
    final SocketAddress zza;
    final String zzb;
    final Collection zzc;

    public zzbny(SocketAddress socketAddress, String str) {
        this.zza = socketAddress;
        this.zzb = str;
        this.zzc = Collections.singleton(socketAddress.getClass());
    }

    @Override // com.google.android.gms.internal.amapi.zzbak
    public final zzbaq zzb(URI uri, zzbai zzbaiVar) {
        return new zzbnx(this);
    }

    @Override // com.google.android.gms.internal.amapi.zzbak
    public final String zzc() {
        return "directaddress";
    }

    @Override // com.google.android.gms.internal.amapi.zzbar
    public final int zzd() {
        return 5;
    }

    @Override // com.google.android.gms.internal.amapi.zzbar
    public final Collection zze() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.amapi.zzbar
    public final boolean zzf() {
        return true;
    }
}
