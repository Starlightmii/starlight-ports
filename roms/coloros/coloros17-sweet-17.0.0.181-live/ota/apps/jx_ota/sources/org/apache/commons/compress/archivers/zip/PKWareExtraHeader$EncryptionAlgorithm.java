package org.apache.commons.compress.archivers.zip;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum PKWareExtraHeader$EncryptionAlgorithm {
    DES(26113),
    RC2pre52(26114),
    TripleDES168(26115),
    TripleDES192(26121),
    AES128(26126),
    AES192(26127),
    AES256(26128),
    RC2(26370),
    RC4(26625),
    UNKNOWN(65535);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f12271a;
    private final int code;

    static {
        HashMap map = new HashMap();
        for (PKWareExtraHeader$EncryptionAlgorithm pKWareExtraHeader$EncryptionAlgorithm : values()) {
            map.put(Integer.valueOf(pKWareExtraHeader$EncryptionAlgorithm.getCode()), pKWareExtraHeader$EncryptionAlgorithm);
        }
        f12271a = Collections.unmodifiableMap(map);
    }

    PKWareExtraHeader$EncryptionAlgorithm(int i9) {
        this.code = i9;
    }

    public static PKWareExtraHeader$EncryptionAlgorithm getAlgorithmByCode(int i9) {
        return (PKWareExtraHeader$EncryptionAlgorithm) f12271a.get(Integer.valueOf(i9));
    }

    public int getCode() {
        return this.code;
    }
}
