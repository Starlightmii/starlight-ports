package com.coui.component.responsiveui.unit;

import android.content.Context;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class DpKt {
    public static final Dp getDp(int i7) {
        return new Dp(i7);
    }

    public static final Dp pixel2Dp(int i7, Context context) {
        i.e(context, "context");
        return new Dp(i7 / context.getResources().getDisplayMetrics().density);
    }
}
