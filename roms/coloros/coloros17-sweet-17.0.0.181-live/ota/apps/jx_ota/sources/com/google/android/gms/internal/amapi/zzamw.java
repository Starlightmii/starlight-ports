package com.google.android.gms.internal.amapi;

import android.os.Build;
import dalvik.system.VMStack;

/* JADX INFO: loaded from: classes.dex */
public final class zzamw extends zzamq {
    private static final boolean zza = zza.zza();
    private static final boolean zzb;
    private static final zzamp zzc;

    final class zza {
        public static boolean zza() {
            return zzamw.zzt();
        }
    }

    static {
        String str = Build.FINGERPRINT;
        boolean z10 = true;
        if (str != null && !"robolectric".equals(str)) {
            z10 = false;
        }
        zzb = z10;
        zzc = new zzamp() { // from class: com.google.android.gms.internal.amapi.zzamw.1
            @Override // com.google.android.gms.internal.amapi.zzamp
            public zzakm zza(Class<?> cls, int i9) {
                return zzakm.zza;
            }

            @Override // com.google.android.gms.internal.amapi.zzamp
            public String zzb(Class<? extends zzajr<?>> cls) {
                StackTraceElement stackTraceElementZza;
                if (zzamw.zza) {
                    try {
                        if (cls.equals(zzamw.zzp())) {
                            return VMStack.getStackClass2().getName();
                        }
                    } catch (Throwable unused) {
                    }
                }
                if (!zzamw.zzb || (stackTraceElementZza = zzaof.zza(cls, 1)) == null) {
                    return null;
                }
                return stackTraceElementZza.getClassName();
            }
        };
    }

    public static Class<?> zzp() {
        return VMStack.getStackClass2();
    }

    public static String zzq() {
        try {
            return VMStack.getStackClass2().getName();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean zzt() {
        try {
            Class.forName("dalvik.system.VMStack").getMethod("getStackClass2", null);
            return zza.class.getName().equals(zzq());
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzamq
    public zzalq zze(String str) {
        return zzanb.zze(str);
    }

    @Override // com.google.android.gms.internal.amapi.zzamq
    public zzamp zzh() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.amapi.zzamq
    public zzanh zzj() {
        return zzanc.zzb();
    }

    @Override // com.google.android.gms.internal.amapi.zzamq
    public String zzm() {
        return "platform: Android";
    }
}
