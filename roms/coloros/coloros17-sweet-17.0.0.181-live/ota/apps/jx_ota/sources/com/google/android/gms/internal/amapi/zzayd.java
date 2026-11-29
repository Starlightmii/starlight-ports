package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import com.heytap.mcssdk.mode.Message;
import java.util.concurrent.atomic.AtomicLong;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzayd {
    private static final AtomicLong zza = new AtomicLong();
    private final String zzb;

    @Nullable
    private final String zzc;
    private final long zzd;

    public zzayd(String str, String str2, long j2) {
        y.l(str, "typeName");
        y.f("empty type", !str.isEmpty());
        this.zzb = str;
        this.zzc = str2;
        this.zzd = j2;
    }

    public static zzayd zzb(Class cls, @Nullable String str) {
        y.l(cls, Message.TYPE);
        String simpleName = cls.getSimpleName();
        if (simpleName.isEmpty()) {
            simpleName = cls.getName().substring(cls.getPackage().getName().length() + 1);
        }
        return zzc(simpleName, str);
    }

    public static zzayd zzc(String str, @Nullable String str2) {
        return new zzayd(str, str2, zza.incrementAndGet());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.zzb + "<" + this.zzd + ">");
        String str = this.zzc;
        if (str != null) {
            sb2.append(": (");
            sb2.append(str);
            sb2.append(')');
        }
        return sb2.toString();
    }

    public final long zza() {
        return this.zzd;
    }
}
