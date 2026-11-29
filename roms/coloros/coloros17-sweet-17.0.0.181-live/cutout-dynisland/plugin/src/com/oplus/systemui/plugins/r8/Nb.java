package com.oplus.systemui.plugins.r8;

import com.coui.appcompat.shadowedge.IShadowEdgeEffect$EdgeStyle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class Nb {
    public static final Ob a = new Ob(new float[]{400.0f, 100.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{2.0f, 6.0f}, new float[]{2.0f, 3.0f}, new float[]{0.7f, 1.0f}, new float[]{0.2f, 0.4f, 0.15f, 0.35f});
    public static final Ob b = new Ob(new float[]{160.0f, 160.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{2.0f, 6.0f}, new float[]{2.0f, 3.0f}, new float[]{0.7f, 1.0f}, new float[]{0.06f, 0.4f, 0.01f, 0.28f});
    public static final Ob c = new Ob(new float[]{600.0f, 200.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{2.0f, 8.0f}, new float[]{2.0f, 2.0f}, new float[]{0.7f, 0.6f}, new float[]{0.18f, 0.35f, 0.25f, 0.25f});

    static {
        new Ob(new float[]{400.0f, 100.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{2.0f, 6.0f}, new float[]{2.0f, 3.0f}, new float[]{0.7f, 1.0f}, new float[]{0.2f, 0.4f, 0.15f, 0.35f});
        new Ob(new float[]{160.0f, 160.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{2.0f, 6.0f}, new float[]{2.0f, 3.0f}, new float[]{0.7f, 1.0f}, new float[]{0.06f, 0.4f, 0.01f, 0.28f});
        new Ob(new float[]{600.0f, 200.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{2.0f, 8.0f}, new float[]{2.0f, 2.0f}, new float[]{0.7f, 0.6f}, new float[]{0.18f, 0.35f, 0.25f, 0.25f});
    }

    public static Ob a(IShadowEdgeEffect$EdgeStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        int iOrdinal = style.ordinal();
        if (iOrdinal == 0) {
            return a;
        }
        if (iOrdinal == 1) {
            return b;
        }
        if (iOrdinal == 2) {
            return c;
        }
        throw new NoWhenBranchMatchedException();
    }
}
