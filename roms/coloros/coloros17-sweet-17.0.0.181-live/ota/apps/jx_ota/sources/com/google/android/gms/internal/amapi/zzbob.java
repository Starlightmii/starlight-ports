package com.google.android.gms.internal.amapi;

import androidx.view.e;
import com.google.common.base.e0;
import com.google.common.base.y;
import dc.a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzbob extends zzazl {
    private static final Method zzv;
    final zzbom zzd;
    final zzbom zze;
    zzbaw zzf;
    final List zzg;
    final String zzh;

    @Nullable
    IdentityHashMap zzi;
    final String zzj;
    final zzaxc zzk;
    final zzawf zzl;
    long zzm;
    boolean zzn;
    final zzaxt zzo;

    @Nullable
    Map zzp;
    final List zzq;
    private final List zzw;
    private final zzbee zzx;
    private static final Logger zzr = Logger.getLogger(zzbob.class.getName());
    static final long zza = TimeUnit.MINUTES.toMillis(30);
    static final long zzb = TimeUnit.SECONDS.toMillis(1);
    private static final zzbom zzs = zzbsz.zzc(zzblf.zzk);
    private static final zzaxc zzt = zzaxc.zzb();
    private static final zzawf zzu = zzawf.zza();
    static final Pattern zzc = Pattern.compile("[a-zA-Z][a-zA-Z0-9+.-]*:/.*");

    static {
        Method declaredMethod = null;
        try {
            Class cls = Boolean.TYPE;
            declaredMethod = zzbhc.class.getDeclaredMethod("getClientInterceptor", cls, cls, cls, cls);
        } catch (ClassNotFoundException e3) {
            zzr.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "<clinit>", "Unable to apply census stats", (Throwable) e3);
        } catch (NoSuchMethodException e10) {
            zzr.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "<clinit>", "Unable to apply census stats", (Throwable) e10);
        }
        zzv = declaredMethod;
    }

    public zzbob(String str, @Nullable zzavo zzavoVar, @Nullable zzavi zzaviVar, zzbee zzbeeVar, @Nullable zzbnw zzbnwVar) {
        zzbom zzbomVar = zzs;
        this.zzd = zzbomVar;
        this.zze = zzbomVar;
        this.zzw = new ArrayList();
        this.zzf = zzbaw.zzb();
        this.zzg = new ArrayList();
        this.zzj = "pick_first";
        this.zzk = zzt;
        this.zzl = zzu;
        this.zzm = zza;
        this.zzn = true;
        this.zzo = zzaxt.zzb();
        this.zzq = new ArrayList();
        y.l(null, "target");
        throw null;
    }

    public static zzboa zzb(String str, zzbaw zzbawVar) {
        URI uri;
        StringBuilder sb2 = new StringBuilder();
        try {
            uri = new URI(str);
        } catch (URISyntaxException e3) {
            sb2.append(e3.getMessage());
            uri = null;
        }
        zzbar zzbarVarZza = uri != null ? zzbawVar.zza(uri.getScheme()) : null;
        if (zzbarVarZza == null && !zzc.matcher(str).matches()) {
            try {
                uri = new URI(zzbawVar.zzc(), "", "/" + str, null);
                zzbarVarZza = zzbawVar.zza(uri.getScheme());
            } catch (URISyntaxException e10) {
                throw new IllegalArgumentException(e10);
            }
        }
        if (zzbarVarZza == null) {
            throw new IllegalArgumentException(a.u("Could not find a NameResolverProvider for ", str, sb2.length() > 0 ? a.u(" (", sb2.toString(), ")") : ""));
        }
        return new zzboa(new zzbtj(uri, null), zzbarVarZza);
    }

    public static zzboa zzc(String str, zzbaw zzbawVar) {
        zzbcs zzbcsVarZzk;
        StringBuilder sb2 = new StringBuilder();
        try {
            try {
                zzbcsVarZzk = zzbcs.zzb(str);
            } catch (IllegalArgumentException e3) {
                throw new URISyntaxException(str, e3.getMessage());
            }
        } catch (URISyntaxException e10) {
            sb2.append(e10.getMessage());
            zzbcsVarZzk = null;
        }
        zzbar zzbarVarZza = zzbcsVarZzk != null ? zzbawVar.zza(zzbcsVarZzk.zze()) : null;
        if (zzbarVarZza == null && !zzc.matcher(str).matches()) {
            zzbcq zzbcqVarZza = zzbcs.zza();
            zzbcqVarZza.zzi(zzbawVar.zzc());
            zzbcqVarZza.zza("");
            zzbcqVarZza.zzb("/".concat(String.valueOf(str)));
            zzbcsVarZzk = zzbcqVarZza.zzk();
            zzbarVarZza = zzbawVar.zza(zzbcsVarZzk.zze());
        }
        if (zzbarVarZza == null) {
            throw new IllegalArgumentException(a.u("Could not find a NameResolverProvider for ", str, sb2.length() > 0 ? a.u(" (", sb2.toString(), ")") : ""));
        }
        return new zzboa(new zzbti(zzbcsVarZzk, null), zzbarVarZza);
    }

    public static String zzi(SocketAddress socketAddress) {
        try {
            return new URI("directaddress", "", "/" + socketAddress.toString(), null).toString();
        } catch (URISyntaxException e3) {
            throw new RuntimeException(e3);
        }
    }

    private static List zzj(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (Object obj : list) {
            if (obj == null) {
                arrayList.add(null);
            } else if (obj instanceof Map) {
                arrayList.add(zzk((Map) obj));
            } else if (obj instanceof List) {
                arrayList.add(zzj((List) obj));
            } else if (obj instanceof String) {
                arrayList.add(obj);
            } else if (obj instanceof Double) {
                arrayList.add(obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException(e.m("The entry '", obj.toString(), "' is of type '", String.valueOf(obj.getClass()), "', which is not supported"));
                }
                arrayList.add(obj);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Nullable
    private static Map zzk(@Nullable Map map) {
        if (map == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            y.i(entry.getKey() instanceof String, "The key of the entry '%s' is not of String type", entry);
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                linkedHashMap.put(str, null);
            } else if (value instanceof Map) {
                linkedHashMap.put(str, zzk((Map) value));
            } else if (value instanceof List) {
                linkedHashMap.put(str, zzj((List) value));
            } else if (value instanceof String) {
                linkedHashMap.put(str, value);
            } else if (value instanceof Double) {
                linkedHashMap.put(str, value);
            } else {
                if (!(value instanceof Boolean)) {
                    throw new IllegalArgumentException(e.m("The value of the map entry '", String.valueOf(entry), "' is of type '", String.valueOf(value.getClass()), "', which is not supported"));
                }
                linkedHashMap.put(str, value);
            }
        }
        return Collections.unmodifiableMap(linkedHashMap);
    }

    @Override // com.google.android.gms.internal.amapi.zzazl
    public final zzazj zza() {
        zzavs zzavsVar;
        zzbie zzbieVarZzf = this.zzx.zzf();
        zzboa zzboaVarZzc = zzayb.zzb() ? zzc(this.zzh, this.zzf) : zzb(this.zzh, this.zzf);
        Set setSingleton = Collections.singleton(zzbcv.class);
        if (setSingleton != null && !setSingleton.containsAll(zzboaVarZzc.zzb.zze())) {
            throw new IllegalArgumentException(String.format("Address types of NameResolver '%s' for '%s' not supported by transport", zzboaVarZzc.zzb.zzc(), zzboaVarZzc.zza));
        }
        zzbtl zzbtlVar = zzboaVarZzc.zza;
        zzbar zzbarVar = zzboaVarZzc.zzb;
        zzbkl zzbklVar = new zzbkl();
        zzbsz zzbszVarZzc = zzbsz.zzc(zzblf.zzk);
        e0 e0Var = zzblf.zzm;
        zzbtlVar.toString();
        List list = this.zzw;
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (true) {
            zzavs zzavsVar2 = null;
            if (!it.hasNext()) {
                zzaxy.zzc();
                Method method = zzv;
                if (method != null) {
                    try {
                        Boolean bool = Boolean.TRUE;
                        zzavsVar = (zzavs) method.invoke(null, bool, bool, Boolean.FALSE, bool);
                    } catch (IllegalAccessException e3) {
                        zzr.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e3);
                        zzavsVar = null;
                    } catch (InvocationTargetException e10) {
                        zzr.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e10);
                        zzavsVar = null;
                    }
                } else {
                    zzavsVar = null;
                }
                if (zzavsVar != null) {
                    arrayList.add(0, zzavsVar);
                }
                try {
                    zzavsVar2 = (zzavs) zzbhd.class.getDeclaredMethod("getClientInterceptor", null).invoke(null, null);
                } catch (ClassNotFoundException e11) {
                    zzr.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e11);
                } catch (IllegalAccessException e12) {
                    zzr.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e12);
                } catch (NoSuchMethodException e13) {
                    zzr.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e13);
                } catch (InvocationTargetException e14) {
                    zzr.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e14);
                }
                if (zzavsVar2 != null) {
                    arrayList.add(0, zzavsVar2);
                }
                return new zzbod(new zzbnv(this, zzbieVarZzf, zzbtlVar, zzbarVar, zzbklVar, zzbszVarZzc, e0Var, arrayList, zzbtg.zza));
            }
            zzavs zzavsVar3 = (zzavs) it.next();
            if (zzavsVar3 instanceof zzbnz) {
                zzazk zzazkVar = ((zzbnz) zzavsVar3).zza;
                throw null;
            }
            arrayList.add(zzavsVar3);
        }
    }

    public final zzbob zzd(@Nullable Map map) {
        this.zzp = zzk(map);
        return this;
    }

    public final zzbob zze() {
        this.zzn = true;
        return this;
    }

    public final zzbob zzf(long j2, TimeUnit timeUnit) {
        y.h(j2 > 0, "idle timeout is %s, but must be positive", j2);
        if (timeUnit.toDays(j2) >= 30) {
            this.zzm = -1L;
        } else {
            this.zzm = Math.max(timeUnit.toMillis(j2), zzb);
        }
        return this;
    }

    public final zzbob zzg(zzbah zzbahVar, Object obj) {
        if (this.zzi == null) {
            this.zzi = new IdentityHashMap();
        }
        IdentityHashMap identityHashMap = this.zzi;
        y.l(zzbahVar, "key");
        y.l(obj, "value");
        identityHashMap.put(zzbahVar, obj);
        return this;
    }

    public final zzbom zzh() {
        return this.zze;
    }

    public zzbob(SocketAddress socketAddress, String str, @Nullable zzavo zzavoVar, @Nullable zzavi zzaviVar, zzbee zzbeeVar, @Nullable zzbnw zzbnwVar) {
        zzbom zzbomVar = zzs;
        this.zzd = zzbomVar;
        this.zze = zzbomVar;
        this.zzw = new ArrayList();
        this.zzf = zzbaw.zzb();
        this.zzg = new ArrayList();
        this.zzj = "pick_first";
        this.zzk = zzt;
        this.zzl = zzu;
        this.zzm = zza;
        this.zzn = true;
        this.zzo = zzaxt.zzb();
        this.zzq = new ArrayList();
        this.zzh = zzi(socketAddress);
        y.l(zzbeeVar, "clientTransportFactoryBuilder");
        this.zzx = zzbeeVar;
        zzbaw zzbawVar = new zzbaw();
        zzbawVar.zzf(new zzbny(socketAddress, str));
        this.zzf = zzbawVar;
        zzaxy.zza(this);
    }
}
