package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface IAccountAccessor extends IInterface {

    public static abstract class Stub extends com.google.android.gms.internal.common.d implements IAccountAccessor {
        public Stub() {
            super("com.google.android.gms.common.internal.IAccountAccessor");
        }

        public static IAccountAccessor asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            return iInterfaceQueryLocalInterface instanceof IAccountAccessor ? (IAccountAccessor) iInterfaceQueryLocalInterface : new e(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
        }

        @Override // com.google.android.gms.internal.common.d
        public final boolean zza(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
            if (i9 != 2) {
                return false;
            }
            Account accountZzb = zzb();
            parcel2.writeNoException();
            int i11 = com.google.android.gms.internal.common.e.f5238a;
            if (accountZzb == null) {
                parcel2.writeInt(0);
            } else {
                parcel2.writeInt(1);
                accountZzb.writeToParcel(parcel2, 1);
            }
            return true;
        }
    }

    Account zzb() throws RemoteException;
}
