package com.google.android.gms.internal.amapi;

import androidx.view.e;
import dc.a;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class zzakv {
    private final String zza;
    private final Class zzb;
    private final boolean zzc;
    private final boolean zzd;
    private final long zze;

    public zzakv(String str, Class cls, boolean z10) {
        this(str, cls, z10, true);
    }

    public static zzakv zzd(String str, Class cls) {
        return new zzakv(str, cls, false, false);
    }

    public final String toString() {
        Class cls = this.zzb;
        String name = getClass().getName();
        return a.i(e.u(name, "/"), this.zza, "[", cls.getName(), "]");
    }

    public void zza(Iterator it, zzaku zzakuVar) {
        while (it.hasNext()) {
            zzb(it.next(), zzakuVar);
        }
    }

    public void zzb(Object obj, zzaku zzakuVar) {
        zzakuVar.zza(this.zza, obj);
    }

    public final long zzc() {
        return this.zze;
    }

    public final Object zze(Object obj) {
        return this.zzb.cast(obj);
    }

    public final String zzf() {
        return this.zza;
    }

    public final void zzg(Object obj, zzaku zzakuVar) {
        if (!this.zzd || zzamq.zza() <= 20) {
            zzb(obj, zzakuVar);
        } else {
            zzakuVar.zza(this.zza, obj);
        }
    }

    public final void zzh(Iterator it, zzaku zzakuVar) {
        zzaog.zzd(this.zzc, "non repeating key");
        if (!this.zzd || zzamq.zza() <= 20) {
            zza(it, zzakuVar);
        } else {
            while (it.hasNext()) {
                zzakuVar.zza(this.zza, it.next());
            }
        }
    }

    public final boolean zzi() {
        return this.zzc;
    }

    private zzakv(String str, Class cls, boolean z10, boolean z11) {
        zzaog.zzb(str);
        this.zza = str;
        this.zzb = cls;
        this.zzc = z10;
        this.zzd = z11;
        int iIdentityHashCode = System.identityHashCode(this);
        long j2 = 0;
        for (int i9 = 0; i9 < 5; i9++) {
            j2 |= 1 << (iIdentityHashCode & 63);
            iIdentityHashCode >>>= 6;
        }
        this.zze = j2;
    }
}
