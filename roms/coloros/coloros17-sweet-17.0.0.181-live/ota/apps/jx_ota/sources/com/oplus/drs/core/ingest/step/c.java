package com.oplus.drs.core.ingest.step;

import android.database.sqlite.SQLiteFullException;
import androidx.core.view.h;
import com.coui.appcompat.progressbar.o;
import com.oplus.drs.core.db.service.CapacityGovernor$CleanupTriggerReason;
import com.oplus.drs.core.db.service.t;
import com.oplus.drs.core.ratelimit.QuotaCheckResult$Status;
import com.oplus.drs.core.ratelimit.QuotaType;
import com.oplus.drs.core.reconciliation.FlowControlReason;
import com.oplus.drs.core.reconciliation.ValidationReason;
import com.oplus.ota.shelf.s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import l7.p;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f7482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ea.b f7483b;
    public final nd.b c;

    public c(t tVar, ea.b bVar, nd.b bVar2) {
        this.f7482a = tVar;
        this.f7483b = bVar;
        this.c = bVar2;
    }

    public static void d(a8.d dVar, ArrayList arrayList) {
        String str;
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            h9.c cVar = (h9.c) it.next();
            if (cVar != null && (str = cVar.f9582i) != null) {
                dVar.getClass();
                dVar.q(str, cVar.f9590q).f8905b++;
            }
        }
    }

    public static void e(a8.d dVar, ArrayList arrayList) {
        String str;
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            h9.c cVar = (h9.c) it.next();
            if (cVar != null && (str = cVar.f9582i) != null) {
                dVar.e(1, ValidationReason.OTHER.getCode(), cVar.f9590q, str);
            }
        }
    }

    public static void f(n9.a aVar) {
        if (aVar.c()) {
            return;
        }
        ArrayList arrayList = aVar.f11881b;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            aVar.b((r9.b) it.next());
        }
        arrayList.clear();
    }

    public static void g(n9.a aVar, h9.c cVar) {
        int i9 = cVar.f9589p;
        ArrayList arrayList = aVar.f11882e;
        if (i9 != 2) {
            if (i9 != 1) {
                aVar.f11883f.add(cVar);
                return;
            } else {
                arrayList.add(cVar);
                aVar.f11888k = true;
                return;
            }
        }
        arrayList.add(cVar);
        aVar.f11887j = true;
        String str = cVar.f9582i;
        if (str != null) {
            aVar.f11886i.add(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:114:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:115:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:231:0x01fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x01d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0112 A[LOOP:2: B:63:0x010c->B:65:0x0112, LOOP_END] */
    @Override // com.oplus.drs.core.ingest.step.a
    public final g a(n9.a aVar) {
        Iterator it;
        r9.b bVar;
        h9.c cVar;
        a8.d dVar;
        int iR;
        Iterator it2;
        if (this.f7482a == null) {
            v8.d.i("DbIngestStep", "ingestRepository is null, recording as validation_failed");
            if (!aVar.c()) {
                Iterator it3 = aVar.f11881b.iterator();
                while (it3.hasNext()) {
                    h9.c cVar2 = (h9.c) aVar.d.get(((r9.b) it3.next()).d);
                    if (cVar2 != null) {
                        a8.d dVar2 = aVar.f11893p;
                        if (dVar2 != null) {
                            dVar2.e(1, ValidationReason.OTHER.getCode(), cVar2.f9590q, cVar2.f9582i);
                        } else {
                            o9.e.Q(Collections.singletonList(cVar2));
                        }
                    }
                }
            }
            f(aVar);
            a8.d dVar3 = aVar.f11893p;
            if (dVar3 != null) {
                dVar3.n();
            }
            return new g(StepResult$Action.ABORT, "no_ingest_repo");
        }
        boolean zC = aVar.c();
        ea.b bVar2 = this.f7483b;
        HashMap map = aVar.d;
        String str = null;
        if (!zC) {
            ArrayList arrayList = aVar.f11881b;
            if (!arrayList.isEmpty()) {
                Iterator it4 = arrayList.iterator();
                long j2 = 0;
                while (it4.hasNext()) {
                    h9.c cVar3 = (h9.c) map.get(((r9.b) it4.next()).d);
                    if (cVar3 != null) {
                        j2 += (long) cVar3.x;
                        if (str == null) {
                            str = cVar3.f9582i;
                        }
                    }
                }
                if (bVar2 == null || j2 <= 0 || str == null) {
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        bVar = (r9.b) it.next();
                        cVar = (h9.c) map.get(bVar.d);
                        if (cVar == null) {
                            dVar = aVar.f11893p;
                            if (dVar != null) {
                                dVar.e(1, ValidationReason.OTHER.getCode(), bVar.c(), bVar.a());
                            } else {
                                re.c.c0(bVar, "OTHER");
                            }
                            aVar.b(bVar);
                            it.remove();
                        } else {
                            g(aVar, cVar);
                        }
                    }
                } else {
                    ea.a aVarD = bVar2.d(str, j2);
                    if (aVarD.c()) {
                        bVar2.n(str, j2, QuotaType.INGEST);
                        it = arrayList.iterator();
                        while (it.hasNext()) {
                            bVar = (r9.b) it.next();
                            cVar = (h9.c) map.get(bVar.d);
                            if (cVar == null) {
                                dVar = aVar.f11893p;
                                if (dVar != null) {
                                    dVar.e(1, ValidationReason.OTHER.getCode(), bVar.c(), bVar.a());
                                } else {
                                    re.c.c0(bVar, "OTHER");
                                }
                                aVar.b(bVar);
                                it.remove();
                            } else {
                                g(aVar, cVar);
                            }
                        }
                    } else {
                        String str2 = aVarD.f8721b;
                        if (str2 == null) {
                            str2 = "quota_exceeded";
                        }
                        long jCurrentTimeMillis = aVar.f11892o;
                        if (jCurrentTimeMillis <= 0) {
                            jCurrentTimeMillis = System.currentTimeMillis();
                        }
                        QuotaCheckResult$Status quotaCheckResult$Status = QuotaCheckResult$Status.APP_EXCEEDED;
                        QuotaCheckResult$Status quotaCheckResult$Status2 = aVarD.f8720a;
                        int code = quotaCheckResult$Status2 == quotaCheckResult$Status ? FlowControlReason.QUOTA_APP_EXCEEDED.getCode() : FlowControlReason.QUOTA_GLOBAL_EXCEEDED.getCode();
                        a8.d dVar4 = aVar.f11893p;
                        if (dVar4 != null) {
                            dVar4.a(code, jCurrentTimeMillis, str);
                        } else if (quotaCheckResult$Status2 == quotaCheckResult$Status) {
                            o9.e.R(str, jCurrentTimeMillis);
                        } else {
                            o9.e.S(str, jCurrentTimeMillis);
                        }
                        Iterator it5 = arrayList.iterator();
                        while (it5.hasNext()) {
                            aVar.f11885h.add(new p(602, aVar.f11880a, ((r9.b) it5.next()).d, str2));
                        }
                        arrayList.clear();
                        map.clear();
                    }
                }
            }
        } else if (!map.isEmpty()) {
            long j3 = 0;
            for (h9.c cVar4 : map.values()) {
                if (cVar4 != null) {
                    j3 += (long) cVar4.x;
                    if (str == null) {
                        str = cVar4.f9582i;
                    }
                }
            }
            if (bVar2 == null || j3 <= 0 || str == null) {
                it2 = map.values().iterator();
                while (it2.hasNext()) {
                    g(aVar, (h9.c) it2.next());
                }
            } else {
                ea.a aVarD2 = bVar2.d(str, j3);
                if (aVarD2.c()) {
                    bVar2.n(str, j3, QuotaType.INGEST);
                    it2 = map.values().iterator();
                    while (it2.hasNext()) {
                        g(aVar, (h9.c) it2.next());
                    }
                } else {
                    QuotaType quotaType = QuotaType.INGEST;
                    int size = map.size();
                    if (j3 > 0 || size > 0) {
                        String strO = ea.b.o();
                        try {
                            o oVar = bVar2.f8727h;
                            if (oVar != null) {
                                oVar.i(strO, str, quotaType.ordinal(), j3, size);
                            }
                        } catch (Exception e3) {
                            v8.d.d(5, "RateLimitManager", "recordDropped error", e3);
                        }
                    }
                    QuotaCheckResult$Status quotaCheckResult$Status3 = QuotaCheckResult$Status.APP_EXCEEDED;
                    QuotaCheckResult$Status quotaCheckResult$Status4 = aVarD2.f8720a;
                    int code2 = quotaCheckResult$Status4 == quotaCheckResult$Status3 ? FlowControlReason.QUOTA_APP_EXCEEDED.getCode() : FlowControlReason.QUOTA_GLOBAL_EXCEEDED.getCode();
                    a8.d dVar5 = aVar.f11893p;
                    if (dVar5 != null) {
                        dVar5.a(code2, System.currentTimeMillis(), str);
                    } else if (quotaCheckResult$Status4 == quotaCheckResult$Status3) {
                        o9.e.R(str, System.currentTimeMillis());
                    } else {
                        o9.e.S(str, System.currentTimeMillis());
                    }
                    map.clear();
                }
            }
        }
        if (aVar.f11882e.isEmpty() && aVar.f11883f.isEmpty()) {
            f(aVar);
            a8.d dVar6 = aVar.f11893p;
            if (dVar6 != null) {
                dVar6.n();
            }
            return g.a("no_records");
        }
        h hVar = (h) ((n9.b) this.c.f11912a).f11895b;
        int iO = 0;
        if (!aVar.f11882e.isEmpty()) {
            try {
                t tVar = this.f7482a;
                ArrayList arrayList2 = aVar.f11882e;
                tVar.getClass();
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    iR = 0;
                } else {
                    try {
                        iR = tVar.f7472a.r(arrayList2);
                    } catch (SQLiteFullException e10) {
                        v8.d.d(4, "IngestRepository", "SQLiteFullException during insertRtBatchDirect, triggering capacity cleanup", e10);
                        s sVar = tVar.f7478i;
                        if (sVar != null) {
                            com.oplus.drs.core.db.service.c cVar5 = (com.oplus.drs.core.db.service.c) sVar.f8189a;
                            cVar5.getClass();
                            v8.d.d(4, "CapacityGovernor", "SQLiteFullException caught, triggering emergency cleanup", e10);
                            cVar5.k(CapacityGovernor$CleanupTriggerReason.SQLITE_FULL_EXCEPTION);
                        }
                        throw e10;
                    }
                }
                v8.d.j("DbIngestStep", "inline rt write: size=" + aVar.f11882e.size() + ", inserted=" + iR);
                a8.d dVar7 = aVar.f11893p;
                if (dVar7 != null) {
                    d(dVar7, aVar.f11882e);
                } else {
                    o9.e.O(aVar.f11882e);
                }
                ka.c.c(aVar.f11882e);
                boolean z10 = aVar.f11887j;
                boolean z11 = aVar.f11888k;
                if (hVar != null) {
                    if (z10) {
                        hVar.k(2);
                    } else if (z11) {
                        hVar.k(1);
                    }
                }
            } catch (Exception e11) {
                v8.d.d(5, "DbIngestStep", "inline rt write error", e11);
                a8.d dVar8 = aVar.f11893p;
                if (dVar8 != null) {
                    e(dVar8, aVar.f11882e);
                } else {
                    o9.e.Q(aVar.f11882e);
                }
            }
        }
        if (!aVar.f11883f.isEmpty()) {
            try {
                synchronized (aa.a.f180a) {
                    t tVar2 = this.f7482a;
                    ArrayList arrayList3 = aVar.f11883f;
                    tVar2.getClass();
                    if (arrayList3 != null && !arrayList3.isEmpty()) {
                        try {
                            iO = tVar2.c.o(arrayList3);
                        } catch (SQLiteFullException e12) {
                            v8.d.d(4, "IngestRepository", "SQLiteFullException during insertNrBatchDirect, triggering capacity cleanup", e12);
                            s sVar2 = tVar2.f7478i;
                            if (sVar2 != null) {
                                com.oplus.drs.core.db.service.c cVar6 = (com.oplus.drs.core.db.service.c) sVar2.f8189a;
                                cVar6.getClass();
                                v8.d.d(4, "CapacityGovernor", "SQLiteFullException caught, triggering emergency cleanup", e12);
                                cVar6.k(CapacityGovernor$CleanupTriggerReason.SQLITE_FULL_EXCEPTION);
                            }
                            throw e12;
                        }
                    }
                }
                v8.d.j("DbIngestStep", "inline nr write: size=" + aVar.f11883f.size() + ", inserted=" + iO);
                a8.d dVar9 = aVar.f11893p;
                if (dVar9 != null) {
                    d(dVar9, aVar.f11883f);
                } else {
                    o9.e.O(aVar.f11883f);
                }
                ka.c.c(aVar.f11883f);
            } catch (Exception e13) {
                v8.d.d(5, "DbIngestStep", "inline nr write error", e13);
                a8.d dVar10 = aVar.f11893p;
                if (dVar10 != null) {
                    e(dVar10, aVar.f11883f);
                } else {
                    o9.e.Q(aVar.f11883f);
                }
            }
        }
        a8.d dVar11 = aVar.f11893p;
        if (dVar11 != null) {
            dVar11.n();
        }
        f(aVar);
        return g.a("done");
    }

    @Override // com.oplus.drs.core.ingest.step.a
    public final String b() {
        return "DbIngest";
    }
}
