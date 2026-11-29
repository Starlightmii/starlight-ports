package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.support.preference.R$dimen;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUICustomLinearLayoutForPreference extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f4168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f4169b;
    public View c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4174i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f4175j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f4176p;

    public COUICustomLinearLayoutForPreference(Context context) {
        this(context, null);
    }

    public static int a(View view) {
        if (view.getVisibility() != 8) {
            return ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        }
        return 0;
    }

    public static int b(View view) {
        if (view.getVisibility() != 8) {
            return ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin;
        }
        return 0;
    }

    public static int c(View view) {
        if (view.getVisibility() != 8) {
            return ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin;
        }
        return 0;
    }

    public static int d(View view) {
        if (view.getVisibility() != 8) {
            return ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin;
        }
        return 0;
    }

    public static int e(View view) {
        if (view.getVisibility() != 8) {
            return view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        }
        return 0;
    }

    public static int f(View view) {
        if (view.getVisibility() != 8) {
            return view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin;
        }
        return 0;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        int iF;
        int iF2;
        int paddingLeft = getPaddingLeft();
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int measuredHeight = (getMeasuredHeight() - getPaddingBottom()) - paddingTop;
        int iE = ((measuredHeight - e(this.f4168a)) / 2) + paddingTop;
        int iE2 = ((measuredHeight - e(this.c)) / 2) + paddingTop;
        int iE3 = ((measuredHeight - e(this.f4169b)) / 2) + paddingTop;
        if (getLayoutDirection() == 1) {
            int iF3 = measuredWidth - f(this.f4168a);
            iF2 = this.f4170e ? f(this.c) + paddingLeft : iF3 - f(this.f4169b);
            iF = paddingLeft;
            paddingLeft = iF3;
        } else {
            iF = measuredWidth - f(this.c);
            iF2 = this.f4170e ? iF - f(this.f4169b) : f(this.f4168a) + paddingLeft;
        }
        View view = this.f4168a;
        view.layout(b(view) + paddingLeft, c(this.f4168a) + iE, (f(this.f4168a) + (b(this.f4168a) + paddingLeft)) - d(this.f4168a), (e(this.f4168a) + (c(this.f4168a) + iE)) - a(this.f4168a));
        View view2 = this.c;
        view2.layout(b(view2) + iF, c(this.c) + iE2, (f(this.c) + (b(this.c) + iF)) - d(this.c), (e(this.c) + (c(this.c) + iE2)) - a(this.c));
        View view3 = this.f4169b;
        view3.layout(b(view3) + iF2, c(this.f4169b) + iE3, (f(this.f4169b) + (b(this.f4169b) + iF2)) - d(this.f4169b), (e(this.f4169b) + (c(this.f4169b) + iE3)) - a(this.f4169b));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0058  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae  */
    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        boolean z10;
        int iMax;
        int iF;
        int iD;
        int iMin;
        int iMin2;
        View view;
        View view2;
        super.onMeasure(i9, i10);
        this.f4168a = getChildAt(0);
        boolean z11 = true;
        this.f4169b = getChildAt(1);
        this.c = getChildAt(2);
        View view3 = this.f4169b;
        if (view3 == null || view3.getVisibility() != 0) {
            z10 = false;
        } else {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f4169b.getLayoutParams();
            View view4 = this.c;
            if (view4 == null || view4.getVisibility() != 0) {
                int marginEnd = layoutParams.getMarginEnd();
                int i11 = this.f4172g;
                if (marginEnd != i11) {
                    layoutParams.setMarginEnd(i11);
                    this.f4169b.setLayoutParams(layoutParams);
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                int marginEnd2 = layoutParams.getMarginEnd();
                int i12 = this.f4173h;
                if (marginEnd2 != i12) {
                    layoutParams.setMarginEnd(i12);
                    this.f4169b.setLayoutParams(layoutParams);
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
        }
        if (this.f4175j && (view = this.f4168a) != null && view.getVisibility() == 0) {
            View view5 = this.f4169b;
            if ((view5 == null || view5.getVisibility() != 0) && ((view2 = this.c) == null || view2.getVisibility() != 0)) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f4168a.getLayoutParams();
                int marginEnd3 = layoutParams2.getMarginEnd();
                int i13 = this.f4176p;
                if (marginEnd3 != i13) {
                    layoutParams2.setMarginEnd(i13);
                    this.f4168a.setLayoutParams(layoutParams2);
                } else {
                    z11 = z10;
                }
            } else {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.f4168a.getLayoutParams();
                int marginEnd4 = layoutParams3.getMarginEnd();
                int i14 = this.f4174i;
                if (marginEnd4 != i14) {
                    layoutParams3.setMarginEnd(i14);
                    this.f4168a.setLayoutParams(layoutParams3);
                } else {
                    z11 = z10;
                }
            }
        } else {
            z11 = z10;
        }
        if (z11) {
            super.onMeasure(i9, i10);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i9) - getPaddingLeft()) - getPaddingRight(), View.MeasureSpec.getMode(i9));
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i10) - getPaddingTop()) - getPaddingBottom(), View.MeasureSpec.getMode(i10));
        if (this.f4168a.getVisibility() != 8) {
            measureChildWithMargins(this.f4168a, iMakeMeasureSpec, 0, iMakeMeasureSpec2, 0);
            iMax = Math.max(this.f4168a.getMeasuredHeight(), 0);
        } else {
            measureChild(this.f4168a, View.MeasureSpec.makeMeasureSpec(0, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 1073741824));
            iMax = 0;
        }
        if (this.f4169b.getVisibility() != 8) {
            measureChildWithMargins(this.f4169b, iMakeMeasureSpec, 0, iMakeMeasureSpec2, 0);
            iMax = Math.max(this.f4169b.getMeasuredHeight(), iMax);
        } else {
            measureChild(this.f4169b, View.MeasureSpec.makeMeasureSpec(0, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 1073741824));
        }
        if (this.c.getVisibility() != 8) {
            measureChildWithMargins(this.c, iMakeMeasureSpec, 0, iMakeMeasureSpec2, 0);
            iMax = Math.max(this.c.getMeasuredHeight(), iMax);
        } else {
            measureChild(this.c, View.MeasureSpec.makeMeasureSpec(0, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 1073741824));
        }
        int paddingLeft = getPaddingLeft();
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int i15 = measuredWidth - paddingLeft;
        if (f(this.c) + f(this.f4169b) + f(this.f4168a) > i15) {
            if (this.f4171f) {
                iF = f(this.c);
                iD = d(this.c);
            } else {
                iF = f(this.f4168a);
                iD = d(this.f4168a);
            }
            int i16 = iF - iD;
            int i17 = this.d;
            if (i16 >= i17) {
                i16 = i17;
            }
            if (this.f4171f) {
                iMin2 = Math.min(f(this.f4168a), (i15 - (d(this.c) + i16)) - f(this.f4169b));
                iMin = measuredWidth - Math.max(measuredWidth - f(this.c), f(this.f4169b) + (paddingLeft + iMin2));
            } else {
                iMin = Math.min(f(this.c), (i15 - (d(this.f4168a) + i16)) - f(this.f4169b));
                iMin2 = Math.min(f(this.f4168a), (i15 - iMin) - f(this.f4169b));
            }
            int iF2 = f(this.f4169b);
            if (this.f4168a.getVisibility() != 8) {
                View view6 = this.f4168a;
                view6.measure(View.MeasureSpec.makeMeasureSpec(iMin2 - d(view6), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                iMax = Math.max(this.f4168a.getMeasuredHeight(), iMax);
            }
            if (this.f4169b.getVisibility() != 8) {
                View view7 = this.f4169b;
                view7.measure(View.MeasureSpec.makeMeasureSpec(iF2 - d(view7), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                iMax = Math.max(this.f4169b.getMeasuredHeight(), iMax);
            }
            if (this.c.getVisibility() != 8) {
                View view8 = this.c;
                view8.measure(View.MeasureSpec.makeMeasureSpec(iMin - d(view8), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                iMax = Math.max(this.c.getMeasuredHeight(), iMax);
            }
            setMeasuredDimension(View.MeasureSpec.getSize(i9), View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + iMax, View.MeasureSpec.getMode(i10)));
        }
    }

    public COUICustomLinearLayoutForPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUICustomLinearLayoutForPreference(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f4170e = true;
        this.f4171f = true;
        this.f4175j = true;
        setOrientation(0);
        this.f4172g = getContext().getResources().getDimensionPixelSize(R$dimen.support_preference_reddot_margin_end_in_right_noassignment);
        this.f4173h = getContext().getResources().getDimensionPixelSize(R$dimen.support_preference_reddot_margin_end_in_right_hasassignment);
        this.f4174i = getContext().getResources().getDimensionPixelSize(R$dimen.support_preference_title_margin_end_in_right);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICustomLinearLayoutForPreference, i9, 0);
        this.f4176p = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUICustomLinearLayoutForPreference_couiMessageLayoutMarginEnd, 0);
        this.f4170e = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICustomLinearLayoutForPreference_couiBStickToC, this.f4170e);
        this.f4171f = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICustomLinearLayoutForPreference_couiAHavePriority, this.f4171f);
        this.f4175j = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICustomLinearLayoutForPreference_couiMarginEndOfA, this.f4175j);
        typedArrayObtainStyledAttributes.recycle();
        this.d = context.getResources().getDimensionPixelSize(R$dimen.assignment_in_right_low_priority_min_width);
    }
}
