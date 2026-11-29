package aa;

import android.content.Context;
import com.heytap.msp.okipc.Constants;
import com.oplus.drs.core.db.service.i;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.reconciliation.FlowControlReason;
import com.oplus.drs.core.reconciliation.ValidationReason;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import ka.j;
import ka.k;
import kotlin.reflect.w;
import l7.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f180a = new Object();

    public static boolean a(String str) {
        return str == null || str.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r26v0, types: [r9.a] */
    public static c b(List list, String str, boolean z10, r9.a aVar) {
        i iVarF;
        ArrayList arrayList;
        boolean z11;
        ArrayList<r9.b> arrayList2;
        ?? arrayList3;
        a8.d dVar;
        OTrackEvent oTrackEvent;
        char c;
        byte b4;
        ea.b bVar;
        if (list == null || list.isEmpty()) {
            if (aVar != 0) {
                aVar.a(Collections.emptyList(), Collections.emptyList());
            }
            return new c(0, (String) null);
        }
        String string = (str == null || str.isEmpty()) ? UUID.randomUUID().toString() : str;
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                OTrackEvent oTrackEvent2 = (OTrackEvent) it.next();
                SimpleDateFormat simpleDateFormat = k.c;
                j.f10787a.h(oTrackEvent2, oTrackEvent2.pkgName);
            }
        } catch (Throwable th) {
            v8.d.d(5, "EventPreprocessor", "FirstEventTracker error, continue", th);
        }
        OTrackEvent oTrackEvent3 = (OTrackEvent) list.get(0);
        String str2 = oTrackEvent3.app_id;
        a8.d dVar2 = new a8.d();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            OTrackEvent oTrackEvent4 = (OTrackEvent) it2.next();
            String str3 = oTrackEvent4.app_id;
            if (str3 == null) {
                str3 = str2;
            }
            dVar2.b(str3, oTrackEvent4.event_time);
        }
        char c4 = 2;
        if (!z10 && (bVar = x8.b.f13588h) != null && bVar.b(list.size(), str2) != null) {
            dVar2.a(FlowControlReason.QUOTA_APP_EXCEEDED.getCode(), oTrackEvent3.event_time, str2);
            dVar2.n();
            if (aVar != 0) {
                c(aVar, list, string, 602, "quota_app_exceeded");
            }
            return new c(2, "quota_app_exceeded");
        }
        ArrayList<r9.b> arrayList4 = new ArrayList(list.size());
        Iterator it3 = list.iterator();
        int i9 = 0;
        while (it3.hasNext()) {
            OTrackEvent oTrackEvent5 = (OTrackEvent) it3.next();
            if (oTrackEvent5 == null || a(oTrackEvent5.app_id) || a(oTrackEvent5.app_key) || a(oTrackEvent5.app_secret) || a(oTrackEvent5.event_group) || a(oTrackEvent5.event_id) || a(oTrackEvent5.pkgName)) {
                i9++;
            } else {
                arrayList4.add(new r9.b(oTrackEvent5));
            }
        }
        if (i9 > 0) {
            dVar2.e(i9, ValidationReason.MISSING_REQUIRED_FIELD.getCode(), oTrackEvent3.event_time, str2);
            v8.d.k("EventPreprocessor", "validation failed count=" + i9);
        }
        if (arrayList4.isEmpty()) {
            dVar2.n();
            if (aVar != 0) {
                aVar.a(Collections.emptyList(), Collections.emptyList());
            }
            return new c(3, "all_invalid");
        }
        try {
            OTrackEvent oTrackEvent6 = ((r9.b) arrayList4.get(0)).f12792a;
            try {
                Context context = q8.a.f12648b;
                iVarF = context == null ? null : w.f(context);
            } catch (Throwable unused) {
            }
            if (iVarF != null) {
                Iterator it4 = arrayList4.iterator();
                arrayList2 = null;
                arrayList = null;
                while (true) {
                    if (!it4.hasNext()) {
                        z11 = false;
                        break;
                    }
                    r9.b bVar2 = (r9.b) it4.next();
                    try {
                        String strA = bVar2.a();
                        String strB = bVar2.b();
                        try {
                            OTrackEvent oTrackEvent7 = bVar2.f12792a;
                            h9.d dVarD = iVarF.d(strA, strB, oTrackEvent7 != null ? oTrackEvent7.event_id : null);
                            if (dVarD == null) {
                                c = 2;
                                b4 = -1;
                            } else {
                                c = 2;
                                b4 = dVarD.f9602h == 2 ? (byte) 1 : (byte) 0;
                            }
                        } catch (Throwable unused2) {
                        }
                    } catch (Throwable unused3) {
                        c = c4;
                    }
                    if (b4 < 0) {
                        z11 = true;
                        break;
                    }
                    if (b4 > 0) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(bVar2);
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(bVar2);
                    }
                    c4 = c;
                }
            } else {
                arrayList = arrayList4;
                z11 = false;
                arrayList2 = null;
            }
            if (z11) {
                arrayList = arrayList4;
                arrayList2 = null;
            }
            if (!u4.d.Q(q8.a.f12648b, "ff_core_rt_dual_worker", true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.addAll(arrayList2);
                    arrayList2 = null;
                }
            }
            boolean z12 = (arrayList2 == null || arrayList2.isEmpty()) ? false : true;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                com.oplus.drs.core.rt.b bVar3 = com.oplus.drs.core.rt.b.c;
                if (bVar3 != null) {
                    ArrayList arrayList5 = new ArrayList(arrayList2.size());
                    for (r9.b bVar4 : arrayList2) {
                        if (bVar4 != null && (oTrackEvent = bVar4.f12792a) != null) {
                            arrayList5.add(oTrackEvent);
                        }
                    }
                    if (!arrayList5.isEmpty()) {
                        bVar3.a(arrayList5);
                    }
                } else {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.addAll(arrayList2);
                    v8.d.k("EventPreprocessor", "RtIngestWorker not ready, fallback RT->NR, size=" + arrayList2.size());
                }
            }
            ArrayList<r9.b> arrayList6 = arrayList;
            if (arrayList6 != null && !arrayList6.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string);
                sb2.append(z12 ? "-nr" : "");
                String string2 = sb2.toString();
                if (z12) {
                    a8.d dVar3 = new a8.d();
                    for (r9.b bVar5 : arrayList6) {
                        dVar3.b(bVar5.a() != null ? bVar5.a() : oTrackEvent6.app_id, bVar5.c());
                    }
                    dVar = dVar3;
                } else {
                    dVar = dVar2;
                }
                r8.e.d().execute(new b(oTrackEvent6, arrayList6, string2, dVar, 0));
            }
            if (z12) {
                dVar2.n();
            }
            if (aVar != 0) {
                if (arrayList4.isEmpty()) {
                    arrayList3 = Collections.emptyList();
                } else {
                    arrayList3 = new ArrayList(arrayList4.size());
                    for (r9.b bVar6 : arrayList4) {
                        arrayList3.add(new p(string, bVar6 != null ? bVar6.d : null));
                    }
                }
                aVar.a(arrayList3, Collections.emptyList());
            }
            return new c(0, (String) null);
        } catch (Throwable th2) {
            v8.d.d(5, "EventPreprocessor", "classifyAndDispatch failed", th2);
            dVar2.e(arrayList4.size(), ValidationReason.OTHER.getCode(), oTrackEvent3.event_time, str2);
            dVar2.n();
            if (aVar != 0) {
                c(aVar, list, string, 601, "submit_failed");
            }
            return new c(1, "submit_failed");
        }
    }

    public static void c(r9.a aVar, List list, String str, int i9, String str2) {
        String strF;
        if (aVar == null) {
            return;
        }
        if (i9 == 0) {
            strF = "Success";
        } else if (i9 == 200) {
            strF = "Illegal calling package";
        } else if (i9 == 300) {
            strF = "Failed to assign sequence number";
        } else if (i9 == 400) {
            strF = "Dont have event rules";
        } else if (i9 != 500) {
            switch (i9) {
                case 100:
                    strF = "IPC request is null";
                    break;
                case 101:
                    strF = "Missing required parameter: AppId";
                    break;
                case 102:
                    strF = "Missing required parameter: AppKey";
                    break;
                case 103:
                    strF = "Missing required parameter: AppSecret";
                    break;
                case 104:
                    strF = "Missing required parameter: EventGroup";
                    break;
                case 105:
                    strF = "Missing required parameter: EventId";
                    break;
                case 106:
                    strF = "Missing required parameter: EventInfo";
                    break;
                case 107:
                    strF = "Missing required parameter: CallingPkg";
                    break;
                default:
                    switch (i9) {
                        case Constants.STATUS_EMPTY_RESPONSE /* 600 */:
                            strF = "Failed to save to db";
                            break;
                        case 601:
                            strF = "Ingest backpressure (server_busy)";
                            break;
                        case 602:
                            strF = "Ingest quota exceeded";
                            break;
                        default:
                            strF = androidx.view.e.f(i9, "Unknown error code: ");
                            break;
                    }
                    break;
            }
        } else {
            strF = "Failed to sampling hit";
        }
        String strE = dc.a.e(strF, ", reason=", str2);
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            OTrackEvent oTrackEvent = (OTrackEvent) it.next();
            arrayList.add(new p(i9, str, oTrackEvent != null ? oTrackEvent.uuid : null, strE));
        }
        aVar.a(Collections.emptyList(), arrayList);
    }
}
