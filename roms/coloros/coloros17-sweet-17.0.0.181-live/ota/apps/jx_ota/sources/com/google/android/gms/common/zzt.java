package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zzw;
import com.google.android.gms.dynamic.IObjectWrapper;
import e4.b;
import f4.i;
import s4.a;

/* JADX INFO: loaded from: classes.dex */
public final class zzt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzt> CREATOR = new b(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f5200b;
    public final boolean c;
    public final boolean d;

    public zzt(String str, i iVar, boolean z10, boolean z11) {
        this.f5199a = str;
        this.f5200b = iVar;
        this.c = z10;
        this.d = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = a.i0(20293, parcel);
        a.d0(parcel, 1, this.f5199a, false);
        i iVar = this.f5200b;
        if (iVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            iVar = null;
        }
        a.a0(parcel, 2, iVar);
        a.h0(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        a.h0(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        a.j0(parcel, iI0);
    }

    public zzt(String str, IBinder iBinder, boolean z10, boolean z11) {
        this.f5199a = str;
        i iVar = null;
        if (iBinder != null) {
            try {
                IObjectWrapper iObjectWrapperZzd = zzw.zzg(iBinder).zzd();
                byte[] bArr = iObjectWrapperZzd == null ? null : (byte[]) com.google.android.gms.dynamic.a.a(iObjectWrapperZzd);
                if (bArr != null) {
                    iVar = new i(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e3) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e3);
            }
        }
        this.f5200b = iVar;
        this.c = z10;
        this.d = z11;
    }
}
