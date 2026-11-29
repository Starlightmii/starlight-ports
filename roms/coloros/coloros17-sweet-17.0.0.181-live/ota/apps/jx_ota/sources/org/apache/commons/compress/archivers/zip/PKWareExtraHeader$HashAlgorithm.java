package org.apache.commons.compress.archivers.zip;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum PKWareExtraHeader$HashAlgorithm {
    NONE(0),
    CRC32(1),
    MD5(32771),
    SHA1(32772),
    RIPEND160(32775),
    SHA256(32780),
    SHA384(32781),
    SHA512(32782);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f12273a;
    private final int code;

    static {
        HashMap map = new HashMap();
        for (PKWareExtraHeader$HashAlgorithm pKWareExtraHeader$HashAlgorithm : values()) {
            map.put(Integer.valueOf(pKWareExtraHeader$HashAlgorithm.getCode()), pKWareExtraHeader$HashAlgorithm);
        }
        f12273a = Collections.unmodifiableMap(map);
    }

    PKWareExtraHeader$HashAlgorithm(int i9) {
        this.code = i9;
    }

    public static PKWareExtraHeader$HashAlgorithm getAlgorithmByCode(int i9) {
        return (PKWareExtraHeader$HashAlgorithm) f12273a.get(Integer.valueOf(i9));
    }

    public int getCode() {
        return this.code;
    }
}
