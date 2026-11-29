package com.oplus.ota.enterprise;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.IBinder;
import android.os.PowerManager;
import android.os.RemoteException;
import android.util.ArrayMap;
import com.oplus.ota.R;
import com.oplus.ota.enterprise.download.EnterpriseDownloadInfo;
import com.oplus.ota.enterprise.download.IEnterpriseProgressObserver;
import ec.g;
import ic.f;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements IEnterpriseProgressObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EnterpriseOTAService f7994a;

    public b(EnterpriseOTAService enterpriseOTAService) {
        this.f7994a = enterpriseOTAService;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return null;
    }

    @Override // com.oplus.ota.enterprise.download.IEnterpriseProgressObserver
    public final void finished(boolean z10, int i9) {
    }

    @Override // com.oplus.ota.enterprise.download.IEnterpriseProgressObserver
    public final void onDownloadUpdated(EnterpriseDownloadInfo enterpriseDownloadInfo) {
        boolean z10;
        IObserver iObserver = EnterpriseOTAService.f7979t;
        EnterpriseOTAService enterpriseOTAService = this.f7994a;
        enterpriseOTAService.getClass();
        int i9 = enterpriseDownloadInfo.f8001e;
        long j2 = enterpriseDownloadInfo.c;
        long j3 = enterpriseDownloadInfo.d;
        int i10 = enterpriseDownloadInfo.f8004h;
        String str = enterpriseDownloadInfo.f8002f;
        if (i9 == 2) {
            if (j3 != 0) {
                StringBuilder sbK = dc.a.k("downloading totalSize=", j3, ", current=");
                sbK.append(j2);
                sbK.append(" ,== ");
                sbK.append((j2 * 100) / j3);
                sbK.append("%");
                l.c("EnterpriseOTAService", sbK.toString());
            }
            oc.a.j(enterpriseOTAService.f7983e, enterpriseDownloadInfo.c);
            oc.a.l(2, enterpriseOTAService.f7983e);
            IObserver iObserver2 = EnterpriseOTAService.f7979t;
            if (iObserver2 == null) {
                l.c("EnterpriseOTAService", "mEntryObserver is null");
                return;
            }
            try {
                iObserver2.update();
                return;
            } catch (RemoteException e3) {
                e3.printStackTrace();
                return;
            }
        }
        if (i9 == 3) {
            l.c("EnterpriseOTAService", "download paused!");
            if (i10 == -8) {
                a.a.H(enterpriseOTAService.f7983e, enterpriseOTAService.d, -8);
            } else {
                Context context = enterpriseOTAService.f7983e;
                ArrayMap arrayMap = new ArrayMap();
                a.a.d(false, arrayMap);
                dc.a.d(arrayMap, new StringBuilder("report enterprise ota status download pause : "), "EnterpriseOplusUpdateUtil", "2002").onCommon(context, "ota_enterprise_report", "ota_status_download_pause", arrayMap);
            }
            oc.a.i(i10, enterpriseOTAService.f7983e);
            if (i10 == -5) {
                oc.a.l(4, enterpriseOTAService.f7983e);
            } else {
                oc.a.l(5, enterpriseOTAService.f7983e);
            }
            IObserver iObserver3 = EnterpriseOTAService.f7979t;
            if (iObserver3 == null) {
                l.c("EnterpriseOTAService", "mEntryObserver is null");
                return;
            }
            try {
                iObserver3.downloadPause(i10);
                return;
            } catch (RemoteException e10) {
                e10.printStackTrace();
                return;
            }
        }
        if (i9 != 4) {
            if (i9 == 5 || i9 == 7) {
                dc.a.m(i10, "download finished! reason=", "EnterpriseOTAService");
                a.a.H(enterpriseOTAService.f7983e, enterpriseOTAService.d, i10);
                oc.a.l(3, enterpriseOTAService.f7983e);
                IObserver iObserver4 = EnterpriseOTAService.f7979t;
                if (iObserver4 == null) {
                    l.c("EnterpriseOTAService", "mEntryObserver is null");
                    return;
                }
                try {
                    iObserver4.downloadFailed(1014);
                    return;
                } catch (RemoteException e11) {
                    e11.printStackTrace();
                    return;
                }
            }
            if (i9 != 8) {
                return;
            }
            dc.a.m(i10, "download finished! reason=", "EnterpriseOTAService");
            a.a.H(enterpriseOTAService.f7983e, enterpriseOTAService.d, -3);
            oc.a.l(3, enterpriseOTAService.f7983e);
            IObserver iObserver5 = EnterpriseOTAService.f7979t;
            if (iObserver5 == null) {
                l.c("EnterpriseOTAService", "mEntryObserver is null");
                return;
            }
            try {
                iObserver5.downloadFailed(1013);
                return;
            } catch (RemoteException e12) {
                e12.printStackTrace();
                return;
            }
        }
        PowerManager.WakeLock wakeLockNewWakeLock = enterpriseOTAService.f7985g.newWakeLock(1, "ota:ota_download_finish");
        wakeLockNewWakeLock.acquire();
        l.c("EnterpriseOTAService", "download finished! path=" + str);
        Context context2 = enterpriseOTAService.f7983e;
        ExecutorService executorService = enterpriseOTAService.d;
        ArrayMap arrayMap2 = new ArrayMap();
        a.a.d(false, arrayMap2);
        dc.a.d(arrayMap2, new StringBuilder("report enterprise ota status download finish : "), "EnterpriseOplusUpdateUtil", "2002").onCommon(context2, "ota_enterprise_report", "ota_status_download_finish", arrayMap2);
        executorService.execute(new fd.b(context2, 1));
        oc.a.j(enterpriseOTAService.f7983e, enterpriseDownloadInfo.d);
        l.g("EnterpriseOTAService", "ota download success");
        if (g.m()) {
            File file = new File(str);
            if (n8.g.P2(file) != 1) {
                enterpriseOTAService.f7984f.p("clear_data_query_again", true);
                z10 = false;
            } else {
                z10 = true;
            }
            HashMap mapT = g.t(g.k(file, "META-INF/com/android/metadata"));
            if (mapT == null) {
                l.c("ABUpdateUtils", "META-INF/com/android/metadata not exist");
            } else if (mapT.containsKey("ota-type") && ((String) mapT.get("ota-type")).equalsIgnoreCase("AB")) {
                l.c("ABUpdateUtils", "file is AB package");
                if (z10) {
                    l.d("EnterpriseOTAService", "chmodResult = " + (g.d(new File(sc.a.f13060b)) && g.d(new File(sc.a.c())) && g.d(new File(str))));
                    new f(enterpriseOTAService.f7983e).r(0, "ab_update_retry_times");
                    oc.a.l(8, enterpriseOTAService.f7983e);
                    sc.b.e(enterpriseOTAService.f7983e).h();
                    IObserver iObserver6 = EnterpriseOTAService.f7979t;
                    if (iObserver6 != null) {
                        try {
                            iObserver6.updateLoading();
                        } catch (RemoteException unused) {
                            l.d("EnterpriseOTAService", "RemoteException error");
                        }
                    }
                    enterpriseOTAService.b();
                }
            } else {
                l.c("ABUpdateUtils", "file is not AB package");
            }
            l.d("EnterpriseOTAService", "Package not AB package!!");
            oc.a.l(3, enterpriseOTAService.f7983e);
            IObserver iObserver7 = EnterpriseOTAService.f7979t;
            if (iObserver7 != null) {
                try {
                    iObserver7.downloadError();
                } catch (RemoteException e13) {
                    e13.printStackTrace();
                }
            } else {
                l.c("EnterpriseOTAService", "mEntryObserver is null");
            }
        } else {
            oc.a.l(6, enterpriseOTAService.f7983e);
            IObserver iObserver8 = EnterpriseOTAService.f7979t;
            if (iObserver8 != null) {
                try {
                    iObserver8.downloadFinished(true);
                } catch (RemoteException e14) {
                    e14.printStackTrace();
                }
            } else {
                l.c("EnterpriseOTAService", "mEntryObserver is null");
            }
            sc.b bVarE = sc.b.e(enterpriseOTAService.f7983e);
            Context context3 = (Context) bVarE.f13062a;
            String strD = oc.a.d(context3);
            l.c("EnterpriseNotificationHelper", "getNewVersion = " + strD);
            Intent intentK = n8.g.K(context3, new Intent("com.oplus.otaui.action.enterprise.download"));
            if (intentK == null) {
                l.c("EnterpriseNotificationHelper", "entry ui is not exist!!");
            } else {
                Intent intent = new Intent(intentK);
                intent.setPackage("com.oplus.ota");
                intent.setFlags(268435456);
                Notification.Builder builderD = bVarE.d(context3);
                builderD.setOngoing(true).setContentTitle(context3.getResources().getText(R.string.notice_string_install)).setContentText(strD).setPriority(1).setContentIntent(PendingIntent.getActivity(context3, 0, intent, 335544320));
                Intent intent2 = new Intent(intentK);
                intent2.setFlags(268435456);
                intent2.putExtra("button_click", "install_right_now");
                intent2.setPackage("com.oplus.ota");
                builderD.addAction(new Notification.Action.Builder((Icon) null, context3.getResources().getText(R.string.notice_button_install), PendingIntent.getActivity(context3, 1, intent2, 335544320)).build());
                Notification notificationBuild = builderD.build();
                notificationBuild.flags |= 16;
                ((NotificationManager) bVarE.f13063b).notify(56214, notificationBuild);
            }
        }
        wakeLockNewWakeLock.release();
    }

    @Override // com.oplus.ota.enterprise.download.IEnterpriseProgressObserver
    public final void reportHistory(int i9, int i10) {
    }

    @Override // com.oplus.ota.enterprise.download.IEnterpriseProgressObserver
    public final void update(int i9, long j2, long j3) {
    }
}
