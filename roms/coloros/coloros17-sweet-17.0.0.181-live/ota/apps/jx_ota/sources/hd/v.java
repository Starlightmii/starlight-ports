package hd;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public final class v {
    public static final int c = SystemProperties.getInt("persist.sys.horae.enable", 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBinder f9697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public eh.a f9698b;

    public static v c() {
        return u.f9696a;
    }

    public final synchronized IBinder a() {
        IBinder iBinderCheckService = ServiceManager.checkService("horae");
        this.f9697a = iBinderCheckService;
        if (iBinderCheckService != null) {
            try {
                iBinderCheckService.linkToDeath(this.f9698b, 0);
            } catch (RemoteException unused) {
                this.f9697a = null;
            }
        }
        return this.f9697a;
    }

    public final float b() {
        if (c == 0) {
            n8.l.d("SkinThermalTemperatureUtils", "horae is not open");
        } else {
            if (this.f9697a != null || a() != null) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.oplus.horae.IHoraeService");
                    this.f9697a.transact(17, parcelObtain, parcelObtain2, 0);
                    float f3 = parcelObtain2.readFloat();
                    n8.l.c("SkinThermalTemperatureUtils", "get temperature= " + f3);
                    return f3;
                } catch (Exception e3) {
                    n8.l.c("SkinThermalTemperatureUtils", "get SkinThermal has Exception : " + e3);
                    return -1.0f;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
            n8.l.d("SkinThermalTemperatureUtils", "Cannot connect to HoraeService");
        }
        return -1.0f;
    }
}
