package com.oplus.systemui.plugins.r8;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.kd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0316kd extends AbstractC0344ld implements Iterable {
    public final ArrayList b = new ArrayList();

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C0316kd) && ((C0316kd) obj).b.equals(this.b);
        }
        return true;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.b.iterator();
    }
}
