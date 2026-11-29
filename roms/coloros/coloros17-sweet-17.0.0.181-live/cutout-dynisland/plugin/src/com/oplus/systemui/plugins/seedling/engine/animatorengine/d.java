package com.oplus.systemui.plugins.seedling.engine.animatorengine;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public final h a;
    public final o b;
    public final /* synthetic */ com.heytap.log.appender.a c;

    public d(com.heytap.log.appender.a aVar, h scene, o context) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = aVar;
        this.a = scene;
        this.b = context;
        System.currentTimeMillis();
    }
}
