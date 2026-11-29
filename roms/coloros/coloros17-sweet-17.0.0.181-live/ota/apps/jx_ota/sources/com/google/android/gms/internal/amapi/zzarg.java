package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzarg implements zzasp {
    private static final zzarg zza = new zzarg();

    private zzarg() {
    }

    public static zzarg zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.amapi.zzasp
    public final zzaso zzb(Class cls) {
        if (!zzarm.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (zzaso) zzarm.zzau(cls.asSubclass(zzarm.class)).zzf(3, null, null);
        } catch (Exception e3) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e3);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzasp
    public final boolean zzc(Class cls) {
        return zzarm.class.isAssignableFrom(cls);
    }
}
