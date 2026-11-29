package com.oplusos.sau.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Base64;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes2.dex */
public interface b extends IInterface {

    public static abstract class a extends Binder implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static String f8385a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final int f8386b = 1;
        static final int c = 2;
        static final int d = 3;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final int f8387e = 4;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final int f8388f = 5;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final int f8389g = 6;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        static final int f8390h = 7;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final int f8391i = 8;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final int f8392j = 9;

        static {
            Charset charset = StandardCharsets.UTF_8;
            f8385a = new String(Base64.decode("Y29tLmNvbG9yb3Muc2F1LmFpZGwuSVVwZGF0ZUFwcE9ic2VydmVy".getBytes(charset), 2), charset);
        }

        public a() {
            attachInterface(this, f8385a);
        }

        public static void b() {
            f8385a = "com.oplusos.sau.aidl.IUpdateAppObserver";
        }

        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
            String str = f8385a;
            if (i9 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i9) {
                case 1:
                    parcel.enforceInterface(str);
                    a(parcel.readString(), parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface(str);
                    a(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface(str);
                    a(parcel.readString(), parcel.readInt() != 0 ? (AppUpdateInfo) AppUpdateInfo.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface(str);
                    d(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface(str);
                    b(parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface(str);
                    c(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface(str);
                    a(parcel.readString(), parcel.readInt() != 0 ? (DataresUpdateInfo) DataresUpdateInfo.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface(str);
                    a(parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 9:
                    parcel.enforceInterface(str);
                    b(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i9, parcel, parcel2, i10);
            }
        }

        public static b a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f8385a);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof b)) {
                return (b) iInterfaceQueryLocalInterface;
            }
            d dVar = new d();
            dVar.f8394a = iBinder;
            return dVar;
        }
    }

    void a(String str, int i9) throws RemoteException;

    void a(String str, int i9, String str2) throws RemoteException;

    void a(String str, long j2, long j3, long j4, int i9) throws RemoteException;

    void a(String str, AppUpdateInfo appUpdateInfo) throws RemoteException;

    void a(String str, DataresUpdateInfo dataresUpdateInfo) throws RemoteException;

    void b(String str, int i9) throws RemoteException;

    void b(String str, long j2, long j3, long j4, int i9) throws RemoteException;

    void c(String str, int i9) throws RemoteException;

    void d(String str, int i9) throws RemoteException;
}
