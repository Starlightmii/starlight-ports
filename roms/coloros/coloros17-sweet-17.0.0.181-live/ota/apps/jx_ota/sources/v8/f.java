package v8;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class f extends ConnectivityManager.NetworkCallback {
    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        super.onAvailable(network);
        i.h(q8.a.f12647a, network);
        e eVar = (e) i.f13402e.get();
        if (eVar.f13395a) {
            d.e("NetworkUtils", "onAvailable: connected (validated=" + eVar.f13396b + "). Notify to trigger check.");
            i.g(false);
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        super.onCapabilitiesChanged(network, networkCapabilities);
        if (networkCapabilities == null) {
            return;
        }
        boolean z10 = ((e) i.f13402e.get()).f13396b;
        boolean z11 = networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16);
        i.k(networkCapabilities);
        if (!z11 || z10) {
            return;
        }
        i.g(true);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        super.onLost(network);
        i.f13402e.set(new e(false, false, false, "UNKNOWN", SystemClock.elapsedRealtime()));
        i.a();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        super.onUnavailable();
        i.f13402e.set(new e(false, false, false, "UNKNOWN", SystemClock.elapsedRealtime()));
        i.a();
    }
}
