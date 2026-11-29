package com.google.android.gms.internal.amapi;

import java.io.InputStream;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class zzbfg {

    @Nullable
    final InputStream zza = null;

    @Nullable
    final byte[] zzb;
    final int zzc;
    final boolean zzd;

    public zzbfg(InputStream inputStream, byte[] bArr, int i9, boolean z10) {
        this.zzb = bArr;
        this.zzc = i9;
        this.zzd = z10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TransactionData[");
        sb2.append(this.zzc);
        sb2.append("b array");
        sb2.append(true != this.zzd ? "]" : "(last)]");
        return sb2.toString();
    }
}
