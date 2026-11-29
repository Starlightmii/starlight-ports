package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Collections;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzaxl {
    private SocketAddress zza;
    private InetSocketAddress zzb;
    private final Map zzc = Collections.emptyMap();

    @Nullable
    private String zzd;

    @Nullable
    private String zze;

    private zzaxl() {
    }

    public final zzaxl zza(@Nullable String str) {
        this.zze = str;
        return this;
    }

    public final zzaxl zzb(SocketAddress socketAddress) {
        y.l(socketAddress, "proxyAddress");
        this.zza = socketAddress;
        return this;
    }

    public final zzaxl zzc(InetSocketAddress inetSocketAddress) {
        y.l(inetSocketAddress, "targetAddress");
        this.zzb = inetSocketAddress;
        return this;
    }

    public final zzaxl zzd(@Nullable String str) {
        this.zzd = str;
        return this;
    }

    public final zzaxn zze() {
        return new zzaxn(this.zza, this.zzb, this.zzc, this.zzd, this.zze, null);
    }

    public /* synthetic */ zzaxl(zzaxm zzaxmVar) {
    }
}
