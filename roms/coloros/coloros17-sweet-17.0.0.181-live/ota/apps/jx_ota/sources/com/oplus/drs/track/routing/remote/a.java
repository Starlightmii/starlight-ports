package com.oplus.drs.track.routing.remote;

import androidx.lifecycle.Lifecycle$Event;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[Lifecycle$Event.values().length];
        iArr[Lifecycle$Event.ON_START.ordinal()] = 1;
        iArr[Lifecycle$Event.ON_PAUSE.ordinal()] = 2;
        $EnumSwitchMapping$0 = iArr;
    }
}
