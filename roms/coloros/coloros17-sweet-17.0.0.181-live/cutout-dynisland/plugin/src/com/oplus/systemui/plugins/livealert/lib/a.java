package com.oplus.systemui.plugins.livealert.lib;

import android.graphics.RectF;
import android.os.Bundle;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public final LinkedHashSet a = new LinkedHashSet();

    public abstract void A(int i);

    public abstract void B(boolean z);

    public void C(int i, boolean z) {
    }

    public void D(boolean z) {
    }

    public abstract void E();

    public abstract void F(int i);

    public abstract void G(boolean z);

    public abstract void H(int i);

    public abstract void o(boolean z);

    public abstract void p(Bundle bundle);

    public final void q(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        LinkedHashSet linkedHashSet = this.a;
        if (z) {
            linkedHashSet.add(reason);
        } else {
            linkedHashSet.remove(reason);
        }
        o(!linkedHashSet.isEmpty());
    }

    public abstract void s(RectF rectF);

    public void t(int i) {
    }

    public abstract void u(int i);

    public abstract void v(boolean z);

    public abstract void w(String str);

    public abstract void x(float f);

    public abstract void y(boolean z);

    public abstract void z(boolean z);
}
