package ya;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.coui.appcompat.progressbar.o;
import com.oplus.drs.core.model.TrackType;
import com.oplus.drs.rom.sdk.comm.DrsSdkCore;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.drs.rom.sdk.comm.router.IpcChannelChooser$Transport;
import com.oplus.drs.rom.sdk.comm.strategy.IpcFailoverManager;
import i6.e;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public volatile int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f13665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final oa.b f13666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f13667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f13668h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TrackType f13669i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a8.d f13670j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HandlerThread f13671k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Handler f13672l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile long f13663a = 1000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f13664b = false;
    public final AtomicBoolean c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AtomicBoolean f13673m = new AtomicBoolean(false);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final AtomicBoolean f13674n = new AtomicBoolean(false);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final AtomicBoolean f13675o = new AtomicBoolean(false);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final AtomicLong f13676p = new AtomicLong(0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final db.d f13677q = new db.d(this, 28);

    public c(Context context, String str, d dVar, oa.b bVar, e eVar, TrackType trackType) {
        if (bVar == null) {
            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_UploadStrategyManager", "ClientDataCacheManager cannot be null", null, new Object[0]);
            throw new IllegalArgumentException("ClientDataCacheManager cannot be null");
        }
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        this.f13665e = context;
        this.f13668h = str;
        this.f13666f = bVar;
        this.f13667g = eVar;
        this.f13669i = trackType == null ? TrackType.OBUS : trackType;
        ra.a.m();
        this.f13670j = new a8.d(context);
        this.d = u4.d.Q(context, "ff_sdk_ipc_900kb", true) ? 921600 : 307200;
        HandlerThread handlerThread = new HandlerThread("UploadThread");
        this.f13671k = handlerThread;
        handlerThread.start();
        this.f13672l = new Handler(this.f13671k.getLooper());
        com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_UploadStrategyManager", "UploadThread started, IPC interval: %s ms (default=%s ms), max size: %s bytes", Long.valueOf(this.f13663a), 1000L, 512000);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00e9  */
    public static void a(c cVar) {
        String str;
        long j2;
        long j3;
        if (cVar.f13675o.get()) {
            return;
        }
        IpcChannelChooser$Transport ipcChannelChooser$Transport = (IpcChannelChooser$Transport) ua.a.c(cVar.f13665e, cVar.f13669i).c.get();
        if (!(ipcChannelChooser$Transport == IpcChannelChooser$Transport.SERVICE_LEGACY || ipcChannelChooser$Transport == IpcChannelChooser$Transport.UNINITIALIZED)) {
            com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_UploadStrategyManager", "executeIpcUpload skipped: transport changed mid-flight, current=%s", (IpcChannelChooser$Transport) ua.a.c(cVar.f13665e, cVar.f13669i).c.get());
            return;
        }
        if (cVar.f13669i == TrackType.DCS) {
            AtomicInteger atomicInteger = IpcFailoverManager.f7721a;
            if (com.oplus.drs.rom.sdk.comm.d.f()) {
                com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_UploadStrategyManager", "DCS force old channel active, skip IPC upload", null, new Object[0]);
                if (cVar.f13672l != null) {
                    try {
                        long jB = w8.b.a(cVar.f13665e, "drs_sdk_storage").b("ipc_force_dcs_old_until_ms", 0L);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        j3 = jB <= jCurrentTimeMillis ? 0L : jB - jCurrentTimeMillis;
                    } catch (Throwable th) {
                        com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_UploadStrategyManager", "getRemainingForceWindowMs error", th, new Object[0]);
                    }
                    if (j3 <= 0 || j3 >= 60000) {
                        return;
                    }
                    long j4 = j3 + 1000;
                    cVar.f13672l.postDelayed(cVar.f13677q, j4);
                    com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_UploadStrategyManager", "Schedule IPC retry in %s ms (near window end)", Long.valueOf(j4));
                    return;
                }
                return;
            }
        }
        if (!cVar.f13674n.compareAndSet(false, true)) {
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_UploadStrategyManager", "IPC upload already in progress, skip", new Object[0]);
            return;
        }
        try {
            TrackType trackType = cVar.f13669i;
            try {
                if (DrsSdkCore.getAppConfig() != null && DrsSdkCore.getAppConfig().f7697n != null) {
                    trackType = DrsSdkCore.getAppConfig().f7697n;
                }
            } catch (Throwable unused) {
            }
            if (trackType == TrackType.DCS && com.oplus.drs.rom.sdk.comm.d.f()) {
                w8.b bVarA = com.oplus.drs.rom.sdk.comm.d.f7700e;
                if (bVarA == null) {
                    bVarA = com.oplus.drs.rom.sdk.comm.d.a(com.oplus.drs.rom.sdk.comm.d.f7698a);
                }
                if (bVarA == null) {
                    j2 = 0;
                } else {
                    long jB2 = bVarA.b("ipc_force_dcs_old_until_ms", 0L);
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (jB2 > jCurrentTimeMillis2) {
                        j2 = jB2 - jCurrentTimeMillis2;
                    } else {
                        j2 = 0;
                    }
                }
                com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_UploadStrategyManager", "DCS forced-old-channel active, skip IPC upload. remainingMs=%s", null, Long.valueOf(j2));
                cVar.f13674n.set(false);
                if (j2 <= 0 || cVar.f13672l == null || cVar.f13675o.get()) {
                    return;
                }
                cVar.f13672l.postDelayed(cVar.f13677q, j2 + 1000);
                return;
            }
            int iE = cVar.f13666f.e();
            int iMin = Math.min(Math.max(200, 2000), 2000);
            List<ClientDataEntity> listI = cVar.f13666f.i(iMin);
            if (listI != null && !listI.isEmpty()) {
                if (iE > listI.size()) {
                    com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_UploadStrategyManager", "Pending windowed read, pending=%s, fetched=%s, window=%s", Integer.valueOf(iE), Integer.valueOf(listI.size()), Integer.valueOf(iMin));
                }
                String str2 = cVar.f13668h;
                if (listI.isEmpty()) {
                    str = str2;
                    break;
                }
                Iterator it = listI.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str = str2;
                        break;
                    }
                    ClientDataEntity clientDataEntity = (ClientDataEntity) it.next();
                    if (clientDataEntity != null) {
                        String appId = clientDataEntity.getAppId();
                        if (!TextUtils.isEmpty(appId)) {
                            str = appId;
                            break;
                        }
                    }
                }
                String str3 = cVar.f13668h;
                if (!listI.isEmpty()) {
                    String str4 = !TextUtils.isEmpty(str) ? str : str3;
                    if (!TextUtils.isEmpty(str4)) {
                        ArrayList arrayList = new ArrayList(listI.size());
                        for (ClientDataEntity clientDataEntity2 : listI) {
                            if (clientDataEntity2 != null) {
                                String appId2 = clientDataEntity2.getAppId();
                                if (TextUtils.isEmpty(appId2)) {
                                    appId2 = str3;
                                }
                                if (TextUtils.equals(str4, appId2)) {
                                    arrayList.add(clientDataEntity2);
                                }
                            }
                        }
                        listI = arrayList;
                    }
                }
                sd.a aVarD = d(cVar.d, listI);
                ArrayList<ClientDataEntity> arrayList2 = (ArrayList) aVarD.f13067a;
                byte[] bArr = (byte[]) aVarD.f13068b;
                HashMap map = (HashMap) aVarD.c;
                if (arrayList2.isEmpty()) {
                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_UploadStrategyManager", "No data fits in IPC body limit, skip", null, new Object[0]);
                    cVar.f13674n.set(false);
                    return;
                }
                int iMax = Math.max(0, iE - arrayList2.size());
                com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_UploadStrategyManager", "Sending %s records, ipcBodyBytes=%s (limit=%s), pendingBefore=%s, remaining(approx)=%s, targetAppId=%s", Integer.valueOf(arrayList2.size()), Integer.valueOf(bArr != null ? bArr.length : 0), Integer.valueOf(cVar.d), Integer.valueOf(iE), Integer.valueOf(iMax), str);
                ArrayList arrayList3 = new ArrayList();
                for (ClientDataEntity clientDataEntity3 : arrayList2) {
                    if (clientDataEntity3 != null) {
                        arrayList3.add(Long.valueOf(clientDataEntity3.getId()));
                    }
                }
                if (arrayList3.isEmpty()) {
                    com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_UploadStrategyManager", "No valid IDs", null, new Object[0]);
                    cVar.f13674n.set(false);
                    return;
                }
                cVar.f13666f.g(arrayList3);
                b bVar = new b(cVar, cVar.f13676p.incrementAndGet(), arrayList3, bArr);
                Handler handler = cVar.f13672l;
                if (handler != null) {
                    handler.postDelayed(bVar, 15000L);
                }
                ScheduledExecutorService scheduledExecutorService = sa.d.f13051g;
                sa.d dVar = sa.c.f13050a;
                com.google.android.material.datepicker.c cVar2 = new com.google.android.material.datepicker.c(cVar, bVar, map, arrayList3, arrayList2, iMax);
                dVar.getClass();
                if (bArr != null && bArr.length != 0) {
                    dVar.d("/track", bArr, new te.a(27)).enqueue(new j8.b(cVar2, 13));
                    return;
                }
                cVar2.c(null);
                return;
            }
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_UploadStrategyManager", "No pending data to upload", new Object[0]);
            cVar.f13674n.set(false);
        } catch (Exception e3) {
            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_UploadStrategyManager", "IPC upload exception", e3, new Object[0]);
            try {
                cVar.f13674n.set(false);
                cVar.f13673m.compareAndSet(true, false);
            } catch (Throwable unused2) {
            }
            if (cVar.f13667g != null) {
                e3.getMessage();
            }
        }
    }

    public static void b(c cVar, ArrayList arrayList, int i9) {
        cVar.getClass();
        int iF = 0;
        if (arrayList.isEmpty()) {
            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_UploadStrategyManager", "handleUploadSuccess: IDs list is null or empty", null, new Object[0]);
            return;
        }
        oa.b bVar = cVar.f13666f;
        bVar.getClass();
        if (arrayList.isEmpty()) {
            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_ClientDataCacheManager", "IDs list is null or empty", null, new Object[0]);
        } else if (!bVar.f12042h.get()) {
            try {
                com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_ClientDataCacheManager", "delete size: %s", Integer.valueOf(arrayList.size()));
                iF = bVar.f12039e.f(arrayList);
            } catch (Exception e3) {
                com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_ClientDataCacheManager", "Failed to delete uploaded data", e3, new Object[0]);
            }
        }
        com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_UploadStrategyManager", "IPC upload successful, deleted %s records", Integer.valueOf(iF));
    }

    public static void c(c cVar, List list, int i9, String str) {
        cVar.f13666f.f(list);
        com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_UploadStrategyManager", "IPC upload failed: %s, count=%s (kept pending, no delete)", null, str, Integer.valueOf(i9));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    public static sd.a d(int i9, List list) {
        String data;
        String strOptString;
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        int i10 = 2;
        while (it.hasNext()) {
            ClientDataEntity clientDataEntity = (ClientDataEntity) it.next();
            if (clientDataEntity != null && (data = clientDataEntity.getData()) != null && !data.isEmpty()) {
                int length = data.getBytes(StandardCharsets.UTF_8).length;
                int i11 = !arrayList.isEmpty() ? 1 : 0;
                if (!arrayList.isEmpty() && i10 + i11 + length > i9) {
                    break;
                }
                if (!arrayList.isEmpty() || i10 + length <= i9) {
                    arrayList.add(clientDataEntity);
                    i10 += i11 + length;
                    if (TextUtils.isEmpty(data)) {
                        strOptString = null;
                    } else {
                        try {
                            strOptString = new JSONObject(data).optString("uuid", null);
                            if (TextUtils.isEmpty(strOptString)) {
                                strOptString = null;
                            }
                        } catch (Exception unused) {
                        }
                    }
                    if (strOptString == null || strOptString.isEmpty()) {
                        com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_UploadStrategyManager", "skip uuid mapping: top-level uuid missing, dbId=%s", null, Long.valueOf(clientDataEntity.getId()));
                    } else {
                        Long l4 = (Long) map.put(strOptString, Long.valueOf(clientDataEntity.getId()));
                        if (l4 != null && l4.longValue() != clientDataEntity.getId()) {
                            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_UploadStrategyManager", "duplicate top-level uuid detected, uuid=%s, oldDbId=%s, newDbId=%s", null, strOptString, l4, Long.valueOf(clientDataEntity.getId()));
                        }
                    }
                } else {
                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_UploadStrategyManager", "single event too large for ipc body, skip. id=%s, bytes=%s, limit=%s", null, Long.valueOf(clientDataEntity.getId()), Integer.valueOf(length), Integer.valueOf(i9));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return new sd.a(arrayList, null, map);
        }
        StringBuilder sb2 = new StringBuilder(i10 + 16);
        sb2.append('[');
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            if (i12 > 0) {
                sb2.append(',');
            }
            sb2.append(((ClientDataEntity) arrayList.get(i12)).getData());
        }
        sb2.append(']');
        return new sd.a(arrayList, sb2.toString().getBytes(StandardCharsets.UTF_8), map);
    }

    public final void e() {
        if (this.f13675o.get()) {
            return;
        }
        if (!this.f13664b) {
            if (!com.oplus.drs.rom.sdk.comm.d.e()) {
                com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_UploadStrategyManager", "refreshIpcScheduleIntervalFromIpc: DRS apk not installed, skip IPC call", new Object[0]);
            } else if (this.c.compareAndSet(false, true)) {
                try {
                    ScheduledExecutorService scheduledExecutorService = sa.d.f13051g;
                    sa.c.f13050a.d("/getIpcFreq", new byte[0], new e(26)).enqueue(new o(new sc.c(this), 11));
                } catch (Throwable th) {
                    com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_UploadStrategyManager", "refreshIpcScheduleIntervalFromIpc: exception", th, new Object[0]);
                    this.c.set(false);
                }
            }
        }
        if (!com.oplus.drs.rom.sdk.comm.d.d(this.f13669i)) {
            if (this.f13672l == null || !this.f13673m.compareAndSet(false, true)) {
                com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_UploadStrategyManager", "IPC upload already scheduled (standalone), skip", new Object[0]);
                return;
            } else {
                this.f13672l.post(this.f13677q);
                com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_UploadStrategyManager", "IPC upload scheduled immediately (standalone mode)", new Object[0]);
                return;
            }
        }
        if (this.f13672l == null || !this.f13673m.compareAndSet(false, true)) {
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_UploadStrategyManager", "IPC upload already scheduled, skip", new Object[0]);
            return;
        }
        long j2 = this.f13663a > 0 ? this.f13663a : 1000L;
        this.f13672l.postDelayed(this.f13677q, j2);
        com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_UploadStrategyManager", "IPC upload scheduled in %s ms (remote DRS mode)", Long.valueOf(j2));
    }

    public final void f() {
        String strC;
        Context context = this.f13665e;
        TrackType trackType = this.f13669i;
        IpcChannelChooser$Transport ipcChannelChooser$Transport = (IpcChannelChooser$Transport) ua.a.c(context, trackType).c.get();
        if (!(ipcChannelChooser$Transport == IpcChannelChooser$Transport.SERVICE_LEGACY || ipcChannelChooser$Transport == IpcChannelChooser$Transport.UNINITIALIZED)) {
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_UploadStrategyManager", "triggerUpload skipped: not SERVICE_LEGACY (current=%s)", (IpcChannelChooser$Transport) ua.a.c(context, trackType).c.get());
            return;
        }
        a8.d dVar = this.f13670j;
        String str = this.f13668h;
        if (dVar.s(str)) {
            if (TextUtils.isEmpty(str)) {
                strC = null;
            } else {
                strC = (String) ((ConcurrentHashMap) dVar.f167b).get(str);
                if (strC == null) {
                    try {
                        strC = w8.b.a((Context) dVar.c, "drs_sdk_storage").c("fc_date_" + str, null);
                    } catch (Throwable th) {
                        com.oplus.drs.rom.sdk.comm.log.c.c("FlowControlManager", androidx.view.e.D("getFlowControlDate failed for appId=", str), th, new Object[0]);
                        strC = null;
                    }
                }
            }
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_UploadStrategyManager", "appId=%s is under flow control (triggered date: %s), skip upload until next day", null, str, strC);
            return;
        }
        boolean z10 = trackType == TrackType.OBUS && com.oplus.drs.rom.sdk.comm.d.d(trackType) && !IpcFailoverManager.isForceStandaloneActive(context, trackType);
        if (z10 && !DrsSdkCore.isEnableNetRequest()) {
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_UploadStrategyManager", "OBUS Remote IPC mode: CTA not allow, skip upload", null, new Object[0]);
            return;
        }
        if (this.f13675o.get()) {
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_UploadStrategyManager", "UploadStrategyManager already released, ignore trigger", null, new Object[0]);
            return;
        }
        int iE = this.f13666f.e();
        if (iE == 0) {
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_UploadStrategyManager", "No pending data, skip trigger", new Object[0]);
        } else {
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_UploadStrategyManager", "Upload triggered, pending count: %s, trackType: %s, shouldCheckCta: %s", Integer.valueOf(iE), trackType, Boolean.valueOf(z10));
            e();
        }
    }
}
