package com.google.android.gms.internal.amapi;

import android.database.ContentObserver;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzak extends ContentObserver {
    final /* synthetic */ zzam zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzak(zzam zzamVar, Handler handler) {
        super(null);
        Objects.requireNonNull(zzamVar);
        this.zza = zzamVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        this.zza.zzg = (byte) 1;
    }
}
