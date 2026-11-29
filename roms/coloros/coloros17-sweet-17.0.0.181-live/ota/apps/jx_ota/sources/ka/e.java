package ka;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.google.android.material.datepicker.s;
import com.oplus.drs.base.ChannelMode;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.CRC32;
import kotlin.reflect.w;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f10762g = new e();
    public volatile Handler c;
    public volatile Context d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10763a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f10764b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f10765e = new d(this, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f10766f = new d(this, 1);

    public final void a() {
        if (this.c != null) {
            return;
        }
        synchronized (this.f10763a) {
            try {
                if (this.c == null) {
                    HandlerThread handlerThread = new HandlerThread("DRS-BizTrackStats", 10);
                    handlerThread.start();
                    this.c = new Handler(handlerThread.getLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:163:0x0379  */
    /* JADX WARN: Code duplicated, block: B:238:0x00e3 A[EXC_TOP_SPLITTER, PHI: r4
      0x00e3: PHI (r4v5 android.database.Cursor) = (r4v4 android.database.Cursor), (r4v49 android.database.Cursor) binds: [B:43:0x00f1, B:37:0x00e1] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x037f A[SYNTHETIC] */
    public final String b(boolean z10, boolean z11) {
        int iDelete;
        Cursor cursorQuery;
        Set setEmptySet;
        Set<String> linkedHashSet;
        boolean z12;
        String str;
        int iDelete2;
        ArrayList arrayList;
        nd.b bVar;
        int i9;
        Iterator it;
        ArrayList arrayList2;
        h9.c cVarH;
        Iterator it2;
        String str2 = z11 ? "[debug] " : "";
        Context context = this.d;
        if (context == null) {
            context = q8.a.f12647a;
        }
        Context context2 = context;
        if (context2 == null) {
            return str2.concat("ctx is null, skip");
        }
        long jF = b.f(System.currentTimeMillis());
        b bVar2 = b.f10753h;
        bVar2.getClass();
        try {
            r8.e.i(new a(bVar2, 3)).get(2L, TimeUnit.SECONDS);
        } catch (Throwable th) {
            v8.d.k("BizTrackDailyStats-Accum", "flushSyncBlocking failed: " + th.getMessage());
        }
        nd.b bVarC = w.c(context2);
        try {
            iDelete = ((com.oplus.nearx.track.internal.db.c) bVarC.f11912a).getWritableDatabase().delete("biz_track_daily_stats", "day_start_ms < ?", new String[]{String.valueOf(jF - 604800000)});
        } catch (Throwable th2) {
            v8.d.d(5, "BizTrackDailyStatsDao", "deleteOlderThan failed", th2);
            iDelete = 0;
        }
        if (iDelete > 0) {
            v8.d.j("BizTrackDailyStats-Sched", str2 + "deleted " + iDelete + " obsolete rows older than 7 days");
        }
        if (z10) {
            jF += 86400000;
        }
        SQLiteDatabase readableDatabase = ((com.oplus.nearx.track.internal.db.c) bVarC.f11912a).getReadableDatabase();
        ArrayList<h9.b> arrayList3 = new ArrayList();
        try {
            cursorQuery = readableDatabase.query("biz_track_daily_stats", null, "day_start_ms < ?", new String[]{String.valueOf(jF)}, null, null, "day_start_ms ASC, app_id ASC", null);
            while (cursorQuery != null) {
                try {
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                    arrayList3.add(nd.b.n(cursorQuery));
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        v8.d.d(5, "BizTrackDailyStatsDao", "queryHistoricalBefore failed", th);
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Throwable unused) {
                            }
                        }
                    } catch (Throwable th4) {
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        throw th4;
                    }
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Throwable th5) {
            th = th5;
            cursorQuery = null;
        }
        try {
            if (e9.a.f8711f == null) {
                synchronized (e9.a.class) {
                    try {
                        if (e9.a.f8711f == null) {
                            e9.a.f8711f = new androidx.core.view.h(w.v(context2));
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            }
            HashMap mapE = e9.a.f8711f.e();
            if (mapE.isEmpty()) {
                setEmptySet = Collections.emptySet();
                linkedHashSet = setEmptySet;
            } else {
                linkedHashSet = new LinkedHashSet(mapE.size());
                for (String str3 : mapE.keySet()) {
                    if (!TextUtils.isEmpty(str3) && !"149700".equals(str3)) {
                        linkedHashSet.add(str3);
                    }
                }
            }
        } catch (Throwable th7) {
            v8.d.d(5, "BizTrackDailyStats-Sched", "loadAllRulesAppIds failed (fallback to empty)", th7);
            setEmptySet = Collections.emptySet();
        }
        if (arrayList3.isEmpty()) {
            StringBuilder sbU = androidx.view.e.u(str2, "no history rows to upload (rulesAppIds=");
            sbU.append(linkedHashSet.size());
            sbU.append(")");
            return sbU.toString();
        }
        TreeMap treeMap = new TreeMap();
        for (h9.b bVar3 : arrayList3) {
            List arrayList4 = (List) treeMap.get(Long.valueOf(bVar3.f9570a));
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                treeMap.put(Long.valueOf(bVar3.f9570a), arrayList4);
            }
            arrayList4.add(bVar3);
        }
        ArrayList arrayList5 = new ArrayList(treeMap.size());
        ArrayList arrayList6 = new ArrayList(treeMap.size());
        Iterator it3 = treeMap.entrySet().iterator();
        while (it3.hasNext()) {
            Map.Entry entry = (Map.Entry) it3.next();
            Long l4 = (Long) entry.getKey();
            long jLongValue = l4.longValue();
            List list = (List) entry.getValue();
            if (list == null || list.isEmpty()) {
                arrayList = arrayList6;
                bVar = bVarC;
                i9 = iDelete;
                it = it3;
                arrayList2 = arrayList5;
            } else {
                try {
                    JSONObject jSONObject = new JSONObject();
                    it = it3;
                    try {
                        LinkedHashSet linkedHashSet2 = new LinkedHashSet(list.size());
                        Iterator it4 = list.iterator();
                        int i10 = 1;
                        while (true) {
                            i9 = iDelete;
                            if (!it4.hasNext()) {
                                break;
                            }
                            try {
                                h9.b bVar4 = (h9.b) it4.next();
                                if (bVar4 != null) {
                                    it2 = it4;
                                    if (!TextUtils.isEmpty(bVar4.f9571b)) {
                                        bVar = bVarC;
                                        try {
                                            if ("149700".equals(bVar4.f9571b)) {
                                                arrayList2 = arrayList5;
                                                arrayList = arrayList6;
                                            } else {
                                                JSONArray jSONArray = new JSONArray();
                                                arrayList2 = arrayList5;
                                                arrayList = arrayList6;
                                                try {
                                                    jSONArray.put(String.valueOf(bVar4.c));
                                                    jSONArray.put(String.valueOf(bVar4.d));
                                                    String str4 = bVar4.f9573f;
                                                    jSONArray.put(str4 != null ? str4 : "");
                                                    jSONObject.put(bVar4.f9571b, jSONArray);
                                                    linkedHashSet2.add(bVar4.f9571b);
                                                    if (bVar4.f9572e == 2) {
                                                        i10 = 2;
                                                    }
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    v8.d.d(5, "BizTrackDailyStats-Sched", androidx.view.e.k("buildOneDayRecord failed: dayStart=", jLongValue), th);
                                                    cVarH = null;
                                                    arrayList6 = arrayList;
                                                    if (cVarH != null) {
                                                        arrayList6.add(cVarH);
                                                        arrayList2.add(l4);
                                                    }
                                                    arrayList5 = arrayList2;
                                                    it3 = it;
                                                    iDelete = i9;
                                                    bVarC = bVar;
                                                }
                                            }
                                        } catch (Throwable th9) {
                                            th = th9;
                                            arrayList2 = arrayList5;
                                            arrayList = arrayList6;
                                        }
                                    }
                                    arrayList5 = arrayList2;
                                    it4 = it2;
                                    iDelete = i9;
                                    bVarC = bVar;
                                    arrayList6 = arrayList;
                                } else {
                                    it2 = it4;
                                }
                                arrayList = arrayList6;
                                bVar = bVarC;
                                arrayList2 = arrayList5;
                                arrayList5 = arrayList2;
                                it4 = it2;
                                iDelete = i9;
                                bVarC = bVar;
                                arrayList6 = arrayList;
                            } catch (Throwable th10) {
                                th = th10;
                                arrayList = arrayList6;
                                bVar = bVarC;
                                arrayList2 = arrayList5;
                            }
                            v8.d.d(5, "BizTrackDailyStats-Sched", androidx.view.e.k("buildOneDayRecord failed: dayStart=", jLongValue), th);
                        }
                        arrayList = arrayList6;
                        bVar = bVarC;
                        int i11 = 2;
                        arrayList2 = arrayList5;
                        if (jSONObject.length() == 0) {
                            cVarH = null;
                        } else {
                            if (linkedHashSet != null && !linkedHashSet.isEmpty()) {
                                for (String str5 : linkedHashSet) {
                                    if (!TextUtils.isEmpty(str5) && !linkedHashSet2.contains(str5)) {
                                        JSONArray jSONArray2 = new JSONArray();
                                        jSONArray2.put("-1");
                                        jSONArray2.put("-1");
                                        jSONArray2.put("");
                                        jSONObject.put(str5, jSONArray2);
                                    }
                                }
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("channel", String.valueOf(i10));
                            jSONObject2.put("dayno", String.valueOf(jLongValue));
                            jSONObject2.put("detail", jSONObject.toString());
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            try {
                                Object obj = com.oplus.drs.core.ntp.b.f7498a.b().first;
                                if (obj != null) {
                                    jCurrentTimeMillis = ((Long) obj).longValue();
                                    i11 = 1;
                                }
                            } catch (Throwable unused3) {
                            }
                            String string = UUID.randomUUID().toString();
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put(ClientDataEntity.COL_EVENT_TIME, jCurrentTimeMillis);
                            jSONObject3.put("event_time_type", i11);
                            jSONObject3.put("sequence_id", string);
                            jSONObject3.put("event_info", jSONObject2);
                            cVarH = hg.k.h("reconciliation_daily_stat", jSONObject3.toString(), string, jCurrentTimeMillis);
                            cVarH.f9577b = 868984L;
                            try {
                                cVarH.f9591r = 0;
                                cVarH.f9589p = 0;
                                cVarH.f9587n = 1;
                            } catch (Throwable th11) {
                                th = th11;
                                v8.d.d(5, "BizTrackDailyStats-Sched", androidx.view.e.k("buildOneDayRecord failed: dayStart=", jLongValue), th);
                                cVarH = null;
                            }
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        arrayList = arrayList6;
                        bVar = bVarC;
                        i9 = iDelete;
                        arrayList2 = arrayList5;
                    }
                } catch (Throwable th13) {
                    th = th13;
                    arrayList = arrayList6;
                    bVar = bVarC;
                    i9 = iDelete;
                    it = it3;
                }
                arrayList6 = arrayList;
                if (cVarH != null) {
                    arrayList6.add(cVarH);
                    arrayList2.add(l4);
                }
                arrayList5 = arrayList2;
                it3 = it;
                iDelete = i9;
                bVarC = bVar;
            }
            cVarH = null;
            arrayList6 = arrayList;
            if (cVarH != null) {
                arrayList6.add(cVarH);
                arrayList2.add(l4);
            }
            arrayList5 = arrayList2;
            it3 = it;
            iDelete = i9;
            bVarC = bVar;
        }
        nd.b bVar5 = bVarC;
        int i12 = iDelete;
        ArrayList arrayList7 = arrayList5;
        if (arrayList6.isEmpty()) {
            StringBuilder sbU2 = androidx.view.e.u(str2, "rows=");
            sbU2.append(arrayList3.size());
            sbU2.append(", rulesAppIds=");
            sbU2.append(linkedHashSet.size());
            sbU2.append(", but built 0 records (all empty after filter)");
            return sbU2.toString();
        }
        n9.b bVar6 = x8.b.f13587g;
        if (bVar6 == null) {
            v8.d.k("BizTrackDailyStats-Sched", str2.concat("ingestPipeline is null, skip delete"));
            str = "ingestPipeline is null";
            z12 = false;
        } else {
            try {
                s sVarE = bVar6.e(arrayList6);
                z12 = sVarE.f5539b == 0;
                try {
                    String string2 = sVarE.toString();
                    if (z12) {
                        v8.d.j("BizTrackDailyStats-Sched", str2 + "ingested " + arrayList6.size() + " daily-stat events, days=" + arrayList7.size());
                    } else {
                        v8.d.k("BizTrackDailyStats-Sched", str2 + "ingest not accepted, skip delete. result=" + string2);
                    }
                    str = string2;
                } catch (Throwable th14) {
                    th = th14;
                    str = "exception: " + th.getMessage();
                    v8.d.d(5, "BizTrackDailyStats-Sched", str2.concat("ingestPipeline.recordBatch failed, skip delete"), th);
                }
            } catch (Throwable th15) {
                th = th15;
                z12 = false;
            }
        }
        if (!z12 || arrayList7.isEmpty()) {
            iDelete2 = 0;
        } else {
            if (arrayList7.isEmpty()) {
                iDelete2 = 0;
            } else {
                SQLiteDatabase writableDatabase = ((com.oplus.nearx.track.internal.db.c) bVar5.f11912a).getWritableDatabase();
                StringBuilder sb2 = new StringBuilder();
                String[] strArr = new String[arrayList7.size()];
                int i13 = 0;
                while (i13 < arrayList7.size()) {
                    sb2.append(i13 == 0 ? "?" : ",?");
                    strArr[i13] = String.valueOf(arrayList7.get(i13));
                    i13++;
                }
                try {
                    iDelete2 = writableDatabase.delete("biz_track_daily_stats", "day_start_ms IN (" + ((Object) sb2) + ")", strArr);
                } catch (Throwable th16) {
                    v8.d.d(5, "BizTrackDailyStatsDao", "deleteByDays failed", th16);
                    iDelete2 = 0;
                }
            }
            v8.d.j("BizTrackDailyStats-Sched", str2 + "deleted " + iDelete2 + " processed rows");
        }
        StringBuilder sbU3 = androidx.view.e.u(str2, "rows=");
        sbU3.append(arrayList3.size());
        sbU3.append(", rulesAppIds=");
        sbU3.append(linkedHashSet.size());
        sbU3.append(", days=");
        sbU3.append(arrayList7.size());
        sbU3.append(", includeToday=");
        sbU3.append(z10);
        sbU3.append(", ingestAccepted=");
        sbU3.append(z12);
        sbU3.append(", ingestResult=");
        sbU3.append(str);
        sbU3.append(", deletedProcessed=");
        sbU3.append(iDelete2);
        sbU3.append(", deletedExpired=");
        sbU3.append(i12);
        return sbU3.toString();
    }

    public final long c() {
        Context context = this.d;
        if (context == null) {
            context = q8.a.f12647a;
        }
        if (context == null) {
            return 0L;
        }
        try {
            return w8.b.a(context, "drs_app_storage").b("biz_track_stats_last_run_day_start_ms", 0L);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public final void d() {
        this.c.removeCallbacks(this.f10766f);
        this.c.postDelayed(this.f10766f, 3600000L);
    }

    public final void e() {
        String str;
        long jAbs;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jF = b.f(jCurrentTimeMillis);
        long j2 = 86400000 + jF;
        Context context = this.d;
        String strK = androidx.view.e.k("biz_track_stats:", j2);
        if (context != null) {
            try {
                String strE = v8.j.e(context);
                if (TextUtils.isEmpty(strE)) {
                    str = "pkg:" + context.getPackageName() + ":" + j2;
                } else {
                    str = "duid:" + strE + ":" + j2;
                }
                strK = str;
            } catch (Throwable unused) {
            }
        }
        try {
            CRC32 crc32 = new CRC32();
            crc32.update(strK.getBytes("UTF-8"));
            jAbs = (crc32.getValue() & Long.MAX_VALUE) % 14400000;
        } catch (Throwable unused2) {
            jAbs = ((long) Math.abs(strK.hashCode())) % 14400000;
        }
        long j3 = jF + 90000000 + jAbs;
        long jMax = Math.max(60000L, j3 - jCurrentTimeMillis);
        this.c.removeCallbacks(this.f10765e);
        this.c.postDelayed(this.f10765e, jMax);
        v8.d.j("BizTrackDailyStats-Sched", "scheduleNextForDrs: delayMs=" + jMax + ", targetMs=" + j3);
    }

    public final void f(Context context) {
        if (context != null && this.f10764b.compareAndSet(false, true)) {
            this.d = context.getApplicationContext();
            a();
            ChannelMode channelMode = q8.a.c;
            ChannelMode channelMode2 = ChannelMode.DRS;
            long j2 = channelMode == channelMode2 ? 60000L : 0L;
            this.c.removeCallbacks(this.f10765e);
            this.c.postDelayed(this.f10765e, j2);
            if (channelMode == channelMode2) {
                d();
            }
            v8.d.j("BizTrackDailyStats-Sched", "scheduler started, mode=" + channelMode + ", startupDelayMs=" + j2);
        }
    }

    public final void g(long j2) {
        Context context = this.d;
        if (context == null) {
            context = q8.a.f12647a;
        }
        if (context == null) {
            return;
        }
        try {
            w8.b.a(context, "drs_app_storage").e("biz_track_stats_last_run_day_start_ms", j2);
        } catch (Throwable th) {
            v8.d.k("BizTrackDailyStats-Sched", "writeLastRunDayStart failed: " + th.getMessage());
        }
    }
}
