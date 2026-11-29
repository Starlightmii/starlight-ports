package com.google.android.gms.internal.amapi;

import com.google.common.base.VerifyException;
import com.google.common.base.d0;
import com.google.common.base.y;
import com.heytap.backup.sdk.common.utils.Constants;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzbkj extends zzbaq {
    static final boolean zzb;
    static final boolean zzc;
    protected static final boolean zzd;
    private static final Logger zzh;
    private static final Set zzi;
    private static final String zzj;
    private static final String zzk;
    private static final String zzl;
    private static final zzbki zzm;
    private static String zzn;
    private boolean zzA;
    private zzbal zzB;
    final zzbbe zze;
    protected boolean zzg;
    private final String zzq;
    private final String zzr;
    private final int zzs;
    private final zzbom zzt;
    private final long zzu;
    private final zzbco zzv;
    private final zzbao zzw;
    private final d0 zzx;
    private boolean zzy;
    private Executor zzz;
    private final Random zzo = new Random();
    protected volatile zzbkb zzf = zzbkc.INSTANCE;
    private final AtomicReference zzp = new AtomicReference();

    static {
        Logger logger = Logger.getLogger(zzbkj.class.getName());
        zzh = logger;
        zzi = Collections.unmodifiableSet(new HashSet(Arrays.asList("clientLanguage", "percentage", "clientHostname", "serviceConfig")));
        String property = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi", "true");
        zzj = property;
        String property2 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi_localhost", "false");
        zzk = property2;
        String property3 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_service_config", "false");
        zzl = property3;
        zzb = Boolean.parseBoolean(property);
        zzc = Boolean.parseBoolean(property2);
        zzd = Boolean.parseBoolean(property3);
        zzbki zzbkiVar = null;
        try {
            try {
                try {
                    zzbki zzbkiVar2 = (zzbki) Class.forName("io.grpc.internal.JndiResourceResolverFactory", true, zzbkj.class.getClassLoader()).asSubclass(zzbki.class).getConstructor(null).newInstance(null);
                    if (zzbkiVar2.zzb() != null) {
                        logger.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "JndiResourceResolverFactory not available, skipping.", zzbkiVar2.zzb());
                    } else {
                        zzbkiVar = zzbkiVar2;
                    }
                } catch (Exception e3) {
                    zzh.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "Can't construct JndiResourceResolverFactory, skipping.", (Throwable) e3);
                }
            } catch (Exception e10) {
                zzh.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "Can't find JndiResourceResolverFactory ctor, skipping.", (Throwable) e10);
            }
        } catch (ClassCastException e11) {
            zzh.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "Unable to cast JndiResourceResolverFactory, skipping.", (Throwable) e11);
        } catch (ClassNotFoundException e12) {
            zzh.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "Unable to find JndiResourceResolverFactory, skipping.", (Throwable) e12);
        }
        zzm = zzbkiVar;
    }

    public zzbkj(@Nullable String str, String str2, zzbai zzbaiVar, zzbsx zzbsxVar, d0 d0Var, boolean z10) {
        y.l(zzbaiVar, Constants.MessagerConstants.ARGS_KEY);
        y.l(str2, "name");
        URI uriCreate = URI.create("//".concat(str2));
        y.i(uriCreate.getHost() != null, "Invalid DNS name: %s", str2);
        String authority = uriCreate.getAuthority();
        if (authority == null) {
            throw new NullPointerException(y.y("nameUri (%s) doesn't have an authority", uriCreate));
        }
        this.zzq = authority;
        this.zzr = uriCreate.getHost();
        if (uriCreate.getPort() == -1) {
            this.zzs = zzbaiVar.zza();
        } else {
            this.zzs = uriCreate.getPort();
        }
        zzbbe zzbbeVarZzd = zzbaiVar.zzd();
        y.l(zzbbeVarZzd, "proxyDetector");
        this.zze = zzbbeVarZzd;
        Executor executorZzg = zzbaiVar.zzg();
        if (executorZzg != null) {
            this.zzt = new zzbkp(executorZzg);
        } else {
            this.zzt = zzbsz.zzc(zzbsxVar);
        }
        long nanos = 30;
        if (z10) {
            nanos = TimeUnit.SECONDS.toNanos(30L);
        } else {
            String property = System.getProperty("networkaddress.cache.ttl");
            if (property != null) {
                try {
                    nanos = Long.parseLong(property);
                } catch (NumberFormatException unused) {
                    zzh.logp(Level.WARNING, "io.grpc.internal.DnsNameResolver", "getNetworkAddressCacheTtlNanos", "Property({0}) valid is not valid number format({1}), fall back to default({2})", new Object[]{"networkaddress.cache.ttl", property, 30L});
                }
            }
            if (nanos > 0) {
                nanos = TimeUnit.SECONDS.toNanos(nanos);
            }
        }
        this.zzu = nanos;
        y.l(d0Var, "stopwatch");
        this.zzx = d0Var;
        zzbco zzbcoVarZze = zzbaiVar.zze();
        y.l(zzbcoVarZze, "syncContext");
        this.zzv = zzbcoVarZze;
        zzbao zzbaoVarZzc = zzbaiVar.zzc();
        y.l(zzbaoVarZzc, "serviceConfigParser");
        this.zzw = zzbaoVarZzc;
    }

    public static /* bridge */ /* synthetic */ zzaxd zzg(zzbkj zzbkjVar) throws IOException {
        zzbbd zzbbdVarZza = zzbkjVar.zze.zza(InetSocketAddress.createUnresolved(zzbkjVar.zzr, zzbkjVar.zzs));
        if (zzbbdVarZza == null) {
            return null;
        }
        return new zzaxd(Collections.singletonList(zzbbdVarZza), zzavg.zza);
    }

    private static String zzm() {
        if (zzn == null) {
            try {
                zzn = InetAddress.getLocalHost().getHostName();
            } catch (UnknownHostException e3) {
                throw new RuntimeException(e3);
            }
        }
        return zzn;
    }

    private final void zzn() {
        if (this.zzA || this.zzy) {
            return;
        }
        if (this.zzg) {
            long j2 = this.zzu;
            if (j2 != 0 && (j2 <= 0 || this.zzx.a(TimeUnit.NANOSECONDS) <= j2)) {
                return;
            }
        }
        this.zzA = true;
        this.zzz.execute(new zzbkg(this, this.zzB));
    }

    @Override // com.google.android.gms.internal.amapi.zzbaq
    public final String zza() {
        return this.zzq;
    }

    @Override // com.google.android.gms.internal.amapi.zzbaq
    public final void zzb() {
        y.p("not started", this.zzB != null);
        zzn();
    }

    @Override // com.google.android.gms.internal.amapi.zzbaq
    public final void zzc() {
        if (this.zzy) {
            return;
        }
        this.zzy = true;
        Executor executor = this.zzz;
        if (executor != null) {
            this.zzt.zzb(executor);
            this.zzz = null;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbaq
    public final void zzd(zzbal zzbalVar) {
        y.p("already started", this.zzB == null);
        this.zzz = (Executor) this.zzt.zza();
        y.l(zzbalVar, "listener");
        this.zzB = zzbalVar;
        zzn();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01f1 A[Catch: RuntimeException -> 0x018c, TryCatch #2 {RuntimeException -> 0x018c, blocks: (B:69:0x0168, B:70:0x0170, B:72:0x0176, B:75:0x018f, B:77:0x0197, B:79:0x019d, B:80:0x01a1, B:82:0x01a7, B:86:0x01b8, B:88:0x01c0, B:93:0x01cd, B:96:0x01d9, B:98:0x01e1, B:100:0x01e7, B:101:0x01eb, B:103:0x01f1, B:105:0x01fd, B:110:0x0207, B:111:0x0216), top: B:130:0x0168 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0203  */
    /* JADX WARN: Code duplicated, block: B:143:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x01b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x01fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:? A[LOOP:5: B:101:0x01eb->B:154:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c0 A[Catch: RuntimeException -> 0x018c, TryCatch #2 {RuntimeException -> 0x018c, blocks: (B:69:0x0168, B:70:0x0170, B:72:0x0176, B:75:0x018f, B:77:0x0197, B:79:0x019d, B:80:0x01a1, B:82:0x01a7, B:86:0x01b8, B:88:0x01c0, B:93:0x01cd, B:96:0x01d9, B:98:0x01e1, B:100:0x01e7, B:101:0x01eb, B:103:0x01f1, B:105:0x01fd, B:110:0x0207, B:111:0x0216), top: B:130:0x0168 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:96:0x01d9 A[Catch: RuntimeException -> 0x018c, TryCatch #2 {RuntimeException -> 0x018c, blocks: (B:69:0x0168, B:70:0x0170, B:72:0x0176, B:75:0x018f, B:77:0x0197, B:79:0x019d, B:80:0x01a1, B:82:0x01a7, B:86:0x01b8, B:88:0x01c0, B:93:0x01cd, B:96:0x01d9, B:98:0x01e1, B:100:0x01e7, B:101:0x01eb, B:103:0x01f1, B:105:0x01fd, B:110:0x0207, B:111:0x0216), top: B:130:0x0168 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01e1 A[Catch: RuntimeException -> 0x018c, TryCatch #2 {RuntimeException -> 0x018c, blocks: (B:69:0x0168, B:70:0x0170, B:72:0x0176, B:75:0x018f, B:77:0x0197, B:79:0x019d, B:80:0x01a1, B:82:0x01a7, B:86:0x01b8, B:88:0x01c0, B:93:0x01cd, B:96:0x01d9, B:98:0x01e1, B:100:0x01e7, B:101:0x01eb, B:103:0x01f1, B:105:0x01fd, B:110:0x0207, B:111:0x0216), top: B:130:0x0168 }] */
    public final zzban zzh() {
        zzbkh zzbkhVarZza;
        zzbki zzbkiVar;
        zzbaj zzbajVarZzb;
        Double dZzb;
        List listZzi;
        Map mapZzj;
        Iterator it;
        int iIntValue;
        boolean z10;
        zzbam zzbamVarZzc = zzban.zzc();
        try {
            List listUnmodifiableList = Collections.unmodifiableList(Arrays.asList(InetAddress.getAllByName(this.zzr)));
            ArrayList arrayList = new ArrayList(listUnmodifiableList.size());
            Iterator it2 = listUnmodifiableList.iterator();
            while (it2.hasNext()) {
                arrayList.add(new zzaxd(Collections.singletonList(new InetSocketAddress((InetAddress) it2.next(), this.zzs)), zzavg.zza));
            }
            zzbamVarZzc.zza(zzbch.zzc(Collections.unmodifiableList(arrayList)));
        } catch (Exception e3) {
            zzh.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "doResolve", "Address resolution failure", (Throwable) e3);
            zzbamVarZzc.zza(zzbch.zzb(zzbcf.zzj.zzh("Unable to resolve host ".concat(String.valueOf(this.zzr))).zzg(e3)));
        }
        if (zzd) {
            String str = this.zzr;
            List<String> listEmptyList = Collections.emptyList();
            boolean z11 = zzb;
            boolean z12 = zzc;
            zzbaj zzbajVarZzb2 = null;
            if (!z11) {
                zzbkhVarZza = null;
            } else if (!"localhost".equalsIgnoreCase(str)) {
                if (!str.contains(":")) {
                    boolean z13 = true;
                    for (int i9 = 0; i9 < str.length(); i9++) {
                        char cCharAt = str.charAt(i9);
                        if (cCharAt != '.') {
                            z13 &= cCharAt >= '0' && cCharAt <= '9';
                        }
                    }
                    if (!z13) {
                        zzbkhVarZza = (zzbkh) this.zzp.get();
                        if (zzbkhVarZza == null) {
                            zzbkhVarZza = zzbkiVar.zza();
                        }
                    }
                }
                zzbkhVarZza = null;
            } else if (z12) {
                zzbkhVarZza = (zzbkh) this.zzp.get();
                if (zzbkhVarZza == null && (zzbkiVar = zzm) != null) {
                    zzbkhVarZza = zzbkiVar.zza();
                }
            } else {
                zzbkhVarZza = null;
            }
            if (zzbkhVarZza != null) {
                try {
                    listEmptyList = zzbkhVarZza.zza();
                } catch (Exception e10) {
                    zzh.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "resolveServiceConfig", "ServiceConfig resolution failure", (Throwable) e10);
                }
            }
            if (listEmptyList.isEmpty()) {
                zzh.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "resolveServiceConfig", "No TXT records found for {0}", new Object[]{this.zzr});
            } else {
                Random random = this.zzo;
                String strZzm = zzm();
                try {
                    ArrayList<Map> arrayList2 = new ArrayList();
                    for (String str2 : listEmptyList) {
                        if (str2.startsWith("grpc_config=")) {
                            Object objZza = zzbmi.zza(str2.substring(12));
                            if (!(objZza instanceof List)) {
                                throw new ClassCastException("wrong type ".concat(String.valueOf(objZza)));
                            }
                            List list = (List) objZza;
                            zzbmj.zzf(list);
                            arrayList2.addAll(list);
                        } else {
                            zzh.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "parseTxtResults", "Ignoring non service config {0}", new Object[]{str2});
                        }
                    }
                    Map map = null;
                    for (Map map2 : arrayList2) {
                        try {
                            for (Map.Entry entry : map2.entrySet()) {
                                y.G(zzi.contains(entry.getKey()), "Bad key: %s", entry);
                            }
                            List listZzi2 = zzbmj.zzi(map2, "clientLanguage");
                            if (listZzi2 == null || listZzi2.isEmpty()) {
                                dZzb = zzbmj.zzb(map2, "percentage");
                                if (dZzb == null) {
                                    listZzi = zzbmj.zzi(map2, "clientHostname");
                                    if (listZzi != null && !listZzi.isEmpty()) {
                                        it = listZzi.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                map = null;
                                            } else if (((String) it.next()).equals(strZzm)) {
                                            }
                                        }
                                    }
                                    mapZzj = zzbmj.zzj(map2, "serviceConfig");
                                    if (mapZzj != null) {
                                        throw new VerifyException(String.format("key '%s' missing in '%s'", map2, "serviceConfig"));
                                    }
                                    map = mapZzj;
                                } else {
                                    iIntValue = dZzb.intValue();
                                    if (iIntValue >= 0 || iIntValue > 100) {
                                        z10 = false;
                                    } else {
                                        z10 = true;
                                    }
                                    y.G(z10, "Bad percentage: %s", dZzb);
                                    if (random.nextInt(100) >= iIntValue) {
                                        listZzi = zzbmj.zzi(map2, "clientHostname");
                                        if (listZzi != null) {
                                            it = listZzi.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    if (((String) it.next()).equals(strZzm)) {
                                                    }
                                                }
                                            }
                                        }
                                        mapZzj = zzbmj.zzj(map2, "serviceConfig");
                                        if (mapZzj != null) {
                                            throw new VerifyException(String.format("key '%s' missing in '%s'", map2, "serviceConfig"));
                                        }
                                        map = mapZzj;
                                    }
                                    map = null;
                                }
                            } else {
                                Iterator it3 = listZzi2.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        if ("java".equalsIgnoreCase((String) it3.next())) {
                                            dZzb = zzbmj.zzb(map2, "percentage");
                                            if (dZzb == null) {
                                                listZzi = zzbmj.zzi(map2, "clientHostname");
                                                if (listZzi != null) {
                                                    it = listZzi.iterator();
                                                    while (true) {
                                                        if (!it.hasNext()) {
                                                            if (((String) it.next()).equals(strZzm)) {
                                                            }
                                                        }
                                                    }
                                                }
                                                mapZzj = zzbmj.zzj(map2, "serviceConfig");
                                                if (mapZzj != null) {
                                                    throw new VerifyException(String.format("key '%s' missing in '%s'", map2, "serviceConfig"));
                                                }
                                                map = mapZzj;
                                            } else {
                                                iIntValue = dZzb.intValue();
                                                if (iIntValue >= 0) {
                                                    z10 = false;
                                                } else {
                                                    z10 = false;
                                                }
                                                y.G(z10, "Bad percentage: %s", dZzb);
                                                if (random.nextInt(100) >= iIntValue) {
                                                    listZzi = zzbmj.zzi(map2, "clientHostname");
                                                    if (listZzi != null) {
                                                        it = listZzi.iterator();
                                                        while (true) {
                                                            if (!it.hasNext()) {
                                                                if (((String) it.next()).equals(strZzm)) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                    mapZzj = zzbmj.zzj(map2, "serviceConfig");
                                                    if (mapZzj != null) {
                                                        throw new VerifyException(String.format("key '%s' missing in '%s'", map2, "serviceConfig"));
                                                    }
                                                    map = mapZzj;
                                                }
                                            }
                                        }
                                    }
                                    map = null;
                                }
                            }
                            if (map != null) {
                                break;
                            }
                        } catch (RuntimeException e11) {
                            zzbajVarZzb = zzbaj.zzb(zzbcf.zzc.zzh("failed to pick service config choice").zzg(e11));
                        }
                    }
                    zzbajVarZzb = map == null ? null : zzbaj.zza(map);
                } catch (IOException | RuntimeException e12) {
                    zzbajVarZzb = zzbaj.zzb(zzbcf.zzc.zzh("failed to parse TXT records").zzg(e12));
                }
                if (zzbajVarZzb != null) {
                    zzbajVarZzb2 = zzbajVarZzb.zzc() != null ? zzbaj.zzb(zzbajVarZzb.zzc()) : this.zzw.zza((Map) zzbajVarZzb.zzd());
                }
            }
            zzbamVarZzc.zzc(zzbajVarZzb2);
        }
        return zzbamVarZzc.zzd();
    }
}
