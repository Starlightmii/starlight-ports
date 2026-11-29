package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import com.google.common.util.concurrent.w;
import com.heytap.backup.sdk.common.utils.Constants;
import java.nio.charset.Charset;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class zzbhx extends zzavr {
    private static final Logger zza = Logger.getLogger(zzbhx.class.getName());
    private static final double zzb;
    private final zzazz zzc;
    private final Executor zzd;
    private final boolean zze;
    private final zzbhn zzf;
    private final zzawu zzg;
    private zzbhr zzh;
    private final boolean zzi;
    private zzavm zzj;
    private zzbhy zzk;
    private boolean zzl;
    private boolean zzm;
    private final ScheduledExecutorService zzn;
    private zzaxc zzo = zzaxc.zzb();
    private final zzbmv zzp;

    static {
        "gzip".getBytes(Charset.forName("US-ASCII"));
        zzb = TimeUnit.SECONDS.toNanos(1L);
    }

    public zzbhx(zzazz zzazzVar, Executor executor, zzavm zzavmVar, zzbmv zzbmvVar, ScheduledExecutorService scheduledExecutorService, zzbhn zzbhnVar, @Nullable zzaxx zzaxxVar) {
        int i9 = zzawf.zza;
        this.zzc = zzazzVar;
        zzazzVar.zzh();
        System.identityHashCode(this);
        int i10 = zzbwa.zza;
        if (executor == w.b()) {
            this.zzd = new zzbri();
            this.zze = true;
        } else {
            this.zzd = new zzbrn(executor);
            this.zze = false;
        }
        this.zzf = zzbhnVar;
        this.zzg = zzawu.zzo();
        this.zzi = zzazzVar.zzb() == zzazx.UNARY || zzazzVar.zzb() == zzazx.SERVER_STREAMING;
        this.zzj = zzavmVar;
        this.zzp = zzbmvVar;
        this.zzn = scheduledExecutorService;
    }

    public static /* bridge */ /* synthetic */ void zzr(zzbhx zzbhxVar, zzavq zzavqVar, zzbcf zzbcfVar, zzazu zzazuVar) {
        try {
            zzavqVar.zza(zzbcfVar, zzazuVar);
        } catch (RuntimeException e3) {
            zza.logp(Level.WARNING, "io.grpc.internal.ClientCallImpl", "closeObserver", "Exception thrown by onClose() in ClientCall", (Throwable) e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public final zzawz zzs() {
        zzawz zzawzVarZzi = this.zzj.zzi();
        zzawz zzawzVarZzb = this.zzg.zzb();
        if (zzawzVarZzi == null) {
            return zzawzVarZzb;
        }
        return zzawzVarZzb == null ? zzawzVarZzi : zzawzVarZzi.zzf(zzawzVarZzb);
    }

    private final void zzt(Object obj) {
        y.p("Not started", this.zzk != null);
        y.p("call was cancelled", !this.zzl);
        y.p("call was half-closed", !this.zzm);
        try {
            zzbhy zzbhyVar = this.zzk;
            if (zzbhyVar instanceof zzbrb) {
                ((zzbrb) zzbhyVar).zzaa(obj);
            } else {
                zzbhyVar.zzm(this.zzc.zzc(obj));
            }
            if (this.zzi) {
                return;
            }
            this.zzk.zzc();
        } catch (Error e3) {
            this.zzk.zzb(zzbcf.zzb.zzh("Client sendMessage() failed with Error"));
            throw e3;
        } catch (RuntimeException e10) {
            this.zzk.zzb(zzbcf.zzb.zzg(e10).zzh("Failed to stream message"));
        }
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.b(this.zzc, Constants.MessagerConstants.METHOD_KEY);
        return dVarE.toString();
    }

    @Override // com.google.android.gms.internal.amapi.zzavr
    public final void zza(@Nullable String str, @Nullable Throwable th) {
        int i9 = zzbwa.zza;
        if (str == null && th == null) {
            th = new CancellationException("Cancelled without a message or cause");
            zza.logp(Level.WARNING, "io.grpc.internal.ClientCallImpl", "cancelInternal", "Cancelling without a message or cause is suboptimal", th);
        }
        if (this.zzl) {
            return;
        }
        this.zzl = true;
        try {
            if (this.zzk != null) {
                zzbcf zzbcfVar = zzbcf.zzb;
                zzbcf zzbcfVarZzh = str != null ? zzbcfVar.zzh(str) : zzbcfVar.zzh("Call cancelled without message");
                if (th != null) {
                    zzbcfVarZzh = zzbcfVarZzh.zzg(th);
                }
                this.zzk.zzb(zzbcfVarZzh);
            }
            if (this.zzh != null) {
            }
        } finally {
            zzbhr zzbhrVar = this.zzh;
            if (zzbhrVar != null) {
                zzbhrVar.zze();
            }
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzavr
    public final void zzb() {
        int i9 = zzbwa.zza;
        y.p("Not started", this.zzk != null);
        y.p("call was cancelled", !this.zzl);
        y.p("call already half-closed", !this.zzm);
        this.zzm = true;
        this.zzk.zzd();
    }

    @Override // com.google.android.gms.internal.amapi.zzavr
    public final void zzc(int i9) {
        int i10 = zzbwa.zza;
        y.p("Not started", this.zzk != null);
        y.f("Number requested must be non-negative", i9 >= 0);
        this.zzk.zzf(i9);
    }

    @Override // com.google.android.gms.internal.amapi.zzavr
    public final void zzd(Object obj) {
        int i9 = zzbwa.zza;
        zzt(obj);
    }

    @Override // com.google.android.gms.internal.amapi.zzavr
    public final void zze(zzavq zzavqVar, zzazu zzazuVar) {
        zzbhy zzbmuVar;
        int i9 = zzbwa.zza;
        y.p("Already started", this.zzk == null);
        y.p("call was cancelled", !this.zzl);
        y.l(zzavqVar, "observer");
        y.l(zzazuVar, "headers");
        zzawu zzawuVar = this.zzg;
        if (zzawuVar.zzk()) {
            this.zzk = zzbol.zza;
            this.zzd.execute(new zzbhq(this, zzavqVar));
            return;
        }
        zzavm zzavmVar = this.zzj;
        zzavk zzavkVar = zzboe.zza;
        zzboe zzboeVar = (zzboe) zzavmVar.zzl(zzavkVar);
        if (zzboeVar != null) {
            Long l4 = zzboeVar.zzb;
            if (l4 != null) {
                zzawz zzawzVarZzd = zzawz.zzd(l4.longValue(), TimeUnit.NANOSECONDS);
                zzawz zzawzVarZzi = this.zzj.zzi();
                if (zzawzVarZzi == null || zzawzVarZzd.compareTo(zzawzVarZzi) < 0) {
                    this.zzj = this.zzj.zza(zzawzVarZzd);
                }
            }
            Boolean bool = zzboeVar.zzc;
            if (bool != null) {
                this.zzj = bool.booleanValue() ? this.zzj.zzg() : this.zzj.zzh();
            }
            Integer num = zzboeVar.zzd;
            if (num != null) {
                Integer numZzj = this.zzj.zzj();
                if (numZzj != null) {
                    this.zzj = this.zzj.zzc(Math.min(numZzj.intValue(), num.intValue()));
                } else {
                    this.zzj = this.zzj.zzc(num.intValue());
                }
            }
            Integer num2 = zzboeVar.zze;
            if (num2 != null) {
                Integer numZzk = this.zzj.zzk();
                if (numZzk != null) {
                    this.zzj = this.zzj.zzd(Math.min(numZzk.intValue(), num2.intValue()));
                } else {
                    this.zzj = this.zzj.zzd(num2.intValue());
                }
            }
        }
        zzawd zzawdVar = zzawc.zza;
        zzaxc zzaxcVar = this.zzo;
        zzazuVar.zzd(zzblf.zzg);
        zzazuVar.zzd(zzblf.zzc);
        zzazp zzazpVar = zzblf.zzd;
        zzazuVar.zzd(zzazpVar);
        byte[] bArrZza = zzaxz.zza(zzaxcVar);
        if (bArrZza.length != 0) {
            zzazuVar.zzf(zzazpVar, bArrZza);
        }
        zzazuVar.zzd(zzblf.zze);
        zzazuVar.zzd(zzblf.zzf);
        zzawz zzawzVarZzs = zzs();
        boolean z10 = zzawzVarZzs != null && zzawzVarZzs.equals(zzawuVar.zzb());
        zzbhr zzbhrVar = new zzbhr(this, zzawzVarZzs, z10);
        this.zzh = zzbhrVar;
        if (zzawzVarZzs == null || zzbhrVar.zzd > 0) {
            zzbmv zzbmvVar = this.zzp;
            zzazz zzazzVar = this.zzc;
            zzavm zzavmVar2 = this.zzj;
            zzbnv zzbnvVar = zzbmvVar.zzb;
            if (zzbnvVar.zzac) {
                zzboe zzboeVar2 = (zzboe) zzavmVar2.zzl(zzavkVar);
                zzbmuVar = new zzbmu(zzbmvVar, zzazzVar, zzazuVar, zzavmVar2, zzboeVar2 == null ? null : zzboeVar2.zzf, zzboeVar2 == null ? null : zzboeVar2.zzg, zzawuVar);
            } else {
                zzavz[] zzavzVarArrZzf = zzblf.zzf(zzavmVar2, zzazuVar, 0, false, false);
                zzawu zzawuVarZza = zzawuVar.zza();
                try {
                    zzbmuVar = zzbnvVar.zzJ.zze(zzazzVar, zzazuVar, zzavmVar2, zzavzVarArrZzf);
                    zzawuVar.zzh(zzawuVarZza);
                } catch (Throwable th) {
                    zzawuVar.zzh(zzawuVarZza);
                    throw th;
                }
            }
            this.zzk = zzbmuVar;
        } else {
            zzavz[] zzavzVarArrZzf2 = zzblf.zzf(this.zzj, zzazuVar, 0, false, false);
            String str = true != z10 ? "CallOptions" : "Context";
            Long l10 = (Long) this.zzj.zzl(zzavz.zza);
            double d = this.zzh.zzd;
            double d10 = zzb;
            this.zzk = new zzbkn(zzbcf.zzd.zzh(String.format("ClientCall started after %s deadline was exceeded %.9f seconds ago. Name resolution delay %.9f seconds.", str, Double.valueOf(d / d10), Double.valueOf(l10 == null ? 0.0d : l10.longValue() / d10))), zzbhz.PROCESSED, zzavzVarArrZzf2);
        }
        if (this.zze) {
            this.zzk.zze();
        }
        if (this.zzj.zzj() != null) {
            this.zzk.zzj(this.zzj.zzj().intValue());
        }
        if (this.zzj.zzk() != null) {
            this.zzk.zzk(this.zzj.zzk().intValue());
        }
        if (zzawzVarZzs != null) {
            this.zzk.zzh(zzawzVarZzs);
        }
        this.zzk.zzg(zzawdVar);
        this.zzk.zzi(this.zzo);
        this.zzf.zzb();
        this.zzk.zzl(new zzbhw(this, zzavqVar));
        this.zzh.zzd();
    }

    @Override // com.google.android.gms.internal.amapi.zzavr
    public final boolean zzf() {
        if (this.zzm) {
            return false;
        }
        return this.zzk.zzn();
    }

    public final zzbhx zzn(zzaxc zzaxcVar) {
        this.zzo = zzaxcVar;
        return this;
    }
}
