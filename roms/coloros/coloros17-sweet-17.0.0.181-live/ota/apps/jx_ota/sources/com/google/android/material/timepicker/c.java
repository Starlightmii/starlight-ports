package com.google.android.material.timepicker;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.coui.appcompat.progressbar.o;
import com.google.android.material.R$id;

/* JADX INFO: loaded from: classes.dex */
public final class c extends androidx.core.view.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f5910a;

    public c(ClockFaceView clockFaceView) {
        this.f5910a = clockFaceView;
    }

    @Override // androidx.core.view.c
    public final void onInitializeAccessibilityNodeInfo(View view, a0.e eVar) {
        super.onInitializeAccessibilityNodeInfo(view, eVar);
        int iIntValue = ((Integer) view.getTag(R$id.material_value_index)).intValue();
        AccessibilityNodeInfo accessibilityNodeInfo = eVar.f32a;
        if (iIntValue > 0) {
            accessibilityNodeInfo.setTraversalAfter((View) this.f5910a.f5885g.get(iIntValue - 1));
        }
        eVar.i(o.g(0, 1, iIntValue, 1, view.isSelected()));
        accessibilityNodeInfo.setClickable(true);
        eVar.b(a0.c.f20g);
    }

    @Override // androidx.core.view.c
    public final boolean performAccessibilityAction(View view, int i9, Bundle bundle) {
        if (i9 != 16) {
            return super.performAccessibilityAction(view, i9, bundle);
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        float x = view.getX() + (view.getWidth() / 2.0f);
        float height = (view.getHeight() / 2.0f) + view.getY();
        ClockFaceView clockFaceView = this.f5910a;
        clockFaceView.d.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, x, height, 0));
        clockFaceView.d.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, x, height, 0));
        return true;
    }
}
