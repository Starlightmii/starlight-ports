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
    public i f636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayoutCompat f637b;
    public AppCompatSpinner c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f641h;

    static {
        new DecelerateInterpolator();
    }

    public ScrollingTabContainerView(Context context) {
        super(context);
        new p2(this, 0);
        setHorizontalScrollBarEnabled(false);
        ta.c cVarC = ta.c.c(context);
        setContentHeight(cVarC.h());
        this.f639f = cVarC.f13185a.getResources().getDimensionPixelSize(R$dimen.abc_action_bar_stacked_tab_max_width);
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(getContext(), null, R$attr.actionBarTabBarStyle);
        linearLayoutCompat.setMeasureWithLargestChildEnabled(true);
        linearLayoutCompat.setGravity(17);
        linearLayoutCompat.setLayoutParams(new v1(-2, -1));
        this.f637b = linearLayoutCompat;
        addView(linearLayoutCompat, new ViewGroup.LayoutParams(-2, -1));
    }

    public final void a() {
        AppCompatSpinner appCompatSpinner = this.c;
        if (appCompatSpinner != null && appCompatSpinner.getParent() == this) {
            removeView(this.c);
            addView(this.f637b, new ViewGroup.LayoutParams(-2, -1));
            setTabSelected(this.c.getSelectedItemPosition());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        i iVar = this.f636a;
        if (iVar != null) {
            post(iVar);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ta.c cVarC = ta.c.c(getContext());
        setContentHeight(cVarC.h());
        this.f639f = cVarC.f13185a.getResources().getDimensionPixelSize(R$dimen.abc_action_bar_stacked_tab_max_width);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i iVar = this.f636a;
        if (iVar != null) {
            removeCallbacks(iVar);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i9, long j2) {
        ((o2) view).getClass();
        throw null;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        int mode = View.MeasureSpec.getMode(i9);
        boolean z10 = mode == 1073741824;
        setFillViewport(z10);
        LinearLayoutCompat linearLayoutCompat = this.f637b;
        int childCount = linearLayoutCompat.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f638e = -1;
        } else {
            if (childCount > 2) {
                this.f638e = (int) (View.MeasureSpec.getSize(i9) * 0.4f);
            } else {
                this.f638e = View.MeasureSpec.getSize(i9) / 2;
            }
            this.f638e = Math.min(this.f638e, this.f639f);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f640g, 1073741824);
        if (z10 || !this.d) {
            a();
        } else {
            linearLayoutCompat.measure(0, iMakeMeasureSpec);
            if (linearLayoutCompat.getMeasuredWidth() > View.MeasureSpec.getSize(i9)) {
                AppCompatSpinner appCompatSpinner = this.c;
                if (appCompatSpinner == null || appCompatSpinner.getParent() != this) {
                    if (this.c == null) {
                        AppCompatSpinner appCompatSpinner2 = new AppCompatSpinner(getContext(), null, R$attr.actionDropDownStyle);
                        appCompatSpinner2.setLayoutParams(new v1(-2, -1));
                        appCompatSpinner2.setOnItemSelectedListener(this);
                        this.c = appCompatSpinner2;
                    }
                    removeView(linearLayoutCompat);
                    addView(this.c, new ViewGroup.LayoutParams(-2, -1));
                    if (this.c.getAdapter() == null) {
                        this.c.setAdapter((SpinnerAdapter) new n2(this));
                    }
                    Runnable runnable = this.f636a;
                    if (runnable != null) {
                        removeCallbacks(runnable);
                        this.f636a = null;
                    }
                    this.c.setSelection(this.f641h);
                }
            } else {
                a();
            }
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i9, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (!z10 || measuredWidth == measuredWidth2) {
            return;
        }
        setTabSelected(this.f641h);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }

    public void setAllowCollapse(boolean z10) {
        this.d = z10;
    }

    public void setContentHeight(int i9) {
        this.f640g = i9;
        requestLayout();
    }

    public void setTabSelected(int i9) {
        this.f641h = i9;
        LinearLayoutCompat linearLayoutCompat = this.f637b;
        int childCount = linearLayoutCompat.getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = linearLayoutCompat.getChildAt(i10);
            boolean z10 = i10 == i9;
            childAt.setSelected(z10);
            if (z10) {
                View childAt2 = linearLayoutCompat.getChildAt(i9);
                Runnable runnable = this.f636a;
                if (runnable != null) {
                    removeCallbacks(runnable);
                }
                i iVar = new i(1, this, childAt2);
                this.f636a = iVar;
                post(iVar);
            }
            i10++;
        }
        AppCompatSpinner appCompatSpinner = this.c;
        if (appCompatSpinner == null || i9 < 0) {
            return;
        }
        appCompatSpinner.setSelection(i9);
    }
}
