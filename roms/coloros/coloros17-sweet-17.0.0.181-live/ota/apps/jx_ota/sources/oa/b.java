package oa;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Pair;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.model.TrackType;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.drs.rom.sdk.comm.exception.CleanExceptionType;
import com.oplus.drs.rom.sdk.comm.log.c;
import com.oplus.thirdkit.sdk.util.Constants;
import i6.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;
import w1.f;
import ya.d;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12038b;
    public final d c;
    public final e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final qa.b f12039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f12040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ra.a f12041g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f12042h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicLong f12043i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicLong f12044j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public HandlerThread f12045k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Handler f12046l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a f12047m;

    public b(Context context, String str, d dVar, e eVar) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f12042h = new AtomicBoolean(false);
        this.f12043i = new AtomicLong(0L);
        this.f12044j = new AtomicLong(0L);
        this.f12047m = new a(this, 0);
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        this.f12037a = context;
        this.f12038b = str;
        this.c = dVar;
        this.d = eVar;
        AtomicReference atomicReference = qa.a.c;
        qa.b bVar = (qa.b) atomicReference.get();
        if (bVar == null) {
            synchronized (qa.a.class) {
                try {
                    bVar = (qa.b) atomicReference.get();
                    if (bVar == null) {
                        SQLiteDatabase sQLiteDatabaseA = qa.a.a(context);
                        if (sQLiteDatabaseA == null || !sQLiteDatabaseA.isOpen()) {
                            c.c("DRS_SDK_COMMON_ClientDataBase", "Failed to create ClientDataDao, database is null or closed", null, new Object[0]);
                        } else {
                            bVar = new qa.b(sQLiteDatabaseA);
                            atomicReference.set(bVar);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f12039e = bVar;
        this.f12040f = new f();
        ra.a aVarM = ra.a.m();
        this.f12041g = aVarM;
        aVarM.f12797a = str;
        if (atomicBoolean.compareAndSet(false, true)) {
            com.oplus.drs.rom.sdk.comm.util.f.a(new a(this, 1));
        }
    }

    public static void a(b bVar) {
        String str;
        String str2 = bVar.f12038b;
        qa.b bVar2 = bVar.f12039e;
        if (bVar2 == null) {
            c.c("DRS_SDK_COMMON_ClientDataCacheManager", "DAO is null, cannot clean orphaned data", null, new Object[0]);
            return;
        }
        try {
            int iQ = bVar2.q(Long.MAX_VALUE, TimeUnit.MINUTES.toMillis(5L));
            if (iQ > 0) {
                c.g("DRS_SDK_COMMON_ClientDataCacheManager", "Found and recovered orphaned claims: %s records", null, Integer.valueOf(iQ));
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(7L);
            ReentrantLock reentrantLock = bVar2.f12659b;
            reentrantLock.lock();
            try {
                List<ClientDataEntity> listP = bVar2.p("create_time < " + jCurrentTimeMillis, null, null);
                reentrantLock.unlock();
                if (listP != null && !listP.isEmpty()) {
                    c.g("DRS_SDK_COMMON_ClientDataCacheManager", "Found expired data: %s records", null, Integer.valueOf(listP.size()));
                    HashMap map = new HashMap();
                    long jCurrentTimeMillis2 = Long.MAX_VALUE;
                    for (ClientDataEntity clientDataEntity : listP) {
                        int status = clientDataEntity.getStatus();
                        if (status == 0) {
                            str = "PENDING";
                        } else if (status != 1) {
                            str = status != 2 ? "UNKNOWN" : Constants.REPAIR_RESULT_FAILED;
                        } else {
                            str = "UPLOADING";
                        }
                        Integer num = (Integer) map.get(str);
                        map.put(str, Integer.valueOf((num == null ? 0 : num.intValue()) + 1));
                        if (clientDataEntity.getEventTime() > 0 && clientDataEntity.getEventTime() < jCurrentTimeMillis2) {
                            jCurrentTimeMillis2 = clientDataEntity.getEventTime();
                        }
                    }
                    if (jCurrentTimeMillis2 == Long.MAX_VALUE) {
                        jCurrentTimeMillis2 = System.currentTimeMillis();
                    }
                    ra.a aVar = bVar.f12041g;
                    String str3 = bVar.f12038b;
                    int size = listP.size();
                    aVar.getClass();
                    aVar.t(str3, "drs_sdk", CleanExceptionType.EXPIRED_CLEAN.getCode(), jCurrentTimeMillis2, "client_expired_clean|days=7,count=" + size);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = listP.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Long.valueOf(((ClientDataEntity) it.next()).getId()));
                    }
                    c.e("DRS_SDK_COMMON_ClientDataCacheManager", "Deleted expired data: %s records", Integer.valueOf(bVar2.f(arrayList)));
                }
                if (com.oplus.drs.rom.sdk.comm.d.d(TrackType.OBUS) && bVar2.i() == 0) {
                    e9.a.N(bVar.f12037a, str2);
                    c.e("DRS_SDK_COMMON_ClientDataCacheManager", "Standalone drain completed, totalCount=0, appId=%s", str2);
                }
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } catch (Exception e3) {
            c.c("DRS_SDK_COMMON_ClientDataCacheManager", "Failed to clean orphaned data", e3, new Object[0]);
        }
    }

    public static void b(b bVar) {
        bVar.getClass();
        HandlerThread handlerThread = new HandlerThread("DataCleanupThread");
        bVar.f12045k = handlerThread;
        handlerThread.start();
        bVar.f12046l = new Handler(bVar.f12045k.getLooper());
        c.e("DRS_SDK_COMMON_ClientDataCacheManager", "HandlerThread cleanup scheduler started, interval: %s ms", 3600000L);
        bVar.f12046l.post(bVar.f12047m);
    }

    public final int c(long j2) {
        if (this.f12042h.get()) {
            return 0;
        }
        try {
            return this.f12039e.d(j2);
        } catch (Exception e3) {
            c.c("DRS_SDK_COMMON_ClientDataCacheManager", "claimPendingBatch failed", e3, new Object[0]);
            return 0;
        }
    }

    public final int d(ArrayList arrayList, long j2) {
        if (this.f12042h.get()) {
            return 0;
        }
        try {
            return this.f12039e.g(arrayList, j2);
        } catch (Exception e3) {
            c.c("DRS_SDK_COMMON_ClientDataCacheManager", "deleteByIdsAndEpoch failed", e3, new Object[0]);
            return 0;
        }
    }

    public final int e() {
        if (this.f12042h.get()) {
            return 0;
        }
        try {
            qa.b bVar = this.f12039e;
            ReentrantLock reentrantLock = bVar.f12659b;
            reentrantLock.lock();
            try {
                return bVar.o("status=?", new String[]{String.valueOf(0)});
            } finally {
                reentrantLock.unlock();
            }
        } catch (Exception e3) {
            c.c("DRS_SDK_COMMON_ClientDataCacheManager", "Failed to get pending data count", e3, new Object[0]);
            return 0;
        }
    }

    public final void f(List list) {
        if (list.isEmpty()) {
            c.c("DRS_SDK_COMMON_ClientDataCacheManager", "IDs list is null or empty", null, new Object[0]);
        } else {
            if (this.f12042h.get()) {
                return;
            }
            try {
                c.b("DRS_SDK_COMMON_ClientDataCacheManager", "Marked as pending: count=%s", Integer.valueOf(this.f12039e.l(list)));
            } catch (Exception e3) {
                c.c("DRS_SDK_COMMON_ClientDataCacheManager", "Failed to mark as pending", e3, new Object[0]);
            }
        }
    }

    public final void g(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            c.c("DRS_SDK_COMMON_ClientDataCacheManager", "IDs list is null or empty", null, new Object[0]);
        } else {
            if (this.f12042h.get()) {
                return;
            }
            try {
                c.b("DRS_SDK_COMMON_ClientDataCacheManager", "Marked as uploading: count=%s", Integer.valueOf(this.f12039e.m(arrayList)));
            } catch (Exception e3) {
                c.c("DRS_SDK_COMMON_ClientDataCacheManager", "Failed to mark as uploading", e3, new Object[0]);
            }
        }
    }

    public final List h(long j2) {
        if (this.f12042h.get()) {
            return Collections.emptyList();
        }
        try {
            qa.b bVar = this.f12039e;
            ReentrantLock reentrantLock = bVar.f12659b;
            reentrantLock.lock();
            try {
                return bVar.p("status=? AND owner_epoch=?", new String[]{String.valueOf(1), String.valueOf(j2)}, null);
            } finally {
                reentrantLock.unlock();
            }
        } catch (Exception e3) {
            c.c("DRS_SDK_COMMON_ClientDataCacheManager", "queryClaimedRows failed", e3, new Object[0]);
            return Collections.emptyList();
        }
    }

    public final List i(int i9) {
        if (this.f12042h.get()) {
            return Collections.emptyList();
        }
        try {
            qa.b bVar = this.f12039e;
            ReentrantLock reentrantLock = bVar.f12659b;
            reentrantLock.lock();
            try {
                return bVar.p("status=?", new String[]{String.valueOf(0)}, String.valueOf(i9));
            } finally {
                reentrantLock.unlock();
            }
        } catch (Exception e3) {
            c.c("DRS_SDK_COMMON_ClientDataCacheManager", "Failed to read pending data", e3, new Object[0]);
            return Collections.emptyList();
        }
    }

    public final int j(long j2) {
        if (this.f12042h.get()) {
            return 0;
        }
        try {
            return this.f12039e.q(j2, 300000L);
        } catch (Exception e3) {
            c.c("DRS_SDK_COMMON_ClientDataCacheManager", "recycleOrphanClaims failed", e3, new Object[0]);
            return 0;
        }
    }

    public final void k(ArrayList arrayList, long j2) {
        if (this.f12042h.get()) {
            return;
        }
        try {
            this.f12039e.r(arrayList, j2);
        } catch (Exception e3) {
            c.c("DRS_SDK_COMMON_ClientDataCacheManager", "releaseClaim failed", e3, new Object[0]);
        }
    }

    public final long l(OTrackEvent oTrackEvent) {
        long jLongValue;
        ra.a aVar = this.f12041g;
        if (this.f12042h.get()) {
            c.c("DRS_SDK_COMMON_ClientDataCacheManager", "DataCacheManager has been released; cannot write data", null, new Object[0]);
            return -1L;
        }
        try {
            try {
                String str = oTrackEvent.ouid;
                Context context = this.f12037a;
                if (str == null || str.isEmpty()) {
                    oTrackEvent.ouid = com.oplus.drs.rom.sdk.comm.util.c.h(context);
                }
                String str2 = oTrackEvent.duid;
                if (str2 == null || str2.isEmpty()) {
                    oTrackEvent.duid = com.oplus.drs.rom.sdk.comm.util.c.e(context);
                }
                String str3 = oTrackEvent.pkgName;
                if (str3 == null || str3.isEmpty()) {
                    oTrackEvent.pkgName = context.getPackageName();
                }
                oTrackEvent.pkgVersionName = hg.c.w(context);
                PackageInfo packageInfoV = hg.c.v(context);
                oTrackEvent.pkgVersionCode = packageInfoV != null ? packageInfoV.versionCode : 0;
                String str4 = oTrackEvent.uuid;
                if (str4 == null || str4.isEmpty()) {
                    oTrackEvent.uuid = UUID.randomUUID().toString();
                }
            } catch (Exception e3) {
                c.c("DRS_SDK_COMMON_ClientDataCacheManager", "Failed to fill OTrackEvent fields", e3, new Object[0]);
            }
            long eventTime = oTrackEvent.getEventTime();
            if (eventTime <= 0) {
                eventTime = System.currentTimeMillis();
            }
            Pair pairB = com.oplus.drs.base.ntp.b.f7378a.b();
            int i9 = 1;
            if (((Integer) pairB.second).intValue() == 1) {
                jLongValue = ((Long) pairB.first).longValue();
            } else {
                long j2 = this.f12044j.get();
                jLongValue = j2 != 0 ? eventTime + j2 : eventTime;
                if (j2 == 0) {
                    i9 = 2;
                }
            }
            int i10 = i9;
            long j3 = jLongValue;
            oTrackEvent.event_time = j3;
            oTrackEvent.event_time_type = i10;
            if (TextUtils.isEmpty(oTrackEvent.app_id) || TextUtils.isEmpty(oTrackEvent.event_group) || TextUtils.isEmpty(oTrackEvent.event_id)) {
                c.c("DRS_SDK_COMMON_ClientDataCacheManager", "Missing required field.", null, new Object[0]);
                this.f12041g.t(this.f12038b, oTrackEvent.event_group, oTrackEvent.event_id, oTrackEvent.event_time, "client_missing_required_field");
                return -1L;
            }
            try {
                String string = new JSONObject(oTrackEvent.toJson()).toString();
                if (string.isEmpty()) {
                    c.c("DRS_SDK_COMMON_ClientDataCacheManager", "OTrackEvent JSON string is empty", null, new Object[0]);
                    return -1L;
                }
                androidx.appcompat.widget.a aVarC = this.f12040f.c(string);
                if (!aVarC.c) {
                    c.g("DRS_SDK_COMMON_ClientDataCacheManager", "Data size validation failed: %s", null, (String) aVarC.d);
                    String str5 = this.f12038b;
                    String eventGroup = oTrackEvent.getEventGroup();
                    String eventId = oTrackEvent.getEventId();
                    int i11 = aVarC.f688b;
                    aVar.getClass();
                    aVar.t(str5, eventGroup, eventId, j3, "client_data_too_large|maxSize=512000,actualSize=" + i11);
                    return -1L;
                }
                int i12 = aVarC.f688b;
                qa.b bVar = this.f12039e;
                if (bVar == null || this.c == null) {
                    c.c("DRS_SDK_COMMON_ClientDataCacheManager", "DAO or UploadConfig is null, cannot check cache", null, new Object[0]);
                } else {
                    com.oplus.drs.rom.sdk.comm.util.f.a(new a(this, 2));
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jK = bVar.k(new ClientDataEntity(0L, string, j3, this.f12038b, 0, 0, jCurrentTimeMillis, jCurrentTimeMillis, i12));
                if (jK > 0) {
                    this.f12043i.incrementAndGet();
                    c.e("DRS_SDK_COMMON_ClientDataCacheManager", "Data write successful: id=%s, eventGroup=%s, eventId=%s, eventTimeLocal=%s, calibratedEventTime=%s, timeType=%s, size=%s", Long.valueOf(jK), oTrackEvent.getEventGroup(), oTrackEvent.getEventId(), Long.valueOf(eventTime), Long.valueOf(j3), Integer.valueOf(i10), Integer.valueOf(i12));
                    return jK;
                }
                c.c("DRS_SDK_COMMON_ClientDataCacheManager", "Database insert failed", null, new Object[0]);
                String str6 = this.f12038b;
                String eventGroup2 = oTrackEvent.getEventGroup();
                String eventId2 = oTrackEvent.getEventId();
                aVar.getClass();
                aVar.t(str6, eventGroup2, eventId2, j3, "client_db_write_failed|error=".concat("Database insert returned id <= 0"));
                return -1L;
            } catch (Exception e10) {
                c.c("DRS_SDK_COMMON_ClientDataCacheManager", "OTrackEvent JSON serialize with calibrated time failed", e10, new Object[0]);
                return -1L;
            }
        } catch (Exception e11) {
            c.c("DRS_SDK_COMMON_ClientDataCacheManager", "Data write failed", e11, new Object[0]);
            String eventGroup3 = oTrackEvent.getEventGroup();
            String eventId3 = oTrackEvent.getEventId();
            long j4 = oTrackEvent.event_time;
            String message = e11.getMessage();
            aVar.getClass();
            if (message == null) {
                message = "unknown";
            }
            aVar.t(this.f12038b, eventGroup3, eventId3, j4, "client_db_write_failed|error=".concat(message));
            return -1L;
        }
    }
}
