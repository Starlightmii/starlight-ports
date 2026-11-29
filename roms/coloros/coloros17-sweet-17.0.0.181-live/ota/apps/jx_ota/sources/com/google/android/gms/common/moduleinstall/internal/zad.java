package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import v4.a;
import v4.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class zad extends a implements zae {
    public zad() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks");
    }

    @Override // v4.a
    public final boolean zaa(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
        if (i9 == 1) {
            Status status = (Status) b.a(parcel, Status.CREATOR);
            ModuleAvailabilityResponse moduleAvailabilityResponse = (ModuleAvailabilityResponse) b.a(parcel, ModuleAvailabilityResponse.CREATOR);
            b.b(parcel);
            zae(status, moduleAvailabilityResponse);
        } else if (i9 == 2) {
            Status status2 = (Status) b.a(parcel, Status.CREATOR);
            ModuleInstallResponse moduleInstallResponse = (ModuleInstallResponse) b.a(parcel, ModuleInstallResponse.CREATOR);
            b.b(parcel);
            zad(status2, moduleInstallResponse);
        } else if (i9 == 3) {
            Status status3 = (Status) b.a(parcel, Status.CREATOR);
            ModuleInstallIntentResponse moduleInstallIntentResponse = (ModuleInstallIntentResponse) b.a(parcel, ModuleInstallIntentResponse.CREATOR);
            b.b(parcel);
            zac(status3, moduleInstallIntentResponse);
        } else {
            if (i9 != 4) {
                return false;
            }
            Status status4 = (Status) b.a(parcel, Status.CREATOR);
            b.b(parcel);
            zab(status4);
        }
        return true;
    }
}
