package com.google.android.gms.internal.amapi;

import androidx.view.e;
import com.google.common.base.y;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzaxd {
    public static final zzave zza = zzave.zza("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE");
    public static final zzave zzb = zzave.zza("io.grpc.EquivalentAddressGroup.LOCALITY");
    static final zzave zzc = zzave.zza("io.grpc.EquivalentAddressGroup.ATTR_WEIGHT");
    private final List zzd;
    private final zzavg zze;
    private final int zzf;

    public zzaxd(List list, zzavg zzavgVar) {
        y.f("addrs is empty", !list.isEmpty());
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.zzd = listUnmodifiableList;
        y.l(zzavgVar, "attrs");
        this.zze = zzavgVar;
        this.zzf = listUnmodifiableList.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzaxd)) {
            return false;
        }
        zzaxd zzaxdVar = (zzaxd) obj;
        List list = this.zzd;
        int size = list.size();
        List list2 = zzaxdVar.zzd;
        if (size != list2.size()) {
            return false;
        }
        for (int i9 = 0; i9 < list.size(); i9++) {
            if (!((SocketAddress) list.get(i9)).equals(list2.get(i9))) {
                return false;
            }
        }
        return this.zze.equals(zzaxdVar.zze);
    }

    public final int hashCode() {
        return this.zzf;
    }

    public final String toString() {
        return e.m("[", String.valueOf(this.zzd), "/", String.valueOf(this.zze), "]");
    }

    public final zzavg zza() {
        return this.zze;
    }

    public final List zzb() {
        return this.zzd;
    }
}
