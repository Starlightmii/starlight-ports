package com.google.android.gms.internal.amapi;

import dc.a;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.LogRecord;

/* JADX INFO: loaded from: classes.dex */
final class zzboc extends WeakReference {
    private static final boolean zza = Boolean.parseBoolean(System.getProperty("io.grpc.ManagedChannel.enableAllocationTracking", "true"));
    private static final RuntimeException zzb;
    private final ReferenceQueue zzc;
    private final ConcurrentMap zzd;
    private final String zze;
    private final Reference zzf;
    private final AtomicBoolean zzg;

    static {
        RuntimeException runtimeException = new RuntimeException("ManagedChannel allocation site not recorded.  Set -Dio.grpc.ManagedChannel.enableAllocationTracking=true to enable it");
        runtimeException.setStackTrace(new StackTraceElement[0]);
        zzb = runtimeException;
    }

    public zzboc(zzbod zzbodVar, zzazj zzazjVar, ReferenceQueue referenceQueue, ConcurrentMap concurrentMap) {
        super(zzbodVar, referenceQueue);
        this.zzg = new AtomicBoolean();
        this.zzf = new SoftReference(zza ? new RuntimeException("ManagedChannel allocation site") : zzb);
        this.zze = zzazjVar.toString();
        this.zzc = referenceQueue;
        this.zzd = concurrentMap;
        concurrentMap.put(this, this);
        zza(referenceQueue);
    }

    public static int zza(ReferenceQueue referenceQueue) {
        int i9 = 0;
        while (true) {
            zzboc zzbocVar = (zzboc) referenceQueue.poll();
            if (zzbocVar == null) {
                return i9;
            }
            RuntimeException runtimeException = (RuntimeException) zzbocVar.zzf.get();
            boolean z10 = zzbocVar.zzg.get();
            zzbocVar.zzc();
            if (!z10) {
                i9++;
                Level level = Level.SEVERE;
                if (zzbod.zzc.isLoggable(level)) {
                    LogRecord logRecord = new LogRecord(level, a.u("*~*~*~ Previous channel {0} was garbage collected without being shut down! ~*~*~*", System.getProperty("line.separator"), "    Make sure to call shutdown()/shutdownNow()"));
                    logRecord.setLoggerName(zzbod.zzc.getName());
                    logRecord.setParameters(new Object[]{zzbocVar.zze});
                    logRecord.setThrown(runtimeException);
                    zzbod.zzc.log(logRecord);
                }
            }
        }
    }

    public static /* bridge */ /* synthetic */ void zzb(zzboc zzbocVar) {
        if (zzbocVar.zzg.getAndSet(true)) {
            return;
        }
        zzbocVar.clear();
    }

    private final void zzc() {
        super.clear();
        this.zzd.remove(this);
        this.zzf.clear();
    }

    @Override // java.lang.ref.Reference
    public final void clear() {
        zzc();
        zza(this.zzc);
    }
}
