package com.oplus.drs.core.rt;

import a2.k;
import aa.e;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.reconciliation.FlowControlReason;
import com.oplus.drs.core.reconciliation.ValidationReason;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import v8.d;
import v8.j;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static volatile b c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f7517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f7518b;

    public b() {
        final boolean z10 = true;
        final int i9 = 256;
        final float f3 = 0.75f;
        this.f7518b = new LinkedHashMap<String, Boolean>(i9, f3, z10) { // from class: com.oplus.drs.core.rt.RtIngestWorker$1
            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, Boolean> entry) {
                return size() > 10000;
            }
        };
        HandlerThread handlerThread = new HandlerThread("DRS-RT-Ingest", -8);
        handlerThread.start();
        this.f7517a = new e(this, handlerThread.getLooper(), 3);
        d.j("RtIngestWorker", "RtIngestWorker started with MAX_PRIORITY HandlerThread");
    }

    public final void a(List list) {
        if (list.isEmpty()) {
            return;
        }
        e eVar = this.f7517a;
        eVar.sendMessage(eVar.obtainMessage(1, list));
    }

    public final void b(int i9, List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        n9.b bVar = x8.b.f13587g;
        if (bVar == null) {
            if (i9 < 6) {
                d.k("RtIngestWorker", "IngestPipeline not ready, retry " + (i9 + 1) + "/6 in 500ms");
                this.f7517a.postDelayed(new ae.c(this, list, i9, 3), 500L);
                return;
            }
            d.i("RtIngestWorker", "IngestPipeline not ready after 6 retries, dropping " + list.size() + " RT events");
            try {
                a8.d dVar = new a8.d();
                HashSet hashSet = new HashSet();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    OTrackEvent oTrackEvent = (OTrackEvent) it.next();
                    if (oTrackEvent != null) {
                        String str = oTrackEvent.app_id;
                        if (str == null) {
                            str = "";
                        }
                        dVar.b(str, oTrackEvent.event_time);
                        if (!str.isEmpty() && hashSet.add(str)) {
                            dVar.a(FlowControlReason.SYSTEM_BUSY.getCode(), oTrackEvent.event_time, str);
                        }
                    }
                }
                dVar.n();
                return;
            } catch (Throwable th) {
                d.d(5, "RtIngestWorker", "record pipeline-not-ready drop failed", th);
                return;
            }
        }
        String str2 = "rt-" + System.currentTimeMillis();
        ArrayList<r9.b> arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            OTrackEvent oTrackEvent2 = (OTrackEvent) it2.next();
            if (oTrackEvent2 != null) {
                String str3 = oTrackEvent2.uuid;
                if (str3 != null && !str3.isEmpty()) {
                    synchronized (this.f7518b) {
                        try {
                            if (this.f7518b.containsKey(str3)) {
                                d.e("RtIngestWorker", "Duplicate RT event skipped: uuid=" + str3);
                            } else {
                                this.f7518b.put(str3, Boolean.TRUE);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                arrayList.add(new r9.b(oTrackEvent2));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        try {
            OTrackEvent oTrackEvent3 = ((r9.b) arrayList.get(0)).f12792a;
            if (oTrackEvent3 != null) {
                String str4 = oTrackEvent3.duid;
                if ((TextUtils.isEmpty(str4) || str4.length() < 10 || "0000".equals(str4)) ? false : true) {
                    try {
                        j8.b.w(oTrackEvent3.duid);
                        j.a(q8.a.f12648b, oTrackEvent3.duid);
                    } catch (Throwable unused) {
                    }
                }
                String str5 = oTrackEvent3.ouid;
                if ((TextUtils.isEmpty(str5) || str5.length() < 10 || "0000".equals(str5)) ? false : true) {
                    try {
                        j.b(q8.a.f12648b, oTrackEvent3.ouid);
                    } catch (Throwable unused2) {
                    }
                }
            }
            try {
                ((ThreadPoolExecutor) r8.e.f()).execute(new a(!arrayList.isEmpty() ? ((r9.b) arrayList.get(0)).a() : null, 0));
            } catch (Throwable th3) {
                d.d(5, "RtIngestWorker", "triggerConfigCheckAsync dispatch failed", th3);
            }
            a8.d dVar2 = new a8.d();
            for (r9.b bVar2 : arrayList) {
                String strA = bVar2.a();
                if (strA == null) {
                    strA = "";
                }
                dVar2.b(strA, bVar2.c());
            }
            try {
                bVar.d(str2, arrayList, dVar2);
                c cVar = c.d;
                if (cVar != null && ((AtomicBoolean) cVar.c).compareAndSet(false, true)) {
                    ((ExecutorService) cVar.f7520b).execute(new k(cVar, 22));
                }
                d.j("RtIngestWorker", "RT ingest complete: " + arrayList.size() + " events via IngestPipeline, sessionId=" + str2);
            } catch (Exception e3) {
                d.d(5, "RtIngestWorker", "RT ingest threw, sessionId=" + str2, e3);
                try {
                    if (((AtomicBoolean) dVar2.c).get()) {
                        return;
                    }
                    for (r9.b bVar3 : arrayList) {
                        String strA2 = bVar3.a();
                        if (strA2 == null) {
                            strA2 = "";
                        }
                        dVar2.e(1, ValidationReason.OTHER.getCode(), bVar3.c(), strA2);
                    }
                    dVar2.n();
                } catch (Throwable unused3) {
                }
            }
        } catch (Exception e10) {
            d.d(5, "RtIngestWorker", "RT ingest failed, sessionId=" + str2, e10);
        }
    }
}
