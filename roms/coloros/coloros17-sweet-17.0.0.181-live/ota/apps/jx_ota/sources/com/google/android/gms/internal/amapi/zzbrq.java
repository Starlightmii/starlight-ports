package com.google.android.gms.internal.amapi;

import com.google.common.base.a;
import com.google.common.base.a0;
import com.google.common.base.b0;
import com.google.common.base.y;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
final class zzbrq extends zzbbj {
    private static final Logger zza = Logger.getLogger(zzbrq.class.getName());
    private final zzbsn zzb;
    private final zzazz zzc;
    private final zzbwb zzd;
    private final zzawm zze;
    private final byte[] zzf;
    private final zzaxc zzg;
    private final zzbhn zzh;
    private volatile boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private zzawe zzl;
    private boolean zzm;

    public zzbrq(zzbsn zzbsnVar, zzazz zzazzVar, zzazu zzazuVar, zzawm zzawmVar, zzaxc zzaxcVar, zzawf zzawfVar, zzbhn zzbhnVar, zzbwb zzbwbVar) {
        this.zzb = zzbsnVar;
        this.zzc = zzazzVar;
        this.zze = zzawmVar;
        this.zzf = (byte[]) zzazuVar.zzb(zzblf.zzd);
        this.zzg = zzaxcVar;
        this.zzh = zzbhnVar;
        zzbhnVar.zzb();
        this.zzd = zzbwbVar;
    }

    private final void zzm(Throwable th) {
        zza.logp(Level.WARNING, "io.grpc.internal.ServerCallImpl", "handleInternalError", "Cancelling the stream because of internal error", th);
        this.zzb.zzh(th instanceof zzbci ? ((zzbci) th).zzb() : zzbcf.zzi.zzg(th).zzh("Internal error so cancelling stream."));
        this.zzh.zza(false);
    }

    private final void zzn(Object obj) {
        y.p("sendHeaders has not been called", this.zzj);
        y.p("call is closed", !this.zzk);
        zzazz zzazzVar = this.zzc;
        if (zzazzVar.zzb().zzb() && this.zzm) {
            zzm(new zzbci(zzbcf.zzi.zzh("Too many responses"), null));
            return;
        }
        this.zzm = true;
        try {
            this.zzb.zzm(zzazzVar.zzd(obj));
            zzazzVar.zzb().zzb();
        } catch (Error e3) {
            zzc(zzbcf.zzb.zzh("Server sendMessage() failed with Error"), new zzazu());
            throw e3;
        } catch (RuntimeException e10) {
            zzm(e10);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbbj
    public final zzavg zza() {
        return this.zzb.zza();
    }

    @Override // com.google.android.gms.internal.amapi.zzbbj
    public final zzazz zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.amapi.zzbbj
    public final void zzc(zzbcf zzbcfVar, zzazu zzazuVar) {
        int i9 = zzbwa.zza;
        y.p("call already closed", !this.zzk);
        try {
            this.zzk = true;
            if (zzbcfVar.zzm() && this.zzc.zzb().zzb() && !this.zzm) {
                zzm(new zzbci(zzbcf.zzi.zzh("Completed without a response"), null));
            } else {
                this.zzb.zzi(zzbcfVar, zzazuVar);
            }
        } finally {
            this.zzh.zza(zzbcfVar.zzm());
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbbj
    public final void zzd(int i9) {
        int i10 = zzbwa.zza;
        this.zzb.zzf(i9);
    }

    @Override // com.google.android.gms.internal.amapi.zzbbj
    public final void zze(zzazu zzazuVar) {
        byte[] bArr;
        a aVar;
        int i9 = zzbwa.zza;
        y.p("sendHeaders has already been called", !this.zzj);
        y.p("call is closed", !this.zzk);
        zzazuVar.zzd(zzblf.zzg);
        zzazuVar.zzd(zzblf.zzc);
        if (this.zzl != null && (bArr = this.zzf) != null) {
            b0 b0Var = zzblf.zzh;
            String str = new String(bArr, zzblf.zza);
            b0Var.getClass();
            Iterable a0Var = new a0(b0Var, str);
            if (!(a0Var instanceof Collection)) {
                Iterator it = a0Var.iterator();
                do {
                    aVar = (a) it;
                    if (!aVar.hasNext()) {
                        this.zzl = zzawc.zza;
                        break;
                    }
                } while (!Objects.equals(aVar.next(), "identity"));
            } else {
                try {
                    if (!((Collection) a0Var).contains("identity")) {
                        this.zzl = zzawc.zza;
                        break;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
        } else {
            this.zzl = zzawc.zza;
        }
        zzazuVar.zzf(zzblf.zzc, "identity");
        zzazp zzazpVar = zzblf.zzd;
        zzazuVar.zzd(zzazpVar);
        byte[] bArrZza = zzaxz.zza(this.zzg);
        if (bArrZza.length != 0) {
            zzazuVar.zzf(zzazpVar, bArrZza);
        }
        this.zzj = true;
        this.zzb.zzk(zzazuVar, !this.zzc.zzb().zzb());
    }

    @Override // com.google.android.gms.internal.amapi.zzbbj
    public final void zzf(Object obj) {
        int i9 = zzbwa.zza;
        zzn(obj);
    }

    @Override // com.google.android.gms.internal.amapi.zzbbj
    public final boolean zzg() {
        if (this.zzk) {
            return false;
        }
        return this.zzb.zzn();
    }

    public final zzbso zzi(zzbbi zzbbiVar) {
        return new zzbrp(this, zzbbiVar, this.zze);
    }
}
