package com.google.android.gms.internal.amapi;

import com.google.android.gms.internal.amapi.zzaks;
import dc.a;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzajr<API extends zzaks<API>> {
    private final zzalq zza;

    public zzajr(zzalq zzalqVar) {
        this.zza = zzalqVar;
    }

    private static void zzf(String str, zzalo zzaloVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ").format(new Date(TimeUnit.NANOSECONDS.toMillis(zzaloVar.zze()))));
        sb2.append(": logging error [");
        zzalp.zza(1, zzaloVar.zzf(), sb2);
        sb2.append("]: ");
        sb2.append(str);
        PrintStream printStream = System.err;
        printStream.println(sb2);
        printStream.flush();
    }

    public abstract zzaks zza(Level level);

    public final zzaks zzb() {
        return zza(Level.SEVERE);
    }

    public final String zzc() {
        return this.zza.zza();
    }

    public final void zzd(zzalo zzaloVar) {
        try {
            zzaoi zzaoiVarZzc = zzaoi.zzc();
            try {
                if (zzaoiVarZzc.zzb() <= 100) {
                    this.zza.zzc(zzaloVar);
                } else {
                    zzf("unbounded recursion in log statement", zzaloVar);
                }
                zzaoiVarZzc.close();
            } catch (Throwable th) {
                if (zzaoiVarZzc != null) {
                    try {
                        zzaoiVarZzc.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (RuntimeException e3) {
            try {
                this.zza.zzb(e3, zzaloVar);
            } catch (zzalr e10) {
                throw e10;
            } catch (RuntimeException e11) {
                zzf(a.e(e11.getClass().getName(), ": ", e11.getMessage()), zzaloVar);
                try {
                    e11.printStackTrace(System.err);
                } catch (RuntimeException unused) {
                }
            }
        }
    }

    public final boolean zze(Level level) {
        return this.zza.zzd(level);
    }
}
