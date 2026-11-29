package androidx.activity;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Trace;
import androidx.appcompat.widget.e0;
import androidx.emoji2.text.t;
import androidx.lifecycle.g0;
import androidx.lifecycle.w;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.airbnb.lottie.b0;
import com.airbnb.lottie.d0;
import com.airbnb.lottie.x;
import com.airbnb.lottie.z;
import com.coui.appcompat.reddot.COUIRedDotFrameLayout;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.coui.appcompat.tablayout.COUITabView;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.nio.MappedByteBuffer;
import java.security.KeyStoreException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import javax.crypto.SecretKey;
import org.apache.commons.lang3.Functions;
import org.apache.commons.lang3.concurrent.TimedSemaphore;
import org.apache.commons.lang3.function.Failable;
import org.apache.commons.lang3.function.FailableRunnable;
import org.json.JSONException;
import org.json.JSONObject;
import r8.y;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f226b;

    public /* synthetic */ b(int i7, Object obj) {
        this.f225a = i7;
        this.f226b = obj;
    }

    private final void a() {
        d0 d0Var = (d0) this.f226b;
        b0 b0Var = d0Var.d;
        if (b0Var == null) {
            return;
        }
        com.airbnb.lottie.j jVar = b0Var.f2786a;
        int i7 = 0;
        if (jVar != null) {
            synchronized (d0Var) {
                ArrayList arrayList = new ArrayList(d0Var.f2794a);
                int size = arrayList.size();
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    ((z) obj).a(jVar);
                }
            }
            return;
        }
        Throwable th = b0Var.f2787b;
        synchronized (d0Var) {
            ArrayList arrayList2 = new ArrayList(d0Var.f2795b);
            if (arrayList2.isEmpty()) {
                q1.b.c("Lottie encountered an error but no failure listener was added:", th);
                return;
            }
            int size2 = arrayList2.size();
            while (i7 < size2) {
                Object obj2 = arrayList2.get(i7);
                i7++;
                ((z) obj2).a(th);
            }
        }
    }

    private final void b() {
        com.oplus.anim.m mVar = (com.oplus.anim.m) this.f226b;
        com.oplus.anim.l lVar = mVar.d;
        if (lVar == null) {
            return;
        }
        Object obj = lVar.f5209a;
        int i7 = 0;
        if (obj != null) {
            synchronized (mVar) {
                ArrayList arrayList = new ArrayList(mVar.f5212a);
                int size = arrayList.size();
                while (i7 < size) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((com.oplus.anim.j) obj2).a(obj);
                }
            }
            return;
        }
        Throwable th = lVar.f5210b;
        synchronized (mVar) {
            ArrayList arrayList2 = new ArrayList(mVar.f5213b);
            if (arrayList2.isEmpty()) {
                u7.c.c("EffectiveAnimation encountered an error but no failure listener was added:", th);
                return;
            }
            int size2 = arrayList2.size();
            while (i7 < size2) {
                Object obj3 = arrayList2.get(i7);
                i7++;
                ((com.oplus.anim.j) obj3).a(th);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:230:0x054d  */
    /* JADX WARN: Code duplicated, block: B:233:0x055b  */
    /* JADX WARN: Code duplicated, block: B:236:0x0571  */
    /* JADX WARN: Code duplicated, block: B:296:0x057b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:0x0576 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x0555 A[SYNTHETIC] */
    private final void c() {
        SecretKey secretKeyB;
        HashSet hashSet;
        long j;
        JSONObject jSONObject;
        String strO;
        e2.b bVar;
        Iterator it;
        e2.b bVar2;
        JSONObject jSONObject2;
        HashSet hashSet2;
        long j3;
        HashSet hashSet3;
        Set setKeySet;
        long j4;
        HashMap map;
        String[] strArrSplit;
        String str;
        HashSet hashSet4;
        e2.b bVar3 = (e2.b) this.f226b;
        Context context = bVar3.f5551c;
        g2.a aVar = bVar3.f5556i;
        HashMap map2 = bVar3.d;
        File fileR = x1.d.r(context, "allbizcerts");
        if (fileR.exists()) {
            t2.b.a("Util", "loadAllBizCertRecordInSP old BIZ_CERTS_FILE delete: " + fileR.delete());
        }
        try {
            secretKeyB = p2.a.b(context, "pki_sdk_all_bizCerts_alias_v2", "pki_sdk_biz_certs_sp");
        } catch (KeyStoreException e10) {
            t2.b.d("Util", "loadAllBizCertRecordInSP secretKey get error, unable to read biz certs. " + e10);
            secretKeyB = null;
        }
        if (secretKeyB == null) {
            x1.d.j(map2.keySet(), context);
            hashSet = new HashSet();
            bVar = bVar3;
            j = 0;
        } else {
            hashSet = new HashSet();
            SharedPreferences sharedPreferences = context.getSharedPreferences("pki_sdk_biz_certs_sp", 0);
            j = 0;
            String string = sharedPreferences.getString("sha256_host", "");
            if (string.equals("")) {
                jSONObject = null;
            } else {
                try {
                    jSONObject = new JSONObject(x1.d.i(string, secretKeyB));
                } catch (c2.c | k2.c | JSONException e11) {
                    t2.b.d("Util", "decryptHashHostToJSONObject decrypt error. " + e11);
                    jSONObject = null;
                }
            }
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            HashSet hashSet5 = new HashSet();
            HashSet hashSet6 = new HashSet();
            HashMap map3 = new HashMap(map2);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                Iterator<String> it2 = itKeys;
                String next = itKeys.next();
                String str2 = string;
                try {
                    String string2 = jSONObject.getString(next);
                    if (map3.containsKey(next)) {
                        jSONObject2 = jSONObject;
                        try {
                            if (string2.equals(ra.i.l((String) map3.get(next)))) {
                                hashSet5.add(next);
                            }
                        } catch (JSONException unused) {
                            hashSet6.add(next);
                        }
                        map3.remove(next);
                        string = str2;
                        itKeys = it2;
                        jSONObject = jSONObject2;
                    } else {
                        jSONObject2 = jSONObject;
                    }
                    hashSet6.add(next);
                } catch (JSONException unused2) {
                    jSONObject2 = jSONObject;
                }
                map3.remove(next);
                string = str2;
                itKeys = it2;
                jSONObject = jSONObject2;
            }
            String str3 = string;
            hashSet6.addAll(map3.keySet());
            boolean zIsEmpty = hashSet6.isEmpty();
            HashMap map4 = new HashMap();
            if (zIsEmpty) {
                strO = str3;
            } else {
                try {
                    strO = x1.d.o(map2, secretKeyB);
                } catch (c2.c | k2.c | JSONException e12) {
                    a0.c.x("loadAllBizCertRecordInSP re-encrypt hash host error. ", e12, "Util");
                    strO = "";
                }
                x1.d.j(hashSet6, context);
            }
            if (!strO.equals("")) {
                map4.put("sha256_host", strO);
            }
            Iterator it3 = hashSet5.iterator();
            while (it3.hasNext()) {
                String str4 = (String) it3.next();
                String string3 = sharedPreferences.getString(str4, "");
                if (string3.equals("")) {
                    it = it3;
                    bVar2 = bVar3;
                } else {
                    try {
                        it = it3;
                        bVar2 = bVar3;
                        try {
                            m2.b bVarA = x1.d.A(x1.d.i(string3, secretKeyB), str4, -1L, context);
                            m2.b bVarC = aVar.c(str4);
                            if (bVarC != null && bVarA != null) {
                                bVarC.a(bVarA);
                                map4.put(str4, string3);
                                hashSet.add(str4);
                            }
                        } catch (c2.c | k2.a | k2.c | JSONException e13) {
                            e = e13;
                            t2.b.d("Util", "extractBizCert read " + str4 + " record error. " + e);
                        }
                    } catch (c2.c | k2.a | k2.c | JSONException e14) {
                        e = e14;
                        it = it3;
                        bVar2 = bVar3;
                    }
                }
                bVar3 = bVar2;
                it3 = it;
            }
            bVar = bVar3;
            String string4 = sharedPreferences.getString("modifiedDate", "");
            if (!string4.equals("")) {
                try {
                    long j6 = Long.parseLong(x1.d.i(string4, secretKeyB));
                    if (j6 != 0) {
                        synchronized (aVar.f5985a) {
                            aVar.f5991h = j6;
                        }
                        map4.put("modifiedDate", string4);
                    }
                } catch (c2.c | NumberFormatException | k2.c | JSONException e15) {
                    t2.b.d("Util", "loadAllBizCertRecordInSP load modified date fail. " + e15);
                }
            }
            if (!zIsEmpty || map4.size() != sharedPreferences.getAll().size()) {
                x1.d.F(sharedPreferences, map4);
            }
        }
        Context context2 = bVar.f5551c;
        HashSet hashSet7 = bVar.f5552e;
        g2.a aVar2 = bVar.f5556i;
        HashMap map5 = bVar.d;
        File fileR2 = x1.d.r(context2, "allregisterkeysrecord");
        if (fileR2.exists()) {
            t2.b.a("Util", "readAllLocalKeysRecordInSP old REGISTER_KEY_FILE delete: " + fileR2.delete());
        }
        try {
            SecretKey secretKeyB2 = p2.a.b(context2, "pki_sdk_all_localKeys_alias_v2", "pki_sdk_register_local_key_sp");
            SharedPreferences sharedPreferences2 = context2.getSharedPreferences("pki_sdk_register_local_key_sp", 0);
            Map<String, ?> all = sharedPreferences2.getAll();
            if (all.isEmpty()) {
                hashSet2 = hashSet;
            } else {
                HashMap map6 = new HashMap();
                for (String str5 : all.keySet()) {
                    all = all;
                    String string5 = sharedPreferences2.getString(str5, "");
                    if (string5.equals("")) {
                        t2.b.d("Util", "readAllLocalKeysRecordInSP corrupted data, discard this record.");
                    } else {
                        try {
                            String strI = x1.d.i(string5, secretKeyB2);
                            if (str5.equals("modifiedDate")) {
                                hashSet4 = hashSet;
                                try {
                                    long j7 = Long.parseLong(strI);
                                    if (j7 != j) {
                                        synchronized (aVar2.f5986b) {
                                            try {
                                                aVar2.f5992i = j7;
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        }
                                        map6.put(str5, string5);
                                    }
                                } catch (c2.c | NumberFormatException | k2.c | JSONException e16) {
                                    e = e16;
                                    t2.b.d("Util", "readAllLocalKeysRecordInSP error parsing a record. " + e);
                                }
                            } else {
                                hashSet4 = hashSet;
                                m2.a aVarX = x1.d.x(strI, context2, hashSet7, map5);
                                if (aVarX != null) {
                                    String str6 = aVarX.f7145b;
                                    if (str5.equals(str6)) {
                                        aVar2.d(str6, aVarX);
                                        map6.put(str6, string5);
                                    } else {
                                        t2.b.b("Util", "readAllLocalKeysRecordInSP the record have been illegally altered, biz = " + str6 + ", k = " + str5);
                                    }
                                }
                            }
                        } catch (c2.c | NumberFormatException | k2.c | JSONException e17) {
                            e = e17;
                            hashSet4 = hashSet;
                        }
                        hashSet = hashSet4;
                    }
                }
                Map<String, ?> map7 = all;
                hashSet2 = hashSet;
                if (map6.isEmpty() || (map6.size() == 1 && map6.containsKey("modifiedDate"))) {
                    context2.deleteSharedPreferences("pki_sdk_register_local_key_sp");
                } else if (map6.size() != map7.size()) {
                    x1.d.F(sharedPreferences2, map6);
                }
            }
        } catch (KeyStoreException e18) {
            hashSet2 = hashSet;
            t2.b.d("Util", "readAllLocalKeysRecordInSP secretKey generation error, unable to read register pub key record. " + e18);
        }
        HashSet hashSet8 = new HashSet(bVar.d.keySet());
        g2.a aVar3 = bVar.f5556i;
        synchronized (aVar3.f5985a) {
            j3 = aVar3.f5991h;
        }
        int iCurrentTimeMillis = j3 == -1 ? -1 : 1209600 - ((int) ((System.currentTimeMillis() - j3) / 1000));
        if (iCurrentTimeMillis < 0) {
            t2.b.a("CryptoCore", "initCertUpgrade upgrade the biz certificate immediately");
            bVar.i(hashSet8);
            t2.d.j().postDelayed(new a8.k(7, bVar, hashSet8), ((long) 1209600) * 1000);
            hashSet3 = hashSet2;
        } else {
            HashSet hashSet9 = new HashSet(hashSet8);
            hashSet3 = hashSet2;
            hashSet9.removeAll(hashSet3);
            HashSet hashSetH = bVar.h(hashSet9);
            if (!hashSetH.isEmpty()) {
                try {
                    x1.d.B(bVar.f5551c, hashSetH, bVar.f5556i, -1L);
                } catch (KeyStoreException e19) {
                    t2.b.d("CryptoCore", "initCertUpgrade failed to store the downloaded certificate record locally. " + e19);
                }
            }
            t2.b.a("CryptoCore", "initCertUpgrade upgrade the biz certificate after " + iCurrentTimeMillis + " seconds");
            t2.d.j().postDelayed(new e2.a(bVar, hashSet8, 0), ((long) iCurrentTimeMillis) * 1000);
        }
        HashSet hashSet10 = bVar.f5552e;
        g2.a aVar4 = bVar.f5556i;
        synchronized (aVar4.d) {
            setKeySet = aVar4.f5989f.keySet();
        }
        g2.a aVar5 = bVar.f5556i;
        synchronized (aVar5.f5986b) {
            j4 = aVar5.f5992i;
        }
        if ((j4 != -1 ? 15724800 - ((int) ((System.currentTimeMillis() - j4) / 1000)) : -1) >= 0) {
            HashSet hashSet11 = new HashSet();
            if (hashSet10 != null) {
                hashSet11.addAll(hashSet10);
            }
            if (setKeySet != null) {
                hashSet11.removeAll(setKeySet);
            }
            if (!hashSet11.isEmpty()) {
                t2.b.a("CryptoCore", "initKeyRegister register the new application public key immediately");
                bVar.f(hashSet11, true);
            }
        } else if (!hashSet10.isEmpty()) {
            t2.b.a("CryptoCore", "initKeyRegister register all application public key immediately");
            bVar.f(hashSet10, false);
        }
        HashSet hashSet12 = new HashSet(hashSet3);
        hashSet12.addAll(bVar.f5553f);
        AtomicLong atomicLong = t2.c.f9364a;
        if (Thread.currentThread().isInterrupted()) {
            t2.b.a("SceneUtil", "loadLocalSceneDataInSP current thread interrupted.");
        } else {
            Context context3 = bVar.f5551c;
            if (!hashSet12.isEmpty()) {
                try {
                    SecretKey secretKeyB3 = p2.a.b(context3, "pki_sdk_scene_data_sp_alias", "pki_sdk_crypto_scene_data_sp");
                    SharedPreferences sharedPreferences3 = context3.getSharedPreferences("pki_sdk_crypto_scene_data_sp", 0);
                    Map<String, ?> all2 = sharedPreferences3.getAll();
                    if (!all2.isEmpty()) {
                        map = new HashMap();
                        HashMap map8 = new HashMap();
                        Iterator<String> it4 = all2.keySet().iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                if (map8.size() == sharedPreferences3.getAll().size()) {
                                    break;
                                }
                                if (!map8.isEmpty()) {
                                    SharedPreferences.Editor editorEdit = sharedPreferences3.edit();
                                    editorEdit.clear();
                                    for (String str7 : map8.keySet()) {
                                        editorEdit.putString(str7, (String) map8.get(str7));
                                    }
                                    editorEdit.apply();
                                    break;
                                }
                                sharedPreferences3.edit().clear().apply();
                                break;
                            }
                            String next2 = it4.next();
                            String[] strArrSplit2 = next2.split(":s:");
                            if (strArrSplit2.length != 2) {
                                strArrSplit2 = null;
                            }
                            if (strArrSplit2 == null) {
                                t2.b.a("SceneUtil", "loadLocalSceneDataInSP invalid biz, discard this record.");
                            } else {
                                String str8 = strArrSplit2[0];
                                String str9 = strArrSplit2[1];
                                t2.b.a("SceneUtil", "loadLocalSceneDataInSP load sceneData(" + str8 + ", " + str9 + ").");
                                if (hashSet12.contains(str8)) {
                                    try {
                                        bVar.d(str9);
                                        String string6 = sharedPreferences3.getString(next2, "");
                                        if (string6.equals("")) {
                                            t2.b.d("SceneUtil", "loadLocalSceneDataInSP corrupted data, discard this record.");
                                        } else {
                                            try {
                                                new JSONObject(t2.c.a(string6, secretKeyB3));
                                                t2.b.a("SceneUtil", "loadLocalSceneDataInSP no long-term reuse requirements, discard this record.");
                                            } catch (c2.c | k2.c | JSONException e20) {
                                                t2.b.d("SceneUtil", "loadLocalSceneDataInSP load a sceneData record error. " + e20);
                                                if (Thread.currentThread().isInterrupted()) {
                                                    t2.b.a("SceneUtil", "loadLocalSceneDataInSP current thread interrupted.");
                                                    map = null;
                                                    if (map != null) {
                                                        for (Map.Entry entry : map.entrySet()) {
                                                            strArrSplit = ((String) entry.getKey()).split(":s:");
                                                            if (strArrSplit.length != 2) {
                                                                strArrSplit = null;
                                                            }
                                                            if (strArrSplit != null) {
                                                                str = strArrSplit[0];
                                                                synchronized (bVar.f5550b) {
                                                                    q8.b bVar4 = bVar.f5555h;
                                                                    j2.g gVar = (j2.g) entry.getValue();
                                                                    ((y) bVar4.f8473b).a(str, gVar);
                                                                    ((Handler) bVar4.f8474c).postDelayed(new androidx.emoji2.text.j(bVar4, str, gVar, 3), gVar.f6455c);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    t2.b.a("CryptoCore", "initCryptoResource finish");
                                                }
                                            }
                                        }
                                    } catch (k2.d unused3) {
                                        t2.b.a("SceneUtil", "loadLocalSceneDataInSP invalid scene, discard this record.");
                                    }
                                } else {
                                    t2.b.a("SceneUtil", "loadLocalSceneDataInSP invalid biz, discard this record.");
                                }
                            }
                        }
                    }
                } catch (KeyStoreException e21) {
                    t2.b.b("SceneUtil", "loadLocalSceneDataInSP get secret key error. " + e21);
                    context3.deleteSharedPreferences("pki_sdk_crypto_scene_data_sp");
                }
                if (map != null) {
                    while (r0.hasNext()) {
                        strArrSplit = ((String) entry.getKey()).split(":s:");
                        if (strArrSplit.length != 2) {
                            strArrSplit = null;
                        }
                        if (strArrSplit != null) {
                            str = strArrSplit[0];
                            synchronized (bVar.f5550b) {
                                q8.b bVar5 = bVar.f5555h;
                                j2.g gVar2 = (j2.g) entry.getValue();
                                ((y) bVar5.f8473b).a(str, gVar2);
                                ((Handler) bVar5.f8474c).postDelayed(new androidx.emoji2.text.j(bVar5, str, gVar2, 3), gVar2.f6455c);
                            }
                        }
                    }
                }
                t2.b.a("CryptoCore", "initCryptoResource finish");
            }
            context3.deleteSharedPreferences("pki_sdk_crypto_scene_data_sp");
        }
        map = null;
        if (map != null) {
            while (r0.hasNext()) {
                strArrSplit = ((String) entry.getKey()).split(":s:");
                if (strArrSplit.length != 2) {
                    strArrSplit = null;
                }
                if (strArrSplit != null) {
                    str = strArrSplit[0];
                    synchronized (bVar.f5550b) {
                        q8.b bVar6 = bVar.f5555h;
                        j2.g gVar3 = (j2.g) entry.getValue();
                        ((y) bVar6.f8473b).a(str, gVar3);
                        ((Handler) bVar6.f8474c).postDelayed(new androidx.emoji2.text.j(bVar6, str, gVar3, 3), gVar3.f6455c);
                    }
                }
            }
        }
        t2.b.a("CryptoCore", "initCryptoResource finish");
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f225a) {
            case 0:
                ((ComponentActivity) this.f226b).invalidateOptionsMenu();
                return;
            case 1:
                j jVar = (j) this.f226b;
                Runnable runnable = jVar.f238b;
                if (runnable != null) {
                    runnable.run();
                    jVar.f238b = null;
                    return;
                }
                return;
            case 2:
                k.a((k) this.f226b);
                return;
            case 3:
                androidx.emoji2.text.q qVar = (androidx.emoji2.text.q) this.f226b;
                synchronized (qVar.d) {
                    try {
                        if (qVar.f1409h == null) {
                            return;
                        }
                        try {
                            f0.h hVarC = qVar.c();
                            int i7 = hVarC.f5656e;
                            if (i7 == 2) {
                                synchronized (qVar.d) {
                                }
                            }
                            if (i7 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i7 + ")");
                            }
                            try {
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                r2.b bVar = qVar.f1405c;
                                Context context = qVar.f1403a;
                                bVar.getClass();
                                Typeface typefaceA = a0.k.a(context, new f0.h[]{hVarC}, 0);
                                MappedByteBuffer mappedByteBufferM = com.bumptech.glide.c.m(qVar.f1403a, hVarC.f5653a);
                                if (mappedByteBufferM == null || typefaceA == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                try {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    t tVar = new t(typefaceA, com.bumptech.glide.d.p(mappedByteBufferM));
                                    Trace.endSection();
                                    Trace.endSection();
                                    synchronized (qVar.d) {
                                        try {
                                            com.bumptech.glide.c cVar = qVar.f1409h;
                                            if (cVar != null) {
                                                cVar.o(tVar);
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                        break;
                                    }
                                    qVar.b();
                                    return;
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            } catch (Throwable th3) {
                                Trace.endSection();
                                throw th3;
                            }
                            break;
                        } catch (Throwable th4) {
                            synchronized (qVar.d) {
                                try {
                                    com.bumptech.glide.c cVar2 = qVar.f1409h;
                                    if (cVar2 != null) {
                                        cVar2.n(th4);
                                    }
                                    qVar.b();
                                    return;
                                } catch (Throwable th5) {
                                    throw th5;
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            case 4:
                g0 g0Var = (g0) this.f226b;
                ka.i.e(g0Var, "this$0");
                int i10 = g0Var.f1694b;
                w wVar = g0Var.f1697f;
                if (i10 == 0) {
                    g0Var.f1695c = true;
                    wVar.e(androidx.lifecycle.m.ON_PAUSE);
                }
                if (g0Var.f1693a == 0 && g0Var.f1695c) {
                    wVar.e(androidx.lifecycle.m.ON_STOP);
                    g0Var.d = true;
                    return;
                }
                return;
            case 5:
                COUIRecyclerView.l((COUIRecyclerView) this.f226b);
                return;
            case 6:
                c2.d dVar = (c2.d) this.f226b;
                dVar.f2665h = true;
                dVar.a();
                return;
            case 7:
                q1.g.b((ByteArrayInputStream) this.f226b);
                return;
            case 8:
                x xVar = (x) this.f226b;
                Semaphore semaphore = xVar.K;
                m1.c cVar3 = xVar.f2873o;
                if (cVar3 == null) {
                    return;
                }
                try {
                    semaphore.acquire();
                    cVar3.r(xVar.f2862b.a());
                    break;
                } catch (InterruptedException unused) {
                } finally {
                    semaphore.release();
                }
                return;
            case 9:
                a();
                return;
            case 10:
                b();
                return;
            case 11:
                c();
                return;
            case 12:
                e0 e0Var = (e0) this.f226b;
                l9.d.f7069a.f((Context) e0Var.f714b, e0Var);
                return;
            case 13:
                Functions.run((Functions.FailableRunnable) this.f226b);
                return;
            case 14:
                ((TimedSemaphore) this.f226b).endOfPeriod();
                return;
            case 15:
                Failable.run((FailableRunnable) this.f226b);
                return;
            case 16:
                COUITabLayout cOUITabLayout = ((COUITabView) this.f226b).f4023n;
                cOUITabLayout.f3988b0 = false;
                cOUITabLayout.J.requestLayout();
                return;
            default:
                int i11 = COUIRedDotFrameLayout.f3693k;
                ((COUIRedDotFrameLayout) this.f226b).requestLayout();
                return;
        }
    }
}
