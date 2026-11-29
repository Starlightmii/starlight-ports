package com.heytap.nearx.protobuff.wire;

/* JADX INFO: loaded from: classes.dex */
final class Preconditions {
    private Preconditions() {
    }

    public static void checkNotNull(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }
}
