package com.google.android.gms.common.internal;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class f extends com.google.android.gms.internal.auth.a implements ICancelToken {
    @Override // com.google.android.gms.common.internal.ICancelToken
    public final void cancel() {
        Parcel parcelB = b();
        try {
            this.f5205b.transact(2, parcelB, null, 1);
        } finally {
            parcelB.recycle();
        }
    }
}
