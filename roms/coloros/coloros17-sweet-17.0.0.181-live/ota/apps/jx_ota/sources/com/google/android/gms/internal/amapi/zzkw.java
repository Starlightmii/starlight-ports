package com.google.android.gms.internal.amapi;

import android.os.Bundle;
import java.util.Map;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzkw {
    public static final Bundle zza(zzlf proto) {
        j.g(proto, "proto");
        Bundle bundle = new Bundle();
        Map mapZze = proto.zze();
        j.f(mapZze, "getEntriesMap(...)");
        for (Map.Entry entry : mapZze.entrySet()) {
            String str = (String) entry.getKey();
            zzlh zzlhVar = (zzlh) entry.getValue();
            int iZzz = zzlhVar.zzz();
            int i9 = iZzz - 1;
            if (iZzz == 0) {
                throw null;
            }
            switch (i9) {
                case 0:
                    bundle.putBoolean(str, zzlhVar.zzr());
                    break;
                case 1:
                    bundle.putString(str, zzlhVar.zzj());
                    break;
                case 2:
                    bundle.putInt(str, zzlhVar.zzc());
                    break;
                case 3:
                    bundle.putLong(str, zzlhVar.zzd());
                    break;
                case 4:
                    bundle.putFloat(str, zzlhVar.zzb());
                    break;
                case 5:
                    bundle.putDouble(str, zzlhVar.zza());
                    break;
                case 6:
                    zzlf zzlfVarZze = zzlhVar.zze();
                    j.f(zzlfVarZze, "getBundleValue(...)");
                    bundle.putBundle(str, zza(zzlfVarZze));
                    break;
            }
        }
        return bundle;
    }
}
