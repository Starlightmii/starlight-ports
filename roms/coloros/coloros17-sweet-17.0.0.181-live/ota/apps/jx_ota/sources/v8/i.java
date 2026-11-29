package v8;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.SystemClock;
import com.oplus.drs.base.util.NetworkUtils$NetworkStateReceiver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;
import v8.e;
import v8.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static f f13400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static NetworkUtils$NetworkStateReceiver f13401b;
    public static volatile boolean c;
    public static final CopyOnWriteArrayList d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicReference f13402e = new AtomicReference(new e(false, false, false, "UNKNOWN", 0));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicReference f13403f = new AtomicReference(new g(0, 0));

    public static void a() {
        AtomicReference atomicReference;
        g gVar;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        do {
            atomicReference = f13403f;
            gVar = (g) atomicReference.get();
            if (gVar.f13398a == 2 && jElapsedRealtime - gVar.f13399b < 300) {
                return;
            }
        } while (!atomicReference.compareAndSet(gVar, new g(2, jElapsedRealtime)));
        Iterator it = d.iterator();
        while (it.hasNext()) {
            h hVar = (h) ((WeakReference) it.next()).get();
            if (hVar != null) {
                try {
                    hVar.a();
                } catch (Throwable th) {
                    d.i("NetworkUtils", "notifyNetDisconnected listener error: " + th);
                }
            }
        }
        b();
    }

    public static void b() {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = d;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            if (weakReference.get() == null) {
                arrayList.add(weakReference);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        copyOnWriteArrayList.removeAll(arrayList);
    }

    public static void c() {
        if (c) {
            return;
        }
        synchronized (i.class) {
            if (c) {
                return;
            }
            try {
                Context context = q8.a.f12647a;
                if (context == null) {
                    return;
                }
                try {
                    i(context, null);
                    h(context, null);
                    c = true;
                } catch (Throwable th) {
                    d.i("NetworkUtils", "ensureSelfListenerRegistered exception: " + th);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static String d() {
        c();
        e eVar = (e) f13402e.get();
        return (eVar.f13397e <= 0 || !eVar.f13395a) ? j() : eVar.d;
    }

    public static boolean e() {
        NetworkInfo activeNetworkInfo;
        c();
        e eVar = (e) f13402e.get();
        if (eVar.f13397e > 0) {
            return eVar.f13395a;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) q8.a.f12647a.getSystemService("connectivity");
            return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) ? false : true;
        } catch (Throwable th) {
            d.i("NetworkUtils", "isNetworkConnectedStrictInternal error: " + th);
            return false;
        }
    }

    public static boolean f() {
        NetworkInfo activeNetworkInfo;
        c();
        e eVar = (e) f13402e.get();
        if (eVar.f13397e > 0) {
            return eVar.c;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) q8.a.f12647a.getSystemService("connectivity");
            return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || activeNetworkInfo.getType() != 1) ? false : true;
        } catch (Throwable th) {
            d.i("NetworkUtils", "isWifiNetworkInternal error: " + th);
            return false;
        }
    }

    public static void g(boolean z10) {
        AtomicReference atomicReference;
        g gVar;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        do {
            atomicReference = f13403f;
            gVar = (g) atomicReference.get();
            boolean z11 = gVar.f13398a != 1;
            if (!z10 && !z11 && jElapsedRealtime - gVar.f13399b < 300) {
                return;
            }
        } while (!atomicReference.compareAndSet(gVar, new g(1, jElapsedRealtime)));
        Iterator it = d.iterator();
        while (it.hasNext()) {
            h hVar = (h) ((WeakReference) it.next()).get();
            if (hVar != null) {
                try {
                    hVar.b();
                } catch (Throwable th) {
                    d.i("NetworkUtils", "notifyNetConnectSuccess listener error: " + th);
                }
            }
        }
        b();
    }

    public static void h(Context context, Network network) {
        if (context == null) {
            return;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return;
            }
            if (network == null) {
                network = connectivityManager.getActiveNetwork();
            }
            if (network == null) {
                f13402e.set(new e(false, false, false, "UNKNOWN", SystemClock.elapsedRealtime()));
            } else {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                if (networkCapabilities == null) {
                    return;
                }
                k(networkCapabilities);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Type inference failed for: r4v6, types: [com.oplus.drs.base.util.NetworkUtils$NetworkStateReceiver] */
    public static void i(Context context, h hVar) {
        if (hVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = d;
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if (((h) ((WeakReference) it.next()).get()) == hVar) {
                    return;
                }
            }
            copyOnWriteArrayList.add(new WeakReference(hVar));
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (f13400a != null || connectivityManager == null) {
                return;
            }
            f fVar = new f();
            f13400a = fVar;
            connectivityManager.registerDefaultNetworkCallback(fVar);
        } catch (Exception e3) {
            d.i("NetworkUtils", "registerNetworkListener exception: " + e3.getMessage() + ", fallback to receiver.");
            if (f13401b == null) {
                f13401b = new BroadcastReceiver() { // from class: com.oplus.drs.base.util.NetworkUtils$NetworkStateReceiver
                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context2, Intent intent) {
                        if (context2 == null) {
                            return;
                        }
                        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent != null ? intent.getAction() : null)) {
                            i.h(context2, null);
                            if (((e) i.f13402e.get()).f13395a) {
                                i.g(false);
                            }
                        }
                    }
                };
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(f13401b, intentFilter);
            }
        }
    }

    public static String j() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) q8.a.f12647a.getSystemService("connectivity");
            if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return "MOBILE";
            }
            int type = activeNetworkInfo.getType();
            if (type == 1) {
                return "WIFI";
            }
            if (type != 0) {
                return "UNKNOWN";
            }
            int subtype = activeNetworkInfo.getSubtype();
            if (subtype == 20) {
                return "5G";
            }
            switch (subtype) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    return "2G";
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    return "3G";
                case 13:
                    return "4G";
                default:
                    return "UNKNOWN";
            }
        } catch (Throwable unused) {
            return "MOBILE";
        }
    }

    public static void k(NetworkCapabilities networkCapabilities) {
        String strJ;
        if (networkCapabilities == null) {
            return;
        }
        boolean z10 = networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16);
        boolean zHasTransport = networkCapabilities.hasTransport(1);
        if (zHasTransport) {
            strJ = "WIFI";
        } else {
            strJ = networkCapabilities.hasTransport(0) ? j() : "UNKNOWN";
        }
        f13402e.set(new e(true, z10, zHasTransport, strJ, SystemClock.elapsedRealtime()));
    }
}
