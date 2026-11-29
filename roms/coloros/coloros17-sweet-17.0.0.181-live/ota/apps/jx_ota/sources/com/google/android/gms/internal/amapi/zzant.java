package com.google.android.gms.internal.amapi;

import java.util.Collections;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzant {
    private static final Comparator zza = new zzanm();
    private static final zzant zzb = new zzant(new zzanr(Collections.emptyList()));
    private final zzanr zzc;

    private zzant(zzanr zzanrVar) {
        this.zzc = zzanrVar;
    }

    public static zzant zza() {
        return zzb;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzant) && ((zzant) obj).zzc.equals(this.zzc);
    }

    public final int hashCode() {
        return ~this.zzc.hashCode();
    }

    public final String toString() {
        return this.zzc.toString();
    }

    public final zzant zzb(zzant zzantVar) {
        zzanr zzanrVar = zzantVar.zzc;
        if (zzanrVar.isEmpty()) {
            return this;
        }
        zzanr zzanrVar2 = this.zzc;
        return zzanrVar2.isEmpty() ? zzantVar : new zzant(new zzanr(zzanrVar2, zzanrVar));
    }

    public final Map zzd() {
        return this.zzc;
    }

    public final boolean zze() {
        return this.zzc.isEmpty();
    }
}
