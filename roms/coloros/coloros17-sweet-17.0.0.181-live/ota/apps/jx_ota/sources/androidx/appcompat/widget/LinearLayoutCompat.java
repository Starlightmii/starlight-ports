package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.appcompat.R$styleable;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutCompat extends ViewGroup {
    private static final String ACCESSIBILITY_CLASS_NAME = "androidx.appcompat.widget.LinearLayoutCompat";
    public static final int HORIZONTAL = 0;
    private static final int INDEX_BOTTOM = 2;
    private static final int INDEX_CENTER_VERTICAL = 0;
    private static final int INDEX_FILL = 3;
    private static final int INDEX_TOP = 1;
    public static final int SHOW_DIVIDER_BEGINNING = 1;
    public static final int SHOW_DIVIDER_END = 4;
    public static final int SHOW_DIVIDER_MIDDLE = 2;
    public static final int SHOW_DIVIDER_NONE = 0;
    public static final int VERTICAL = 1;
    private static final int VERTICAL_GRAVITY_COUNT = 4;
    private boolean mBaselineAligned;
    private int mBaselineAlignedChildIndex;
    private int mBaselineChildTop;
    private Drawable mDivider;
    private int mDividerHeight;
    private int mDividerPadding;
    private int mDividerWidth;
    private int mGravity;
    private int[] mMaxAscent;
    private int[] mMaxDescent;
    private int mOrientation;
    private int mShowDividers;
    private int mTotalLength;
    private boolean mUseLargestChild;
    private float mWeightSum;

    public LinearLayoutCompat(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof v1;
    }

    public void drawDividersHorizontal(Canvas canvas) {
        int right;
        int left;
        int i9;
        int virtualChildCount = getVirtualChildCount();
        boolean zA = c4.a(this);
        for (int i10 = 0; i10 < virtualChildCount; i10++) {
            View virtualChildAt = getVirtualChildAt(i10);
            if (virtualChildAt != null && virtualChildAt.getVisibility() != 8 && hasDividerBeforeChildAt(i10)) {
                v1 v1Var = (v1) virtualChildAt.getLayoutParams();
                drawVerticalDivider(canvas, zA ? virtualChildAt.getRight() + ((LinearLayout.LayoutParams) v1Var).rightMargin : (virtualChildAt.getLeft() - ((LinearLayout.LayoutParams) v1Var).leftMargin) - this.mDividerWidth);
            }
        }
        if (hasDividerBeforeChildAt(virtualChildCount)) {
            View virtualChildAt2 = getVirtualChildAt(virtualChildCount - 1);
            if (virtualChildAt2 != null) {
                v1 v1Var2 = (v1) virtualChildAt2.getLayoutParams();
                if (zA) {
                    left = virtualChildAt2.getLeft() - ((LinearLayout.LayoutParams) v1Var2).leftMargin;
                    i9 = this.mDividerWidth;
                    right = left - i9;
                } else {
                    right = virtualChildAt2.getRight() + ((LinearLayout.LayoutParams) v1Var2).rightMargin;
                }
            } else if (zA) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i9 = this.mDividerWidth;
                right = left - i9;
            }
            drawVerticalDivider(canvas, right);
        }
    }

    public void drawDividersVertical(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i9 = 0; i9 < virtualChildCount; i9++) {
            View virtualChildAt = getVirtualChildAt(i9);
            if (virtualChildAt != null && virtualChildAt.getVisibility() != 8 && hasDividerBeforeChildAt(i9)) {
                drawHorizontalDivider(canvas, (virtualChildAt.getTop() - ((LinearLayout.LayoutParams) ((v1) virtualChildAt.getLayoutParams())).topMargin) - this.mDividerHeight);
            }
        }
        if (hasDividerBeforeChildAt(virtualChildCount)) {
            View virtualChildAt2 = getVirtualChildAt(virtualChildCount - 1);
            drawHorizontalDivider(canvas, virtualChildAt2 == null ? (getHeight() - getPaddingBottom()) - this.mDividerHeight : virtualChildAt2.getBottom() + ((LinearLayout.LayoutParams) ((v1) virtualChildAt2.getLayoutParams())).bottomMargin);
        }
    }

    public void drawHorizontalDivider(Canvas canvas, int i9) {
        this.mDivider.setBounds(getPaddingLeft() + this.mDividerPadding, i9, (getWidth() - getPaddingRight()) - this.mDividerPadding, this.mDividerHeight + i9);
        this.mDivider.draw(canvas);
    }

    public void drawVerticalDivider(Canvas canvas, int i9) {
        this.mDivider.setBounds(i9, getPaddingTop() + this.mDividerPadding, this.mDividerWidth + i9, (getHeight() - getPaddingBottom()) - this.mDividerPadding);
        this.mDivider.draw(canvas);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i9;
        if (this.mBaselineAlignedChildIndex < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i10 = this.mBaselineAlignedChildIndex;
        if (childCount <= i10) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i10);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.mBaselineAlignedChildIndex == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.mBaselineChildTop;
        if (this.mOrientation == 1 && (i9 = this.mGravity & 112) != 48) {
            if (i9 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.mTotalLength) / 2;
            } else if (i9 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.mTotalLength;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((v1) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.mBaselineAlignedChildIndex;
    }

    public int getChildrenSkipCount(View view, int i9) {
        return 0;
    }

    public Drawable getDividerDrawable() {
        return this.mDivider;
    }

    public int getDividerPadding() {
        return this.mDividerPadding;
    }

    public int getDividerWidth() {
        return this.mDividerWidth;
    }

    public int getGravity() {
        return this.mGravity;
    }

    public int getLocationOffset(View view) {
        return 0;
    }

    public int getNextLocationOffset(View view) {
        return 0;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public int getShowDividers() {
        return this.mShowDividers;
    }

    public View getVirtualChildAt(int i9) {
        return getChildAt(i9);
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.mWeightSum;
    }

    public boolean hasDividerBeforeChildAt(int i9) {
        if (i9 == 0) {
            return (this.mShowDividers & 1) != 0;
        }
        if (i9 == getChildCount()) {
            return (this.mShowDividers & 4) != 0;
        }
        if ((this.mShowDividers & 2) == 0) {
            return false;
        }
        for (int i10 = i9 - 1; i10 >= 0; i10--) {
            if (getChildAt(i10).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    public boolean isBaselineAligned() {
        return this.mBaselineAligned;
    }

    public boolean isMeasureWithLargestChildEnabled() {
        return this.mUseLargestChild;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fe  */
    public void layoutHorizontal(int i9, int i10, int i11, int i12) {
        int paddingLeft;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z10;
        int baseline;
        int i17;
        int i18;
        int measuredHeight;
        boolean zA = c4.a(this);
        int paddingTop = getPaddingTop();
        int i19 = i12 - i10;
        int paddingBottom = i19 - getPaddingBottom();
        int paddingBottom2 = (i19 - paddingTop) - getPaddingBottom();
        int virtualChildCount = getVirtualChildCount();
        int i20 = this.mGravity;
        int i21 = 8388615 & i20;
        int i22 = i20 & 112;
        boolean z11 = this.mBaselineAligned;
        int[] iArr = this.mMaxAscent;
        int[] iArr2 = this.mMaxDescent;
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i21, androidx.core.view.f0.d(this));
        if (absoluteGravity != 1) {
            paddingLeft = absoluteGravity != 5 ? getPaddingLeft() : ((getPaddingLeft() + i11) - i9) - this.mTotalLength;
        } else {
            paddingLeft = getPaddingLeft() + (((i11 - i9) - this.mTotalLength) / 2);
        }
        int childrenSkipCount = 0;
        if (zA) {
            i14 = virtualChildCount - 1;
            i13 = -1;
        } else {
            i13 = 1;
            i14 = 0;
        }
        while (childrenSkipCount < virtualChildCount) {
            int i23 = (i13 * childrenSkipCount) + i14;
            View virtualChildAt = getVirtualChildAt(i23);
            if (virtualChildAt == null) {
                paddingLeft = measureNullChild(i23) + paddingLeft;
                i15 = i14;
            } else {
                i15 = i14;
                if (virtualChildAt.getVisibility() != 8) {
                    int measuredWidth = virtualChildAt.getMeasuredWidth();
                    int measuredHeight2 = virtualChildAt.getMeasuredHeight();
                    v1 v1Var = (v1) virtualChildAt.getLayoutParams();
                    i16 = i22;
                    if (z11) {
                        z10 = z11;
                        baseline = ((LinearLayout.LayoutParams) v1Var).height != -1 ? virtualChildAt.getBaseline() : -1;
                        i17 = ((LinearLayout.LayoutParams) v1Var).gravity;
                        if (i17 < 0) {
                            i17 = i16;
                        }
                        i18 = i17 & 112;
                        if (i18 != 16) {
                            measuredHeight = ((((paddingBottom2 - measuredHeight2) / 2) + paddingTop) + ((LinearLayout.LayoutParams) v1Var).topMargin) - ((LinearLayout.LayoutParams) v1Var).bottomMargin;
                        } else if (i18 != 48) {
                            measuredHeight = ((LinearLayout.LayoutParams) v1Var).topMargin + paddingTop;
                            if (baseline != -1) {
                                measuredHeight = (iArr[1] - baseline) + measuredHeight;
                            }
                        } else if (i18 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            measuredHeight = (paddingBottom - measuredHeight2) - ((LinearLayout.LayoutParams) v1Var).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight -= iArr2[2] - (virtualChildAt.getMeasuredHeight() - baseline);
                            }
                        }
                        if (hasDividerBeforeChildAt(i23)) {
                            paddingLeft += this.mDividerWidth;
                        }
                        int i24 = paddingLeft + ((LinearLayout.LayoutParams) v1Var).leftMargin;
                        int locationOffset = getLocationOffset(virtualChildAt) + i24;
                        virtualChildAt.layout(locationOffset, measuredHeight, locationOffset + measuredWidth, measuredHeight2 + measuredHeight);
                        int nextLocationOffset = getNextLocationOffset(virtualChildAt) + measuredWidth + ((LinearLayout.LayoutParams) v1Var).rightMargin + i24;
                        childrenSkipCount += getChildrenSkipCount(virtualChildAt, i23);
                        paddingLeft = nextLocationOffset;
                    } else {
                        z10 = z11;
                    }
                    i17 = ((LinearLayout.LayoutParams) v1Var).gravity;
                    if (i17 < 0) {
                        i17 = i16;
                    }
                    i18 = i17 & 112;
                    if (i18 != 16) {
                        measuredHeight = ((((paddingBottom2 - measuredHeight2) / 2) + paddingTop) + ((LinearLayout.LayoutParams) v1Var).topMargin) - ((LinearLayout.LayoutParams) v1Var).bottomMargin;
                    } else if (i18 != 48) {
                        measuredHeight = ((LinearLayout.LayoutParams) v1Var).topMargin + paddingTop;
                        if (baseline != -1) {
                            measuredHeight = (iArr[1] - baseline) + measuredHeight;
                        }
                    } else if (i18 != 80) {
                        measuredHeight = paddingTop;
                    } else {
                        measuredHeight = (paddingBottom - measuredHeight2) - ((LinearLayout.LayoutParams) v1Var).bottomMargin;
                        if (baseline != -1) {
                            measuredHeight -= iArr2[2] - (virtualChildAt.getMeasuredHeight() - baseline);
                        }
                    }
                    if (hasDividerBeforeChildAt(i23)) {
                        paddingLeft += this.mDividerWidth;
                    }
                    int i25 = paddingLeft + ((LinearLayout.LayoutParams) v1Var).leftMargin;
                    int locationOffset2 = getLocationOffset(virtualChildAt) + i25;
                    virtualChildAt.layout(locationOffset2, measuredHeight, locationOffset2 + measuredWidth, measuredHeight2 + measuredHeight);
                    int nextLocationOffset2 = getNextLocationOffset(virtualChildAt) + measuredWidth + ((LinearLayout.LayoutParams) v1Var).rightMargin + i25;
                    childrenSkipCount += getChildrenSkipCount(virtualChildAt, i23);
                    paddingLeft = nextLocationOffset2;
                }
                childrenSkipCount++;
                i14 = i15;
                virtualChildCount = virtualChildCount;
                i22 = i16;
                z11 = z10;
                i13 = i13;
            }
            i16 = i22;
            z10 = z11;
            childrenSkipCount++;
            i14 = i15;
            virtualChildCount = virtualChildCount;
            i22 = i16;
            z11 = z10;
            i13 = i13;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0099  */
    public void layoutVertical(int i9, int i10, int i11, int i12) {
        int paddingTop;
        int i13;
        int i14;
        int i15;
        int paddingLeft = getPaddingLeft();
        int i16 = i11 - i9;
        int paddingRight = i16 - getPaddingRight();
        int paddingRight2 = (i16 - paddingLeft) - getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i17 = this.mGravity;
        int i18 = i17 & 112;
        int i19 = i17 & 8388615;
        if (i18 != 16) {
            paddingTop = i18 != 80 ? getPaddingTop() : ((getPaddingTop() + i12) - i10) - this.mTotalLength;
        } else {
            paddingTop = (((i12 - i10) - this.mTotalLength) / 2) + getPaddingTop();
        }
        int childrenSkipCount = 0;
        while (childrenSkipCount < virtualChildCount) {
            View virtualChildAt = getVirtualChildAt(childrenSkipCount);
            if (virtualChildAt == null) {
                paddingTop = measureNullChild(childrenSkipCount) + paddingTop;
            } else if (virtualChildAt.getVisibility() != 8) {
                int measuredWidth = virtualChildAt.getMeasuredWidth();
                int measuredHeight = virtualChildAt.getMeasuredHeight();
                v1 v1Var = (v1) virtualChildAt.getLayoutParams();
                int i20 = ((LinearLayout.LayoutParams) v1Var).gravity;
                if (i20 < 0) {
                    i20 = i19;
                }
                WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
                int absoluteGravity = Gravity.getAbsoluteGravity(i20, androidx.core.view.f0.d(this)) & 7;
                if (absoluteGravity != 1) {
                    if (absoluteGravity != 5) {
                        i15 = ((LinearLayout.LayoutParams) v1Var).leftMargin + paddingLeft;
                    } else {
                        i13 = paddingRight - measuredWidth;
                        i14 = ((LinearLayout.LayoutParams) v1Var).rightMargin;
                    }
                    if (hasDividerBeforeChildAt(childrenSkipCount)) {
                        paddingTop += this.mDividerHeight;
                    }
                    int i21 = paddingTop + ((LinearLayout.LayoutParams) v1Var).topMargin;
                    int locationOffset = getLocationOffset(virtualChildAt) + i21;
                    virtualChildAt.layout(i15, locationOffset, measuredWidth + i15, locationOffset + measuredHeight);
                    int nextLocationOffset = getNextLocationOffset(virtualChildAt) + measuredHeight + ((LinearLayout.LayoutParams) v1Var).bottomMargin + i21;
                    childrenSkipCount += getChildrenSkipCount(virtualChildAt, childrenSkipCount);
                    paddingTop = nextLocationOffset;
                } else {
                    i13 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) v1Var).leftMargin;
                    i14 = ((LinearLayout.LayoutParams) v1Var).rightMargin;
                }
                i15 = i13 - i14;
                if (hasDividerBeforeChildAt(childrenSkipCount)) {
                    paddingTop += this.mDividerHeight;
                }
                int i22 = paddingTop + ((LinearLayout.LayoutParams) v1Var).topMargin;
                int locationOffset2 = getLocationOffset(virtualChildAt) + i22;
                virtualChildAt.layout(i15, locationOffset2, measuredWidth + i15, locationOffset2 + measuredHeight);
                int nextLocationOffset2 = getNextLocationOffset(virtualChildAt) + measuredHeight + ((LinearLayout.LayoutParams) v1Var).bottomMargin + i22;
                childrenSkipCount += getChildrenSkipCount(virtualChildAt, childrenSkipCount);
                paddingTop = nextLocationOffset2;
            }
            childrenSkipCount++;
        }
    }

    public void measureChildBeforeLayout(View view, int i9, int i10, int i11, int i12, int i13) {
        measureChildWithMargins(view, i10, i11, i12, i13);
    }

    /* JADX WARN: Code duplicated, block: B:201:0x0488  */
    /* JADX WARN: Code duplicated, block: B:59:0x0182  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ed  */
    public void measureHorizontal(int i9, int i10) {
        int iCombineMeasuredStates;
        int i11;
        int i12;
        int i13;
        int iMax;
        int iMax2;
        int i14;
        int i15;
        int baseline;
        int i16;
        byte b4;
        int i17;
        int i18;
        int i19;
        boolean z10;
        boolean z11;
        v1 v1Var;
        int i20;
        boolean z12;
        int i21;
        int measuredHeight;
        int iMax3;
        int baseline2;
        int i22;
        this.mTotalLength = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i9);
        int mode2 = View.MeasureSpec.getMode(i10);
        if (this.mMaxAscent == null || this.mMaxDescent == null) {
            this.mMaxAscent = new int[4];
            this.mMaxDescent = new int[4];
        }
        int[] iArr = this.mMaxAscent;
        int[] iArr2 = this.mMaxDescent;
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        boolean z13 = this.mBaselineAligned;
        boolean z14 = this.mUseLargestChild;
        int i23 = 1073741824;
        boolean z15 = mode == 1073741824;
        int i24 = 0;
        int childrenSkipCount = 0;
        int iMax4 = 0;
        int iMax5 = 0;
        int iMax6 = 0;
        boolean z16 = false;
        int iCombineMeasuredStates2 = 0;
        boolean z17 = false;
        boolean z18 = true;
        float f3 = 0.0f;
        while (childrenSkipCount < virtualChildCount) {
            View virtualChildAt = getVirtualChildAt(childrenSkipCount);
            if (virtualChildAt == null) {
                this.mTotalLength = measureNullChild(childrenSkipCount) + this.mTotalLength;
                z10 = z14;
                z11 = z13;
                iMax3 = i24;
                i20 = i23;
            } else if (virtualChildAt.getVisibility() == 8) {
                childrenSkipCount += getChildrenSkipCount(virtualChildAt, childrenSkipCount);
                z10 = z14;
                z11 = z13;
                iMax3 = i24;
                i20 = 1073741824;
            } else {
                if (hasDividerBeforeChildAt(childrenSkipCount)) {
                    this.mTotalLength += this.mDividerWidth;
                }
                v1 v1Var2 = (v1) virtualChildAt.getLayoutParams();
                float f10 = ((LinearLayout.LayoutParams) v1Var2).weight;
                float f11 = f3 + f10;
                if (mode == 1073741824 && ((LinearLayout.LayoutParams) v1Var2).width == 0 && f10 > 0.0f) {
                    if (z15) {
                        this.mTotalLength = ((LinearLayout.LayoutParams) v1Var2).leftMargin + ((LinearLayout.LayoutParams) v1Var2).rightMargin + this.mTotalLength;
                    } else {
                        int i25 = this.mTotalLength;
                        this.mTotalLength = Math.max(i25, ((LinearLayout.LayoutParams) v1Var2).leftMargin + i25 + ((LinearLayout.LayoutParams) v1Var2).rightMargin);
                    }
                    if (z13) {
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                        virtualChildAt.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        z10 = z14;
                        z11 = z13;
                        v1Var = v1Var2;
                        i18 = i24;
                        i19 = childrenSkipCount;
                    } else {
                        z10 = z14;
                        z11 = z13;
                        v1Var = v1Var2;
                        z16 = true;
                        i18 = i24;
                        i20 = 1073741824;
                        i19 = childrenSkipCount;
                    }
                    if (mode2 == i20 && ((LinearLayout.LayoutParams) v1Var).height == -1) {
                        z12 = true;
                        z17 = true;
                    } else {
                        z12 = false;
                    }
                    i21 = ((LinearLayout.LayoutParams) v1Var).topMargin + ((LinearLayout.LayoutParams) v1Var).bottomMargin;
                    measuredHeight = virtualChildAt.getMeasuredHeight() + i21;
                    iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, virtualChildAt.getMeasuredState());
                    if (z11 && (baseline2 = virtualChildAt.getBaseline()) != -1) {
                        i22 = ((LinearLayout.LayoutParams) v1Var).gravity;
                        if (i22 < 0) {
                            i22 = this.mGravity;
                        }
                        int i26 = (((i22 & 112) >> 4) & (-2)) >> 1;
                        iArr[i26] = Math.max(iArr[i26], baseline2);
                        iArr2[i26] = Math.max(iArr2[i26], measuredHeight - baseline2);
                    }
                    iMax3 = Math.max(i18, measuredHeight);
                    if (z18 || ((LinearLayout.LayoutParams) v1Var).height != -1) {
                        z18 = false;
                    } else {
                        z18 = true;
                    }
                    if (((LinearLayout.LayoutParams) v1Var).weight > 0.0f) {
                        if (!z12) {
                            i21 = measuredHeight;
                        }
                        iMax6 = Math.max(iMax6, i21);
                    } else {
                        int i27 = iMax6;
                        if (!z12) {
                            i21 = measuredHeight;
                        }
                        iMax5 = Math.max(iMax5, i21);
                        iMax6 = i27;
                    }
                    int i28 = i19;
                    childrenSkipCount = getChildrenSkipCount(virtualChildAt, i28) + i28;
                    f3 = f11;
                } else {
                    int i29 = i24;
                    if (((LinearLayout.LayoutParams) v1Var2).width != 0 || f10 <= 0.0f) {
                        b4 = -2;
                        i17 = Integer.MIN_VALUE;
                    } else {
                        b4 = -2;
                        ((LinearLayout.LayoutParams) v1Var2).width = -2;
                        i17 = 0;
                    }
                    int i30 = i17;
                    i18 = i29;
                    i19 = childrenSkipCount;
                    z10 = z14;
                    z11 = z13;
                    measureChildBeforeLayout(virtualChildAt, childrenSkipCount, i9, f11 == 0.0f ? this.mTotalLength : 0, i10, 0);
                    v1Var = v1Var2;
                    if (i30 != Integer.MIN_VALUE) {
                        ((LinearLayout.LayoutParams) v1Var).width = i30;
                    }
                    int measuredWidth = virtualChildAt.getMeasuredWidth();
                    if (z15) {
                        this.mTotalLength = getNextLocationOffset(virtualChildAt) + ((LinearLayout.LayoutParams) v1Var).leftMargin + measuredWidth + ((LinearLayout.LayoutParams) v1Var).rightMargin + this.mTotalLength;
                    } else {
                        int i31 = this.mTotalLength;
                        this.mTotalLength = Math.max(i31, getNextLocationOffset(virtualChildAt) + i31 + measuredWidth + ((LinearLayout.LayoutParams) v1Var).leftMargin + ((LinearLayout.LayoutParams) v1Var).rightMargin);
                    }
                    if (z10) {
                        iMax4 = Math.max(measuredWidth, iMax4);
                    }
                }
                i20 = 1073741824;
                if (mode2 == i20) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                i21 = ((LinearLayout.LayoutParams) v1Var).topMargin + ((LinearLayout.LayoutParams) v1Var).bottomMargin;
                measuredHeight = virtualChildAt.getMeasuredHeight() + i21;
                iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, virtualChildAt.getMeasuredState());
                if (z11) {
                    i22 = ((LinearLayout.LayoutParams) v1Var).gravity;
                    if (i22 < 0) {
                        i22 = this.mGravity;
                    }
                    int i210 = (((i22 & 112) >> 4) & (-2)) >> 1;
                    iArr[i210] = Math.max(iArr[i210], baseline2);
                    iArr2[i210] = Math.max(iArr2[i210], measuredHeight - baseline2);
                }
                iMax3 = Math.max(i18, measuredHeight);
                if (z18) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                if (((LinearLayout.LayoutParams) v1Var).weight > 0.0f) {
                    if (!z12) {
                        i21 = measuredHeight;
                    }
                    iMax6 = Math.max(iMax6, i21);
                } else {
                    int i211 = iMax6;
                    if (!z12) {
                        i21 = measuredHeight;
                    }
                    iMax5 = Math.max(iMax5, i21);
                    iMax6 = i211;
                }
                int i212 = i19;
                childrenSkipCount = getChildrenSkipCount(virtualChildAt, i212) + i212;
                f3 = f11;
            }
            childrenSkipCount++;
            i23 = i20;
            i24 = iMax3;
            z13 = z11;
            z14 = z10;
        }
        boolean z19 = z14;
        boolean z20 = z13;
        int i32 = iMax5;
        int i33 = iCombineMeasuredStates2;
        int i34 = i24;
        int i35 = iMax6;
        if (this.mTotalLength > 0 && hasDividerBeforeChildAt(virtualChildCount)) {
            this.mTotalLength += this.mDividerWidth;
        }
        int i36 = iArr[1];
        int iMax7 = (i36 == -1 && iArr[0] == -1 && iArr[2] == -1 && iArr[3] == -1) ? i34 : Math.max(i34, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[3], Math.max(iArr[0], Math.max(i36, iArr[2]))));
        if (z19 && (mode == Integer.MIN_VALUE || mode == 0)) {
            this.mTotalLength = 0;
            int childrenSkipCount2 = 0;
            while (childrenSkipCount2 < virtualChildCount) {
                View virtualChildAt2 = getVirtualChildAt(childrenSkipCount2);
                if (virtualChildAt2 == null) {
                    this.mTotalLength = measureNullChild(childrenSkipCount2) + this.mTotalLength;
                } else if (virtualChildAt2.getVisibility() == 8) {
                    childrenSkipCount2 += getChildrenSkipCount(virtualChildAt2, childrenSkipCount2);
                } else {
                    v1 v1Var3 = (v1) virtualChildAt2.getLayoutParams();
                    if (z15) {
                        this.mTotalLength = getNextLocationOffset(virtualChildAt2) + ((LinearLayout.LayoutParams) v1Var3).leftMargin + iMax4 + ((LinearLayout.LayoutParams) v1Var3).rightMargin + this.mTotalLength;
                    } else {
                        int i37 = this.mTotalLength;
                        this.mTotalLength = Math.max(i37, getNextLocationOffset(virtualChildAt2) + i37 + iMax4 + ((LinearLayout.LayoutParams) v1Var3).leftMargin + ((LinearLayout.LayoutParams) v1Var3).rightMargin);
                    }
                    childrenSkipCount2++;
                    iMax7 = iMax7;
                }
                childrenSkipCount2++;
                iMax7 = iMax7;
            }
        }
        int i38 = iMax7;
        int paddingRight = getPaddingRight() + getPaddingLeft() + this.mTotalLength;
        this.mTotalLength = paddingRight;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i9, 0);
        int i39 = (16777215 & iResolveSizeAndState) - this.mTotalLength;
        if (z16 || (i39 != 0 && f3 > 0.0f)) {
            float f12 = this.mWeightSum;
            if (f12 > 0.0f) {
                f3 = f12;
            }
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            this.mTotalLength = 0;
            int i40 = i32;
            iCombineMeasuredStates = i33;
            int i41 = 0;
            int iMax8 = -1;
            while (i41 < virtualChildCount) {
                View virtualChildAt3 = getVirtualChildAt(i41);
                if (virtualChildAt3 == null || virtualChildAt3.getVisibility() == 8) {
                    iResolveSizeAndState = iResolveSizeAndState;
                    virtualChildCount = virtualChildCount;
                    i14 = i39;
                } else {
                    v1 v1Var4 = (v1) virtualChildAt3.getLayoutParams();
                    float f13 = ((LinearLayout.LayoutParams) v1Var4).weight;
                    if (f13 > 0.0f) {
                        int i42 = (int) ((i39 * f13) / f3);
                        float f14 = f3 - f13;
                        i14 = i39 - i42;
                        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingBottom() + getPaddingTop() + ((LinearLayout.LayoutParams) v1Var4).topMargin + ((LinearLayout.LayoutParams) v1Var4).bottomMargin, ((LinearLayout.LayoutParams) v1Var4).height);
                        if (((LinearLayout.LayoutParams) v1Var4).width == 0) {
                            i16 = 1073741824;
                            if (mode == 1073741824) {
                                if (i42 <= 0) {
                                    i42 = 0;
                                }
                                virtualChildAt3.measure(View.MeasureSpec.makeMeasureSpec(i42, 1073741824), childMeasureSpec);
                            }
                            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, virtualChildAt3.getMeasuredState() & (-16777216));
                            f3 = f14;
                        } else {
                            i16 = 1073741824;
                        }
                        int measuredWidth2 = virtualChildAt3.getMeasuredWidth() + i42;
                        if (measuredWidth2 < 0) {
                            measuredWidth2 = 0;
                        }
                        virtualChildAt3.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, i16), childMeasureSpec);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, virtualChildAt3.getMeasuredState() & (-16777216));
                        f3 = f14;
                    } else {
                        i14 = i39;
                    }
                    if (z15) {
                        this.mTotalLength = getNextLocationOffset(virtualChildAt3) + virtualChildAt3.getMeasuredWidth() + ((LinearLayout.LayoutParams) v1Var4).leftMargin + ((LinearLayout.LayoutParams) v1Var4).rightMargin + this.mTotalLength;
                    } else {
                        int i43 = this.mTotalLength;
                        this.mTotalLength = Math.max(i43, getNextLocationOffset(virtualChildAt3) + virtualChildAt3.getMeasuredWidth() + i43 + ((LinearLayout.LayoutParams) v1Var4).leftMargin + ((LinearLayout.LayoutParams) v1Var4).rightMargin);
                    }
                    boolean z21 = mode2 != 1073741824 && ((LinearLayout.LayoutParams) v1Var4).height == -1;
                    int i44 = ((LinearLayout.LayoutParams) v1Var4).topMargin + ((LinearLayout.LayoutParams) v1Var4).bottomMargin;
                    int measuredHeight2 = virtualChildAt3.getMeasuredHeight() + i44;
                    iMax8 = Math.max(iMax8, measuredHeight2);
                    if (!z21) {
                        i44 = measuredHeight2;
                    }
                    int iMax9 = Math.max(i40, i44);
                    if (z18) {
                        i15 = -1;
                        boolean z22 = ((LinearLayout.LayoutParams) v1Var4).height == -1;
                        if (!z20 && (baseline = virtualChildAt3.getBaseline()) != i15) {
                            int i45 = ((LinearLayout.LayoutParams) v1Var4).gravity;
                            if (i45 < 0) {
                                i45 = this.mGravity;
                            }
                            int i46 = (((i45 & 112) >> 4) & (-2)) >> 1;
                            iArr[i46] = Math.max(iArr[i46], baseline);
                            iArr2[i46] = Math.max(iArr2[i46], measuredHeight2 - baseline);
                        }
                        i40 = iMax9;
                        z18 = z22;
                    } else {
                        i15 = -1;
                    }
                    if (!z20) {
                    }
                    i40 = iMax9;
                    z18 = z22;
                }
                i41++;
                virtualChildCount = virtualChildCount;
                iResolveSizeAndState = iResolveSizeAndState;
                i39 = i14;
            }
            i11 = iResolveSizeAndState;
            i12 = virtualChildCount;
            this.mTotalLength = getPaddingRight() + getPaddingLeft() + this.mTotalLength;
            int i47 = iArr[1];
            if (i47 == -1 && iArr[0] == -1 && iArr[2] == -1 && iArr[3] == -1) {
                iMax = iMax8;
                i13 = 0;
            } else {
                i13 = 0;
                iMax = Math.max(iMax8, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[3], Math.max(iArr[0], Math.max(i47, iArr[2]))));
            }
            iMax2 = i40;
        } else {
            iMax2 = Math.max(i32, i35);
            if (z19 && mode != 1073741824) {
                for (int i48 = 0; i48 < virtualChildCount; i48++) {
                    View virtualChildAt4 = getVirtualChildAt(i48);
                    if (virtualChildAt4 != null && virtualChildAt4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((v1) virtualChildAt4.getLayoutParams())).weight > 0.0f) {
                        virtualChildAt4.measure(View.MeasureSpec.makeMeasureSpec(iMax4, 1073741824), View.MeasureSpec.makeMeasureSpec(virtualChildAt4.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i11 = iResolveSizeAndState;
            i12 = virtualChildCount;
            iMax = i38;
            iCombineMeasuredStates = i33;
            i13 = 0;
        }
        if (z18 || mode2 == 1073741824) {
            iMax2 = iMax;
        }
        setMeasuredDimension(i11 | ((-16777216) & iCombineMeasuredStates), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax2, getSuggestedMinimumHeight()), i10, iCombineMeasuredStates << 16));
        if (z17) {
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
            int i49 = i12;
            for (int i50 = i13; i50 < i49; i50++) {
                View virtualChildAt5 = getVirtualChildAt(i50);
                if (virtualChildAt5.getVisibility() != 8) {
                    v1 v1Var5 = (v1) virtualChildAt5.getLayoutParams();
                    if (((LinearLayout.LayoutParams) v1Var5).height == -1) {
                        int i51 = ((LinearLayout.LayoutParams) v1Var5).width;
                        ((LinearLayout.LayoutParams) v1Var5).width = virtualChildAt5.getMeasuredWidth();
                        measureChildWithMargins(virtualChildAt5, i9, 0, iMakeMeasureSpec2, 0);
                        ((LinearLayout.LayoutParams) v1Var5).width = i51;
                    }
                }
            }
        }
    }

    public int measureNullChild(int i9) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:155:0x030d  */
    public void measureVertical(int i9, int i10) {
        int iMax;
        int i11;
        int iMax2;
        int i12;
        int i13;
        boolean z10;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int iMax3;
        int i20;
        int i21;
        boolean z11;
        int iMax4;
        int i22;
        this.mTotalLength = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i9);
        int mode2 = View.MeasureSpec.getMode(i10);
        int i23 = this.mBaselineAlignedChildIndex;
        boolean z12 = this.mUseLargestChild;
        int i24 = 0;
        int i25 = 0;
        int iMax5 = 0;
        int i26 = 0;
        int i27 = 0;
        int childrenSkipCount = 0;
        boolean z13 = false;
        boolean z14 = false;
        float f3 = 0.0f;
        boolean z15 = true;
        while (true) {
            int i28 = i27;
            int i29 = 8;
            if (childrenSkipCount >= virtualChildCount) {
                int iCombineMeasuredStates = i24;
                int i30 = iMax5;
                int i31 = mode2;
                int i32 = i26;
                int i33 = i25;
                int i34 = virtualChildCount;
                if (this.mTotalLength > 0 && hasDividerBeforeChildAt(i34)) {
                    this.mTotalLength += this.mDividerHeight;
                }
                int i35 = i31;
                if (z12 && (i35 == Integer.MIN_VALUE || i35 == 0)) {
                    this.mTotalLength = 0;
                    int childrenSkipCount2 = 0;
                    while (childrenSkipCount2 < i34) {
                        View virtualChildAt = getVirtualChildAt(childrenSkipCount2);
                        if (virtualChildAt == null) {
                            this.mTotalLength = measureNullChild(childrenSkipCount2) + this.mTotalLength;
                        } else if (virtualChildAt.getVisibility() == i29) {
                            childrenSkipCount2 += getChildrenSkipCount(virtualChildAt, childrenSkipCount2);
                        } else {
                            v1 v1Var = (v1) virtualChildAt.getLayoutParams();
                            int i36 = this.mTotalLength;
                            this.mTotalLength = Math.max(i36, getNextLocationOffset(virtualChildAt) + i36 + i30 + ((LinearLayout.LayoutParams) v1Var).topMargin + ((LinearLayout.LayoutParams) v1Var).bottomMargin);
                        }
                        childrenSkipCount2++;
                        i29 = 8;
                    }
                }
                int paddingBottom = getPaddingBottom() + getPaddingTop() + this.mTotalLength;
                this.mTotalLength = paddingBottom;
                int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i10, 0);
                int i37 = (16777215 & iResolveSizeAndState) - this.mTotalLength;
                if (z13 || (i37 != 0 && f3 > 0.0f)) {
                    float f10 = this.mWeightSum;
                    if (f10 > 0.0f) {
                        f3 = f10;
                    }
                    this.mTotalLength = 0;
                    int i38 = i28;
                    iMax = i33;
                    int i39 = 0;
                    while (i39 < i34) {
                        View virtualChildAt2 = getVirtualChildAt(i39);
                        if (virtualChildAt2.getVisibility() == 8) {
                            i12 = i35;
                        } else {
                            v1 v1Var2 = (v1) virtualChildAt2.getLayoutParams();
                            float f11 = ((LinearLayout.LayoutParams) v1Var2).weight;
                            if (f11 > 0.0f) {
                                int i40 = (int) ((i37 * f11) / f3);
                                float f12 = f3 - f11;
                                i37 -= i40;
                                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i9, getPaddingRight() + getPaddingLeft() + ((LinearLayout.LayoutParams) v1Var2).leftMargin + ((LinearLayout.LayoutParams) v1Var2).rightMargin, ((LinearLayout.LayoutParams) v1Var2).width);
                                if (((LinearLayout.LayoutParams) v1Var2).height == 0) {
                                    i14 = 1073741824;
                                    if (i35 == 1073741824) {
                                        if (i40 <= 0) {
                                            i40 = 0;
                                        }
                                        virtualChildAt2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i40, 1073741824));
                                    }
                                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, virtualChildAt2.getMeasuredState() & (-256));
                                    f3 = f12;
                                } else {
                                    i14 = 1073741824;
                                }
                                int measuredHeight = virtualChildAt2.getMeasuredHeight() + i40;
                                if (measuredHeight < 0) {
                                    measuredHeight = 0;
                                }
                                virtualChildAt2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, i14));
                                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, virtualChildAt2.getMeasuredState() & (-256));
                                f3 = f12;
                            }
                            int i41 = ((LinearLayout.LayoutParams) v1Var2).leftMargin + ((LinearLayout.LayoutParams) v1Var2).rightMargin;
                            int measuredWidth = virtualChildAt2.getMeasuredWidth() + i41;
                            iMax = Math.max(iMax, measuredWidth);
                            float f13 = f3;
                            if (mode != 1073741824) {
                                i12 = i35;
                                i13 = -1;
                                if (((LinearLayout.LayoutParams) v1Var2).width != -1) {
                                }
                                int iMax6 = Math.max(i38, i41);
                                if (z15 || ((LinearLayout.LayoutParams) v1Var2).width != i13) {
                                    z10 = false;
                                } else {
                                    z10 = true;
                                }
                                int i42 = this.mTotalLength;
                                this.mTotalLength = Math.max(i42, getNextLocationOffset(virtualChildAt2) + virtualChildAt2.getMeasuredHeight() + i42 + ((LinearLayout.LayoutParams) v1Var2).topMargin + ((LinearLayout.LayoutParams) v1Var2).bottomMargin);
                                i38 = iMax6;
                                z15 = z10;
                                f3 = f13;
                            } else {
                                i12 = i35;
                                i13 = -1;
                            }
                            i41 = measuredWidth;
                            int iMax7 = Math.max(i38, i41);
                            if (z15) {
                                z10 = false;
                            } else {
                                z10 = false;
                            }
                            int i43 = this.mTotalLength;
                            this.mTotalLength = Math.max(i43, getNextLocationOffset(virtualChildAt2) + virtualChildAt2.getMeasuredHeight() + i43 + ((LinearLayout.LayoutParams) v1Var2).topMargin + ((LinearLayout.LayoutParams) v1Var2).bottomMargin);
                            i38 = iMax7;
                            z15 = z10;
                            f3 = f13;
                        }
                        i39++;
                        i35 = i12;
                    }
                    this.mTotalLength = getPaddingBottom() + getPaddingTop() + this.mTotalLength;
                    i11 = iCombineMeasuredStates;
                    iMax2 = i38;
                } else {
                    iMax2 = Math.max(i28, i32);
                    if (z12 && i35 != 1073741824) {
                        for (int i44 = 0; i44 < i34; i44++) {
                            View virtualChildAt3 = getVirtualChildAt(i44);
                            if (virtualChildAt3 != null && virtualChildAt3.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((v1) virtualChildAt3.getLayoutParams())).weight > 0.0f) {
                                virtualChildAt3.measure(View.MeasureSpec.makeMeasureSpec(virtualChildAt3.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i30, 1073741824));
                            }
                        }
                    }
                    iMax = i33;
                    i11 = iCombineMeasuredStates;
                }
                if (z15 || mode == 1073741824) {
                    iMax2 = iMax;
                }
                setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax2, getSuggestedMinimumWidth()), i9, i11), iResolveSizeAndState);
                if (z14) {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
                    for (int i45 = 0; i45 < i34; i45++) {
                        View virtualChildAt4 = getVirtualChildAt(i45);
                        if (virtualChildAt4.getVisibility() != 8) {
                            v1 v1Var3 = (v1) virtualChildAt4.getLayoutParams();
                            if (((LinearLayout.LayoutParams) v1Var3).width == -1) {
                                int i46 = ((LinearLayout.LayoutParams) v1Var3).height;
                                ((LinearLayout.LayoutParams) v1Var3).height = virtualChildAt4.getMeasuredHeight();
                                measureChildWithMargins(virtualChildAt4, iMakeMeasureSpec, 0, i10, 0);
                                ((LinearLayout.LayoutParams) v1Var3).height = i46;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            View virtualChildAt5 = getVirtualChildAt(childrenSkipCount);
            if (virtualChildAt5 == null) {
                this.mTotalLength = measureNullChild(childrenSkipCount) + this.mTotalLength;
            } else {
                if (virtualChildAt5.getVisibility() == 8) {
                    childrenSkipCount += getChildrenSkipCount(virtualChildAt5, childrenSkipCount);
                } else {
                    if (hasDividerBeforeChildAt(childrenSkipCount)) {
                        this.mTotalLength += this.mDividerHeight;
                    }
                    v1 v1Var4 = (v1) virtualChildAt5.getLayoutParams();
                    float f14 = ((LinearLayout.LayoutParams) v1Var4).weight;
                    float f15 = f3 + f14;
                    if (mode2 == 1073741824 && ((LinearLayout.LayoutParams) v1Var4).height == 0 && f14 > 0.0f) {
                        int i47 = this.mTotalLength;
                        this.mTotalLength = Math.max(i47, ((LinearLayout.LayoutParams) v1Var4).topMargin + i47 + ((LinearLayout.LayoutParams) v1Var4).bottomMargin);
                        i17 = i25;
                        iMax3 = i28;
                        i16 = i24;
                        z13 = true;
                        i20 = virtualChildCount;
                        i18 = mode2;
                        i19 = i26;
                        i21 = childrenSkipCount;
                    } else {
                        int i48 = i24;
                        if (((LinearLayout.LayoutParams) v1Var4).height != 0 || f14 <= 0.0f) {
                            i15 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) v1Var4).height = -2;
                            i15 = 0;
                        }
                        i16 = i48;
                        i17 = i25;
                        int i49 = iMax5;
                        i18 = mode2;
                        i19 = i26;
                        int i50 = i15;
                        iMax3 = i28;
                        i20 = virtualChildCount;
                        i21 = childrenSkipCount;
                        measureChildBeforeLayout(virtualChildAt5, childrenSkipCount, i9, 0, i10, f15 == 0.0f ? this.mTotalLength : 0);
                        if (i50 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) v1Var4).height = i50;
                        }
                        int measuredHeight2 = virtualChildAt5.getMeasuredHeight();
                        int i51 = this.mTotalLength;
                        this.mTotalLength = Math.max(i51, getNextLocationOffset(virtualChildAt5) + i51 + measuredHeight2 + ((LinearLayout.LayoutParams) v1Var4).topMargin + ((LinearLayout.LayoutParams) v1Var4).bottomMargin);
                        iMax5 = z12 ? Math.max(measuredHeight2, i49) : i49;
                    }
                    if (i23 >= 0 && i23 == i21 + 1) {
                        this.mBaselineChildTop = this.mTotalLength;
                    }
                    if (i21 < i23 && ((LinearLayout.LayoutParams) v1Var4).weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    if (mode == 1073741824 || ((LinearLayout.LayoutParams) v1Var4).width != -1) {
                        z11 = false;
                    } else {
                        z11 = true;
                        z14 = true;
                    }
                    int i52 = ((LinearLayout.LayoutParams) v1Var4).leftMargin + ((LinearLayout.LayoutParams) v1Var4).rightMargin;
                    int measuredWidth2 = virtualChildAt5.getMeasuredWidth() + i52;
                    int iMax8 = Math.max(i17, measuredWidth2);
                    int iCombineMeasuredStates2 = View.combineMeasuredStates(i16, virtualChildAt5.getMeasuredState());
                    z15 = z15 && ((LinearLayout.LayoutParams) v1Var4).width == -1;
                    if (((LinearLayout.LayoutParams) v1Var4).weight > 0.0f) {
                        if (!z11) {
                            i52 = measuredWidth2;
                        }
                        iMax4 = Math.max(i19, i52);
                    } else {
                        if (!z11) {
                            i52 = measuredWidth2;
                        }
                        iMax3 = Math.max(iMax3, i52);
                        iMax4 = i19;
                    }
                    childrenSkipCount = getChildrenSkipCount(virtualChildAt5, i21) + i21;
                    i25 = iMax8;
                    i24 = iCombineMeasuredStates2;
                    i27 = iMax3;
                    i22 = 1;
                    i26 = iMax4;
                    f3 = f15;
                }
                childrenSkipCount += i22;
                virtualChildCount = i20;
                mode2 = i18;
            }
            i18 = mode2;
            i27 = i28;
            i22 = 1;
            i20 = virtualChildCount;
            childrenSkipCount += i22;
            virtualChildCount = i20;
            mode2 = i18;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.mDivider == null) {
            return;
        }
        if (this.mOrientation == 1) {
            drawDividersVertical(canvas);
        } else {
            drawDividersHorizontal(canvas);
        }
    }

    public CharSequence onDump() {
        return toString();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(ACCESSIBILITY_CLASS_NAME);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(ACCESSIBILITY_CLASS_NAME);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        if (this.mOrientation == 1) {
            layoutVertical(i9, i10, i11, i12);
        } else {
            layoutHorizontal(i9, i10, i11, i12);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i9, int i10) {
        if (this.mOrientation == 1) {
            measureVertical(i9, i10);
        } else {
            measureHorizontal(i9, i10);
        }
    }

    public void setBaselineAligned(boolean z10) {
        this.mBaselineAligned = z10;
    }

    public void setBaselineAlignedChildIndex(int i9) {
        if (i9 >= 0 && i9 < getChildCount()) {
            this.mBaselineAlignedChildIndex = i9;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.mDivider) {
            return;
        }
        this.mDivider = drawable;
        if (drawable != null) {
            this.mDividerWidth = drawable.getIntrinsicWidth();
            this.mDividerHeight = drawable.getIntrinsicHeight();
        } else {
            this.mDividerWidth = 0;
            this.mDividerHeight = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i9) {
        this.mDividerPadding = i9;
    }

    public void setGravity(int i9) {
        if (this.mGravity != i9) {
            if ((8388615 & i9) == 0) {
                i9 |= 8388611;
            }
            if ((i9 & 112) == 0) {
                i9 |= 48;
            }
            this.mGravity = i9;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i9) {
        int i10 = i9 & 8388615;
        int i11 = this.mGravity;
        if ((8388615 & i11) != i10) {
            this.mGravity = i10 | ((-8388616) & i11);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z10) {
        this.mUseLargestChild = z10;
    }

    public void setOrientation(int i9) {
        if (this.mOrientation != i9) {
            this.mOrientation = i9;
            requestLayout();
        }
    }

    public void setShowDividers(int i9) {
        if (i9 != this.mShowDividers) {
            requestLayout();
        }
        this.mShowDividers = i9;
    }

    public void setVerticalGravity(int i9) {
        int i10 = i9 & 112;
        int i11 = this.mGravity;
        if ((i11 & 112) != i10) {
            this.mGravity = i10 | (i11 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f3) {
        this.mWeightSum = Math.max(0.0f, f3);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public v1 generateDefaultLayoutParams() {
        int i9 = this.mOrientation;
        if (i9 == 0) {
            return new v1(-2, -2);
        }
        if (i9 == 1) {
            return new v1(-1, -2);
        }
        return null;
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.mBaselineAligned = true;
        this.mBaselineAlignedChildIndex = -1;
        this.mBaselineChildTop = 0;
        this.mGravity = 8388659;
        int[] iArr = R$styleable.LinearLayoutCompat;
        n3 n3VarF = n3.f(context, attributeSet, iArr, i9, 0);
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        androidx.core.view.q0.c(this, context, iArr, attributeSet, n3VarF.f820b, i9, 0);
        int i10 = R$styleable.LinearLayoutCompat_android_orientation;
        TypedArray typedArray = n3VarF.f820b;
        int i11 = typedArray.getInt(i10, -1);
        if (i11 >= 0) {
            setOrientation(i11);
        }
        int i12 = typedArray.getInt(R$styleable.LinearLayoutCompat_android_gravity, -1);
        if (i12 >= 0) {
            setGravity(i12);
        }
        boolean z10 = typedArray.getBoolean(R$styleable.LinearLayoutCompat_android_baselineAligned, true);
        if (!z10) {
            setBaselineAligned(z10);
        }
        this.mWeightSum = typedArray.getFloat(R$styleable.LinearLayoutCompat_android_weightSum, -1.0f);
        this.mBaselineAlignedChildIndex = typedArray.getInt(R$styleable.LinearLayoutCompat_android_baselineAlignedChildIndex, -1);
        this.mUseLargestChild = typedArray.getBoolean(R$styleable.LinearLayoutCompat_measureWithLargestChild, false);
        setDividerDrawable(n3VarF.b(R$styleable.LinearLayoutCompat_divider));
        this.mShowDividers = typedArray.getInt(R$styleable.LinearLayoutCompat_showDividers, 0);
        this.mDividerPadding = typedArray.getDimensionPixelSize(R$styleable.LinearLayoutCompat_dividerPadding, 0);
        n3VarF.g();
    }

    @Override // android.view.ViewGroup
    public v1 generateLayoutParams(AttributeSet attributeSet) {
        return new v1(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public v1 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new v1(layoutParams);
    }
}
