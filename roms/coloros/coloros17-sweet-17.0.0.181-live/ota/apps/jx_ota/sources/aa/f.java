package aa;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.PowerManager;
import android.text.TextUtils;
import com.customer.feedback.sdk.activity.FeedbackActivity;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.reconciliation.ValidationReason;
import com.oplus.drs.statistics.DataTypeConstants;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.drs.statistics.agent.OnEventAgent;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.OplusRecoverySystem;
import com.oplus.ota.enterprise.download.EnterpriseDownloadInfo;
import com.oplus.ota.service.i;
import ic.h;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import n8.l;
import v8.j;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f191b;
    public Object c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f193f;

    public /* synthetic */ f(int i9) {
        this.f190a = i9;
    }

    public void a() {
        String[] strArrSplit = ic.f.f9938f.i("local_pkg_path").split("#");
        File file = null;
        for (int i9 = 0; i9 < strArrSplit.length; i9++) {
            String str = strArrSplit[i9];
            if (str != null && !str.equals("")) {
                File file2 = new File(strArrSplit[i9]);
                String name = file2.getName();
                if (name.contains("system_vendor")) {
                    ((ArrayList) this.f192e).add(0, file2);
                } else if (name.contains("my_manifest") && file == null) {
                    file = file2;
                } else {
                    ((ArrayList) this.f192e).add(file2);
                }
            }
        }
        if (file != null) {
            ((ArrayList) this.f192e).add(file);
        }
    }

    public void b(int i9) {
        switch (this.f190a) {
            case 2:
                oc.a.l(7, (Context) this.c);
                Handler handler = (Handler) this.d;
                Message messageObtainMessage = handler.obtainMessage(117);
                Bundle bundle = new Bundle();
                bundle.putInt("reason", i9);
                messageObtainMessage.setData(bundle);
                handler.sendMessage(messageObtainMessage);
                break;
            default:
                e eVar = (e) this.d;
                Message messageObtainMessage2 = eVar.obtainMessage(117);
                Bundle bundle2 = new Bundle();
                bundle2.putInt("reason", i9);
                messageObtainMessage2.setData(bundle2);
                eVar.sendMessage(messageObtainMessage2);
                break;
        }
    }

    public void c() {
        i iVar = (i) this.d;
        Message messageObtainMessage = iVar.obtainMessage(7002);
        Bundle bundle = new Bundle();
        bundle.putInt("reason", 7002);
        messageObtainMessage.setData(bundle);
        iVar.sendMessageDelayed(messageObtainMessage, 10000L);
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strA;
        PowerManager.WakeLock wakeLock;
        String strA2;
        PowerManager.WakeLock wakeLock2;
        switch (this.f190a) {
            case 0:
                List list = (List) this.d;
                ((g) this.f193f).getClass();
                OTrackEvent oTrackEvent = (OTrackEvent) this.c;
                if (oTrackEvent != null) {
                    try {
                        String str = oTrackEvent.duid;
                        if ((str == null || str.length() < 10 || "0000".equals(str)) ? false : true) {
                            j8.b.w(oTrackEvent.duid);
                            j.a(q8.a.f12648b, oTrackEvent.duid);
                        }
                        String str2 = oTrackEvent.ouid;
                        if ((str2 == null || str2.length() < 10 || "0000".equals(str2)) ? false : true) {
                            j.b(q8.a.f12648b, oTrackEvent.ouid);
                        }
                        break;
                    } catch (Throwable unused) {
                    }
                }
                try {
                    b9.e eVar = x8.b.c;
                    if (eVar != null) {
                        eVar.d();
                        if (!list.isEmpty() && (strA = ((r9.b) list.get(0)).a()) != null) {
                            ArrayList arrayList = new ArrayList(1);
                            arrayList.add(strA);
                            x8.b.c.c(arrayList);
                        }
                    }
                } catch (Throwable th) {
                    v8.d.d(5, "TrackPreprocessThread", "triggerConfigCheck failed", th);
                }
                String str3 = (String) this.f191b;
                a8.d dVar = (a8.d) this.f192e;
                try {
                    n9.b bVar = x8.b.f13587g;
                    if (bVar != null) {
                        bVar.d(str3, list, dVar);
                    } else {
                        dVar.n();
                    }
                    return;
                } catch (Throwable th2) {
                    v8.d.d(5, "TrackPreprocessThread", dc.a.u("[", str3, "] processIngest error"), th2);
                    try {
                        if (list.isEmpty()) {
                            return;
                        }
                        dVar.e(list.size(), ValidationReason.OTHER.getCode(), ((r9.b) list.get(0)).c(), ((r9.b) list.get(0)).a());
                        dVar.n();
                        return;
                    } catch (Throwable unused2) {
                        return;
                    }
                }
                break;
            case 1:
                OnEventAgent.onKVEventStart((Context) this.c, ((OplusTrack) this.f193f).f7757a, (String) this.f191b, (Map) this.d, (String) this.f192e);
                return;
            case 2:
                Context context = (Context) this.c;
                try {
                    l.g("EnterpriseInstallRunnable", "ota start install!");
                    this.f191b = oc.a.b(context);
                    File file = new File(((EnterpriseDownloadInfo) this.f191b).f8002f);
                    this.f192e = file;
                    if (file.exists()) {
                        l.g("EnterpriseInstallRunnable", "ota verifyOriginalPackage!");
                        String absolutePath = ((File) this.f192e).getAbsolutePath();
                        EnterpriseDownloadInfo enterpriseDownloadInfo = (EnterpriseDownloadInfo) this.f191b;
                        if (!hd.e.o(absolutePath, enterpriseDownloadInfo.d, enterpriseDownloadInfo.f8000b)) {
                            b(DataTypeConstants.STATIC_EVENT_TYPE);
                            l.g("EnterpriseInstallRunnable", "ota verifyOriginalPackage Fail!");
                            oc.a.a(context);
                            sc.a.b(context);
                        } else if (dd.a.S(context)) {
                            b(DataTypeConstants.DEBUG_TYPE);
                        } else if (dd.a.x(context) < 20) {
                            b(10010);
                        } else {
                            int i9 = ec.g.i(100, context);
                            if (i9 == -1) {
                                l.d("EnterpriseInstallRunnable", "prepareABUpdate interruptUpdateEngineUserState = " + i9);
                                b(1016);
                            } else {
                                ec.g.z(100, context);
                                new ic.f(context).n("ab_update_progress_float", 0.0f);
                                ec.f.i().m(((EnterpriseDownloadInfo) this.f191b).f8002f, (com.oplus.ota.enterprise.a) this.f193f, new String[0]);
                            }
                        }
                    } else {
                        l.g("EnterpriseInstallRunnable", "ota patch file has been deleted");
                        b(FeedbackActivity.QUERY_QUE_NUM);
                    }
                    return;
                } catch (Exception e3) {
                    l.g("EnterpriseInstallRunnable", "EnterpriseInstallRunnableexception:" + e3.toString());
                    e3.printStackTrace();
                    b(1012);
                    return;
                }
            case 3:
                if (((PowerManager.WakeLock) this.f191b) == null) {
                    PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) ((Context) this.c).getSystemService("power")).newWakeLock(536870913, "ota:EnterpriseInstallRunnable");
                    this.f191b = wakeLockNewWakeLock;
                    wakeLockNewWakeLock.acquire();
                }
                try {
                    l.g("EnterpriseInstallRunnable", "ota start install!");
                    this.f192e = oc.a.b((Context) this.c);
                    File file2 = new File(((EnterpriseDownloadInfo) this.f192e).f8002f);
                    this.f193f = file2;
                    if (file2.exists()) {
                        l.g("EnterpriseInstallRunnable", "ota verifyOriginalPackage!");
                        String absolutePath2 = ((File) this.f193f).getAbsolutePath();
                        EnterpriseDownloadInfo enterpriseDownloadInfo2 = (EnterpriseDownloadInfo) this.f192e;
                        if (!hd.e.o(absolutePath2, enterpriseDownloadInfo2.d, enterpriseDownloadInfo2.f8000b)) {
                            b(DataTypeConstants.STATIC_EVENT_TYPE);
                            l.g("EnterpriseInstallRunnable", "ota verifyOriginalPackage Fail!");
                            oc.a.a((Context) this.c);
                            sc.a.b((Context) this.c);
                            wakeLock = (PowerManager.WakeLock) this.f191b;
                            if (wakeLock == null) {
                                return;
                            }
                        } else if (dd.a.S((Context) this.c)) {
                            b(DataTypeConstants.DEBUG_TYPE);
                            wakeLock = (PowerManager.WakeLock) this.f191b;
                            if (wakeLock == null) {
                                return;
                            }
                        } else if (dd.a.x((Context) this.c) < 20) {
                            b(10010);
                            wakeLock = (PowerManager.WakeLock) this.f191b;
                            if (wakeLock == null) {
                                return;
                            }
                        } else {
                            oc.a.l(14, (Context) this.c);
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add((File) this.f193f);
                            l.g("EnterpriseInstallRunnable", "installFile = " + ((File) this.f193f).getAbsolutePath());
                            new h((Context) this.c, 0);
                            try {
                                ic.f.f9938f.p("is_enterprise_update", true);
                                l.c("EnterpriseInstallRunnable", "Calling oplusInstallPackageList ...");
                                OplusRecoverySystem.oplusInstallPackageList((Context) this.c, arrayList2);
                            } catch (Throwable unused3) {
                                ic.f.f9938f.p("is_enterprise_update", false);
                                l.c("EnterpriseInstallRunnable", "package list install is not supported");
                                OplusRecoverySystem.installOplusOtaPackageSpecial((Context) this.c, arrayList2);
                            }
                            wakeLock = (PowerManager.WakeLock) this.f191b;
                            if (wakeLock == null) {
                                return;
                            }
                        }
                    } else {
                        l.g("EnterpriseInstallRunnable", "ota patch file has been deleted");
                        b(FeedbackActivity.QUERY_QUE_NUM);
                        wakeLock = (PowerManager.WakeLock) this.f191b;
                        if (wakeLock == null) {
                            return;
                        }
                    }
                    break;
                } catch (IOException e10) {
                    l.g("EnterpriseInstallRunnable", "EnterpriseInstallRunnable  exception:" + e10.toString());
                    e10.printStackTrace();
                    b(1012);
                    wakeLock = (PowerManager.WakeLock) this.f191b;
                    if (wakeLock == null) {
                        return;
                    }
                } finally {
                    PowerManager.WakeLock wakeLock3 = (PowerManager.WakeLock) this.f191b;
                    if (wakeLock3 != null) {
                        wakeLock3.release();
                        this.f191b = null;
                    }
                }
                wakeLock.release();
                return;
            case 4:
                List list2 = (List) this.d;
                ((k9.a) this.f193f).getClass();
                OTrackEvent oTrackEvent2 = (OTrackEvent) this.c;
                if (oTrackEvent2 != null) {
                    String str4 = oTrackEvent2.duid;
                    if (!TextUtils.isEmpty(str4) && str4.length() >= 10 && !"0000".equals(str4)) {
                        try {
                            j8.b.w(oTrackEvent2.duid);
                            j.a(q8.a.f12648b, oTrackEvent2.duid);
                            break;
                        } catch (Throwable unused4) {
                        }
                    }
                    String str5 = oTrackEvent2.ouid;
                    if (!TextUtils.isEmpty(str5) && str5.length() >= 10 && !"0000".equals(str5)) {
                        try {
                            j.b(q8.a.f12648b, oTrackEvent2.ouid);
                            break;
                        } catch (Throwable unused5) {
                        }
                    }
                }
                try {
                    b9.e eVar2 = x8.b.c;
                    if (eVar2 != null) {
                        eVar2.d();
                        if (!list2.isEmpty() && (strA2 = ((r9.b) list2.get(0)).a()) != null) {
                            ArrayList arrayList3 = new ArrayList(1);
                            arrayList3.add(strA2);
                            x8.b.c.c(arrayList3);
                        }
                    } else {
                        v8.d.k("MessageManager", "triggerConfigCheckAsync: configService is null");
                    }
                } catch (Throwable th3) {
                    v8.d.d(5, "MessageManager", "triggerConfigCheckAsync: FAILED", th3);
                }
                String str6 = (String) this.f191b;
                a8.d dVar2 = (a8.d) this.f192e;
                try {
                    n9.b bVar2 = x8.b.f13587g;
                    if (bVar2 != null) {
                        bVar2.d(str6, list2, dVar2);
                    } else {
                        dVar2.n();
                    }
                    return;
                } catch (Throwable th4) {
                    v8.d.d(5, "MessageManager", dc.a.u("[", str6, "] processIngest error"), th4);
                    try {
                        if (list2.isEmpty()) {
                            return;
                        }
                        dVar2.e(list2.size(), ValidationReason.OTHER.getCode(), ((r9.b) list2.get(0)).c(), ((r9.b) list2.get(0)).a());
                        dVar2.n();
                        return;
                    } catch (Throwable unused6) {
                        return;
                    }
                }
                break;
            default:
                if (((PowerManager.WakeLock) this.f191b) == null) {
                    PowerManager.WakeLock wakeLockNewWakeLock2 = ((PowerManager) ((Context) this.c).getSystemService("power")).newWakeLock(536870913, "ota:OTAInstallRunnable");
                    this.f191b = wakeLockNewWakeLock2;
                    wakeLockNewWakeLock2.acquire();
                }
                try {
                    ic.i.f9941f.m("ota_push_action_flags");
                    ic.i.f9941f.m("ota_push_expect_version_code");
                    l.c("OTAInstallRunnable", "installMode = local_pkg");
                    ((h) this.f193f).u("local_pkg", "ota_update_type");
                    a();
                    n8.g.D((Context) this.c);
                    n8.g.g2(Boolean.FALSE, (Context) this.c);
                    n8.g.A2();
                    ic.f.f9938f.r(17, "update_state");
                    ic.f.f9938f.p("local_update_notify", false);
                    c();
                    com.oplus.ota.opex.f.n((Context) this.c);
                    tc.a.a(OTAApplication.f7930i, (ArrayList) this.f192e, "recovery", true);
                    wakeLock2 = (PowerManager.WakeLock) this.f191b;
                    if (wakeLock2 == null) {
                        return;
                    }
                } catch (Exception e11) {
                    l.g("OTAInstallRunnable", "OTAInstallRunnable  exception:" + e11.toString());
                    e11.printStackTrace();
                    i iVar = (i) this.d;
                    Message messageObtainMessage = iVar.obtainMessage(7002);
                    Bundle bundle = new Bundle();
                    bundle.putInt("reason", 7005);
                    messageObtainMessage.setData(bundle);
                    iVar.sendMessage(messageObtainMessage);
                    n8.g.z((Context) this.c, true);
                    wakeLock2 = (PowerManager.WakeLock) this.f191b;
                    if (wakeLock2 == null) {
                        return;
                    }
                } finally {
                    PowerManager.WakeLock wakeLock4 = (PowerManager.WakeLock) this.f191b;
                    if (wakeLock4 != null) {
                        wakeLock4.release();
                        this.f191b = null;
                    }
                }
                wakeLock2.release();
                return;
        }
    }

    public /* synthetic */ f(Object obj, OTrackEvent oTrackEvent, List list, String str, a8.d dVar, int i9) {
        this.f190a = i9;
        this.f193f = obj;
        this.c = oTrackEvent;
        this.d = list;
        this.f191b = str;
        this.f192e = dVar;
    }

    public f(Context context, i iVar) {
        this.f190a = 5;
        this.f191b = null;
        this.f193f = null;
        this.c = context;
        this.d = iVar;
        this.f193f = new h(context, 1);
        this.f192e = new ArrayList();
    }

    public f(OplusTrack oplusTrack, Context context, String str, Map map, String str2) {
        this.f190a = 1;
        this.f193f = oplusTrack;
        this.c = context;
        this.f191b = str;
        this.d = map;
        this.f192e = str2;
    }
}
