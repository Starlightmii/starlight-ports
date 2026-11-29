package com.oplus.ota.util;

import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.widget.ScrollView;

/* JADX INFO: loaded from: classes2.dex */
public class DialogScrollView extends ScrollView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8193a;

    public DialogScrollView(Context context) {
        super(context);
        this.f8193a = context;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        try {
            Display display = this.f8193a.getDisplay();
            if (display != null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                display.getMetrics(displayMetrics);
                i10 = View.MeasureSpec.makeMeasureSpec((displayMetrics.heightPixels * 3) / 8, Integer.MIN_VALUE);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        super.onMeasure(i9, i10);
    }

    public DialogScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8193a = context;
    }

    public DialogScrollView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f8193a = context;
    }
}
