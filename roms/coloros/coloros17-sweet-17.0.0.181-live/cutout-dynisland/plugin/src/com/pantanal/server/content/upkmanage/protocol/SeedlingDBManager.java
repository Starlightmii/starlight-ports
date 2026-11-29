package com.pantanal.server.content.upkmanage.protocol;

import com.oplus.systemui.plugins.r8.C0245hp;
import com.oplus.systemui.plugins.r8.Wk;
import com.pantanal.server.content.upkmanage.database.SeedlingDatabase;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class SeedlingDBManager {
    public static final Wk Companion = new Wk();
    private static volatile SeedlingDBManager instance;
    private static SeedlingDatabase seedlingDatabase;
    private static C0245hp upkDao;

    public final C0245hp getUpkDao() {
        C0245hp c0245hp = upkDao;
        if (c0245hp != null) {
            return c0245hp;
        }
        Intrinsics.throwUninitializedPropertyAccessException("upkDao");
        return null;
    }
}
