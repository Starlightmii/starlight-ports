package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class zzbmi {
    private static final Logger zza = Logger.getLogger(zzbmi.class.getName());

    private zzbmi() {
    }

    public static Object zza(String str) throws IOException {
        zzapp zzappVar = new zzapp(new StringReader(str));
        try {
            return zzb(zzappVar);
        } finally {
            try {
                zzappVar.close();
            } catch (IOException e3) {
                zza.logp(Level.WARNING, "io.grpc.internal.JsonParser", "parse", "Failed to close", (Throwable) e3);
            }
        }
    }

    private static Object zzb(zzapp zzappVar) throws IOException {
        y.p("unexpected end of JSON", zzappVar.zzl());
        int iZzn = zzappVar.zzn() - 1;
        if (iZzn == 0) {
            zzappVar.zzg();
            ArrayList arrayList = new ArrayList();
            while (zzappVar.zzl()) {
                arrayList.add(zzb(zzappVar));
            }
            y.p("Bad token: ".concat(zzappVar.zzc()), zzappVar.zzn() == 2);
            zzappVar.zzi();
            return Collections.unmodifiableList(arrayList);
        }
        if (iZzn == 2) {
            zzappVar.zzh();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (zzappVar.zzl()) {
                String strZze = zzappVar.zze();
                y.i(!linkedHashMap.containsKey(strZze), "Duplicate key found: %s", strZze);
                linkedHashMap.put(strZze, zzb(zzappVar));
            }
            y.p("Bad token: ".concat(zzappVar.zzc()), zzappVar.zzn() == 4);
            zzappVar.zzj();
            return Collections.unmodifiableMap(linkedHashMap);
        }
        if (iZzn == 5) {
            return zzappVar.zzf();
        }
        if (iZzn == 6) {
            return Double.valueOf(zzappVar.zza());
        }
        if (iZzn == 7) {
            return Boolean.valueOf(zzappVar.zzm());
        }
        if (iZzn != 8) {
            throw new IllegalStateException("Bad token: ".concat(zzappVar.zzc()));
        }
        zzappVar.zzk();
        return null;
    }
}
