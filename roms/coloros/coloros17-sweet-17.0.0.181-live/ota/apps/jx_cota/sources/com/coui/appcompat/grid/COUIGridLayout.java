package com.coui.appcompat.grid;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.support.grid.R$styleable;
import v5.f;

/* JADX INFO: loaded from: classes.dex */
public class COUIGridLayout extends GridLayout {
    public static final int GRID_MODE = 0;
    private static final int LARGE_MARGIN = 0;
    private static final int SMALL_MARGIN = 1;
    public static final int SPECIFIC_GAP_MODE = 1;
    public static final int SPECIFIC_SIZE_MODE = 2;
    private int[] mBottomMargin;
    private int mChildGridNumber;
    private float mChildHeight;
    private float mChildMinHeight;
    private float mChildMinWidth;
    private float mChildWidth;
    private int mColumn;
    private int[] mEndMargin;
    private int mGridMargin;
    private int mGridMarginType;
    private float[] mGridModeColumnWidth;
    private float mHorizontalGap;
    private boolean mIsIgnoreChildMargin;
    private int[] mMaxHorizontalMargin;
    private int[] mMaxVerticalMargin;
    private float mMinHorizontalGap;
    private ResponsiveUIModel mResponsiveUIModel;
    private int[] mStartMargin;
    private int[] mTopMargin;
    private int mType;
    private float mVerticalGap;

    public COUIGridLayout(Context context) {
        this(context, null);
    }

    private int adjustHorizontalMargin() {
        if (this.mIsIgnoreChildMargin) {
            return 0;
        }
        this.mMaxHorizontalMargin = new int[this.mColumn + 1];
        int i7 = 0;
        for (int i10 = 0; i10 <= this.mColumn; i10++) {
            int i11 = i10;
            while (true) {
                int[] iArr = this.mStartMargin;
                if (i11 < iArr.length) {
                    int i12 = this.mColumn;
                    if (i10 < i12) {
                        int[] iArr2 = this.mMaxHorizontalMargin;
                        int i13 = iArr2[i10];
                        int i14 = iArr[i11];
                        if (i13 < i14) {
                            iArr2[i10] = i14;
                        }
                    }
                    if (i10 > 0 && i11 > 0) {
                        int[] iArr3 = this.mEndMargin;
                        if (i11 <= iArr3.length) {
                            int[] iArr4 = this.mMaxHorizontalMargin;
                            int i15 = iArr4[i10];
                            int i16 = iArr3[i11 - 1];
                            if (i15 < i16) {
                                iArr4[i10] = i16;
                            }
                        }
                    }
                    i11 += i12;
                }
            }
            i7 += this.mMaxHorizontalMargin[i10];
        }
        return i7;
    }

    private float calculateChildHeight() {
        float f2 = this.mChildHeight;
        if (f2 != 0.0f) {
            return f2;
        }
        float f10 = this.mChildMinHeight;
        if (f10 == 0.0f) {
            return 0.0f;
        }
        return (f10 / this.mChildMinWidth) * this.mChildWidth;
    }

    private int calculateHorizontalMargin() {
        int i7;
        int i10;
        if (this.mIsIgnoreChildMargin) {
            return 0;
        }
        int i11 = 0;
        for (int i12 = 0; i12 <= this.mColumn; i12++) {
            int i13 = i12;
            int i14 = 0;
            while (true) {
                int[] iArr = this.mStartMargin;
                if (i13 < iArr.length) {
                    int i15 = this.mColumn;
                    if (i12 < i15 && i14 < (i10 = iArr[i13])) {
                        i14 = i10;
                    }
                    if (i12 > 0 && i13 > 0) {
                        int[] iArr2 = this.mEndMargin;
                        if (i13 <= iArr2.length && i14 < (i7 = iArr2[i13 - 1])) {
                            i14 = i7;
                        }
                    }
                    i13 += i15;
                }
            }
            i11 += i14;
        }
        return i11;
    }

    private void calculateInGridMode() {
        if (getContext() == null) {
            return;
        }
        this.mResponsiveUIModel.rebuild(getMeasuredWidth(), f.h(getContext())).chooseMargin(this.mGridMarginType == 1 ? MarginType.MARGIN_SMALL : MarginType.MARGIN_LARGE);
        this.mGridMargin = this.mResponsiveUIModel.margin();
        this.mHorizontalGap = this.mResponsiveUIModel.gutter();
        int iColumnCount = this.mResponsiveUIModel.columnCount();
        int i7 = this.mChildGridNumber;
        this.mColumn = iColumnCount / i7;
        int i10 = 0;
        this.mChildWidth = this.mResponsiveUIModel.width(0, i7 - 1);
        this.mGridModeColumnWidth = new float[this.mChildGridNumber];
        while (true) {
            int i11 = this.mColumn;
            if (i10 >= i11) {
                this.mMaxHorizontalMargin = new int[i11 + 1];
                return;
            }
            float[] fArr = this.mGridModeColumnWidth;
            ResponsiveUIModel responsiveUIModel = this.mResponsiveUIModel;
            int i12 = this.mChildGridNumber;
            int i13 = i10 + 1;
            fArr[i10] = responsiveUIModel.width(i10 * i12, (i12 * i13) - 1);
            i10 = i13;
        }
    }

    private void calculateInSpecificGapMode() {
        float widthWithoutPadding = getWidthWithoutPadding();
        float f2 = this.mHorizontalGap;
        this.mColumn = Math.max(1, (int) ((widthWithoutPadding + f2) / (f2 + this.mChildMinWidth)));
        float widthWithoutPadding2 = getWidthWithoutPadding() - calculateHorizontalMargin();
        float f10 = this.mHorizontalGap;
        this.mColumn = Math.max(1, (int) ((widthWithoutPadding2 + f10) / (f10 + this.mChildMinWidth)));
        float widthWithoutPadding3 = getWidthWithoutPadding() - adjustHorizontalMargin();
        float f11 = this.mHorizontalGap;
        int i7 = this.mColumn;
        this.mChildWidth = Math.max(0.0f, (widthWithoutPadding3 - (f11 * (i7 - 1))) / i7);
        this.mChildHeight = calculateChildHeight();
    }

    private void calculateInSpecificSizeMode() {
        float widthWithoutPadding = getWidthWithoutPadding();
        float f2 = this.mMinHorizontalGap;
        this.mColumn = Math.max(1, (int) ((widthWithoutPadding + f2) / (f2 + this.mChildWidth)));
        float widthWithoutPadding2 = getWidthWithoutPadding() - calculateHorizontalMargin();
        float f10 = this.mMinHorizontalGap;
        this.mColumn = Math.max(1, (int) ((widthWithoutPadding2 + f10) / (f10 + this.mChildWidth)));
        float widthWithoutPadding3 = getWidthWithoutPadding() - adjustHorizontalMargin();
        float f11 = this.mChildWidth;
        int i7 = this.mColumn;
        this.mHorizontalGap = Math.max(0.0f, (widthWithoutPadding3 - (f11 * i7)) / (i7 - 1));
    }

    private void calculateMargins() {
        int childCount = getChildCount();
        this.mTopMargin = new int[childCount];
        this.mBottomMargin = new int[childCount];
        this.mStartMargin = new int[childCount];
        this.mEndMargin = new int[childCount];
        if (this.mIsIgnoreChildMargin) {
            return;
        }
        int i7 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            if (childAt.getVisibility() != 8) {
                this.mTopMargin[i7] = marginLayoutParams.topMargin;
                this.mBottomMargin[i7] = marginLayoutParams.bottomMargin;
                this.mStartMargin[i7] = marginLayoutParams.getMarginStart();
                this.mEndMargin[i7] = marginLayoutParams.getMarginEnd();
                i7++;
            }
        }
    }

    private int calculateVerticalMargin(int i7) {
        int i10;
        int i11 = 0;
        if (this.mIsIgnoreChildMargin) {
            return 0;
        }
        this.mMaxVerticalMargin = new int[i7 + 1];
        int i12 = 0;
        while (i11 <= i7) {
            int i13 = this.mColumn * i11;
            while (true) {
                i10 = i11 + 1;
                int i14 = this.mColumn;
                if (i13 < i10 * i14) {
                    int[] iArr = this.mTopMargin;
                    if (i13 < iArr.length) {
                        int[] iArr2 = this.mMaxVerticalMargin;
                        int i15 = iArr2[i11];
                        int i16 = iArr[i13];
                        if (i15 < i16) {
                            iArr2[i11] = i16;
                        }
                    }
                    if (i11 > 0 && i13 > 0) {
                        int i17 = i13 - i14;
                        int[] iArr3 = this.mBottomMargin;
                        if (i17 < iArr3.length) {
                            int[] iArr4 = this.mMaxVerticalMargin;
                            if (iArr4[i11] < iArr3[i13 - i14]) {
                                iArr4[i11] = iArr3[i13 - i14];
                            }
                        }
                    }
                    i13++;
                }
            }
            i12 += this.mMaxVerticalMargin[i11];
            i11 = i10;
        }
        return i12;
    }

    private int getVisibleChildCount() {
        int i7 = 0;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            if (getChildAt(i10).getVisibility() != 8) {
                i7++;
            }
        }
        return i7;
    }

    private int getWidthWithoutPadding() {
        return (getMeasuredWidth() - getPaddingStart()) - getPaddingEnd();
    }

    private void initAttr(AttributeSet attributeSet) {
        if (getContext() != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIGridLayout);
            this.mHorizontalGap = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridLayout_couiHorizontalGap, 0.0f);
            this.mMinHorizontalGap = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridLayout_minHorizontalGap, 0.0f);
            this.mVerticalGap = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridLayout_couiVerticalGap, 0.0f);
            this.mChildMinWidth = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridLayout_childMinWidth, 0.0f);
            this.mChildMinHeight = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridLayout_childMinHeight, 0.0f);
            this.mChildHeight = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridLayout_childHeight, 0.0f);
            this.mChildWidth = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridLayout_childWidth, 0.0f);
            this.mChildGridNumber = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIGridLayout_childGridNumber, 0);
            this.mGridMarginType = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIGridLayout_gridMarginType, 1);
            this.mType = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIGridLayout_specificType, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void initUIManager() {
        if (getContext() != null) {
            this.mResponsiveUIModel = new ResponsiveUIModel(getContext(), 0, 0);
        }
    }

    private boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    private int measureHeight(int i7, double d) {
        int iCalculateVerticalMargin = calculateVerticalMargin((int) d);
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        if (mode == Integer.MIN_VALUE) {
            return Math.min(size, (int) (((d - 1.0d) * ((double) this.mVerticalGap)) + (((double) this.mChildHeight) * d) + ((double) iCalculateVerticalMargin)));
        }
        if (mode == 0) {
            return (int) (((d - 1.0d) * ((double) this.mVerticalGap)) + (((double) this.mChildHeight) * d) + ((double) iCalculateVerticalMargin));
        }
        if (mode != 1073741824) {
            return 0;
        }
        return size;
    }

    @Override // android.widget.GridLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        int i13;
        int width;
        super.onLayout(z10, i7, i10, i11, i12);
        int paddingStart = getPaddingStart() + this.mGridMargin;
        int paddingTop = getPaddingTop();
        int i14 = 0;
        for (int i15 = 0; i15 < getChildCount(); i15++) {
            View childAt = getChildAt(i15);
            float f2 = this.mType == 0 ? this.mGridModeColumnWidth[i15 % this.mColumn] : this.mChildWidth;
            int iMax = this.mIsIgnoreChildMargin ? 0 : Math.max(0, this.mMaxHorizontalMargin[i14 % this.mColumn]);
            int iMax2 = this.mIsIgnoreChildMargin ? 0 : Math.max(0, this.mMaxVerticalMargin[i14 / this.mColumn]);
            if (childAt.getVisibility() != 8) {
                if (isLayoutRTL()) {
                    width = (getWidth() - paddingStart) - iMax;
                    i13 = (int) (width - f2);
                } else {
                    i13 = paddingStart + iMax;
                    width = (int) (i13 + f2);
                }
                int i16 = paddingTop + iMax2;
                childAt.layout(i13, i16, width, (int) (i16 + this.mChildHeight));
                i14++;
                if (i14 % this.mColumn == 0) {
                    paddingStart = getPaddingStart() + this.mGridMargin;
                    paddingTop = (int) (paddingTop + this.mChildHeight + this.mVerticalGap + iMax2);
                } else {
                    paddingStart = (int) (paddingStart + this.mHorizontalGap + f2 + iMax);
                }
            }
        }
    }

    @Override // android.widget.GridLayout, android.view.View
    public void onMeasure(int i7, int i10) {
        super.onMeasure(i7, i10);
        calculateMargins();
        int i11 = this.mType;
        if (i11 == 0) {
            calculateInGridMode();
        } else if (i11 == 1) {
            calculateInSpecificGapMode();
        } else if (i11 == 2) {
            calculateInSpecificSizeMode();
        }
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if (this.mChildHeight == 0.0f) {
                this.mChildHeight = childAt.getMeasuredHeight();
            }
            measureChild(childAt, ViewGroup.getChildMeasureSpec(i7, 0, (int) this.mChildWidth), ViewGroup.getChildMeasureSpec(i10, 0, (int) this.mChildHeight));
        }
        setMeasuredDimension(View.resolveSizeAndState(View.MeasureSpec.getSize(i7), i7, 0), measureHeight(i10, Math.ceil(getVisibleChildCount() / this.mColumn)));
    }

    public void setChildGridNumber(int i7) {
        this.mChildGridNumber = i7;
        requestLayout();
    }

    public void setChildHeight(float f2) {
        this.mChildHeight = f2;
        requestLayout();
    }

    public void setChildMinHeight(float f2) {
        this.mChildMinHeight = f2;
        requestLayout();
    }

    public void setChildMinWidth(float f2) {
        this.mChildMinWidth = f2;
        requestLayout();
    }

    public void setChildWidth(float f2) {
        this.mChildWidth = f2;
        requestLayout();
    }

    public void setGridMarginType(int i7) {
        this.mGridMarginType = i7;
        requestLayout();
    }

    public void setHorizontalGap(float f2) {
        this.mHorizontalGap = f2;
        requestLayout();
    }

    public void setIsIgnoreChildMargin(boolean z10) {
        this.mIsIgnoreChildMargin = z10;
    }

    public void setMinHorizontalGap(float f2) {
        this.mMinHorizontalGap = f2;
        requestLayout();
    }

    public void setType(int i7) {
        this.mType = i7;
        requestLayout();
    }

    public void setVerticalGap(float f2) {
        this.mVerticalGap = f2;
        requestLayout();
    }

    public COUIGridLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIGridLayout(Context context, AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, 0);
    }

    public COUIGridLayout(Context context, AttributeSet attributeSet, int i7, int i10) {
        super(context, attributeSet, i7, i10);
        this.mIsIgnoreChildMargin = true;
        initUIManager();
        initAttr(attributeSet);
    }
}
