package dh;

import android.os.IBinder;
import android.os.Parcel;
import s_a.s_b;
import s_a.s_c;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements s_c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f8610a;

    public a(IBinder iBinder) {
        this.f8610a = iBinder;
    }

    public final String a(String str, String str2, String str3) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(s_b.f13048s_a);
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            parcelObtain.writeString(str3);
            this.f8610a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f8610a;
    }
}
