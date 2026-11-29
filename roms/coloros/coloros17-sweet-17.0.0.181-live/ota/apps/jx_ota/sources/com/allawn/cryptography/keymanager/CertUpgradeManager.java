package com.allawn.cryptography.keymanager;

import android.content.Context;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.keymanager.entity.UpgradeCertResponse;
import com.allawn.cryptography.security.cert.CertUtils;
import com.allawn.cryptography.security.cert.CertificateTrustManager;
import com.allawn.cryptography.security.cert.TrustCAListEnum;
import com.allawn.cryptography.util.HttpUtil;
import com.allawn.cryptography.util.LogUtil;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CertUpgradeManager {
    private static final String BIZ_TAG = "biz";
    private static final String BODY_DATA = "data";
    private static final String CERTS_VERSION_TAG = "version";
    private static final String ENCRYPT_CERT = "cert4Encrypt";
    private static final String SIGN_CERT = "cert4Sign";
    private static final String TAG = "CertUpgradeManager";
    private static final String UPGRADE_BY_VERSION_PATH = "/crypto/cert/fetchByVersion";
    private static final String UPGRADE_PATH = "/crypto/cert/upgrade";
    private static final int UPGRADE_STATUS_NOT_MODIFIED_V1 = 304;
    private static final int UPGRADE_STATUS_NOT_MODIFIED_V2 = 3001403;
    private String mBiz;
    private final Context mContext;
    private String mHostname;
    private long mVersion = 0;

    public CertUpgradeManager(Context context) {
        this.mContext = context;
    }

    private void checkParameter() throws InvalidArgumentException {
        if (this.mHostname == null) {
            throw new InvalidArgumentException("Hostname cannot be empty");
        }
        if (this.mBiz == null) {
            throw new InvalidArgumentException("Biz name cannot be empty");
        }
    }

    private UpgradeCertResponse extractCertificate(String str, UpgradeCertResponse upgradeCertResponse) throws JSONException, IOException, CertificateException {
        JSONObject jSONObject = new JSONObject(str).getJSONObject("data");
        String string = jSONObject.getString(SIGN_CERT);
        String string2 = jSONObject.getString(ENCRYPT_CERT);
        long j2 = jSONObject.getLong("version");
        Charset charset = StandardCharsets.UTF_8;
        X509Certificate certificate = CertUtils.readCertificate(string.getBytes(charset));
        X509Certificate certificate2 = CertUtils.readCertificate(string2.getBytes(charset));
        CertificateTrustManager certificateTrustManager = new CertificateTrustManager(TrustCAListEnum.OPLUS_LIST);
        certificateTrustManager.setContext(this.mContext);
        try {
            certificateTrustManager.check(certificate);
            certificateTrustManager.check(certificate2);
            LogUtil.d(TAG, "extractCertificate request " + this.mBiz + " certificate online succeed and certificate verification passed");
            upgradeCertResponse.assign(this.mBiz, certificate, certificate2, j2);
            return upgradeCertResponse;
        } catch (CertificateException e3) {
            LogUtil.d(TAG, "extractCertificate " + this.mBiz + " certificate online succeed but certificate verification failed." + e3);
            throw e3;
        }
    }

    private UpgradeCertResponse post(String str, String str2, UpgradeCertResponse upgradeCertResponse) throws JSONException, IOException, CertificateException {
        HttpUtil.HttpResponse httpResponsePostAndGetBody = HttpUtil.postAndGetBody(str2, str);
        if (httpResponsePostAndGetBody.isSuccess()) {
            LogUtil.d(TAG, "post ok");
            return extractCertificate(httpResponsePostAndGetBody.getBody(), upgradeCertResponse);
        }
        if (httpResponsePostAndGetBody.getCode() == 304 || httpResponsePostAndGetBody.getCode() == UPGRADE_STATUS_NOT_MODIFIED_V2) {
            LogUtil.d(TAG, "post not modified");
            return upgradeCertResponse;
        }
        throw new IOException("Upgrade certificate post error: " + httpResponsePostAndGetBody.getBody());
    }

    public void setBiz(String str) {
        this.mBiz = str;
    }

    public void setHostname(String str) {
        this.mHostname = str;
    }

    public void setVersion(long j2) {
        this.mVersion = j2;
    }

    public UpgradeCertResponse upgradeCert() throws JSONException, InvalidArgumentException, IOException, CertificateException {
        checkParameter();
        String strOrganizeURL = HttpUtil.organizeURL(this.mHostname, UPGRADE_PATH);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(BIZ_TAG, this.mBiz);
        long j2 = this.mVersion;
        if (j2 != 0) {
            jSONObject.put("version", j2);
        }
        LogUtil.d(TAG, "upgradeCert start to request " + this.mBiz + " certificate online");
        return post(strOrganizeURL, jSONObject.toString(), new UpgradeCertResponse());
    }

    public void upgradeCertByVersion(UpgradeCertResponse upgradeCertResponse) throws JSONException, InvalidArgumentException, IOException, CertificateException {
        if (upgradeCertResponse == null) {
            throw new InvalidArgumentException("UpgradeCertResponse cannot be empty");
        }
        checkParameter();
        String strOrganizeURL = HttpUtil.organizeURL(this.mHostname, UPGRADE_BY_VERSION_PATH);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(BIZ_TAG, this.mBiz);
        jSONObject.put("version", this.mVersion);
        LogUtil.d(TAG, "upgradeCertByVersion start to request " + this.mBiz + " certificate online");
        post(strOrganizeURL, jSONObject.toString(), upgradeCertResponse);
    }
}
