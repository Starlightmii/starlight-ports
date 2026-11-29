package jc;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.HandlerThread;
import android.os.RemoteException;
import com.oplus.ota.db.PackageListInfo;
import com.oplus.ota.download.AutoDownloadJobService;
import com.oplus.ota.download.DownloadResult;
import com.oplus.ota.service.OTAService;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static volatile d f10416m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public OTAService f10418b;
    public PackageListInfo c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WifiManager.WifiLock f10419e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f10421g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AutoDownloadJobService f10423i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ic.f f10425k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10420f = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PackageListInfo f10422h = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ExecutorService f10424j = Executors.newSingleThreadExecutor(new com.oplus.ota.enterprise.download.c(2));

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f10426l = true;

    public d(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f10417a = applicationContext;
        WifiManager.WifiLock wifiLockCreateWifiLock = ((WifiManager) applicationContext.getSystemService("wifi")).createWifiLock("com.oplus.ota.wifi_lock");
        this.f10419e = wifiLockCreateWifiLock;
        wifiLockCreateWifiLock.setReferenceCounted(false);
        this.d = true;
    }

    public static d d(Context context) {
        if (f10416m == null) {
            synchronized (d.class) {
                try {
                    if (f10416m == null) {
                        f10416m = new d(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10416m;
    }

    public final void a() {
        l.c("OtaDownloadManager", "cancelDownload");
        try {
            i();
        } catch (RemoteException e3) {
            l.d("OtaDownloadManager", "" + e3);
        }
    }

    public final void b(int i9, int i10) {
        PackageListInfo packageListInfo = this.f10422h;
        if (packageListInfo != null) {
            packageListInfo.J = i9;
            this.f10425k.r(i10, "reason");
            for (int i11 = 0; i11 < this.f10422h.f7950j.size(); i11++) {
                this.f10422h.f7950j.set(i11, 0L);
            }
            long jG = ic.f.f9938f.g("every_download_begin_time", -1L);
            ic.f.f9938f.s("total_download_time", Math.abs(System.currentTimeMillis() - jG) + ic.f.f9938f.g("total_download_time", 0L));
            this.f10421g.h();
            ic.f.f9938f.m("cdn_header_field");
        }
    }

    public final void c(int i9) {
        if (this.f10422h != null) {
            long jG = ic.f.f9938f.g("every_download_begin_time", -1L);
            ic.f.f9938f.s("total_download_time", Math.abs(System.currentTimeMillis() - jG) + ic.f.f9938f.g("total_download_time", 0L));
            this.f10422h.J = 4;
            this.f10425k.r(i9, "reason");
        }
    }

    public final boolean e() {
        return this.f10420f;
    }

    public final void f(PackageListInfo packageListInfo) {
        this.f10418b.J(packageListInfo);
    }

    public final void g(PackageListInfo packageListInfo) {
        int i9;
        boolean z10;
        try {
            try {
                DownloadResult downloadResult = (DownloadResult) Arrays.stream(DownloadResult.values()).filter(new a(packageListInfo, 0)).findFirst().get();
                l.g("OtaDownloadManager", "download result = [" + downloadResult + "]");
                this.f10422h = this.f10421g.d();
                switch (b.f10415a[downloadResult.ordinal()]) {
                    case 1:
                        if (this.f10422h != null) {
                            ic.f.f9938f.s("total_download_time", Math.abs(System.currentTimeMillis() - ic.f.f9938f.g("every_download_begin_time", -1L)) + ic.f.f9938f.g("total_download_time", 0L));
                            this.f10422h.J = 5;
                        }
                        break;
                    case 2:
                        c(-5);
                        break;
                    case 3:
                        c(-9);
                        break;
                    case 4:
                        c(-6);
                        break;
                    case 5:
                        c(-7);
                        break;
                    case 6:
                        c(-8);
                        break;
                    case 7:
                        c(-17);
                        break;
                    case 8:
                        c(-14);
                        break;
                    case 9:
                        c(-16);
                        break;
                    case 10:
                        PackageListInfo packageListInfo2 = this.f10422h;
                        if (packageListInfo2 != null) {
                            packageListInfo2.J = 10;
                            for (int i10 = 0; i10 < this.f10422h.f7950j.size(); i10++) {
                                this.f10422h.f7950j.set(i10, 0L);
                            }
                            this.f10421g.h();
                        }
                        break;
                    case 11:
                        b(9, -3);
                        break;
                    case 12:
                        b(6, -1);
                        break;
                    case 13:
                        b(8, -2);
                        break;
                    case 14:
                        b(11, -10);
                        break;
                    case 15:
                        b(12, -11);
                        break;
                    case 16:
                        b(13, -12);
                        break;
                    case 17:
                        b(14, -13);
                        break;
                    case 18:
                        b(15, 15);
                        break;
                    case 19:
                        int i11 = packageListInfo.L;
                        if (i11 == 2423 || i11 == 2424) {
                            b(24, -26);
                        } else {
                            b(16, i11);
                        }
                        break;
                    case 20:
                        b(17, -19);
                        break;
                    case 21:
                        b(18, -20);
                        break;
                    case 22:
                        b(19, -21);
                        break;
                    case 23:
                        b(20, -22);
                        break;
                    case 24:
                        b(21, -23);
                        break;
                    case 25:
                        b(22, -24);
                        break;
                    case 26:
                        c(-25);
                        break;
                    case 27:
                        b(25, -27);
                        break;
                }
                this.f10424j.shutdown();
                if (this.f10422h != null) {
                    if (i9 == i) {
                        try {
                        } catch (InterruptedException e3) {
                            e = e3;
                            e.printStackTrace();
                        }
                    }
                }
            } finally {
                this.f10424j.shutdown();
                PackageListInfo packageListInfo3 = this.f10422h;
                if (packageListInfo3 != null && packageListInfo3.J == 10) {
                    try {
                        this.f10424j.awaitTermination(3L, TimeUnit.SECONDS);
                    } catch (InterruptedException e10) {
                        e10.printStackTrace();
                    }
                }
                this.f10419e.release();
            }
        } catch (Exception e11) {
            l.i("OtaDownloadManager", "InterruptedException in startdownload " + e11);
            e11.printStackTrace();
            if (this.f10422h == null) {
                this.f10422h = new PackageListInfo(this.c);
            }
            this.f10422h.J = 6;
            this.f10425k.r(-4, "reason");
            for (int i12 = 0; i12 < this.f10422h.f7950j.size(); i12++) {
                this.f10422h.f7950j.set(i12, 0L);
            }
            this.f10421g.h();
            this.f10424j.shutdown();
            if (this.f10422h != null) {
                if (i9 == i) {
                    try {
                    } catch (InterruptedException e12) {
                        e = e12;
                        e.printStackTrace();
                    }
                }
            }
        }
        if (this.f10422h == null) {
            PackageListInfo packageListInfo4 = new PackageListInfo(this.c);
            this.f10422h = packageListInfo4;
            packageListInfo4.J = 6;
            this.f10425k.r(-4, "reason");
            for (int i13 = 0; i13 < this.f10422h.f7950j.size(); i13++) {
                this.f10422h.f7950j.set(i13, 0L);
            }
        }
        OTAService oTAService = this.f10418b;
        if (oTAService != null) {
            oTAService.J(this.f10422h);
        } else {
            l.d("OtaDownloadManager", "progress observer is null in processStartDownloadEvent");
        }
        AutoDownloadJobService autoDownloadJobService = this.f10423i;
        if (autoDownloadJobService == null || !autoDownloadJobService.c || autoDownloadJobService.f7960a == null) {
            z10 = false;
        } else {
            l.c("AutoDownloadJobService", "some thing happen in auto download process, finish the job!");
            z10 = false;
            autoDownloadJobService.jobFinished(autoDownloadJobService.f7960a, false);
        }
        this.f10420f = z10;
    }

    public final void h(boolean z10) {
        this.f10426l = z10;
        Context context = this.f10417a;
        if (dd.a.J(context)) {
            dd.a.g(context);
        }
        AutoDownloadJobService autoDownloadJobService = this.f10423i;
        if (autoDownloadJobService != null) {
            if (!autoDownloadJobService.c || autoDownloadJobService.f7960a == null) {
                return;
            }
            l.c("AutoDownloadJobService", "pause auto download process, finish the job!");
            autoDownloadJobService.jobFinished(autoDownloadJobService.f7960a, false);
            return;
        }
        try {
            if (this.f10420f) {
                k();
            } else {
                l.i("OtaDownloadManager", "not downloading, can't pause!");
            }
        } catch (RemoteException e3) {
            l.d("OtaDownloadManager", "" + e3);
        }
    }

    public final void i() {
        c cVar;
        l.c("OtaDownloadManager", "processCancelDownloadEvent");
        c cVar2 = this.f10421g;
        if (cVar2 != null) {
            cVar2.cancel();
        }
        if (!this.f10420f && (cVar = this.f10421g) != null) {
            cVar.h();
        }
        AutoDownloadJobService autoDownloadJobService = this.f10423i;
        if (autoDownloadJobService == null || !autoDownloadJobService.c || autoDownloadJobService.f7960a == null) {
            return;
        }
        l.c("AutoDownloadJobService", "cancel auto download process, finish the job!");
        autoDownloadJobService.jobFinished(autoDownloadJobService.f7960a, false);
    }

    public final void j() {
        if (this.f10421g == null) {
            this.f10421g = new e(this.f10417a, this.c, this);
        }
        if (this.f10424j.isShutdown()) {
            this.f10424j = Executors.newCachedThreadPool();
        }
        this.f10424j.submit(this.f10421g);
    }

    public final void k() {
        l.c("OtaDownloadManager", "processPauseDownloadEvent");
        if (this.f10426l) {
            l.c("OtaDownloadManager", "auto download pause, auto pause!");
        } else {
            l.c("OtaDownloadManager", "manual download pause, manual pause!");
        }
        c cVar = this.f10421g;
        if (cVar != null) {
            cVar.p(this.f10426l);
            this.f10426l = true;
        }
    }

    public final void l(PackageListInfo packageListInfo) {
        this.c = packageListInfo;
        if (packageListInfo == null) {
            return;
        }
        ic.f fVar = ic.f.f9938f;
        if (fVar.c("clear_data_query_again", false) && fVar.c("auto_download", false)) {
            l.c("OtaDownloadManager", "need clear data,not allow auto download");
            return;
        }
        if (this.f10420f) {
            l.i("OtaDownloadManager", "already downloading!! do not accept new request!!!!");
            return;
        }
        fVar.r(2, "update_state");
        fVar.r(0, "reason");
        if (this.c != null) {
            l.c("OtaDownloadManager", "processStartDownloadEvent");
            if (this.f10418b == null) {
                l.i("OtaDownloadManager", "no ProgressObserver registered! init first!");
                return;
            }
            if (this.f10420f) {
                l.i("OtaDownloadManager", "already downloading! do not accept new request!!!!");
                return;
            }
            this.f10420f = true;
            this.f10425k = ic.f.f9938f;
            this.f10422h = null;
            this.f10419e.acquire();
            if (this.f10424j.isShutdown()) {
                this.f10424j = Executors.newCachedThreadPool();
            }
            if (!com.oplus.ota.shelf.g.q() && ec.g.r()) {
                Context context = this.f10417a;
                PackageListInfo packageListInfo2 = this.c;
                g gVar = new g();
                gVar.f10437a = DownloadResult.NONE;
                gVar.f10441g = new com.oplus.drs.rom.sdk.comm.util.a(gVar);
                gVar.f10444j = new byte[0];
                gVar.d = packageListInfo2;
                gVar.f10438b = context;
                gVar.c = this;
                gVar.f10440f = new com.oplus.ota.enterprise.a(gVar, 1);
                synchronized (g.class) {
                    try {
                        if (g.f10436p == null) {
                            HandlerThread handlerThread = new HandlerThread("StreamingDownloadTask");
                            g.f10436p = handlerThread;
                            handlerThread.start();
                        }
                        gVar.f10443i = new i(context, packageListInfo2);
                        gVar.f10442h = new aa.e(gVar, g.f10436p.getLooper(), 9);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.f10421g = gVar;
            } else {
                this.f10421g = new e(this.f10417a, this.c, this);
            }
            try {
                this.f10424j.submit(this.f10421g);
                ic.f.f9938f.s("every_download_begin_time", System.currentTimeMillis());
                ed.a.s(this.f10417a, ic.b.f9933g.m());
            } catch (RejectedExecutionException unused) {
                l.i("OtaDownloadManager", "click too quick");
                this.f10420f = false;
            }
        }
    }
}
