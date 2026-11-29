package com.oplus.pantanal.log.common;

/* JADX INFO: loaded from: classes2.dex */
public final class OLogLevel {
    public static final int ALL = 1;
    public static final int DEBUG = 3;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    public static final OLogLevel INSTANCE = new OLogLevel();
    public static final int NONE = 7;
    public static final int VERBOSE = 2;
    public static final int WARNING = 5;

    private OLogLevel() {
    }

    public final String getShortLevelName(int i) {
        if (i == 2) {
            return "V";
        }
        if (i == 3) {
            return "D";
        }
        if (i == 4) {
            return "I";
        }
        if (i != 5) {
            return i != 6 ? "" : "E";
        }
        return "W";
    }
}
