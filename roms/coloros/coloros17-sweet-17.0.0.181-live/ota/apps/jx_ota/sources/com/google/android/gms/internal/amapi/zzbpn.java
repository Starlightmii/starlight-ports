package com.google.android.gms.internal.amapi;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class zzbpn implements zzbml {
    private static final Logger zza = Logger.getLogger(zzbpn.class.getName());
    private static final Constructor zzb;
    private static final Method zzc;
    private static final RuntimeException zzd;
    private static final Object[] zze;
    private final Object zzf;

    static {
        Method method;
        Constructor<?> constructor;
        Method method2;
        try {
            Class<?> cls = Class.forName("java.util.concurrent.atomic.LongAdder");
            method2 = cls.getMethod("add", Long.TYPE);
            try {
                cls.getMethod("sum", null);
                Constructor<?>[] constructors = cls.getConstructors();
                int length = constructors.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length) {
                        constructor = null;
                        break;
                    }
                    constructor = constructors[i9];
                    if (constructor.getParameterTypes().length == 0) {
                        break;
                    } else {
                        i9++;
                    }
                }
                th = null;
            } catch (Throwable th) {
                th = th;
                method = method2;
                zza.logp(Level.FINE, "io.grpc.internal.ReflectionLongAdderCounter", "<clinit>", "LongAdder can not be found via reflection, this is normal for JDK7 and below", th);
                constructor = null;
                method2 = method;
            }
        } catch (Throwable th2) {
            th = th2;
            method = null;
        }
        if (th != null || constructor == null) {
            zzb = null;
            zzc = null;
            zzd = new RuntimeException(th);
        } else {
            zzb = constructor;
            zzc = method2;
            zzd = null;
        }
        zze = new Object[]{1L};
    }

    public zzbpn() {
        RuntimeException runtimeException = zzd;
        if (runtimeException != null) {
            throw runtimeException;
        }
        try {
            this.zzf = zzb.newInstance(null);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException(e3);
        } catch (InstantiationException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }

    public static boolean zzb() {
        return zzd == null;
    }

    @Override // com.google.android.gms.internal.amapi.zzbml
    public final void zza(long j2) {
        try {
            zzc.invoke(this.zzf, zze);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException(e3);
        } catch (InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }
}
