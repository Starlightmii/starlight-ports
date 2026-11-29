package com.allawn.cryptography.security.cert;

import android.content.Context;
import androidx.view.b;
import androidx.view.e;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.entity.CipherContainer;
import com.allawn.cryptography.security.keystore.CryptoKeyStore;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.DateUtil;
import com.allawn.cryptography.util.FileUtil;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.LogUtil;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyException;
import java.security.KeyPair;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.security.spec.InvalidKeySpecException;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReadWriteLock;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import org.json.JSONException;
import org.json.JSONObject;
import sun.security.util.DerInputStream;
import sun.security.x509.AlgorithmId;
import sun.security.x509.CertificateAlgorithmId;
import sun.security.x509.CertificateExtensions;
import sun.security.x509.CertificateSerialNumber;
import sun.security.x509.CertificateValidity;
import sun.security.x509.CertificateVersion;
import sun.security.x509.CertificateX509Key;
import sun.security.x509.X500Name;
import sun.security.x509.X509CertImpl;
import sun.security.x509.X509CertInfo;

/* JADX INFO: loaded from: classes.dex */
public class SelfSignedCert {
    private static final String EC_SIGN_ALGORITHM = "SHA256withECDSA";
    private static final String FILE_FOLDER = "selfsignedcert";
    private static final String KEY_ALIAS = "_pki_otci_selfsigned_rootcert";
    private static final String RSA_SIGN_ALGORITHM = "SHA256withRSA";
    private static final String SUBJECT_SEPARATOR = ", ";
    private static final String TAG = "SelfSignedCert";
    private final Context mContext;
    private SecretKey mSecretKey;

    public SelfSignedCert(Context context) throws KeyException {
        this.mContext = context;
        init();
    }

    private byte[] decryptWithKeyStore(byte[] bArr, byte[] bArr2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, this.mSecretKey, new GCMParameterSpec(128, bArr2));
        return cipher.doFinal(bArr);
    }

    private CipherContainer encryptWithKeystore(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, this.mSecretKey);
        return new CipherContainer(cipher.doFinal(bArr), cipher.getIV());
    }

    private X509Certificate generateCertificate(PublicKey publicKey, long j2, long j3, String str, String str2, PrivateKey privateKey, boolean z10) throws CertificateException {
        try {
            X509CertInfo x509CertInfo = new X509CertInfo();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j2);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(j3);
            x509CertInfo.set(BRPluginConfig.VERSION, new CertificateVersion(2));
            x509CertInfo.set("serialNumber", new CertificateSerialNumber(new BigInteger(64, new SecureRandom())));
            x509CertInfo.set("issuer", new X500Name(str2));
            x509CertInfo.set("subject", new X500Name(str));
            x509CertInfo.set("validity", new CertificateValidity(calendar.getTime(), calendar2.getTime()));
            x509CertInfo.set("key", new CertificateX509Key(publicKey));
            x509CertInfo.set("algorithmID", new CertificateAlgorithmId(privateKey.getAlgorithm().equals(KeyUtil.EC) ? new AlgorithmId(CertOid.sha256WithECDSA_oid) : new AlgorithmId(CertOid.sha256WithRSAEncryption_oid)));
            if (z10) {
                x509CertInfo.set("extensions", new CertificateExtensions(new DerInputStream(new byte[]{48, 14, 48, 12, 6, 3, 85, 29, 19, 4, 5, 48, 3, 1, 1, -1})));
            }
            X509CertImpl x509CertImpl = new X509CertImpl(x509CertInfo);
            if (privateKey.getAlgorithm().equals(KeyUtil.EC)) {
                x509CertImpl.sign(privateKey, EC_SIGN_ALGORITHM);
            } else {
                x509CertImpl.sign(privateKey, RSA_SIGN_ALGORITHM);
            }
            return x509CertImpl;
        } catch (IOException | InvalidKeyException | NoSuchAlgorithmException | NoSuchProviderException | SignatureException | CertificateException e3) {
            throw new CertificateException("generateCertificate error. " + e3);
        } catch (NoClassDefFoundError e10) {
            throw new CertificateException("generateCertificate error, NoClassDefFound. " + e10);
        }
    }

    private String getRootCert(String str) {
        List<String> file = FileUtil.readFile(FileUtil.getFile(FileUtil.concat(FILE_FOLDER, str), this.mContext), null);
        if (file == null || file.size() != 1) {
            return null;
        }
        return file.get(0);
    }

    private String getSubject(SelfSignedParameters selfSignedParameters) {
        StringBuilder sb2 = new StringBuilder();
        if (selfSignedParameters.getCountryName() != null && !selfSignedParameters.getCountryName().isEmpty()) {
            sb2.append("C=" + selfSignedParameters.getCountryName());
        }
        if (selfSignedParameters.getStateProvinceName() != null && !selfSignedParameters.getStateProvinceName().isEmpty()) {
            String str = "ST=" + selfSignedParameters.getStateProvinceName();
            if (sb2.length() > 0) {
                sb2.append(SUBJECT_SEPARATOR);
                sb2.append(str);
            } else {
                sb2.append(str);
            }
        }
        if (selfSignedParameters.getLocalityName() != null && !selfSignedParameters.getLocalityName().isEmpty()) {
            String str2 = "L=" + selfSignedParameters.getLocalityName();
            if (sb2.length() > 0) {
                sb2.append(SUBJECT_SEPARATOR);
                sb2.append(str2);
            } else {
                sb2.append(str2);
            }
        }
        if (selfSignedParameters.getOrganizationName() != null && !selfSignedParameters.getOrganizationName().isEmpty()) {
            String str3 = "O=" + selfSignedParameters.getOrganizationName();
            if (sb2.length() > 0) {
                sb2.append(SUBJECT_SEPARATOR);
                sb2.append(str3);
            } else {
                sb2.append(str3);
            }
        }
        if (selfSignedParameters.getOrganizationUnitName() != null && !selfSignedParameters.getOrganizationUnitName().isEmpty()) {
            String str4 = "OU=" + selfSignedParameters.getOrganizationUnitName();
            if (sb2.length() > 0) {
                sb2.append(SUBJECT_SEPARATOR);
                sb2.append(str4);
            } else {
                sb2.append(str4);
            }
        }
        if (selfSignedParameters.getCommonName() != null) {
            for (String str5 : selfSignedParameters.getCommonName()) {
                String strD = e.D("CN=", str5);
                if (sb2.length() > 0) {
                    sb2.append(SUBJECT_SEPARATOR);
                    sb2.append(strD);
                } else {
                    sb2.append(strD);
                }
            }
        }
        if (selfSignedParameters.getEmailAddress() != null && !selfSignedParameters.getEmailAddress().isEmpty()) {
            String str6 = "emailAddress=" + selfSignedParameters.getEmailAddress();
            if (sb2.length() > 0) {
                sb2.append(SUBJECT_SEPARATOR);
                sb2.append(str6);
            } else {
                sb2.append(str6);
            }
        }
        return sb2.toString();
    }

    private void init() throws KeyException {
        try {
            this.mSecretKey = CryptoKeyStore.createOrGetSecretKey(KEY_ALIAS, new b(this, 5));
        } catch (IOException | InvalidAlgorithmParameterException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableEntryException | CertificateException e3) {
            throw new KeyException(e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$0() {
        FileUtil.delFileOrDir(FileUtil.getFile(FILE_FOLDER, this.mContext));
    }

    private void saveRootCert(String str, String str2) {
        FileUtil.writeFile(str2, FileUtil.concat(FILE_FOLDER, str), false, this.mContext, (ReadWriteLock) null);
    }

    public boolean containsRootCert(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("the root cert ID parameter must be non-null and not empty");
        }
        return FileUtil.getFile(FileUtil.concat(FILE_FOLDER, str), this.mContext).exists();
    }

    public boolean deleteRootCert(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("the root cert ID parameter must be non-null and not empty");
        }
        return FileUtil.getFile(FileUtil.concat(FILE_FOLDER, str), this.mContext).delete();
    }

    public X509Certificate exportRootCert(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("the root cert ID parameter must be non-null and not empty");
        }
        String rootCert = getRootCert(str);
        if (rootCert == null) {
            return null;
        }
        try {
            return CertUtils.readCertificate(Base64Utils.decodeFromString(new JSONObject(rootCert).getString(Constant.SP_CERT)));
        } catch (IOException | CertificateException | JSONException e3) {
            LogUtil.e(TAG, "exportRootCert error. " + e3);
            return null;
        }
    }

    public SelfSignedCertContainer initRootCert(SelfSignedParameters selfSignedParameters, String str) throws EncryptException {
        if (selfSignedParameters == null) {
            throw new IllegalArgumentException("the parameter must be non-null");
        }
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("the root cert ID parameter must be non-null and not empty");
        }
        try {
            String subject = getSubject(selfSignedParameters);
            SelfSignedCertAlgorithm certAlgorithm = selfSignedParameters.getCertAlgorithm();
            if (certAlgorithm == null) {
                certAlgorithm = SelfSignedCertAlgorithm.EC;
            }
            SelfSignedCertAlgorithm selfSignedCertAlgorithm = certAlgorithm;
            SelfSignedCertAlgorithm selfSignedCertAlgorithm2 = SelfSignedCertAlgorithm.EC;
            KeyPair keyPairGenerateEcKeyPair = selfSignedCertAlgorithm == selfSignedCertAlgorithm2 ? KeyUtil.generateEcKeyPair() : KeyUtil.generateRsaKeyPair();
            long jNow = selfSignedParameters.getStartTimeInMillis() == -1 ? DateUtil.now() : selfSignedParameters.getStartTimeInMillis();
            X509Certificate x509CertificateGenerateCertificate = generateCertificate(keyPairGenerateEcKeyPair.getPublic(), jNow, selfSignedParameters.getEndTimeInMillis() == -1 ? TimeUnit.DAYS.toMillis(365L) + jNow : selfSignedParameters.getEndTimeInMillis(), subject, subject, keyPairGenerateEcKeyPair.getPrivate(), true);
            x509CertificateGenerateCertificate.verify(keyPairGenerateEcKeyPair.getPublic());
            CipherContainer cipherContainerEncryptWithKeystore = encryptWithKeystore(keyPairGenerateEcKeyPair.getPrivate().getEncoded());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Constant.SP_CERT, Base64Utils.encodeToString(x509CertificateGenerateCertificate.getEncoded()));
            jSONObject.put(Constant.SP_PRIV, Base64Utils.encodeToString(cipherContainerEncryptWithKeystore.getCipher()));
            jSONObject.put("iv", Base64Utils.encodeToString(cipherContainerEncryptWithKeystore.getIv()));
            jSONObject.put(Constant.SP_ECC, selfSignedCertAlgorithm == selfSignedCertAlgorithm2);
            saveRootCert(str, jSONObject.toString());
            return new SelfSignedCertContainer(x509CertificateGenerateCertificate, keyPairGenerateEcKeyPair.getPrivate());
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchProviderException | SignatureException | CertificateException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException | JSONException e3) {
            LogUtil.e(TAG, "initRootCert error. " + e3);
            throw new EncryptException(e3);
        }
    }

    public SelfSignedCertContainer provisionEECert(SelfSignedParameters selfSignedParameters, String str) throws EncryptException {
        if (selfSignedParameters == null) {
            throw new IllegalArgumentException("the parameter must be non-null");
        }
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("the root cert ID parameter must be non-null and not empty");
        }
        try {
            String subject = getSubject(selfSignedParameters);
            String rootCert = getRootCert(str);
            if (rootCert == null) {
                throw new CertificateException("Root cert id is not exist.");
            }
            JSONObject jSONObject = new JSONObject(rootCert);
            String string = jSONObject.getString(Constant.SP_CERT);
            String string2 = jSONObject.getString(Constant.SP_PRIV);
            String string3 = jSONObject.getString("iv");
            boolean z10 = jSONObject.getBoolean(Constant.SP_ECC);
            byte[] bArrDecodeFromString = Base64Utils.decodeFromString(string);
            byte[] bArrDecryptWithKeyStore = decryptWithKeyStore(Base64Utils.decodeFromString(string2), Base64Utils.decodeFromString(string3));
            PrivateKey privateKeyBytesToPrivateKey = z10 ? KeyUtil.bytesToPrivateKey(bArrDecryptWithKeyStore, KeyUtil.EC) : KeyUtil.bytesToPrivateKey(bArrDecryptWithKeyStore, KeyUtil.RSA);
            X509Certificate certificate = CertUtils.readCertificate(bArrDecodeFromString);
            SelfSignedCertAlgorithm certAlgorithm = selfSignedParameters.getCertAlgorithm();
            if (certAlgorithm == null) {
                certAlgorithm = SelfSignedCertAlgorithm.EC;
            }
            KeyPair keyPairGenerateEcKeyPair = certAlgorithm == SelfSignedCertAlgorithm.EC ? KeyUtil.generateEcKeyPair() : KeyUtil.generateRsaKeyPair();
            long jNow = selfSignedParameters.getStartTimeInMillis() == -1 ? DateUtil.now() : selfSignedParameters.getStartTimeInMillis();
            X509Certificate x509CertificateGenerateCertificate = generateCertificate(keyPairGenerateEcKeyPair.getPublic(), jNow, selfSignedParameters.getEndTimeInMillis() == -1 ? TimeUnit.DAYS.toMillis(365L) + jNow : selfSignedParameters.getEndTimeInMillis(), subject, certificate.getIssuerX500Principal().getName(), privateKeyBytesToPrivateKey, false);
            x509CertificateGenerateCertificate.verify(certificate.getPublicKey());
            return new SelfSignedCertContainer(x509CertificateGenerateCertificate, keyPairGenerateEcKeyPair.getPrivate());
        } catch (IOException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchProviderException | SignatureException | CertificateException | InvalidKeySpecException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException | JSONException e3) {
            LogUtil.e(TAG, "provisionEECert error. " + e3);
            throw new EncryptException(e3);
        }
    }
}
