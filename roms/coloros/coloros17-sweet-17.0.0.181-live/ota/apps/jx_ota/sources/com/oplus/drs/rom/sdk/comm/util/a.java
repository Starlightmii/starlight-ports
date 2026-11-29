package com.oplus.drs.rom.sdk.comm.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.core.view.z;
import com.oplus.ota.download.DownloadResult;
import hg.k;
import jc.g;
import n8.l;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7725a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7726b;

    public a(z zVar) {
        this.f7726b = zVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        switch (this.f7725a) {
            case 0:
                super.onAvailable(network);
                Context context = a8.e.c;
                if (context != null) {
                    k.M(context);
                }
                if (((z) this.f7726b) != null) {
                    com.oplus.drs.rom.sdk.comm.log.c.f("TrackApiBootstrapper", "net connect", new Object[0]);
                }
                break;
            default:
                super.onAvailable(network);
                l.c("StreamingDownloadTask", "Network on available " + network);
                g.a((g) this.f7726b, DownloadResult.NONE);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        switch (this.f7725a) {
            case 1:
                super.onCapabilitiesChanged(network, networkCapabilities);
                l.c("StreamingDownloadTask", "Network capabilities changed " + network + ", networkType = " + networkCapabilities.toString());
                g.a((g) this.f7726b, DownloadResult.NONE);
                break;
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        switch (this.f7725a) {
            case 1:
                super.onLost(network);
                l.c("StreamingDownloadTask", "Network on lost " + network);
                g.a((g) this.f7726b, DownloadResult.NONE);
                break;
            default:
                super.onLost(network);
                break;
        }
    }

    public a(g gVar) {
        this.f7726b = gVar;
    }
}
