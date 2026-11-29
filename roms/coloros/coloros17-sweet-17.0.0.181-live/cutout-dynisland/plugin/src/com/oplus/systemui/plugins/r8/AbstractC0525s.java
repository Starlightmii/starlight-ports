package com.oplus.systemui.plugins.r8;

import java.util.Random;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0525s extends AbstractC0266ij {
    @Override // com.oplus.systemui.plugins.r8.AbstractC0266ij
    public final int a(int i) {
        return (g().nextInt() >>> (32 - i)) & ((-i) >> 31);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0266ij
    public final int b() {
        return g().nextInt();
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0266ij
    public final int c(int i) {
        return g().nextInt(i);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0266ij
    public final long e() {
        return g().nextLong();
    }

    public abstract Random g();
}
