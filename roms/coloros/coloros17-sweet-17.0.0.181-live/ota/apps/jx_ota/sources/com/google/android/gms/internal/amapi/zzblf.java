package com.google.android.gms.internal.amapi;

import androidx.window.area.c;
import com.google.common.base.b0;
import com.google.common.base.d;
import com.google.common.base.e0;
import com.google.common.base.f;
import com.google.common.base.y;
import com.google.common.util.concurrent.r0;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzblf {
    public static final zzazp zzc;
    public static final zzazp zzd;
    public static final zzazp zze;
    public static final zzazp zzf;
    static final zzazp zzg;
    public static final b0 zzh;
    public static final zzbbe zzi;
    public static final zzavk zzj;
    public static final zzbsx zzk;
    public static final zzbsx zzl;
    public static final e0 zzm;
    private static final zzavz zzp;
    private static final Logger zzn = Logger.getLogger(zzblf.class.getName());
    private static final Set zzo = Collections.unmodifiableSet(EnumSet.of(zzbcb.OK, zzbcb.INVALID_ARGUMENT, zzbcb.NOT_FOUND, zzbcb.ALREADY_EXISTS, zzbcb.FAILED_PRECONDITION, zzbcb.ABORTED, zzbcb.OUT_OF_RANGE, zzbcb.DATA_LOSS));
    public static final Charset zza = Charset.forName("US-ASCII");
    public static final zzazp zzb = zzazp.zzc("grpc-timeout", new zzbld());

    static {
        zzazo zzazoVar = zzazu.zza;
        zzc = zzazp.zzc("grpc-encoding", zzazoVar);
        zzd = zzayf.zzb("grpc-accept-encoding", new zzblc(null));
        zze = zzazp.zzc("content-encoding", zzazoVar);
        zzf = zzayf.zzb("accept-encoding", new zzblc(null));
        zzg = zzazp.zzc("content-length", zzazoVar);
        zzazp.zzc("content-type", zzazoVar);
        zzazp.zzc("te", zzazoVar);
        zzazp.zzc("user-agent", zzazoVar);
        c cVar = new c(new d(','), 4);
        f fVar = f.c;
        fVar.getClass();
        zzh = new b0(cVar, fVar);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        timeUnit.toNanos(20L);
        TimeUnit.HOURS.toNanos(2L);
        timeUnit.toNanos(20L);
        zzi = new zzbpm();
        zzj = zzavk.zza("io.grpc.internal.CALL_OPTIONS_RPC_OWNED_BY_BALANCER");
        zzp = new zzbky();
        zzk = new zzbkz();
        zzl = new zzbla();
        zzm = new zzblb();
    }

    private zzblf() {
    }

    public static zzbcf zza(zzbcf zzbcfVar) {
        y.g(zzbcfVar != null);
        if (!zzo.contains(zzbcfVar.zzb())) {
            return zzbcfVar;
        }
        return zzbcf.zzi.zzh("Inappropriate status code from control plane: " + String.valueOf(zzbcfVar.zzb()) + " " + zzbcfVar.zzj()).zzg(zzbcfVar.zzk());
    }

    @Nullable
    public static zzbib zzb(zzayt zzaytVar, boolean z10) {
        zzayx zzayxVarZze = zzaytVar.zze();
        zzbib zzbibVarZzh = zzayxVarZze != null ? ((zzbth) zzayxVarZze.zza()).zzh() : null;
        if (zzbibVarZzh != null) {
            return zzbibVarZzh;
        }
        if (!zzaytVar.zzf().zzm()) {
            if (zzaytVar.zzh()) {
                return new zzbko(zza(zzaytVar.zzf()), zzbhz.DROPPED);
            }
            if (!z10) {
                return new zzbko(zza(zzaytVar.zzf()), zzbhz.PROCESSED);
            }
        }
        return null;
    }

    public static ThreadFactory zzc(String str, boolean z10) {
        Boolean bool = Boolean.TRUE;
        String.format(Locale.ROOT, str, 0);
        return new r0(Executors.defaultThreadFactory(), str, str != null ? new AtomicLong(0L) : null, bool);
    }

    public static void zzd(zzbtd zzbtdVar) {
        while (true) {
            InputStream inputStreamZzg = zzbtdVar.zzg();
            if (inputStreamZzg == null) {
                return;
            } else {
                zze(inputStreamZzg);
            }
        }
    }

    public static void zze(@Nullable Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e3) {
            zzn.logp(Level.WARNING, "io.grpc.internal.GrpcUtil", "closeQuietly", "exception caught in closeQuietly", (Throwable) e3);
        }
    }

    public static zzavz[] zzf(zzavm zzavmVar, zzazu zzazuVar, int i9, boolean z10, boolean z11) {
        List listZzm = zzavmVar.zzm();
        int size = listZzm.size();
        zzavz[] zzavzVarArr = new zzavz[size + 1];
        zzavx zzavxVarZza = zzavy.zza();
        zzavxVarZza.zza(zzavmVar);
        zzavxVarZza.zzd(i9);
        zzavxVarZza.zzc(z10);
        zzavxVarZza.zzb(z11);
        zzavy zzavyVarZze = zzavxVarZza.zze();
        for (int i10 = 0; i10 < listZzm.size(); i10++) {
            zzavzVarArr[i10] = ((zzavw) listZzm.get(i10)).zza(zzavyVarZze, zzazuVar);
        }
        zzavzVarArr[size] = zzp;
        return zzavzVarArr;
    }
}
