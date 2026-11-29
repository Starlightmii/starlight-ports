package com.oplus.systemui.plugins.r8;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ki, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0321ki extends AbstractC0525s {
    @Override // com.oplus.systemui.plugins.r8.AbstractC0266ij
    public final int d() {
        return ThreadLocalRandom.current().nextInt(0, 3);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0266ij
    public final long f(long j, long j2) {
        return ThreadLocalRandom.current().nextLong(j, j2);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0525s
    public final Random g() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        Intrinsics.checkNotNullExpressionValue(threadLocalRandomCurrent, "current(...)");
        return threadLocalRandomCurrent;
    }
}
