package com.google.android.gms.internal.amapi;

import android.os.Parcel;
import com.google.common.base.y;
import java.io.Closeable;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class zzbgh implements Closeable {

    @Nullable
    private Parcel zza;

    public zzbgh(Parcel parcel) {
        this.zza = parcel;
    }

    public static zzbgh zzc() {
        return new zzbgh(Parcel.obtain());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Parcel parcel = this.zza;
        if (parcel != null) {
            parcel.recycle();
            this.zza = null;
        }
    }

    public final Parcel zza() {
        y.p("get() after close()/release()", this.zza != null);
        return this.zza;
    }

    public final Parcel zzb() {
        Parcel parcelZza = zza();
        this.zza = null;
        return parcelZza;
    }
}
