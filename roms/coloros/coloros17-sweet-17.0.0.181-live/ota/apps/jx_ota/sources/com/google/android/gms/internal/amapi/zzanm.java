package com.google.android.gms.internal.amapi;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
final class zzanm implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        zzans zzansVarZza = zzans.zza(obj);
        zzans zzansVarZza2 = zzans.zza(obj2);
        if (zzansVarZza != zzansVarZza2) {
            return zzansVarZza.compareTo(zzansVarZza2);
        }
        int iOrdinal = zzansVarZza.ordinal();
        if (iOrdinal == 0) {
            return ((Boolean) obj).compareTo((Boolean) obj2);
        }
        if (iOrdinal == 1) {
            return ((String) obj).compareTo((String) obj2);
        }
        if (iOrdinal == 2) {
            return ((Long) obj).compareTo((Long) obj2);
        }
        if (iOrdinal == 3) {
            return ((Double) obj).compareTo((Double) obj2);
        }
        throw null;
    }
}
