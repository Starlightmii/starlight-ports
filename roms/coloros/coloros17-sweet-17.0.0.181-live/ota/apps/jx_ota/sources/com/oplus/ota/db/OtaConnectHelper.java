package com.oplus.ota.db;

import android.content.ContentProviderClient;
import android.content.Context;
import android.os.Bundle;
import java.io.Serializable;
import java.util.Objects;
import java.util.Set;
import n8.g;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class OtaConnectHelper implements Serializable {
    public static int callGetUpdateEngineState(Context context) {
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(OTAExportUiProvider.f7939a);
        try {
            try {
                Objects.requireNonNull(contentProviderClientAcquireUnstableContentProviderClient);
                int i9 = contentProviderClientAcquireUnstableContentProviderClient.call("STRATEGY_METHOD", "STRATEGY_METHOD_GET_UPDATE_ENGINE_STATE", new Bundle()).getInt("STRATEGY_RETURN", 0);
                l.a(2, "OtaConnectHelper", "callGetUpdateEngineState ret : " + i9);
                contentProviderClientAcquireUnstableContentProviderClient.close();
                return i9;
            } catch (Exception e3) {
                l.d("OtaConnectHelper", e3.getMessage());
                e3.printStackTrace();
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                }
                return 0;
            }
        } catch (Throwable th) {
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                contentProviderClientAcquireUnstableContentProviderClient.close();
            }
            throw th;
        }
    }

    public static <T> T callReadFromSharedPreference(Context context, String str, int i9, String str2, T t4, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putString("SP_TYPE", str);
        bundle.putInt("SP_TYPE_PREF_MANAGER_OTHER_SP", i9);
        bundle.putString("SP_KEY_KEY_NAME", str2);
        if (z10) {
            bundle.putSerializable("SP_DEFAULT_VALUE", new SerializableSet((Set) t4));
        } else {
            g.d(bundle, "SP_DEFAULT_VALUE", t4);
        }
        bundle.putBoolean("SP_JUDGE_Set", z10);
        l.a(2, "OtaConnectHelper", "try to read from ota sp, the trans data[extras]: " + bundle.toString());
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(OTAExportUiProvider.f7939a);
        try {
            try {
                Objects.requireNonNull(contentProviderClientAcquireUnstableContentProviderClient);
                Object obj = contentProviderClientAcquireUnstableContentProviderClient.call("SP_METHOD", "SP_METHOD_READ", bundle).get(str2);
                if (obj == null) {
                    l.d("OtaConnectHelper", "bundle has not data,return defalut value.");
                } else {
                    t4 = (T) obj;
                }
                contentProviderClientAcquireUnstableContentProviderClient.close();
                return t4;
            } catch (Exception e3) {
                l.d("OtaConnectHelper", e3.getMessage());
                e3.printStackTrace();
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                }
                return t4;
            }
        } catch (Throwable th) {
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                contentProviderClientAcquireUnstableContentProviderClient.close();
            }
            throw th;
        }
    }

    public static boolean callRemoveAllToSharedPreference(Context context, String str, int i9) {
        Bundle bundle = new Bundle();
        bundle.putString("SP_TYPE", str);
        bundle.putInt("SP_TYPE_PREF_MANAGER_OTHER_SP", i9);
        l.a(2, "OtaConnectHelper", "try to write ota sp, the trans data[extras]: " + bundle.toString());
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(OTAExportUiProvider.f7939a);
        try {
            try {
                Objects.requireNonNull(contentProviderClientAcquireUnstableContentProviderClient);
                boolean z10 = contentProviderClientAcquireUnstableContentProviderClient.call("SP_METHOD", "SP_METHOD_REMOVE_ALL", bundle).getBoolean("SP_RETURN", false);
                l.a(2, "OtaConnectHelper", "removeAll : " + z10);
                contentProviderClientAcquireUnstableContentProviderClient.close();
                return z10;
            } catch (Exception e3) {
                l.d("OtaConnectHelper", e3.getMessage());
                e3.printStackTrace();
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                }
                return false;
            }
        } catch (Throwable th) {
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                contentProviderClientAcquireUnstableContentProviderClient.close();
            }
            throw th;
        }
    }

    public static boolean callRemoveKeyToSharedPreference(Context context, String str, int i9, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("SP_TYPE", str);
        bundle.putInt("SP_TYPE_PREF_MANAGER_OTHER_SP", i9);
        bundle.putString("SP_KEY_KEY_NAME", str2);
        l.a(2, "OtaConnectHelper", "try to write ota sp, the trans data[extras]: " + bundle.toString());
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(OTAExportUiProvider.f7939a);
        try {
            try {
                Objects.requireNonNull(contentProviderClientAcquireUnstableContentProviderClient);
                boolean z10 = contentProviderClientAcquireUnstableContentProviderClient.call("SP_METHOD", "SP_METHOD_REMOVE_KEY", bundle).getBoolean("SP_RETURN", false);
                l.a(2, "OtaConnectHelper", "call remove [" + str2 + "] : " + z10);
                contentProviderClientAcquireUnstableContentProviderClient.close();
                return z10;
            } catch (Exception e3) {
                l.d("OtaConnectHelper", e3.getMessage());
                e3.printStackTrace();
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                }
                return false;
            }
        } catch (Throwable th) {
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                contentProviderClientAcquireUnstableContentProviderClient.close();
            }
            throw th;
        }
    }

    public static <T> boolean callWriteToSharedPreference(Context context, String str, int i9, String str2, T t4, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putString("SP_TYPE", str);
        bundle.putInt("SP_TYPE_PREF_MANAGER_OTHER_SP", i9);
        bundle.putString("SP_KEY_KEY_NAME", str2);
        if (z10) {
            bundle.putSerializable("SP_DEFAULT_VALUE", new SerializableSet((Set) t4));
        } else {
            g.d(bundle, "SP_DEFAULT_VALUE", t4);
        }
        g.d(bundle, "SP_JUDGE_Set", Boolean.valueOf(z10));
        l.a(2, "OtaConnectHelper", "try to write ota sp, the trans data[extras]: " + bundle.toString());
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(OTAExportUiProvider.f7939a);
        try {
            try {
                Objects.requireNonNull(contentProviderClientAcquireUnstableContentProviderClient);
                boolean z11 = contentProviderClientAcquireUnstableContentProviderClient.call("SP_METHOD", "SP_METHOD_WRITE", bundle).getBoolean("SP_RETURN", false);
                l.a(2, "OtaConnectHelper", "write : " + z11);
                contentProviderClientAcquireUnstableContentProviderClient.close();
                return z11;
            } catch (Exception e3) {
                l.d("OtaConnectHelper", e3.getMessage());
                e3.printStackTrace();
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                }
                return false;
            }
        } catch (Throwable th) {
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                contentProviderClientAcquireUnstableContentProviderClient.close();
            }
            throw th;
        }
    }
}
