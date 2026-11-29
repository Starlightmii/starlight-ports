package com.allawn.cryptography.security.cert;

import com.allawn.cryptography.teesdk.ResultParser;
import sun.security.util.ObjectIdentifier;

/* JADX INFO: loaded from: classes.dex */
public class CertOid {
    public static final ObjectIdentifier sha256WithECDSA_oid = oid(1, 2, 840, ResultParser.CE_ERROR_CMD_ID_NOT_SUPPORT, 4, 3, 2);
    public static final ObjectIdentifier sha256WithRSAEncryption_oid = oid(1, 2, 840, 113549, 1, 1, 11);

    private static ObjectIdentifier oid(int... iArr) {
        return ObjectIdentifier.newInternal(iArr);
    }
}
