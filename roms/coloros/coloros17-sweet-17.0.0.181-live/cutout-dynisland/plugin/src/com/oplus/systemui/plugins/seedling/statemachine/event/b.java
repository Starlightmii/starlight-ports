package com.oplus.systemui.plugins.seedling.statemachine.event;

import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.seedling.animatorscenes.AnimatorSceneType;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.AbstractC0825d;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.m;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.q;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final m a;
    public q b;
    public final ArrayList c;
    public final ArrayList d;
    public final ArrayList e;
    public final com.heytap.log.appender.a f;
    public C0822a g;
    public boolean h;
    public int i;
    public AnimatorSceneType j;
    public AnimatorSceneType k;
    public boolean l;
    public boolean m;
    public AnimatorStatus n;

    public b(m config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new com.heytap.log.appender.a();
        this.i = 2;
        AnimatorSceneType animatorSceneType = AnimatorSceneType.NONE;
        this.j = animatorSceneType;
        this.k = animatorSceneType;
        this.m = true;
        this.n = AnimatorStatus.c;
    }

    public static boolean b() {
        return com.oplus.systemui.plugins.seedling.state.q.i.D().c.b;
    }

    public final C0822a a() {
        q qVar = this.b;
        Intrinsics.checkNotNull(qVar);
        return (C0822a) qVar.g.get();
    }

    public final AbstractC0825d c() {
        q qVar = this.b;
        Intrinsics.checkNotNull(qVar);
        return qVar.h((String) L6.c0(this.d));
    }

    public final void d(ArrayList arrayList, Object obj) {
        if (arrayList.size() > this.a.c) {
            arrayList.removeLast();
        }
        arrayList.add(0, obj);
    }

    public final void e(AnimatorSceneType scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        AnimatorSceneType animatorSceneType = this.j;
        if (scene != animatorSceneType) {
            o.t("Engine", "SeedlingContext", "setScene: scene=" + scene + " oldScene=" + animatorSceneType);
            this.k = this.j;
            this.j = scene;
            this.l = false;
        }
    }

    public final void f(AnimatorSceneType scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene == this.j) {
            o.t("Engine", "SeedlingContext", "setSceneInterruptEnable: scene=" + scene + " interrupt=true");
            this.l = true;
        }
    }
}
