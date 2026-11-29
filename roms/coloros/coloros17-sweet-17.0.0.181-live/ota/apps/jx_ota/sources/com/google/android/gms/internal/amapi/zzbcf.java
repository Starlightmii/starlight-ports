package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.f0;
import com.google.common.base.y;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.mcssdk.mode.Message;
import dc.a;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.TreeMap;
import javax.annotation.Nullable;
import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class zzbcf {
    public static final zzbcf zza;
    public static final zzbcf zzb;
    public static final zzbcf zzc;
    public static final zzbcf zzd;
    public static final zzbcf zze;
    public static final zzbcf zzf;
    public static final zzbcf zzg;
    public static final zzbcf zzh;
    public static final zzbcf zzi;
    public static final zzbcf zzj;
    private static final List zzk;
    private static final zzazs zzl;
    private final zzbcb zzm;
    private final String zzn;
    private final Throwable zzo;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        TreeMap treeMap = new TreeMap();
        zzbcb[] zzbcbVarArrValues = zzbcb.values();
        int length = zzbcbVarArrValues.length;
        boolean z10 = false;
        int i9 = 0;
        while (true) {
            zzbce zzbceVar = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (i9 >= length) {
                zzk = Collections.unmodifiableList(new ArrayList(treeMap.values()));
                zza = zzbcb.OK.zzb();
                zzb = zzbcb.CANCELLED.zzb();
                zzc = zzbcb.UNKNOWN.zzb();
                zzbcb.INVALID_ARGUMENT.zzb();
                zzd = zzbcb.DEADLINE_EXCEEDED.zzb();
                zzbcb.NOT_FOUND.zzb();
                zzbcb.ALREADY_EXISTS.zzb();
                zze = zzbcb.PERMISSION_DENIED.zzb();
                zzbcb.UNAUTHENTICATED.zzb();
                zzf = zzbcb.RESOURCE_EXHAUSTED.zzb();
                zzg = zzbcb.FAILED_PRECONDITION.zzb();
                zzbcb.ABORTED.zzb();
                zzbcb.OUT_OF_RANGE.zzb();
                zzh = zzbcb.UNIMPLEMENTED.zzb();
                zzi = zzbcb.INTERNAL.zzb();
                zzj = zzbcb.UNAVAILABLE.zzb();
                zzbcb.DATA_LOSS.zzb();
                zzbcc zzbccVar = new zzbcc(zzbceVar);
                int i10 = zzazp.zza;
                new zzazr("grpc-status", z10, zzbccVar, objArr2 == true ? 1 : 0);
                zzbcd zzbcdVar = new zzbcd(null);
                zzl = zzbcdVar;
                new zzazr("grpc-message", z10, zzbcdVar, objArr == true ? 1 : 0);
                return;
            }
            zzbcb zzbcbVar = zzbcbVarArrValues[i9];
            zzbcf zzbcfVar = (zzbcf) treeMap.put(Integer.valueOf(zzbcbVar.zza()), new zzbcf(zzbcbVar, null, null));
            if (zzbcfVar != null) {
                throw new IllegalStateException(a.f("Code value duplication between ", zzbcfVar.zzm.name(), " & ", zzbcbVar.name()));
            }
            i9++;
        }
    }

    private zzbcf(zzbcb zzbcbVar, @Nullable String str, @Nullable Throwable th) {
        y.l(zzbcbVar, CommandMessage.CODE);
        this.zzm = zzbcbVar;
        this.zzn = str;
        this.zzo = th;
    }

    @Nullable
    public static zzazu zza(Throwable th) {
        y.l(th, "t");
        while (th != null) {
            if (th instanceof zzbcg) {
                return ((zzbcg) th).zza();
            }
            if (th instanceof zzbci) {
                return ((zzbci) th).zza();
            }
            th = th.getCause();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ zzbcf zzc(byte[] bArr) {
        int i9;
        byte b4;
        int length = bArr.length;
        char c = 0;
        if (length == 1) {
            if (bArr[0] == 48) {
                return zza;
            }
            length = 1;
        }
        if (length != 1) {
            if (length == 2 && (b4 = bArr[0]) >= 48 && b4 <= 57) {
                i9 = (b4 - 48) * 10;
                c = 1;
            }
            return zzc.zzh("Unknown code ".concat(new String(bArr, StandardCharsets.US_ASCII)));
        }
        i9 = 0;
        byte b6 = bArr[c];
        if (b6 >= 48 && b6 <= 57) {
            int i10 = (b6 - 48) + i9;
            List list = zzk;
            if (i10 < list.size()) {
                return (zzbcf) list.get(i10);
            }
        }
        return zzc.zzh("Unknown code ".concat(new String(bArr, StandardCharsets.US_ASCII)));
    }

    public static zzbcf zze(int i9) {
        if (i9 >= 0) {
            List list = zzk;
            if (i9 < list.size()) {
                return (zzbcf) list.get(i9);
            }
        }
        return zzc.zzh("Unknown code " + i9);
    }

    public static zzbcf zzf(Throwable th) {
        y.l(th, "t");
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            if (cause instanceof zzbcg) {
                return ((zzbcg) cause).zzb();
            }
            if (cause instanceof zzbci) {
                return ((zzbci) cause).zzb();
            }
        }
        return zzc.zzg(th);
    }

    public static String zzi(zzbcf zzbcfVar) {
        String str = zzbcfVar.zzn;
        zzbcb zzbcbVar = zzbcfVar.zzm;
        return str == null ? zzbcbVar.toString() : a.e(String.valueOf(zzbcbVar), ": ", str);
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.b(this.zzm.name(), CommandMessage.CODE);
        dVarE.b(this.zzn, Message.DESCRIPTION);
        Throwable th = this.zzo;
        Object string = th;
        if (th != null) {
            Object obj = f0.f6026a;
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            string = stringWriter.toString();
        }
        dVarE.b(string, "cause");
        return dVarE.toString();
    }

    public final zzbcb zzb() {
        return this.zzm;
    }

    public final zzbcf zzd(String str) {
        if (str == null) {
            return this;
        }
        String str2 = this.zzn;
        return str2 == null ? new zzbcf(this.zzm, str, this.zzo) : new zzbcf(this.zzm, a.e(str2, "\n", str), this.zzo);
    }

    public final zzbcf zzg(Throwable th) {
        return Objects.equals(this.zzo, th) ? this : new zzbcf(this.zzm, this.zzn, th);
    }

    public final zzbcf zzh(String str) {
        return Objects.equals(this.zzn, str) ? this : new zzbcf(this.zzm, str, this.zzo);
    }

    @Nullable
    public final String zzj() {
        return this.zzn;
    }

    @Nullable
    public final Throwable zzk() {
        return this.zzo;
    }

    public final boolean zzm() {
        return zzbcb.OK == this.zzm;
    }
}
