package com.google.android.gms.common;

import com.google.android.gms.common.annotation.KeepName;
import f4.b;

/* JADX INFO: loaded from: classes.dex */
@KeepName
public class GooglePlayServicesManifestException extends IllegalStateException {
    private final int zza;

    public GooglePlayServicesManifestException(int i9, String str) {
        super(str);
        this.zza = i9;
    }

    public int getActualVersion() {
        return this.zza;
    }

    public int getExpectedVersion() {
        return b.f8798a;
    }
}
