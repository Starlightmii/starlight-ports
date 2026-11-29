package com.oplus.systemui.plugins.r8;

import android.view.animation.PathInterpolator;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.b4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0057b4 extends PathInterpolator {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0057b4(int i) {
        super(0.33f, 0.0f, 0.67f, 1.0f);
        switch (i) {
            case 1:
                super(0.0f, 0.0f, 0.1f, 1.0f);
                break;
            case 2:
                super(0.3f, 0.0f, 0.1f, 1.0f);
                break;
            default:
                break;
        }
    }
}
