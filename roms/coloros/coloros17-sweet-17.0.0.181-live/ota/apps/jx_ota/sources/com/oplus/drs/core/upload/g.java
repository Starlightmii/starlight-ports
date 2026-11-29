package com.oplus.drs.core.upload;

import a2.k;
import android.content.Context;
import android.text.TextUtils;
import com.google.gson.JsonSyntaxException;
import com.oplus.drs.core.db.service.i;
import com.oplus.drs.core.db.service.t;
import com.oplus.drs.core.ratelimit.QuotaType;
import com.oplus.drs.core.upload.executor.UploadOutcome$AppErrorType;
import com.oplus.drs.core.upload.executor.UploadOutcome$Type;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oppo.obus.common.configmetadata.core.entity.AreaConfig;
import com.oppo.obus.common.report.core.entity.v32.Message;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.reflect.w;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile g f7561f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f7562g = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f7563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f7564b;
    public final ea.b c;
    public final aa.g d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final aa.g f7565e;

    public g(Context context) {
        com.google.gson.b bVar = new com.google.gson.b();
        Context applicationContext = context.getApplicationContext();
        this.f7563a = w.x(applicationContext);
        i iVarF = w.f(applicationContext);
        this.f7564b = iVarF;
        this.c = x8.b.f13588h;
        this.d = new aa.g(iVarF, bVar);
        this.f7565e = new aa.g(new j8.b(), 12, x8.b.f13583a, false);
    }

    public static String a(int i9, int i10, String str, List list) {
        if (list == null || list.isEmpty()) {
            return str + ":" + i9 + ":" + i10 + ":empty";
        }
        h9.c cVar = (h9.c) list.get(0);
        h9.c cVar2 = (h9.c) list.get(list.size() - 1);
        return str + ":" + i9 + ":" + i10 + ":" + (cVar != null ? cVar.f9576a : -1L) + ":" + (cVar2 != null ? cVar2.f9576a : -1L) + ":" + list.size();
    }

    public static ArrayList c(ArrayList arrayList, boolean z10, boolean z11) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            h9.c cVar = (h9.c) it.next();
            if (cVar != null && cVar.f9592s == z10 && cVar.f9593t == z11) {
                arrayList2.add(Long.valueOf(cVar.f9576a));
            }
        }
        return arrayList2;
    }

    public static boolean f(h9.c cVar) {
        if (cVar == null || "149700".equals(cVar.f9582i) || cVar.f9577b != 0 || cVar.f9591r != 0) {
            return false;
        }
        int i9 = cVar.f9595v;
        return i9 == 1 || i9 == 2;
    }

    public static void g(String str, List list, int i9, int i10, String str2, int i11) {
        v8.d.i("DRS-Upload", String.format("%s detected, appId=%s, resultCode=%d, httpCode=%d, attempts=%d", str2, str, Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11)));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h9.c cVar = (h9.c) it.next();
            if (cVar != null) {
                v8.d.i("DRS-Upload", String.format("Upload record failed (%s), resultCode=%d, httpCode=%d, triplet=%s", str2, Integer.valueOf(i9), Integer.valueOf(i10), cVar.a()));
            }
        }
    }

    public static String j(h9.c cVar) {
        String str;
        if (cVar.f9592s) {
            str = "nr";
        } else {
            str = cVar.f9593t ? "legacy_rt" : "rt";
        }
        StringBuilder sbU = androidx.view.e.u(str, ":");
        sbU.append(cVar.f9576a);
        return sbU.toString();
    }

    public static ArrayList l(List list) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h9.c cVar = (h9.c) it.next();
            if (cVar == null || (str = cVar.f9583j) == null) {
                str = "";
            }
            List arrayList = (List) linkedHashMap.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(str, arrayList);
            }
            arrayList.add(cVar);
        }
        return new ArrayList(linkedHashMap.values());
    }

    /* JADX WARN: Code duplicated, block: B:177:0x01d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f9 A[Catch: JsonSyntaxException | JSONException -> 0x020e, TRY_LEAVE, TryCatch #2 {JsonSyntaxException | JSONException -> 0x020e, blocks: (B:77:0x01d3, B:79:0x01f9), top: B:177:0x01d3 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x01c0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x01f9, please report this as an issue */
    public final ta.d b(String str, List list) {
        String str2;
        String string;
        je.c cVar;
        je.c cVar2;
        fa.f fVarP;
        ArrayList arrayList;
        h9.a aVarB = this.f7564b.b(str, ((h9.c) list.get(0)).f9583j);
        String str3 = "DRS-Upload";
        if (aVarB == null) {
            v8.d.k("DRS-Upload", "Missing secret for appId: " + str);
            o9.e.U(1, 0, str, list, false);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                h9.c cVar3 = (h9.c) it.next();
                if (cVar3 != null) {
                    v8.d.k("DRS-Upload", "Upload record failed (missing secret), triplet=" + cVar3.a());
                }
            }
            return null;
        }
        String str4 = aVarB.c;
        if (str4 == null || str4.isEmpty()) {
            v8.d.k("DRS-Upload", "Empty secret key for appId: " + str);
            o9.e.U(1, 0, str, list, false);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                h9.c cVar4 = (h9.c) it2.next();
                if (cVar4 != null) {
                    v8.d.k("DRS-Upload", "Upload record failed (empty secret), triplet=" + cVar4.a());
                }
            }
            return null;
        }
        String strD = v8.i.d();
        long jCurrentTimeMillis = System.currentTimeMillis();
        aa.g gVar = this.d;
        gVar.getClass();
        b bVar = "149700".equals(str) ? (b) gVar.c : (b) gVar.f195b;
        switch (bVar.c) {
            case 0:
                if (list == null || list.isEmpty()) {
                    str2 = "DRS-Upload";
                } else {
                    Iterator it3 = list.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            h9.c cVar5 = (h9.c) it3.next();
                            if (cVar5 != null) {
                                str2 = str3;
                                long j2 = cVar5.c;
                                if (j2 > 0) {
                                    i iVar = bVar.f7547a;
                                    iVar.getClass();
                                    string = (String) i.h(new com.oplus.drs.core.db.service.g(iVar, j2));
                                    if (!TextUtils.isEmpty(string)) {
                                        if (!TextUtils.isEmpty(cVar5.f9578e)) {
                                            try {
                                                JSONObject jSONObject = new JSONObject(string);
                                                JSONObject jSONObject2 = new JSONObject(cVar5.f9578e);
                                                for (Iterator<String> itKeys = jSONObject2.keys(); itKeys.hasNext(); itKeys = itKeys) {
                                                    String next = itKeys.next();
                                                    jSONObject.put(next, jSONObject2.get(next));
                                                }
                                                string = jSONObject.toString();
                                            } catch (JSONException e3) {
                                                StringBuilder sbV = androidx.view.e.v("Failed to merge header template and little header for appId: ", str, ", headerIndex=");
                                                sbV.append(cVar5.c);
                                                v8.d.d(5, "DRS-Upload", sbV.toString(), e3);
                                                str3 = str2;
                                            }
                                        }
                                    }
                                }
                                str3 = str2;
                            }
                        } else {
                            str2 = str3;
                            Iterator it4 = list.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    h9.c cVar6 = (h9.c) it4.next();
                                    if (cVar6 != null && !TextUtils.isEmpty(cVar6.f9578e)) {
                                        string = cVar6.f9578e;
                                    }
                                }
                            }
                        }
                    }
                    if (string == null) {
                        try {
                            JSONObject jSONObject3 = new JSONObject(string);
                            jSONObject3.put("access", strD);
                            jSONObject3.put("post_time", jCurrentTimeMillis);
                            b.a(jSONObject3);
                            cVar = (je.c) bVar.f7548b.c(a.a.S(jSONObject3.toString()), je.c.class);
                            if (cVar == null) {
                                v8.d.i("DRS-Upload", "Failed to parse patched common header for appId: " + str);
                            }
                            cVar2 = cVar;
                        } catch (JsonSyntaxException | JSONException e10) {
                            v8.d.d(5, "DRS-Upload", "Failed to patch/parse common header for appId: " + str, e10);
                            cVar2 = null;
                        }
                    } else {
                        v8.d.i("DRS-Upload", "Failed to reconstruct header for appId: " + str);
                    }
                    cVar2 = null;
                }
                string = null;
                if (string == null) {
                    JSONObject jSONObject4 = new JSONObject(string);
                    jSONObject4.put("access", strD);
                    jSONObject4.put("post_time", jCurrentTimeMillis);
                    b.a(jSONObject4);
                    cVar = (je.c) bVar.f7548b.c(a.a.S(jSONObject4.toString()), je.c.class);
                    if (cVar == null) {
                        v8.d.i("DRS-Upload", "Failed to parse patched common header for appId: " + str);
                    }
                    cVar2 = cVar;
                } else {
                    v8.d.i("DRS-Upload", "Failed to reconstruct header for appId: " + str);
                }
                cVar2 = null;
                break;
            default:
                i iVar2 = bVar.f7547a;
                iVar2.getClass();
                String str5 = (String) i.h(new com.oplus.drs.core.db.service.f(iVar2, 1));
                cVar2 = null;
                if (str5 == null) {
                    v8.d.i("DRS-Upload", "Failed to get latest header template for reconciliation appId: " + str);
                } else {
                    try {
                        JSONObject jSONObject5 = new JSONObject(str5);
                        jSONObject5.put("access", strD);
                        jSONObject5.put("post_time", jCurrentTimeMillis);
                        jSONObject5.put(ClientDataEntity.COL_APP_ID, "149700");
                        je.c cVar7 = (je.c) bVar.f7548b.c(a.a.S(jSONObject5.toString()), je.c.class);
                        if (cVar7 == null) {
                            v8.d.i("DRS-Upload", "Failed to parse patched reconciliation common header for appId: " + str);
                        }
                        cVar2 = cVar7;
                    } catch (JsonSyntaxException | JSONException e11) {
                        v8.d.d(5, "DRS-Upload", "Failed to patch/parse reconciliation common header for appId: " + str, e11);
                    }
                }
                str2 = "DRS-Upload";
                break;
        }
        if (cVar2 == null) {
            Iterator it5 = list.iterator();
            while (it5.hasNext()) {
                h9.c cVar8 = (h9.c) it5.next();
                if (cVar8 != null) {
                    v8.d.k(str2, "Upload record failed (build header), triplet=" + cVar8.a());
                }
            }
            return null;
        }
        String str6 = str2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        Iterator it6 = list.iterator();
        while (it6.hasNext()) {
            h9.c cVar9 = (h9.c) it6.next();
            try {
                arrayList2.add(bVar.b(str, cVar9, str4));
                arrayList6.add(cVar9);
                if (cVar9.f9592s) {
                    arrayList = arrayList6;
                    arrayList5.add(Long.valueOf(cVar9.f9576a));
                } else {
                    arrayList = arrayList6;
                    if (cVar9.f9593t) {
                        arrayList4.add(Long.valueOf(cVar9.f9576a));
                    } else {
                        arrayList3.add(Long.valueOf(cVar9.f9576a));
                    }
                }
                arrayList6 = arrayList;
            } catch (CorruptedRecordException e12) {
                ArrayList arrayList7 = arrayList6;
                Iterator it7 = it6;
                b bVar2 = bVar;
                ArrayList arrayList8 = arrayList5;
                v8.d.d(5, str6, androidx.view.e.n(new StringBuilder("Decrypt/Parse error for recordId: "), cVar9.f9576a, ". Deleting corrupted record."), e12);
                v8.d.d(5, str6, "evictCorruptedRecord, triplet=" + cVar9.a() + ", id=" + cVar9.f9576a, e12);
                String str7 = cVar9.f9582i;
                if (str7 != null && !str7.isEmpty() && (fVarP = s4.a.p()) != null && fVarP.o(str7)) {
                    fVarP.i(1, cVar9.f9590q, cVar9.f9582i, "DATA_CORRUPTED");
                }
                ArrayList arrayList9 = new ArrayList();
                arrayList9.add(Long.valueOf(cVar9.f9576a));
                boolean z10 = cVar9.f9592s;
                t tVar = this.f7563a;
                if (z10) {
                    tVar.getClass();
                    if (!arrayList9.isEmpty()) {
                        try {
                            tVar.c.h(arrayList9);
                        } catch (Exception e13) {
                            v8.d.d(5, "IngestRepository", "deleteNrByIdsDirect failed", e13);
                        }
                    }
                } else if (cVar9.f9593t) {
                    sc.c cVar10 = tVar.f7473b;
                    if (cVar10 != null && !arrayList9.isEmpty()) {
                        try {
                            cVar10.k(arrayList9);
                        } catch (Exception e14) {
                            v8.d.d(5, "IngestRepository", "deleteLegacyRtByIdsDirect failed", e14);
                        }
                    }
                } else {
                    tVar.getClass();
                    if (!arrayList9.isEmpty()) {
                        try {
                            tVar.f7472a.k(arrayList9);
                        } catch (Exception e15) {
                            v8.d.d(5, "IngestRepository", "deleteRtByIdsDirect failed", e15);
                        }
                    }
                }
                aVarB = aVarB;
                arrayList6 = arrayList7;
                it6 = it7;
                arrayList5 = arrayList8;
                bVar = bVar2;
            }
        }
        ArrayList arrayList10 = arrayList5;
        ArrayList arrayList11 = arrayList6;
        h9.a aVar = aVarB;
        if (!arrayList2.isEmpty()) {
            Message message = new Message();
            message.setCommonHead(cVar2);
            message.setDatas(arrayList2);
            if (o9.e.z(str)) {
                message.setClientConf(x8.b.c.f(str));
            }
            return new ta.d(aVar, message, arrayList3, arrayList4, arrayList10, arrayList11);
        }
        Iterator it8 = list.iterator();
        while (it8.hasNext()) {
            h9.c cVar11 = (h9.c) it8.next();
            if (cVar11 != null) {
                v8.d.k(str6, "Upload record failed (build body), triplet=" + cVar11.a());
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:3:0x0001, B:6:0x0019, B:9:0x0023, B:12:0x002a, B:15:0x0032, B:17:0x0038, B:19:0x003c, B:22:0x0043, B:25:0x0048, B:26:0x004d, B:28:0x0053, B:31:0x005d, B:34:0x0064), top: B:39:0x0001, inners: #1, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0038 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:3:0x0001, B:6:0x0019, B:9:0x0023, B:12:0x002a, B:15:0x0032, B:17:0x0038, B:19:0x003c, B:22:0x0043, B:25:0x0048, B:26:0x004d, B:28:0x0053, B:31:0x005d, B:34:0x0064), top: B:39:0x0001, inners: #1, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x004d A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:3:0x0001, B:6:0x0019, B:9:0x0023, B:12:0x002a, B:15:0x0032, B:17:0x0038, B:19:0x003c, B:22:0x0043, B:25:0x0048, B:26:0x004d, B:28:0x0053, B:31:0x005d, B:34:0x0064), top: B:39:0x0001, inners: #1, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0053 A[Catch: all -> 0x0030, TRY_LEAVE, TryCatch #0 {all -> 0x0030, blocks: (B:3:0x0001, B:6:0x0019, B:9:0x0023, B:12:0x002a, B:15:0x0032, B:17:0x0038, B:19:0x003c, B:22:0x0043, B:25:0x0048, B:26:0x004d, B:28:0x0053, B:31:0x005d, B:34:0x0064), top: B:39:0x0001, inners: #1, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x005d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void d(String str, ArrayList arrayList) {
        sc.c cVar;
        try {
            ArrayList arrayListC = c(arrayList, false, false);
            ArrayList arrayListC2 = c(arrayList, false, true);
            ArrayList arrayListC3 = c(arrayList, true, false);
            boolean zIsEmpty = arrayListC.isEmpty();
            t tVar = this.f7563a;
            if (!zIsEmpty) {
                tVar.getClass();
                if (!arrayListC.isEmpty()) {
                    try {
                        tVar.f7472a.k(arrayListC);
                    } catch (Exception e3) {
                        v8.d.d(5, "IngestRepository", "deleteRtByIdsDirect failed", e3);
                    }
                    if (!arrayListC2.isEmpty()) {
                        if (!arrayListC3.isEmpty()) {
                            tVar.getClass();
                            if (!arrayListC3.isEmpty()) {
                                tVar.c.h(arrayListC3);
                            }
                        }
                    } else if (!arrayListC3.isEmpty()) {
                        tVar.getClass();
                        if (!arrayListC3.isEmpty()) {
                            tVar.c.h(arrayListC3);
                        }
                    }
                } else if (!arrayListC2.isEmpty() && (cVar = tVar.f7473b) != null && !arrayListC2.isEmpty()) {
                    try {
                        cVar.k(arrayListC2);
                    } catch (Exception e10) {
                        v8.d.d(5, "IngestRepository", "deleteLegacyRtByIdsDirect failed", e10);
                    }
                    if (!arrayListC3.isEmpty()) {
                        tVar.getClass();
                        if (!arrayListC3.isEmpty()) {
                            tVar.c.h(arrayListC3);
                        }
                    }
                } else if (!arrayListC3.isEmpty()) {
                    tVar.getClass();
                    if (!arrayListC3.isEmpty()) {
                        try {
                            tVar.c.h(arrayListC3);
                        } catch (Exception e11) {
                            v8.d.d(5, "IngestRepository", "deleteNrByIdsDirect failed", e11);
                        }
                    }
                }
            } else if (!arrayListC2.isEmpty()) {
                if (!arrayListC3.isEmpty()) {
                    tVar.getClass();
                    if (!arrayListC3.isEmpty()) {
                        tVar.c.h(arrayListC3);
                    }
                }
            } else if (!arrayListC3.isEmpty()) {
                tVar.getClass();
                if (!arrayListC3.isEmpty()) {
                    tVar.c.h(arrayListC3);
                }
            }
        } catch (Throwable th) {
            StringBuilder sbV = androidx.view.e.v("delete uploaded records failed (ignored), appId=", str, ", batchSize=");
            sbV.append(arrayList.size());
            sbV.append(", err=");
            sbV.append(th);
            v8.d.k("DRS-Upload", sbV.toString());
        }
        r8.e.g(new k(new a5.e(str, 9, arrayList, false), 23));
    }

    public final void e(String str, la.d dVar, ta.d dVar2, List list, int i9, String str2) {
        int i10;
        String str3;
        int i11;
        ArrayList arrayList;
        ArrayList arrayListC;
        int i12 = dVar.f11430b;
        int i13 = dVar.c;
        if (!dVar.c()) {
            this.f7563a.l(list);
            f fVar = f7562g;
            synchronized (fVar) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    e eVar = (e) fVar.f7560a.get(str2);
                    if (eVar == null || jCurrentTimeMillis - eVar.f7556b > 7200000) {
                        eVar = new e();
                        eVar.f7555a = 0;
                    }
                    i10 = eVar.f7555a;
                    eVar.f7555a = i10 + 1;
                    eVar.f7556b = jCurrentTimeMillis;
                    fVar.f7560a.put(str2, eVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
            o9.e.U(i12 > 0 ? i12 : 4, i10, str, list, dVar.f11435i);
            if (dVar.f11429a != UploadOutcome$Type.APP_ERROR) {
                g(str, list, i12, i13, "ENV_ERROR", i9);
                return;
            }
            UploadOutcome$AppErrorType uploadOutcome$AppErrorType = dVar.f11433g;
            if (uploadOutcome$AppErrorType != null) {
                str3 = "APP_ERROR (" + uploadOutcome$AppErrorType + ")";
            } else {
                str3 = "APP_ERROR";
            }
            g(str, list, i12, i13, str3, i9);
            return;
        }
        f fVar2 = f7562g;
        synchronized (fVar2) {
            e eVar2 = (e) fVar2.f7560a.get(str2);
            i11 = (eVar2 != null && System.currentTimeMillis() - eVar2.f7556b <= 7200000) ? eVar2.f7555a : 0;
        }
        synchronized (fVar2) {
            fVar2.f7560a.remove(str2);
        }
        AreaConfig areaConfig = dVar.f11431e;
        if (areaConfig != null) {
            x8.b.c.p(areaConfig);
        }
        t tVar = this.f7563a;
        StringBuilder sbV = androidx.view.e.v("Upload success, appId=", str, ", items=");
        Message message = (Message) dVar2.c;
        ArrayList arrayList2 = (ArrayList) dVar2.d;
        sbV.append(message.getDatas().size());
        sbV.append(", retryCount=");
        sbV.append(i11);
        v8.d.j("DRS-Upload", sbV.toString());
        if (list != null && !list.isEmpty()) {
            h9.c cVar = (h9.c) list.get(0);
            StringBuilder sbV2 = androidx.view.e.v("handleUploadSuccess, appId=", str, ", size=");
            sbV2.append(list.size());
            sbV2.append(", firstTriplet=");
            sbV2.append(cVar.a());
            v8.d.j("DRS-Upload", sbV2.toString());
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h9.c cVar2 = (h9.c) it.next();
            if (cVar2 != null) {
                StringBuilder sb2 = new StringBuilder("Upload record success, uuid=");
                String str4 = cVar2.f9581h;
                if (str4 == null) {
                    str4 = "-";
                }
                sb2.append(str4);
                sb2.append(", triplet=");
                sb2.append(cVar2.a());
                sb2.append(", uploadType=");
                sb2.append(cVar2.f9589p);
                sb2.append(", eventTime=");
                sb2.append(cVar2.f9590q);
                v8.d.j("DRS-Upload", sb2.toString());
            }
        }
        try {
            long j2 = 0;
            if (!list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    h9.c cVar3 = (h9.c) it2.next();
                    if (cVar3 != null) {
                        j2 += (long) cVar3.x;
                    }
                }
            }
            this.c.n(str, j2, QuotaType.UPLOAD);
        } catch (Throwable th2) {
            v8.d.d(5, "DRS-Upload", "recordUploadUsage failed (ignored), appId=" + str, th2);
        }
        System.currentTimeMillis();
        try {
            arrayList = tVar.h(arrayList2);
        } catch (Throwable th3) {
            v8.d.d(5, "DRS-Upload", "markUploadSuccessPending failed (fallback to successRecords), appId=" + str, th3);
            arrayList = new ArrayList(arrayList2);
        }
        ArrayList arrayList3 = arrayList;
        try {
            arrayListC = tVar.c(arrayList3);
        } catch (Throwable th4) {
            v8.d.d(5, "DRS-Upload", "filterNewUploadSuccessRecords failed (fallback to all pending), appId=" + str, th4);
            arrayListC = arrayList3;
        }
        try {
            o9.e.W(i11, str, arrayListC);
        } catch (Throwable th5) {
            v8.d.d(5, "DRS-Upload", "recordUploadSuccess failed (ignored), appId=" + str, th5);
        }
        try {
            ka.c.d(str, arrayListC);
        } catch (Throwable th6) {
            v8.d.d(5, "DRS-Upload", "BizTrackStatsRecorder.recordUploadedAsync failed (ignored), appId=" + str, th6);
        }
        try {
            k(list, arrayList3);
        } catch (Throwable th7) {
            v8.d.d(5, "DRS-Upload", "releaseRecordsNotInSuccessSet failed (ignored), appId=" + str, th7);
        }
        try {
            d(str, arrayList3);
        } catch (Throwable th8) {
            v8.d.d(5, "DRS-Upload", "dispatchPostUploadCleanup failed (ignored), appId=" + str, th8);
        }
    }

    public final la.d h(int i9, int i10, String str, List list) {
        v8.d.j("DRS-Upload", String.format("Start HIGH_PRIORITY batch: appId=%s, eventCode=%d, domainType=%d, count=%d, firstTriplet=%s", str, Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(list.size()), ((h9.c) list.get(0)).a()));
        o9.e.V(list);
        o9.e.T(list);
        ta.d dVarB = b(str, list);
        if (dVarB == null) {
            this.f7563a.l(list);
            return la.d.a();
        }
        la.c cVar = new la.c(i10, 0, str, list);
        cVar.f11423g = true;
        cVar.f11424h = i9;
        cVar.f11426j = (Message) dVarB.c;
        cVar.f11427k = (h9.a) dVarB.f13188b;
        String strA = a(i10, i9, str, list);
        System.currentTimeMillis();
        la.d dVarF = this.f7565e.f(cVar);
        e(str, dVarF, dVarB, list, cVar.f11425i.size(), strA);
        return dVarF;
    }

    public final la.d i(String str, int i9, List list) {
        boolean z10;
        v8.d.j("DRS-Upload", String.format("Start batch: appId=%s, type=%d, count=%d, firstTriplet=%s", str, Integer.valueOf(i9), Integer.valueOf(list.size()), ((h9.c) list.get(0)).a()));
        o9.e.V(list);
        o9.e.T(list);
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = true;
                    break;
                }
                if (!f((h9.c) it.next())) {
                    z10 = false;
                    break;
                }
            }
        } else {
            z10 = false;
            break;
        }
        ta.d dVarB = b(str, list);
        if (dVarB == null) {
            this.f7563a.l(list);
            return la.d.a();
        }
        la.c cVar = new la.c(i9, 0, str, list);
        cVar.f11426j = (Message) dVarB.c;
        cVar.f11427k = (h9.a) dVarB.f13188b;
        cVar.f11421e = z10;
        if (!list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((h9.c) it2.next()).f9595v != 5) {
                }
            }
            cVar.f11422f = "pageVisit";
        }
        String strA = a(i9, 0, str, list);
        System.currentTimeMillis();
        la.d dVarF = this.f7565e.f(cVar);
        e(str, dVarF, dVarB, list, cVar.f11425i.size(), strA);
        return dVarF;
    }

    public final void k(List list, ArrayList arrayList) {
        if (list == null || list.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            h9.c cVar = (h9.c) it.next();
            if (cVar != null) {
                hashSet.add(j(cVar));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            h9.c cVar2 = (h9.c) it2.next();
            if (cVar2 != null && !hashSet.contains(j(cVar2))) {
                arrayList2.add(cVar2);
            }
        }
        this.f7563a.l(arrayList2);
    }
}
