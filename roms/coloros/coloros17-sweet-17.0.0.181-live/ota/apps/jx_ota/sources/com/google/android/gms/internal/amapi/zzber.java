package com.google.android.gms.internal.amapi;

import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.TransactionTooLargeException;
import androidx.view.e;
import com.google.common.base.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes.dex */
@ThreadSafe
public abstract class zzber implements IBinder.DeathRecipient {
    protected zzavg zze;

    @Nullable
    protected zzbcf zzf;
    private final zzbom zzh;
    private final ScheduledExecutorService zzi;
    private final zzayd zzj;

    @Nullable
    private zzbgc zzn;
    private long zzp;
    private long zzq;
    private static final Logger zzg = Logger.getLogger(zzber.class.getName());
    public static final zzave zza = zzave.zza("internal:remote-uid");
    public static final zzave zzb = zzave.zza("internal:server-authority");
    public static final zzave zzc = zzave.zza("internal:inbound-parcelable-policy");
    private final LinkedHashSet zzl = new LinkedHashSet();
    private final List zzm = new ArrayList();
    private int zzr = 1;
    private final zzbfu zzk = new zzbfu(new zzbft() { // from class: com.google.android.gms.internal.amapi.zzbep
        @Override // com.google.android.gms.internal.amapi.zzbft
        public final boolean zza(int i9, Parcel parcel) {
            return this.zza.zzD(i9, parcel);
        }
    });
    protected final ConcurrentHashMap zzd = new ConcurrentHashMap();
    private final zzbfc zzo = new zzbfc(131072);

    public zzber(zzbom zzbomVar, zzavg zzavgVar, zzbfy zzbfyVar, zzayd zzaydVar) {
        this.zzh = zzbomVar;
        this.zze = zzavgVar;
        this.zzj = zzaydVar;
        this.zzi = (ScheduledExecutorService) zzbomVar.zza();
    }

    private static zzbcf zza(RemoteException remoteException) {
        return ((remoteException instanceof DeadObjectException) || (remoteException instanceof TransactionTooLargeException)) ? zzbcf.zzj.zzg(remoteException) : zzbcf.zzi.zzg(remoteException);
    }

    private final void zzd() {
        zzbgc zzbgcVar = this.zzn;
        if (zzbgcVar != null) {
            try {
                zzbgcVar.zza.unlinkToDeath(this, 0);
            } catch (NoSuchElementException unused) {
            }
            try {
                zzbgh zzbghVarZzc = zzbgh.zzc();
                try {
                    zzbghVarZzc.zza().writeInt(0);
                    this.zzn.zza(2, zzbghVarZzc);
                    zzbghVarZzc.close();
                } catch (Throwable th) {
                    try {
                        zzbghVarZzc.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (RemoteException unused2) {
            }
        }
    }

    private boolean zze(int i9, Parcel parcel) {
        if (i9 >= 1001) {
            int iDataSize = parcel.dataSize();
            ConcurrentHashMap concurrentHashMap = this.zzd;
            Integer numValueOf = Integer.valueOf(i9);
            zzbfi zzbfiVarZzan = (zzbfi) concurrentHashMap.get(numValueOf);
            if (zzbfiVarZzan == null) {
                synchronized (this) {
                    try {
                        if (!zzF() && (zzbfiVarZzan = zzan(i9)) != null) {
                            zzbfi zzbfiVar = (zzbfi) this.zzd.put(numValueOf, zzbfiVarZzan);
                            y.G(zzbfiVar == null, "impossible appearance of %s", zzbfiVar);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (zzbfiVarZzan != null) {
                zzbfiVarZzan.zzk(parcel);
            }
            long j2 = this.zzp + ((long) iDataSize);
            this.zzp = j2;
            if (j2 - this.zzq > 16384) {
                synchronized (this) {
                    zzbgc zzbgcVar = this.zzn;
                    zzbgcVar.getClass();
                    long j3 = this.zzp;
                    try {
                        zzbgh zzbghVarZzc = zzbgh.zzc();
                        try {
                            zzbghVarZzc.zza().writeLong(j3);
                            zzbgcVar.zza(3, zzbghVarZzc);
                            zzbghVarZzc.close();
                        } catch (Throwable th2) {
                            try {
                                zzbghVarZzc.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (RemoteException e3) {
                        zzB(zza(e3), true);
                    }
                }
                this.zzq = this.zzp;
            }
            return true;
        }
        synchronized (this) {
            try {
                if (i9 == 1) {
                    zzn(parcel);
                } else if (i9 == 2) {
                    zzB(zzbcf.zzj.zzh("transport shutdown by peer"), true);
                } else if (i9 != 3) {
                    if (i9 == 4) {
                        int i10 = parcel.readInt();
                        if (this.zzr == 3) {
                            try {
                                zzbgh zzbghVarZzc2 = zzbgh.zzc();
                                try {
                                    zzbghVarZzc2.zza().writeInt(i10);
                                    this.zzn.zza(5, zzbghVarZzc2);
                                    zzbghVarZzc2.close();
                                } catch (Throwable th4) {
                                    try {
                                        zzbghVarZzc2.close();
                                    } catch (Throwable th5) {
                                        th4.addSuppressed(th5);
                                    }
                                    throw th4;
                                }
                            } catch (RemoteException unused) {
                            }
                        }
                    } else {
                        if (i9 != 5) {
                            return false;
                        }
                        zzm(parcel);
                    }
                } else if (this.zzo.zza(parcel.readLong())) {
                    zzg.logp(Level.FINE, "io.grpc.binder.internal.BinderTransport", "handleAcknowledgedBytes", "handleAcknowledgedBytes: Transmit Window No-Longer Full. Unblock calls: ".concat(toString()));
                    LinkedHashSet linkedHashSet = this.zzl;
                    ConcurrentHashMap concurrentHashMap2 = this.zzd;
                    linkedHashSet.addAll(concurrentHashMap2.keySet());
                    Iterator it = linkedHashSet.iterator();
                    while (zzE() && it.hasNext()) {
                        zzbfi zzbfiVar2 = (zzbfi) concurrentHashMap2.get(it.next());
                        it.remove();
                        if (zzbfiVar2 != null) {
                            zzbfiVar2.zzn();
                        }
                    }
                }
                return true;
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final synchronized void binderDied() {
        zzB(zzbcf.zzj.zzh("Peer process crashed, exited or was killed (binderDied)"), true);
    }

    public final void zzA(int i9, zzbgh zzbghVar) throws zzbcg {
        int iDataSize = zzbghVar.zza().dataSize();
        try {
            this.zzn.zza(i9, zzbghVar);
            if (this.zzo.zzc(iDataSize)) {
                zzg.logp(Level.FINE, "io.grpc.binder.internal.BinderTransport", "sendTransaction", "transmit window now full ".concat(toString()));
            }
        } catch (RemoteException e3) {
            throw new zzbcg(zza(e3), null);
        }
    }

    public final void zzB(final zzbcf zzbcfVar, boolean z10) {
        if (!zzF()) {
            this.zzf = zzbcfVar;
            zzH(4);
            zzo(zzbcfVar);
        }
        if (zzI(5)) {
            return;
        }
        if (z10 || this.zzd.isEmpty()) {
            this.zzk.zzb(null);
            zzH(5);
            zzd();
            ConcurrentHashMap concurrentHashMap = this.zzd;
            final ArrayList arrayList = new ArrayList(concurrentHashMap.values());
            concurrentHashMap.clear();
            List list = this.zzm;
            final ArrayList arrayList2 = new ArrayList(list);
            list.clear();
            this.zzi.execute(new Runnable() { // from class: com.google.android.gms.internal.amapi.zzbeq
                @Override // java.lang.Runnable
                public final void run() {
                    zzbcf zzbcfVar2 = zzbcfVar;
                    ArrayList arrayList3 = arrayList;
                    int size = arrayList3.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        zzbfi zzbfiVar = (zzbfi) arrayList3.get(i9);
                        synchronized (zzbfiVar) {
                            zzbfiVar.zzh(zzbcfVar2);
                        }
                    }
                    ArrayList arrayList4 = arrayList2;
                    int size2 = arrayList4.size();
                    for (int i10 = 0; i10 < size2; i10++) {
                        ((Future) arrayList4.get(i10)).cancel(false);
                    }
                    zzber zzberVar = this.zza;
                    synchronized (zzberVar) {
                        zzberVar.zzp();
                    }
                    zzberVar.zzq();
                }
            });
        }
    }

    public final void zzC(int i9) {
        ConcurrentHashMap concurrentHashMap = this.zzd;
        if (concurrentHashMap.remove(Integer.valueOf(i9)) == null || !concurrentHashMap.isEmpty()) {
            return;
        }
        this.zzi.execute(new Runnable() { // from class: com.google.android.gms.internal.amapi.zzbeo
            @Override // java.lang.Runnable
            public final void run() {
                zzber zzberVar = this.zza;
                synchronized (zzberVar) {
                    try {
                        if (zzberVar.zzI(4)) {
                            zzberVar.zzB(zzberVar.zzf, true);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    public final boolean zzD(int i9, Parcel parcel) {
        try {
            return zze(i9, parcel);
        } catch (RuntimeException e3) {
            zzg.logp(Level.SEVERE, "io.grpc.binder.internal.BinderTransport", "handleTransaction", e.f(i9, "Terminating transport for uncaught Exception in transaction "), (Throwable) e3);
            synchronized (this) {
                zzB(zzbcf.zzi.zzg(e3), true);
                return false;
            }
        }
    }

    public final boolean zzE() {
        return !this.zzo.zzb();
    }

    public final boolean zzF() {
        return zzI(4) || zzI(5);
    }

    public final boolean zzG(zzbgc zzbgcVar) {
        this.zzn = zzbgcVar;
        try {
            zzbgcVar.zza.linkToDeath(this, 0);
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }

    public final void zzH(int i9) {
        int i10 = this.zzr;
        int i11 = i9 - 1;
        if (i11 == 1) {
            y.q(i10 == 1);
        } else if (i11 == 2) {
            y.q(i10 == 1 || i10 == 2);
        } else if (i11 != 3) {
            y.q(i10 == 4);
        } else {
            y.q(i10 == 1 || i10 == 2 || i10 == 3);
        }
        this.zzr = i9;
    }

    public final boolean zzI(int i9) {
        return this.zzr == i9;
    }

    @Nullable
    public zzbfi zzan(int i9) {
        return null;
    }

    public final zzayd zzc() {
        return this.zzj;
    }

    public void zzm(Parcel parcel) {
    }

    public void zzn(Parcel parcel) {
    }

    public abstract void zzo(zzbcf zzbcfVar);

    public abstract void zzp();

    public void zzq() {
        this.zzh.zzb(this.zzi);
    }

    public void zzs(zzbfi zzbfiVar) {
        zzC(zzbfiVar.zzc);
    }

    public final synchronized zzavg zzt() {
        return this.zze;
    }

    public final Future zzu(Future future) {
        this.zzm.add(future);
        return future;
    }

    public final ScheduledExecutorService zzv() {
        return this.zzi;
    }

    public final void zzw(int i9) {
        zzbfu zzbfuVar = this.zzk;
        zzbft zzbftVarZza = zzbfuVar.zza();
        if (zzbftVarZza != null) {
            zzbfuVar.zzb(new zzbgz(i9, Logger.getLogger(zzbha.class.getName()), zzbftVarZza));
        }
    }

    public final void zzx(int i9, zzbcf zzbcfVar) {
        try {
            zzbgh zzbghVarZzc = zzbgh.zzc();
            try {
                zzbghVarZzc.zza().writeInt(0);
                zzbha.zzc(zzbghVarZzc.zza(), zzbha.zza(zzbghVarZzc.zza(), zzbcfVar) | 8);
                zzA(i9, zzbghVarZzc);
                zzbghVarZzc.close();
            } catch (Throwable th) {
                try {
                    zzbghVarZzc.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (zzbcg e3) {
            zzg.logp(Level.FINER, "io.grpc.binder.internal.BinderTransport", "sendOutOfBandClose", "Failed sending oob close transaction", (Throwable) e3);
        }
    }

    public final void zzy() {
        zzbgc zzbgcVar = this.zzn;
        zzbgcVar.getClass();
        zzz(zzbgcVar);
    }

    public final void zzz(zzbgc zzbgcVar) {
        try {
            zzbgh zzbghVarZzc = zzbgh.zzc();
            try {
                zzbghVarZzc.zza().writeInt(1);
                zzbghVarZzc.zza().writeStrongBinder(this.zzk);
                zzbgcVar.zza(1, zzbghVarZzc);
                zzbghVarZzc.close();
            } catch (Throwable th) {
                try {
                    zzbghVarZzc.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (RemoteException e3) {
            zzB(zza(e3), true);
        }
    }
}
