package com.allawn.cryptography.teesdk.type;

import androidx.view.e;
import com.allawn.cryptography.exception.InvalidAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
public enum HmacAlg {
    HMAC_SHA1("sha1", 1),
    HMAC_SHA256("sha256", 2),
    HMAC_SHA384("sha384", 3),
    HMAC_SHA512("sha512", 4);

    private final int mCode;
    private final String mName;

    HmacAlg(String str, int i9) {
        this.mName = str;
        this.mCode = i9;
    }

    public static HmacAlg get(String str) throws InvalidAlgorithmException {
        String lowerCase = str.toLowerCase();
        for (HmacAlg hmacAlg : values()) {
            if (hmacAlg.getName().equals(lowerCase)) {
                return hmacAlg;
            }
        }
        throw new InvalidAlgorithmException(e.D("Do not support algorithm: ", lowerCase));
    }

    public int getCode() {
        return this.mCode;
    }

    public String getName() {
        return this.mName;
    }

    public static HmacAlg get(int i9) throws InvalidAlgorithmException {
        for (HmacAlg hmacAlg : values()) {
            if (hmacAlg.getCode() == i9) {
                return hmacAlg;
            }
        }
        throw new InvalidAlgorithmException(e.f(i9, "Do not support algorithm code: "));
    }
}
