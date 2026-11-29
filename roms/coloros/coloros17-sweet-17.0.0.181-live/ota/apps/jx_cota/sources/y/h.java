package y;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.core.content.UnusedAppRestrictionsBackportService;

/* JADX INFO: loaded from: classes.dex */
public final class h extends Binder implements x.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UnusedAppRestrictionsBackportService f10730a;

    public h(UnusedAppRestrictionsBackportService unusedAppRestrictionsBackportService) {
        this.f10730a = unusedAppRestrictionsBackportService;
        attachInterface(this, x.c.f10226e);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i10) {
        x.b bVar;
        String str = x.c.f10226e;
        if (i7 >= 1 && i7 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i7 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i7 != 1) {
            return super.onTransact(i7, parcel, parcel2, i10);
        }
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            bVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(x.b.d);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof x.b)) {
                x.a aVar = new x.a();
                aVar.f10225a = strongBinder;
                bVar = aVar;
            } else {
                bVar = (x.b) iInterfaceQueryLocalInterface;
            }
        }
        if (bVar == null) {
            return true;
        }
        this.f10730a.a();
        return true;
    }
}
