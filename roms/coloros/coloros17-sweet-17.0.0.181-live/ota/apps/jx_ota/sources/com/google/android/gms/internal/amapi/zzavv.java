package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzavv {
    public static zzavn zza(zzavn zzavnVar, List list) {
        y.l(zzavnVar, "channel");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzavnVar = new zzavt(zzavnVar, (zzavs) it.next(), null);
        }
        return zzavnVar;
    }
}
