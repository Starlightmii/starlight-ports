package com.oplus.systemui.plugins.shared.template.animator.spring;

import android.os.Bundle;
import com.android.systemui.plugins.anim.AnimListener;
import com.android.systemui.plugins.anim.SpringAnimWrapper;
import com.oplus.systemui.livealert.seedling.origin.C0019e;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.r8.L6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements SpringAnimWrapper {
    public final ArrayList a = new ArrayList();
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public boolean c;
    public boolean d;

    public abstract void a(int i, int i2, Bundle bundle, boolean z);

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
        o.t("Template", b(), "[animateToState] " + this + " fromState: " + i + ", toState: " + i2);
        a(i, i2, config, true);
    }

    public abstract String b();

    public final void c(C0086c5 animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ArrayList arrayList = this.a;
        if (arrayList.contains(animation)) {
            return;
        }
        o.d("Template", b(), "[manageAnimation] " + this + " " + animation + ", running: " + animation.i + ", internal: " + this.c, null, 8);
        arrayList.add(animation);
        if (animation.i && !this.c) {
            this.c = true;
            e();
        }
        animation.a(new C0019e(this, animation, 3));
    }

    public final void cancel() {
        String strB = b();
        ArrayList arrayList = this.a;
        o.t("Template", strB, "[cancel] " + this + ", size: " + arrayList.size() + ", isRunning: " + isRunning());
        if (isRunning()) {
            this.d = true;
            for (C0086c5 c0086c5 : L6.r0(arrayList)) {
                o.d("Template", b(), "[cancel] " + c0086c5 + ", running: " + c0086c5.i, null, 8);
                c0086c5.c();
            }
            this.c = false;
        }
    }

    public final void d() {
        o.t("Template", b(), "[notifyEnd] " + this + " size: " + this.a.size() + ", cancel: " + this.d);
        Iterator it = L6.r0(this.b).iterator();
        while (it.hasNext()) {
            ((AnimListener) it.next()).onAnimationEnd(this, this.d, 1.0f, 0.0f);
        }
        this.d = false;
    }

    public final void e() {
        o.t("Template", b(), "[notifyStart] " + this + " size: " + this.a.size());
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

    public void start() {
        String strB = b();
        ArrayList arrayList = this.a;
        o.t("Template", strB, "[start] " + this + ", size: " + arrayList.size());
        if (arrayList.isEmpty()) {
            d();
            return;
        }
        int i = 0;
        this.d = false;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            C0086c5 c0086c5 = (C0086c5) obj;
            o.d("Template", b(), "[start] " + c0086c5 + ", running: " + c0086c5.i, null, 8);
            if (!c0086c5.i) {
                c0086c5.p();
            }
        }
        if (this.c || !isRunning()) {
            return;
        }
        this.c = true;
        e();
    }
}
