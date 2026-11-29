package com.oplus.systemui.plugins.seedling.plugin.process;

import com.oplus.systemui.plugins.r8.T9;
import kotlin.enums.a;

/* JADX INFO: loaded from: classes.dex */
public enum StatusBarAnimationType {
    SHRINK_IN,
    EXPAND_OUT,
    SHRINK_IN_EXPAND_OUT,
    MOVE_LEFT,
    MOVE_RIGHT;

    private static final /* synthetic */ T9 $ENTRIES = a.a(values());

    public static T9 getEntries() {
        return $ENTRIES;
    }
}
