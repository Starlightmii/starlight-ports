package com.oplus.systemui.livealert.seedling.origin;

import android.os.Bundle;
import com.android.systemui.plugins.anim.AnimListener;
import com.android.systemui.plugins.anim.SpringAnimWrapper;
import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.r8.L6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.livealert.seedling.origin.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0020f implements SpringAnimWrapper {
    public final ArrayList a = new ArrayList();
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public boolean c;
    public boolean d;

    public final void a() {
        com.oplus.systemui.plugins.common.util.o.t("Template", "DefaultSpringWrapper", "[notifyEnd] size: " + this.a.size() + ", cancel: " + this.d);
        Iterator it = L6.r0(this.b).iterator();
        while (it.hasNext()) {
            ((AnimListener) it.next()).onAnimationEnd(this, this.d, 1.0f, 0.0f);
        }
        this.d = false;
    }

    public final SpringAnimWrapper addListener(AnimListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList copyOnWriteArrayList = this.b;
        if (!copyOnWriteArrayList.contains(listener)) {
            copyOnWriteArrayList.add(listener);
        }
        return this;
    }

    public final void animateToState(Bundle config) {
        Intrinsics.checkNotNullParameter(config, "config");
        int i = config.getInt("fromState", 0);
        int i2 = config.getInt("toState", 0);
        boolean zIsRunning = isRunning();
        StringBuilder sbN = com.heytap.log.a.n("[animateToState] fromState: ", i, i2, ", toState: ", ", isRunning: ");
        sbN.append(zIsRunning);
        com.oplus.systemui.plugins.common.util.o.t("Template", "DefaultSpringWrapper", sbN.toString());
        if (isRunning()) {
            return;
        }
        start();
    }

    public final void b() {
        com.oplus.systemui.plugins.common.util.o.t("Template", "DefaultSpringWrapper", "[notifyStart] size: " + this.a.size());
    }

    public final void cancel() {
        ArrayList arrayList = this.a;
        com.oplus.systemui.plugins.common.util.o.t("Template", "DefaultSpringWrapper", "[cancel] " + this + ", size: " + arrayList.size());
        this.d = true;
        for (C0086c5 c0086c5 : L6.r0(arrayList)) {
            com.oplus.systemui.plugins.common.util.o.d("Template", "DefaultSpringWrapper", "[cancel] " + c0086c5 + ", running: " + c0086c5.i, null, 8);
            c0086c5.c();
        }
        this.c = false;
    }

    public final boolean isRunning() {
        ArrayList arrayList = this.a;
        if (arrayList == null || !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((C0086c5) obj).i) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void removeListener(AnimListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b.remove(listener);
    }

    public final void start() {
        ArrayList arrayList = this.a;
        com.oplus.systemui.plugins.common.util.o.t("Template", "DefaultSpringWrapper", "[start] " + this + ", size: " + arrayList.size());
        if (arrayList.isEmpty()) {
            a();
            return;
        }
        int i = 0;
        this.d = false;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            C0086c5 c0086c5 = (C0086c5) obj;
            com.oplus.systemui.plugins.common.util.o.d("Template", "DefaultSpringWrapper", "[start] " + c0086c5 + ", running: " + c0086c5.i, null, 8);
            if (!c0086c5.i) {
                c0086c5.p();
            }
        }
        if (this.c || !isRunning()) {
            return;
        }
        this.c = true;
        b();
    }
}
