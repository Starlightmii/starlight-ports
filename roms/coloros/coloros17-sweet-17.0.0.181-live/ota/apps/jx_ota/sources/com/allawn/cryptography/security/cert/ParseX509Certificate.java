package com.allawn.cryptography.security.cert;

import com.allawn.cryptography.util.LogUtil;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class ParseX509Certificate {
    private static final String SUBJECT_COMMON_NAME = "CN";
    private static final String SUBJECT_COUNTRY_NAME = "C";
    private static final String SUBJECT_EMAIL_ADDRESS = "emailAddress";
    private static final String SUBJECT_LOCALITY_NAME = "L";
    private static final String SUBJECT_ORGANIZATION_NAME = "O";
    private static final String SUBJECT_ORGANIZATION_UNIT_NAME = "OU";
    private static final String SUBJECT_REGEX = "([A-Z]+)=((?:\"[^\"]+\")|(?:[^,]+))";
    private static final String SUBJECT_STATE_PROVINCE_NAME = "ST";
    private static final String TAG = "ParsedCertificate";
    private final X509Certificate mCertificate;
    private List<String> mCommonName;
    private String mCountryName;
    private List<String> mDNSName;
    private String mEmailAddress;
    private String mLocalityName;
    private String mOrganizationName;
    private String mOrganizationUnitName;
    private String mStateProvinceName;
    private boolean isParsedSubject = false;
    private boolean isParsedDNS = false;

    public ParseX509Certificate(X509Certificate x509Certificate) {
        this.mCertificate = x509Certificate;
    }

    private void parseDNS() {
        if (this.isParsedDNS) {
            return;
        }
        if (this.mDNSName == null) {
            this.mDNSName = new ArrayList();
        }
        try {
            Collection<List<?>> subjectAlternativeNames = this.mCertificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames != null) {
                for (List<?> list : subjectAlternativeNames) {
                    if (2 == ((Integer) list.get(0)).intValue()) {
                        this.mDNSName.add((String) list.get(1));
                    }
                }
            }
            this.isParsedDNS = true;
        } catch (CertificateParsingException e3) {
            LogUtil.e(TAG, "parseDNS error parsing certificate. " + e3);
        }
    }

    private void parseSubject() {
        if (this.isParsedSubject) {
            return;
        }
        Matcher matcher = Pattern.compile(SUBJECT_REGEX).matcher(this.mCertificate.getSubjectX500Principal().getName());
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup2 != null) {
                strGroup2 = strGroup2.replaceAll("^\"|\"$|\\\\", "");
            }
            parseSubject1(strGroup, strGroup2);
        }
        this.isParsedSubject = true;
    }

    private void parseSubject1(String str, String str2) {
        if ("C".equals(str)) {
            this.mCountryName = str2;
            return;
        }
        if ("CN".equals(str)) {
            if (this.mCommonName == null) {
                this.mCommonName = new ArrayList();
            }
            this.mCommonName.add(str2);
            return;
        }
        if ("ST".equals(str)) {
            this.mStateProvinceName = str2;
            return;
        }
        if ("L".equals(str)) {
            this.mLocalityName = str2;
            return;
        }
        if ("OU".equals(str)) {
            this.mOrganizationUnitName = str2;
        } else if ("O".equals(str)) {
            this.mOrganizationName = str2;
        } else if (SUBJECT_EMAIL_ADDRESS.equals(str)) {
            this.mEmailAddress = str2;
        }
    }

    public List<String> getSubjectAltNamesDNS() {
        parseDNS();
        return this.mDNSName;
    }

    public List<String> getSubjectCommonName() {
        parseSubject();
        return this.mCommonName;
    }

    public String getSubjectCountryName() {
        parseSubject();
        return this.mCountryName;
    }

    public String getSubjectEmailAddress() {
        parseSubject();
        return this.mEmailAddress;
    }

    public String getSubjectLocalityName() {
        parseSubject();
        return this.mLocalityName;
    }

    public String getSubjectOrganizationName() {
        parseSubject();
        return this.mOrganizationName;
    }

    public String getSubjectOrganizationUnitName() {
        parseSubject();
        return this.mOrganizationUnitName;
    }

    public String getSubjectStateProvinceName() {
        parseSubject();
        return this.mStateProvinceName;
    }
}
