package com.google.android.gms.internal.amapi;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.UserHandle;
import com.google.common.base.y;
import java.net.SocketAddress;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzbcv extends SocketAddress {
    private final Intent zza;

    @Nullable
    private final UserHandle zzb;

    public static zzbcv zzc(ComponentName componentName) {
        return new zzbcv(new Intent("grpc.io.action.BIND").setComponent(componentName), null);
    }

    public static zzbcv zzd(Context context, Class cls) {
        return zzc(new ComponentName(context, (Class<?>) cls));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzbcv) {
            zzbcv zzbcvVar = (zzbcv) obj;
            if (this.zza.filterEquals(zzbcvVar.zza) && Objects.equals(this.zzb, zzbcvVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Intent intent = this.zza;
        if (intent.getPackage() != null) {
            intent = intent.cloneFilter().setPackage(null);
        }
        return intent.filterHashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AndroidComponentAddress[");
        UserHandle userHandle = this.zzb;
        if (userHandle != null) {
            sb2.append(userHandle);
            sb2.append("@");
        }
        sb2.append(this.zza);
        sb2.append("]");
        return sb2.toString();
    }

    public final Intent zza() {
        return this.zza.cloneFilter();
    }

    @Nullable
    public final UserHandle zzb() {
        return this.zzb;
    }

    public final String zze() {
        Intent intent = this.zza;
        return intent.getPackage() != null ? intent.getPackage() : intent.getComponent().getPackageName();
    }

    private zzbcv(Intent intent, @Nullable UserHandle userHandle) {
        boolean z10 = true;
        if (intent.getComponent() == null && intent.getPackage() == null) {
            z10 = false;
        }
        y.f("'bindIntent' must be explicit. Specify either a package or ComponentName.", z10);
        this.zza = intent;
        this.zzb = userHandle;
    }
}
