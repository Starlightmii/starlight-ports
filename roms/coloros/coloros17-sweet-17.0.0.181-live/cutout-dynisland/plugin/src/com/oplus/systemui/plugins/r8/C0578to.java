package com.oplus.systemui.plugins.r8;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.to, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0578to {
    public final View b;
    public final HashMap a = new HashMap();
    public final ArrayList c = new ArrayList();

    public C0578to(View view) {
        this.b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0578to)) {
            return false;
        }
        C0578to c0578to = (C0578to) obj;
        return this.b == c0578to.b && this.a.equals(c0578to.a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        String strF = com.heytap.log.a.f(("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.b + "\n", "    values:");
        HashMap map = this.a;
        for (String str : map.keySet()) {
            strF = strF + "    " + str + ": " + map.get(str) + "\n";
        }
        return strF;
    }
}
