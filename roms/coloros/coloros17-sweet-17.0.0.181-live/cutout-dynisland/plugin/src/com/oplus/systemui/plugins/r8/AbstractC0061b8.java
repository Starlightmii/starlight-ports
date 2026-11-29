package com.oplus.systemui.plugins.r8;

import java.util.Arrays;
import java.util.List;
import java.util.ServiceConfigurationError;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.b8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0061b8 {
    public static final List a;

    static {
        try {
            a = AbstractC0547sl.N(AbstractC0547sl.L(Arrays.asList(new C0722z0()).iterator()));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
