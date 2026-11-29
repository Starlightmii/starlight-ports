package com.google.android.gms.internal.amapi;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzbj {
    public static final /* synthetic */ int zza = 0;
    private static final ConcurrentHashMap zzb = new ConcurrentHashMap();

    public static final zzavb zza(String attemptName) {
        j.g(attemptName, "attemptName");
        return (zzavb) zzb.get(attemptName);
    }

    public static final void zzb(String attemptName, zzavb data) {
        j.g(attemptName, "attemptName");
        j.g(data, "data");
        zzb.put(attemptName, data);
    }
}
