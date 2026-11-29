package com.allawn.cryptography.util.cbor;

/* JADX INFO: loaded from: classes.dex */
public enum CborSimpleValueEnum {
    FALSE(20),
    TRUE(21),
    NULL(22),
    UNDEFINED(23),
    RESERVED(0),
    UNASSIGNED(0);

    private final int mValue;

    CborSimpleValueEnum(int i9) {
        this.mValue = i9;
    }

    public static CborSimpleValueEnum getType(int i9) {
        switch (i9 & 31) {
            case 20:
                return FALSE;
            case 21:
                return TRUE;
            case 22:
                return NULL;
            case 23:
                return UNDEFINED;
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
                return RESERVED;
            default:
                return UNASSIGNED;
        }
    }

    public int getValue() {
        return this.mValue;
    }
}
