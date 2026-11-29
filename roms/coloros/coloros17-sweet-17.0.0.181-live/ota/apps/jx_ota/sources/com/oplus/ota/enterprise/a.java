package com.oplus.ota.enterprise;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.oplus.ota.R;
import hd.z;
import hg.k;
import ic.f;
import ic.i;
import java.util.Arrays;
import n8.g;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements ec.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7993b;

    public /* synthetic */ a(Object obj, int i9) {
        this.f7992a = i9;
        this.f7993b = obj;
    }

    private final void g(int i9) {
    }

    private final void h() {
    }

    @Override // ec.e
    public final void a(float f3) {
        switch (this.f7992a) {
            case 0:
                l.c("EnterpriseOTAService", "IABUpdateStateListener onUpdateFinalizing ,progress=" + f3);
                EnterpriseOTAService enterpriseOTAService = (EnterpriseOTAService) this.f7993b;
                oc.a.l(11, enterpriseOTAService.f7983e);
                enterpriseOTAService.f7984f.n("ab_finalizing_progress_float", f3);
                sc.b bVarE = sc.b.e(enterpriseOTAService.f7983e);
                bVarE.getClass();
                l.c("EnterpriseNotificationHelper", "NotificationHelper notifyABFinalizingProgress");
                Notification.Builder builder = (Notification.Builder) bVarE.f13064e;
                Context context = (Context) bVarE.f13062a;
                if (builder == null) {
                    l.c("EnterpriseNotificationHelper", "NotificationHelper initABFinalizingNotificationBuilder");
                    Intent intentK = g.K(context, new Intent("com.oplus.otaui.action.enterprise.download"));
                    if (intentK == null) {
                        l.c("EnterpriseNotificationHelper", "entry ui is not exist!!");
                    } else {
                        Intent intent = new Intent(intentK);
                        intent.setPackage("com.oplus.ota");
                        Notification.Builder builderD = bVarE.d(context);
                        bVarE.f13064e = builderD;
                        builderD.setOngoing(true).setOnlyAlertOnce(true).setPriority(1).setContentIntent(PendingIntent.getActivity(context, 0, intent, 335544320));
                        ((Notification.Builder) bVarE.f13064e).setContentText(context.getString(R.string.vab_unzipping_notice_os16));
                        Notification notificationBuild = ((Notification.Builder) bVarE.f13064e).build();
                        notificationBuild.flags |= 32;
                        ((NotificationManager) bVarE.f13063b).notify(56214, notificationBuild);
                    }
                } else {
                    ((Notification.Builder) bVarE.f13064e).setContentText(context.getString(R.string.vab_unzipping_notice_os16));
                    Notification notificationBuild2 = ((Notification.Builder) bVarE.f13064e).build();
                    notificationBuild2.flags |= 32;
                    ((NotificationManager) bVarE.f13063b).notify(56214, notificationBuild2);
                }
                IObserver iObserver = EnterpriseOTAService.f7979t;
                if (iObserver == null) {
                    l.c("EnterpriseOTAService", "mEntryObserver is null");
                } else {
                    try {
                        iObserver.abUpdateFinalizing(f3);
                    } catch (RemoteException e3) {
                        e3.printStackTrace();
                        return;
                    }
                }
                break;
            default:
                l.c("StreamingDownloadTask", " onUpdateFinalizing: " + f3);
                f.f9938f.n("ab_finalizing_progress_float", f3);
                ((jc.g) this.f7993b).f10442h.sendEmptyMessage(MspSdkCode.EXCEPTION_CODE_2002_MISS_MSP_APP_MIN_VERSION);
                break;
        }
    }

    @Override // ec.e
    public final void b(int i9) {
        switch (this.f7992a) {
            case 0:
                l.d("EnterpriseOTAService", "IABUpdateStateListener onUpdateError ,errorCode = " + i9);
                ec.f fVarI = ec.f.i();
                EnterpriseOTAService enterpriseOTAService = (EnterpriseOTAService) this.f7993b;
                fVarI.p(enterpriseOTAService.f7990r);
                enterpriseOTAService.f7989p.removeStageProtectInfo(enterpriseOTAService.f7983e.getPackageName());
                enterpriseOTAService.f7984f.r(i9, "ab_update_error_code");
                switch (i9) {
                    case -1003:
                    case -1002:
                    case -1001:
                        new f(enterpriseOTAService.f7983e).r(3, "ab_update_retry_times");
                        break;
                }
                int i10 = Settings.Global.getInt(enterpriseOTAService.f7983e.getContentResolver(), "vab_update_user_type", 0);
                dc.a.m(i10, "readLastInstallFlag: ", "EnterpriseUtil");
                if (i10 == 100) {
                    f fVar = new f(enterpriseOTAService.f7983e);
                    fVar.r(fVar.e(0, "ab_update_retry_times") + 1, "ab_update_retry_times");
                    if (k.c(enterpriseOTAService.f7983e)) {
                        a.a.K(1017, enterpriseOTAService.f7983e);
                        oc.a.l(8, enterpriseOTAService.f7983e);
                        sc.b.e(enterpriseOTAService.f7983e).h();
                        IObserver iObserver = EnterpriseOTAService.f7979t;
                        if (iObserver != null) {
                            try {
                                iObserver.updateLoading();
                            } catch (RemoteException unused) {
                                l.d("EnterpriseOTAService", "RemoteException error");
                            }
                        }
                        enterpriseOTAService.b();
                    } else {
                        sc.b bVarE = sc.b.e(enterpriseOTAService.f7983e);
                        bVarE.getClass();
                        l.c("EnterpriseNotificationHelper", "NotificationHelper notifyABUpdateFail");
                        Intent intent = new Intent("com.oplus.otaui.action.enterprise.download");
                        Context context = (Context) bVarE.f13062a;
                        Intent intentK = g.K(context, intent);
                        if (intentK == null) {
                            l.c("EnterpriseNotificationHelper", "entry ui is not exist!!");
                        } else {
                            Intent intent2 = new Intent(intentK);
                            intent2.setPackage("com.oplus.ota");
                            Notification.Builder builderD = bVarE.d(context);
                            builderD.setPriority(1);
                            builderD.setContentIntent(PendingIntent.getActivity(context, 0, intent2, 335544320)).setContentText(context.getString(R.string.unzip_fail_notice_os16));
                            Notification notificationBuild = builderD.build();
                            notificationBuild.flags |= 16;
                            ((NotificationManager) bVarE.f13063b).notify(56214, notificationBuild);
                        }
                        oc.a.l(10, enterpriseOTAService.f7983e);
                        IObserver iObserver2 = EnterpriseOTAService.f7979t;
                        if (iObserver2 != null) {
                            try {
                                iObserver2.abUpdateError(i9);
                            } catch (RemoteException e3) {
                                e3.printStackTrace();
                            }
                        } else {
                            l.c("EnterpriseOTAService", "mEntryObserver is null");
                        }
                        enterpriseOTAService.f7984f.u("FAIL", "installResult");
                        a.a.K(1017, enterpriseOTAService.f7983e);
                        Message messageObtainMessage = enterpriseOTAService.f7982b.obtainMessage();
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("RESULT", false);
                        messageObtainMessage.what = 118;
                        messageObtainMessage.setData(bundle);
                        enterpriseOTAService.f7982b.sendMessage(messageObtainMessage);
                    }
                } else {
                    oc.a.l(10, enterpriseOTAService.f7983e);
                    enterpriseOTAService.f7984f.n("ab_update_progress_float", 0.0f);
                    IObserver iObserver3 = EnterpriseOTAService.f7979t;
                    if (iObserver3 != null) {
                        try {
                            iObserver3.abUpdateError(i9);
                        } catch (RemoteException e10) {
                            e10.printStackTrace();
                        }
                    } else {
                        l.c("EnterpriseOTAService", "mEntryObserver is null");
                    }
                }
                ec.g.g(enterpriseOTAService.f7983e, Arrays.asList(100));
                break;
            default:
                l.i("StreamingDownloadTask", " UpdateEngine unknow Status: " + i9);
                f(i9);
                i.f9941f.p("report_log_to_eap", true);
                new Thread(new z(((jc.g) this.f7993b).f10438b)).start();
                break;
        }
    }

    @Override // ec.e
    public final void c(float f3) {
        switch (this.f7992a) {
            case 0:
                l.c("EnterpriseOTAService", "IABUpdateStateListener onProgressUpdated ,progress=" + f3);
                EnterpriseOTAService enterpriseOTAService = (EnterpriseOTAService) this.f7993b;
                oc.a.l(9, enterpriseOTAService.f7983e);
                enterpriseOTAService.f7984f.n("ab_update_progress_float", f3);
                sc.b.e(enterpriseOTAService.f7983e).h();
                IObserver iObserver = EnterpriseOTAService.f7979t;
                if (iObserver == null) {
                    l.c("EnterpriseOTAService", "mEntryObserver is null");
                } else {
                    try {
                        iObserver.abUpdateProgress(f3);
                    } catch (RemoteException e3) {
                        e3.printStackTrace();
                        return;
                    }
                }
                break;
            default:
                l.c("StreamingDownloadTask", " onProgressUpdated: " + f3);
                jc.g gVar = (jc.g) this.f7993b;
                Message messageObtainMessage = gVar.f10442h.obtainMessage(MspSdkCode.EXCEPTION_CODE_2001_DOWN_APP);
                Bundle bundle = new Bundle();
                bundle.putFloat("progress", f3);
                messageObtainMessage.setData(bundle);
                gVar.f10442h.sendMessage(messageObtainMessage);
                break;
        }
    }

    @Override // ec.e
    public final void d(float f3) {
        switch (this.f7992a) {
            case 0:
                l.c("EnterpriseOTAService", "IABUpdateStateListener onUpdateVerifying ,progress=" + f3);
                EnterpriseOTAService enterpriseOTAService = (EnterpriseOTAService) this.f7993b;
                oc.a.l(18, enterpriseOTAService.f7983e);
                enterpriseOTAService.f7984f.n("ab_verifying_progress_float", f3);
                sc.b bVarE = sc.b.e(enterpriseOTAService.f7983e);
                bVarE.getClass();
                l.c("EnterpriseNotificationHelper", "NotificationHelper notifyABVerifyingProgress");
                Notification.Builder builder = (Notification.Builder) bVarE.d;
                Context context = (Context) bVarE.f13062a;
                if (builder == null) {
                    l.c("EnterpriseNotificationHelper", "NotificationHelper initABVerifyingNotificationBuilder");
                    Intent intentK = g.K(context, new Intent("com.oplus.otaui.action.enterprise.download"));
                    if (intentK == null) {
                        l.c("EnterpriseNotificationHelper", "entry ui is not exist!!");
                    } else {
                        Intent intent = new Intent(intentK);
                        intent.setPackage("com.oplus.ota");
                        Notification.Builder builderD = bVarE.d(context);
                        bVarE.d = builderD;
                        builderD.setOngoing(true).setOnlyAlertOnce(true).setPriority(1).setContentIntent(PendingIntent.getActivity(context, 0, intent, 335544320));
                        ((Notification.Builder) bVarE.d).setContentText(context.getString(R.string.vab_unzipping_notice_os16));
                        Notification notificationBuild = ((Notification.Builder) bVarE.d).build();
                        notificationBuild.flags |= 32;
                        ((NotificationManager) bVarE.f13063b).notify(56214, notificationBuild);
                    }
                } else {
                    ((Notification.Builder) bVarE.d).setContentText(context.getString(R.string.vab_unzipping_notice_os16));
                    Notification notificationBuild2 = ((Notification.Builder) bVarE.d).build();
                    notificationBuild2.flags |= 32;
                    ((NotificationManager) bVarE.f13063b).notify(56214, notificationBuild2);
                }
                IObserver iObserver = EnterpriseOTAService.f7979t;
                if (iObserver == null) {
                    l.c("EnterpriseOTAService", "mEntryObserver is null");
                } else {
                    try {
                        iObserver.abUpdateVerifying(f3);
                    } catch (RemoteException e3) {
                        e3.printStackTrace();
                        return;
                    }
                }
                break;
            default:
                l.c("StreamingDownloadTask", " onUpdateVerifying: " + f3);
                f.f9938f.n("ab_verifying_progress_float", f3);
                ((jc.g) this.f7993b).f10442h.sendEmptyMessage(MspSdkCode.EXCEPTION_CODE_2004_IPC_BUNDLE_NULL);
                break;
        }
    }

    @Override // ec.e
    public final void e() {
        switch (this.f7992a) {
            case 0:
                l.c("EnterpriseOTAService", "IABUpdateStateListener onUpdateSuccess");
                ec.f.i().p(((EnterpriseOTAService) this.f7993b).f7990r);
                EnterpriseOTAService enterpriseOTAService = (EnterpriseOTAService) this.f7993b;
                enterpriseOTAService.f7989p.removeStageProtectInfo(enterpriseOTAService.f7983e.getPackageName());
                oc.a.l(12, ((EnterpriseOTAService) this.f7993b).f7983e);
                sc.b bVarE = sc.b.e(((EnterpriseOTAService) this.f7993b).f7983e);
                bVarE.getClass();
                l.c("EnterpriseNotificationHelper", "NotificationHelper notifyABUpdateSuccess");
                Intent intent = new Intent("com.oplus.otaui.action.enterprise.download");
                Context context = (Context) bVarE.f13062a;
                Intent intentK = g.K(context, intent);
                if (intentK == null) {
                    l.c("EnterpriseNotificationHelper", "entry ui is not exist!!");
                } else {
                    Intent intent2 = new Intent(intentK);
                    intent2.setPackage("com.oplus.ota");
                    Notification.Builder builderD = bVarE.d(context);
                    builderD.setPriority(1);
                    builderD.setContentIntent(PendingIntent.getActivity(context, 0, intent2, 335544320)).setContentText(context.getString(R.string.notice_string_install));
                    Notification notificationBuild = builderD.build();
                    notificationBuild.flags |= 16;
                    ((NotificationManager) bVarE.f13063b).notify(56214, notificationBuild);
                }
                f.f9938f.p("is_enterprise_update", true);
                IObserver iObserver = EnterpriseOTAService.f7979t;
                if (iObserver == null) {
                    l.c("EnterpriseOTAService", "mEntryObserver is null");
                } else {
                    try {
                        iObserver.abUpdateSuccess();
                    } catch (RemoteException e3) {
                        e3.printStackTrace();
                        return;
                    }
                }
                break;
        }
    }

    @Override // ec.e
    public final void f(int i9) {
        switch (this.f7992a) {
            case 0:
                break;
            default:
                dc.a.v(i9, " onUpdateFinish resultCode: ", "StreamingDownloadTask");
                jc.g gVar = (jc.g) this.f7993b;
                Message messageObtainMessage = gVar.f10442h.obtainMessage(MspSdkCode.EXCEPTION_CODE_2003_MISS_SDK_KIT_NAME);
                Bundle bundle = new Bundle();
                bundle.putInt("resultCode", i9);
                messageObtainMessage.setData(bundle);
                gVar.f10442h.sendMessage(messageObtainMessage);
                break;
        }
    }
}
