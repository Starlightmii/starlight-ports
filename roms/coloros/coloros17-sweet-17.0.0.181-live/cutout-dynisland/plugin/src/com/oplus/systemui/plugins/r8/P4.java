package com.oplus.systemui.plugins.r8;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.widget.AbsListView;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.oplus.channel.server.factory.AlwaysPuller;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class P4 {
    public static final int[] k = {R.attr.state_pressed};
    public static final int[] l = new int[0];
    public View a;
    public float b;
    public final Rect c;
    public Drawable d;
    public final COUIRecyclerView e;
    public final int f;
    public final O4 g;
    public final boolean h;
    public boolean i = false;
    public final boolean j;

    public P4(COUIRecyclerView cOUIRecyclerView, int i, int i2, StateListDrawable stateListDrawable) {
        this.j = false;
        View cOUIScrollableView = cOUIRecyclerView.getCOUIScrollableView();
        this.a = cOUIScrollableView;
        cOUIScrollableView.setVerticalScrollBarEnabled(false);
        this.a.setForceDarkAllowed(false);
        Context context = this.a.getContext();
        this.j = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        float f = context.getResources().getDisplayMetrics().density;
        this.f = this.a.getContext().getResources().getDimensionPixelSize(com.oplus.systemui.plugins.R.dimen.coui_scrollbar_min_height);
        this.c = new Rect(0, 0, i, i2);
        this.d = stateListDrawable;
        this.e = cOUIRecyclerView;
        ViewConfiguration.get(context);
        this.g = new O4(this.a);
        this.h = true;
    }

    public final void a(long j) {
        View view = this.a;
        WeakHashMap weakHashMap = Yp.a;
        view.postInvalidateOnAnimation();
        if (this.i) {
            return;
        }
        O4 o4 = this.g;
        if (o4.h == 0) {
            j = Math.max(750L, j);
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() + j;
        o4.g = jCurrentAnimationTimeMillis;
        o4.h = 1;
        this.a.removeCallbacks(o4);
        this.a.postDelayed(o4, jCurrentAnimationTimeMillis - AnimationUtils.currentAnimationTimeMillis());
    }

    public final void b() {
        a(((long) this.g.b) * 4);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002b  */
    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    public final boolean c(MotionEvent motionEvent) {
        int iRound;
        int actionMasked = motionEvent.getActionMasked();
        float y = motionEvent.getY();
        if (actionMasked == 0) {
            O4 o4 = this.g;
            if (o4.h == 0) {
                this.i = false;
                return false;
            }
            if (!this.i) {
                d(0);
                float x = motionEvent.getX();
                Rect rect = this.c;
                if (y >= rect.top && y <= rect.bottom && x >= rect.left && x <= rect.right) {
                    this.i = true;
                    this.b = y;
                    COUIRecyclerView cOUIRecyclerView = this.e;
                    cOUIRecyclerView.superOnTouchEvent(motionEvent);
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    cOUIRecyclerView.superOnTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    this.d.setState(k);
                    this.a.invalidate();
                    d(0);
                    this.a.removeCallbacks(o4);
                }
            }
        } else if (actionMasked == 1) {
            if (this.i) {
                this.d.setState(l);
                this.a.invalidate();
                this.i = false;
                a(AlwaysPuller.INTERVAL_REBIND);
            }
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.i) {
                    this.d.setState(l);
                    this.a.invalidate();
                    this.i = false;
                    a(AlwaysPuller.INTERVAL_REBIND);
                }
            }
        } else if (this.i && (iRound = Math.round(y - this.b)) != 0) {
            d(iRound);
            this.b = y;
        }
        if (!this.i) {
            return false;
        }
        this.a.invalidate();
        this.a.getParent().requestDisallowInterceptTouchEvent(true);
        return true;
    }

    public final boolean d(int i) {
        Rect rect = this.c;
        int iWidth = rect.width();
        boolean z = this.j;
        int width = z ? iWidth : this.a.getWidth();
        rect.right = width;
        rect.left = z ? 0 : width - iWidth;
        COUIRecyclerView cOUIRecyclerView = this.e;
        int iSuperComputeVerticalScrollRange = cOUIRecyclerView.superComputeVerticalScrollRange();
        if (iSuperComputeVerticalScrollRange > 0) {
            int iSuperComputeVerticalScrollOffset = cOUIRecyclerView.superComputeVerticalScrollOffset();
            int iSuperComputeVerticalScrollExtent = cOUIRecyclerView.superComputeVerticalScrollExtent();
            int i2 = iSuperComputeVerticalScrollRange - iSuperComputeVerticalScrollExtent;
            if (i2 > 0) {
                float f = i2;
                float f2 = (iSuperComputeVerticalScrollOffset * 1.0f) / f;
                float f3 = (iSuperComputeVerticalScrollExtent * 1.0f) / iSuperComputeVerticalScrollRange;
                int height = this.a.getHeight();
                boolean z2 = this.h;
                int iMax = this.f;
                if (z2) {
                    iMax = Math.max(iMax, Math.round(f3 * height));
                }
                rect.bottom = rect.top + iMax;
                int i3 = height - iMax;
                float f4 = i3;
                int iRound = Math.round(f2 * f4);
                rect.offsetTo(rect.left, iRound);
                if (i == 0) {
                    return true;
                }
                int i4 = iRound + i;
                if (i4 <= i3) {
                    i3 = i4 < 0 ? 0 : i4;
                }
                int iRound2 = Math.round(((i3 * 1.0f) / f4) * f) - iSuperComputeVerticalScrollOffset;
                View view = this.a;
                if (view instanceof AbsListView) {
                    ((AbsListView) view).smoothScrollBy(iRound2, 0);
                    return true;
                }
                view.scrollBy(0, iRound2);
                return true;
            }
        }
        return false;
    }
}
