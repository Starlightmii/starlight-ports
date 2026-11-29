package n9;

import com.google.android.material.datepicker.s;
import com.oplus.drs.core.db.service.i;
import com.oplus.drs.core.db.service.j;
import com.oplus.drs.core.db.service.t;
import com.oplus.drs.core.ingest.step.StepResult$Action;
import com.oplus.drs.core.ingest.step.c;
import com.oplus.drs.core.ingest.step.d;
import com.oplus.drs.core.ingest.step.e;
import com.oplus.drs.core.ingest.step.f;
import com.oplus.drs.core.ingest.step.g;
import com.oplus.drs.core.reconciliation.FilterReason;
import com.oplus.drs.core.reconciliation.ValidationReason;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f11894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f11895b;
    public Object c;

    public b(t tVar, i iVar, ea.b bVar) {
        if (tVar == null || iVar == null) {
            throw new IllegalArgumentException("IngestRepository & ConfigRepository must not be null");
        }
        this.f11894a = Arrays.asList(new f(), new d(iVar), new e(), new com.oplus.drs.core.ingest.step.b(iVar, 0), new com.oplus.drs.core.ingest.step.b(new j(iVar.c), 1));
        this.c = new c(tVar, bVar, new nd.b(this));
    }

    public static void a(a aVar) {
        HashMap map = aVar.f11891n;
        if (map == null || map.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = aVar.f11892o;
        if (jCurrentTimeMillis <= 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                int iIntValue = ((Integer) entry2.getValue()).intValue();
                if (iIntValue > 0) {
                    int code = FilterReason.fromReasonString((String) entry2.getKey()).getCode();
                    a8.d dVar = aVar.f11893p;
                    dVar.getClass();
                    if (iIntValue > 0 && str != null) {
                        HashMap map2 = dVar.q(str, jCurrentTimeMillis).d;
                        Integer num = (Integer) map2.get(Integer.valueOf(code));
                        map2.put(Integer.valueOf(code), Integer.valueOf((num != null ? num.intValue() : 0) + iIntValue));
                    }
                }
            }
        }
    }

    public void b(a aVar, String str) {
        String str2;
        try {
            ((c) this.c).c(aVar);
        } catch (Exception e3) {
            v8.d.d(5, "IngestPipeline", dc.a.u("[", str, "] Step DbIngest error"), e3);
            HashMap map = aVar.d;
            if (map != null) {
                try {
                    if (!map.isEmpty()) {
                        if (aVar.f11893p != null) {
                            for (h9.c cVar : map.values()) {
                                if (cVar != null && (str2 = cVar.f9582i) != null) {
                                    aVar.f11893p.e(1, ValidationReason.OTHER.getCode(), cVar.f9590q, str2);
                                }
                            }
                            aVar.f11893p.n();
                        } else {
                            o9.e.Q(new ArrayList(map.values()));
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            ArrayList arrayList = aVar.f11881b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                aVar.b((r9.b) it.next());
            }
            arrayList.clear();
        }
    }

    public boolean c(a aVar, String str) {
        StepResult$Action stepResult$Action;
        for (com.oplus.drs.core.ingest.step.a aVar2 : (List) this.f11894a) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strB = aVar2.b();
            try {
                g gVarC = aVar2.c(aVar);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                v8.d.e("IngestPipeline", "[" + str + "] Step " + strB + " cost=" + jCurrentTimeMillis2 + "ms, remaining=" + aVar.f11881b.size());
                try {
                    re.c.a0(aVar, strB, jCurrentTimeMillis2, gVarC);
                } catch (Throwable th) {
                    v8.d.d(5, "ReconciliationRecorderExt", "recordStepSafe error", th);
                }
                if ("Filter".equals(strB)) {
                    if (aVar.f11893p != null) {
                        a(aVar);
                    } else {
                        try {
                            re.c.Y(aVar);
                        } catch (Throwable th2) {
                            v8.d.d(5, "ReconciliationRecorderExt", "recordFilterResultSafe error", th2);
                        }
                    }
                    if (gVarC != null) {
                        continue;
                    }
                } else if (gVarC != null && (stepResult$Action = gVarC.f7486a) != StepResult$Action.CONTINUE) {
                    if (stepResult$Action != StepResult$Action.ABORT) {
                        return false;
                    }
                    v8.d.k("IngestPipeline", "[" + str + "] Step " + strB + " aborted: " + gVarC.f7487b);
                    return true;
                }
            } catch (Exception e3) {
                v8.d.d(5, "IngestPipeline", androidx.view.e.m("[", str, "] Step ", strB, " error"), e3);
                try {
                    re.c.b0(aVar, strB, e3);
                } catch (Throwable th3) {
                    v8.d.d(5, "ReconciliationRecorderExt", "recordStepErrorSafe error", th3);
                }
            }
        }
        return false;
    }

    public void d(String str, List list, a8.d dVar) {
        if (list.isEmpty()) {
            if (dVar != null) {
                dVar.n();
            }
            List listEmptyList = Collections.emptyList();
            List listEmptyList2 = Collections.emptyList();
            if (listEmptyList == null) {
                Collections.emptyList();
            }
            if (listEmptyList2 != null) {
                return;
            }
            Collections.emptyList();
            return;
        }
        a aVar = new a(str, list);
        aVar.f11893p = dVar;
        if (!c(aVar, str) && !aVar.f11881b.isEmpty()) {
            b(aVar, str);
        } else if (dVar != null) {
            dVar.n();
        }
        ArrayList arrayList = aVar.f11884g;
        ArrayList arrayList2 = aVar.f11885h;
        if (arrayList == null) {
            Collections.emptyList();
        }
        if (arrayList2 != null) {
            return;
        }
        Collections.emptyList();
    }

    public s e(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            v8.d.j("IngestPipeline", "recordBatch() empty records");
            return new s(0, "OK", 0, 2);
        }
        v8.d.j("IngestPipeline", "recordBatch() begin, size=" + arrayList.size());
        try {
            r8.e.d().execute(new a5.e(27, this, arrayList));
            return new s(0, "OK", arrayList.size(), 2);
        } catch (Exception e3) {
            v8.d.d(5, "IngestPipeline", "recordBatch() submit to ingestWorker failed", e3);
            return new s(-2005, e3.getMessage(), 0, 2);
        }
    }
}
