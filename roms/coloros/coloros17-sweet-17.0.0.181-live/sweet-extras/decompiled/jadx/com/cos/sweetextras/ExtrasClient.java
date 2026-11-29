package com.cos.sweetextras;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ServiceManager;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ExtrasClient {
    private static final String DESCRIPTOR = "vendor.cos.extras.ICosExtras";
    private static final String SERVICE_NAME = "vendor.cos.extras.ICosExtras/default";
    private static final String TAG = "CosSweetExtras";
    private static final int TX_CLEAR_KEYBOX = 2;
    private static final int TX_CLEAR_PATCH = 8;
    private static final int TX_CLEAR_PIF = 4;
    private static final int TX_CLEAR_TARGETS = 6;
    private static final int TX_GET_CONFIG = 9;
    private static final int TX_RESTART_SYSUI = 11;
    private static final int TX_SET_BLUR_LEVEL = 10;
    private static final int TX_SET_KEYBOX = 1;
    private static final int TX_SET_PATCH = 7;
    private static final int TX_SET_PIF = 3;
    private static final int TX_SET_TARGETS = 5;

    private static IBinder getService() {
        try {
            return ServiceManager.getService(SERVICE_NAME);
        } catch (Throwable th) {
            Log.e(TAG, "ServiceManager.getService failed", th);
            return null;
        }
    }

    private static a transactStr(int i, String str) {
        IBinder service = getService();
        if (service == null) {
            return new a(-19, "ICosExtras service unavailable");
        }
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(DESCRIPTOR);
            if (str != null) {
                parcelObtain.writeString(str);
            }
            if (!service.transact(i, parcelObtain, parcelObtain2, 0)) {
                a aVar = new a(-5, "Binder transact returned false");
                parcelObtain2.recycle();
                parcelObtain.recycle();
                return aVar;
            }
            parcelObtain2.readException();
            a aVar2 = new a(parcelObtain2.readInt(), parcelObtain2.readString());
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return aVar2;
        } catch (Throwable th) {
            try {
                Log.e(TAG, "Binder tx=" + i + " failed", th);
                return new a(-1, String.valueOf(th.getMessage()));
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    public static a setKeybox(String str) {
        return transactStr(1, str);
    }

    public static a clearKeybox() {
        return transactStr(2, null);
    }

    public static a setPif(String str) {
        return transactStr(3, str);
    }

    public static a clearPif() {
        return transactStr(4, null);
    }

    public static a setTargets(String str) {
        return transactStr(5, str);
    }

    public static a clearTargets() {
        return transactStr(6, null);
    }

    public static a setPatch(String str) {
        return transactStr(7, str);
    }

    public static a clearPatch() {
        return transactStr(8, null);
    }

    public static a getConfig(String str) {
        return transactStr(9, str);
    }

    public static a restartSystemUi() {
        return transactStr(11, null);
    }

    public static a setBlurLevel(int i, boolean z) {
        IBinder service = getService();
        if (service == null) {
            return new a(-19, "ICosExtras service unavailable");
        }
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(DESCRIPTOR);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(z ? 1 : 0);
            if (!service.transact(10, parcelObtain, parcelObtain2, 0)) {
                a aVar = new a(-5, "Binder transact returned false");
                parcelObtain2.recycle();
                parcelObtain.recycle();
                return aVar;
            }
            parcelObtain2.readException();
            a aVar2 = new a(parcelObtain2.readInt(), parcelObtain2.readString());
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return aVar2;
        } catch (Throwable th) {
            try {
                Log.e(TAG, "setBlurLevel failed", th);
                return new a(-1, String.valueOf(th.getMessage()));
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    public static Map getStatusMap() {
        HashMap map = new HashMap();
        a config = getConfig("status");
        boolean zA = config.a();
        String str = config.b;
        if (!zA || str == null) {
            if (str == null) {
                str = "unavailable";
            }
            map.put("_error", str);
            return map;
        }
        for (String str2 : str.split("\\r?\\n")) {
            int iIndexOf = str2.indexOf(61);
            if (iIndexOf > 0) {
                map.put(str2.substring(0, iIndexOf).trim(), str2.substring(iIndexOf + 1).trim());
            }
        }
        return map;
    }
}
