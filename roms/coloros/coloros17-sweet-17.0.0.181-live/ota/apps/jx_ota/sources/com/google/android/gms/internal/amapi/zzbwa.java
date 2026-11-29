package com.google.android.gms.internal.amapi;

import com.customer.feedback.sdk.model.RequestData;

/* JADX INFO: loaded from: classes.dex */
public final class zzbwa {
    public static final /* synthetic */ int zza = 0;

    static {
        Object obj;
        Class<?> cls;
        zzbvy zzbvyVar;
        try {
            cls = Class.forName("io.perfmark.impl.SecretPerfMarkImpl$PerfMarkImpl");
            obj = null;
        } catch (Throwable th) {
            obj = th;
            cls = null;
        }
        if (cls != null) {
            try {
                zzbvyVar = (zzbvy) cls.asSubclass(zzbvy.class).getConstructor(zzbwb.class).newInstance(zzbvy.zza);
            } catch (Throwable th2) {
                obj = th2;
                zzbvyVar = null;
            }
        } else {
            zzbvyVar = null;
        }
        if (zzbvyVar == null) {
            new zzbvy(zzbvy.zza);
        }
        if (obj != null) {
            try {
                if (Boolean.getBoolean("io.perfmark.PerfMark.debug")) {
                    Class<?> cls2 = Class.forName("java.util.logging.Logger");
                    Object objInvoke = cls2.getMethod("getLogger", String.class).invoke(null, zzbwa.class.getName());
                    Class<?> cls3 = Class.forName("java.util.logging.Level");
                    cls2.getMethod(RequestData.TYPE_LOG, cls3, String.class, Throwable.class).invoke(objInvoke, cls3.getField("FINE").get(null), "Error during PerfMark.<clinit>", obj);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private zzbwa() {
    }

    public static zzbvz zza() {
        return zzbvy.zzb;
    }

    public static zzbwb zzb(String str, long j2) {
        return zzbvy.zza;
    }
}
