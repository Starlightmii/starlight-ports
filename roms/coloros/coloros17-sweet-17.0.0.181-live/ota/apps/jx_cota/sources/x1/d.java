package x1;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Trace;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import javax.crypto.SecretKey;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f10258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f10259b;

    public static m2.b A(String str, String str2, long j, Context context) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("bizId");
            if (!string.equals(str2)) {
                t2.b.a("Util", "restoreBizCertificate non-specified biz, get biz id = ".concat(string));
                return null;
            }
            long j3 = jSONObject.getLong("version");
            if (j != -1 && j3 != j) {
                t2.b.a("Util", "restoreBizCertificate non-specified version, get version = " + j3);
                return null;
            }
            X509Certificate x509CertificateZ = z(Base64.decode(jSONObject.getString("cert4Sign"), 2));
            X509Certificate x509CertificateZ2 = z(Base64.decode(jSONObject.getString("cert4Encrypt"), 2));
            i iVar = new i(7);
            iVar.f10276b = context;
            iVar.k(x509CertificateZ);
            q8.b bVarD = iVar.d();
            i iVar2 = new i(7);
            iVar2.f10276b = context;
            iVar2.k(x509CertificateZ2);
            q8.b bVarD2 = iVar2.d();
            if (e(bVarD) && e(bVarD2)) {
                m2.b bVar = new m2.b();
                synchronized (bVar.f7148a) {
                    bVar.f7149b = str2;
                    bVar.f7150c = x509CertificateZ;
                    bVar.d = x509CertificateZ2;
                    bVar.f7151e = j3;
                }
                t2.b.a("Util", "restoreBizCertificate successfully read " + str2 + "(" + j3 + ") certificate.");
                return bVar;
            }
            return null;
        } catch (c2.c | IOException | CertificateException | k2.c | JSONException e10) {
            t2.b.d("Util", "restoreBizCertificate error parsing a record. " + e10);
        }
    }

    public static void B(Context context, HashSet hashSet, g2.a aVar, long j) {
        SecretKey secretKeyB = p2.a.b(context, "pki_sdk_all_bizCerts_alias_v2", "pki_sdk_biz_certs_sp");
        SharedPreferences sharedPreferences = context.getSharedPreferences("pki_sdk_biz_certs_sp", 0);
        if (j == -1 && sharedPreferences.getString("modifiedDate", "").equals("")) {
            j = System.currentTimeMillis();
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                String strL = l(aVar.c(str), secretKeyB);
                if (strL != null) {
                    editorEdit.putString(str, strL);
                    arrayList.add(strL);
                }
            } catch (c2.c | CertificateEncodingException | k2.a | k2.c | JSONException e10) {
                t2.b.d("Util", "saveBizCertRecordInSP pack " + str + " record error. " + e10);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (j != -1) {
            synchronized (aVar.f5985a) {
                aVar.f5991h = j;
            }
            try {
                editorEdit.putString("modifiedDate", n(String.valueOf(j), secretKeyB));
            } catch (c2.c | k2.c | JSONException e11) {
                t2.b.d("Util", "saveBizCertRecordInSP encrypt upgrade time error. " + e11);
            }
        }
        editorEdit.apply();
    }

    public static void C(Context context, m2.b bVar) {
        String str = bVar.f7149b;
        String strK = okio.a.k("pki_sdk_version_certs_alias_", str);
        String strK2 = okio.a.k("pki_sdk_version_certs_sp_", str);
        SecretKey secretKeyB = p2.a.b(context, strK, strK2);
        SharedPreferences sharedPreferences = context.getSharedPreferences(strK2, 0);
        long j = bVar.f7151e;
        try {
            String strL = l(bVar, secretKeyB);
            if (strL != null) {
                int size = sharedPreferences.getAll().size() + 1;
                String strValueOf = String.valueOf(j);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(strValueOf, strL);
                E(sharedPreferences, editorEdit, p(sharedPreferences, strValueOf), size, strValueOf);
                editorEdit.apply();
            }
        } catch (c2.c | CertificateEncodingException | k2.c | JSONException e10) {
            t2.b.d("Util", "saveBizCertificateWithVersionRecordInSP encrypt " + str + "(" + j + ") certificate error. " + e10);
        }
    }

    public static String D(String... strArr) {
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            sb.append(str);
            sb.append("&");
        }
        sb.delete(sb.length() - 1, sb.length());
        return new String(sb);
    }

    public static boolean E(SharedPreferences sharedPreferences, SharedPreferences.Editor editor, ArrayList arrayList, int i7, String str) {
        Long lValueOf;
        List listSubList = arrayList;
        int i10 = 5 - i7;
        int i11 = 0;
        if (i10 >= 0) {
            if (i10 == 0) {
                if (listSubList != null) {
                    String strJoin = String.join(":p:", listSubList);
                    if (!sharedPreferences.getString("priority", "").equals(strJoin)) {
                        editor.putString("priority", strJoin);
                        return true;
                    }
                }
            } else if (listSubList != null) {
                editor.remove("priority");
                return true;
            }
            return false;
        }
        ArrayList arrayList2 = new ArrayList();
        int i12 = -i10;
        if (listSubList == null) {
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (String str2 : sharedPreferences.getAll().keySet()) {
                try {
                    lValueOf = Long.valueOf(Long.parseLong(str2));
                } catch (NumberFormatException e10) {
                    t2.b.d("Util", "sortBizCertificateWithVersion parse long error. " + e10);
                    lValueOf = null;
                }
                if (lValueOf != null) {
                    if (arrayList4.isEmpty()) {
                        arrayList4.add(lValueOf);
                        arrayList3.add(str2);
                    } else {
                        int size = arrayList4.size();
                        for (int i13 = 0; i13 < size; i13++) {
                            if (lValueOf.longValue() < ((Long) arrayList4.get(i13)).longValue()) {
                                arrayList4.add(i13, lValueOf);
                                arrayList3.add(i13, str2);
                                break;
                            }
                        }
                        if (!arrayList3.contains(str2)) {
                            arrayList4.add(lValueOf);
                            arrayList3.add(str2);
                        }
                    }
                }
            }
            i12++;
            listSubList = arrayList3;
        }
        if (str != null) {
            listSubList.remove(str);
            listSubList.add(str);
        }
        if (listSubList.size() > i12 && i12 > 0) {
            arrayList2.addAll(listSubList.subList(0, i12));
            listSubList = listSubList.subList(i12, listSubList.size());
        }
        int size2 = arrayList2.size();
        while (i11 < size2) {
            Object obj = arrayList2.get(i11);
            i11++;
            editor.remove((String) obj);
        }
        editor.putString("priority", String.join(":p:", listSubList));
        return true;
    }

    public static void F(SharedPreferences sharedPreferences, HashMap map) {
        if (map.isEmpty()) {
            sharedPreferences.edit().clear().apply();
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.clear();
        for (String str : map.keySet()) {
            editorEdit.putString(str, (String) map.get(str));
        }
        editorEdit.apply();
    }

    public static void a(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        ka.i.e(th, "<this>");
        ka.i.e(th2, "exception");
        if (th != th2) {
            Integer num = fa.a.f5787a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = ea.a.f5633a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:? A[SYNTHETIC] */
    public static int b(byte[] bArr) throws Throwable {
        DataInputStream dataInputStream;
        ByteArrayInputStream byteArrayInputStream;
        Exception e10;
        ByteArrayInputStream byteArrayInputStream2 = null;
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                dataInputStream = new DataInputStream(byteArrayInputStream);
                try {
                    try {
                        int i7 = dataInputStream.readInt();
                        try {
                            byteArrayInputStream.close();
                        } catch (Exception e11) {
                            a0.c.x("byteArrayToInt byteInput close e = ", e11, "Util");
                        }
                        try {
                            dataInputStream.close();
                            return i7;
                        } catch (Exception e12) {
                            a0.c.x("byteArrayToInt dataInput close e = ", e12, "Util");
                            return i7;
                        }
                    } catch (Exception e13) {
                        e10 = e13;
                        t2.b.b("Util", "byteArrayToInt: e = " + e10);
                        if (byteArrayInputStream != null) {
                            try {
                                byteArrayInputStream.close();
                            } catch (Exception e14) {
                                a0.c.x("byteArrayToInt byteInput close e = ", e14, "Util");
                            }
                        }
                        if (dataInputStream != null) {
                            try {
                                dataInputStream.close();
                            } catch (Exception e15) {
                                a0.c.x("byteArrayToInt dataInput close e = ", e15, "Util");
                            }
                        }
                        return -1;
                    }
                } catch (Throwable th) {
                    th = th;
                    byteArrayInputStream2 = byteArrayInputStream;
                    if (byteArrayInputStream2 != null) {
                        try {
                            byteArrayInputStream2.close();
                        } catch (Exception e16) {
                            a0.c.x("byteArrayToInt byteInput close e = ", e16, "Util");
                        }
                    }
                    if (dataInputStream == null) {
                        throw th;
                    }
                    try {
                        dataInputStream.close();
                        throw th;
                    } catch (Exception e17) {
                        a0.c.x("byteArrayToInt dataInput close e = ", e17, "Util");
                        throw th;
                    }
                }
            } catch (Exception e18) {
                e10 = e18;
                dataInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream = null;
                byteArrayInputStream2 = byteArrayInputStream;
                if (byteArrayInputStream2 != null) {
                    byteArrayInputStream2.close();
                }
                if (dataInputStream == null) {
                    throw th;
                }
                dataInputStream.close();
                throw th;
            }
        } catch (Exception e19) {
            byteArrayInputStream = null;
            e10 = e19;
            dataInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            dataInputStream = null;
            if (byteArrayInputStream2 != null) {
                byteArrayInputStream2.close();
            }
            if (dataInputStream == null) {
                throw th;
            }
            dataInputStream.close();
            throw th;
        }
    }

    public static void c(String str, boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void d(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException();
        }
    }

    public static boolean e(q8.b bVar) throws c2.c {
        try {
            return g((Context) bVar.f8473b, (X509Certificate) bVar.f8474c);
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException | k2.c e10) {
            throw new c2.c(e10);
        }
    }

    public static void f(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static boolean g(Context context, X509Certificate x509Certificate) throws NoSuchAlgorithmException, c2.c, IOException, KeyStoreException, CertificateException, k2.c {
        try {
            if (r2.a.a(x509Certificate)) {
                try {
                    try {
                        x509Certificate.checkValidity();
                        return true;
                    } catch (CertificateExpiredException | CertificateNotYetValidException e10) {
                        e10.printStackTrace();
                        return false;
                    }
                } catch (k2.c e11) {
                    throw new c2.c(e11);
                }
            }
            return false;
        } catch (r2.c unused) {
            t2.b.a("CertUtil", "checkOplusCert unable to request ta to verify the certificate chain.");
            if (context == null) {
                throw new k2.c("context is null");
            }
            InputStream inputStreamOpen = context.getAssets().open("crypto_android_sdk/oplus_prod_cert_chain/OPlus_Global_Root_CA_E1.pem");
            X509Certificate x509Certificate2 = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(inputStreamOpen);
            inputStreamOpen.close();
            InputStream inputStreamOpen2 = context.getAssets().open("crypto_android_sdk/oplus_prod_cert_chain/OPlus_Device_CA_E1.pem");
            X509Certificate x509Certificate3 = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(inputStreamOpen2);
            inputStreamOpen2.close();
            InputStream inputStreamOpen3 = context.getAssets().open("crypto_android_sdk/oplus_prod_cert_chain/OPlus_Service_CA_E1.pem");
            X509Certificate x509Certificate4 = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(inputStreamOpen3);
            inputStreamOpen3.close();
            X509Certificate[] x509CertificateArr = {x509Certificate, x509Certificate3, x509Certificate4};
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            keyStore.load(null);
            keyStore.setCertificateEntry("user:1", new X509Certificate[]{x509Certificate2}[0]);
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("X509");
            trustManagerFactory.init(keyStore);
            try {
                ((X509TrustManager) trustManagerFactory.getTrustManagers()[0]).checkServerTrusted(x509CertificateArr, "RSA");
                return true;
            } catch (CertificateException e12) {
                t2.b.a("CertUtil", "verityCert e = " + e12.toString());
                e12.printStackTrace();
                return false;
            }
        }
    }

    public static String h(String... strArr) {
        int length = strArr.length;
        StringBuilder sb = new StringBuilder();
        int i7 = 0;
        while (i7 < length - 1) {
            String str = strArr[i7];
            if (str != null) {
                sb.append(str);
                sb.append("/");
            }
            i7++;
        }
        sb.append(strArr[i7]);
        return sb.toString();
    }

    public static String i(String str, SecretKey secretKey) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("cipher");
        String string2 = jSONObject.getString("iv");
        byte[] bArrDecode = Base64.decode(string, 2);
        byte[] bArrDecode2 = Base64.decode(string2, 2);
        j2.c cVar = new j2.c();
        cVar.f6443a = 1;
        cVar.f6445c = bArrDecode;
        cVar.f6444b = secretKey;
        cVar.d = bArrDecode2;
        return new String(v1.h.a(cVar.a()), StandardCharsets.UTF_8);
    }

    public static void j(Set set, Context context) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String strK = okio.a.k("pki_sdk_version_certs_sp_", str);
            if (strK != null) {
                context.deleteSharedPreferences(strK);
            }
            try {
                p2.a.d("pki_sdk_version_certs_alias_" + str);
            } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e10) {
                t2.b.d("Util", "deleteBizVersionCertificateSP delete key entry error. " + e10);
            }
        }
    }

    public static void k(Context context, String str, String str2) {
        String strD = D("pki_sdk_key4Encrypt", str, str2);
        String strD2 = D("pki_sdk_key4Sign", str, str2);
        try {
            p2.a.c(context, strD);
            p2.a.c(context, strD2);
        } catch (c2.c e10) {
            t2.b.d("Util", "deleteLocalBizKeyPairsKeystoreData delete key pair error. " + e10);
        }
    }

    public static String l(m2.b bVar, SecretKey secretKey) throws JSONException {
        if (bVar == null || bVar.b()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bizId", bVar.f7149b);
        jSONObject.put("version", bVar.f7151e);
        jSONObject.put("cert4Sign", Base64.encodeToString(bVar.f7150c.getEncoded(), 2));
        jSONObject.put("cert4Encrypt", Base64.encodeToString(bVar.d.getEncoded(), 2));
        return n(jSONObject.toString(), secretKey);
    }

    public static String m(m2.a aVar, String str, Context context) throws JSONException {
        if (aVar == null) {
            return null;
        }
        SecretKey secretKeyB = p2.a.b(context, "pki_sdk_all_localKeys_alias_v2", "pki_sdk_register_local_key_sp");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bizId", aVar.f7145b);
        jSONObject.put("version", aVar.f7146c);
        jSONObject.put("localKey4Sign", Base64.encodeToString(aVar.f7147e.getPublic().getEncoded(), 2));
        jSONObject.put("localKey4Encrypt", Base64.encodeToString(aVar.d.getPublic().getEncoded(), 2));
        jSONObject.put("sha256_host", ra.i.l(str));
        jSONObject.put("deviceId", (Object) null);
        return n(jSONObject.toString(), secretKeyB);
    }

    public static String n(String str, SecretKey secretKey) throws JSONException, c2.c {
        j2.c cVar = new j2.c();
        cVar.f6443a = 1;
        cVar.f6444b = secretKey;
        cVar.f6445c = str.getBytes(StandardCharsets.UTF_8);
        r8.y yVarB = v1.h.b(cVar.a());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cipher", Base64.encodeToString((byte[]) yVarB.f8691b, 2));
        jSONObject.put("iv", Base64.encodeToString((byte[]) yVarB.f8692c, 2));
        return jSONObject.toString();
    }

    public static String o(HashMap map, SecretKey secretKey) {
        JSONObject jSONObject = new JSONObject();
        for (String str : map.keySet()) {
            try {
                jSONObject.put(str, ra.i.l((String) map.get(str)));
            } catch (JSONException e10) {
                t2.b.d("Util", "encryptHashHost json put error. " + e10);
            }
        }
        return n(jSONObject.toString(), secretKey);
    }

    public static ArrayList p(SharedPreferences sharedPreferences, String str) {
        ArrayList arrayList = null;
        if (sharedPreferences.contains("priority")) {
            String string = sharedPreferences.getString("priority", "");
            arrayList = string.equals("") ? null : new ArrayList(Arrays.asList(string.split(":p:")));
            if (arrayList != null && str != null) {
                arrayList.remove(str);
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public static ColorStateList q(Context context, int i7) {
        ColorStateList colorStateListA;
        ColorStateList colorStateList;
        z.j jVar;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        z.k kVar = new z.k(resources, theme);
        synchronized (z.n.f10871c) {
            try {
                SparseArray sparseArray = (SparseArray) z.n.f10870b.get(kVar);
                colorStateListA = null;
                if (sparseArray == null || sparseArray.size() <= 0 || (jVar = (z.j) sparseArray.get(i7)) == null) {
                    colorStateList = null;
                } else {
                    if (jVar.f10863b.equals(resources.getConfiguration())) {
                        if (theme != null || jVar.f10864c != 0) {
                            if (theme == null || jVar.f10864c != theme.hashCode()) {
                            }
                        }
                        colorStateList = jVar.f10862a;
                    }
                    sparseArray.remove(i7);
                    colorStateList = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal threadLocal = z.n.f10869a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i7, typedValue, true);
        int i10 = typedValue.type;
        if (i10 < 28 || i10 > 31) {
            try {
                colorStateListA = z.b.a(resources, resources.getXml(i7), theme);
            } catch (Exception e10) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e10);
            }
        }
        if (colorStateListA == null) {
            return z.i.b(resources, i7, theme);
        }
        synchronized (z.n.f10871c) {
            try {
                WeakHashMap weakHashMap = z.n.f10870b;
                SparseArray sparseArray2 = (SparseArray) weakHashMap.get(kVar);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    weakHashMap.put(kVar, sparseArray2);
                }
                sparseArray2.append(i7, new z.j(colorStateListA, kVar.f10865a.getConfiguration(), theme));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return colorStateListA;
    }

    public static File r(Context context, String str) {
        return new File(h(context.getFilesDir().getAbsolutePath(), "pkicryptosdk", str));
    }

    /* JADX WARN: Code duplicated, block: B:48:0x005c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:? A[SYNTHETIC] */
    public static byte[] s(int i7) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        DataOutputStream dataOutputStream;
        byte[] byteArray = null;
        byteArray = null;
        byteArray = null;
        dataOutputStream = null;
        DataOutputStream dataOutputStream2 = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                    try {
                        try {
                            dataOutputStream.writeInt(i7);
                            byteArray = byteArrayOutputStream.toByteArray();
                            try {
                                dataOutputStream.close();
                            } catch (Exception e10) {
                                a0.c.x("intToByteArray dataOut close e = ", e10, "Util");
                            }
                            byteArrayOutputStream.close();
                        } catch (Exception e11) {
                            e = e11;
                            t2.b.b("Util", "intToByteArray e = " + e);
                            if (dataOutputStream != null) {
                                try {
                                    dataOutputStream.close();
                                } catch (Exception e12) {
                                    a0.c.x("intToByteArray dataOut close e = ", e12, "Util");
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            return byteArray;
                        }
                    } catch (Throwable th) {
                        th = th;
                        dataOutputStream2 = dataOutputStream;
                        if (dataOutputStream2 != null) {
                            try {
                                dataOutputStream2.close();
                            } catch (Exception e13) {
                                a0.c.x("intToByteArray dataOut close e = ", e13, "Util");
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            throw th;
                        }
                        try {
                            byteArrayOutputStream.close();
                            throw th;
                        } catch (Exception e14) {
                            a0.c.x("intToByteArray byteOut close e = ", e14, "Util");
                            throw th;
                        }
                    }
                } catch (Exception e15) {
                    e = e15;
                    dataOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (dataOutputStream2 != null) {
                        dataOutputStream2.close();
                    }
                    if (byteArrayOutputStream != null) {
                        throw th;
                    }
                    byteArrayOutputStream.close();
                    throw th;
                }
            } catch (Exception e16) {
                a0.c.x("intToByteArray byteOut close e = ", e16, "Util");
            }
        } catch (Exception e17) {
            e = e17;
            byteArrayOutputStream = null;
            dataOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
        return byteArray;
    }

    public static boolean t(byte[] bArr) {
        return bArr == null || bArr.length == 0;
    }

    public static boolean u() {
        try {
            if (f10259b == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f10259b == null) {
                f10258a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f10259b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f10259b.invoke(null, Long.valueOf(f10258a))).booleanValue();
        } catch (Exception e10) {
            if (!(e10 instanceof InvocationTargetException)) {
                Log.v("Trace", "Unable to call isTagEnabled via reflection", e10);
                return false;
            }
            Throwable cause = e10.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static boolean v(Context context) {
        return 32 == (context.getResources().getConfiguration().uiMode & 48);
    }

    public static aa.k w(aa.i iVar, aa.j jVar) {
        ka.i.e(jVar, "key");
        return ka.i.a(iVar.getKey(), jVar) ? aa.l.f198a : iVar;
    }

    public static m2.a x(String str, Context context, HashSet hashSet, HashMap map) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("bizId");
        String string2 = jSONObject.getString("version");
        if (!hashSet.contains(string)) {
            t2.b.a("Util", "parseLocalKeysRecord the record that is no longer used, biz = " + string);
            k(context, string, string2);
            return null;
        }
        String strOptString = jSONObject.optString("deviceId", "");
        if (strOptString.equals("") || !strOptString.equals(null)) {
            t2.b.a("Util", "parseLocalKeysRecord device id has changed, biz = " + string);
            k(context, string, string2);
            return null;
        }
        String strOptString2 = jSONObject.optString("sha256_host", "");
        if (strOptString2.equals("") || !strOptString2.equals(ra.i.l((String) map.get(string)))) {
            t2.b.a("Util", "parseLocalKeysRecord host name has changed, biz = " + string);
            k(context, string, string2);
            return null;
        }
        try {
            String string3 = jSONObject.getString("localKey4Sign");
            String string4 = jSONObject.getString("localKey4Encrypt");
            KeyPair keyPairF = p2.a.f(context, D("pki_sdk_key4Encrypt", string, string2));
            KeyPair keyPairF2 = p2.a.f(context, D("pki_sdk_key4Sign", string, string2));
            if (keyPairF == null || keyPairF2 == null) {
                t2.b.a("Util", "parseLocalKeysRecord key pair is lost, biz = " + string + ", version = " + string2);
                return null;
            }
            if (!string4.equals(Base64.encodeToString(keyPairF.getPublic().getEncoded(), 2))) {
                t2.b.d("Util", "parseLocalKeysRecord public key record for encrypt does not match, biz = " + string);
                return null;
            }
            if (!string3.equals(Base64.encodeToString(keyPairF2.getPublic().getEncoded(), 2))) {
                t2.b.d("Util", "parseLocalKeysRecord public key record for sign does not match, biz = " + string);
                return null;
            }
            m2.a aVar = new m2.a();
            synchronized (aVar.f7144a) {
                aVar.f7145b = string;
                aVar.f7147e = keyPairF2;
                aVar.d = keyPairF;
                aVar.f7146c = string2;
            }
            t2.b.a("Util", "parseLocalKeysRecord successfully read a record, biz = " + string + ", version = " + string2);
            return aVar;
        } catch (c2.c | JSONException e10) {
            k(context, string, string2);
            t2.b.d("Util", "parseLocalKeysRecord failed to get key data. " + e10);
        }
    }

    public static aa.k y(aa.i iVar, aa.k kVar) {
        ka.i.e(kVar, "context");
        return v1.h.n(iVar, kVar);
    }

    public static X509Certificate z(byte[] bArr) throws IOException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        X509Certificate x509Certificate = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(byteArrayInputStream);
        byteArrayInputStream.close();
        return x509Certificate;
    }
}
