package cc;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.google.gson.h;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes.dex */
public final class e extends a8.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2915h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2916i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2917j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f2918k;

    public static String X(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager.checkPermission("android.permission.INTERNET", context.getPackageName()) != 0 || packageManager.checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0) {
            return "NOP";
        }
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && !inetAddressNextElement.isLinkLocalAddress()) {
                        String hostAddress = inetAddressNextElement.getHostAddress();
                        return hostAddress != null ? hostAddress : "";
                    }
                }
            }
            return "";
        } catch (Exception e3) {
            a.a.q(e3.toString());
            return "ERR";
        }
    }

    @Override // a8.e
    public final void R(h hVar) {
        h hVar2 = new h();
        hVar2.k("networkType", this.f2915h);
        hVar2.k("cellIP", this.f2916i);
        hVar2.i(Boolean.valueOf(this.f2917j), "isVpn");
        hVar2.k("vpnIP", this.f2918k);
        hVar.h("NetInfo", hVar2);
    }

    @Override // a8.e
    public final void r(Context context) {
        if (context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0) {
            this.f2915h = "NOP";
        } else {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            String subtypeName = "";
            if (connectivityManager != null) {
                try {
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo != null && activeNetworkInfo.getType() == 0) {
                        subtypeName = activeNetworkInfo.getSubtypeName();
                    }
                } catch (Exception e3) {
                    a.a.q(e3.toString());
                    subtypeName = "ERR";
                }
            }
            this.f2915h = subtypeName;
        }
        try {
            ConnectivityManager connectivityManager2 = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkCapabilities networkCapabilities = connectivityManager2.getNetworkCapabilities(connectivityManager2.getActiveNetwork());
            if (networkCapabilities != null && networkCapabilities.hasTransport(4)) {
                this.f2917j = true;
            }
        } catch (Exception e10) {
            a.a.q(e10.toString());
        }
        if (!TextUtils.isEmpty(this.f2915h)) {
            this.f2916i = X(context);
        } else if (this.f2917j) {
            this.f2918k = X(context);
        }
    }
}
