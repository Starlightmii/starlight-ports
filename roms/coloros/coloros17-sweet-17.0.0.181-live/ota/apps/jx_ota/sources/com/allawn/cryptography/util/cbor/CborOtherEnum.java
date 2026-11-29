package com.allawn.cryptography.util.cbor;

/* JADX INFO: loaded from: classes.dex */
public enum CborOtherEnum {
    SIMPLE_VALUE,
    SIMPLE_VALUE_FOLLOWING_BYTE,
    IEEE_754_HALF_PRECISION_FLOAT,
    IEEE_754_SINGLE_PRECISION_FLOAT,
    IEEE_754_DOUBLE_PRECISION_FLOAT,
    RESERVED,
    BREAK;

    public static CborOtherEnum getType(int i9) {
        int i10 = i9 & 31;
        if (i10 < 24) {
            return SIMPLE_VALUE;
        }
        if (i10 == 24) {
            return SIMPLE_VALUE_FOLLOWING_BYTE;
        }
        if (i10 == 25) {
            return IEEE_754_HALF_PRECISION_FLOAT;
        }
        if (i10 == 26) {
            return IEEE_754_SINGLE_PRECISION_FLOAT;
        }
        if (i10 == 27) {
            return IEEE_754_DOUBLE_PRECISION_FLOAT;
        }
        return i10 == 31 ? BREAK : RESERVED;
    }
}
