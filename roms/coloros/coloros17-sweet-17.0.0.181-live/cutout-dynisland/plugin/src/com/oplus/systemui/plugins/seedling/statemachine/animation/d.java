package com.oplus.systemui.plugins.seedling.statemachine.animation;

import com.oplus.systemui.plugins.seedling.animatorscenes.C0777o;
import com.oplus.systemui.plugins.seedling.engine.taskengine.h;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static h a(String sceneName, com.oplus.systemui.plugins.seedling.statemachine.event.b context) {
        c cVar;
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(context, "context");
        ConcurrentHashMap concurrentHashMap = a;
        if (concurrentHashMap.get(sceneName) == null || (cVar = (c) concurrentHashMap.get(sceneName)) == null) {
            return null;
        }
        return cVar.a(context);
    }

    public static void b(String sceneName, C0777o builder) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(builder, "builder");
        a.put(sceneName, builder);
    }
}
