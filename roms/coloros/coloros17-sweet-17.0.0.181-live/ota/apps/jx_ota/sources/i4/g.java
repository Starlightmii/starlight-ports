package i4;

import android.os.Parcel;
import com.google.android.gms.common.internal.zax;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes.dex */
public final class g extends com.google.android.gms.internal.auth.a {
    public final IObjectWrapper e(com.google.android.gms.dynamic.a aVar, zax zaxVar) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.c);
        int i9 = v4.b.f13362a;
        parcelObtain.writeStrongBinder(aVar.asBinder());
        parcelObtain.writeInt(1);
        zaxVar.writeToParcel(parcelObtain, 0);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            try {
                this.f5205b.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                parcelObtain.recycle();
                IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelObtain2.readStrongBinder());
                parcelObtain2.recycle();
                return iObjectWrapperAsInterface;
            } catch (RuntimeException e3) {
                parcelObtain2.recycle();
                throw e3;
            }
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }
}
