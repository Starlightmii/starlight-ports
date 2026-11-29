package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import com.oplus.systemui.plugins.seedling.plugin.process.CallHandler;
import com.oplus.uah.UAHResClient;
import com.oplus.view.IJankManager;
import com.oplus.view.JankManager;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A0 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ C0 c;

    public /* synthetic */ A0(C0 c0, int i) {
        this.b = i;
        this.c = c0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UAHResClient uAHResClient;
        switch (this.b) {
            case 0:
                C0 c0 = this.c;
                c0.getClass();
                com.oplus.systemui.plugins.baseservice.g gVar = com.oplus.systemui.plugins.seedling.state.q.i.D().c;
                if (gVar.a && !gVar.c && c0.d != SimpleSceneBuilder$JankState.d) {
                    c0.d = SimpleSceneBuilder$JankState.c;
                    boolean z = c0.f().a() == -1;
                    int iB = c0.f().b();
                    String sceneDes = c0.getName();
                    Intrinsics.checkNotNullParameter(sceneDes, "sceneDes");
                    IJankManager.SceneInfo sceneInfo = new IJankManager.SceneInfo();
                    Context context = c0.a;
                    sceneInfo.initBasicInfo(context, 2, iB, sceneDes);
                    sceneInfo.updateThreshold(0L, 0L, 0, 0L, z ? 6 : 4, 260L);
                    JankManager.getInstance().gfxSceneBegin(context, sceneInfo);
                    ((com.oplus.systemui.plugins.baseservice.b) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.b.class)).a(c0.h);
                    break;
                }
                break;
            default:
                C0 c1 = this.c;
                com.oplus.systemui.plugins.seedling.util.a.a(Integer.valueOf(c1.hashCode()), c1.f(), -2);
                int i = com.heytap.log.strategy.f.f - 1;
                com.heytap.log.strategy.f.f = i;
                if (i > 0) {
                    String str = "still need GC suppression sGcSupressionCount " + com.heytap.log.strategy.f.f;
                    Intrinsics.checkNotNullParameter("Origin", "tag");
                    Intrinsics.checkNotNullParameter("OplusGcSupressionUtil", "subTag");
                    com.oplus.systemui.plugins.common.util.o.B("Origin", "OplusGcSupressionUtil", str, 8);
                } else {
                    com.heytap.log.strategy.f.J();
                    Method method = com.heytap.log.strategy.f.e;
                    if (method != null) {
                        try {
                            method.invoke(com.heytap.log.strategy.f.c, 2);
                        } catch (IllegalAccessException | InvocationTargetException e) {
                            com.oplus.systemui.plugins.common.util.o.i("call Gc de-supression error, " + e.getMessage());
                        }
                    }
                }
                int i2 = c1.c;
                if (i2 > 0 && (uAHResClient = UAHResClient.get(com.oplus.systemui.plugins.common.util.o.class)) != null) {
                    uAHResClient.release(i2);
                }
                CallHandler.schedForAnimation$default(CallHandler.Companion.getInstance(), c1.getName(), false, false, 4, null);
                break;
        }
    }
}
