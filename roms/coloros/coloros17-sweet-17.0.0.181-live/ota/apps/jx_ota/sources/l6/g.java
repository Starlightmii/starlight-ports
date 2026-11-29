package l6;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.e0;
import androidx.core.view.t0;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.tabs.TabLayout;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class g extends LinearLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f11354e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ValueAnimator f11355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11356b;
    public float c;
    public final /* synthetic */ TabLayout d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(TabLayout tabLayout, Context context) {
        super(context);
        this.d = tabLayout;
        this.f11356b = -1;
        setWillNotDraw(false);
    }

    public final void a() {
        View childAt = getChildAt(this.f11356b);
        TabLayout tabLayout = this.d;
        com.google.android.material.tabs.a aVar = tabLayout.L;
        Drawable drawable = tabLayout.f5740r;
        aVar.getClass();
        RectF rectFA = com.google.android.material.tabs.a.a(tabLayout, childAt);
        drawable.setBounds((int) rectFA.left, drawable.getBounds().top, (int) rectFA.right, drawable.getBounds().bottom);
    }

    public final void b(int i9) {
        TabLayout tabLayout = this.d;
        Rect bounds = tabLayout.f5740r.getBounds();
        tabLayout.f5740r.setBounds(bounds.left, 0, bounds.right, i9);
        requestLayout();
    }

    public final void c(View view, View view2, float f3) {
        TabLayout tabLayout = this.d;
        if (view == null || view.getWidth() <= 0) {
            Drawable drawable = tabLayout.f5740r;
            drawable.setBounds(-1, drawable.getBounds().top, -1, tabLayout.f5740r.getBounds().bottom);
        } else {
            tabLayout.L.b(tabLayout, view, view2, f3, tabLayout.f5740r);
        }
        WeakHashMap weakHashMap = t0.f1408a;
        e0.k(this);
    }

    public final void d(int i9, int i10, boolean z10) {
        View childAt = getChildAt(this.f11356b);
        View childAt2 = getChildAt(i9);
        if (childAt2 == null) {
            a();
            return;
        }
        e eVar = new e(this, childAt, childAt2);
        if (!z10) {
            this.f11355a.removeAllUpdateListeners();
            this.f11355a.addUpdateListener(eVar);
            return;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f11355a = valueAnimator;
        valueAnimator.setInterpolator(n5.a.f11831b);
        valueAnimator.setDuration(i10);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.addUpdateListener(eVar);
        valueAnimator.addListener(new f(this, i9));
        valueAnimator.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int height;
        TabLayout tabLayout = this.d;
        int iHeight = tabLayout.f5740r.getBounds().height();
        if (iHeight < 0) {
            iHeight = tabLayout.f5740r.getIntrinsicHeight();
        }
        int i9 = tabLayout.E;
        if (i9 == 0) {
            height = getHeight() - iHeight;
            iHeight = getHeight();
        } else if (i9 != 1) {
            height = 0;
            if (i9 != 2) {
                iHeight = i9 != 3 ? 0 : getHeight();
            }
        } else {
            height = (getHeight() - iHeight) / 2;
            iHeight = (getHeight() + iHeight) / 2;
        }
        if (tabLayout.f5740r.getBounds().width() > 0) {
            Rect bounds = tabLayout.f5740r.getBounds();
            tabLayout.f5740r.setBounds(bounds.left, height, bounds.right, iHeight);
            Drawable drawable = tabLayout.f5740r;
            int i10 = tabLayout.f5741s;
            if (i10 != 0) {
                v.b.g(drawable, i10);
            } else {
                v.b.h(drawable, null);
            }
            drawable.draw(canvas);
        }
        super.draw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        ValueAnimator valueAnimator = this.f11355a;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            a();
        } else {
            d(this.f11356b, -1, false);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        if (View.MeasureSpec.getMode(i9) != 1073741824) {
            return;
        }
        TabLayout tabLayout = this.d;
        boolean z10 = true;
        if (tabLayout.C == 1 || tabLayout.F == 2) {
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
                tabLayout.C = 0;
                tabLayout.j(false);
            }
            if (z10) {
                super.onMeasure(i9, i10);
            }
        }
    }
}
