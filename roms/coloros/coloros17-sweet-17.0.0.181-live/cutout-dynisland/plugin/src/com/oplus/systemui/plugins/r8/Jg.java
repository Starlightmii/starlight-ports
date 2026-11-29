package com.oplus.systemui.plugins.r8;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.MultiInstanceInvalidationService;

/* JADX INFO: loaded from: classes2.dex */
public final class Jg extends Binder implements IInterface {
    public final /* synthetic */ MultiInstanceInvalidationService a;

    public Jg(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.a = multiInstanceInvalidationService;
        attachInterface(this, "androidx.room.IMultiInstanceInvalidationService");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        InterfaceC0343lc interfaceC0343lc = null;
        InterfaceC0343lc interfaceC0343lc2 = null;
        if (i == 1) {
            parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC0343lc)) {
                    C0315kc c0315kc = new C0315kc();
                    c0315kc.a = strongBinder;
                    interfaceC0343lc = c0315kc;
                } else {
                    interfaceC0343lc = (InterfaceC0343lc) iInterfaceQueryLocalInterface;
                }
            }
            String string = parcel.readString();
            int i3 = 0;
            if (string != null) {
                synchronized (this.a.d) {
                    try {
                        MultiInstanceInvalidationService multiInstanceInvalidationService = this.a;
                        int i4 = multiInstanceInvalidationService.b + 1;
                        multiInstanceInvalidationService.b = i4;
                        if (multiInstanceInvalidationService.d.register(interfaceC0343lc, Integer.valueOf(i4))) {
                            this.a.c.put(Integer.valueOf(i4), string);
                            i3 = i4;
                        } else {
                            this.a.b--;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            parcel2.writeNoException();
            parcel2.writeInt(i3);
            return true;
        }
        if (i == 2) {
            parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof InterfaceC0343lc)) {
                    C0315kc c0315kc2 = new C0315kc();
                    c0315kc2.a = strongBinder2;
                    interfaceC0343lc2 = c0315kc2;
                } else {
                    interfaceC0343lc2 = (InterfaceC0343lc) iInterfaceQueryLocalInterface2;
                }
            }
            int i5 = parcel.readInt();
            synchronized (this.a.d) {
                this.a.d.unregister(interfaceC0343lc2);
                this.a.c.remove(Integer.valueOf(i5));
            }
            parcel2.writeNoException();
            return true;
        }
        if (i != 3) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("androidx.room.IMultiInstanceInvalidationService");
            return true;
        }
        parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
        int i6 = parcel.readInt();
        String[] strArrCreateStringArray = parcel.createStringArray();
        synchronized (this.a.d) {
            try {
                String str = (String) this.a.c.get(Integer.valueOf(i6));
                if (str == null) {
                    Log.w("ROOM", "Remote invalidation client ID not registered");
                } else {
                    int iBeginBroadcast = this.a.d.beginBroadcast();
                    for (int i7 = 0; i7 < iBeginBroadcast; i7++) {
                        try {
                            Integer num = (Integer) this.a.d.getBroadcastCookie(i7);
                            int iIntValue = num.intValue();
                            String str2 = (String) this.a.c.get(num);
                            if (i6 != iIntValue && str.equals(str2)) {
                                try {
                                    ((InterfaceC0343lc) this.a.d.getBroadcastItem(i7)).a(strArrCreateStringArray);
                                } catch (RemoteException e) {
                                    Log.w("ROOM", "Error invoking a remote callback", e);
                                }
                            }
                        } catch (Throwable th2) {
                            this.a.d.finishBroadcast();
                            throw th2;
                        }
                    }
                    this.a.d.finishBroadcast();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return true;
    }
}
