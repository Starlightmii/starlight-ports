package com.oplus.systemui.plugins.r8;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.kc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0315kc implements InterfaceC0343lc {
    public IBinder a;

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0343lc
    public final void a(String[] strArr) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationCallback");
            parcelObtain.writeStringArray(strArr);
            if (!this.a.transact(1, parcelObtain, null, 1)) {
                int i = Hg.a;
            }
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }
}
