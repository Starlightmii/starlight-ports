package com.allawn.cryptography.entity;

import android.content.Context;
import com.allawn.cryptography.exception.InvalidArgumentException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class CertParameters {
    public static final String COMMON_NAME = "CN";
    public static final String COUNTRY = "C";
    public static final String LOCALITY = "L";
    public static final String ORGANIZATION_NAME = "O";
    public static final String OTHER_CONTENT = "OU";
    public static final String STATE_PROVICE = "ST";
    private final Context mContext;
    private final X509Certificate mEndCertificate;
    private final X509Certificate[] mIntermediateCAs;
    private final X509Certificate[] mRootCAs;
    private final String mTargetDns;
    private final Map<String, String> mTargetIssuer;
    private final Map<String, String> mTargetSubject;
    private final TrustCAListEnum mTrustCAMode;

    public static class Builder {
        private Context mContext = null;
        private TrustCAListEnum mTrustCAMode = TrustCAListEnum.OPLUS_LIST;
        private X509Certificate[] mRootCAs = null;
        private X509Certificate[] mIntermediateCAs = null;
        private X509Certificate mEndCertificate = null;
        private String mTargetDns = null;
        private String mTargetIssuerCN = null;
        private String mTargetIssuerOU = null;
        private String mTargetIssuerO = null;
        private String mTargetIssuerC = null;
        private String mTargetIssuerL = null;
        private String mTargetIssuerS = null;
        private String mTargetSubjectCN = null;
        private String mTargetSubjectOU = null;
        private String mTargetSubjectO = null;
        private String mTargetSubjectC = null;
        private String mTargetSubjectL = null;
        private String mTargetSubjectS = null;

        private static void checkEmpty(Object... objArr) throws InvalidArgumentException {
            if (objArr == null) {
                throw new InvalidArgumentException("The setting parameter cannot be null");
            }
            for (Object obj : objArr) {
                if (obj == null) {
                    throw new InvalidArgumentException("The setting parameter cannot be null");
                }
            }
        }

        public CertParameters build() throws InvalidArgumentException {
            CertParameters certParameters = new CertParameters(this);
            if (certParameters.mEndCertificate != null) {
                return certParameters;
            }
            throw new InvalidArgumentException("The endCertificate has not been set, please set the endCertificate");
        }

        public Builder setContext(Context context) {
            this.mContext = context;
            return this;
        }

        public Builder setEndCertificate(X509Certificate x509Certificate) throws InvalidArgumentException {
            checkEmpty(x509Certificate);
            this.mEndCertificate = x509Certificate;
            return this;
        }

        public Builder setIntermediateCAs(X509Certificate... x509CertificateArr) throws InvalidArgumentException {
            checkEmpty(x509CertificateArr);
            this.mIntermediateCAs = (X509Certificate[]) Arrays.asList(x509CertificateArr).toArray(new X509Certificate[0]);
            return this;
        }

        public Builder setRootCAs(X509Certificate... x509CertificateArr) throws InvalidArgumentException {
            checkEmpty(x509CertificateArr);
            this.mRootCAs = (X509Certificate[]) Arrays.asList(x509CertificateArr).toArray(new X509Certificate[0]);
            return this;
        }

        public Builder setTargetDns(String str) throws InvalidArgumentException {
            checkEmpty(str);
            this.mTargetDns = str;
            return this;
        }

        public Builder setTargetIssuerC(String str) throws InvalidArgumentException {
            checkEmpty(str);
            this.mTargetIssuerC = str;
            return this;
        }

        public Builder setTargetIssuerCN(String str) throws InvalidArgumentException {
            checkEmpty(str);
            this.mTargetIssuerCN = str;
            return this;
        }

        public Builder setTargetIssuerL(String str) throws InvalidArgumentException {
            checkEmpty(str);
            this.mTargetIssuerL = str;
            return this;
        }

        public Builder setTargetIssuerO(String str) throws InvalidArgumentException {
            checkEmpty(str);
            this.mTargetIssuerO = str;
            return this;
        }

        public Builder setTargetIssuerOU(String str) throws InvalidArgumentException {
            checkEmpty(str);
            this.mTargetIssuerOU = str;
            return this;
        }

        public Builder setTargetIssuerS(String str) throws InvalidArgumentException {
            checkEmpty(str);
            this.mTargetIssuerS = str;
            return this;
        }

        public Builder setTargetSubjectC(String str) throws InvalidArgumentException {
            checkEmpty(str);
            this.mTargetSubjectC = str;
            return this;
        }

        public Builder setTargetSubjectCN(String str) throws InvalidArgumentException {
            checkEmpty(str);
            this.mTargetSubjectCN = str;
            return this;
        }

        public Builder setTargetSubjectL(String str) throws InvalidArgumentException {
            checkEmpty(str);
            this.mTargetSubjectL = str;
            return this;
        }

        public Builder setTargetSubjectO(String str) throws InvalidArgumentException {
            checkEmpty(str);
            this.mTargetSubjectO = str;
            return this;
        }

        public Builder setTargetSubjectOU(String str) throws InvalidArgumentException {
            checkEmpty(str);
            this.mTargetSubjectOU = str;
            return this;
        }

        public Builder setTargetSubjectS(String str) throws InvalidArgumentException {
            checkEmpty(str);
            this.mTargetSubjectS = str;
            return this;
        }

        public Builder setTrustCAMode(TrustCAListEnum trustCAListEnum) {
            this.mTrustCAMode = trustCAListEnum;
            return this;
        }
    }

    public enum TrustCAListEnum {
        OPLUS_LIST,
        THIRD_PARTY_LIST,
        SYSTEM_LIST
    }

    public Context getContext() {
        return this.mContext;
    }

    public X509Certificate getEndCertificate() {
        return this.mEndCertificate;
    }

    public X509Certificate[] getIntermediateCAs() {
        return this.mIntermediateCAs;
    }

    public X509Certificate[] getRootCAs() {
        return this.mRootCAs;
    }

    public String getTargetDns() {
        return this.mTargetDns;
    }

    public Map<String, String> getTargetIssuer() {
        return this.mTargetIssuer;
    }

    public Map<String, String> getTargetSubject() {
        return this.mTargetSubject;
    }

    public TrustCAListEnum getTrustCAMode() {
        return this.mTrustCAMode;
    }

    private CertParameters(Builder builder) {
        this.mContext = builder.mContext;
        this.mTrustCAMode = builder.mTrustCAMode;
        this.mRootCAs = builder.mRootCAs;
        this.mIntermediateCAs = builder.mIntermediateCAs;
        this.mEndCertificate = builder.mEndCertificate;
        this.mTargetDns = builder.mTargetDns;
        HashMap map = new HashMap();
        map.put("CN", builder.mTargetIssuerCN);
        map.put(ORGANIZATION_NAME, builder.mTargetIssuerO);
        map.put(LOCALITY, builder.mTargetIssuerL);
        map.put(STATE_PROVICE, builder.mTargetIssuerS);
        map.put(COUNTRY, builder.mTargetIssuerC);
        map.put(OTHER_CONTENT, builder.mTargetIssuerOU);
        this.mTargetIssuer = map;
        HashMap map2 = new HashMap();
        map2.put("CN", builder.mTargetSubjectCN);
        map2.put(ORGANIZATION_NAME, builder.mTargetSubjectO);
        map2.put(LOCALITY, builder.mTargetSubjectL);
        map2.put(STATE_PROVICE, builder.mTargetSubjectS);
        map2.put(COUNTRY, builder.mTargetSubjectC);
        map2.put(OTHER_CONTENT, builder.mTargetSubjectOU);
        this.mTargetSubject = map2;
    }
}
