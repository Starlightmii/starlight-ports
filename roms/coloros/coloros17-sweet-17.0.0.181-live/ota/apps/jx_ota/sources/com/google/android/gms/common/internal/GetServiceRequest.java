package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class GetServiceRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GetServiceRequest> CREATOR = new e4.b(21);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Scope[] f5079u = new Scope[0];

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Feature[] f5080v = new Feature[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5082b;
    public final int c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IBinder f5083e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Scope[] f5084f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bundle f5085g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Account f5086h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Feature[] f5087i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Feature[] f5088j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f5089p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f5090r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f5091s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String f5092t;

    public GetServiceRequest(int i9, int i10, int i11, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, Feature[] featureArr, Feature[] featureArr2, boolean z10, int i12, boolean z11, String str2) {
        scopeArr = scopeArr == null ? f5079u : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        Feature[] featureArr3 = f5080v;
        featureArr = featureArr == null ? featureArr3 : featureArr;
        featureArr2 = featureArr2 == null ? featureArr3 : featureArr2;
        this.f5081a = i9;
        this.f5082b = i10;
        this.c = i11;
        if ("com.google.android.gms".equals(str)) {
            this.d = "com.google.android.gms";
        } else {
            this.d = str;
        }
        if (i9 < 2) {
            Account accountZzb = null;
            if (iBinder != null) {
                IAccountAccessor iAccountAccessorAsInterface = IAccountAccessor.Stub.asInterface(iBinder);
                int i13 = a.f5105a;
                if (iAccountAccessorAsInterface != null) {
                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        try {
                            accountZzb = iAccountAccessorAsInterface.zzb();
                        } catch (RemoteException unused) {
                            Log.w("AccountAccessor", "Remote account accessor probably died");
                        }
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    } catch (Throwable th) {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        throw th;
                    }
                }
            }
            this.f5086h = accountZzb;
        } else {
            this.f5083e = iBinder;
            this.f5086h = account;
        }
        this.f5084f = scopeArr;
        this.f5085g = bundle;
        this.f5087i = featureArr;
        this.f5088j = featureArr2;
        this.f5089p = z10;
        this.f5090r = i12;
        this.f5091s = z11;
        this.f5092t = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        e4.b.a(this, parcel, i9);
    }
}
