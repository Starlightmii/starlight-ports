package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.moduleinstall.ModuleInstallStatusUpdate;
import v4.a;
import v4.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class zag extends a implements zah {
    public zag() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallStatusListener");
    }

    @Override // v4.a
    public final boolean zaa(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
        if (i9 != 1) {
            return false;
        }
        ModuleInstallStatusUpdate moduleInstallStatusUpdate = (ModuleInstallStatusUpdate) b.a(parcel, ModuleInstallStatusUpdate.CREATOR);
        b.b(parcel);
        zab(moduleInstallStatusUpdate);
        return true;
    }
}
