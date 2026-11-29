package dh;

import android.os.IBinder;
import android.os.Parcel;
import s_a.s_e;
import s_a.s_f;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements s_f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f8611a;

    public b(IBinder iBinder) {
        this.f8611a = iBinder;
    }

    public final String a(String str, String str2, String str3) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.oplus.stdid.IStdID");
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            parcelObtain.writeString(str3);
            if (!this.f8611a.transact(1, parcelObtain, parcelObtain2, 0)) {
                int i9 = s_e.f13049s_a;
            }
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f8611a;
    }
}
