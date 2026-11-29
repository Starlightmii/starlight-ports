package defpackage;

import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.Parcel;
import android.text.TextUtils;
import com.oplus.ota.shelf.RUSShelfService;
import com.oplus.ota.shelf.Request;
import com.oplus.ota.shelf.Response;
import com.oplusos.romupdate.service.UpdateService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class dc extends Binder implements IInterface {
    public RUSShelfService a;
    public bc b;
    public HashMap c;
    public cc d;
    public boolean e;

    public final void a(List list, String str, int i) {
        HashMap map = this.c;
        try {
            Response response = new Response();
            response.b = i;
            response.a = str;
            if (list instanceof ArrayList) {
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList("sotaRUSResult", (ArrayList) list);
                response.c = bundle;
                w7 w7Var = (w7) map.get(str);
                if (w7Var == null) {
                    return;
                }
                nb.a("RUSShelfServiceImpl", "callback method：" + str + " response:" + response);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.oplus.ota.shelf.ICallObserver");
                    parcelObtain.writeInt(1);
                    response.writeToParcel(parcelObtain, 0);
                    w7Var.a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
        } catch (Exception e) {
            nb.b("RUSShelfServiceImpl", "onFeedbackResult failed: " + e.getMessage());
        }
        map.remove(str);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("com.oplus.ota.shelf.IShelfCtrl");
        }
        if (i == 1598968902) {
            parcel2.writeString("com.oplus.ota.shelf.IShelfCtrl");
            return true;
        }
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        w7 w7Var = null;
        Request requestCreateFromParcel = parcel.readInt() != 0 ? Request.CREATOR.createFromParcel(parcel) : null;
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder != null) {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.oplus.ota.shelf.ICallObserver");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof w7)) {
                w7Var = new w7();
                w7Var.a = strongBinder;
            } else {
                w7Var = (w7) iInterfaceQueryLocalInterface;
            }
        }
        RUSShelfService rUSShelfService = this.a;
        HashMap map = this.c;
        cc ccVar = this.d;
        int callingUid = Binder.getCallingUid();
        int i3 = callingUid % 100000;
        nb.a("RUSShelfServiceImpl", "call oplus uid = " + i3 + "(" + callingUid + ")");
        if (i3 == 1000 || i3 == 0) {
            nb.a("RUSShelfServiceImpl", "uid is " + i3 + ", can write");
        } else {
            String nameForUid = rUSShelfService.getPackageManager().getNameForUid(i3);
            if (!"com.oplus.ota".equals(nameForUid)) {
                throw new SecurityException("Permission denial: romupdate service can not be modified by package:" + nameForUid);
            }
        }
        if (requestCreateFromParcel == null) {
            nb.a("RUSShelfServiceImpl", "request is null, return.");
            return true;
        }
        Bundle bundle = requestCreateFromParcel.b;
        String str = requestCreateFromParcel.a;
        if (TextUtils.isEmpty(str)) {
            nb.a("RUSShelfServiceImpl", "method is null, return.");
            return true;
        }
        if (map.get(str) != null) {
            nb.a("RUSShelfServiceImpl", "method has observer, return.");
            return true;
        }
        map.put(str, w7Var);
        nb.a("RUSShelfServiceImpl", "call method:" + str);
        str.getClass();
        switch (str) {
            case "sotaNotifyRUSUpdate":
                ccVar.sendMessage(ccVar.obtainMessage(102));
                return true;
            case "sotaRusInstall":
                eg.a(rUSShelfService);
                Intent intent = new Intent();
                intent.putExtra("limit_rus_update", true);
                intent.setClass(rUSShelfService, UpdateService.class);
                rUSShelfService.startService(intent);
                Message messageObtainMessage = ccVar.obtainMessage(101);
                messageObtainMessage.setData(bundle);
                if (!this.e) {
                    ccVar.sendMessage(messageObtainMessage);
                    return true;
                }
                this.e = false;
                ccVar.sendMessageDelayed(messageObtainMessage, 50L);
                return true;
            case "sotaQueryRUSInfos":
                Message messageObtainMessage2 = ccVar.obtainMessage(103);
                messageObtainMessage2.setData(bundle);
                ccVar.sendMessage(messageObtainMessage2);
                return true;
            default:
                map.remove(str);
                return true;
        }
    }
}
