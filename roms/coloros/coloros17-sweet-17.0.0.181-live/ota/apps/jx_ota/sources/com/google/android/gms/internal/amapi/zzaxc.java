package com.google.android.gms.internal.amapi;

import com.google.common.base.s;
import com.google.common.base.y;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes.dex */
@ThreadSafe
public final class zzaxc {
    static final s zza = new s(String.valueOf(','));
    private static final zzaxc zzb = new zzaxc(zzawc.zza, false, new zzaxc(new zzawb(), true, new zzaxc()));
    private final Map zzc;
    private final byte[] zzd;

    private zzaxc() {
        this.zzc = new LinkedHashMap(0);
        this.zzd = new byte[0];
    }

    public static zzaxc zzb() {
        return zzb;
    }

    @Nullable
    public final zzaxa zza(String str) {
        zzaxb zzaxbVar = (zzaxb) this.zzc.get(str);
        if (zzaxbVar != null) {
            return zzaxbVar.zza;
        }
        return null;
    }

    public final byte[] zzc() {
        return this.zzd;
    }

    private zzaxc(zzaxa zzaxaVar, boolean z10, zzaxc zzaxcVar) {
        String strZza = zzaxaVar.zza();
        y.f("Comma is currently not allowed in message encoding", !strZza.contains(","));
        int size = zzaxcVar.zzc.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap(zzaxcVar.zzc.containsKey(zzaxaVar.zza()) ? size : size + 1);
        for (zzaxb zzaxbVar : zzaxcVar.zzc.values()) {
            String strZza2 = zzaxbVar.zza.zza();
            if (!strZza2.equals(strZza)) {
                linkedHashMap.put(strZza2, new zzaxb(zzaxbVar.zza, zzaxbVar.zzb));
            }
        }
        linkedHashMap.put(strZza, new zzaxb(zzaxaVar, z10));
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        this.zzc = mapUnmodifiableMap;
        s sVar = zza;
        HashSet hashSet = new HashSet(mapUnmodifiableMap.size());
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            if (((zzaxb) entry.getValue()).zzb) {
                hashSet.add((String) entry.getKey());
            }
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        sVar.getClass();
        Iterator it = setUnmodifiableSet.iterator();
        StringBuilder sb2 = new StringBuilder();
        sVar.a(sb2, it);
        this.zzd = sb2.toString().getBytes(Charset.forName("US-ASCII"));
    }
}
