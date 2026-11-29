package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzayo {
    private final List zza;
    private final zzavg zzb;
    private final Object[][] zzc;

    public /* synthetic */ zzayo(List list, zzavg zzavgVar, Object[][] objArr, zzaza zzazaVar) {
        y.l(list, "addresses are not set");
        this.zza = list;
        y.l(zzavgVar, "attrs");
        this.zzb = zzavgVar;
        y.l(objArr, "customOptions");
        this.zzc = objArr;
    }

    public static zzaym zzb() {
        return new zzaym();
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.b(this.zza, "addrs");
        dVarE.b(this.zzb, "attrs");
        dVarE.b(Arrays.deepToString(this.zzc), "customOptions");
        return dVarE.toString();
    }

    public final zzavg zza() {
        return this.zzb;
    }

    public final Object zzc(zzayn zzaynVar) {
        y.l(zzaynVar, "key");
        int i9 = 0;
        while (true) {
            Object[][] objArr = this.zzc;
            if (i9 >= objArr.length) {
                return zzaynVar.zzb;
            }
            if (zzaynVar.equals(objArr[i9][0])) {
                return objArr[i9][1];
            }
            i9++;
        }
    }

    public final List zzd() {
        return this.zza;
    }
}
