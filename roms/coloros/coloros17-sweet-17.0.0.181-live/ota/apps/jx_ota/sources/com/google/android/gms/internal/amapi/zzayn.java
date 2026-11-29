package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzayn {
    private final String zza;
    private final Object zzb;

    private zzayn(String str, Object obj) {
        this.zza = str;
        this.zzb = obj;
    }

    public static zzayn zza(String str) {
        return new zzayn("internal:health-check-consumer-listener", null);
    }

    public static zzayn zzb(String str, Object obj) {
        return new zzayn("internal:disable-subchannel-reconnect", obj);
    }

    public final String toString() {
        return this.zza;
    }
}
