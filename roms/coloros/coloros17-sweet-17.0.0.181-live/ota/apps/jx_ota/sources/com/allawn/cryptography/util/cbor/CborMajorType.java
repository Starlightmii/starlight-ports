package com.allawn.cryptography.util.cbor;

/* JADX INFO: loaded from: classes.dex */
public final class CborMajorType {
    public static final int ARRAY = 4;
    public static final int BYTE_STRING = 2;
    public static final int INVALID = -1;
    public static final int MAP = 5;
    public static final int NEGATIVE_INTEGER = 1;
    public static final int OTHER = 7;
    public static final int TAG = 6;
    public static final int TEXT_STRING = 3;
    public static final int UNSIGNED_INTEGER = 0;

    private CborMajorType() {
    }

    public static int getMajorType(int i9) {
        switch (i9 >> 5) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            default:
                return -1;
        }
    }
}
