package com.oplus.systemui.plugins.shared.template.component.media.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.wrapper.os.Trace;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ViewPager2Container extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public float b;
    public float c;
    public final InterfaceC0206ge d;
    public final InterfaceC0206ge e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewPager2Container(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = kotlin.a.b(new com.oplus.systemui.plugins.seedling.card.ui.view.a(context, 2));
        this.e = kotlin.a.b(new com.oplus.systemui.plugins.shared.data.media.model.w(4, this));
    }

    private final int getTouchSlop() {
        return ((Number) this.d.getValue()).intValue();
    }

    private final ViewPager2 getViewPager2() {
        return (ViewPager2) this.e.getValue();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        RecyclerView.Adapter adapter;
        if ((motionEvent != null && motionEvent.getAction() == 0) || ((motionEvent != null && motionEvent.getAction() == 1) || (motionEvent != null && motionEvent.getAction() == 3))) {
            int action = motionEvent.getAction();
            float x = motionEvent.getX();
            float rawX = motionEvent.getRawX();
            float y = motionEvent.getY();
            float rawY = motionEvent.getRawY();
            StringBuilder sb = new StringBuilder("onInterceptTouchEvent: action = ");
            sb.append(action);
            sb.append(" x:");
            sb.append(x);
            sb.append(" rawX:");
            com.heytap.log.a.w(sb, rawX, " y:", y, " rawY:");
            sb.append(rawY);
            com.oplus.systemui.plugins.common.util.o.d("Template", "ViewPager2Container", sb.toString(), null, 8);
        }
        ViewPager2 viewPager2 = getViewPager2();
        if (viewPager2 != null && (adapter = viewPager2.getAdapter()) != null) {
            Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                this.b = motionEvent.getRawX();
                this.c = motionEvent.getRawY();
                getParent().requestDisallowInterceptTouchEvent(true);
            } else if (numValueOf != null && numValueOf.intValue() == 2) {
                float fAbs = Math.abs(motionEvent.getRawX() - this.b);
                float fAbs2 = Math.abs(motionEvent.getRawY() - this.c);
                if (fAbs > getTouchSlop() || fAbs2 > getTouchSlop()) {
                    if (fAbs2 > fAbs) {
                        getParent().requestDisallowInterceptTouchEvent(false);
                        return false;
                    }
                    if (fAbs > fAbs2) {
                        int currentItem = viewPager2.getCurrentItem();
                        int itemCount = adapter.getItemCount();
                        if (currentItem == 0) {
                            float f2 = this.b;
                            float rawX2 = motionEvent.getRawX();
                            if (getLayoutDirection() != 0 ? rawX2 - f2 < (-getTouchSlop()) : rawX2 - f2 > getTouchSlop()) {
                                getParent().requestDisallowInterceptTouchEvent(false);
                                return false;
                            }
                        }
                        if (currentItem == itemCount - 1) {
                            float f3 = this.b;
                            float rawX3 = motionEvent.getRawX();
                            if (getLayoutDirection() != 0 ? rawX3 - f3 > getTouchSlop() : rawX3 - f3 < (-getTouchSlop())) {
                                getParent().requestDisallowInterceptTouchEvent(false);
                                return false;
                            }
                        }
                        getParent().requestDisallowInterceptTouchEvent(viewPager2.s);
                    }
                }
            } else if ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 3)) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        long j = Trace.TRACE_TAG_VIEW;
        Trace.traceBegin(j, "ViewPager2Container#onMeasure");
        super.onMeasure(i, i2);
        Trace.traceEnd(j);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent != null && motionEvent.getAction() == 0) || ((motionEvent != null && motionEvent.getAction() == 1) || (motionEvent != null && motionEvent.getAction() == 3))) {
            com.oplus.systemui.plugins.common.util.o.d("Template", "ViewPager2Container", AbstractC0517rj.h(motionEvent.getAction(), "onTouchEvent: action = "), null, 8);
        }
        ViewPager2 viewPager2 = getViewPager2();
        return viewPager2 != null ? viewPager2.onTouchEvent(motionEvent) : super.onTouchEvent(motionEvent);
    }
}
