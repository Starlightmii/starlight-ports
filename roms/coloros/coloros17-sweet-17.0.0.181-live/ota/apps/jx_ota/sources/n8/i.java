package n8;

import android.app.job.JobService;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.oplus.otaui.activity.BaseActivity;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static int a(BaseActivity baseActivity) {
        ConnectivityManager connectivityManager;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        if (c(baseActivity)) {
            l.c("CommonUtil", "NETWORK_CONNECT_OK_STR");
            return -1;
        }
        if (baseActivity == null || (connectivityManager = (ConnectivityManager) baseActivity.getSystemService("connectivity")) == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasCapability(17)) {
            l.c("CommonUtil", "NO_NETWORK_CONNECT_STR");
            return 3;
        }
        l.c("CommonUtil", "WLAN_NEED_LOGIN_STR");
        return 2;
    }

    public static int b(Context context) {
        NetworkInfo.State state;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
            return 0;
        }
        NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
        NetworkInfo.State state2 = networkInfo == null ? NetworkInfo.State.UNKNOWN : networkInfo.getState();
        NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(0);
        NetworkInfo.State state3 = networkInfo2 == null ? NetworkInfo.State.UNKNOWN : networkInfo2.getState();
        NetworkInfo networkInfo3 = connectivityManager.getNetworkInfo(7);
        NetworkInfo.State state4 = networkInfo3 == null ? NetworkInfo.State.UNKNOWN : networkInfo3.getState();
        NetworkInfo networkInfo4 = connectivityManager.getNetworkInfo(9);
        NetworkInfo.State state5 = networkInfo4 == null ? NetworkInfo.State.UNKNOWN : networkInfo4.getState();
        NetworkInfo.State state6 = NetworkInfo.State.CONNECTED;
        if (state2 != state6 && state2 != (state = NetworkInfo.State.CONNECTING)) {
            if (state4 != state6 && state4 != state) {
                if (state3 == state6 || state3 == state) {
                    return 1;
                }
                return (state5 == state6 || state5 == state) ? 3 : 0;
            }
            l.c("CommonUtil", "BT CONNECTED");
        }
        return 2;
    }

    public static boolean c(Context context) {
        if (context == null) {
            l.c("CommonUtil", "isNetworkAvailable: false, context is null");
            return false;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            l.c("CommonUtil", "isNetworkAvailable: false, ConnectivityManager is null");
            return false;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            l.c("CommonUtil", "isNetworkAvailable: false, no active default network");
            return false;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null) {
            l.c("CommonUtil", "isNetworkAvailable: false, NetworkCapabilities is null for active network");
            return false;
        }
        if (!networkCapabilities.hasCapability(12)) {
            l.c("CommonUtil", "isNetworkAvailable: false, missing NET_CAPABILITY_INTERNET (no general Internet access)");
            return false;
        }
        if (!networkCapabilities.hasCapability(21)) {
            l.c("CommonUtil", "isNetworkAvailable: false, network is suspended (missing NET_CAPABILITY_NOT_SUSPENDED)");
            return false;
        }
        if (networkCapabilities.hasCapability(17)) {
            l.c("CommonUtil", "isNetworkAvailable: false, captive portal (NET_CAPABILITY_CAPTIVE_PORTAL)");
            return false;
        }
        if (networkCapabilities.hasCapability(16)) {
            return true;
        }
        l.c("CommonUtil", "isNetworkAvailable: false, not validated yet (missing NET_CAPABILITY_VALIDATED)");
        return false;
    }

    public static boolean d(JobService jobService) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) jobService.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
            return false;
        }
        int type = activeNetworkInfo.getType();
        if (type == 0 || type == 2 || type == 3 || type == 4 || type == 5) {
            String extraInfo = activeNetworkInfo.getExtraInfo();
            if (!"uniwap".equals(extraInfo)) {
                "3gwap".equals(extraInfo);
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    public static boolean e(Context context) {
        WifiConfiguration next;
        WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
        WifiInfo connectionInfo = wifiManager.getConnectionInfo();
        if (connectionInfo != null) {
            int networkId = connectionInfo.getNetworkId();
            List<WifiConfiguration> configuredNetworks = wifiManager.getConfiguredNetworks();
            if (configuredNetworks != null) {
                Iterator<WifiConfiguration> it = configuredNetworks.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (next.networkId == networkId) {
                    }
                }
                next = null;
            } else {
                next = null;
            }
        } else {
            next = null;
        }
        return WifiConfiguration.isMetered(next, connectionInfo);
    }
}
