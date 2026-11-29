package com.google.android.gms.internal.amapi;

import com.customer.feedback.sdk.model.RequestData;
import com.google.common.base.y;
import com.heytap.mcssdk.mode.Message;
import dc.a;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
final class zzbhp {
    static final Logger zza = Logger.getLogger(zzavp.class.getName());
    private final Object zzb = new Object();
    private final zzayd zzc;

    public zzbhp(zzayd zzaydVar, int i9, long j2, String str) {
        y.l(str, Message.DESCRIPTION);
        y.l(zzaydVar, "logId");
        this.zzc = zzaydVar;
        zzaxo zzaxoVar = new zzaxo();
        zzaxoVar.zza(str.concat(" created"));
        zzaxoVar.zzb(zzaxp.CT_INFO);
        zzaxoVar.zzd(j2);
        zzc(zzaxoVar.zze());
    }

    public static void zzb(zzayd zzaydVar, Level level, String str) {
        Logger logger = zza;
        if (logger.isLoggable(level)) {
            LogRecord logRecord = new LogRecord(level, a.f("[", String.valueOf(zzaydVar), "] ", str));
            logRecord.setLoggerName(logger.getName());
            logRecord.setSourceClassName(logger.getName());
            logRecord.setSourceMethodName(RequestData.TYPE_LOG);
            logger.log(logRecord);
        }
    }

    public final zzayd zza() {
        return this.zzc;
    }

    public final void zzc(zzaxq zzaxqVar) {
        Level level;
        int iOrdinal = zzaxqVar.zzb.ordinal();
        if (iOrdinal != 2) {
            level = iOrdinal != 3 ? Level.FINEST : Level.FINE;
        } else {
            level = Level.FINER;
        }
        synchronized (this.zzb) {
        }
        zzb(this.zzc, level, zzaxqVar.zza);
    }

    public final boolean zzd() {
        synchronized (this.zzb) {
        }
        return false;
    }
}
