package com.oplus.systemui.plugins.r8;

import java.util.Random;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ta, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0564ta extends AbstractC0525s {
    public final com.heytap.log.core.a d = new com.heytap.log.core.a(1);

    @Override // com.oplus.systemui.plugins.r8.AbstractC0525s
    public final Random g() {
        Object obj = this.d.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (Random) obj;
    }
}
