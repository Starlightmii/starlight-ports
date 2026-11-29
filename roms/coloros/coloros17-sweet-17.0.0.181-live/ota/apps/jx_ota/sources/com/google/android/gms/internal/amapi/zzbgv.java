package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzbgv {
    private Object zza;
    private List zzb;

    public final Object zza() {
        y.p("Not yet set!", this.zza != null);
        return this.zza;
    }

    public final void zzb(Object obj) {
        y.l(obj, "value");
        y.p("Already set!", this.zza == null);
        this.zza = obj;
        List<zzbem> list = this.zzb;
        if (list != null) {
            for (zzbem zzbemVar : list) {
                zzbem.zza(obj);
            }
            this.zzb = null;
        }
    }

    public final void zzc(zzbem zzbemVar) {
        Object obj = this.zza;
        if (obj != null) {
            zzbem.zza(obj);
            return;
        }
        if (this.zzb == null) {
            this.zzb = new ArrayList();
        }
        this.zzb.add(zzbemVar);
    }
}
