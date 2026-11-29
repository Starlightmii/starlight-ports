package com.google.android.gms.internal.auth;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.auth.account.zzd;
import com.google.android.gms.common.Feature;

/* JADX INFO: loaded from: classes.dex */
public final class h extends com.google.android.gms.common.internal.b {
    @Override // com.google.android.gms.common.api.c
    public final int e() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.b
    public final /* synthetic */ IInterface n(IBinder iBinder) {
        return zzd.zzb(iBinder);
    }

    @Override // com.google.android.gms.common.internal.b
    public final Feature[] o() {
        return new Feature[]{com.google.android.gms.auth.a.f4956a};
    }

    @Override // com.google.android.gms.common.internal.b
    public final String r() {
        return "com.google.android.gms.auth.account.IWorkAccountService";
    }

    @Override // com.google.android.gms.common.internal.b
    public final String s() {
        return "com.google.android.gms.auth.account.workaccount.START";
    }
}
