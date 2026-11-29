package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T3 {
    public static final T3 b = new T3(7);
    public static final T3 c = new T3(8);
    public static final T3 d = new T3(9);
    public static final T3 e = new T3(10);
    public static final T3 f = new T3(11);
    public final /* synthetic */ int a;

    public /* synthetic */ T3(int i) {
        this.a = i;
    }

    public static void a(com.oplus.systemui.plugins.seedling.engine.taskengine.h action, com.oplus.systemui.plugins.baseservice.common.d actionToken, Object obj, Throwable e2) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(actionToken, "actionToken");
        Intrinsics.checkNotNullParameter(e2, "e");
        com.oplus.systemui.plugins.seedling.engine.taskengine.c cVar = (com.oplus.systemui.plugins.seedling.engine.taskengine.c) action;
        com.oplus.systemui.plugins.common.util.o.B("StatusBar", "SimpleSceneBuilder", "action=" + cVar.i + " status=" + cVar.k() + " e=" + e2, 8);
        ((com.oplus.systemui.plugins.seedling.engine.taskengine.c) actionToken.c).j();
    }
}
