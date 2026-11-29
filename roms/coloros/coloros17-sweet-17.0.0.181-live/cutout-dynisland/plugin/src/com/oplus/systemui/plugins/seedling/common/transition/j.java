package com.oplus.systemui.plugins.seedling.common.transition;

import android.graphics.Path;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.animation.PathInterpolator;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class j {
    public static final u d;
    public static final s e;
    public static final InterfaceC0206ge f;
    public final com.oplus.systemui.plugins.baseservice.common.d a;
    public final LinkedHashSet b;
    public final i c;

    static {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(0.05f, 0.0f, 0.133333f, 0.06f, 0.166666f, 0.4f);
        path.cubicTo(0.208333f, 0.82f, 0.25f, 1.0f, 1.0f, 1.0f);
        PathInterpolator pathInterpolator = new PathInterpolator(path);
        Path path2 = new Path();
        path2.moveTo(0.0f, 0.0f);
        path2.cubicTo(0.1217f, 0.0462f, 0.15f, 0.4686f, 0.1667f, 0.66f);
        path2.cubicTo(0.1834f, 0.8878f, 0.1667f, 1.0f, 1.0f, 1.0f);
        PathInterpolator pathInterpolator2 = new PathInterpolator(path2);
        PathInterpolator pathInterpolator3 = new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
        d = new u(500L, 150L, 150L, 183L);
        e = new s(pathInterpolator, pathInterpolator2, pathInterpolator3, new PathInterpolator(0.0f, 0.0f, 0.6f, 1.0f));
        f = kotlin.a.b(new com.oplus.systemui.livealert.classic.common.a(25));
    }

    public j(com.oplus.systemui.plugins.baseservice.common.d callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = callback;
        this.b = new LinkedHashSet();
        this.c = new i(this);
    }

    public final void a(final e eVar, final h hVar) {
        Handler handler = com.oplus.systemui.plugins.common.util.n.a;
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = com.oplus.systemui.plugins.common.util.n.a.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        if (!Intrinsics.areEqual(looperMyLooper, looper)) {
            eVar.e().getContext().getMainExecutor().execute(new Runnable() { // from class: com.oplus.systemui.plugins.seedling.common.transition.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.b.a(eVar, hVar);
                }
            });
            return;
        }
        d dVar = hVar.b;
        boolean z = dVar != null && dVar.h.get();
        Log.d("ActivityTransitionAnimator", "callOnIntentStartedOnMainThread: isAnimationCancelled = " + z);
        if (!z) {
            eVar.f(true);
        } else {
            eVar.f(false);
            ((r) this.a.c).d(null);
        }
    }
}
