package com.google.android.gms.internal.amapi;

import com.allawn.cryptography.util.cbor.CborTagType;
import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
final class zzbvv extends zzayy {
    private final List zza;
    private final AtomicInteger zzb;
    private final int zzc;

    public zzbvv(List list, AtomicInteger atomicInteger) {
        y.f("empty list", !list.isEmpty());
        this.zza = list;
        y.l(atomicInteger, "index");
        this.zzb = atomicInteger;
        Iterator it = list.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((zzayy) it.next()).hashCode();
        }
        this.zzc = iHashCode;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzbvv)) {
            return false;
        }
        zzbvv zzbvvVar = (zzbvv) obj;
        if (zzbvvVar == this) {
            return true;
        }
        if (this.zzc == zzbvvVar.zzc && this.zzb == zzbvvVar.zzb) {
            List list = this.zza;
            int size = list.size();
            List list2 = zzbvvVar.zza;
            if (size == list2.size() && new HashSet(list).containsAll(list2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.zzc;
    }

    public final String toString() {
        d dVar = new d("zzbvv");
        dVar.b(this.zza, "subchannelPickers");
        return dVar.toString();
    }

    @Override // com.google.android.gms.internal.amapi.zzayy
    public final zzayt zza(zzayu zzayuVar) {
        int andIncrement = this.zzb.getAndIncrement() & CborTagType.MAX_VALUE;
        List list = this.zza;
        return ((zzayy) list.get(andIncrement % list.size())).zza(zzayuVar);
    }
}
