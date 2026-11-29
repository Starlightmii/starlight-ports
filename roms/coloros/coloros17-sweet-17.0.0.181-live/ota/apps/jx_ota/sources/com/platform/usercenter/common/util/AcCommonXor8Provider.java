package com.platform.usercenter.common.util;

/* JADX INFO: loaded from: classes2.dex */
public class AcCommonXor8Provider {
    public static String getNormalStrByDecryptXOR8(String str) {
        return AcXORUtils.encrypt(str, 8);
    }
}
