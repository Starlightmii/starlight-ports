package com.google.android.gms.internal.amapi;

import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
final class zzaxe {
    private static final boolean zza = zza("GRPC_ENABLE_RFC3986_URIS", false);

    public static boolean zza(String str, boolean z10) {
        String strTrim = System.getenv(str);
        if (strTrim == null) {
            strTrim = System.getProperty(str);
        }
        if (strTrim != null) {
            strTrim = strTrim.trim();
        }
        if (z10) {
            return y.C(strTrim) || Boolean.parseBoolean(strTrim);
        }
        return !y.C(strTrim) && Boolean.parseBoolean(strTrim);
    }

    public static boolean zzb() {
        return zza;
    }
}
