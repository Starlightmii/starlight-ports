package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class zzbvr {
    final Collection zza;
    final int zzb;

    public zzbvr(zzaxd zzaxdVar) {
        y.l(zzaxdVar, "eag");
        if (zzaxdVar.zzb().size() < 10) {
            this.zza = zzaxdVar.zzb();
        } else {
            this.zza = new HashSet(zzaxdVar.zzb());
        }
        Iterator it = zzaxdVar.zzb().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((SocketAddress) it.next()).hashCode();
        }
        this.zzb = iHashCode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbvr)) {
            return false;
        }
        zzbvr zzbvrVar = (zzbvr) obj;
        if (zzbvrVar.zzb == this.zzb) {
            Collection collection = zzbvrVar.zza;
            int size = collection.size();
            Collection<?> collection2 = this.zza;
            if (size == collection2.size()) {
                return collection.containsAll(collection2);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.zzb;
    }

    public final String toString() {
        return this.zza.toString();
    }
}
