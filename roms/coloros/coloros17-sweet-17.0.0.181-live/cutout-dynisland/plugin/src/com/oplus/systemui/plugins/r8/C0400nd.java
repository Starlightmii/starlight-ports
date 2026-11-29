package com.oplus.systemui.plugins.r8;

import com.google.gson.internal.LinkedTreeMap;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.nd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0400nd extends AbstractC0344ld {
    public final LinkedTreeMap b = new LinkedTreeMap(false);

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C0400nd) && ((C0400nd) obj).b.equals(this.b);
        }
        return true;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
