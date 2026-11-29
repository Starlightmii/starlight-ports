package com.coui.appcompat.poplist;

import android.widget.FrameLayout;
import androidx.recyclerview.widget.w1;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f4004a;

    public g0(FrameLayout frameLayout) {
        super(frameLayout);
        this.f4004a = frameLayout;
        frameLayout.setClickable(true);
        frameLayout.setFocusable(true);
        frameLayout.setFocusableInTouchMode(false);
        frameLayout.setDefaultFocusHighlightEnabled(false);
    }
}
