package p2;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import androidx.appcompat.app.q;
import androidx.appcompat.app.t;
import c2.c;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.json.JSONException;
import org.json.JSONObject;
import r8.m0;
import r8.y;
import t2.b;
import v1.h;
import x1.d;
import x1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ReentrantReadWriteLock f8122a = new ReentrantReadWriteLock();

    public static SecretKey a(String str, Runnable runnable) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (keyStore.containsAlias(str)) {
            return ((KeyStore.SecretKeyEntry) keyStore.getEntry(str, null)).getSecretKey();
        }
        runnable.run();
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes("CTR", "GCM").setEncryptionPaddings("NoPadding").setKeySize(CpioConstants.C_IRUSR).build());
        return keyGenerator.generateKey();
    }

    public static SecretKey b(Context context, String str, String str2) {
        try {
            return a(str, new t(15, str2, context));
        } catch (IOException | InvalidAlgorithmParameterException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableEntryException | CertificateException e10) {
            b.b("CryptoKeyStore", "createOrGetSecretKeyToSP error. " + e10);
            throw new KeyStoreException(e10);
        }
    }

    public static void c(Context context, String str) {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (keyStore.containsAlias(str)) {
                b.a("CryptoKeyStore", "deleteEcKeyPair key pair is recorded in the android keystore, delete now, alias = ".concat(str));
                keyStore.deleteEntry(str);
                return;
            }
            File fileR = d.r(context, d.h("eckeypairstore", str));
            if (fileR.exists()) {
                b.a("CryptoKeyStore", "deleteEcKeyPair key pair is recorded in the private directory, delete now, alias = ".concat(str));
                fileR.delete();
            }
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e10) {
            throw new c(e10);
        }
    }

    public static void d(String str) {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (keyStore.containsAlias(str)) {
            keyStore.deleteEntry(str);
        }
    }

    public static KeyPair e(Context context, m0 m0Var) throws c {
        int i7;
        String str = (String) m0Var.f8581b;
        try {
            int i10 = m0Var.f8580a;
            if ((i10 & 64) == 0 || (i10 & 4) == 0) {
                i7 = (i10 & 64) != 0 ? 64 : 4;
            } else {
                i7 = 68;
            }
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
            keyPairGenerator.initialize(new KeyGenParameterSpec.Builder(str, i7).setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1")).setDigests("NONE", "SHA-1", "SHA-224", "SHA-256", "SHA-384", "SHA-512").build());
            File fileR = d.r(context, d.h("eckeypairstore", str));
            if (fileR.exists()) {
                fileR.delete();
            }
            b.a("CryptoKeyStore", "generateEcKeyPair generate success(android keystore solution), alias = ".concat(str));
            return keyPairGenerator.generateKeyPair();
        } catch (IOException | InvalidAlgorithmParameterException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableEntryException | CertificateException | k2.c | JSONException e10) {
            throw new c(e10);
        }
    }

    public static KeyPair f(Context context, String str) {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (keyStore.containsAlias(str)) {
                b.a("CryptoKeyStore", "getEcKeyPair key pair is recorded in the android keystore, alias = ".concat(str));
                X509Certificate x509Certificate = (X509Certificate) keyStore.getCertificate(str);
                if (!x509Certificate.getNotAfter().before(Calendar.getInstance().getTime())) {
                    return new KeyPair(x509Certificate.getPublicKey(), (PrivateKey) keyStore.getKey(str, null));
                }
                b.a("CryptoKeyStore", "getEcKeyPair certificate has expired and has been deleted, alias = ".concat(str));
                keyStore.deleteEntry(str);
                return null;
            }
            File fileR = d.r(context, d.h("eckeypairstore", str));
            if (fileR.exists()) {
                b.a("CryptoKeyStore", "getEcKeyPair key pair is recorded in the private directory, alias = ".concat(str));
                i iVarG = g(context, str);
                if (iVarG != null) {
                    if (!iVarG.g()) {
                        return (KeyPair) iVarG.f10276b;
                    }
                    b.a("CryptoKeyStore", "getEcKeyPair key pair has expired and has been deleted, alias = ".concat(str));
                    fileR.delete();
                    return null;
                }
            }
            return null;
        } catch (IOException | InvalidAlgorithmParameterException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableEntryException | CertificateException | InvalidKeySpecException | k2.c | JSONException e10) {
            throw new c(e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0062: MOVE (r1 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]), block:B:21:0x0062 */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19, types: [java.io.InputStreamReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.io.FileInputStream, java.io.InputStream] */
    public static i g(Context context, String str) throws Throwable {
        ?? fileInputStream;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        ArrayList arrayList;
        i iVar;
        SecretKey secretKeyA = a("pki_sdk_ecKeyPairGen_key", new q(context, 1));
        if (secretKeyA == null) {
            throw new KeyStoreException("SecretKey generation error, unable to read key pair list.");
        }
        ?? R = d.r(context, d.h("eckeypairstore", str));
        BufferedReader bufferedReader3 = null;
        if (R.exists()) {
            ReentrantReadWriteLock reentrantReadWriteLock = f8122a;
            boolean zExists = R.exists();
            if (zExists) {
                if (reentrantReadWriteLock != null) {
                    Lock lock = reentrantReadWriteLock.readLock();
                    lock.lock();
                    fileInputStream = lock;
                }
                try {
                    try {
                        fileInputStream = new FileInputStream((File) R);
                        try {
                            R = new InputStreamReader((InputStream) fileInputStream, StandardCharsets.UTF_8);
                            try {
                                bufferedReader = new BufferedReader(R);
                                try {
                                    arrayList = new ArrayList();
                                    while (true) {
                                        String line = bufferedReader.readLine();
                                        if (line != null) {
                                            arrayList.add(line);
                                        } else {
                                            try {
                                                break;
                                            } catch (IOException e10) {
                                                b.b("FileUtil", "readFile bufferedReader close error. " + e10);
                                            }
                                        }
                                    }
                                    bufferedReader.close();
                                    try {
                                        R.close();
                                    } catch (IOException e11) {
                                        b.b("FileUtil", "readFile inputStreamReader close error. " + e11);
                                    }
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException e12) {
                                        b.b("FileUtil", "readFile fileInputStream close error. " + e12);
                                    }
                                    if (reentrantReadWriteLock != null) {
                                        reentrantReadWriteLock.readLock().unlock();
                                    }
                                } catch (IOException e13) {
                                    e = e13;
                                    b.b("FileUtil", "readFile error. " + e);
                                    if (bufferedReader != null) {
                                        try {
                                            bufferedReader.close();
                                        } catch (IOException e14) {
                                            b.b("FileUtil", "readFile bufferedReader close error. " + e14);
                                        }
                                    }
                                    if (R != 0) {
                                        try {
                                            R.close();
                                        } catch (IOException e15) {
                                            b.b("FileUtil", "readFile inputStreamReader close error. " + e15);
                                        }
                                    }
                                    if (fileInputStream != 0) {
                                        try {
                                            fileInputStream.close();
                                        } catch (IOException e16) {
                                            b.b("FileUtil", "readFile fileInputStream close error. " + e16);
                                        }
                                    }
                                    if (reentrantReadWriteLock != null) {
                                        reentrantReadWriteLock.readLock().unlock();
                                    }
                                    fileInputStream = zExists;
                                    arrayList = null;
                                }
                            } catch (IOException e17) {
                                e = e17;
                                bufferedReader = null;
                            } catch (Throwable th) {
                                th = th;
                                if (bufferedReader3 != null) {
                                    try {
                                        bufferedReader3.close();
                                    } catch (IOException e18) {
                                        b.b("FileUtil", "readFile bufferedReader close error. " + e18);
                                    }
                                }
                                if (R != 0) {
                                    try {
                                        R.close();
                                    } catch (IOException e19) {
                                        b.b("FileUtil", "readFile inputStreamReader close error. " + e19);
                                    }
                                }
                                if (fileInputStream != 0) {
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException e20) {
                                        b.b("FileUtil", "readFile fileInputStream close error. " + e20);
                                    }
                                }
                                if (reentrantReadWriteLock == null) {
                                    throw th;
                                }
                                reentrantReadWriteLock.readLock().unlock();
                                throw th;
                            }
                        } catch (IOException e21) {
                            e = e21;
                            R = 0;
                            bufferedReader = null;
                        } catch (Throwable th2) {
                            th = th2;
                            R = 0;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader3 = bufferedReader2;
                    }
                } catch (IOException e22) {
                    e = e22;
                    R = 0;
                    fileInputStream = 0;
                    bufferedReader = null;
                } catch (Throwable th4) {
                    th = th4;
                    R = 0;
                    fileInputStream = 0;
                }
            } else {
                fileInputStream = zExists;
                arrayList = null;
            }
            if (arrayList != null) {
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    JSONObject jSONObject = new JSONObject((String) obj);
                    String strOptString = jSONObject.optString("cipher");
                    String strOptString2 = jSONObject.optString("iv");
                    y yVar = (strOptString.isEmpty() || strOptString2.isEmpty()) ? null : new y(Base64.decode(strOptString, 2), Base64.decode(strOptString2, 2));
                    if (yVar != null) {
                        j2.c cVar = new j2.c();
                        cVar.f6445c = (byte[]) yVar.f8691b;
                        cVar.f6444b = secretKeyA;
                        cVar.d = (byte[]) yVar.f8692c;
                        JSONObject jSONObject2 = new JSONObject(new String(h.a(cVar.a()), StandardCharsets.UTF_8));
                        String strOptString3 = jSONObject2.optString("alias");
                        String strOptString4 = jSONObject2.optString("alg");
                        String strOptString5 = jSONObject2.optString("pub_key");
                        String strOptString6 = jSONObject2.optString("priv_key");
                        if (strOptString3.isEmpty() || strOptString4.isEmpty() || strOptString5.isEmpty() || strOptString6.isEmpty()) {
                            b.d("Util", "jsonToKeyPair the key pair content is corrupted.");
                            iVar = null;
                        } else {
                            byte[] bArrDecode = Base64.decode(strOptString5, 2);
                            if (bArrDecode == null) {
                                throw new k2.c("publicKeyBytes is null");
                            }
                            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(strOptString4).generatePublic(new X509EncodedKeySpec(bArrDecode));
                            byte[] bArrDecode2 = Base64.decode(strOptString6, 2);
                            if (bArrDecode2 == null) {
                                throw new k2.c("privateKeyBytes is null");
                            }
                            KeyPair keyPair = new KeyPair(publicKeyGeneratePublic, KeyFactory.getInstance(strOptString4).generatePrivate(new PKCS8EncodedKeySpec(bArrDecode2)));
                            String strOptString7 = jSONObject2.optString("expire_date");
                            iVar = new i(11, keyPair, !strOptString7.isEmpty() ? new Date(Long.parseLong(strOptString7)) : null);
                        }
                        if (iVar != null) {
                            return iVar;
                        }
                    }
                }
            }
        }
        return null;
    }
}
