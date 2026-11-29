package com.google.android.gms.internal.amapi;

import android.content.Context;
import android.os.UserHandle;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
final class zzbgy {
    private static volatile Method zza;

    private zzbgy() {
    }

    public static Context zza(Context context, UserHandle userHandle, int i9) throws ReflectiveOperationException {
        if (zza == null) {
            synchronized (zzbgy.class) {
                try {
                    if (zza == null) {
                        zza = Context.class.getMethod("createContextAsUser", UserHandle.class, Integer.TYPE);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (Context) zza.invoke(context, userHandle, 0);
    }
}
