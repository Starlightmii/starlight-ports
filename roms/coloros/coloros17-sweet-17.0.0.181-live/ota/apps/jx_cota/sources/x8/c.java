package x8;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import com.oplus.epona.Call$Callback;
import com.oplus.epona.Response;
import com.oplus.epona.f;

/* JADX INFO: loaded from: classes.dex */
public final class c extends Binder implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f10701b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Call$Callback f10702a;

    public c(Call$Callback call$Callback) {
        this.f10702a = call$Callback;
        attachInterface(this, "com.oplus.epona.ITransferCallback");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // com.oplus.epona.f
    public final void onReceive(Response response) {
        this.f10702a.onReceive(response);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i10) {
        if (i7 == 1598968902) {
            parcel2.writeString("com.oplus.epona.ITransferCallback");
            return true;
        }
        if (i7 != 1) {
            return super.onTransact(i7, parcel, parcel2, i10);
        }
        parcel.enforceInterface("com.oplus.epona.ITransferCallback");
        onReceive(parcel.readInt() != 0 ? Response.CREATOR.createFromParcel(parcel) : null);
        parcel2.writeNoException();
        return true;
    }
}
