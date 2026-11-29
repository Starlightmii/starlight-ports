package com.google.android.gms.internal.amapi;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
final class zzbvw extends zzbvs {
    private final AtomicInteger zzi;
    private zzayy zzj;

    public zzbvw(zzayr zzayrVar) {
        super(zzayrVar);
        this.zzi = new AtomicInteger(new Random().nextInt());
        this.zzj = new zzayq(zzayt.zzc());
    }

    private final zzayy zzl(Collection collection) {
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((zzbvq) it.next()).zzc());
        }
        return new zzbvv(arrayList, this.zzi);
    }

    private final void zzm(zzawi zzawiVar, zzayy zzayyVar) {
        if (zzawiVar == this.zzh && zzayyVar.equals(this.zzj)) {
            return;
        }
        zzf().zze(zzawiVar, zzayyVar);
        this.zzh = zzawiVar;
        this.zzj = zzayyVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbvs
    public final zzbvq zzg(Object obj) {
        return new zzbvu(this, obj, this.zzg);
    }

    @Override // com.google.android.gms.internal.amapi.zzbvs
    public final void zzk() {
        List listZzi = zzi();
        if (!listZzi.isEmpty()) {
            zzm(zzawi.READY, zzl(listZzi));
            return;
        }
        Iterator it = zzh().iterator();
        while (it.hasNext()) {
            zzawi zzawiVarZzb = ((zzbvq) it.next()).zzb();
            zzawi zzawiVar = zzawi.CONNECTING;
            if (zzawiVarZzb == zzawiVar || zzawiVarZzb == zzawi.IDLE) {
                zzm(zzawiVar, new zzayq(zzayt.zzc()));
                return;
            }
        }
        zzm(zzawi.TRANSIENT_FAILURE, zzl(zzh()));
    }
}
