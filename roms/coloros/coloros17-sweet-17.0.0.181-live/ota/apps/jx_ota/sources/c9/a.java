package c9;

import com.allawn.cryptography.entity.CertParameters;
import com.allawn.cryptography.security.attestation.AttestationProperties;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f2881a;

    static {
        HashMap map = new HashMap();
        f2881a = map;
        map.put("CN", "CN");
        map.put("IN", "IN");
        String[] strArr = {"PR", "PS", "PW", "PY", "QA", "AD", "AE", "AF", "AG", "AI", "AL", "AM", "AO", "AQ", "AR", "AS", "RE", "AU", "AW", "AX", "AZ", "BB", "BD", "BF", "RW", "BH", "BI", "BJ", "BL", "BM", "BN", "BO", "SA", "BQ", "SB", "BR", "SC", "BS", "SD", "BT", "BV", "SG", "BW", "SH", "BY", "SJ", "BZ", "SL", "SM", "SN", "SO", "CA", "SR", "CC", "SS", CertParameters.STATE_PROVICE, "CD", "CF", "SV", "CG", "SY", "CI", "SZ", "CK", "CL", "CM", "CO", "CR", "TC", "TD", "CU", "TF", "CV", "TG", "TH", "CX", "TJ", "TK"};
        for (int i9 = 0; i9 < 78; i9++) {
            f2881a.put(strArr[i9], "SG");
        }
        f2881a.put("RU", "RU");
        String[] strArr2 = {"DE", "NO", "RS", "BE", "FI", "PT", "BG", "DK", "LT", "LU", "LV", "HR", "FR", "HU", AttestationProperties.SE, "SI", "SK", "GB", "IE", "EE", "CH", "MT", "IS", "GR", "IT", "ES", "AT", "CY", "CZ", "PL", "RO", "LI", "NL", "TR", "BA", "EUEX"};
        for (int i10 = 0; i10 < 36; i10++) {
            f2881a.put(strArr2[i10], "EU");
        }
    }
}
