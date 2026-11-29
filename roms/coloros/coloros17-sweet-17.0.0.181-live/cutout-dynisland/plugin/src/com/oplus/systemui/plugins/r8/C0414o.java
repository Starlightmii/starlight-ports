package com.oplus.systemui.plugins.r8;

import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0414o extends AbstractC0442p implements RandomAccess {
    public final AbstractC0442p b;
    public final int c;
    public final int d;

    public C0414o(AbstractC0442p list, int i, int i2) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.b = list;
        this.c = i;
        C0330l c0330l = AbstractC0442p.Companion;
        int size = list.size();
        c0330l.getClass();
        C0330l.d(i, i2, size);
        this.d = i2 - i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        C0330l c0330l = AbstractC0442p.Companion;
        int i2 = this.d;
        c0330l.getClass();
        C0330l.b(i, i2);
        return this.b.get(this.c + i);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0274j
    public final int getSize() {
        return this.d;
    }
}
