package com.bumptech.glide.manager;

import android.net.ConnectivityManager;
import android.net.Network;
import com.oplus.cota.CotaApplication;
import com.oplus.cota.util.networkmonitor.bean.NetworkState;

/* JADX INFO: loaded from: classes.dex */
public final class m extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2986b;

    public /* synthetic */ m(int i7, Object obj) {
        this.f2985a = i7;
        this.f2986b = obj;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        NetworkState networkState;
        switch (this.f2985a) {
            case 0:
                s3.o.f().post(new l(this, true));
                break;
            default:
                super.onAvailable(network);
                t8.a aVar = (t8.a) this.f2986b;
                int iV = r8.a.v((CotaApplication) aVar.f9424b);
                if (iV != 0) {
                    networkState = iV != 1 ? NetworkState.f5290b : NetworkState.f5289a;
                } else {
                    networkState = NetworkState.f5291c;
                }
                t8.a.b(aVar, networkState);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        switch (this.f2985a) {
            case 0:
                s3.o.f().post(new l(this, false));
                break;
            default:
                super.onLost(network);
                t8.a.b((t8.a) this.f2986b, NetworkState.f5291c);
                break;
        }
    }
}
