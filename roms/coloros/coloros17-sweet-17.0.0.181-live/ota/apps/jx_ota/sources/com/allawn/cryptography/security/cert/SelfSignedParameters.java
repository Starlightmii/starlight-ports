package com.allawn.cryptography.security.cert;

import com.allawn.cryptography.util.DateUtil;

/* JADX INFO: loaded from: classes.dex */
public class SelfSignedParameters {
    private SelfSignedCertAlgorithm certAlgorithm;
    private final String[] commonName;
    private final String countryName;
    private final String emailAddress;
    private final long endTimeInMillis;
    private final String localityName;
    private final String organizationName;
    private final String organizationUnitName;
    private final long startTimeInMillis;
    private final String stateProvinceName;

    public static class Builder {
        private String countryName = null;
        private String stateProvinceName = null;
        private String localityName = null;
        private String organizationName = null;
        private String organizationUnitName = null;
        private String[] commonName = null;
        private String emailAddress = null;
        private long startTimeInMillis = -1;
        private long endTimeInMillis = -1;
        private SelfSignedCertAlgorithm certAlgorithm = null;

        public SelfSignedParameters build() {
            String[] strArr = this.commonName;
            if (strArr == null) {
                throw new IllegalArgumentException("Common name not set. Please set the common name for the certificate.");
            }
            for (String str : strArr) {
                if (str != null && !str.isEmpty()) {
                    if (this.endTimeInMillis != -1) {
                        long jNow = this.startTimeInMillis;
                        if (jNow == -1) {
                            jNow = DateUtil.now();
                        }
                        if (jNow >= this.endTimeInMillis) {
                            throw new IllegalArgumentException("End date before start date.");
                        }
                    }
                    return new SelfSignedParameters(this);
                }
            }
            throw new IllegalArgumentException("Common name must be not empty.");
        }

        public Builder setCertAlgorithm(SelfSignedCertAlgorithm selfSignedCertAlgorithm) {
            this.certAlgorithm = selfSignedCertAlgorithm;
            return this;
        }

        public Builder setCommonName(String... strArr) {
            this.commonName = strArr;
            return this;
        }

        public Builder setCountryName(String str) {
            this.countryName = str;
            return this;
        }

        public Builder setEmailAddress(String str) {
            this.emailAddress = str;
            return this;
        }

        public Builder setEndTimeInMillis(long j2) {
            this.endTimeInMillis = j2;
            return this;
        }

        public Builder setLocalityName(String str) {
            this.localityName = str;
            return this;
        }

        public Builder setOrganizationName(String str) {
            this.organizationName = str;
            return this;
        }

        public Builder setOrganizationUnitName(String str) {
            this.organizationUnitName = str;
            return this;
        }

        public Builder setStartTimeInMillis(long j2) {
            this.startTimeInMillis = j2;
            return this;
        }

        public Builder setStateProvinceName(String str) {
            this.stateProvinceName = str;
            return this;
        }
    }

    public SelfSignedParameters(Builder builder) {
        this.countryName = builder.countryName;
        this.stateProvinceName = builder.stateProvinceName;
        this.localityName = builder.localityName;
        this.organizationName = builder.organizationName;
        this.organizationUnitName = builder.organizationUnitName;
        this.commonName = builder.commonName;
        this.emailAddress = builder.emailAddress;
        this.startTimeInMillis = builder.startTimeInMillis;
        this.endTimeInMillis = builder.endTimeInMillis;
        this.certAlgorithm = builder.certAlgorithm;
    }

    public SelfSignedCertAlgorithm getCertAlgorithm() {
        return this.certAlgorithm;
    }

    public String[] getCommonName() {
        return this.commonName;
    }

    public String getCountryName() {
        return this.countryName;
    }

    public String getEmailAddress() {
        return this.emailAddress;
    }

    public long getEndTimeInMillis() {
        return this.endTimeInMillis;
    }

    public String getLocalityName() {
        return this.localityName;
    }

    public String getOrganizationName() {
        return this.organizationName;
    }

    public String getOrganizationUnitName() {
        return this.organizationUnitName;
    }

    public long getStartTimeInMillis() {
        return this.startTimeInMillis;
    }

    public String getStateProvinceName() {
        return this.stateProvinceName;
    }
}
