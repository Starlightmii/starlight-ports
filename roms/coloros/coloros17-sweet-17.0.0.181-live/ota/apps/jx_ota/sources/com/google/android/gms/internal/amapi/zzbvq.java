package com.google.android.gms.internal.amapi;

import androidx.view.e;
import dc.a;
import java.util.Objects;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public class zzbvq {
    final /* synthetic */ zzbvs zza;
    private final Object zzb;
    private final zzazb zzc;
    private zzawi zzd;
    private zzayy zze;

    public zzbvq(zzbvs zzbvsVar, Object obj, zzayp zzaypVar) {
        Objects.requireNonNull(zzbvsVar);
        this.zza = zzbvsVar;
        this.zze = new zzayq(zzayt.zzc());
        this.zzb = obj;
        this.zzc = zzaypVar.zza(zzf());
        this.zzd = zzawi.CONNECTING;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzb);
        String strValueOf2 = String.valueOf(this.zzd);
        return e.q(a.l("Address = ", strValueOf, ", state = ", strValueOf2, ", picker type: "), String.valueOf(this.zze.getClass()), ", lb: ", String.valueOf(this.zzc));
    }

    public final zzawi zzb() {
        return this.zzd;
    }

    public final zzayy zzc() {
        return this.zze;
    }

    public final zzazb zze() {
        return this.zzc;
    }

    public zzbvp zzf() {
        return new zzbvp(this);
    }

    public final Object zzg() {
        return this.zzb;
    }

    public final void zzj() {
        this.zzc.zzd();
        this.zzd = zzawi.SHUTDOWN;
        zzbvs.zzi.logp(Level.FINE, "io.grpc.util.MultiChildLoadBalancer$ChildLbState", "shutdown", "Child balancer {0} deleted", this.zzb);
    }
}
