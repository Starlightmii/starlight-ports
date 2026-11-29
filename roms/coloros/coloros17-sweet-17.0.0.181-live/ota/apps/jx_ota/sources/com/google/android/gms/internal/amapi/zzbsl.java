package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class zzbsl extends zzbbh {
    private static final Logger zzl = Logger.getLogger(zzbsl.class.getName());
    private static final zzbom zzm = zzbsz.zzc(zzblf.zzk);
    private static final zzaxk zzn = new zzbsj(null);
    private static final zzaxc zzo = zzaxc.zzb();
    private static final zzawf zzp = zzawf.zza();
    private static final long zzq = TimeUnit.SECONDS.toMillis(120);
    private final zzbde zzu;
    final zzblk zza = new zzblk();
    final List zzb = new ArrayList();
    final List zzc = new ArrayList();
    private final List zzr = new ArrayList();
    final List zzd = new ArrayList();
    final zzaxk zze = zzn;
    final zzbom zzf = zzm;
    final zzaxc zzg = zzo;
    final zzawf zzh = zzp;
    final long zzi = zzq;
    final zzawx zzj = zzawz.zzc();
    private boolean zzs = true;
    private boolean zzt = true;
    final zzaxt zzk = zzaxt.zzb();

    public zzbsl(zzbde zzbdeVar) {
        y.l(zzbdeVar, "clientTransportServersBuilder");
        this.zzu = zzbdeVar;
        zzaxy.zzb(this);
    }

    @Override // com.google.android.gms.internal.amapi.zzbbh
    public final zzbbg zza() {
        zzbbr zzbbrVar;
        zzbok zzbokVar = new zzbok(this.zzd, zzbab.zzc());
        zzaxy.zzc();
        ArrayList arrayList = new ArrayList();
        zzbbr zzbbrVar2 = null;
        if (this.zzs) {
            try {
                Class cls = Boolean.TYPE;
                Method declaredMethod = zzbhc.class.getDeclaredMethod("getServerStreamTracerFactory", cls, cls, cls);
                Boolean bool = Boolean.TRUE;
                zzbbrVar = (zzbbr) declaredMethod.invoke(null, bool, bool, Boolean.FALSE);
            } catch (ClassNotFoundException e3) {
                zzl.logp(Level.FINE, "io.grpc.internal.ServerImplBuilder", "getTracerFactories", "Unable to apply census stats", (Throwable) e3);
                zzbbrVar = null;
            } catch (IllegalAccessException e10) {
                zzl.logp(Level.FINE, "io.grpc.internal.ServerImplBuilder", "getTracerFactories", "Unable to apply census stats", (Throwable) e10);
                zzbbrVar = null;
            } catch (NoSuchMethodException e11) {
                zzl.logp(Level.FINE, "io.grpc.internal.ServerImplBuilder", "getTracerFactories", "Unable to apply census stats", (Throwable) e11);
                zzbbrVar = null;
            } catch (InvocationTargetException e12) {
                zzl.logp(Level.FINE, "io.grpc.internal.ServerImplBuilder", "getTracerFactories", "Unable to apply census stats", (Throwable) e12);
                zzbbrVar = null;
            }
            if (zzbbrVar != null) {
                arrayList.add(zzbbrVar);
            }
        }
        if (this.zzt) {
            try {
                zzbbrVar2 = (zzbbr) zzbhd.class.getDeclaredMethod("getServerStreamTracerFactory", null).invoke(null, null);
            } catch (ClassNotFoundException e13) {
                zzl.logp(Level.FINE, "io.grpc.internal.ServerImplBuilder", "getTracerFactories", "Unable to apply census stats", (Throwable) e13);
            } catch (IllegalAccessException e14) {
                zzl.logp(Level.FINE, "io.grpc.internal.ServerImplBuilder", "getTracerFactories", "Unable to apply census stats", (Throwable) e14);
            } catch (NoSuchMethodException e15) {
                zzl.logp(Level.FINE, "io.grpc.internal.ServerImplBuilder", "getTracerFactories", "Unable to apply census stats", (Throwable) e15);
            } catch (InvocationTargetException e16) {
                zzl.logp(Level.FINE, "io.grpc.internal.ServerImplBuilder", "getTracerFactories", "Unable to apply census stats", (Throwable) e16);
            }
            if (zzbbrVar2 != null) {
                arrayList.add(zzbbrVar2);
            }
        }
        zzbde zzbdeVar = this.zzu;
        arrayList.addAll(this.zzr);
        arrayList.trimToSize();
        return new zzbsi(this, zzbdf.zzg(zzbdeVar.zza, zzbdeVar.zzb, Collections.unmodifiableList(arrayList), zzbokVar), zzawu.zzb);
    }

    public final zzbom zzb() {
        return this.zzf;
    }

    public final zzbsl zzc(zzavh zzavhVar) {
        y.l(zzavhVar, "bindableService");
        zzbbq zzbbqVarZzb = zzavhVar.zzb();
        y.l(zzbbqVarZzb, "service");
        this.zza.zza(zzbbqVarZzb);
        return this;
    }

    public final zzbsl zze(zzbbl zzbblVar) {
        y.l(zzbblVar, "interceptor");
        this.zzc.add(zzbblVar);
        return this;
    }

    public final void zzf(boolean z10) {
        this.zzs = false;
    }

    public final void zzg(boolean z10) {
        this.zzt = false;
    }
}
