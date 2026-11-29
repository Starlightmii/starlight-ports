package com.google.android.gms.internal.amapi;

import com.google.common.base.o;
import com.google.common.base.y;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.u6;
import java.net.SocketAddress;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class zzbpb extends zzazb {
    static final boolean zzf;
    public static final /* synthetic */ int zzg = 0;
    private static final Logger zzh = Logger.getLogger(zzbpb.class.getName());
    private final boolean zzi;
    private final zzayr zzj;
    private final Map zzk;
    private final zzbou zzl;
    private int zzm;
    private boolean zzn;

    @Nullable
    private zzbcm zzo;
    private zzawi zzp;
    private zzawi zzq;
    private boolean zzr;

    @Nullable
    private zzbcm zzs;
    private final boolean zzt;
    private zzbkm zzu;

    static {
        Charset charset = zzblf.zza;
        zzf = zzayb.zza("GRPC_EXPERIMENTAL_PF_WEIGHTED_SHUFFLING", true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public zzbpb(zzayr zzayrVar) {
        boolean z10;
        if (zzo()) {
            z10 = false;
        } else {
            int i9 = zzbpi.zzb;
            Charset charset = zzblf.zza;
            if (zzayb.zza("GRPC_PF_USE_HAPPY_EYEBALLS", false)) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        this.zzi = z10;
        this.zzk = new HashMap();
        this.zzl = new zzbou(ImmutableList.of(), z10);
        this.zzm = 0;
        this.zzn = true;
        this.zzo = null;
        zzawi zzawiVar = zzawi.IDLE;
        this.zzp = zzawiVar;
        this.zzq = zzawiVar;
        this.zzr = true;
        this.zzs = null;
        this.zzt = zzo();
        y.l(zzayrVar, "helper");
        this.zzj = zzayrVar;
    }

    public static List zzg(List list, Random random) {
        if (!zzf) {
            ArrayList arrayList = new ArrayList(list);
            Collections.shuffle(arrayList, random);
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzaxd zzaxdVar = (zzaxd) it.next();
            Long l4 = (Long) zzaxdVar.zza().zzc(zzaya.zza);
            if (l4 == null) {
                l4 = 1L;
            }
            arrayList2.add(new zzboz(zzaxdVar, Math.pow(random.nextDouble(), 1.0d / l4.longValue())));
        }
        Collections.sort(arrayList2, Collections.reverseOrder());
        return u6.j0(arrayList2, new o() { // from class: com.google.android.gms.internal.amapi.zzbop
            @Override // com.google.common.base.o
            public final Object apply(Object obj) {
                int i9 = zzbpb.zzg;
                return ((zzboz) obj).zza;
            }
        });
    }

    public static /* synthetic */ void zzj(zzbpb zzbpbVar, zzboy zzboyVar, zzawj zzawjVar) {
        zzawi zzawiVarZza = zzawjVar.zza();
        SocketAddress socketAddressZzv = zzv(zzboyVar.zza);
        Map map = zzbpbVar.zzk;
        if (zzboyVar == map.get(socketAddressZzv) && zzawiVarZza != zzawi.SHUTDOWN) {
            zzawi zzawiVar = zzawi.IDLE;
            if (zzawiVarZza == zzawiVar && zzboyVar.zzb == zzawi.READY) {
                zzbpbVar.zzj.zzd();
            }
            zzboy.zzh(zzboyVar, zzawiVarZza);
            zzawi zzawiVar2 = zzbpbVar.zzp;
            zzawi zzawiVar3 = zzawi.TRANSIENT_FAILURE;
            if (zzawiVar2 == zzawiVar3 || zzbpbVar.zzq == zzawiVar3) {
                if (zzawiVarZza == zzawi.CONNECTING) {
                    return;
                }
                if (zzawiVarZza == zzawiVar) {
                    zzbpbVar.zzc();
                    return;
                }
            }
            int iOrdinal = zzawiVarZza.ordinal();
            if (iOrdinal == 0) {
                zzawi zzawiVar4 = zzawi.CONNECTING;
                zzbpbVar.zzp = zzawiVar4;
                zzbpbVar.zzs(zzawiVar4, new zzayq(zzayt.zzc()));
                return;
            }
            if (iOrdinal == 1) {
                zzbcm zzbcmVar = zzbpbVar.zzs;
                if (zzbcmVar != null) {
                    zzbcmVar.zza();
                    zzbpbVar.zzs = null;
                }
                zzbpbVar.zzu = null;
                zzbpbVar.zzp();
                for (zzboy zzboyVar2 : map.values()) {
                    if (!zzboyVar2.zzf().equals(zzboyVar.zza)) {
                        zzboyVar2.zzf().zzc();
                    }
                }
                map.clear();
                zzawi zzawiVar5 = zzawi.READY;
                zzboy.zzh(zzboyVar, zzawiVar5);
                map.put(zzv(zzboyVar.zza), zzboyVar);
                zzbpbVar.zzl.zzi(zzv(zzboyVar.zza));
                zzbpbVar.zzp = zzawiVar5;
                zzbpbVar.zzt(zzboyVar);
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new IllegalArgumentException("Unsupported state:".concat(String.valueOf(zzawiVarZza)));
                }
                zzbpbVar.zzl.zze();
                zzbpbVar.zzp = zzawiVar;
                zzbpbVar.zzs(zzawiVar, new zzbox(zzbpbVar, zzbpbVar));
                return;
            }
            zzbou zzbouVar = zzbpbVar.zzl;
            if (zzbouVar.zzh() && map.get(zzbouVar.zzc()) == zzboyVar) {
                if (zzbouVar.zzg()) {
                    zzbpbVar.zzp();
                    zzbpbVar.zzc();
                } else if (map.size() >= zzbouVar.zza()) {
                    zzbpbVar.zzq();
                } else {
                    zzbouVar.zze();
                    zzbpbVar.zzc();
                }
            }
            if (map.size() >= zzbouVar.zza()) {
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    if (!((zzboy) it.next()).zzi()) {
                        return;
                    }
                }
                zzbpbVar.zzp = zzawiVar3;
                zzbpbVar.zzs(zzawiVar3, new zzayq(zzayt.zzb(zzawjVar.zzd())));
                int i9 = zzbpbVar.zzm + 1;
                zzbpbVar.zzm = i9;
                if (i9 >= zzbouVar.zza() || zzbpbVar.zzn) {
                    zzbpbVar.zzn = false;
                    zzbpbVar.zzm = 0;
                    zzbpbVar.zzj.zzd();
                }
            }
        }
    }

    public static boolean zzo() {
        Charset charset = zzblf.zza;
        return zzayb.zza("GRPC_SERIALIZE_RETRIES", false);
    }

    private final void zzp() {
        zzbcm zzbcmVar = this.zzo;
        if (zzbcmVar != null) {
            zzbcmVar.zza();
            this.zzo = null;
        }
    }

    private final void zzq() {
        if (this.zzt && this.zzs == null) {
            if (this.zzu == null) {
                this.zzu = new zzbkm();
            }
            long jZza = this.zzu.zza();
            zzayr zzayrVar = this.zzj;
            this.zzs = zzayrVar.zzb().zza(new zzboq(this), jZza, TimeUnit.NANOSECONDS, zzayrVar.zzc());
        }
    }

    private final void zzr() {
        if (this.zzi) {
            zzbcm zzbcmVar = this.zzo;
            if (zzbcmVar == null || !zzbcmVar.zzb()) {
                zzayr zzayrVar = this.zzj;
                this.zzo = zzayrVar.zzb().zza(new zzbor(this), 250L, TimeUnit.MILLISECONDS, zzayrVar.zzc());
            }
        }
    }

    private final void zzs(zzawi zzawiVar, zzayy zzayyVar) {
        if (zzawiVar == this.zzq && (zzawiVar == zzawi.IDLE || zzawiVar == zzawi.CONNECTING)) {
            return;
        }
        this.zzq = zzawiVar;
        this.zzj.zze(zzawiVar, zzayyVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzt(zzboy zzboyVar) {
        zzawi zzawiVar = zzboyVar.zzb;
        zzawi zzawiVar2 = zzawi.READY;
        if (zzawiVar != zzawiVar2) {
            return;
        }
        if (this.zzr || zzboyVar.zzd.zza() == zzawiVar2) {
            zzs(zzawiVar2, new zzayq(zzayt.zzd(zzboyVar.zza, null)));
            return;
        }
        zzawi zzawiVarZza = zzboyVar.zzd.zza();
        zzawi zzawiVar3 = zzawi.TRANSIENT_FAILURE;
        if (zzawiVarZza == zzawiVar3) {
            zzs(zzawiVar3, new zzayq(zzayt.zzb(zzboyVar.zzd.zzd())));
        } else if (this.zzq != zzawiVar3) {
            zzs(zzboyVar.zzd.zza(), new zzayq(zzayt.zzc()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean zzu(ImmutableList immutableList) {
        Map map = this.zzk;
        HashSet<SocketAddress> hashSet = new HashSet(map.keySet());
        HashSet hashSet2 = new HashSet();
        int size = immutableList.size();
        for (int i9 = 0; i9 < size; i9++) {
            hashSet2.addAll(((zzaxd) immutableList.get(i9)).zzb());
        }
        for (SocketAddress socketAddress : hashSet) {
            if (!hashSet2.contains(socketAddress)) {
                ((zzboy) map.remove(socketAddress)).zzf().zzc();
            }
        }
        return hashSet.isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    private static final SocketAddress zzv(zzayx zzayxVar) {
        boolean z10;
        zzbns zzbnsVar = (zzbns) zzayxVar;
        zzbnsVar.zzj.zzd.zzd();
        y.p("not started", zzbnsVar.zzg);
        List list = zzbnsVar.zze;
        if (list != null) {
            z10 = list.size() == 1;
        }
        y.s(z10, "%s does not have exactly one group", list);
        return (SocketAddress) ((zzaxd) list.get(0)).zzb().get(0);
    }

    @Override // com.google.android.gms.internal.amapi.zzazb
    public final zzbcf zza(zzayw zzaywVar) {
        Boolean bool;
        if (this.zzp == zzawi.SHUTDOWN) {
            return zzbcf.zzg.zzh("Already shut down");
        }
        Boolean bool2 = (Boolean) zzaywVar.zza().zzc(zzazb.zze);
        this.zzr = bool2 == null || !bool2.booleanValue();
        List<zzaxd> listZze = zzaywVar.zze();
        if (listZze.isEmpty()) {
            zzbcf zzbcfVarZzh = zzbcf.zzj.zzh("NameResolver returned no usable address. addrs=" + String.valueOf(zzaywVar.zze()) + ", attrs=" + String.valueOf(zzaywVar.zza()));
            zzb(zzbcfVarZzh);
            return zzbcfVarZzh;
        }
        Iterator it = listZze.iterator();
        while (it.hasNext()) {
            if (((zzaxd) it.next()) == null) {
                zzbcf zzbcfVarZzh2 = zzbcf.zzj.zzh("NameResolver returned address list with null endpoint. addrs=" + String.valueOf(zzaywVar.zze()) + ", attrs=" + String.valueOf(zzaywVar.zza()));
                zzb(zzbcfVarZzh2);
                return zzbcfVarZzh2;
            }
        }
        this.zzn = true;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (zzaxd zzaxdVar : listZze) {
            ArrayList arrayList2 = new ArrayList();
            for (SocketAddress socketAddress : zzaxdVar.zzb()) {
                if (hashSet.add(socketAddress)) {
                    arrayList2.add(socketAddress);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(new zzaxd(arrayList2, zzaxdVar.zza()));
            }
        }
        List listZzg = arrayList;
        if ((zzaywVar.zzd() instanceof zzbov) && (bool = ((zzbov) zzaywVar.zzd()).zza) != null && bool.booleanValue()) {
            listZzg = arrayList;
            listZzg = arrayList;
            listZzg = zzg(arrayList, new Random());
        }
        listZzg = arrayList;
        listZzg = arrayList;
        listZzg = arrayList;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) listZzg);
        zzawi zzawiVar = this.zzp;
        zzawi zzawiVar2 = zzawi.READY;
        if (zzawiVar == zzawiVar2 || (zzawiVar == zzawi.CONNECTING && (!this.zzi || this.zzl.zzh()))) {
            zzbou zzbouVar = this.zzl;
            SocketAddress socketAddressZzc = zzbouVar.zzc();
            zzbouVar.zzf(immutableListCopyOf);
            if (zzbouVar.zzi(socketAddressZzc)) {
                ((zzboy) this.zzk.get(socketAddressZzc)).zzf().zze(zzbouVar.zzd());
                zzu(immutableListCopyOf);
                return zzbcf.zza;
            }
        } else {
            this.zzl.zzf(immutableListCopyOf);
        }
        if (zzu(immutableListCopyOf)) {
            zzawi zzawiVar3 = zzawi.CONNECTING;
            this.zzp = zzawiVar3;
            zzs(zzawiVar3, new zzayq(zzayt.zzc()));
        }
        zzawi zzawiVar4 = this.zzp;
        if (zzawiVar4 == zzawiVar2) {
            zzawi zzawiVar5 = zzawi.IDLE;
            this.zzp = zzawiVar5;
            zzs(zzawiVar5, new zzbox(this, this));
        } else if (zzawiVar4 == zzawi.CONNECTING || zzawiVar4 == zzawi.TRANSIENT_FAILURE) {
            zzp();
            zzc();
        }
        return zzbcf.zza;
    }

    @Override // com.google.android.gms.internal.amapi.zzazb
    public final void zzb(zzbcf zzbcfVar) {
        if (this.zzp == zzawi.SHUTDOWN) {
            return;
        }
        Map map = this.zzk;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((zzboy) it.next()).zzf().zzc();
        }
        map.clear();
        this.zzl.zzf(ImmutableList.of());
        zzawi zzawiVar = zzawi.TRANSIENT_FAILURE;
        this.zzp = zzawiVar;
        zzs(zzawiVar, new zzayq(zzayt.zzb(zzbcfVar)));
    }

    @Override // com.google.android.gms.internal.amapi.zzazb
    public final void zzc() {
        zzbou zzbouVar = this.zzl;
        if (zzbouVar.zzh() && this.zzp != zzawi.SHUTDOWN && this.zzs == null) {
            Map map = this.zzk;
            SocketAddress socketAddressZzc = zzbouVar.zzc();
            zzboy zzboyVar = (zzboy) map.get(socketAddressZzc);
            if (zzboyVar == null) {
                zzavg zzavgVarZzb = zzbouVar.zzb();
                zzbos zzbosVar = new zzbos(this, null);
                zzayr zzayrVar = this.zzj;
                zzaym zzaymVarZzb = zzayo.zzb();
                zzaymVarZzb.zzb(u6.M(new zzaxd(Collections.singletonList(socketAddressZzc), zzavgVarZzb)));
                zzaymVarZzb.zza(zzazb.zzb, zzbosVar);
                zzaymVarZzb.zza(zzazb.zzc, Boolean.valueOf(this.zzt));
                zzayx zzayxVarZza = zzayrVar.zza(zzaymVarZzb.zzc());
                final zzboy zzboyVar2 = new zzboy(zzayxVarZza, zzawi.IDLE);
                zzbosVar.zzb = zzboyVar2;
                map.put(socketAddressZzc, zzboyVar2);
                zzavg zzavgVarZza = ((zzbns) zzayxVarZza).zza.zza();
                if (this.zzr || zzavgVarZza.zzc(zzazb.zzd) == null) {
                    zzboyVar2.zzd = zzawj.zzb(zzawi.READY);
                }
                zzayxVarZza.zzd(new zzayz() { // from class: com.google.android.gms.internal.amapi.zzboo
                    @Override // com.google.android.gms.internal.amapi.zzayz
                    public final void zza(zzawj zzawjVar) {
                        zzbpb.zzj(this.zza, zzboyVar2, zzawjVar);
                    }
                });
                zzboyVar = zzboyVar2;
            }
            int iOrdinal = zzboyVar.zzc().ordinal();
            if (iOrdinal == 0) {
                zzr();
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    return;
                }
                zzboyVar.zza.zzb();
                zzboy.zzh(zzboyVar, zzawi.CONNECTING);
                zzr();
                return;
            }
            if (!this.zzt) {
                zzbouVar.zzg();
                zzc();
            } else if (!zzbouVar.zzh()) {
                zzq();
            } else {
                zzboyVar.zza.zzb();
                zzboy.zzh(zzboyVar, zzawi.CONNECTING);
            }
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzazb
    public final void zzd() {
        Map map = this.zzk;
        zzh.logp(Level.FINE, "io.grpc.internal.PickFirstLeafLoadBalancer", "shutdown", "Shutting down, currently have {} subchannels created", Integer.valueOf(map.size()));
        zzawi zzawiVar = zzawi.SHUTDOWN;
        this.zzp = zzawiVar;
        this.zzq = zzawiVar;
        zzp();
        zzbcm zzbcmVar = this.zzs;
        if (zzbcmVar != null) {
            zzbcmVar.zza();
            this.zzs = null;
        }
        this.zzu = null;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((zzboy) it.next()).zzf().zzc();
        }
        map.clear();
    }
}
