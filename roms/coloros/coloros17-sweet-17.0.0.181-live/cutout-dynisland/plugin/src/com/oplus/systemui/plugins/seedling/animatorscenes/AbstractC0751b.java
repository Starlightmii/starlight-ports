package com.oplus.systemui.plugins.seedling.animatorscenes;

import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.wrapper.os.SystemProperties;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0751b {
    public static final ArrayList a = H6.T(1, 2);
    public static final LinkedHashMap b;
    public static final boolean c;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(AnimatorSceneType.SMALL_INSTANT_CARD_TO_SMALL_INSTANT_CARD_WITH_BLANK, AbstractC0594uc.w(1, 2));
        linkedHashMap.put(AnimatorSceneType.SMALL_INSTANT_CARD_TO_CAPSULE_WITH_BLANK, AbstractC0594uc.w(1, 2));
        linkedHashMap.put(AnimatorSceneType.CAPSULE_TO_SMALL_INSTANT_CARD_WITH_BLANK, AbstractC0594uc.w(2));
        b = linkedHashMap;
        c = SystemProperties.getBoolean("debug.systemui.seamless_transition.enable", true) && com.oplus.systemui.plugins.common.util.a.a();
    }

    public static boolean a() {
        if (!c) {
            return false;
        }
        Object obj = com.oplus.systemui.plugins.seedling.capsule.m.c;
        com.oplus.systemui.plugins.seedling.capsule.m mVarY = com.heytap.log.strategy.f.y();
        return mVarY != null && mVarY.a;
    }

    public static final boolean b(int i) {
        return a.contains(Integer.valueOf(i));
    }

    public static final boolean c(AnimatorSceneType animatorSceneType, int i) {
        Intrinsics.checkNotNullParameter(animatorSceneType, "animatorSceneType");
        Set set = (Set) b.get(animatorSceneType);
        if (set != null) {
            return set.contains(Integer.valueOf(i));
        }
        return false;
    }
}
