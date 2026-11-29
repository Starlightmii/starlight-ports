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
public interface a extends IInterface {

    /* JADX INFO: renamed from: com.oplusos.sau.aidl.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0016a extends Binder implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static String f8371a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final int f8372b = 1;
        static final int c = 2;
        static final int d = 3;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final int f8373e = 4;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final int f8374f = 5;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final int f8375g = 6;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        static final int f8376h = 7;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final int f8377i = 8;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final int f8378j = 9;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final int f8379k = 10;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final int f8380l = 11;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final int f8381m = 12;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final int f8382n = 13;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final int f8383o = 14;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final int f8384p = 15;

        static {
            Charset charset = StandardCharsets.UTF_8;
            f8371a = new String(Base64.decode("Y29tLmNvbG9yb3Muc2F1LmFpZGwuSVNhdVVwZGF0ZUFpZGxJbnRlcmZhY2U=".getBytes(charset), 2), charset);
        }

        public AbstractBinderC0016a() {
            attachInterface(this, f8371a);
        }

        public static void b() {
            f8371a = "com.oplusos.sau.aidl.ISauUpdateAidlInterface";
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
            String str = f8371a;
            if (i9 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i9) {
                case 1:
                    parcel.enforceInterface(str);
                    e(parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface(str);
                    d(parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface(str);
                    c(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface(str);
                    e(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface(str);
                    f(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface(str);
                    f(parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface(str);
                    a(parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface(str);
                    b(parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 9:
                    parcel.enforceInterface(str);
                    d(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 10:
                    parcel.enforceInterface(str);
                    a(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 11:
                    parcel.enforceInterface(str);
                    b(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 12:
                    parcel.enforceInterface(str);
                    g(parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 13:
                    parcel.enforceInterface(str);
                    b(parcel.readString(), b.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 14:
                    parcel.enforceInterface(str);
                    a(parcel.readString(), b.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 15:
                    parcel.enforceInterface(str);
                    c(parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i9, parcel, parcel2, i10);
            }
        }

        public static a a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f8371a);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof a)) {
                return (a) iInterfaceQueryLocalInterface;
            }
            c cVar = new c();
            cVar.f8393a = iBinder;
            return cVar;
        }
    }

    void a(String str, b bVar) throws RemoteException;

    void a(String str, String str2) throws RemoteException;

    void a(String str, String str2, int i9) throws RemoteException;

    void b(String str, b bVar) throws RemoteException;

    void b(String str, String str2) throws RemoteException;

    void b(String str, String str2, int i9) throws RemoteException;

    void c(String str, String str2) throws RemoteException;

    void c(String str, String str2, int i9) throws RemoteException;

    void d(String str, String str2) throws RemoteException;

    void d(String str, String str2, int i9) throws RemoteException;

    void e(String str, String str2) throws RemoteException;

    void e(String str, String str2, int i9) throws RemoteException;

    void f(String str, String str2) throws RemoteException;

    void f(String str, String str2, int i9) throws RemoteException;

    void g(String str, String str2, int i9) throws RemoteException;
}
