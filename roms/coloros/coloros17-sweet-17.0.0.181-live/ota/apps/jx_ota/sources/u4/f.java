package u4;

import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes.dex */
public final class f extends com.google.android.gms.internal.auth.a {
    public final IObjectWrapper e(com.google.android.gms.dynamic.a aVar, int i9) {
        Parcel parcelB = b();
        com.google.android.gms.internal.common.e.c(parcelB, aVar);
        parcelB.writeString("com.google.android.gms.googlecertificates");
        parcelB.writeInt(i9);
        Parcel parcelA = a(2, parcelB);
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelA.readStrongBinder());
        parcelA.recycle();
        return iObjectWrapperAsInterface;
    }

    public final IObjectWrapper f(com.google.android.gms.dynamic.a aVar, int i9) {
        Parcel parcelB = b();
        com.google.android.gms.internal.common.e.c(parcelB, aVar);
        parcelB.writeString("com.google.android.gms.googlecertificates");
        parcelB.writeInt(i9);
        Parcel parcelA = a(4, parcelB);
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelA.readStrongBinder());
        parcelA.recycle();
        return iObjectWrapperAsInterface;
    }

    public final IObjectWrapper g(com.google.android.gms.dynamic.a aVar, boolean z10, long j2) {
        Parcel parcelB = b();
        com.google.android.gms.internal.common.e.c(parcelB, aVar);
        parcelB.writeString("com.google.android.gms.googlecertificates");
        parcelB.writeInt(z10 ? 1 : 0);
        parcelB.writeLong(j2);
        Parcel parcelA = a(7, parcelB);
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelA.readStrongBinder());
        parcelA.recycle();
        return iObjectWrapperAsInterface;
    }

    public final IObjectWrapper h(com.google.android.gms.dynamic.a aVar, int i9, com.google.android.gms.dynamic.a aVar2) {
        Parcel parcelB = b();
        com.google.android.gms.internal.common.e.c(parcelB, aVar);
        parcelB.writeString("com.google.android.gms.googlecertificates");
        parcelB.writeInt(i9);
        com.google.android.gms.internal.common.e.c(parcelB, aVar2);
        Parcel parcelA = a(8, parcelB);
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelA.readStrongBinder());
        parcelA.recycle();
        return iObjectWrapperAsInterface;
    }
}
