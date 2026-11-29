package r8;

import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import androidx.fragment.app.FragmentActivity;
import com.oplus.cota.R;

/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FragmentActivity f8593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IntentFilter f8594c;
    public final WifiManager d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f8596f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8592a = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public NetworkInfo.DetailedState f8595e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.appcompat.app.f0 f8597g = new androidx.appcompat.app.f0(3, this);

    public p0(FragmentActivity fragmentActivity) {
        this.f8593b = fragmentActivity;
        this.d = (WifiManager) fragmentActivity.getApplicationContext().getSystemService("wifi");
        IntentFilter intentFilter = new IntentFilter();
        this.f8594c = intentFilter;
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.wifi.WIFI_TO_DATA");
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, r8.o0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, r8.o0] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, r8.o0] */
    public static void a(p0 p0Var, NetworkInfo.DetailedState detailedState) {
        if (detailedState == null) {
            p0Var.getClass();
            return;
        }
        if (!p0Var.d.isWifiEnabled() || NetworkInfo.DetailedState.CONNECTED != detailedState) {
            p0Var.b(R.string.not_connected);
            ?? r5 = p0Var.f8596f;
            if (r5 != 0) {
                r5.b(false);
                return;
            }
            return;
        }
        if (p0Var.f8592a == 1) {
            p0Var.b(R.string.not_connected);
            ?? r10 = p0Var.f8596f;
            if (r10 != 0) {
                r10.b(false);
                return;
            }
            return;
        }
        p0Var.b(R.string.connected);
        ?? r11 = p0Var.f8596f;
        if (r11 != 0) {
            r11.b(true);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, r8.o0] */
    public final void b(int i7) {
        String string = this.f8593b.getString(i7);
        ?? r5 = this.f8596f;
        if (r5 != 0) {
            r5.d(string);
        }
    }

    public final void c() {
        g0.a("WifiSettingHelper", "startWifiSettingsActivity");
        Intent intent = new Intent("android.settings.WIFI_SETTINGS");
        intent.setPackage("com.oplus.wirelesssettings");
        this.f8593b.startActivity(intent);
    }
}
