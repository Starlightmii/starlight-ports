package com.oplusos.romupdate.utils;

import com.heytap.mcssdk.constant.b;
import defpackage.rd;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
class AesEncryptUtils$JsonRequest {

    @rd(b.D)
    String mParams;

    @rd("version")
    String mVersion;

    public AesEncryptUtils$JsonRequest(String str, String str2) {
        this.mParams = str;
        this.mVersion = str2;
    }

    public AesEncryptUtils$JsonRequest(String str) {
        this.mParams = str;
    }
}
