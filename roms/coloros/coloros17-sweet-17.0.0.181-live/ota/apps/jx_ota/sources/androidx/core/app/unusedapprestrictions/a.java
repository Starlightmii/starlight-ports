package androidx.core.app.unusedapprestrictions;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class a implements IUnusedAppRestrictionsBackportCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBinder f1353a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f1353a;
    }

    @Override // androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback
    public final void onIsPermissionRevocationEnabledForAppResult(boolean z10, boolean z11) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IUnusedAppRestrictionsBackportCallback.DESCRIPTOR);
            parcelObtain.writeInt(z10 ? 1 : 0);
            parcelObtain.writeInt(z11 ? 1 : 0);
            this.f1353a.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
