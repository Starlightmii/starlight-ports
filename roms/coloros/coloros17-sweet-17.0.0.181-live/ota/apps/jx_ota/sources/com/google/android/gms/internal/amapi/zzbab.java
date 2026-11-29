package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import com.heytap.mcssdk.mode.Message;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class zzbab {
    private static zzbab zza;
    private final Object zzb = new Object();
    private final Set zzc = new HashSet();
    private zzbaa[] zzd = new zzbaa[5];
    private int zze;

    public static synchronized zzbab zzc() {
        try {
            if (zza == null) {
                zza = new zzbab();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }

    private final void zze() {
        zzbaa[] zzbaaVarArr = this.zzd;
        this.zzd = (zzbaa[]) Arrays.copyOf(zzbaaVarArr, zzbaaVarArr.length + 5);
    }

    public final zzazh zza(String str, String str2, String str3, List list, List list2, boolean z10) {
        zzazh zzazhVar;
        y.f("missing metric name", !y.C(str));
        y.l(str2, Message.DESCRIPTION);
        y.l(str3, "unit");
        y.l(list, "requiredLabelKeys");
        y.l(list2, "optionalLabelKeys");
        synchronized (this.zzb) {
            try {
                Set set = this.zzc;
                if (set.contains(str)) {
                    throw new IllegalStateException("Metric with name " + str + " already exists");
                }
                int i9 = this.zze;
                if (i9 + 1 == this.zzd.length) {
                    zze();
                }
                zzazhVar = new zzazh(i9, str, str2, str3, list, list2, false);
                this.zzd[i9] = zzazhVar;
                set.add(str);
                this.zze++;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzazhVar;
    }

    public final zzazi zzb(String str, String str2, String str3, List list, List list2, boolean z10) {
        zzazi zzaziVar;
        y.f("missing metric name", !y.C("grpc.subchannel.open_connections"));
        y.l(list, "requiredLabelKeys");
        y.l(list2, "optionalLabelKeys");
        synchronized (this.zzb) {
            try {
                Set set = this.zzc;
                if (set.contains("grpc.subchannel.open_connections")) {
                    throw new IllegalStateException("Metric with name grpc.subchannel.open_connections already exists");
                }
                int i9 = this.zze;
                if (i9 + 1 == this.zzd.length) {
                    zze();
                }
                zzaziVar = new zzazi(i9, "grpc.subchannel.open_connections", "EXPERIMENTAL. Number of open connections.", "{connection}", list, list2, false);
                this.zzd[i9] = zzaziVar;
                set.add("grpc.subchannel.open_connections");
                this.zze++;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzaziVar;
    }

    public final List zzd() {
        List listUnmodifiableList;
        synchronized (this.zzb) {
            listUnmodifiableList = Collections.unmodifiableList(Arrays.asList((zzbaa[]) Arrays.copyOfRange(this.zzd, 0, this.zze)));
        }
        return listUnmodifiableList;
    }
}
