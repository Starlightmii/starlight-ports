package com.google.android.gms.internal.amapi;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class zzavg {
    public static final zzavg zza;
    private static final IdentityHashMap zzb;
    private final IdentityHashMap zzc;

    static {
        IdentityHashMap identityHashMap = new IdentityHashMap();
        zzb = identityHashMap;
        zza = new zzavg(identityHashMap);
    }

    private zzavg(IdentityHashMap identityHashMap) {
        this.zzc = identityHashMap;
    }

    public static zzavd zza() {
        return new zzavd(zza, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzavg.class != obj.getClass()) {
            return false;
        }
        IdentityHashMap identityHashMap = this.zzc;
        IdentityHashMap identityHashMap2 = ((zzavg) obj).zzc;
        if (identityHashMap.size() != identityHashMap2.size()) {
            return false;
        }
        for (Map.Entry entry : identityHashMap.entrySet()) {
            if (!identityHashMap2.containsKey(entry.getKey()) || !Objects.equals(entry.getValue(), identityHashMap2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iHash = 0;
        for (Map.Entry entry : this.zzc.entrySet()) {
            iHash += Objects.hash(entry.getKey(), entry.getValue());
        }
        return iHash;
    }

    public final String toString() {
        return this.zzc.toString();
    }

    public final zzavd zzb() {
        return new zzavd(this, null);
    }

    @Nullable
    public final Object zzc(zzave zzaveVar) {
        return this.zzc.get(zzaveVar);
    }

    public /* synthetic */ zzavg(IdentityHashMap identityHashMap, zzavf zzavfVar) {
        this.zzc = identityHashMap;
    }
}
