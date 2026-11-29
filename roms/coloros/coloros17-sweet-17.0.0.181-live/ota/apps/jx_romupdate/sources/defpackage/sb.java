package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.os.ResultReceiver;
import androidx.versionedparcelable.ParcelImpl;
import com.oplus.ota.shelf.RUSShelfInfo;
import com.oplus.ota.shelf.Request;
import com.oplus.ota.shelf.Response;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class sb implements Parcelable.Creator {
    public final /* synthetic */ int a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        e8 e8Var = null;
        switch (this.a) {
            case 0:
                ParcelImpl parcelImpl = new ParcelImpl();
                parcelImpl.a = new hg(parcel).g();
                VarHandle.storeStoreFence();
                return parcelImpl;
            case 1:
                RUSShelfInfo rUSShelfInfo = new RUSShelfInfo();
                rUSShelfInfo.l = false;
                rUSShelfInfo.m = null;
                rUSShelfInfo.a = parcel.readString();
                rUSShelfInfo.b = parcel.readString();
                rUSShelfInfo.c = parcel.readString();
                rUSShelfInfo.d = parcel.readString();
                rUSShelfInfo.e = parcel.readString();
                rUSShelfInfo.f = parcel.readString();
                rUSShelfInfo.h = parcel.readString();
                rUSShelfInfo.g = parcel.readArrayList(String.class.getClassLoader(), String.class);
                rUSShelfInfo.i = parcel.readInt();
                rUSShelfInfo.j = parcel.readInt();
                rUSShelfInfo.k = parcel.readString();
                return rUSShelfInfo;
            case 2:
                Request request = new Request();
                request.a = parcel.readString();
                request.b = parcel.readBundle(Request.class.getClassLoader());
                return request;
            case 3:
                Response response = new Response();
                response.a = parcel.readString();
                response.b = parcel.readInt();
                response.c = parcel.readBundle(Response.class.getClassLoader());
                return response;
            default:
                ResultReceiver resultReceiver = new ResultReceiver();
                IBinder strongBinder = parcel.readStrongBinder();
                int i = vc.a;
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("android.support.v4.os.IResultReceiver");
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof e8)) {
                        d8 d8Var = new d8();
                        d8Var.a = strongBinder;
                        e8Var = d8Var;
                    } else {
                        e8Var = (e8) iInterfaceQueryLocalInterface;
                    }
                }
                resultReceiver.a = e8Var;
                VarHandle.storeStoreFence();
                return resultReceiver;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ParcelImpl[i];
            case 1:
                return new RUSShelfInfo[i];
            case 2:
                return new Request[i];
            case 3:
                return new Response[i];
            default:
                return new ResultReceiver[i];
        }
    }
}
