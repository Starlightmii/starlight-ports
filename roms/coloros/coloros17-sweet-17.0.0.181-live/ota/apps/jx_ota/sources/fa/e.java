package fa;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Pair;
import com.oplus.drs.base.ChannelMode;
import com.oplus.drs.core.db.service.q;
import com.oplus.drs.core.reconciliation.ClearReason;
import com.oplus.drs.core.reconciliation.FilterReason;
import com.oplus.drs.core.reconciliation.FlowControlReason;
import com.oplus.drs.core.reconciliation.UploadFailReason;
import com.oplus.drs.core.reconciliation.ValidationReason;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.ota.shelf.s;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.CRC32;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile e f8895k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f8897b;
    public final HandlerThread d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f8898e;
    public final b c = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f8899f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f8900g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f8901h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile long f8902i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final db.d f8903j = new db.d(this, 4);

    public e(Context context) {
        this.f8896a = context.getApplicationContext();
        this.f8897b = new s(context, 7);
        HandlerThread handlerThread = new HandlerThread("ReconciliationUploadThread");
        this.d = handlerThread;
        handlerThread.start();
        this.f8898e = new Handler(this.d.getLooper());
        v8.d.j("DataReconciliationManager", "ReconciliationUploadThread started, upload interval: 1440 minutes, debug=false, channelMode=" + q8.a.c);
        l().b("data_reconciliation_last_upload_time", 0L);
        r();
    }

    public static ArrayList a(e eVar, List list) {
        String str;
        eVar.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ga.e eVar2 = (ga.e) it.next();
            if (eVar2 != null) {
                try {
                    str = eVar2.f9191q;
                } catch (Exception e3) {
                    v8.d.d(5, "DataReconciliationManager", "Failed to convert entity to CommonRecord", e3);
                }
            } else {
                str = null;
            }
            if (str == null || str.isEmpty() || "0".equals(str)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Skip reconciliation entity due to invalid sequenceId, id=");
                sb2.append(eVar2 != null ? eVar2.f9177a : -1L);
                sb2.append(", appId=");
                sb2.append(eVar2 != null ? eVar2.f9178b : -1);
                sb2.append(", eventTime=");
                sb2.append(eVar2 != null ? eVar2.c : -1L);
                sb2.append(", sequenceId=");
                sb2.append(str);
                v8.d.i("DataReconciliationManager", sb2.toString());
            } else {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("_id", String.valueOf(eVar2.f9177a));
                jSONObject2.put(ClientDataEntity.COL_APP_ID, String.valueOf(eVar2.f9178b));
                jSONObject2.put(ClientDataEntity.COL_EVENT_TIME, String.valueOf(eVar2.c));
                jSONObject2.put("source_process", String.valueOf(eVar2.d));
                jSONObject2.put("upload_type", 0);
                jSONObject2.put("received_count", String.valueOf(eVar2.f9179e));
                jSONObject2.put("validation_failed_reasons", eVar2.f9180f);
                jSONObject2.put("filtered_reasons", eVar2.f9181g);
                jSONObject2.put("cached_count", String.valueOf(eVar2.f9182h));
                jSONObject2.put("cached_pending_count", String.valueOf(eVar2.f9183i));
                jSONObject2.put("flow_control_reasons", eVar2.f9184j);
                jSONObject2.put("upload_attempt_count", String.valueOf(eVar2.f9185k));
                jSONObject2.put("upload_request_count", String.valueOf(eVar2.f9186l));
                jSONObject2.put("upload_failed_reasons", eVar2.f9187m);
                jSONObject2.put("upload_retry_distribution", eVar2.f9188n);
                jSONObject2.put("uploaded_count", String.valueOf(eVar2.f9189o));
                jSONObject2.put("clear_reasons", eVar2.f9190p);
                jSONObject2.put("sequence_id", eVar2.f9191q);
                jSONObject2.put("record_date", String.valueOf(eVar2.f9192r));
                jSONObject2.put(ClientDataEntity.COL_CREATE_TIME, String.valueOf(eVar2.f9193s));
                jSONObject2.put(ClientDataEntity.COL_UPDATE_TIME, String.valueOf(eVar2.f9194t));
                jSONObject2.put("app_event_version", String.valueOf(eVar2.f9195u));
                Pair pairB = com.oplus.drs.core.ntp.b.f7498a.b();
                long jCurrentTimeMillis = System.currentTimeMillis();
                Object obj = pairB.first;
                if (obj != null) {
                    jCurrentTimeMillis = ((Long) obj).longValue();
                }
                int i9 = pairB.first != null ? 1 : 2;
                jSONObject.put(ClientDataEntity.COL_EVENT_TIME, jCurrentTimeMillis);
                jSONObject.put("event_time_type", i9);
                jSONObject.put("sequence_id", str);
                jSONObject.put("event_info", jSONObject2);
                h9.c cVarH = hg.k.h("reconciliation_data", jSONObject.toString(), str, jCurrentTimeMillis);
                cVarH.f9577b = 865432L;
                cVarH.f9591r = 0;
                cVarH.f9589p = 0;
                cVarH.f9587n = 1;
                arrayList.add(cVarH);
                v8.d.e("DataReconciliationManager", "Converted entity: sequenceId=" + eVar2.f9191q + ", eventTime=" + eVar2.c + ", appId=" + eVar2.f9178b);
            }
        }
        return arrayList;
    }

    public static void b(e eVar) {
        eVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            r8.e.g(new db.d(countDownLatch, 3));
            try {
                countDownLatch.await(30L, TimeUnit.SECONDS);
            } catch (InterruptedException unused) {
                v8.d.k("DataReconciliationManager", "drainHandlerThread interrupted");
                Thread.currentThread().interrupt();
            }
            v8.d.j("DataReconciliationManager", "drainPendingReconciliationWrites completed in " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        } catch (Exception e3) {
            StringBuilder sbK = dc.a.k("drainPendingReconciliationWrites timeout/error after ", System.currentTimeMillis() - jCurrentTimeMillis, "ms: ");
            sbK.append(e3.getMessage());
            v8.d.k("DataReconciliationManager", sbK.toString());
        }
    }

    public static void c(e eVar) {
        if (!eVar.f8900g.compareAndSet(false, true)) {
            v8.d.e("DataReconciliationManager", "Reconciliation upload already in progress, skip");
            return;
        }
        try {
            v8.d.j("DataReconciliationManager", "[Scheduled] Executing scheduled reconciliation data upload...");
            boolean zH = eVar.h();
            long jCurrentTimeMillis = System.currentTimeMillis();
            eVar.l().e("data_reconciliation_last_upload_time", jCurrentTimeMillis);
            eVar.l().e("data_reconciliation_last_upload_window_start", q(jCurrentTimeMillis));
            eVar.l().e("data_reconciliation_last_upload_day_start", q(jCurrentTimeMillis));
            v8.d.j("DataReconciliationManager", "Reconciliation data upload completed(ok=" + zH + "), next run will be scheduled.");
            eVar.f8900g.set(false);
            synchronized (eVar.f8901h) {
                eVar.f8899f.set(false);
                eVar.f8902i = 0L;
            }
        } finally {
            eVar.f8900g.set(false);
            synchronized (eVar.f8901h) {
                eVar.f8899f.set(false);
                eVar.f8902i = 0L;
                eVar.r();
            }
        }
    }

    public static void d(e eVar, String str, ga.g gVar) {
        eVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = gVar.f9203h;
        if (j2 > 0) {
            jCurrentTimeMillis = j2;
        }
        long jE = a.a.e(jCurrentTimeMillis);
        int i9 = a.f8889a[gVar.f9198a.ordinal()];
        s sVar = eVar.f8897b;
        switch (i9) {
            case 1:
                long j3 = gVar.f9199b;
                sVar.getClass();
                s.w(new ga.d(sVar, str, jE, j3, 1));
                break;
            case 2:
                long j4 = gVar.f9199b;
                ValidationReason validationReason = gVar.c;
                sVar.getClass();
                s.w(new ga.b(sVar, str, jE, validationReason, j4, 2));
                break;
            case 3:
                long j10 = gVar.f9199b;
                FilterReason filterReason = gVar.d;
                sVar.getClass();
                s.w(new ga.b(sVar, str, jE, filterReason, j10, 3));
                break;
            case 4:
                long j11 = gVar.f9199b;
                sVar.getClass();
                s.w(new ga.d(sVar, str, jE, j11, 2));
                break;
            case 5:
                long j12 = gVar.f9199b;
                FlowControlReason flowControlReason = gVar.f9200e;
                sVar.getClass();
                s.w(new ga.b(sVar, str, jE, flowControlReason, j12, 4));
                break;
            case 6:
                long j13 = gVar.f9199b;
                sVar.getClass();
                s.w(new ga.d(sVar, str, jE, j13, 3));
                break;
            case 7:
                long j14 = gVar.f9199b;
                UploadFailReason uploadFailReason = gVar.f9201f;
                sVar.getClass();
                s.w(new ga.b(sVar, str, jE, uploadFailReason, j14, 0));
                break;
            case 8:
                long j15 = gVar.f9199b;
                sVar.getClass();
                s.w(new ga.d(sVar, str, jE, j15, 0));
                break;
            case 9:
                long j16 = gVar.f9199b;
                ClearReason clearReason = gVar.f9202g;
                sVar.getClass();
                s.w(new ga.b(sVar, str, jE, clearReason, j16, 1));
                break;
        }
        v8.d.e("DataReconciliationManager", "record: stage=" + gVar.f9198a.getDescription() + ", count=" + gVar.f9199b);
        eVar.r();
    }

    public static long f(String str) {
        try {
            CRC32 crc32 = new CRC32();
            byte[] bytes = str.getBytes("UTF-8");
            crc32.update(bytes, 0, bytes.length);
            return crc32.getValue();
        } catch (Throwable unused) {
            if (str != null) {
                return str.hashCode();
            }
            return 0L;
        }
    }

    public static e i(Context context) {
        if (f8895k == null) {
            synchronized (e.class) {
                try {
                    if (f8895k == null) {
                        f8895k = new e(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f8895k;
    }

    public static String m(long j2, long j3) {
        return j3 == 0 ? "0.00" : String.format("%.2f", Double.valueOf((j2 * 100.0d) / j3));
    }

    public static long q(long j2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j2);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public final void e(String str, ga.g gVar) {
        this.c.execute(new ab.f(this, 6, str, gVar));
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        r5 = "pkg:" + k().getPackageName();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r5v11, types: [long] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long g(long r6) {
        /*
            r5 = this;
            long r6 = q(r6)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "ouid:"
            java.lang.String r2 = "duid:"
            android.content.Context r3 = r5.k()     // Catch: java.lang.Throwable -> L43
            java.lang.String r3 = v8.j.e(r3)     // Catch: java.lang.Throwable -> L43
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L43
            if (r4 != 0) goto L28
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L43
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L43
            r1.append(r3)     // Catch: java.lang.Throwable -> L43
            java.lang.String r5 = r1.toString()     // Catch: java.lang.Throwable -> L43
            goto L59
        L28:
            android.content.Context r2 = r5.k()     // Catch: java.lang.Throwable -> L43
            java.lang.String r2 = v8.j.f(r2)     // Catch: java.lang.Throwable -> L43
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L43
            if (r3 != 0) goto L43
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L43
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L43
            r3.append(r2)     // Catch: java.lang.Throwable -> L43
            java.lang.String r5 = r3.toString()     // Catch: java.lang.Throwable -> L43
            goto L59
        L43:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "pkg:"
            r1.<init>(r2)
            android.content.Context r5 = r5.k()
            java.lang.String r5 = r5.getPackageName()
            r1.append(r5)
            java.lang.String r5 = r1.toString()
        L59:
            r0.append(r5)
            java.lang.String r5 = "_"
            r0.append(r5)
            r0.append(r6)
            java.lang.String r5 = "_120000"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            long r5 = f(r5)
            long r5 = java.lang.Math.abs(r5)
            r0 = 120000(0x1d4c0, double:5.9288E-319)
            long r5 = r5 % r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: fa.e.g(long):long");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [boolean] */
    public final boolean h() {
        ?? randomAccessFile;
        FileChannel channel;
        ra.a aVar = new ra.a(this);
        FileLock fileLockTryLock = null;
        try {
            randomAccessFile = new RandomAccessFile(new File(k().getFilesDir(), "drs_reconciliation.lock"), "rw");
            try {
                channel = randomAccessFile.getChannel();
                try {
                    fileLockTryLock = channel.tryLock();
                    if (fileLockTryLock == null) {
                        v8.d.k("DataReconciliationManager", "withReconciliationLock: another task holds the lock, skip");
                        if (fileLockTryLock != null) {
                            try {
                                fileLockTryLock.release();
                            } catch (Throwable unused) {
                            }
                        }
                        try {
                            channel.close();
                        } catch (Throwable unused2) {
                        }
                        try {
                            randomAccessFile.close();
                        } catch (Throwable unused3) {
                        }
                        randomAccessFile = 1;
                    } else {
                        boolean zS = aVar.s();
                        try {
                            fileLockTryLock.release();
                        } catch (Throwable unused4) {
                        }
                        try {
                            channel.close();
                        } catch (Throwable unused5) {
                        }
                        try {
                            randomAccessFile.close();
                        } catch (Throwable unused6) {
                        }
                        randomAccessFile = zS;
                    }
                    return randomAccessFile;
                } catch (Throwable th) {
                    th = th;
                    try {
                        v8.d.d(5, "DataReconciliationManager", "withReconciliationLock error", th);
                        return false;
                    } finally {
                        if (fileLockTryLock != null) {
                            try {
                                fileLockTryLock.release();
                            } catch (Throwable unused7) {
                            }
                        }
                        if (channel != null) {
                            try {
                                channel.close();
                            } catch (Throwable unused8) {
                            }
                        }
                        if (randomAccessFile != 0) {
                            try {
                                randomAccessFile.close();
                            } catch (Throwable unused9) {
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                channel = null;
            }
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = 0;
            channel = null;
        }
    }

    public final String j(String str) {
        s sVar = this.f8897b;
        sVar.getClass();
        List<ga.e> list = (List) s.w(new q(sVar, 1));
        ArrayList arrayList = new ArrayList();
        for (ga.e eVar : list) {
            if (str != null && str.equals(eVar.f9178b)) {
                arrayList.add(eVar);
            }
        }
        if (arrayList.isEmpty()) {
            return "No reconciliation data available";
        }
        Iterator it = arrayList.iterator();
        long j2 = 0;
        long jZ = 0;
        long j3 = 0;
        long jZ2 = 0;
        long jZ3 = 0;
        long j4 = 0;
        long jZ4 = 0;
        long j10 = 0;
        long jZ5 = 0;
        while (it.hasNext()) {
            Iterator it2 = it;
            ga.e eVar2 = (ga.e) it.next();
            j2 += eVar2.f9179e;
            jZ2 += a.a.z(eVar2.f9180f);
            jZ3 += a.a.z(eVar2.f9181g);
            j4 += eVar2.f9182h;
            jZ4 += a.a.z(eVar2.f9184j);
            j10 += eVar2.f9185k;
            jZ += a.a.z(eVar2.f9187m);
            long j11 = j3 + eVar2.f9189o;
            jZ5 = a.a.z(eVar2.f9190p) + jZ5;
            it = it2;
            j3 = j11;
        }
        long j12 = j3;
        long j13 = j2 - j12;
        return String.format("========== Reconciliation Statistics Report V3 ==========\nNumber of Data Windows: %d\n\nTotal Received: %d\nTotal Validation Failed: %d (%s%%)\nTotal Filtered: %d (%s%%)\nTotal Cached: %d (%s%%)\nTotal Rate Limited: %d (%s%%)\nTotal Upload Attempt: %d\nTotal Upload Failed: %d (%s%%)\nTotal Uploaded: %d (%s%%)\nTotal Expired: %d (%s%%)\nTotal Lost: %d (%s%%)\nCompleteness Rate: %s%%\n==================================================", Integer.valueOf(arrayList.size()), Long.valueOf(j2), Long.valueOf(jZ2), m(jZ2, j2), Long.valueOf(jZ3), m(jZ3, j2), Long.valueOf(j4), m(j4, j2), Long.valueOf(jZ4), m(jZ4, j2), Long.valueOf(j10), Long.valueOf(jZ), m(jZ, j2), Long.valueOf(j12), m(j12, j2), Long.valueOf(jZ5), m(jZ5, j2), Long.valueOf(j13), m(j13, j2), m(j12, j2));
    }

    public final Context k() {
        Context context = this.f8896a;
        try {
            Context context2 = q8.a.f12648b;
            return context2 != null ? context2 : context;
        } catch (Throwable unused) {
            return context;
        }
    }

    public final w8.b l() {
        return w8.b.a(k(), "drs_app_storage");
    }

    public final void n(String str, long j2, g gVar) {
        if (gVar == null) {
            return;
        }
        try {
            synchronized (aa.a.f180a) {
                this.f8897b.s(str, j2, gVar);
            }
        } catch (Exception e3) {
            v8.d.d(5, "DataReconciliationManager", "recordAllMetricsBatch error: appId=" + str, e3);
        }
        r();
    }

    public final void o(int i9, String str, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Long l4 = (Long) it.next();
            if (l4 != null) {
                long jE = a.a.e(l4.longValue());
                Integer num = (Integer) map.get(Long.valueOf(jE));
                map.put(Long.valueOf(jE), Integer.valueOf((num == null ? 0 : num.intValue()) + 1));
            }
        }
        this.c.execute(new com.oplus.ota.query.c(this, str, map, i9));
    }

    public final void p(long j2) {
        if (this.f8898e == null) {
            return;
        }
        if (j2 < 0) {
            j2 = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() + j2;
        synchronized (this.f8901h) {
            try {
                if (this.f8902i <= 0 || this.f8902i > jCurrentTimeMillis) {
                    this.f8898e.removeCallbacks(this.f8903j);
                    this.f8898e.postDelayed(this.f8903j, j2);
                    this.f8902i = jCurrentTimeMillis;
                    this.f8899f.set(true);
                    v8.d.e("DataReconciliationManager", "Reconciliation upload scheduled in " + (j2 / 1000) + " seconds, targetAt=" + jCurrentTimeMillis);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r() {
        String strE;
        String strF;
        long jF;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jG = 0;
        long jB = l().b("data_reconciliation_last_upload_time", 0L);
        long jQ = q(jCurrentTimeMillis);
        String str = "";
        try {
            strE = v8.j.e(k());
            try {
                strF = v8.j.f(k());
            } catch (Throwable unused) {
                strF = "";
            }
        } catch (Throwable unused2) {
            strE = "";
        }
        if (!TextUtils.isEmpty(strE)) {
            str = strE;
        } else if (!TextUtils.isEmpty(strF)) {
            str = strF;
        }
        if (TextUtils.isEmpty(strE)) {
            TextUtils.isEmpty(strF);
        }
        if (TextUtils.isEmpty(str)) {
            long jB2 = l().b("data_reconciliation_fallback_device_offset_ms", -1L);
            if (jB2 < 0 || jB2 >= 86400000) {
                jB2 = ((long) Math.abs(UUID.randomUUID().toString().hashCode())) % 86400000;
                l().e("data_reconciliation_fallback_device_offset_ms", jB2);
            }
            jF = jB2;
        } else {
            jF = ((f(str) % 86400000) + 86400000) % 86400000;
        }
        long j2 = jQ + jF;
        long j3 = jQ + 86400000 + jF;
        long jB3 = l().b("data_reconciliation_last_upload_window_start", 0L);
        if (jB3 <= 0) {
            long jB4 = l().b("data_reconciliation_last_upload_day_start", 0L);
            if (jB4 > 0) {
                jB3 = jB4;
            } else if (jB > 0) {
                jB3 = q(jB);
            }
        }
        if (jB3 == jQ) {
            long j4 = j3 - jCurrentTimeMillis;
            jG = j4 < 0 ? 86400000L : j4;
        } else if (jCurrentTimeMillis < j2) {
            jG = j2 - jCurrentTimeMillis;
            if (q8.a.c == ChannelMode.STANDALONE && jG > 120000) {
                jG = g(jCurrentTimeMillis);
            }
        } else if (q8.a.c == ChannelMode.STANDALONE) {
            jG = g(jCurrentTimeMillis);
        }
        p(jG);
    }
}
