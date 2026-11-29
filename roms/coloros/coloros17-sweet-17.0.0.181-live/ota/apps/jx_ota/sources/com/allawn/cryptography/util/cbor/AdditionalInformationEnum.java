package com.allawn.cryptography.util.cbor;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
public enum AdditionalInformationEnum {
    DIRECT(0),
    ONE_BYTE(24),
    TWO_BYTES(25),
    FOUR_BYTES(26),
    EIGHT_BYTES(27),
    RESERVED(28),
    INDEFINITE(31);

    private final int mValue;

    AdditionalInformationEnum(int i9) {
        this.mValue = i9;
    }

    public static AdditionalInformationEnum getAdditionalInfo(int i9) throws CborException {
        int i10 = i9 & 31;
        if (i10 < 24) {
            return DIRECT;
        }
        if (i10 == 24) {
            return ONE_BYTE;
        }
        if (i10 == 25) {
            return TWO_BYTES;
        }
        if (i10 == 26) {
            return FOUR_BYTES;
        }
        if (i10 == 27) {
            return EIGHT_BYTES;
        }
        if (i10 == 31) {
            return INDEFINITE;
        }
        throw new CborException(e.f(i10, "Undefined additional info value "));
    }

    public int getValue() {
        return this.mValue;
    }
}
