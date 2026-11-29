package com.oplus.systemui.plugins.seedling.notification.rule;

import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.wrapper.os.SystemProperties;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlinx.coroutines.flow.p;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final Object h = kotlin.a.a(LazyThreadSafetyMode.b, new com.oplus.systemui.livealert.classic.common.a(29));
    public final p a;
    public final C0294jj b;
    public final p c;
    public final C0294jj d;
    public final p e;
    public final C0294jj f;
    public final int g;

    public b() {
        EmptySet emptySet = EmptySet.b;
        p pVarA = AbstractC0423o8.a(emptySet);
        this.a = pVarA;
        this.b = new C0294jj(pVarA);
        p pVarA2 = AbstractC0423o8.a(emptySet);
        this.c = pVarA2;
        this.d = new C0294jj(pVarA2);
        p pVarA3 = AbstractC0423o8.a(EmptyList.b);
        this.e = pVarA3;
        this.f = new C0294jj(pVarA3);
        this.g = SystemProperties.getInt("debug.systemui.live_alert_disable_callstyle", -1);
    }
}
