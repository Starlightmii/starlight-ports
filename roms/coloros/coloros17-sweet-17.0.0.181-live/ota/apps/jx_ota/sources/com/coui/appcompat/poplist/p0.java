package com.coui.appcompat.poplist;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public interface p0 extends b1 {
    int getBarrierDirection();

    Rect getDisplayFrame();

    Rect getOutsets();

    boolean getPopupMenuRuleEnabled();

    default boolean getPopupMenuVerticalRuleEnabled() {
        return true;
    }

    int getType();
}
