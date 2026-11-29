package com.oplus.drs.rom.sdk.comm.util;

import com.platform.usercenter.tools.device.OpenIDHelper;

/* JADX INFO: loaded from: classes.dex */
enum OpenIdUtils$IdKind {
    DUID(OpenIDHelper.DUID),
    OUID(OpenIDHelper.OUID);

    final String cacheKey;

    OpenIdUtils$IdKind(String str) {
        this.cacheKey = str;
    }
}
