package com.coui.appcompat.animation;

import android.view.animation.PathInterpolator;

/* JADX INFO: loaded from: classes.dex */
public final class b extends PathInterpolator {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i9) {
        super(0.33f, 0.0f, 0.67f, 1.0f);
        switch (i9) {
            case 1:
                super(0.0f, 0.0f, 0.1f, 1.0f);
                break;
            case 2:
                super(0.3f, 0.0f, 0.1f, 1.0f);
                break;
            case 3:
                super(0.3f, 0.0f, 1.0f, 1.0f);
                break;
            default:
                break;
        }
    }
}
