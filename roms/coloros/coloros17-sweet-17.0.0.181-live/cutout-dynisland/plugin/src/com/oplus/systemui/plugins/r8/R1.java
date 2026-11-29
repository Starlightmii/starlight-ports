package com.oplus.systemui.plugins.r8;

import android.graphics.Typeface;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class R1 implements Runnable {
    public final /* synthetic */ TextView b;
    public final /* synthetic */ Typeface c;
    public final /* synthetic */ int d;

    public R1(TextView textView, Typeface typeface, int i) {
        this.b = textView;
        this.c = typeface;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.setTypeface(this.c, this.d);
    }
}
