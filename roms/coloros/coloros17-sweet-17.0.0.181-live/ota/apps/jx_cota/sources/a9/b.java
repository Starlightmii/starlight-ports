package a9;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
import com.oplus.epona.Request;
import com.oplus.epona.Response;
import com.oplus.epona.d;
import com.oplus.epona.e;
import com.oplus.epona.f;
import java.util.ArrayDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Binder implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile b f187a;

    @Override // com.oplus.epona.d
    public final void a(Request request, f fVar) {
        t8.a aVar = com.oplus.epona.a.a().f5319f;
        aVar.getClass();
        t8.a aVar2 = new t8.a(aVar, request);
        a aVar3 = new a(0, fVar);
        y8.d dVar = new y8.d(aVar2, aVar3);
        if (((AtomicBoolean) aVar2.d).getAndSet(true)) {
            if (r9.a.f8699a) {
                Log.w("Epona->RealCall", "asyncExecute has been executed");
            }
            aVar3.onReceive(Response.a());
        }
        t8.a aVar4 = (t8.a) aVar2.f9424b;
        synchronized (aVar4) {
            try {
                if (((ArrayDeque) aVar4.d).size() < 64) {
                    ((ArrayDeque) aVar4.d).add(dVar);
                    ((ThreadPoolExecutor) aVar4.f9424b).execute(dVar);
                } else {
                    ((ArrayDeque) aVar4.f9425c).add(dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // com.oplus.epona.d
    public final Response b(Request request) {
        t8.a aVar = com.oplus.epona.a.a().f5319f;
        aVar.getClass();
        return new t8.a(aVar, request).i();
    }

    public final boolean c(int i7, Parcel parcel, Parcel parcel2, int i10) {
        if (i7 == 1598968902) {
            parcel2.writeString("com.oplus.epona.IRemoteTransfer");
            return true;
        }
        f fVar = null;
        if (i7 == 1) {
            parcel.enforceInterface("com.oplus.epona.IRemoteTransfer");
            Response responseB = b(parcel.readInt() != 0 ? Request.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            if (responseB != null) {
                parcel2.writeInt(1);
                responseB.writeToParcel(parcel2, 1);
            } else {
                parcel2.writeInt(0);
            }
            return true;
        }
        if (i7 != 2) {
            return super.onTransact(i7, parcel, parcel2, i10);
        }
        parcel.enforceInterface("com.oplus.epona.IRemoteTransfer");
        Request requestCreateFromParcel = parcel.readInt() != 0 ? Request.CREATOR.createFromParcel(parcel) : null;
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder != null) {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.oplus.epona.ITransferCallback");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof f)) {
                e eVar = new e();
                eVar.f5324a = strongBinder;
                fVar = eVar;
            } else {
                fVar = (f) iInterfaceQueryLocalInterface;
            }
        }
        a(requestCreateFromParcel, fVar);
        parcel2.writeNoException();
        return true;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i10) {
        try {
            return c(i7, parcel, parcel2, i10);
        } catch (RuntimeException e10) {
            r9.a.b("Epona->RemoteTransfer", "onTransact Exception: " + e10.toString(), new Object[0]);
            throw e10;
        }
    }
}
