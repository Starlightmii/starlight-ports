package com.google.android.gms.internal.amapi;

import dc.a;
import java.net.SocketAddress;

/* JADX INFO: loaded from: classes.dex */
public final class zzbfb extends SocketAddress {
    private final int zza;

    public zzbfb(int i9) {
        this.zza = i9;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzbfb) && this.zza == ((zzbfb) obj).zza;
    }

    public final int hashCode() {
        return this.zza;
    }

    public final String toString() {
        return a.h(new StringBuilder("BoundClientAddress["), this.zza, "]");
    }
}
