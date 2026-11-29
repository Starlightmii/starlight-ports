package com.google.android.gms.internal.amapi;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class zzasa extends IOException {
    private boolean zza;

    public zzasa(IOException iOException) {
        super(iOException.getMessage(), iOException);
    }

    public final void zza() {
        this.zza = true;
    }

    public final boolean zzb() {
        return this.zza;
    }

    public zzasa(String str) {
        super(str);
    }

    public zzasa(String str, IOException iOException) {
        super("Unable to parse map entry.", iOException);
    }
}
