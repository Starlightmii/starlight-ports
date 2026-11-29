package com.oplus.ota.enterprise.download;

import android.app.Service;
import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class EnterpriseDownloadService extends Service {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static ExecutorService f8005p = Executors.newSingleThreadExecutor(new c(0));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WifiManager.WifiLock f8006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IEnterpriseProgressObserver f8007b;
    public aa.e c;
    public Looper d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HandlerThread f8008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f8009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public EnterpriseDownloadInfo f8010g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f8012i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public EnterpriseDownloadInfo f8011h = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8013j = false;

    public static void a(EnterpriseDownloadService enterpriseDownloadService, boolean z10) {
        enterpriseDownloadService.getClass();
        l.c("EnterpriseDownloadService", "processPauseDownloadEvent");
        f fVar = enterpriseDownloadService.f8012i;
        if (fVar != null) {
            if (z10 && !fVar.f8026e) {
                l.c("EnterpriseDownloadTask", "pause is due to job!");
                fVar.f8027f = true;
                fVar.f8026e = false;
            } else if (!fVar.f8027f) {
                l.c("EnterpriseDownloadTask", "pause is due to other!");
                fVar.f8026e = true;
                fVar.f8027f = false;
            }
            fVar.d.f8001e = 3;
        }
    }

    public final void b() {
        HandlerThread handlerThread = this.f8008e;
        if (handlerThread == null || handlerThread.getState() == Thread.State.TERMINATED) {
            HandlerThread handlerThread2 = new HandlerThread("EnterpriseDownloadService");
            this.f8008e = handlerThread2;
            handlerThread2.start();
            this.d = this.f8008e.getLooper();
            this.c = new aa.e(this, this.d, 5);
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (this.f8009f == null) {
            this.f8009f = new e(this);
        }
        return this.f8009f;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        l.c("EnterpriseDownloadService", "EnterpriseDownloadService onCreate");
        WifiManager.WifiLock wifiLockCreateWifiLock = ((WifiManager) getSystemService("wifi")).createWifiLock("com.oplus.ota.enterprise.wifi_lock");
        this.f8006a = wifiLockCreateWifiLock;
        wifiLockCreateWifiLock.setReferenceCounted(false);
        b();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        l.c("EnterpriseDownloadService", "EnterpriseDownloadService onCreate");
        this.d.quit();
        this.d = null;
        this.f8006a.release();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i9, int i10) {
        l.c("EnterpriseDownloadService", "EnterpriseDownloadService onStartCommand");
        return 2;
    }
}
