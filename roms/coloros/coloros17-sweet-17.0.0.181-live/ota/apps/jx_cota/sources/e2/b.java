package e2;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.util.ArrayMap;
import android.util.Base64;
import androidx.appcompat.app.t;
import androidx.emoji2.text.j;
import h0.d;
import j2.f;
import java.security.KeyPair;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import javax.crypto.SecretKey;
import l9.g;
import org.json.JSONException;
import r8.m0;
import r8.y;
import t2.c;
import v1.m;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f5551c;
    public final HashMap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f5552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f5553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f5554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q8.b f5555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g2.a f5556i;
    public final int j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Future f5558l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f5549a = new d(5);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5550b = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f5557k = new Object();

    /* JADX WARN: Code duplicated, block: B:13:0x005c  */
    public b(j2.b bVar) {
        String strGroup;
        this.f5558l = null;
        this.f5551c = bVar.f6440a;
        AtomicLong atomicLong = c.f9364a;
        HashMap map = new HashMap();
        ArrayMap arrayMap = bVar.f6441b;
        if (arrayMap != null) {
            arrayMap.remove(null);
            for (String str : arrayMap.keySet()) {
                String str2 = (String) arrayMap.get(str);
                if (str2 != null) {
                    Matcher matcher = c.f9365b.matcher(str2);
                    if (matcher.find()) {
                        strGroup = matcher.group();
                    } else {
                        strGroup = null;
                    }
                } else {
                    strGroup = null;
                }
                if (strGroup != null) {
                    map.put(str, strGroup);
                } else {
                    t2.b.a("SceneUtil", "organizeBizMap domain name is not compliant, biz = " + str + ", domain name = " + str2);
                }
            }
        }
        this.d = map;
        ArrayList arrayList = bVar.f6442c;
        HashMap map2 = new HashMap();
        if (arrayList != null) {
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                f fVar = (f) obj;
                if (fVar != null) {
                    map2.put("cota_encrypted_transmission", fVar);
                }
            }
        }
        this.f5554g = map2;
        this.f5555h = new q8.b(5);
        this.f5556i = new g2.a(this.d.keySet());
        this.j = 60;
        this.d.keySet();
        this.f5552e = new HashSet();
        this.f5553f = new HashSet();
        this.f5558l = t2.d.q(new androidx.activity.b(11, this));
    }

    public final synchronized boolean a(String str) {
        if (!this.f5556i.c(str).b()) {
            t2.b.a("CryptoCore", "checkBizCert already have " + str + " certificate.");
            return true;
        }
        t8.a aVar = new t8.a(this.f5551c);
        ((g) aVar.f9424b).f7074b = str;
        aVar.f9425c = (String) this.d.get(str);
        Future futureQ = t2.d.q(new j(this, aVar, str, 2));
        try {
            futureQ.get(15L, TimeUnit.SECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            futureQ.cancel(true);
            t2.b.b("CryptoCore", "checkBizCert error. " + e10);
        }
        boolean zB = this.f5556i.c(str).b();
        boolean z10 = !zB;
        t2.b.a("CryptoCore", "checkBizCert download " + str + " certificate " + z10);
        if (!zB) {
            t2.d.q(new t(7, this, str));
        }
        return z10;
    }

    public final void b(String str) {
        if (str == null) {
            throw new k2.a("please specify the correct biz name but not null.");
        }
        if (!this.d.containsKey(str) && !this.f5553f.contains(str)) {
            throw new k2.a("please use the correct biz name but not ".concat(str));
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0057  */
    public final PublicKey c(long j) {
        m2.b bVarA;
        g2.a aVar = this.f5556i;
        Context context = this.f5551c;
        try {
            m2.b bVarC = aVar.c("cota");
            if (!bVarC.b() && bVarC.f7151e == j) {
                t2.b.a("CryptoCore", "getPublicKeyForSign data using memory.");
                return bVarC.f7150c.getPublicKey();
            }
        } catch (k2.a unused) {
            t2.b.a("CryptoCore", "getPublicKeyForSign No valid domain name set.");
        }
        try {
            SecretKey secretKeyB = p2.a.b(context, "pki_sdk_version_certs_alias_cota", "pki_sdk_version_certs_sp_cota");
            SharedPreferences sharedPreferences = context.getSharedPreferences("pki_sdk_version_certs_sp_cota", 0);
            int size = sharedPreferences.getAll().size();
            String strValueOf = String.valueOf(j);
            if (sharedPreferences.contains(strValueOf)) {
                String string = sharedPreferences.getString(strValueOf, "");
                if (string.equals("")) {
                    bVarA = null;
                } else {
                    try {
                        bVarA = x1.d.A(x1.d.i(string, secretKeyB), "cota", j, context);
                        if (bVarA != null && !bVarA.b()) {
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            if (x1.d.E(sharedPreferences, editorEdit, x1.d.p(sharedPreferences, strValueOf), size, strValueOf)) {
                                editorEdit.apply();
                            }
                        }
                    } catch (c2.c | k2.c | JSONException e10) {
                        t2.b.d("Util", "readBizCertificateByVersionInSP decrypt cota(" + j + ") certificate error. " + e10);
                        bVarA = null;
                    }
                }
            } else {
                bVarA = null;
            }
        } catch (KeyStoreException e11) {
            t2.b.d("Util", "readBizCertificateByVersionInSP secretKey get error, unable to read cota certificate. " + e11);
        }
        if (bVarA != null && !bVarA.b()) {
            t2.b.a("CryptoCore", "getPublicKeyForSign data using sp.");
            return bVarA.f7150c.getPublicKey();
        }
        String str = (String) this.d.get("cota");
        t8.a aVar2 = new t8.a(context);
        aVar2.f9425c = str;
        g gVar = (g) aVar2.f9424b;
        gVar.f7074b = "cota";
        gVar.f7075c = j;
        m2.b bVar = new m2.b();
        Future futureQ = t2.d.q(new t(8, aVar2, bVar));
        try {
            futureQ.get(15L, TimeUnit.SECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e12) {
            futureQ.cancel(true);
            t2.b.b("CryptoCore", "fetchByVersion thread timeout. " + e12);
        }
        if (bVar.b() || bVar.f7151e != j) {
            try {
                aVar.a("cota");
            } catch (NoSuchAlgorithmException | InvalidKeySpecException | k2.c e13) {
                t2.b.d("CryptoCore", "getPublicKeyForSign generatePublic fail. " + e13);
            }
            return null;
        }
        try {
            x1.d.C(context, bVar);
        } catch (KeyStoreException e14) {
            t2.b.d("CryptoCore", "getPublicKeyForSign save biz certificate error. " + e14);
        }
        t2.b.a("CryptoCore", "getPublicKeyForSign data using latest downloaded.");
        return bVar.f7150c.getPublicKey();
    }

    public final f d(String str) {
        f fVar = (f) this.f5554g.get(str);
        if (fVar != null) {
            return fVar;
        }
        throw new k2.d(a0.c.o("Scene(", str, ") not found."));
    }

    public final j2.g e(String str) {
        j2.g gVarI;
        synchronized (this.f5550b) {
            gVarI = ((y) this.f5555h.f8473b).i(str);
        }
        return gVarI;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0146  */
    public final void f(HashSet hashSet, boolean z10) {
        long jCurrentTimeMillis;
        PublicKey publicKey;
        if (hashSet == null || hashSet.isEmpty()) {
            return;
        }
        if (Thread.currentThread().isInterrupted()) {
            t2.b.a("CryptoCore", "registerLocalPublicKeys current thread is interrupted before register");
            return;
        }
        HashMap map = new HashMap();
        Iterator it = hashSet.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            Context context = this.f5551c;
            m2.a aVar = null;
            if (zHasNext) {
                String str = (String) it.next();
                String strValueOf = String.valueOf(System.currentTimeMillis());
                String strD = x1.d.D("pki_sdk_key4Encrypt", str, strValueOf);
                String strD2 = x1.d.D("pki_sdk_key4Sign", str, strValueOf);
                try {
                    KeyPair keyPairE = p2.a.e(context, new m0(new m(strD, 64)));
                    KeyPair keyPairE2 = p2.a.e(context, new m0(new m(strD2, 4)));
                    m2.a aVar2 = new m2.a();
                    synchronized (aVar2.f7144a) {
                        try {
                            aVar2.f7145b = str;
                            aVar2.f7147e = keyPairE2;
                            aVar2.d = keyPairE;
                            aVar2.f7146c = strValueOf;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    aVar = aVar2;
                } catch (c2.c e10) {
                    t2.b.b("Util", "generateLocalBizKeyPairs generate " + str + " LocalBizKeyPairs failed. " + e10);
                    x1.d.k(context, str, strValueOf);
                }
                if (aVar != null) {
                    map.put(str, aVar);
                }
            } else {
                if (map.isEmpty()) {
                    return;
                }
                HashSet<String> hashSet2 = new HashSet();
                Iterator it2 = map.values().iterator();
                while (true) {
                    boolean zHasNext2 = it2.hasNext();
                    HashMap map2 = this.d;
                    g2.a aVar3 = this.f5556i;
                    if (!zHasNext2) {
                        HashMap map3 = new HashMap();
                        if (!hashSet2.isEmpty()) {
                            for (String str2 : hashSet2) {
                                try {
                                    String strM = x1.d.m(aVar3.b(str2), (String) map2.get(str2), context);
                                    if (strM != null) {
                                        map3.put(str2, strM);
                                    }
                                } catch (c2.c | KeyStoreException | k2.c | JSONException e11) {
                                    t2.b.b("CryptoCore", "registerLocalPublicKeys a success register record encrypt failed, biz = " + str2 + ". " + e11);
                                }
                            }
                        }
                        if (z10) {
                            jCurrentTimeMillis = -1;
                        } else {
                            jCurrentTimeMillis = System.currentTimeMillis();
                            synchronized (aVar3.f5986b) {
                                aVar3.f5992i = jCurrentTimeMillis;
                            }
                        }
                        if (map3.isEmpty()) {
                            return;
                        }
                        SharedPreferences sharedPreferences = context.getSharedPreferences("pki_sdk_register_local_key_sp", 0);
                        if (jCurrentTimeMillis == -1 && sharedPreferences.getString("modifiedDate", "").equals("")) {
                            jCurrentTimeMillis = System.currentTimeMillis();
                        }
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        for (String str3 : map3.keySet()) {
                            editorEdit.putString(str3, (String) map3.get(str3));
                        }
                        if (jCurrentTimeMillis != -1) {
                            try {
                                editorEdit.putString("modifiedDate", x1.d.n(String.valueOf(jCurrentTimeMillis), p2.a.b(context, "pki_sdk_all_localKeys_alias_v2", "pki_sdk_register_local_key_sp")));
                            } catch (c2.c | KeyStoreException | k2.c | JSONException e12) {
                                t2.b.d("Util", "saveLocalKeysRecordInSP encrypt upgrade time error. " + e12);
                            }
                        }
                        editorEdit.apply();
                        return;
                    }
                    m2.a aVar4 = (m2.a) it2.next();
                    if (Thread.currentThread().isInterrupted()) {
                        t2.b.a("CryptoCore", "registerLocalPublicKeys current thread is interrupted before register " + aVar4.f7145b + " public key.");
                        x1.d.k(context, aVar4.f7145b, aVar4.f7146c);
                    } else {
                        String str4 = aVar4.f7145b;
                        String strB = t2.a.b((String) map2.get(str4), "/crypto/cert/register");
                        PublicKey publicKey2 = aVar4.d.getPublic();
                        String strEncodeToString = publicKey2 == null ? null : Base64.encodeToString(publicKey2.getEncoded(), 2);
                        PublicKey publicKey3 = aVar4.f7147e.getPublic();
                        String strEncodeToString2 = publicKey3 == null ? null : Base64.encodeToString(publicKey3.getEncoded(), 2);
                        if (this.f5553f.contains(str4)) {
                            publicKey = null;
                        } else {
                            try {
                                m2.b bVarC = aVar3.c(str4);
                                if (bVarC.b()) {
                                    publicKey = null;
                                } else {
                                    publicKey = bVarC.d.getPublicKey();
                                }
                            } catch (k2.a unused) {
                            }
                        }
                        if (publicKey == null) {
                            try {
                                aVar3.a(str4);
                            } catch (NoSuchAlgorithmException | InvalidKeySpecException | k2.c e13) {
                                t2.b.d("CryptoCore", "createKeyRegisterManager generatePublic fail. " + e13);
                            }
                        }
                        try {
                            if (strB == null) {
                                throw new k2.c("Url cannot be empty");
                            }
                            if (strEncodeToString != null && strEncodeToString2 != null) {
                                throw new k2.c("Device id cannot be empty");
                            }
                            throw new k2.c("Public key cannot be empty");
                        } catch (c2.a | k2.c | JSONException e14) {
                            t2.b.b("CryptoCore", "registerPublicKey upload " + str4 + " public key error. " + e14);
                            StringBuilder sb = new StringBuilder("registerPublicKey register ");
                            sb.append(str4);
                            sb.append(" public key fail.");
                            t2.b.a("CryptoCore", sb.toString());
                            x1.d.k(context, aVar4.f7145b, aVar4.f7146c);
                        }
                    }
                }
            }
        }
    }

    public final void g(String str, j2.g gVar) {
        synchronized (this.f5550b) {
            q8.b bVar = this.f5555h;
            ((y) bVar.f8473b).a(str, gVar);
            ((Handler) bVar.f8474c).postDelayed(new j(bVar, str, gVar, 3), gVar.f6455c);
        }
    }

    public final HashSet h(HashSet hashSet) {
        g2.a aVar = this.f5556i;
        HashSet hashSet2 = new HashSet();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (Thread.currentThread().isInterrupted()) {
                t2.b.a("CryptoCore", "upgradeAllCert current thread is interrupted before upgrade " + str + " certificate.");
                break;
            }
            HashMap map = this.d;
            try {
                String str2 = (String) map.get(str);
                if (str2 != null) {
                    t8.a aVar2 = new t8.a(this.f5551c);
                    g gVar = (g) aVar2.f9424b;
                    aVar2.f9425c = str2;
                    gVar.f7074b = str;
                    gVar.f7075c = aVar.c(str).f7151e;
                    m2.b bVar = new m2.b();
                    int iJ = aVar2.J(bVar);
                    if (Thread.currentThread().isInterrupted()) {
                        t2.b.a("CryptoCore", "upgradeAllCert current thread is interrupted while upgrading " + str + " certificate.");
                        break;
                    }
                    if (iJ != -1 && str2.equals(map.get(str))) {
                        if (iJ == 200) {
                            aVar.c(str).a(bVar);
                        }
                        hashSet2.add(str);
                    }
                }
            } catch (k2.a | k2.c | JSONException e10) {
                t2.b.b("CryptoCore", "upgradeAllCert download " + str + " certificate error. " + e10);
            }
        }
        return hashSet2;
    }

    public final void i(HashSet hashSet) {
        if (h(hashSet).isEmpty()) {
            return;
        }
        try {
            x1.d.B(this.f5551c, hashSet, this.f5556i, System.currentTimeMillis());
        } catch (KeyStoreException e10) {
            t2.b.d("CryptoCore", "upgradeAllCertAndSave failed to store the downloaded certificate record locally. " + e10);
        }
    }

    public final void j() {
        if (this.f5558l == null) {
            return;
        }
        synchronized (this.f5557k) {
            Future future = this.f5558l;
            if (future != null && !future.isCancelled()) {
                try {
                    this.f5558l.get(3L, TimeUnit.SECONDS);
                } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                    this.f5558l.cancel(true);
                    this.f5558l = null;
                    t2.b.b("CryptoCore", "waitInitCryptoResource CryptoCore init interrupt.");
                }
            }
        }
    }
}
