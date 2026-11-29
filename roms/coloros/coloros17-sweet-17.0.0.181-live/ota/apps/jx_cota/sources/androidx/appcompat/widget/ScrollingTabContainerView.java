package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.AdapterView;
import android.widget.HorizontalScrollView;
import android.widget.SpinnerAdapter;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$dimen;

/* JADX INFO: loaded from: classes.dex */
public class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayoutCompat f576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AppCompatSpinner f577c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f581h;

    static {
        new DecelerateInterpolator();
    }

    public ScrollingTabContainerView(Context context) {
        super(context);
        new o2(0, this);
        setHorizontalScrollBarEnabled(false);
        androidx.emoji2.text.l lVarB = androidx.emoji2.text.l.b(context);
        setContentHeight(lVarB.d());
        this.f579f = lVarB.f1397a.getResources().getDimensionPixelSize(R$dimen.abc_action_bar_stacked_tab_max_width);
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(getContext(), null, R$attr.actionBarTabBarStyle);
        linearLayoutCompat.setMeasureWithLargestChildEnabled(true);
        linearLayoutCompat.setGravity(17);
        linearLayoutCompat.setLayoutParams(new v1(-2, -1));
        this.f576b = linearLayoutCompat;
        addView(linearLayoutCompat, new ViewGroup.LayoutParams(-2, -1));
    }

    public final void a() {
        AppCompatSpinner appCompatSpinner = this.f577c;
        if (appCompatSpinner != null && appCompatSpinner.getParent() == this) {
            removeView(this.f577c);
            addView(this.f576b, new ViewGroup.LayoutParams(-2, -1));
            setTabSelected(this.f577c.getSelectedItemPosition());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        k kVar = this.f575a;
        if (kVar != null) {
            post(kVar);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.emoji2.text.l lVarB = androidx.emoji2.text.l.b(getContext());
        setContentHeight(lVarB.d());
        this.f579f = lVarB.f1397a.getResources().getDimensionPixelSize(R$dimen.abc_action_bar_stacked_tab_max_width);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k kVar = this.f575a;
        if (kVar != null) {
            removeCallbacks(kVar);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i7, long j) {
        ((n2) view).getClass();
        throw null;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        int mode = View.MeasureSpec.getMode(i7);
        boolean z10 = mode == 1073741824;
        setFillViewport(z10);
        LinearLayoutCompat linearLayoutCompat = this.f576b;
        int childCount = linearLayoutCompat.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f578e = -1;
        } else {
            if (childCount > 2) {
                this.f578e = (int) (View.MeasureSpec.getSize(i7) * 0.4f);
            } else {
                this.f578e = View.MeasureSpec.getSize(i7) / 2;
            }
            this.f578e = Math.min(this.f578e, this.f579f);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f580g, 1073741824);
        if (z10 || !this.d) {
            a();
        } else {
            linearLayoutCompat.measure(0, iMakeMeasureSpec);
            if (linearLayoutCompat.getMeasuredWidth() > View.MeasureSpec.getSize(i7)) {
                AppCompatSpinner appCompatSpinner = this.f577c;
                if (appCompatSpinner == null || appCompatSpinner.getParent() != this) {
                    if (this.f577c == null) {
                        AppCompatSpinner appCompatSpinner2 = new AppCompatSpinner(getContext(), null, R$attr.actionDropDownStyle);
                        appCompatSpinner2.setLayoutParams(new v1(-2, -1));
                        appCompatSpinner2.setOnItemSelectedListener(this);
                        this.f577c = appCompatSpinner2;
                    }
                    removeView(linearLayoutCompat);
                    addView(this.f577c, new ViewGroup.LayoutParams(-2, -1));
                    if (this.f577c.getAdapter() == null) {
                        this.f577c.setAdapter((SpinnerAdapter) new m2(this));
                    }
                    Runnable runnable = this.f575a;
                    if (runnable != null) {
                        removeCallbacks(runnable);
                        this.f575a = null;
                    }
                    this.f577c.setSelection(this.f581h);
                }
            } else {
                a();
            }
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i7, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (!z10 || measuredWidth == measuredWidth2) {
            return;
        }
        setTabSelected(this.f581h);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }

    public void setAllowCollapse(boolean z10) {
        this.d = z10;
    }

    public void setContentHeight(int i7) {
        this.f580g = i7;
        requestLayout();
    }

    public void setTabSelected(int i7) {
        this.f581h = i7;
        LinearLayoutCompat linearLayoutCompat = this.f576b;
        int childCount = linearLayoutCompat.getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = linearLayoutCompat.getChildAt(i10);
            boolean z10 = i10 == i7;
            childAt.setSelected(z10);
            if (z10) {
                View childAt2 = linearLayoutCompat.getChildAt(i7);
                Runnable runnable = this.f575a;
                if (runnable != null) {
                    removeCallbacks(runnable);
                }
                k kVar = new k(1, this, childAt2);
                this.f575a = kVar;
                post(kVar);
            }
            i10++;
        }
        AppCompatSpinner appCompatSpinner = this.f577c;
        if (appCompatSpinner == null || i7 < 0) {
            return;
        }
        appCompatSpinner.setSelection(i7);
    }
}
