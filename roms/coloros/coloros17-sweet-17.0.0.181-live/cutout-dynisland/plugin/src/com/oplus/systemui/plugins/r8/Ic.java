package com.oplus.systemui.plugins.r8;

import com.coui.appcompat.shadowedge.IShadowEdgeEffect$ShadowStyle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ic {
    public static final Jc a = new Jc(new float[]{400.0f, 100.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{1.0f, 0.0f, 0.0f}, new float[]{0.0f, 20.0f}, new float[]{1.3f, 1.15f}, 120.0f, 0.9f, 20.0f, 4.0f, 0.7f);
    public static final Jc b = new Jc(new float[]{160.0f, 160.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{0.4f, 0.0f, 0.0f}, new float[]{0.0f, 20.0f}, new float[]{1.4f, 1.35f}, 140.0f, 0.9f, 20.0f, 4.0f, 0.7f);
    public static final Jc c = new Jc(new float[]{600.0f, 600.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{0.6f, 0.0f, 0.0f}, new float[]{0.0f, 10.0f}, new float[]{1.1f, 1.07f}, 86.0f, 0.7f, 1.0f, 1.0f, 0.0f);

    static {
        new Jc(new float[]{400.0f, 100.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{1.0f, 0.0f, 0.0f}, new float[]{0.0f, 20.0f}, new float[]{1.3f, 1.15f}, 120.0f, 0.9f, 20.0f, 4.0f, 0.7f);
        new Jc(new float[]{160.0f, 160.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{0.4f, 0.0f, 0.0f}, new float[]{0.0f, 20.0f}, new float[]{1.4f, 1.35f}, 140.0f, 0.9f, 20.0f, 4.0f, 0.7f);
        new Jc(new float[]{600.0f, 600.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{0.6f, 0.0f, 0.0f}, new float[]{0.0f, 10.0f}, new float[]{1.1f, 1.07f}, 86.0f, 0.7f, 1.0f, 1.0f, 0.0f);
    }

    public static Jc a(IShadowEdgeEffect$ShadowStyle style) {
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
