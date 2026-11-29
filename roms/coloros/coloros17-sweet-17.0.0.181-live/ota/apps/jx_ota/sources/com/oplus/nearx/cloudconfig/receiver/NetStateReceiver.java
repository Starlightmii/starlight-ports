package com.oplus.nearx.cloudconfig.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import androidx.view.e;
import com.oplus.nearx.cloudconfig.b;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.j;
import wb.a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/nearx/cloudconfig/receiver/NetStateReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "com.oplus.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
public final class NetStateReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f7894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f7895b;
    public static String c;
    public static boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicBoolean f7896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f7897f;

    static {
        new NetStateReceiver();
        f7894a = "NetStateReceiver";
        new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        f7895b = new WeakHashMap();
        c = "UNKNOWN";
        f7896e = new AtomicBoolean(false);
        f7897f = a.f13544a;
    }

    private NetStateReceiver() {
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        int subtype;
        AtomicBoolean atomicBoolean = f7896e;
        if (atomicBoolean.get()) {
            atomicBoolean.set(false);
            return;
        }
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent != null ? intent.getAction() : null)) {
            if (context != null) {
                byte b4 = -1;
                try {
                    Object systemService = context.getSystemService("connectivity");
                    if (systemService == null) {
                        throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
                    }
                    NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
                    if (activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected()) {
                        int type = activeNetworkInfo.getType();
                        if (type == 1) {
                            subtype = -101;
                        } else {
                            subtype = type == 0 ? activeNetworkInfo.getSubtype() : 0;
                        }
                    } else {
                        subtype = -1;
                    }
                    if (subtype != -1) {
                        if (subtype == -101) {
                            b4 = -101;
                        } else if (subtype == 1 || subtype == 2 || subtype == 4 || subtype == 7 || subtype == 11) {
                            b4 = 1;
                        } else if (subtype == 3 || subtype == 5 || subtype == 6 || subtype == 8 || subtype == 9 || subtype == 10 || subtype == 12 || subtype == 14 || subtype == 15) {
                            b4 = 2;
                        } else if (subtype == 13) {
                            b4 = 3;
                        } else {
                            b4 = subtype == 20 ? (byte) 4 : (byte) 0;
                        }
                    }
                    if (b4 == -101) {
                        str = "WIFI";
                    } else if (b4 == 1) {
                        str = "2G";
                    } else if (b4 == 2) {
                        str = "3G";
                    } else if (b4 == 3) {
                        str = "4G";
                    } else {
                        str = b4 == 4 ? "5G" : "UNKNOWN";
                    }
                } catch (Throwable unused) {
                }
            } else {
                str = "";
            }
            StringBuilder sbV = e.v("   收到网络状态变化广播 ,  当前网络状态是 ", str, "  上一次网络状态是 ");
            sbV.append(c);
            String str2 = f7894a;
            xb.a.a(str2, sbV.toString(), new Object[0]);
            if (!j.b(c, str)) {
                c = str;
            }
            if (!str.equals("UNKNOWN")) {
                b.f7888b.set(true);
            }
            if (d) {
                return;
            }
            d = true;
            xb.a.a(str2, "  10s后启动更新检查任务  ", new Object[0]);
            Handler handler = new Handler();
            a aVar = f7897f;
            handler.removeCallbacks(aVar);
            handler.postDelayed(aVar, 10000L);
        }
    }
}
