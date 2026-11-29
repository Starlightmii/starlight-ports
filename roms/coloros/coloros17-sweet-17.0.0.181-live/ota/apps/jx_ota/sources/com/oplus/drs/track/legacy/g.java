package com.oplus.drs.track.legacy;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.heytap.msp.okipc.Constants;
import com.oplus.drs.core.upload.executor.UploadOutcome$Type;
import com.oplus.drs.core.upload.gate.h;
import com.oplus.drs.core.upload.gate.n;
import com.oplus.drs.core.upload.upload.ChannelType;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import v8.i;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h9.a f7863b;
    public final j8.c c;
    public final n d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final nd.b f7864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final aa.g f7865f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile ScheduledFuture f7868i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f7866g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f7867h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile long f7869j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicBoolean f7870k = new AtomicBoolean(false);

    public g(Context context, String str, String str2, String str3, h9.a aVar) {
        Context applicationContext = context.getApplicationContext();
        this.f7862a = str2;
        this.f7863b = aVar;
        this.c = s4.a.m(applicationContext, str, str2, str3);
        this.d = n.d(applicationContext);
        this.f7864e = new nd.b(applicationContext);
        this.f7865f = new aa.g(new j8.b(), 12, x8.b.f13583a, false);
    }

    public final void a(String str, boolean z10) {
        boolean zA;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f7867h) {
            com.oplus.drs.rom.sdk.comm.log.c.b("LegacyDrainManager", "drainOnce: skipped (finished), reason=%s", str);
            return;
        }
        if (!this.f7870k.compareAndSet(false, true)) {
            com.oplus.drs.rom.sdk.comm.log.c.b("LegacyDrainManager", "drainOnce: skipped (already draining), reason=%s", str);
            return;
        }
        try {
            nd.b bVar = this.f7864e;
            if (bVar != null) {
                String str2 = this.f7862a;
                synchronized (bVar) {
                    zA = bVar.i(str2).a();
                }
                if (zA) {
                    com.oplus.drs.rom.sdk.comm.log.c.g("LegacyDrainManager", "drainOnce: skipped by appId blocklist, appId=%s", null, this.f7862a);
                    this.f7870k.set(false);
                    return;
                }
            }
            n nVar = this.d;
            if (nVar != null) {
                h hVarC = nVar.c(ChannelType.NON_REALTIME);
                if (!hVarC.f7597a) {
                    com.oplus.drs.rom.sdk.comm.log.c.b("LegacyDrainManager", "drainOnce: skipped by gate=%s, reason=%s", hVarC.c, str);
                    this.f7870k.set(false);
                    return;
                } else if (z10) {
                    long j2 = jCurrentTimeMillis - this.f7869j;
                    if (j2 < 30000) {
                        com.oplus.drs.rom.sdk.comm.log.c.b("LegacyDrainManager", "drainOnce: skipped by event cooldown, since=%s ms, reason=%s", String.valueOf(j2), str);
                        this.f7870k.set(false);
                        return;
                    }
                    this.f7869j = jCurrentTimeMillis;
                }
            }
            r8.e.j().execute(new e(this, jCurrentTimeMillis));
        } catch (Throwable th) {
            this.f7870k.set(false);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:127:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:180:0x03fb  */
    public final boolean b(ArrayList arrayList, LegacyDrainManager$TableType legacyDrainManager$TableType, long j2, boolean z10) {
        h9.a aVar;
        long j3;
        aa.g gVar;
        h9.a aVar2;
        String str;
        String str2;
        UploadOutcome$Type uploadOutcome$Type;
        aa.g gVar2;
        h9.a aVar3;
        UploadOutcome$Type uploadOutcome$Type2;
        aa.g gVar3;
        Iterator it;
        h9.a aVar4;
        String str3;
        ArrayList arrayList2;
        String str4;
        long j4 = j2;
        if (arrayList.isEmpty()) {
            com.oplus.drs.rom.sdk.comm.log.c.b("LegacyDrainManager", "drainRows: no rows for tableType=%s", String.valueOf(legacyDrainManager$TableType));
            return true;
        }
        String strValueOf = String.valueOf(legacyDrainManager$TableType);
        Integer numValueOf = Integer.valueOf(arrayList.size());
        String str5 = this.f7862a;
        com.oplus.drs.rom.sdk.comm.log.c.e("LegacyDrainManager", "drainRows: tableType=%s, rowCount=%d, appId=%s", strValueOf, numValueOf, str5);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String strD = z10 ? "WIFI" : i.d();
        Iterator it2 = arrayList.iterator();
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (true) {
            boolean zHasNext = it2.hasNext();
            aVar = this.f7863b;
            if (!zHasNext) {
                break;
            }
            Object next = it2.next();
            if (next instanceof Object[]) {
                Object[] objArr = (Object[]) next;
                Iterator it3 = it2;
                if (objArr.length < 4) {
                    i9++;
                    it2 = it3;
                } else {
                    Long l4 = (Long) objArr[0];
                    long jLongValue = l4.longValue();
                    String str6 = (String) objArr[1];
                    String str7 = str5;
                    Long l10 = (Long) objArr[2];
                    long jLongValue2 = l10.longValue();
                    String str8 = strD;
                    Integer num = (Integer) objArr[3];
                    int iIntValue = num.intValue();
                    if (jLongValue2 <= 0) {
                        arrayList3.add(l4);
                        i10++;
                        com.oplus.drs.rom.sdk.comm.log.c.b("LegacyDrainManager", "drainRows: abnormal eventTime=%d, id=%d, delete directly", l10, l4);
                    } else if (j4 - jLongValue2 > 604800000) {
                        arrayList3.add(l4);
                        i11++;
                    } else {
                        if (TextUtils.isEmpty(str6) || aVar == null || TextUtils.isEmpty(aVar.c)) {
                            arrayList2 = arrayList3;
                            i12++;
                            com.oplus.drs.rom.sdk.comm.log.c.g("LegacyDrainManager", "drainRows: skip by empty data or appSecret, id=%d, dataEmpty=%b, secretNull=%b", null, l4, Boolean.valueOf(TextUtils.isEmpty(str6)), Boolean.valueOf(aVar == null || TextUtils.isEmpty(aVar.c)));
                        } else {
                            String str9 = aVar.c;
                            if (str6 == null || str6.isEmpty()) {
                                str4 = null;
                            } else {
                                if (str9 == null || str9.isEmpty()) {
                                    v8.d.k("LegacyTrackDecryptor", "decryptIfSupported: appSecret is empty, skip decrypt");
                                } else if (iIntValue != 1) {
                                    v8.d.j("LegacyTrackDecryptor", "decryptIfSupported: unsupported encryptType=" + iIntValue + ", only type=1 will be decrypted");
                                } else {
                                    try {
                                        byte[] bArrDecode = Base64.decode(str6, 2);
                                        if (bArrDecode == null || bArrDecode.length <= 16) {
                                            StringBuilder sb2 = new StringBuilder("decryptIfSupported: packed data too short, len=");
                                            sb2.append(bArrDecode == null ? 0 : bArrDecode.length);
                                            v8.d.k("LegacyTrackDecryptor", sb2.toString());
                                        } else {
                                            byte[] bArrA = j9.a.a(str9, bArrDecode);
                                            if (bArrA.length != 0) {
                                                str4 = new String(bArrA, StandardCharsets.UTF_8);
                                            }
                                        }
                                    } catch (Exception e3) {
                                        v8.d.d(5, "LegacyTrackDecryptor", "decryptIfSupported: decrypt error", e3);
                                    }
                                }
                                str4 = null;
                            }
                            if (str4 == null) {
                                i13++;
                                com.oplus.drs.rom.sdk.comm.log.c.b("LegacyDrainManager", "drainRows: decrypt failed or unsupported encryptType=%d, id=%d", num, l4);
                            } else {
                                try {
                                    JSONObject jSONObject = new JSONObject(str4);
                                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("head");
                                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(Constants.BODY);
                                    if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject2 == null) {
                                        arrayList2 = arrayList3;
                                        i14++;
                                        com.oplus.drs.rom.sdk.comm.log.c.g("LegacyDrainManager", "drainRows: head or body is null, id=%d", null, l4);
                                    } else {
                                        String strOptString = jSONObjectOptJSONObject.optString("$app_id", null);
                                        String strOptString2 = jSONObjectOptJSONObject2.optString("$event_group", null);
                                        String strOptString3 = jSONObjectOptJSONObject2.optString("$event_id", null);
                                        h9.d dVarC = (x8.b.c == null || TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3)) ? null : x8.b.c.f2632l.c(strOptString, strOptString2, strOptString3);
                                        if (dVarC == null || dVarC.f9603i == 0) {
                                            try {
                                                arrayList2 = arrayList3;
                                                try {
                                                    q9.b bVar = new q9.b(jLongValue, jSONObjectOptJSONObject, jSONObjectOptJSONObject2, q9.c.c(jSONObjectOptJSONObject), dVarC, (int) (((double) (jSONObjectOptJSONObject2.toString().length() + jSONObjectOptJSONObject.toString().length())) * 1.5d));
                                                    if (dVarC != null) {
                                                        arrayList4.add(bVar);
                                                        i16++;
                                                    } else {
                                                        arrayList5.add(bVar);
                                                        i17++;
                                                    }
                                                } catch (Exception e10) {
                                                    e = e10;
                                                    i14++;
                                                    com.oplus.drs.rom.sdk.comm.log.c.g("LegacyDrainManager", "drainRows: parse error, tableType=%s, id=%d", e, String.valueOf(legacyDrainManager$TableType), l4);
                                                }
                                            } catch (Exception e11) {
                                                e = e11;
                                                arrayList2 = arrayList3;
                                                i14++;
                                                com.oplus.drs.rom.sdk.comm.log.c.g("LegacyDrainManager", "drainRows: parse error, tableType=%s, id=%d", e, String.valueOf(legacyDrainManager$TableType), l4);
                                                arrayList3 = arrayList2;
                                                it2 = it3;
                                                str5 = str7;
                                                strD = str8;
                                                j4 = j2;
                                            }
                                        } else {
                                            arrayList3.add(l4);
                                            i15++;
                                        }
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                }
                            }
                            j4 = j2;
                        }
                        arrayList3 = arrayList2;
                        it2 = it3;
                        str5 = str7;
                        strD = str8;
                        j4 = j2;
                    }
                    it2 = it3;
                    str5 = str7;
                    strD = str8;
                }
            } else {
                i9++;
            }
        }
        ArrayList arrayList6 = arrayList3;
        String str10 = str5;
        String str11 = strD;
        com.oplus.drs.rom.sdk.comm.log.c.e("LegacyDrainManager", "drainRows: tableType=%s, SUMMARY: total=%d, skipInvalid=%d, delAbnormalTime=%d, delTtl=%d, skipEmptyData=%d, skipDecryptFail=%d, skipParseFail=%d, delDisabledRule=%d, withRule=%d, withoutRule=%d", String.valueOf(legacyDrainManager$TableType), Integer.valueOf(arrayList.size()), Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i16), Integer.valueOf(i17));
        boolean zIsEmpty = arrayList4.isEmpty();
        aa.g gVar4 = this.f7865f;
        if (zIsEmpty) {
            j3 = j2;
            gVar = gVar4;
            aVar2 = aVar;
            str = str10;
            str2 = str11;
        } else {
            if (x8.b.f13583a == null) {
                com.oplus.drs.rom.sdk.comm.log.c.g("LegacyDrainManager", "uploadBatchWithRule: uploadService is null", null, new Object[0]);
                uploadOutcome$Type2 = UploadOutcome$Type.ENV_ERROR;
                j3 = j2;
                gVar = gVar4;
                aVar2 = aVar;
                str = str10;
                str2 = str11;
            } else {
                j3 = j2;
                str2 = str11;
                List listA = q9.c.a(arrayList4, str2, j3);
                com.oplus.drs.rom.sdk.comm.log.c.e("LegacyDrainManager", "uploadBatchWithRule: tableType=%s, records=%d, batches=%d", String.valueOf(legacyDrainManager$TableType), Integer.valueOf(arrayList4.size()), Integer.valueOf(listA.size()));
                UploadOutcome$Type uploadOutcome$Type3 = UploadOutcome$Type.SUCCESS;
                Iterator it4 = listA.iterator();
                uploadOutcome$Type2 = uploadOutcome$Type3;
                while (it4.hasNext()) {
                    q9.a aVar5 = (q9.a) it4.next();
                    if (aVar5.f12650b != null) {
                        ArrayList arrayList7 = aVar5.c;
                        if (arrayList7.isEmpty()) {
                            gVar3 = gVar4;
                            it = it4;
                            aVar4 = aVar;
                            str3 = str10;
                        } else {
                            try {
                                str3 = str10;
                                try {
                                    la.c cVar = new la.c(str3);
                                    cVar.f11426j = aVar5.f12650b;
                                    cVar.f11427k = aVar;
                                    cVar.d = 1;
                                    la.d dVarF = gVar4.f(cVar);
                                    UploadOutcome$Type uploadOutcome$Type4 = dVarF.f11429a;
                                    it = it4;
                                    try {
                                        gVar3 = gVar4;
                                        try {
                                            aVar4 = aVar;
                                            try {
                                                com.oplus.drs.rom.sdk.comm.log.c.e("LegacyDrainManager", "uploadBatchWithRule: tableType=%s, batchSize=%d, outcome=%s, httpCode=%d", String.valueOf(legacyDrainManager$TableType), Integer.valueOf(arrayList7.size()), String.valueOf(uploadOutcome$Type4), Integer.valueOf(dVarF.c));
                                                if (dVarF.c()) {
                                                    arrayList6.addAll(arrayList7);
                                                } else {
                                                    UploadOutcome$Type uploadOutcome$Type5 = UploadOutcome$Type.ENV_ERROR;
                                                    if (uploadOutcome$Type4 == uploadOutcome$Type5 || (uploadOutcome$Type2 != uploadOutcome$Type5 && uploadOutcome$Type4 == (uploadOutcome$Type5 = UploadOutcome$Type.APP_ERROR))) {
                                                        uploadOutcome$Type2 = uploadOutcome$Type5;
                                                    }
                                                }
                                            } catch (Exception e13) {
                                                e = e13;
                                                com.oplus.drs.rom.sdk.comm.log.c.g("LegacyDrainManager", "uploadBatchWithRule: upload error, tableType=%s", e, String.valueOf(legacyDrainManager$TableType));
                                                uploadOutcome$Type2 = UploadOutcome$Type.ENV_ERROR;
                                            }
                                        } catch (Exception e14) {
                                            e = e14;
                                            aVar4 = aVar;
                                            com.oplus.drs.rom.sdk.comm.log.c.g("LegacyDrainManager", "uploadBatchWithRule: upload error, tableType=%s", e, String.valueOf(legacyDrainManager$TableType));
                                            uploadOutcome$Type2 = UploadOutcome$Type.ENV_ERROR;
                                            it4 = it;
                                            str10 = str3;
                                            gVar4 = gVar3;
                                            aVar = aVar4;
                                        }
                                    } catch (Exception e15) {
                                        e = e15;
                                        gVar3 = gVar4;
                                    }
                                } catch (Exception e16) {
                                    e = e16;
                                    gVar3 = gVar4;
                                    it = it4;
                                }
                            } catch (Exception e17) {
                                e = e17;
                                gVar3 = gVar4;
                                it = it4;
                                aVar4 = aVar;
                                str3 = str10;
                            }
                        }
                    } else {
                        gVar3 = gVar4;
                        it = it4;
                        aVar4 = aVar;
                        str3 = str10;
                    }
                    it4 = it;
                    str10 = str3;
                    gVar4 = gVar3;
                    aVar = aVar4;
                }
                gVar = gVar4;
                aVar2 = aVar;
                str = str10;
            }
            if (uploadOutcome$Type2 == UploadOutcome$Type.ENV_ERROR) {
                return false;
            }
        }
        if (!arrayList5.isEmpty()) {
            if (x8.b.f13583a == null) {
                com.oplus.drs.rom.sdk.comm.log.c.g("LegacyDrainManager", "uploadBatchWithoutRule: uploadService is null", null, new Object[0]);
                uploadOutcome$Type = UploadOutcome$Type.ENV_ERROR;
            } else {
                List<q9.a> listA2 = q9.c.a(arrayList5, str2, j3);
                com.oplus.drs.rom.sdk.comm.log.c.e("LegacyDrainManager", "uploadBatchWithoutRule: tableType=%s, records=%d, batches=%d", String.valueOf(legacyDrainManager$TableType), Integer.valueOf(arrayList5.size()), Integer.valueOf(listA2.size()));
                UploadOutcome$Type uploadOutcome$Type6 = UploadOutcome$Type.SUCCESS;
                uploadOutcome$Type = uploadOutcome$Type6;
                for (q9.a aVar6 : listA2) {
                    if (aVar6.f12649a != null) {
                        ArrayList arrayList8 = aVar6.c;
                        if (arrayList8.isEmpty()) {
                            gVar2 = gVar;
                            aVar3 = aVar2;
                        } else {
                            try {
                                la.c cVar2 = new la.c(str);
                                cVar2.f11426j = aVar6.f12649a;
                                aVar3 = aVar2;
                                try {
                                    cVar2.f11427k = aVar3;
                                    cVar2.d = 1;
                                    cVar2.f11421e = true;
                                    gVar2 = gVar;
                                    try {
                                        la.d dVarF2 = gVar2.f(cVar2);
                                        UploadOutcome$Type uploadOutcome$Type7 = dVarF2.f11429a;
                                        com.oplus.drs.rom.sdk.comm.log.c.e("LegacyDrainManager", "uploadBatchWithoutRule: tableType=%s, batchSize=%d, outcome=%s, httpCode=%d", String.valueOf(legacyDrainManager$TableType), Integer.valueOf(arrayList8.size()), String.valueOf(uploadOutcome$Type7), Integer.valueOf(dVarF2.c));
                                        if (dVarF2.c()) {
                                            arrayList6.addAll(arrayList8);
                                        } else {
                                            UploadOutcome$Type uploadOutcome$Type8 = UploadOutcome$Type.ENV_ERROR;
                                            if (uploadOutcome$Type7 == uploadOutcome$Type8 || (uploadOutcome$Type != uploadOutcome$Type8 && uploadOutcome$Type7 == (uploadOutcome$Type8 = UploadOutcome$Type.APP_ERROR))) {
                                                uploadOutcome$Type = uploadOutcome$Type8;
                                            }
                                        }
                                    } catch (Exception e18) {
                                        e = e18;
                                        com.oplus.drs.rom.sdk.comm.log.c.g("LegacyDrainManager", "uploadBatchWithoutRule: upload error, tableType=%s", e, String.valueOf(legacyDrainManager$TableType));
                                        uploadOutcome$Type = UploadOutcome$Type.ENV_ERROR;
                                    }
                                } catch (Exception e19) {
                                    e = e19;
                                    gVar2 = gVar;
                                }
                            } catch (Exception e20) {
                                e = e20;
                                gVar2 = gVar;
                                aVar3 = aVar2;
                            }
                        }
                    } else {
                        gVar2 = gVar;
                        aVar3 = aVar2;
                    }
                    aVar2 = aVar3;
                    gVar = gVar2;
                }
            }
            if (uploadOutcome$Type == UploadOutcome$Type.ENV_ERROR) {
                return false;
            }
        }
        if (arrayList6.isEmpty() || arrayList6.isEmpty()) {
            return true;
        }
        try {
            int i18 = f.f7861a[legacyDrainManager$TableType.ordinal()];
            j8.c cVar3 = this.c;
            if (i18 == 1) {
                ((sc.c) cVar3.f10402a).j("event_real_time", arrayList6);
            } else if (i18 == 2) {
                ((sc.c) cVar3.f10402a).j("event_all_net", arrayList6);
            } else if (i18 == 3) {
                ((sc.c) cVar3.f10402a).j("event_wifi", arrayList6);
            } else if (i18 == 4) {
                ((sc.c) cVar3.f10402a).j("event_hash_all_net", arrayList6);
            } else if (i18 == 5) {
                ((sc.c) cVar3.f10402a).j("event_hash_wifi", arrayList6);
            }
            com.oplus.drs.rom.sdk.comm.log.c.e("LegacyDrainManager", "deleteByTableType: tableType=%s, count=%d", String.valueOf(legacyDrainManager$TableType), Integer.valueOf(arrayList6.size()));
            return true;
        } catch (Throwable th) {
            com.oplus.drs.rom.sdk.comm.log.c.g("LegacyDrainManager", "deleteByTableType: error, tableType=%s", th, String.valueOf(legacyDrainManager$TableType));
            return true;
        }
    }
}
