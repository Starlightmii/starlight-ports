package aa;

import android.content.Context;
import android.content.ServiceConnection;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.ArrayMap;
import android.util.Log;
import android.view.View;
import androidx.preference.PreferenceFragment;
import androidx.preference.PreferenceScreen;
import androidx.preference.r;
import androidx.preference.u;
import com.allawn.cryptography.util.cbor.CborTagType;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.oplus.drs.statistics.DataTypeConstants;
import com.oplus.ota.compatibility.CompatibilityService;
import com.oplus.ota.db.PackageListInfo;
import com.oplus.ota.download.DownloadResult;
import com.oplus.ota.enterprise.EnterpriseOTAService;
import com.oplus.ota.enterprise.IObserver;
import com.oplus.ota.enterprise.db.EnterpriseContentProvider;
import com.oplus.ota.enterprise.download.EnterpriseDownloadInfo;
import com.oplus.ota.enterprise.download.EnterpriseDownloadService;
import com.oplus.ota.enterprise.download.EnterpriseDownloadTask$Result;
import com.oplus.ota.enterprise.download.IEnterpriseProgressObserver;
import com.oplus.ota.opex.h;
import com.oplus.otaui.activity.AgreementActivity;
import com.oplus.otaui.activity.DescriptionActivity;
import com.oplus.otaui.activity.OpexUpdateActivity;
import com.oplus.otaui.activity.fragment.FragmentBusy;
import com.oplus.thirdkit.sdk.util.Constants;
import hg.k;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import jc.i;
import jd.b0;
import jd.c0;
import jd.f0;
import kotlin.reflect.w;
import n8.l;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class e extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f189b;

    public /* synthetic */ e(Object obj, int i9) {
        this.f188a = i9;
        this.f189b = obj;
    }

    private final void a(Message message) {
        EnterpriseDownloadInfo enterpriseDownloadInfo;
        int i9;
        super.handleMessage(message);
        if (message.what == 1001 && (enterpriseDownloadInfo = (EnterpriseDownloadInfo) message.obj) != null) {
            ExecutorService executorService = EnterpriseDownloadService.f8005p;
            EnterpriseDownloadService enterpriseDownloadService = (EnterpriseDownloadService) this.f189b;
            enterpriseDownloadService.getClass();
            l.c("EnterpriseDownloadService", "processStartDownloadEvent");
            if (enterpriseDownloadService.f8007b == null) {
                l.i("EnterpriseDownloadService", "no ProgressObserver registered! init first!");
                return;
            }
            if (enterpriseDownloadService.f8013j) {
                l.i("EnterpriseDownloadService", "already downloading! do not accept new request!!!!");
                return;
            }
            enterpriseDownloadService.f8010g = enterpriseDownloadInfo;
            enterpriseDownloadService.f8011h = null;
            enterpriseDownloadService.f8006a.acquire();
            if (EnterpriseDownloadService.f8005p.isShutdown()) {
                EnterpriseDownloadService.f8005p = Executors.newCachedThreadPool();
            }
            IEnterpriseProgressObserver iEnterpriseProgressObserver = enterpriseDownloadService.f8007b;
            com.oplus.ota.enterprise.download.f fVar = new com.oplus.ota.enterprise.download.f();
            fVar.f8024a = false;
            fVar.f8026e = false;
            fVar.f8027f = false;
            fVar.d = enterpriseDownloadInfo;
            fVar.f8025b = enterpriseDownloadService;
            fVar.c = iEnterpriseProgressObserver;
            enterpriseDownloadService.f8012i = fVar;
            try {
                Future futureSubmit = EnterpriseDownloadService.f8005p.submit(fVar);
                enterpriseDownloadService.f8013j = true;
                try {
                    try {
                        EnterpriseDownloadTask$Result enterpriseDownloadTask$Result = (EnterpriseDownloadTask$Result) futureSubmit.get();
                        l.g("EnterpriseDownloadService", "download result = [" + enterpriseDownloadTask$Result + "]");
                        enterpriseDownloadService.f8011h = enterpriseDownloadService.f8012i.d;
                        switch (com.oplus.ota.enterprise.download.d.f8022a[enterpriseDownloadTask$Result.ordinal()]) {
                            case 1:
                                EnterpriseDownloadInfo enterpriseDownloadInfo2 = enterpriseDownloadService.f8011h;
                                if (enterpriseDownloadInfo2 != null) {
                                    enterpriseDownloadInfo2.f8001e = 4;
                                    oc.a.k(enterpriseDownloadService, enterpriseDownloadInfo2.f8002f);
                                }
                                break;
                            case 2:
                                EnterpriseDownloadInfo enterpriseDownloadInfo3 = enterpriseDownloadService.f8011h;
                                if (enterpriseDownloadInfo3 != null) {
                                    enterpriseDownloadInfo3.f8001e = 3;
                                    enterpriseDownloadInfo3.f8004h = -5;
                                }
                                break;
                            case 3:
                                EnterpriseDownloadInfo enterpriseDownloadInfo4 = enterpriseDownloadService.f8011h;
                                if (enterpriseDownloadInfo4 != null) {
                                    enterpriseDownloadInfo4.f8001e = 3;
                                    enterpriseDownloadInfo4.f8004h = -9;
                                }
                                break;
                            case 4:
                                EnterpriseDownloadInfo enterpriseDownloadInfo5 = enterpriseDownloadService.f8011h;
                                if (enterpriseDownloadInfo5 != null) {
                                    enterpriseDownloadInfo5.f8001e = 3;
                                    enterpriseDownloadInfo5.f8004h = -6;
                                }
                                break;
                            case 5:
                                EnterpriseDownloadInfo enterpriseDownloadInfo6 = enterpriseDownloadService.f8011h;
                                if (enterpriseDownloadInfo6 != null) {
                                    enterpriseDownloadInfo6.f8001e = 3;
                                    enterpriseDownloadInfo6.f8004h = -7;
                                }
                                break;
                            case 6:
                                EnterpriseDownloadInfo enterpriseDownloadInfo7 = enterpriseDownloadService.f8011h;
                                if (enterpriseDownloadInfo7 != null) {
                                    enterpriseDownloadInfo7.f8001e = 3;
                                    enterpriseDownloadInfo7.f8004h = -8;
                                }
                                break;
                            case 7:
                                EnterpriseDownloadInfo enterpriseDownloadInfo8 = enterpriseDownloadService.f8011h;
                                if (enterpriseDownloadInfo8 != null) {
                                    enterpriseDownloadInfo8.f8001e = 9;
                                    enterpriseDownloadInfo8.c = 0L;
                                    enterpriseDownloadService.f8012i.a();
                                }
                                break;
                            case 8:
                                EnterpriseDownloadInfo enterpriseDownloadInfo9 = enterpriseDownloadService.f8011h;
                                if (enterpriseDownloadInfo9 != null) {
                                    enterpriseDownloadInfo9.f8001e = 8;
                                    enterpriseDownloadInfo9.f8004h = -3;
                                    enterpriseDownloadInfo9.c = 0L;
                                    enterpriseDownloadService.f8012i.a();
                                }
                                break;
                            case 9:
                                EnterpriseDownloadInfo enterpriseDownloadInfo10 = enterpriseDownloadService.f8011h;
                                if (enterpriseDownloadInfo10 != null) {
                                    enterpriseDownloadInfo10.f8001e = 5;
                                    enterpriseDownloadInfo10.f8004h = -1;
                                    enterpriseDownloadInfo10.c = 0L;
                                    enterpriseDownloadService.f8012i.a();
                                }
                                break;
                            case 10:
                                EnterpriseDownloadInfo enterpriseDownloadInfo11 = enterpriseDownloadService.f8011h;
                                if (enterpriseDownloadInfo11 != null) {
                                    enterpriseDownloadInfo11.f8001e = 7;
                                    enterpriseDownloadInfo11.f8004h = -2;
                                    enterpriseDownloadInfo11.c = 0L;
                                    enterpriseDownloadService.f8012i.a();
                                }
                                break;
                        }
                        EnterpriseDownloadService.f8005p.shutdown();
                        if (enterpriseDownloadService.f8011h != null) {
                            if (i9 == i) {
                                try {
                                } catch (InterruptedException e3) {
                                    e = e3;
                                    e.printStackTrace();
                                }
                            }
                        }
                    } catch (InterruptedException | CancellationException | ExecutionException e10) {
                        l.i("EnterpriseDownloadService", "InterruptedException in startdownload " + e10);
                        if (enterpriseDownloadService.f8011h == null) {
                            enterpriseDownloadService.f8011h = new EnterpriseDownloadInfo(enterpriseDownloadService.f8010g);
                        }
                        EnterpriseDownloadInfo enterpriseDownloadInfo12 = enterpriseDownloadService.f8011h;
                        enterpriseDownloadInfo12.f8001e = 5;
                        enterpriseDownloadInfo12.f8004h = -4;
                        enterpriseDownloadInfo12.c = 0L;
                        enterpriseDownloadService.f8012i.a();
                        EnterpriseDownloadService.f8005p.shutdown();
                        if (enterpriseDownloadService.f8011h != null) {
                            if (i9 == i) {
                                try {
                                } catch (InterruptedException e11) {
                                    e = e11;
                                    e.printStackTrace();
                                }
                            }
                        }
                    }
                    if (enterpriseDownloadService.f8011h == null) {
                        EnterpriseDownloadInfo enterpriseDownloadInfo13 = new EnterpriseDownloadInfo(enterpriseDownloadService.f8010g);
                        enterpriseDownloadService.f8011h = enterpriseDownloadInfo13;
                        enterpriseDownloadInfo13.f8001e = 5;
                        enterpriseDownloadInfo13.f8004h = -4;
                        enterpriseDownloadInfo13.c = 0L;
                    }
                    IEnterpriseProgressObserver iEnterpriseProgressObserver2 = enterpriseDownloadService.f8007b;
                    if (iEnterpriseProgressObserver2 != null) {
                        try {
                            iEnterpriseProgressObserver2.onDownloadUpdated(enterpriseDownloadService.f8011h);
                        } catch (RemoteException e12) {
                            e12.printStackTrace();
                        }
                    } else {
                        l.d("EnterpriseDownloadService", "progress observer is null in processStartDownloadEvent");
                    }
                    enterpriseDownloadService.f8013j = false;
                } finally {
                    EnterpriseDownloadService.f8005p.shutdown();
                    EnterpriseDownloadInfo enterpriseDownloadInfo14 = enterpriseDownloadService.f8011h;
                    if (enterpriseDownloadInfo14 != null && enterpriseDownloadInfo14.f8001e == 9) {
                        try {
                            EnterpriseDownloadService.f8005p.awaitTermination(3L, TimeUnit.SECONDS);
                        } catch (InterruptedException e13) {
                            e13.printStackTrace();
                        }
                    }
                    enterpriseDownloadService.f8006a.release();
                }
            } catch (RejectedExecutionException unused) {
                l.i("EnterpriseDownloadService", "click too quick");
            }
        }
    }

    private final void b(Message message) {
        ServiceConnection serviceConnection;
        super.handleMessage(message);
        String string = message.getData().getString("IdType");
        int i9 = message.what;
        if (i9 == 1) {
            ((gh.e) this.f189b).getClass();
            if (((gh.e) this.f189b).f9344a == null) {
                Log.e("IDHelper", ((gh.e) this.f189b).f9345b + " 1009");
                return;
            }
            try {
                String strF = ((gh.e) this.f189b).f(string);
                gh.e eVar = (gh.e) this.f189b;
                Context context = eVar.f9349h;
                switch (eVar.f9352k) {
                    case 0:
                        gh.b.f9341a.i(context, string, strF);
                        break;
                    case 1:
                        gh.b.f9341a.i(context, string, strF);
                        break;
                    default:
                        xd.a.f13615a.i(context, string, strF);
                        break;
                }
                synchronized (((gh.e) this.f189b).d) {
                    try {
                        ((gh.e) this.f189b).d.notify();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            } catch (RemoteException e3) {
                s4.a.N("1005", e3);
                return;
            } catch (Exception e10) {
                s4.a.N("1054", e10);
                return;
            }
        }
        if (i9 == 2) {
            gh.e eVar2 = (gh.e) this.f189b;
            synchronized (eVar2) {
                try {
                    try {
                        if (eVar2.f9344a != null) {
                            Context context2 = eVar2.f9349h;
                            if (context2 != null && (serviceConnection = eVar2.f9346e) != null) {
                                context2.unbindService(serviceConnection);
                            }
                            eVar2.f9344a = null;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } catch (Exception e11) {
                    s4.a.N("1010", e11);
                }
            }
            return;
        }
        if (i9 != 3) {
            return;
        }
        if (((gh.e) this.f189b).f9344a == null) {
            Log.e("IDHelper", ((gh.e) this.f189b).f9345b + " 1009");
            return;
        }
        try {
            ((gh.e) this.f189b).f(string);
            synchronized (((gh.e) this.f189b).d) {
                try {
                    ((gh.e) this.f189b).d.notify();
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        } catch (RemoteException e12) {
            s4.a.N("1055", e12);
        } catch (Exception e13) {
            s4.a.N("1056", e13);
        }
    }

    private final void c(Message message) {
        super.handleMessage(message);
        int i9 = message.what;
        dc.a.m(i9, "Compatibility--handlerMessage what: ", "CompatibilityService");
        if (i9 == 101) {
            n8.g.M2(((CompatibilityService) this.f189b).f7938b, "query_job", true);
            CompatibilityService.c.execute(new a5.e(((CompatibilityService) this.f189b).f7938b, 21, this, false));
        } else {
            if (i9 != 102) {
                return;
            }
            ic.f.f9938f.r(message.getData().getInt("compability_search_result", 0), "compability_search_result");
            w.G(((CompatibilityService) this.f189b).f7938b, w.n());
        }
    }

    private final void d(Message message) {
        int i9 = message.what;
        DownloadResult downloadResult = ((jc.g) this.f189b).f10437a;
        DownloadResult downloadResult2 = DownloadResult.NONE;
        if (downloadResult != downloadResult2 && i9 >= 2001) {
            l.g("StreamingDownloadTask", "download end,not receiving callback messages");
        }
        int i10 = ec.f.i().d;
        l.g("StreamingDownloadTask", " DownloadHandler Status: " + i9 + ", updateEngineState: " + i10);
        switch (i9) {
            case DataTypeConstants.USER_ACTION /* 1001 */:
                if (((jc.g) this.f189b).f10437a == downloadResult2) {
                    ArrayList arrayList = dd.a.f8590a;
                    boolean zH1 = n8.g.h1();
                    int i11 = zH1 ? 40 : 120;
                    String str = zH1 ? "/data/ota_package/OTA/.otaPackage/.SAU/zip/streamingDownload.zip" : "/data/ota_package/OTA/.otaPackage/streamingDownload.zip";
                    int i12 = ec.g.i(i11, ((jc.g) this.f189b).f10438b);
                    if (i12 == -1) {
                        jc.g.a((jc.g) this.f189b, DownloadResult.PAUSED_AUTO_JOB);
                    } else {
                        if (i12 == 1) {
                            ec.g.z(i11, ((jc.g) this.f189b).f10438b);
                            ec.f.i().h();
                        }
                        Bundle data = message.getData();
                        String string = data.getString("url", "");
                        long j2 = data.getLong("offset", 0L);
                        long j3 = data.getLong("size", 0L);
                        String[] stringArray = data.getStringArray("headers");
                        jc.g gVar = (jc.g) this.f189b;
                        gVar.d.f7949i.set(gVar.f10439e, 1);
                        ((jc.g) this.f189b).d.J = 2;
                        ec.g.A(str);
                        ec.f.i().k(((jc.g) this.f189b).f10440f);
                        ec.f.i().d(string, j2, j3, stringArray);
                    }
                    break;
                }
                break;
            case 1002:
                if (((jc.g) this.f189b).f10437a == downloadResult2) {
                    if (i10 == 5) {
                        l.c("StreamingDownloadTask", "finalizing don`t pause!");
                    } else {
                        int i13 = message.getData().getInt("dueToJob", 0);
                        if (i13 == 0) {
                            jc.g.a((jc.g) this.f189b, DownloadResult.PAUSED_MANUAL);
                        } else if (i13 == 1) {
                            jc.g.a((jc.g) this.f189b, DownloadResult.PAUSED_AUTO_JOB);
                        } else if (i13 == 2) {
                            jc.g.a((jc.g) this.f189b, DownloadResult.PAUSED_WAIT_WIFI);
                        } else if (i13 == 3) {
                            jc.g.a((jc.g) this.f189b, DownloadResult.PAUSED_WAIT_NETWORK);
                        }
                        jc.g gVar2 = (jc.g) this.f189b;
                        gVar2.f10443i.a(gVar2.f10437a);
                        if (ec.a.c.contains(Integer.valueOf(ec.g.u(((jc.g) this.f189b).f10438b)))) {
                            ec.f.i().f();
                        } else {
                            l.d("StreamingDownloadTask", "shouldn't happen!!!");
                        }
                    }
                    break;
                }
                break;
            case DataTypeConstants.PAGE_VISIT /* 1003 */:
                for (int i14 = 0; i14 < ((jc.g) this.f189b).d.f7949i.size(); i14++) {
                    ((jc.g) this.f189b).d.f7949i.set(i14, 0);
                    ((jc.g) this.f189b).d.f7950j.set(i14, 0L);
                }
                jc.g.a((jc.g) this.f189b, DownloadResult.CANCELED);
                jc.g gVar3 = (jc.g) this.f189b;
                gVar3.f10443i.a(gVar3.f10437a);
                if (ec.a.c.contains(Integer.valueOf(ec.g.u(((jc.g) this.f189b).f10438b)))) {
                    ec.f.i().h();
                } else {
                    l.c("StreamingDownloadTask", "UpdateEngine User change,don't cancel");
                }
                break;
            case DataTypeConstants.EXCEPTION /* 1004 */:
                for (int i15 = 0; i15 < ((jc.g) this.f189b).d.f7949i.size(); i15++) {
                    ((jc.g) this.f189b).d.f7949i.set(i15, 0);
                    ((jc.g) this.f189b).d.f7950j.set(i15, 0L);
                }
                ((jc.g) this.f189b).f10443i.getClass();
                try {
                    File file = new File(i.d());
                    if (file.exists()) {
                        hd.e.c(file);
                    }
                } catch (Exception unused) {
                    l.i("StreamingMetadata", "error occur while cleaning files");
                }
                if (ec.a.c.contains(Integer.valueOf(ec.g.u(((jc.g) this.f189b).f10438b)))) {
                    ec.f.i().h();
                } else {
                    l.c("StreamingDownloadTask", "UpdateEngine User change,don't clean");
                }
                break;
            default:
                switch (i9) {
                    case MspSdkCode.EXCEPTION_CODE_2001_DOWN_APP /* 2001 */:
                        float f3 = message.getData().getFloat("progress", 0.0f);
                        if (f3 >= 0.001f) {
                            jc.g gVar4 = (jc.g) this.f189b;
                            long jLongValue = ((Long) gVar4.d.d.get(gVar4.f10439e)).longValue();
                            jc.g gVar5 = (jc.g) this.f189b;
                            gVar5.d.f7950j.set(gVar5.f10439e, Long.valueOf((long) (f3 * jLongValue)));
                            jc.g gVar6 = (jc.g) this.f189b;
                            gVar6.d.f7949i.set(gVar6.f10439e, 1);
                            jc.g gVar7 = (jc.g) this.f189b;
                            PackageListInfo packageListInfo = gVar7.d;
                            packageListInfo.J = 2;
                            gVar7.c.f10418b.J(packageListInfo);
                            break;
                        }
                        break;
                    case MspSdkCode.EXCEPTION_CODE_2002_MISS_MSP_APP_MIN_VERSION /* 2002 */:
                        jc.g gVar8 = (jc.g) this.f189b;
                        PackageListInfo packageListInfo2 = gVar8.d;
                        packageListInfo2.J = 3;
                        gVar8.c.f10418b.J(packageListInfo2);
                        break;
                    case MspSdkCode.EXCEPTION_CODE_2003_MISS_SDK_KIT_NAME /* 2003 */:
                        int i16 = message.getData().getInt("resultCode", 0);
                        if (i16 != 0) {
                            if (i16 == 28) {
                                jc.g.a((jc.g) this.f189b, DownloadResult.FAILED_DOWNLOAD_OPERATION_EXECUTION_ERROR);
                            } else if (i16 == 48) {
                                jc.g.a((jc.g) this.f189b, DownloadResult.FAILED_DOWNLOAD_INTERRUPTED_ERROR);
                            } else if (i16 != 52) {
                                if (i16 == 60) {
                                    jc.g.a((jc.g) this.f189b, DownloadResult.FAILED_NO_SPACE);
                                } else if (i16 == 9) {
                                    jc.g.a((jc.g) this.f189b, DownloadResult.PAUSED_NETWORK_ERR);
                                } else if (i16 != 10) {
                                    ic.f.f9938f.r(i16, "streaming_download_fail_extra_reason");
                                    jc.g.a((jc.g) this.f189b, DownloadResult.FAILED);
                                } else {
                                    jc.g.a((jc.g) this.f189b, DownloadResult.FAILED_HASH_MISMATCH_ERROR);
                                }
                            }
                        }
                        jc.g.a((jc.g) this.f189b, DownloadResult.SUCCESS);
                        break;
                    case MspSdkCode.EXCEPTION_CODE_2004_IPC_BUNDLE_NULL /* 2004 */:
                        jc.g gVar9 = (jc.g) this.f189b;
                        PackageListInfo packageListInfo3 = gVar9.d;
                        packageListInfo3.J = 23;
                        gVar9.c.f10418b.J(packageListInfo3);
                        break;
                }
                break;
        }
    }

    private final void e(Message message) {
        if (message.what != 1) {
            return;
        }
        DescriptionActivity descriptionActivity = (DescriptionActivity) ((jd.a) this.f189b).c;
        descriptionActivity.T = true;
        descriptionActivity.s0();
    }

    private final void f(Message message) {
        if (message.what != 1) {
            return;
        }
        FragmentBusy fragmentBusy = (FragmentBusy) this.f189b;
        fragmentBusy.d = true;
        fragmentBusy.f8263b.D0();
    }

    /* JADX WARN: Code duplicated, block: B:218:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f4 A[Catch: Exception -> 0x008a, TRY_LEAVE, TryCatch #7 {Exception -> 0x008a, blocks: (B:35:0x007f, B:37:0x0085, B:40:0x008d, B:51:0x00b8, B:52:0x00cc, B:53:0x00e0, B:54:0x00f4), top: B:317:0x007f }] */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i9;
        int i10;
        switch (this.f188a) {
            case 0:
                g gVar = (g) this.f189b;
                try {
                    int i11 = message.what;
                    if (i11 == 2) {
                        if (message.obj != null) {
                            throw new ClassCastException();
                        }
                        gVar.getClass();
                        throw null;
                    }
                    if (i11 == 3) {
                        d dVar = (d) message.obj;
                        gVar.getClass();
                        List list = dVar.f186a;
                        if (!list.isEmpty()) {
                            String string = dVar.f187b;
                            if (string == null || string.isEmpty()) {
                                string = UUID.randomUUID().toString();
                            }
                            gVar.r(string, list);
                        }
                    }
                    return;
                } catch (Throwable th) {
                    try {
                        v8.d.d(5, "TrackPreprocessThread", "handleMessage error", th);
                    } finally {
                        ((AtomicInteger) gVar.c).decrementAndGet();
                    }
                }
                break;
            case 1:
                if (message.what != 1) {
                    return;
                }
                PreferenceFragment preferenceFragment = (PreferenceFragment) this.f189b;
                PreferenceScreen preferenceScreen = preferenceFragment.f1910b.f1973g;
                if (preferenceScreen != null) {
                    preferenceFragment.c.setAdapter(new u(preferenceScreen));
                    preferenceScreen.p();
                    return;
                }
                return;
            case 2:
                if (message.what != 1) {
                    return;
                }
                r rVar = (r) this.f189b;
                PreferenceScreen preferenceScreen2 = rVar.Z.f1973g;
                if (preferenceScreen2 != null) {
                    rVar.f1954a0.setAdapter(new u(preferenceScreen2));
                    preferenceScreen2.p();
                    return;
                }
                return;
            case 3:
                if (message.what == 1) {
                    ((com.oplus.drs.core.rt.b) this.f189b).b(0, (List) message.obj);
                    return;
                }
                return;
            case 4:
                super.handleMessage(message);
                EnterpriseOTAService enterpriseOTAService = (EnterpriseOTAService) this.f189b;
                int iE = oc.a.e(enterpriseOTAService.f7983e);
                dc.a.m(iE, "ota-status-is : ", "EnterpriseOTAService");
                Context context = enterpriseOTAService.f7983e;
                l.c("EnterpriseDBUtil", "printTable");
                Cursor cursorQuery = context.getContentResolver().query(EnterpriseContentProvider.f7997b, oc.a.f12048a, "", null, null);
                if (cursorQuery != null) {
                    int i12 = 0;
                    while (cursorQuery.moveToNext()) {
                        try {
                            l.c("EnterpriseDBUtil", "\n===================start====================== " + i12);
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("orderName = ");
                            sb2.append(cursorQuery.getString(1));
                            sb2.append("\ncreateTime = ");
                            sb2.append(cursorQuery.getString(2));
                            sb2.append("\npackageSize = ");
                            int i13 = i12;
                            sb2.append(cursorQuery.getLong(3));
                            sb2.append("\nrollbackAble = ");
                            sb2.append(cursorQuery.getString(4));
                            sb2.append("\npackageUrl = ");
                            sb2.append(cursorQuery.getString(5));
                            sb2.append("\npackageMd5 = ");
                            sb2.append(cursorQuery.getString(6));
                            sb2.append("\nupdateString = ");
                            sb2.append(cursorQuery.getString(7));
                            sb2.append("\nprivicyPolicy = ");
                            sb2.append(cursorQuery.getString(8));
                            sb2.append("\nnewVersion = ");
                            sb2.append(cursorQuery.getString(9));
                            sb2.append("\nlocalVersion = ");
                            sb2.append(cursorQuery.getString(10));
                            sb2.append("\ndownloadedSize = ");
                            sb2.append(cursorQuery.getLong(11));
                            sb2.append("\ntotalSize = ");
                            sb2.append(cursorQuery.getLong(12));
                            sb2.append("\notaState = ");
                            sb2.append(cursorQuery.getInt(13));
                            sb2.append("\nlocalPkgPath = ");
                            sb2.append(cursorQuery.getString(14));
                            sb2.append("\ndownloadStateReason = ");
                            sb2.append(cursorQuery.getInt(15));
                            l.c("EnterpriseDBUtil", sb2.toString());
                            l.c("EnterpriseDBUtil", "\n====================end=====================");
                            i12 = i13 + 1;
                        } catch (Throwable th2) {
                            cursorQuery.close();
                            throw th2;
                        }
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                int i14 = message.what;
                if (i14 == 110) {
                    l.c("EnterpriseOTAService", "MSG_INSTALL");
                    Context context2 = enterpriseOTAService.f7983e;
                    ArrayMap arrayMap = new ArrayMap();
                    a.a.d(false, arrayMap);
                    dc.a.d(arrayMap, new StringBuilder("report enterprise ota status start install : "), "EnterpriseOplusUpdateUtil", "2002").onCommon(context2, "ota_enterprise_report", "ota_status_start_install", arrayMap);
                    sc.b.e(enterpriseOTAService.f7983e).a();
                    Context context3 = enterpriseOTAService.f7983e;
                    e eVar = enterpriseOTAService.f7982b;
                    f fVar = new f(3);
                    fVar.f191b = null;
                    fVar.f192e = null;
                    fVar.f193f = null;
                    fVar.c = context3;
                    fVar.d = eVar;
                    enterpriseOTAService.d.execute(fVar);
                    return;
                }
                if (i14 == 114) {
                    l.c("EnterpriseOTAService", "MSG_NETWORK_ERROR");
                    if (enterpriseOTAService.f7988j) {
                        enterpriseOTAService.f7988j = false;
                        l.c("EnterpriseOTAService", "DI MSG_NETWORK_ERROR");
                        return;
                    }
                    IObserver iObserver = EnterpriseOTAService.f7979t;
                    if (iObserver == null) {
                        l.c("EnterpriseOTAService", "mEntryObserver is null");
                        return;
                    }
                    try {
                        iObserver.hasUpdate(DataTypeConstants.COMMON);
                        return;
                    } catch (RemoteException e3) {
                        e3.printStackTrace();
                        return;
                    }
                }
                if (i14 == 115) {
                    l.c("EnterpriseOTAService", "MSG_VERIFY_ERROR");
                    Context context4 = enterpriseOTAService.f7983e;
                    ArrayMap arrayMap2 = new ArrayMap();
                    a.a.d(false, arrayMap2);
                    dc.a.d(arrayMap2, new StringBuilder("report enterprise ota update code invalid : "), "EnterpriseOplusUpdateUtil", "2002").onCommon(context4, "ota_enterprise_report", "times_update_code_invalid", arrayMap2);
                    if (enterpriseOTAService.f7988j) {
                        enterpriseOTAService.f7988j = false;
                        l.c("EnterpriseOTAService", "DI MSG_VERIFY_ERROR");
                        return;
                    }
                    IObserver iObserver2 = EnterpriseOTAService.f7979t;
                    if (iObserver2 == null) {
                        l.c("EnterpriseOTAService", "mEntryObserver is null");
                        return;
                    }
                    try {
                        iObserver2.hasUpdate(DataTypeConstants.SPECIAL_APP_START);
                        return;
                    } catch (RemoteException e10) {
                        e10.printStackTrace();
                        return;
                    }
                }
                switch (i14) {
                    case 101:
                        l.c("EnterpriseOTAService", "MSG_QUERY_UPDATE");
                        if (EnterpriseOTAService.f7980u.contains(Integer.valueOf(iE))) {
                            l.c("EnterpriseOTAService", "ota status is : " + iE + " no need to query!");
                            return;
                        }
                        if (ec.g.s()) {
                            l.c("EnterpriseOTAService", "Update Engine isMerging, return!");
                            IObserver iObserver3 = EnterpriseOTAService.f7979t;
                            if (iObserver3 == null) {
                                l.c("EnterpriseOTAService", "mEntryObserver is null");
                                return;
                            }
                            try {
                                iObserver3.hasUpdate(DataTypeConstants.USER_ACTION);
                                return;
                            } catch (RemoteException e11) {
                                e11.printStackTrace();
                                return;
                            }
                        }
                        String string2 = message.getData().getString("verifyCode", "");
                        String strD = ub.a.d(enterpriseOTAService.f7983e, "");
                        l.c("EnterpriseOTAService", "verifyCode = " + string2 + "   ,savedVerifyCode = " + strD);
                        if (!"".equals(string2)) {
                            i9 = 6;
                            if (string2.length() != 6) {
                            }
                            n8.g.M2(enterpriseOTAService.f7983e, "query_job", true);
                            enterpriseOTAService.f7987i = string2;
                            if ("".equals(string2) || string2.length() != 6) {
                                enterpriseOTAService.f7987i = strD;
                            }
                            Context context5 = enterpriseOTAService.f7983e;
                            e eVar2 = enterpriseOTAService.f7982b;
                            String str = enterpriseOTAService.f7987i;
                            rc.b bVar = new rc.b();
                            bVar.f12800a = context5;
                            bVar.f12801b = eVar2;
                            bVar.c = str;
                            bVar.d = androidx.view.e.p(new StringBuilder(), hd.b.f9638p, "/upgrade/getResource?");
                            enterpriseOTAService.d.execute(bVar);
                            return;
                        }
                        i9 = 6;
                        if ("".equals(strD) || strD.length() != i9) {
                            if (enterpriseOTAService.f7988j) {
                                enterpriseOTAService.f7988j = false;
                                l.c("EnterpriseOTAService", "DI Give up check update");
                                return;
                            }
                            IObserver iObserver4 = EnterpriseOTAService.f7979t;
                            if (iObserver4 == null) {
                                l.c("EnterpriseOTAService", "mEntryObserver is null");
                                return;
                            }
                            try {
                                iObserver4.hasUpdate(DataTypeConstants.EXCEPTION);
                                return;
                            } catch (RemoteException e12) {
                                e12.printStackTrace();
                                return;
                            }
                        }
                        n8.g.M2(enterpriseOTAService.f7983e, "query_job", true);
                        enterpriseOTAService.f7987i = string2;
                        if ("".equals(string2)) {
                            enterpriseOTAService.f7987i = strD;
                        } else {
                            enterpriseOTAService.f7987i = strD;
                        }
                        Context context6 = enterpriseOTAService.f7983e;
                        e eVar3 = enterpriseOTAService.f7982b;
                        String str2 = enterpriseOTAService.f7987i;
                        rc.b bVar2 = new rc.b();
                        bVar2.f12800a = context6;
                        bVar2.f12801b = eVar3;
                        bVar2.c = str2;
                        bVar2.d = androidx.view.e.p(new StringBuilder(), hd.b.f9638p, "/upgrade/getResource?");
                        enterpriseOTAService.d.execute(bVar2);
                        return;
                    case 102:
                        l.c("EnterpriseOTAService", "MSG_HAVE_UPDATE");
                        Context context7 = enterpriseOTAService.f7983e;
                        ExecutorService executorService = enterpriseOTAService.d;
                        ArrayMap arrayMap3 = new ArrayMap();
                        a.a.d(false, arrayMap3);
                        dc.a.d(arrayMap3, new StringBuilder("report enterprise ota status have update : "), "EnterpriseOplusUpdateUtil", "2002").onCommon(context7, "ota_enterprise_report", "ota_status_have_update", arrayMap3);
                        executorService.execute(new a5.e(context7));
                        new ic.f(enterpriseOTAService.f7983e).u(enterpriseOTAService.f7987i, "verifyCode");
                        if (enterpriseOTAService.f7988j) {
                            enterpriseOTAService.f7988j = false;
                            enterpriseOTAService.c(message);
                            return;
                        }
                        IObserver iObserver5 = EnterpriseOTAService.f7979t;
                        if (iObserver5 == null) {
                            l.c("EnterpriseOTAService", "mEntryObserver is null");
                            return;
                        }
                        try {
                            iObserver5.hasUpdate(1002);
                            return;
                        } catch (RemoteException e13) {
                            e13.printStackTrace();
                            return;
                        }
                    case 103:
                        l.c("EnterpriseOTAService", "MSG_NO_UPDATE");
                        new ic.f(enterpriseOTAService.f7983e).u(enterpriseOTAService.f7987i, "verifyCode");
                        if (enterpriseOTAService.f7988j) {
                            enterpriseOTAService.f7988j = false;
                            l.c("EnterpriseOTAService", "DI MSG_NO_UPDATE");
                            return;
                        }
                        IObserver iObserver6 = EnterpriseOTAService.f7979t;
                        if (iObserver6 == null) {
                            l.c("EnterpriseOTAService", "mEntryObserver is null");
                            return;
                        }
                        try {
                            iObserver6.hasUpdate(DataTypeConstants.USER_ACTION);
                            return;
                        } catch (RemoteException e14) {
                            e14.printStackTrace();
                            return;
                        }
                    case 104:
                        l.c("EnterpriseOTAService", "MSG_SAME_UPDATE");
                        new ic.f(enterpriseOTAService.f7983e).u(enterpriseOTAService.f7987i, "verifyCode");
                        if (enterpriseOTAService.f7988j) {
                            enterpriseOTAService.f7988j = false;
                            enterpriseOTAService.c(message);
                            return;
                        }
                        IObserver iObserver7 = EnterpriseOTAService.f7979t;
                        if (iObserver7 == null) {
                            l.c("EnterpriseOTAService", "mEntryObserver is null");
                            return;
                        }
                        try {
                            iObserver7.hasUpdate(DataTypeConstants.PAGE_VISIT);
                            return;
                        } catch (RemoteException e15) {
                            e15.printStackTrace();
                            return;
                        }
                    case 105:
                        int iE2 = oc.a.e(enterpriseOTAService.f7983e);
                        dc.a.m(iE2, "MSG_DOWNLOAD otaState = ", "EnterpriseOTAService");
                        if (iE2 != 5) {
                            if (iE2 == 7 && k.c(enterpriseOTAService.f7983e)) {
                                oc.a.l(8, enterpriseOTAService.f7983e);
                                sc.b.e(enterpriseOTAService.f7983e).h();
                                enterpriseOTAService.b();
                                return;
                            }
                            return;
                        }
                        EnterpriseDownloadInfo enterpriseDownloadInfoB = oc.a.b(enterpriseOTAService.f7983e);
                        enterpriseDownloadInfoB.f8003g = 1;
                        if (enterpriseDownloadInfoB.c == enterpriseDownloadInfoB.d) {
                            l.i("EnterpriseOTAService", "info.downloadedSize == info.totalSize");
                            return;
                        }
                        a.a.J(enterpriseOTAService.f7983e);
                        enterpriseOTAService.f7986h.h(enterpriseDownloadInfoB);
                        oc.a.l(2, enterpriseOTAService.f7983e);
                        oc.a.i(0, enterpriseOTAService.f7983e);
                        return;
                    default:
                        switch (i14) {
                            case 117:
                                sc.b.e(enterpriseOTAService.f7983e).a();
                                int i15 = message.getData().getInt("reason", 0);
                                a.a.K(i15, enterpriseOTAService.f7983e);
                                l.c("EnterpriseOTAService", "MSG_CAN_NOT_INSTALL ,failReason =  " + i15);
                                IObserver iObserver8 = EnterpriseOTAService.f7979t;
                                if (iObserver8 == null) {
                                    l.c("EnterpriseOTAService", "mEntryObserver is null");
                                    return;
                                }
                                try {
                                    iObserver8.showVerifyResult(0, i15);
                                    return;
                                } catch (RemoteException e16) {
                                    e16.printStackTrace();
                                    return;
                                }
                            case 118:
                                l.c("EnterpriseOTAService", "MSG_REPORT_INSTALL_RESULT");
                                boolean z10 = message.getData().getBoolean("RESULT", false);
                                Context context8 = enterpriseOTAService.f7983e;
                                e eVar4 = enterpriseOTAService.f7982b;
                                rc.a aVar = new rc.a();
                                aVar.f12798a = context8;
                                aVar.f12799b = eVar4;
                                aVar.c = z10;
                                aVar.d = androidx.view.e.p(new StringBuilder(), hd.b.f9638p, "/upgrade/afterUpgrade");
                                enterpriseOTAService.d.execute(aVar);
                                return;
                            case 119:
                                l.c("EnterpriseOTAService", "MSG_INSTALL_RESULT_REPORT_SUCCESS");
                                enterpriseOTAService.f7984f.p("needReportInstallResult", false);
                                enterpriseOTAService.f7984f.u("", "installResult");
                                return;
                            case 120:
                                l.c("EnterpriseOTAService", "MSG_INSTALL_RESULT_REPORT_FAIL");
                                enterpriseOTAService.f7984f.p("needReportInstallResult", true);
                                enterpriseOTAService.f7984f.u(message.getData().getBoolean("RESULT", false) ? Constants.REPAIR_RESULT_SUCCESS : "FAIL", "installResult");
                                return;
                            case 121:
                                l.c("EnterpriseOTAService", "MSG_DATA_CLEAR_QUERY_AGAIN");
                                oc.a.a(enterpriseOTAService.f7983e);
                                sc.a.b(enterpriseOTAService.f7983e);
                                EnterpriseOTAService.a(enterpriseOTAService);
                                return;
                            default:
                                dc.a.r(new StringBuilder("Un-Catch msg.what = "), message.what, "EnterpriseOTAService");
                                return;
                        }
                }
            case 5:
                a(message);
                return;
            case 6:
                Bundle data = message.getData();
                int i16 = message.what;
                if (i16 != 10000) {
                    if (i16 != 20000) {
                        return;
                    }
                    h hVar = (h) this.f189b;
                    hVar.getClass();
                    try {
                        OpexUpdateActivity opexUpdateActivity = (OpexUpdateActivity) hVar.f8061e;
                        if (opexUpdateActivity == null) {
                            l.c("OpexUpdateManager", "doUpdateOpexStatus skip, listener is null");
                        } else {
                            int i17 = data.getInt("taskStatus");
                            l.c("OpexUpdateManager", "handle task update msg, taskStatus=" + i17);
                            if (i17 == -140) {
                                ed.a.I(opexUpdateActivity.G, "236", "opex_manual_update");
                                opexUpdateActivity.T.post(new c0(opexUpdateActivity, 3));
                            } else if (i17 == -130) {
                                ed.a.I(opexUpdateActivity.G, "234", "opex_manual_update");
                                opexUpdateActivity.T.post(new c0(opexUpdateActivity, 1));
                            } else if (i17 == -120) {
                                ed.a.I(opexUpdateActivity.G, "236", "opex_manual_update");
                                opexUpdateActivity.T.post(new c0(opexUpdateActivity, 3));
                            } else if (i17 == -110) {
                                ed.a.I(opexUpdateActivity.G, "233", "opex_manual_update");
                                opexUpdateActivity.T.post(new c0(opexUpdateActivity, 0));
                            } else if (i17 == -100) {
                                ed.a.I(opexUpdateActivity.G, "235", "opex_manual_update");
                                opexUpdateActivity.T.post(new c0(opexUpdateActivity, 2));
                            }
                        }
                        return;
                    } catch (Exception e17) {
                        dc.a.o(e17, new StringBuilder("doUpdateTaskStatus exception: "), "OpexUpdateManager");
                        return;
                    }
                }
                h hVar2 = (h) this.f189b;
                hVar2.getClass();
                try {
                    OpexUpdateActivity opexUpdateActivity2 = (OpexUpdateActivity) hVar2.f8061e;
                    if (opexUpdateActivity2 == null) {
                        l.c("OpexUpdateManager", "doUpdateOpexStatus skip, listener is null");
                        return;
                    }
                    int i18 = data.getInt("opexStatus");
                    JSONObject jSONObject = new JSONObject(data.getString("opexExtraData"));
                    int iE3 = ic.f.f9938f.e(CborTagType.MAX_VALUE, "opex_update_state");
                    ic.f.f9938f.r(i18, "opex_update_state");
                    l.c("OpexUpdateManager", "handle opex update msg, last status=" + iE3 + ", current status=" + i18 + ", extraData=" + jSONObject);
                    if (i18 != 11) {
                        if (i18 != 12) {
                            if (i18 == 31) {
                                h.c();
                                opexUpdateActivity2.x0();
                                return;
                            }
                            if (i18 == 32 || i18 == 40) {
                                h.c();
                                return;
                            }
                            switch (i18) {
                                case -1:
                                    if (iE3 != i18) {
                                        h.c();
                                    }
                                    opexUpdateActivity2.x0();
                                    ic.f.f9938f.p("need_shut_down", true);
                                    return;
                                case 0:
                                    ed.a.I(opexUpdateActivity2.G, "225", "opex_manual_update");
                                    opexUpdateActivity2.T.post(new b0(opexUpdateActivity2, OpexUpdateActivity.u0(jSONObject), OpexUpdateActivity.t0(jSONObject), 2));
                                    return;
                                case 1:
                                case 2:
                                    opexUpdateActivity2.w0(jSONObject);
                                    h.c();
                                    ic.f.f9938f.p("need_shut_down", false);
                                    hVar2.d("listen_task", new wc.a((OpexUpdateActivity) hVar2.c, (e) hVar2.f8060b, 2));
                                    return;
                                case 3:
                                    ed.a.I(opexUpdateActivity2.G, "228", "opex_manual_update");
                                    opexUpdateActivity2.T.post(new f0(opexUpdateActivity2, OpexUpdateActivity.s0(jSONObject), OpexUpdateActivity.u0(jSONObject), OpexUpdateActivity.t0(jSONObject), 1));
                                    return;
                                case 4:
                                    int i19 = jSONObject.getInt("opexNum");
                                    long j2 = jSONObject.getLong("opexDownloadSize");
                                    long j3 = jSONObject.getLong("opexTotalSize");
                                    if (i19 > 1 && j2 < j3) {
                                        opexUpdateActivity2.w0(jSONObject);
                                        return;
                                    }
                                    ed.a.I(opexUpdateActivity2.G, "230", "opex_manual_update");
                                    opexUpdateActivity2.T.post(new b0(opexUpdateActivity2, OpexUpdateActivity.u0(jSONObject), OpexUpdateActivity.t0(jSONObject), 0));
                                    ic.f.f9938f.p("need_shut_down", true);
                                    return;
                                default:
                                    switch (i18) {
                                        case 20:
                                        case 22:
                                            break;
                                        case 21:
                                            break;
                                        default:
                                            l.c("OpexUpdateManager", "not care status:" + i18);
                                            return;
                                    }
                                case 5:
                                    i10 = jSONObject.getInt("opexNum");
                                    long j4 = jSONObject.getLong("opexDownloadSize");
                                    long j10 = jSONObject.getLong("opexTotalSize");
                                    if (i10 <= 1 && j4 < j10) {
                                        opexUpdateActivity2.w0(jSONObject);
                                        return;
                                    } else {
                                        ed.a.I(opexUpdateActivity2.G, "229", "opex_manual_update");
                                        opexUpdateActivity2.T.post(new b0(opexUpdateActivity2, OpexUpdateActivity.u0(jSONObject), OpexUpdateActivity.t0(jSONObject), 3));
                                        return;
                                    }
                            }
                        }
                        i10 = jSONObject.getInt("opexNum");
                        long j11 = jSONObject.getLong("opexDownloadSize");
                        long j12 = jSONObject.getLong("opexTotalSize");
                        if (i10 <= 1) {
                        }
                        ed.a.I(opexUpdateActivity2.G, "229", "opex_manual_update");
                        opexUpdateActivity2.T.post(new b0(opexUpdateActivity2, OpexUpdateActivity.u0(jSONObject), OpexUpdateActivity.t0(jSONObject), 3));
                        return;
                    }
                    int i20 = jSONObject.getInt("opexNum");
                    long j13 = jSONObject.getLong("opexDownloadSize");
                    long j14 = jSONObject.getLong("opexTotalSize");
                    if (i20 > 1 && j13 < j14) {
                        opexUpdateActivity2.w0(jSONObject);
                        return;
                    }
                    ed.a.I(opexUpdateActivity2.G, "232", "opex_manual_update");
                    opexUpdateActivity2.T.post(new b0(opexUpdateActivity2, OpexUpdateActivity.u0(jSONObject), OpexUpdateActivity.t0(jSONObject), 1));
                    ic.f.f9938f.p("need_shut_down", true);
                    return;
                } catch (Exception e18) {
                    dc.a.o(e18, new StringBuilder("doUpdateOpexStatus exception: "), "OpexUpdateManager");
                    return;
                }
            case 7:
                b(message);
                return;
            case 8:
                c(message);
                return;
            case 9:
                d(message);
                return;
            case 10:
                if (message.what != 1) {
                    return;
                }
                AgreementActivity agreementActivity = (AgreementActivity) ((jd.a) this.f189b).c;
                agreementActivity.O = true;
                agreementActivity.r0();
                return;
            case 11:
                e(message);
                return;
            case 12:
                f(message);
                return;
            default:
                super.handleMessage(message);
                int i21 = message.what;
                com.oplus.ota.enterprise.download.b bVar3 = (com.oplus.ota.enterprise.download.b) this.f189b;
                if (i21 == 1) {
                    ((Runnable) bVar3.c).run();
                    return;
                } else {
                    if (i21 == 2 && ((View) bVar3.f8018b).isEnabled()) {
                        ((Runnable) bVar3.c).run();
                        sendEmptyMessageDelayed(2, 100L);
                        return;
                    }
                    return;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(Object obj, Looper looper, int i9) {
        super(looper);
        this.f188a = i9;
        this.f189b = obj;
    }
}
