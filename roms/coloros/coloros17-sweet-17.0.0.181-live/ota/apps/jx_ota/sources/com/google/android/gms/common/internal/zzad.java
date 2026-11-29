package com.google.android.gms.common.internal;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.zzp;
import com.google.android.gms.common.zzr;
import com.google.android.gms.common.zzt;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes.dex */
public interface zzad extends IInterface {
    boolean zze(zzt zztVar, IObjectWrapper iObjectWrapper) throws RemoteException;

    zzr zzf(zzp zzpVar) throws RemoteException;

    boolean zzg() throws RemoteException;

    zzr zzh(zzp zzpVar) throws RemoteException;

    boolean zzi() throws RemoteException;
}
