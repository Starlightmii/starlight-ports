package com.google.android.material.timepicker;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.R$id;

/* JADX INFO: loaded from: classes.dex */
public final class c extends i0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f4926a;

    public c(ClockFaceView clockFaceView) {
        this.f4926a = clockFaceView;
    }

    @Override // i0.b
    public final void onInitializeAccessibilityNodeInfo(View view, j0.g gVar) {
        super.onInitializeAccessibilityNodeInfo(view, gVar);
        int iIntValue = ((Integer) view.getTag(R$id.material_value_index)).intValue();
        AccessibilityNodeInfo accessibilityNodeInfo = gVar.f6407a;
        if (iIntValue > 0) {
            accessibilityNodeInfo.setTraversalAfter((View) this.f4926a.f4901g.get(iIntValue - 1));
        }
        gVar.j(j0.f.a(0, 1, iIntValue, 1, view.isSelected()));
        accessibilityNodeInfo.setClickable(true);
        gVar.b(j0.b.f6395g);
    }

    @Override // i0.b
    public final boolean performAccessibilityAction(View view, int i7, Bundle bundle) {
        if (i7 != 16) {
            return super.performAccessibilityAction(view, i7, bundle);
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        float width = (view.getWidth() / 2.0f) + view.getX();
        float height = (view.getHeight() / 2.0f) + view.getY();
        ClockFaceView clockFaceView = this.f4926a;
        clockFaceView.d.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, width, height, 0));
        clockFaceView.d.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, width, height, 0));
        return true;
    }
}
