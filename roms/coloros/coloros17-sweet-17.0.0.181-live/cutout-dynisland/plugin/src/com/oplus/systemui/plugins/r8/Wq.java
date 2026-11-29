package com.oplus.systemui.plugins.r8;

import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class Wq {
    public static final Wq b = Uq.f;
    public final Vq a;

    public Wq(WindowInsets windowInsets) {
        this.a = new Uq(this, windowInsets);
    }

    public static Wq b(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        Wq wq = new Wq(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = Yp.a;
            Wq wqA = Rp.a(view);
            Vq vq = wq.a;
            vq.l(wqA);
            vq.d(view.getRootView());
        }
        return wq;
    }

    public final WindowInsets a() {
        Vq vq = this.a;
        if (vq instanceof Qq) {
            return ((Qq) vq).c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Wq)) {
            return false;
        }
        return Objects.equals(this.a, ((Wq) obj).a);
    }

    public final int hashCode() {
        Vq vq = this.a;
        if (vq == null) {
            return 0;
        }
        return vq.hashCode();
    }

    public Wq() {
        this.a = new Vq(this);
    }
}
