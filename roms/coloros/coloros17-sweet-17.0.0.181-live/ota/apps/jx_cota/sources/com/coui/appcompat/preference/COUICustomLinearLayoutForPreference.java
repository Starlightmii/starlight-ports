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
    public View f3477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f3478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f3479c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3481f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3482g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3483h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3484i;
    public final boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f3485k;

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
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        int iF;
        int iF2;
        int paddingLeft = getPaddingLeft();
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int measuredHeight = (getMeasuredHeight() - getPaddingBottom()) - paddingTop;
        int iE = ((measuredHeight - e(this.f3477a)) / 2) + paddingTop;
        int iE2 = ((measuredHeight - e(this.f3479c)) / 2) + paddingTop;
        int iE3 = ((measuredHeight - e(this.f3478b)) / 2) + paddingTop;
        if (getLayoutDirection() == 1) {
            int iF3 = measuredWidth - f(this.f3477a);
            iF2 = this.f3480e ? f(this.f3479c) + paddingLeft : iF3 - f(this.f3478b);
            iF = paddingLeft;
            paddingLeft = iF3;
        } else {
            iF = measuredWidth - f(this.f3479c);
            iF2 = this.f3480e ? iF - f(this.f3478b) : f(this.f3477a) + paddingLeft;
        }
        View view = this.f3477a;
        view.layout(b(view) + paddingLeft, c(this.f3477a) + iE, (f(this.f3477a) + (b(this.f3477a) + paddingLeft)) - d(this.f3477a), (e(this.f3477a) + (c(this.f3477a) + iE)) - a(this.f3477a));
        View view2 = this.f3479c;
        view2.layout(b(view2) + iF, c(this.f3479c) + iE2, (f(this.f3479c) + (b(this.f3479c) + iF)) - d(this.f3479c), (e(this.f3479c) + (c(this.f3479c) + iE2)) - a(this.f3479c));
        View view3 = this.f3478b;
        view3.layout(b(view3) + iF2, c(this.f3478b) + iE3, (f(this.f3478b) + (b(this.f3478b) + iF2)) - d(this.f3478b), (e(this.f3478b) + (c(this.f3478b) + iE3)) - a(this.f3478b));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0058  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae  */
    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        boolean z10;
        COUICustomLinearLayoutForPreference cOUICustomLinearLayoutForPreference;
        int iMax;
        int iF;
        int iD;
        int iMin;
        int iMin2;
        View view;
        View view2;
        super.onMeasure(i7, i10);
        this.f3477a = getChildAt(0);
        boolean z11 = true;
        this.f3478b = getChildAt(1);
        this.f3479c = getChildAt(2);
        View view3 = this.f3478b;
        if (view3 == null || view3.getVisibility() != 0) {
            z10 = false;
        } else {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f3478b.getLayoutParams();
            View view4 = this.f3479c;
            if (view4 == null || view4.getVisibility() != 0) {
                int marginEnd = layoutParams.getMarginEnd();
                int i11 = this.f3482g;
                if (marginEnd != i11) {
                    layoutParams.setMarginEnd(i11);
                    this.f3478b.setLayoutParams(layoutParams);
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                int marginEnd2 = layoutParams.getMarginEnd();
                int i12 = this.f3483h;
                if (marginEnd2 != i12) {
                    layoutParams.setMarginEnd(i12);
                    this.f3478b.setLayoutParams(layoutParams);
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
        }
        if (this.j && (view = this.f3477a) != null && view.getVisibility() == 0) {
            View view5 = this.f3478b;
            if ((view5 == null || view5.getVisibility() != 0) && ((view2 = this.f3479c) == null || view2.getVisibility() != 0)) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f3477a.getLayoutParams();
                int marginEnd3 = layoutParams2.getMarginEnd();
                int i13 = this.f3485k;
                if (marginEnd3 != i13) {
                    layoutParams2.setMarginEnd(i13);
                    this.f3477a.setLayoutParams(layoutParams2);
                } else {
                    z11 = z10;
                }
            } else {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.f3477a.getLayoutParams();
                int marginEnd4 = layoutParams3.getMarginEnd();
                int i14 = this.f3484i;
                if (marginEnd4 != i14) {
                    layoutParams3.setMarginEnd(i14);
                    this.f3477a.setLayoutParams(layoutParams3);
                } else {
                    z11 = z10;
                }
            }
        } else {
            z11 = z10;
        }
        if (z11) {
            super.onMeasure(i7, i10);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i7) - getPaddingLeft()) - getPaddingRight(), View.MeasureSpec.getMode(i7));
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i10) - getPaddingTop()) - getPaddingBottom(), View.MeasureSpec.getMode(i10));
        if (this.f3477a.getVisibility() != 8) {
            cOUICustomLinearLayoutForPreference = this;
            cOUICustomLinearLayoutForPreference.measureChildWithMargins(this.f3477a, iMakeMeasureSpec, 0, iMakeMeasureSpec2, 0);
            iMax = Math.max(cOUICustomLinearLayoutForPreference.f3477a.getMeasuredHeight(), 0);
        } else {
            cOUICustomLinearLayoutForPreference = this;
            cOUICustomLinearLayoutForPreference.measureChild(cOUICustomLinearLayoutForPreference.f3477a, View.MeasureSpec.makeMeasureSpec(0, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 1073741824));
            iMax = 0;
        }
        if (cOUICustomLinearLayoutForPreference.f3478b.getVisibility() != 8) {
            cOUICustomLinearLayoutForPreference.measureChildWithMargins(cOUICustomLinearLayoutForPreference.f3478b, iMakeMeasureSpec, 0, iMakeMeasureSpec2, 0);
            iMax = Math.max(cOUICustomLinearLayoutForPreference.f3478b.getMeasuredHeight(), iMax);
        } else {
            cOUICustomLinearLayoutForPreference.measureChild(cOUICustomLinearLayoutForPreference.f3478b, View.MeasureSpec.makeMeasureSpec(0, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 1073741824));
        }
        if (cOUICustomLinearLayoutForPreference.f3479c.getVisibility() != 8) {
            cOUICustomLinearLayoutForPreference.measureChildWithMargins(cOUICustomLinearLayoutForPreference.f3479c, iMakeMeasureSpec, 0, iMakeMeasureSpec2, 0);
            iMax = Math.max(cOUICustomLinearLayoutForPreference.f3479c.getMeasuredHeight(), iMax);
        } else {
            cOUICustomLinearLayoutForPreference.measureChild(cOUICustomLinearLayoutForPreference.f3479c, View.MeasureSpec.makeMeasureSpec(0, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 1073741824));
        }
        int paddingLeft = cOUICustomLinearLayoutForPreference.getPaddingLeft();
        int measuredWidth = cOUICustomLinearLayoutForPreference.getMeasuredWidth() - cOUICustomLinearLayoutForPreference.getPaddingRight();
        int i15 = measuredWidth - paddingLeft;
        if (f(cOUICustomLinearLayoutForPreference.f3479c) + f(cOUICustomLinearLayoutForPreference.f3478b) + f(cOUICustomLinearLayoutForPreference.f3477a) > i15) {
            if (cOUICustomLinearLayoutForPreference.f3481f) {
                iF = f(cOUICustomLinearLayoutForPreference.f3479c);
                iD = d(cOUICustomLinearLayoutForPreference.f3479c);
            } else {
                iF = f(cOUICustomLinearLayoutForPreference.f3477a);
                iD = d(cOUICustomLinearLayoutForPreference.f3477a);
            }
            int i16 = iF - iD;
            int i17 = cOUICustomLinearLayoutForPreference.d;
            if (i16 >= i17) {
                i16 = i17;
            }
            if (cOUICustomLinearLayoutForPreference.f3481f) {
                iMin2 = Math.min(f(cOUICustomLinearLayoutForPreference.f3477a), (i15 - (d(cOUICustomLinearLayoutForPreference.f3479c) + i16)) - f(cOUICustomLinearLayoutForPreference.f3478b));
                iMin = measuredWidth - Math.max(measuredWidth - f(cOUICustomLinearLayoutForPreference.f3479c), f(cOUICustomLinearLayoutForPreference.f3478b) + (paddingLeft + iMin2));
            } else {
                iMin = Math.min(f(cOUICustomLinearLayoutForPreference.f3479c), (i15 - (d(cOUICustomLinearLayoutForPreference.f3477a) + i16)) - f(cOUICustomLinearLayoutForPreference.f3478b));
                iMin2 = Math.min(f(cOUICustomLinearLayoutForPreference.f3477a), (i15 - iMin) - f(cOUICustomLinearLayoutForPreference.f3478b));
            }
            int iF2 = f(cOUICustomLinearLayoutForPreference.f3478b);
            if (cOUICustomLinearLayoutForPreference.f3477a.getVisibility() != 8) {
                View view6 = cOUICustomLinearLayoutForPreference.f3477a;
                view6.measure(View.MeasureSpec.makeMeasureSpec(iMin2 - d(view6), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                iMax = Math.max(cOUICustomLinearLayoutForPreference.f3477a.getMeasuredHeight(), iMax);
            }
            if (cOUICustomLinearLayoutForPreference.f3478b.getVisibility() != 8) {
                View view7 = cOUICustomLinearLayoutForPreference.f3478b;
                view7.measure(View.MeasureSpec.makeMeasureSpec(iF2 - d(view7), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                iMax = Math.max(cOUICustomLinearLayoutForPreference.f3478b.getMeasuredHeight(), iMax);
            }
            if (cOUICustomLinearLayoutForPreference.f3479c.getVisibility() != 8) {
                View view8 = cOUICustomLinearLayoutForPreference.f3479c;
                view8.measure(View.MeasureSpec.makeMeasureSpec(iMin - d(view8), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                iMax = Math.max(cOUICustomLinearLayoutForPreference.f3479c.getMeasuredHeight(), iMax);
            }
            cOUICustomLinearLayoutForPreference.setMeasuredDimension(View.MeasureSpec.getSize(i7), View.MeasureSpec.makeMeasureSpec(cOUICustomLinearLayoutForPreference.getPaddingBottom() + cOUICustomLinearLayoutForPreference.getPaddingTop() + iMax, View.MeasureSpec.getMode(i10)));
        }
    }

    public COUICustomLinearLayoutForPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUICustomLinearLayoutForPreference(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f3480e = true;
        this.f3481f = true;
        this.j = true;
        setOrientation(0);
        this.f3482g = getContext().getResources().getDimensionPixelSize(R$dimen.support_preference_reddot_margin_end_in_right_noassignment);
        this.f3483h = getContext().getResources().getDimensionPixelSize(R$dimen.support_preference_reddot_margin_end_in_right_hasassignment);
        this.f3484i = getContext().getResources().getDimensionPixelSize(R$dimen.support_preference_title_margin_end_in_right);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICustomLinearLayoutForPreference, i7, 0);
        this.f3485k = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUICustomLinearLayoutForPreference_couiMessageLayoutMarginEnd, 0);
        this.f3480e = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICustomLinearLayoutForPreference_couiBStickToC, this.f3480e);
        this.f3481f = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICustomLinearLayoutForPreference_couiAHavePriority, this.f3481f);
        this.j = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICustomLinearLayoutForPreference_couiMarginEndOfA, this.j);
        typedArrayObtainStyledAttributes.recycle();
        this.d = context.getResources().getDimensionPixelSize(R$dimen.assignment_in_right_low_priority_min_width);
    }
}
