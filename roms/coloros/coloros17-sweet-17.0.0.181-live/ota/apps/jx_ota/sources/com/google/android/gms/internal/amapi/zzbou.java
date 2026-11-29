package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.net.Inet4Address;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class zzbou {
    private List zza;
    private int zzb = 0;
    private final boolean zzc;

    public zzbou(List list, boolean z10) {
        this.zzc = z10;
        zzf(list);
    }

    private static final List zzj(List list, List list2) {
        if (list.isEmpty()) {
            return list2;
        }
        if (list2.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list2.size() + list.size());
        for (int i9 = 0; i9 < Math.max(list.size(), list2.size()); i9++) {
            if (i9 < list.size()) {
                arrayList.add((zzbot) list.get(i9));
            }
            if (i9 < list2.size()) {
                arrayList.add((zzbot) list2.get(i9));
            }
        }
        return arrayList;
    }

    public final int zza() {
        return this.zza.size();
    }

    public final zzavg zzb() {
        if (zzh()) {
            return ((zzbot) this.zza.get(this.zzb)).zza;
        }
        throw new IllegalStateException("Index is off the end of the address group list");
    }

    public final SocketAddress zzc() {
        if (zzh()) {
            return ((zzbot) this.zza.get(this.zzb)).zzb;
        }
        throw new IllegalStateException("Index is past the end of the address group list");
    }

    public final List zzd() {
        if (zzh()) {
            return Collections.singletonList(zzbot.zzb((zzbot) this.zza.get(this.zzb)));
        }
        throw new IllegalStateException("Index is past the end of the address group list");
    }

    public final void zze() {
        this.zzb = 0;
    }

    public final void zzf(List list) {
        List listZzj;
        y.l(list, "newGroups");
        if (this.zzc) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Boolean bool = null;
            for (int i9 = 0; i9 < list.size(); i9++) {
                zzaxd zzaxdVar = (zzaxd) list.get(i9);
                for (int i10 = 0; i10 < zzaxdVar.zzb().size(); i10++) {
                    SocketAddress socketAddress = (SocketAddress) zzaxdVar.zzb().get(i10);
                    if ((socketAddress instanceof InetSocketAddress) && (((InetSocketAddress) socketAddress).getAddress() instanceof Inet4Address)) {
                        if (bool == null) {
                            bool = Boolean.FALSE;
                        }
                        arrayList.add(new zzbot(zzaxdVar.zza(), socketAddress));
                    } else {
                        if (bool == null) {
                            bool = Boolean.TRUE;
                        }
                        arrayList2.add(new zzbot(zzaxdVar.zza(), socketAddress));
                    }
                }
            }
            listZzj = (bool == null || !bool.booleanValue()) ? zzj(arrayList, arrayList2) : zzj(arrayList2, arrayList);
        } else {
            ArrayList arrayList3 = new ArrayList();
            for (int i11 = 0; i11 < list.size(); i11++) {
                zzaxd zzaxdVar2 = (zzaxd) list.get(i11);
                for (int i12 = 0; i12 < zzaxdVar2.zzb().size(); i12++) {
                    arrayList3.add(new zzbot(zzaxdVar2.zza(), (SocketAddress) zzaxdVar2.zzb().get(i12)));
                }
            }
            listZzj = arrayList3;
        }
        this.zza = listZzj;
        this.zzb = 0;
    }

    public final boolean zzg() {
        if (!zzh()) {
            return false;
        }
        this.zzb++;
        return zzh();
    }

    public final boolean zzh() {
        return this.zzb < this.zza.size();
    }

    public final boolean zzi(SocketAddress socketAddress) {
        y.l(socketAddress, "needle");
        for (int i9 = 0; i9 < this.zza.size(); i9++) {
            if (((zzbot) this.zza.get(i9)).zzb.equals(socketAddress)) {
                this.zzb = i9;
                return true;
            }
        }
        return false;
    }
}
