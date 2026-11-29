package org.apache.commons.lang3.time;

import com.heytap.nearx.tangramconfig.strategy.Fields;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f12455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12456b;

    public p(o oVar, int i9) {
        Objects.requireNonNull(oVar, Fields.SP_STRATEGY_FIELD);
        this.f12455a = oVar;
        this.f12456b = i9;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StrategyAndWidth [strategy=");
        sb2.append(this.f12455a);
        sb2.append(", width=");
        return dc.a.h(sb2, this.f12456b, "]");
    }
}
