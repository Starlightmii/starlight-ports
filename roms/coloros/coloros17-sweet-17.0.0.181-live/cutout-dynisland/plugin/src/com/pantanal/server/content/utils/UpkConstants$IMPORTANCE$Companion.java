package com.pantanal.server.content.utils;

/* JADX INFO: loaded from: classes2.dex */
public final class UpkConstants$IMPORTANCE$Companion {
    static final /* synthetic */ UpkConstants$IMPORTANCE$Companion $$INSTANCE = new UpkConstants$IMPORTANCE$Companion();
    public static final int IMPORTANCE_1 = 1;
    public static final int IMPORTANCE_2 = 2;
    public static final int IMPORTANCE_3 = 3;
    public static final int IMPORTANCE_4 = 4;
    public static final int IMPORTANCE_5 = 5;

    private UpkConstants$IMPORTANCE$Companion() {
    }

    public final boolean shouldShowInEntrance(int i, int i2) {
        if (i == 1 || i == 2) {
            return i2 >= 1;
        }
        if (i != 4) {
            if (i == 8) {
                return i2 >= 4;
            }
            if (i != 16) {
                if (i == 128) {
                    return i2 >= 5;
                }
                if (i != 256 && i != 512) {
                    return false;
                }
            }
        }
        return i2 >= 3;
    }
}
