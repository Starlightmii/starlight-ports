package cc;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.SystemClock;
import androidx.appcompat.app.z;
import com.google.gson.h;

/* JADX INFO: loaded from: classes.dex */
public final class g extends a8.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2922h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2923i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2924j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f2925k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f2926l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2927m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f2928n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f2929o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f2930p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public z f2931q;

    @Override // a8.e
    public final void R(h hVar) {
        h hVar2 = new h();
        hVar2.k("osVersion", this.f2922h);
        hVar2.k("romVersion", this.f2923i);
        hVar2.j("apiVersion", Integer.valueOf(this.f2924j));
        hVar2.k("secVersion", this.f2925k);
        hVar2.k("bootloaderVersion", this.f2926l);
        hVar2.i(Boolean.valueOf(this.f2927m), "usbStatus");
        hVar2.j("curTime", Long.valueOf(this.f2928n));
        hVar2.j("upTime", Long.valueOf(this.f2929o));
        hVar2.j("activeTime", Long.valueOf(this.f2930p));
        hVar.h("SysInfo", hVar2);
    }

    @Override // a8.e
    public final void k(Context context) {
        try {
            context.unregisterReceiver(this.f2931q);
        } catch (Exception e3) {
            a.a.q(e3.toString());
        }
    }

    @Override // a8.e
    public final void r(Context context) {
        this.f2922h = Build.VERSION.INCREMENTAL;
        this.f2923i = Build.DISPLAY;
        this.f2924j = Build.VERSION.SDK_INT;
        this.f2925k = Build.VERSION.SECURITY_PATCH;
        this.f2926l = Build.BOOTLOADER;
        this.f2928n = System.currentTimeMillis();
        this.f2929o = SystemClock.elapsedRealtime();
        this.f2930p = SystemClock.uptimeMillis();
        context.registerReceiver(this.f2931q, new IntentFilter("android.hardware.usb.action.USB_STATE"));
    }
}
