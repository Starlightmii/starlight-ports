package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import com.google.common.util.concurrent.d0;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class zzbve {
    static final zzavk zza;
    private static final Logger zzb = Logger.getLogger(zzbve.class.getName());

    static {
        if (!y.C(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE"))) {
            Boolean.parseBoolean(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE"));
        }
        zza = zzavk.zza("internal-stub-type");
    }

    private zzbve() {
    }

    public static d0 zza(zzavr zzavrVar, Object obj) {
        zzbuz zzbuzVar = new zzbuz(zzavrVar);
        zzc(zzavrVar, obj, new zzbvc(zzbuzVar));
        return zzbuzVar;
    }

    private static RuntimeException zzb(zzavr zzavrVar, Throwable th) {
        try {
            zzavrVar.zza(null, th);
        } catch (Error | RuntimeException e3) {
            zzb.logp(Level.SEVERE, "io.grpc.stub.ClientCalls", "cancelThrow", "RuntimeException encountered while closing call", e3);
        }
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        if (th instanceof Error) {
            throw ((Error) th);
        }
        throw new AssertionError(th);
    }

    private static void zzc(zzavr zzavrVar, Object obj, zzbva zzbvaVar) {
        zzavrVar.zze(zzbvaVar, new zzazu());
        zzbvaVar.zze();
        try {
            zzavrVar.zzd(obj);
            zzavrVar.zzb();
        } catch (Error | RuntimeException e3) {
            throw zzb(zzavrVar, e3);
        }
    }
}
