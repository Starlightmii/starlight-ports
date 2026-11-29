package com.google.android.gms.internal.amapi;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.u6;
import com.google.common.collect.x2;
import g5.a;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class zzyi {
    /* JADX WARN: Multi-variable type inference failed */
    public static ImmutableList zza(ImmutableList immutableList) {
        u6.o(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int size = immutableList.size();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            zzlk zzlkVarZzb = zzkv.zzb((a) immutableList.get(i9));
            zzlkVarZzb.getClass();
            int i11 = i10 + 1;
            int iC = x2.c(objArrCopyOf.length, i11);
            if (iC > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
            }
            objArrCopyOf[i10] = zzlkVarZzb;
            i9++;
            i10 = i11;
        }
        return ImmutableList.asImmutableList(objArrCopyOf, i10);
    }
}
