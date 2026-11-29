package com.google.android.gms.internal.amapi;

import android.annotation.SuppressLint;
import android.os.Build;
import android.util.Log;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
final class zzanb extends zzamt {
    static final boolean zza;
    static final boolean zzb;
    static final boolean zzc;
    private static final AtomicReference zzd;
    private static final AtomicLong zze;
    private static final ConcurrentLinkedQueue zzf;
    private volatile zzalq zzg;

    static {
        String str = Build.FINGERPRINT;
        zza = str == null || "robolectric".equals(str);
        String str2 = Build.HARDWARE;
        zzb = "goldfish".equals(str2) || "ranchu".equals(str2);
        String str3 = Build.TYPE;
        zzc = "eng".equals(str3) || "userdebug".equals(str3);
        zzd = new AtomicReference();
        zze = new AtomicLong();
        zzf = new ConcurrentLinkedQueue();
    }

    private zzanb(String str) {
        super(str);
        if (zza || zzb) {
            this.zzg = new zzamu().zza(zza());
        } else if (zzc) {
            this.zzg = zzang.zzf().zzb(false).zza(zza());
        } else {
            this.zzg = null;
        }
    }

    public static zzalq zze(String str) {
        char cCharAt;
        AtomicReference atomicReference = zzd;
        if (atomicReference.get() != null) {
            return ((zzamv) atomicReference.get()).zza(str);
        }
        int length = str.length();
        do {
            length--;
            if (length < 0) {
                break;
            }
            cCharAt = str.charAt(length);
            if (cCharAt == '$') {
                str = str.replace('$', '.');
                break;
            }
        } while (cCharAt != '.');
        zzanb zzanbVar = new zzanb(str);
        ConcurrentLinkedQueue concurrentLinkedQueue = zzamz.zza;
        concurrentLinkedQueue.offer(zzanbVar);
        if (atomicReference.get() != null) {
            while (true) {
                zzanb zzanbVar2 = (zzanb) concurrentLinkedQueue.poll();
                if (zzanbVar2 == null) {
                    break;
                }
                zzanbVar2.zzg = ((zzamv) atomicReference.get()).zza(zzanbVar2.zza());
            }
            zzf();
        }
        return zzanbVar;
    }

    private static void zzf() {
        while (true) {
            zzana zzanaVar = (zzana) zzf.poll();
            if (zzanaVar == null) {
                return;
            }
            zze.getAndDecrement();
            zzalq zzalqVarZzb = zzanaVar.zzb();
            zzalo zzaloVarZza = zzanaVar.zza();
            if (zzaloVarZza.zzo() || zzalqVarZzb.zzd(zzaloVarZza.zzl())) {
                zzalqVarZzb.zzc(zzaloVarZza);
            }
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzamt, com.google.android.gms.internal.amapi.zzalq
    public final void zzb(RuntimeException runtimeException, zzalo zzaloVar) {
        if (this.zzg != null) {
            this.zzg.zzb(runtimeException, zzaloVar);
        } else {
            Log.e("ProxyAndroidLoggerBackend", "Internal logging error before configuration", runtimeException);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzalq
    @SuppressLint({"LongLogTag"})
    public final void zzc(zzalo zzaloVar) {
        if (this.zzg != null) {
            this.zzg.zzc(zzaloVar);
            return;
        }
        if (zze.incrementAndGet() > 20) {
            zzf.poll();
            Log.w("ProxyAndroidLoggerBackend", "Too many Flogger logs received before configuration. Dropping old logs.");
        }
        zzf.offer(new zzana(this, zzaloVar));
        if (this.zzg != null) {
            zzf();
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzalq
    public final boolean zzd(Level level) {
        return this.zzg == null || this.zzg.zzd(level);
    }
}
