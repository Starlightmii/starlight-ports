package z6;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.tabs.TabLayout;
import i0.o0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class e extends LinearLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f11075e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ValueAnimator f11076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f11078c;
    public final /* synthetic */ TabLayout d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(TabLayout tabLayout, Context context) {
        super(context);
        this.d = tabLayout;
        this.f11077b = -1;
        setWillNotDraw(false);
    }

    public final void a() {
        View childAt = getChildAt(this.f11077b);
        TabLayout tabLayout = this.d;
        com.google.android.material.tabs.a aVar = tabLayout.F;
        Drawable drawable = tabLayout.f4727l;
        aVar.getClass();
        RectF rectFA = com.google.android.material.tabs.a.a(tabLayout, childAt);
        drawable.setBounds((int) rectFA.left, drawable.getBounds().top, (int) rectFA.right, drawable.getBounds().bottom);
    }

    public final void b(int i7) {
        TabLayout tabLayout = this.d;
        Rect bounds = tabLayout.f4727l.getBounds();
        tabLayout.f4727l.setBounds(bounds.left, 0, bounds.right, i7);
        requestLayout();
    }

    public final void c(View view, View view2, float f2) {
        TabLayout tabLayout = this.d;
        if (view == null || view.getWidth() <= 0) {
            Drawable drawable = tabLayout.f4727l;
            drawable.setBounds(-1, drawable.getBounds().top, -1, tabLayout.f4727l.getBounds().bottom);
        } else {
            tabLayout.F.b(tabLayout, view, view2, f2, tabLayout.f4727l);
        }
        WeakHashMap weakHashMap = o0.f6329a;
        postInvalidateOnAnimation();
    }

    public final void d(int i7, int i10, boolean z10) {
        View childAt = getChildAt(this.f11077b);
        View childAt2 = getChildAt(i7);
        if (childAt2 == null) {
            a();
            return;
        }
        d dVar = new d(this, childAt, childAt2);
        if (!z10) {
            this.f11076a.removeAllUpdateListeners();
            this.f11076a.addUpdateListener(dVar);
            return;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f11076a = valueAnimator;
        valueAnimator.setInterpolator(c6.a.f2693b);
        valueAnimator.setDuration(i10);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.addUpdateListener(dVar);
        valueAnimator.addListener(new p5.c(this, i7, 1));
        valueAnimator.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int height;
        TabLayout tabLayout = this.d;
        int iHeight = tabLayout.f4727l.getBounds().height();
        if (iHeight < 0) {
            iHeight = tabLayout.f4727l.getIntrinsicHeight();
        }
        int i7 = tabLayout.f4740y;
        if (i7 == 0) {
            height = getHeight() - iHeight;
            iHeight = getHeight();
        } else if (i7 != 1) {
            height = 0;
            if (i7 != 2) {
                iHeight = i7 != 3 ? 0 : getHeight();
            }
        } else {
            height = (getHeight() - iHeight) / 2;
            iHeight = (getHeight() + iHeight) / 2;
        }
        if (tabLayout.f4727l.getBounds().width() > 0) {
            Rect bounds = tabLayout.f4727l.getBounds();
            tabLayout.f4727l.setBounds(bounds.left, height, bounds.right, iHeight);
            Drawable drawable = tabLayout.f4727l;
            int i10 = tabLayout.f4728m;
            if (i10 != 0) {
                b0.a.g(drawable, i10);
            } else {
                b0.a.h(drawable, null);
            }
            drawable.draw(canvas);
        }
        super.draw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        super.onLayout(z10, i7, i10, i11, i12);
        ValueAnimator valueAnimator = this.f11076a;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            a();
        } else {
            d(this.f11077b, -1, false);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        super.onMeasure(i7, i10);
        if (View.MeasureSpec.getMode(i7) != 1073741824) {
            return;
        }
        TabLayout tabLayout = this.d;
        boolean z10 = true;
        if (tabLayout.f4738w == 1 || tabLayout.f4741z == 2) {
            int childCount = getChildCount();
            int iMax = 0;
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt.getVisibility() == 0) {
                    iMax = Math.max(iMax, childAt.getMeasuredWidth());
                }
            }
            if (iMax <= 0) {
                return;
            }
            if (iMax * childCount <= getMeasuredWidth() - (((int) ViewUtils.dpToPx(getContext(), 16)) * 2)) {
                boolean z11 = false;
                for (int i12 = 0; i12 < childCount; i12++) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i12).getLayoutParams();
                    if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                        layoutParams.width = iMax;
                        layoutParams.weight = 0.0f;
                        z11 = true;
                    }
                }
                z10 = z11;
            } else {
                tabLayout.f4738w = 0;
                tabLayout.j(false);
            }
            if (z10) {
                super.onMeasure(i7, i10);
            }
        }
    }
}
