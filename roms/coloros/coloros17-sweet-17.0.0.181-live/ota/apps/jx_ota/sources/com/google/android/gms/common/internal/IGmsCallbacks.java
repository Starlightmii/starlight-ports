package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface IGmsCallbacks extends IInterface {
    void onPostInitComplete(int i9, IBinder iBinder, Bundle bundle) throws RemoteException;

    void zzb(int i9, Bundle bundle) throws RemoteException;

    void zzc(int i9, IBinder iBinder, zzj zzjVar) throws RemoteException;
}
