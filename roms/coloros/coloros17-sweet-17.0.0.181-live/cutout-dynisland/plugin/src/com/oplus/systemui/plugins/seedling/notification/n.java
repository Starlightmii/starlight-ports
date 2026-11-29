package com.oplus.systemui.plugins.seedling.notification;

import com.android.systemui.plugins.anim.AnimListener;
import com.android.systemui.plugins.anim.SpringAnimWrapper;
import com.oplus.systemui.livealert.seedling.origin.C0019e;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.r8.Y3;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements SpringAnimWrapper {
    public final C0086c5 a;
    public AnimListener b;
    public final LinkedHashMap c;

    public n(C0086c5 springAnimation) {
        Intrinsics.checkNotNullParameter(springAnimation, "springAnimation");
        this.a = springAnimation;
        this.c = new LinkedHashMap();
    }

    public final SpringAnimWrapper addListener(AnimListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = listener;
        boolean zIsRunning = isRunning();
        StringBuilder sb = new StringBuilder("addListener: ");
        sb.append(zIsRunning);
        sb.append(" ");
        C0086c5 c0086c5 = this.a;
        sb.append(c0086c5);
        o.d("Notification", "SpringAnimationWrapperImpl", sb.toString(), null, 8);
        LinkedHashMap linkedHashMap = this.c;
        linkedHashMap.put(listener, new C0019e(1, this, listener));
        c0086c5.a((Y3) linkedHashMap.get(listener));
        return this;
    }

    public final void animateToFinalPosition(float f) {
        this.a.k(f);
    }

    public final void cancel() {
        StringBuilder sb = new StringBuilder("cancel:");
        C0086c5 c0086c5 = this.a;
        sb.append(c0086c5);
        o.t("Notification", "SpringAnimationWrapperImpl", sb.toString());
        c0086c5.c();
    }

    public final void cancelComplete() {
        StringBuilder sb = new StringBuilder("cancelComplete:");
        C0086c5 c0086c5 = this.a;
        sb.append(c0086c5);
        o.d("Notification", "SpringAnimationWrapperImpl", sb.toString(), null, 8);
        c0086c5.m();
    }

    public final boolean isRunning() {
        C0086c5 c0086c5 = this.a;
        boolean z = c0086c5.i;
        o.d("Notification", "SpringAnimationWrapperImpl", "isRunning: " + z + " " + c0086c5, null, 8);
        return z;
    }

    public final void removeListener(AnimListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = null;
        this.c.clear();
    }

    public final void reset() {
        StringBuilder sb = new StringBuilder("reset:");
        C0086c5 c0086c5 = this.a;
        sb.append(c0086c5);
        o.d("Notification", "SpringAnimationWrapperImpl", sb.toString(), null, 8);
        c0086c5.n();
    }

    public final void skipToEnd() {
        StringBuilder sb = new StringBuilder("skipToEnd:");
        C0086c5 c0086c5 = this.a;
        sb.append(c0086c5);
        o.d("Notification", "SpringAnimationWrapperImpl", sb.toString(), null, 8);
        c0086c5.o();
    }

    public final void start() {
        StringBuilder sb = new StringBuilder("start:");
        C0086c5 c0086c5 = this.a;
        sb.append(c0086c5);
        o.t("Notification", "SpringAnimationWrapperImpl", sb.toString());
        c0086c5.p();
    }
}
