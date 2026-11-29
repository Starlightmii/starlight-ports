package com.google.android.gms.internal.deviceposture;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.auth.managed.deviceposture.PrepareEnvironmentResponse;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public interface zzf extends IInterface {
    void zzb() throws RemoteException;

    void zzc(Status status, PrepareEnvironmentResponse prepareEnvironmentResponse) throws RemoteException;
}
