package com.google.android.gms.internal.amapi;

import java.lang.ref.ReferenceQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
final class zzbod extends zzbkv {
    private static final ReferenceQueue zza = new ReferenceQueue();
    private static final ConcurrentMap zzb = new ConcurrentHashMap();
    private static final Logger zzc = Logger.getLogger(zzbod.class.getName());
    private final zzboc zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbod(zzazj zzazjVar) {
        super(zzazjVar);
        ReferenceQueue referenceQueue = zza;
        ConcurrentMap concurrentMap = zzb;
        this.zzd = new zzboc(this, zzazjVar, referenceQueue, concurrentMap);
    }

    @Override // com.google.android.gms.internal.amapi.zzbkv, com.google.android.gms.internal.amapi.zzazj
    public final zzazj zzd() {
        zzboc.zzb(this.zzd);
        return super.zzd();
    }
}
