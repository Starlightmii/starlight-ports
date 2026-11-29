package com.oplus.ota.util.livenotice;

import android.content.Intent;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class IntentRes extends BaseRes {
    private static final Set<ResType> ALLOWED_TYPES = new HashSet(Arrays.asList(ResType.INTENT, ResType.PENDING_INTENT));

    public IntentRes(ResType resType, String str) {
        super(resType, str);
        validateType(resType);
    }

    public static IntentRes intent(Intent intent) {
        return new IntentRes(ResType.INTENT, intent.toUri(0));
    }

    public static IntentRes pendingIntent(String str) {
        return new IntentRes(ResType.PENDING_INTENT, str);
    }

    private static void validateType(ResType resType) {
        Set<ResType> set = ALLOWED_TYPES;
        if (set.contains(resType)) {
            return;
        }
        throw new IllegalArgumentException("IntentRes only supports types: " + set);
    }

    public boolean isIntent() {
        return getType() == ResType.INTENT;
    }
}
