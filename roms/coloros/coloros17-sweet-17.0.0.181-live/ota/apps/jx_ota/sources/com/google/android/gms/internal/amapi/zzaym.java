package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzaym {
    private static final Object[][] zza = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);
    private List zzb;
    private final zzavg zzc = zzavg.zza;
    private Object[][] zzd = zza;

    public final zzaym zza(zzayn zzaynVar, Object obj) {
        y.l(zzaynVar, "key");
        y.l(obj, "value");
        int length = 0;
        while (true) {
            Object[][] objArr = this.zzd;
            if (length >= objArr.length) {
                length = -1;
                break;
            }
            if (zzaynVar.equals(objArr[length][0])) {
                break;
            }
            length++;
        }
        if (length == -1) {
            Object[][] objArr2 = this.zzd;
            int length2 = objArr2.length;
            Object[][] objArr3 = (Object[][]) Array.newInstance((Class<?>) Object.class, length2 + 1, 2);
            System.arraycopy(objArr2, 0, objArr3, 0, length2);
            this.zzd = objArr3;
            length = objArr3.length - 1;
        }
        this.zzd[length] = new Object[]{zzaynVar, obj};
        return this;
    }

    public final zzaym zzb(List list) {
        y.f("addrs is empty", !list.isEmpty());
        this.zzb = Collections.unmodifiableList(new ArrayList(list));
        return this;
    }

    public final zzayo zzc() {
        return new zzayo(this.zzb, this.zzc, this.zzd, null);
    }
}
