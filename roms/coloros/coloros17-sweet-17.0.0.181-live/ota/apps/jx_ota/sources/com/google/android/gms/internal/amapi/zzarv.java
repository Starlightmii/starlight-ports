package com.google.android.gms.internal.amapi;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzarv implements Map.Entry {
    private final Map.Entry zza;

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.zza.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        zzary zzaryVar = (zzary) this.zza.getValue();
        if (zzaryVar == null) {
            return null;
        }
        return zzaryVar.zzc();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (!(obj instanceof zzasr)) {
            throw new IllegalArgumentException("Lazy field only supports MessageLite values.");
        }
        Map.Entry entry = this.zza;
        zzasr zzasrVar = ((zzary) entry.getValue()).zza;
        entry.setValue(new zzary((zzasr) obj));
        return zzasrVar;
    }

    public final zzary zza() {
        return (zzary) this.zza.getValue();
    }
}
