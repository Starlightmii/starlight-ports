package com.oplus.systemui.plugins.r8;

import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class Q1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ WeakReference c;
    public final /* synthetic */ W1 d;

    public Q1(W1 w1, int i, int i2, WeakReference weakReference) {
        this.d = w1;
        this.a = i;
        this.b = i2;
        this.c = weakReference;
    }

    public final void a() {
        new Handler(Looper.getMainLooper()).post(new com.oplus.systemui.livealert.seedling.origin.x(15, this));
    }

    public final void b(Typeface typeface) {
        int i = this.a;
        if (i != -1) {
            typeface = V1.a(typeface, i, (this.b & 2) != 0);
        }
        W1 w1 = this.d;
        if (w1.m) {
            w1.l = typeface;
            TextView textView = (TextView) this.c.get();
            if (textView != null) {
                WeakHashMap weakHashMap = Yp.a;
                if (textView.isAttachedToWindow()) {
                    textView.post(new R1(textView, typeface, w1.j));
                } else {
                    textView.setTypeface(typeface, w1.j);
                }
            }
        }
    }
}
