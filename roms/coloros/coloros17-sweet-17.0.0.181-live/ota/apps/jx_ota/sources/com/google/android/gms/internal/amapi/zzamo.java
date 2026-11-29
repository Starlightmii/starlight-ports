package com.google.android.gms.internal.amapi;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
final class zzamo {
    private static final zzamq zza = zzb(zzamq.zzd);

    private static zzamq zzb(String[] strArr) {
        zzamw zzamwVar;
        try {
            zzamwVar = zzamx.zza;
        } catch (NoClassDefFoundError unused) {
            zzamwVar = null;
        }
        if (zzamwVar != null) {
            return zzamwVar;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str : strArr) {
            try {
                return (zzamq) Class.forName(str).getConstructor(null).newInstance(null);
            } catch (Throwable th) {
                th = th;
                sb2.append('\n');
                sb2.append(str);
                sb2.append(": ");
                if (th instanceof InvocationTargetException) {
                    th = th.getCause();
                }
                sb2.append(th);
            }
        }
        throw new IllegalStateException(sb2.insert(0, "No logging platforms found:").toString());
    }
}
