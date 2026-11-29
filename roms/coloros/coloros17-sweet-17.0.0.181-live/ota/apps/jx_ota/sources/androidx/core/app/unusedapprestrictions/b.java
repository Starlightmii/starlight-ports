package androidx.core.app.unusedapprestrictions;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class b implements IUnusedAppRestrictionsBackportService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBinder f1354a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f1354a;
    }

    @Override // androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService
    public final void isPermissionRevocationEnabledForApp(IUnusedAppRestrictionsBackportCallback iUnusedAppRestrictionsBackportCallback) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IUnusedAppRestrictionsBackportService.DESCRIPTOR);
            parcelObtain.writeStrongInterface(iUnusedAppRestrictionsBackportCallback);
            this.f1354a.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
