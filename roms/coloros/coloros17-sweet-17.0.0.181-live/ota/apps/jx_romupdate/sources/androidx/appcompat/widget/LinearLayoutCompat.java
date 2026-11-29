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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.ac;
import defpackage.cf;
import defpackage.mg;
import defpackage.ng;
import defpackage.wg;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutCompat extends ViewGroup {
    public boolean a;
    public final int b;
    public int c;
    public final int d;
    public final int e;
    public int f;
    public final float g;
    public final boolean h;
    public int[] i;
    public int[] j;
    public final Drawable k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;

    public LinearLayoutCompat(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = true;
        this.b = -1;
        this.c = 0;
        this.e = 8388659;
        int[] iArr = ac.n;
        cf cfVarE = cf.e(context, attributeSet, iArr, i);
        TypedArray typedArray = cfVarE.b;
        WeakHashMap weakHashMap = ng.a;
        mg.a(this, context, iArr, attributeSet, typedArray, i, 0);
        TypedArray typedArray2 = cfVarE.b;
        int i2 = typedArray2.getInt(1, -1);
        if (i2 >= 0 && this.d != i2) {
            this.d = i2;
            requestLayout();
        }
        int i3 = typedArray2.getInt(0, -1);
        if (i3 >= 0 && this.e != i3) {
            i3 = (8388615 & i3) == 0 ? i3 | 8388611 : i3;
            this.e = (i3 & 112) == 0 ? i3 | 48 : i3;
            requestLayout();
        }
        boolean z = typedArray2.getBoolean(2, true);
        if (!z) {
            this.a = z;
        }
        this.g = typedArray2.getFloat(4, -1.0f);
        this.b = typedArray2.getInt(3, -1);
        this.h = typedArray2.getBoolean(7, false);
        Drawable drawableB = cfVarE.b(5);
        if (drawableB != this.k) {
            this.k = drawableB;
            if (drawableB != null) {
                this.l = drawableB.getIntrinsicWidth();
                this.m = drawableB.getIntrinsicHeight();
            } else {
                this.l = 0;
                this.m = 0;
            }
            setWillNotDraw(drawableB == null);
            requestLayout();
        }
        this.n = typedArray2.getInt(8, 0);
        this.o = typedArray2.getDimensionPixelSize(6, 0);
        cfVarE.f();
    }

    public final void c(Canvas canvas, int i) {
        int paddingLeft = getPaddingLeft();
        int i2 = this.o;
        this.k.setBounds(paddingLeft + i2, i, (getWidth() - getPaddingRight()) - i2, this.m + i);
        this.k.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public final void d(Canvas canvas, int i) {
        int paddingTop = getPaddingTop();
        int i2 = this.o;
        this.k.setBounds(i, paddingTop + i2, this.l + i, (getHeight() - getPaddingBottom()) - i2);
        this.k.draw(canvas);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        int i = this.d;
        if (i == 0) {
            return new LayoutParams(-2);
        }
        if (i == 1) {
            return new LayoutParams(-1);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final int getBaseline() {
        int i;
        int i2 = this.b;
        if (i2 < 0) {
            return super.getBaseline();
        }
        if (getChildCount() <= i2) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i2);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (i2 == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.c;
        if (this.d == 1 && (i = this.e & 112) != 48) {
            if (i == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f) / 2;
            } else if (i == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f;
            }
        }
        return bottom + ((ViewGroup.MarginLayoutParams) ((LayoutParams) childAt.getLayoutParams())).topMargin + baseline;
    }

    public final boolean h(int i) {
        int i2 = this.n;
        if (i == 0) {
            return (i2 & 1) != 0;
        }
        if (i == getChildCount()) {
            return (i2 & 4) != 0;
        }
        if ((i2 & 2) != 0) {
            for (int i3 = i - 1; i3 >= 0; i3--) {
                if (getChildAt(i3).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int right;
        int left;
        int paddingRight;
        int i2;
        int bottom;
        if (this.k == null) {
            return;
        }
        int i3 = 0;
        if (this.d == 1) {
            int childCount = getChildCount();
            while (true) {
                i2 = this.m;
                if (i3 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i3);
                if (childAt != null && childAt.getVisibility() != 8 && h(i3)) {
                    c(canvas, (childAt.getTop() - ((ViewGroup.MarginLayoutParams) ((LayoutParams) childAt.getLayoutParams())).topMargin) - i2);
                }
                i3++;
            }
            if (h(childCount)) {
                View childAt2 = getChildAt(childCount - 1);
                if (childAt2 == null) {
                    bottom = (getHeight() - getPaddingBottom()) - i2;
                } else {
                    bottom = childAt2.getBottom() + ((ViewGroup.MarginLayoutParams) ((LayoutParams) childAt2.getLayoutParams())).bottomMargin;
                }
                c(canvas, bottom);
                return;
            }
            return;
        }
        int childCount2 = getChildCount();
        boolean zA = wg.a(this);
        while (true) {
            i = this.l;
            if (i3 >= childCount2) {
                break;
            }
            View childAt3 = getChildAt(i3);
            if (childAt3 != null && childAt3.getVisibility() != 8 && h(i3)) {
                LayoutParams layoutParams = (LayoutParams) childAt3.getLayoutParams();
                d(canvas, zA ? childAt3.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : (childAt3.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - i);
            }
            i3++;
        }
        if (h(childCount2)) {
            View childAt4 = getChildAt(childCount2 - 1);
            if (childAt4 != null) {
                LayoutParams layoutParams2 = (LayoutParams) childAt4.getLayoutParams();
                if (zA) {
                    left = childAt4.getLeft();
                    paddingRight = ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                    right = (left - paddingRight) - i;
                } else {
                    right = childAt4.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                }
            } else if (zA) {
                right = getPaddingLeft();
            } else {
                left = getWidth();
                paddingRight = getPaddingRight();
                right = (left - paddingRight) - i;
            }
            d(canvas, right);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0155  */
    /* JADX WARN: Code duplicated, block: B:61:0x015f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0163  */
    /* JADX WARN: Code duplicated, block: B:65:0x0167  */
    /* JADX WARN: Code duplicated, block: B:66:0x016a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0172  */
    /* JADX WARN: Code duplicated, block: B:70:0x017e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0184  */
    /* JADX WARN: Code duplicated, block: B:73:0x018b  */
    /* JADX WARN: Code duplicated, block: B:76:0x019d  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a2  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft;
        int i5;
        int i6;
        int i7;
        int i8;
        int baseline;
        int i9;
        int i10;
        int i11;
        int measuredHeight;
        int i12;
        int paddingTop;
        int i13;
        int i14;
        int i15;
        int i16 = this.e;
        int i17 = 8;
        char c = 2;
        if (this.d == 1) {
            int paddingLeft2 = getPaddingLeft();
            int i18 = i3 - i;
            int paddingRight = i18 - getPaddingRight();
            int paddingRight2 = (i18 - paddingLeft2) - getPaddingRight();
            int childCount = getChildCount();
            int i19 = i16 & 112;
            int i20 = i16 & 8388615;
            if (i19 != 16) {
                paddingTop = i19 != 80 ? getPaddingTop() : ((getPaddingTop() + i4) - i2) - this.f;
            } else {
                paddingTop = getPaddingTop() + (((i4 - i2) - this.f) / 2);
            }
            int i21 = 0;
            while (i21 < childCount) {
                View childAt = getChildAt(i21);
                if (childAt != null && childAt.getVisibility() != i17) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                    int i22 = layoutParams.b;
                    if (i22 < 0) {
                        i22 = i20;
                    }
                    WeakHashMap weakHashMap = ng.a;
                    int absoluteGravity = Gravity.getAbsoluteGravity(i22, getLayoutDirection()) & 7;
                    if (absoluteGravity != 1) {
                        if (absoluteGravity != 5) {
                            i15 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + paddingLeft2;
                        } else {
                            i13 = paddingRight - measuredWidth;
                            i14 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                        }
                        if (h(i21)) {
                            paddingTop += this.m;
                        }
                        int i23 = paddingTop + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        childAt.layout(i15, i23, measuredWidth + i15, i23 + measuredHeight2);
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i23;
                    } else {
                        i13 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft2 + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                        i14 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                    }
                    i15 = i13 - i14;
                    if (h(i21)) {
                        paddingTop += this.m;
                    }
                    int i24 = paddingTop + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    childAt.layout(i15, i24, measuredWidth + i15, i24 + measuredHeight2);
                    paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i24;
                }
                i21++;
                c = c;
                i17 = 8;
            }
            return;
        }
        boolean zA = wg.a(this);
        int paddingTop2 = getPaddingTop();
        int i25 = i4 - i2;
        int paddingBottom = i25 - getPaddingBottom();
        int paddingBottom2 = (i25 - paddingTop2) - getPaddingBottom();
        int childCount2 = getChildCount();
        int i26 = 8388615 & i16;
        int i27 = i16 & 112;
        boolean z2 = this.a;
        int[] iArr = this.i;
        int[] iArr2 = this.j;
        WeakHashMap weakHashMap2 = ng.a;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i26, getLayoutDirection());
        if (absoluteGravity2 != 1) {
            paddingLeft = absoluteGravity2 != 5 ? getPaddingLeft() : ((getPaddingLeft() + i3) - i) - this.f;
        } else {
            paddingLeft = getPaddingLeft() + (((i3 - i) - this.f) / 2);
        }
        if (zA) {
            i6 = childCount2 - 1;
            i5 = -1;
        } else {
            i5 = 1;
            i6 = 0;
        }
        int i28 = 0;
        while (i28 < childCount2) {
            int i29 = (i5 * i28) + i6;
            View childAt2 = getChildAt(i29);
            if (childAt2 == null) {
                i7 = i27;
            } else {
                i7 = i27;
                if (childAt2.getVisibility() != 8) {
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight3 = childAt2.getMeasuredHeight();
                    LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                    int i30 = paddingLeft;
                    if (z2) {
                        i8 = i6;
                        baseline = ((ViewGroup.MarginLayoutParams) layoutParams2).height != -1 ? childAt2.getBaseline() : -1;
                        i9 = layoutParams2.b;
                        if (i9 < 0) {
                            i9 = i7;
                        }
                        i10 = i9 & 112;
                        if (i10 != 16) {
                            if (i10 != 48) {
                                i11 = ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + paddingTop2;
                                if (baseline != -1) {
                                    i11 = (iArr[1] - baseline) + i11;
                                }
                            } else if (i10 != 80) {
                                i11 = paddingTop2;
                            } else {
                                i11 = (paddingBottom - measuredHeight3) - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                                if (baseline != -1) {
                                    measuredHeight = iArr2[2] - (childAt2.getMeasuredHeight() - baseline);
                                }
                            }
                            if (h(i29)) {
                                i12 = i30 + this.l;
                            } else {
                                i12 = i30;
                            }
                            int i31 = i12 + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                            childAt2.layout(i31, i11, i31 + measuredWidth2, i11 + measuredHeight3);
                            paddingLeft = measuredWidth2 + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + i31;
                        } else {
                            i11 = ((paddingBottom2 - measuredHeight3) / 2) + paddingTop2 + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                            measuredHeight = ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        }
                        i11 -= measuredHeight;
                        if (h(i29)) {
                            i12 = i30 + this.l;
                        } else {
                            i12 = i30;
                        }
                        int i32 = i12 + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                        childAt2.layout(i32, i11, i32 + measuredWidth2, i11 + measuredHeight3);
                        paddingLeft = measuredWidth2 + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + i32;
                    } else {
                        i8 = i6;
                    }
                    i9 = layoutParams2.b;
                    if (i9 < 0) {
                        i9 = i7;
                    }
                    i10 = i9 & 112;
                    if (i10 != 16) {
                        if (i10 != 48) {
                            i11 = ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + paddingTop2;
                            if (baseline != -1) {
                                i11 = (iArr[1] - baseline) + i11;
                            }
                        } else if (i10 != 80) {
                            i11 = paddingTop2;
                        } else {
                            i11 = (paddingBottom - measuredHeight3) - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight = iArr2[2] - (childAt2.getMeasuredHeight() - baseline);
                            }
                        }
                        if (h(i29)) {
                            i12 = i30 + this.l;
                        } else {
                            i12 = i30;
                        }
                        int i33 = i12 + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                        childAt2.layout(i33, i11, i33 + measuredWidth2, i11 + measuredHeight3);
                        paddingLeft = measuredWidth2 + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + i33;
                    } else {
                        i11 = ((paddingBottom2 - measuredHeight3) / 2) + paddingTop2 + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                        measuredHeight = ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                    }
                    i11 -= measuredHeight;
                    if (h(i29)) {
                        i12 = i30 + this.l;
                    } else {
                        i12 = i30;
                    }
                    int i34 = i12 + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                    childAt2.layout(i34, i11, i34 + measuredWidth2, i11 + measuredHeight3);
                    paddingLeft = measuredWidth2 + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + i34;
                }
                i28++;
                i27 = i7;
                i6 = i8;
            }
            i8 = i6;
            i28++;
            i27 = i7;
            i6 = i8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:233:0x050b  */
    /* JADX WARN: Code duplicated, block: B:236:0x0520  */
    /* JADX WARN: Code duplicated, block: B:238:0x0529  */
    /* JADX WARN: Code duplicated, block: B:240:0x052d  */
    /* JADX WARN: Code duplicated, block: B:242:0x054e  */
    /* JADX WARN: Code duplicated, block: B:248:0x055e  */
    /* JADX WARN: Code duplicated, block: B:251:0x0565 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:253:0x0568  */
    /* JADX WARN: Code duplicated, block: B:255:0x056f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:257:0x0572  */
    /* JADX WARN: Code duplicated, block: B:373:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:66:0x014c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x014f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0155 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0158  */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int iMax;
        int i8;
        int baseline;
        int i9;
        int i10;
        int i11;
        int[] iArr;
        boolean z;
        boolean z2;
        int i12;
        LayoutParams layoutParams;
        int[] iArr2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z3;
        int i18;
        int measuredHeight;
        boolean z4;
        boolean z5;
        int iMax2;
        int baseline2;
        int i19;
        int iMax3;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        float f;
        boolean z6;
        int i25;
        int i26;
        boolean z7;
        int i27;
        int i28;
        View view;
        boolean z8;
        LinearLayoutCompat linearLayoutCompat = this;
        float f2 = linearLayoutCompat.g;
        int i29 = -2;
        boolean z9 = linearLayoutCompat.h;
        int iMax4 = 0;
        int i30 = 1073741824;
        int i31 = 8;
        int i32 = Integer.MIN_VALUE;
        if (linearLayoutCompat.d != 1) {
            float f3 = f2;
            linearLayoutCompat.f = 0;
            int childCount = linearLayoutCompat.getChildCount();
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            if (linearLayoutCompat.i == null || linearLayoutCompat.j == null) {
                linearLayoutCompat.i = new int[4];
                linearLayoutCompat.j = new int[4];
            }
            int[] iArr3 = linearLayoutCompat.i;
            int[] iArr4 = linearLayoutCompat.j;
            iArr3[3] = -1;
            iArr3[2] = -1;
            iArr3[1] = -1;
            iArr3[0] = -1;
            iArr4[3] = -1;
            iArr4[2] = -1;
            iArr4[1] = -1;
            iArr4[0] = -1;
            boolean z10 = linearLayoutCompat.a;
            boolean z11 = mode == 1073741824;
            float f4 = 0.0f;
            boolean z12 = true;
            int i33 = 0;
            int i34 = 0;
            int i35 = 0;
            int iMax5 = 0;
            int iMax6 = 0;
            int iCombineMeasuredStates = 0;
            boolean z13 = false;
            boolean z14 = false;
            while (true) {
                i3 = linearLayoutCompat.e;
                i4 = linearLayoutCompat.l;
                if (i33 >= childCount) {
                    break;
                }
                View childAt = linearLayoutCompat.getChildAt(i33);
                if (childAt == null) {
                    linearLayoutCompat.f = linearLayoutCompat.f;
                    i10 = i35;
                    iArr = iArr3;
                    iArr2 = iArr4;
                    z = z10;
                    z2 = z11;
                    i14 = i;
                } else {
                    int i36 = i34;
                    i10 = i35;
                    if (childAt.getVisibility() == 8) {
                        iArr = iArr3;
                        z = z10;
                        z2 = z11;
                        i34 = i36;
                        i14 = i;
                        iArr2 = iArr4;
                    } else {
                        if (linearLayoutCompat.h(i33)) {
                            linearLayoutCompat.f += i4;
                        }
                        LayoutParams layoutParams2 = (LayoutParams) childAt.getLayoutParams();
                        float f5 = layoutParams2.a;
                        f4 += f5;
                        if (mode == 1073741824 && ((ViewGroup.MarginLayoutParams) layoutParams2).width == 0 && f5 > 0.0f) {
                            int i37 = linearLayoutCompat.f;
                            int i38 = ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                            if (z11) {
                                linearLayoutCompat.f = i38 + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + i37;
                            } else {
                                linearLayoutCompat.f = Math.max(i37, i37 + i38 + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin);
                            }
                            if (z10) {
                                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                                childAt.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                                i14 = i;
                                childAt = childAt;
                                iArr = iArr3;
                                z = z10;
                                z2 = z11;
                                i12 = i36;
                                layoutParams = layoutParams2;
                                iArr2 = iArr4;
                                i13 = i10;
                                i15 = i3;
                                i16 = iMax5;
                            } else {
                                i14 = i;
                                childAt = childAt;
                                iArr = iArr3;
                                z = z10;
                                z2 = z11;
                                z13 = true;
                                i12 = i36;
                                i17 = 1073741824;
                                layoutParams = layoutParams2;
                                iArr2 = iArr4;
                                i13 = i10;
                                i15 = i3;
                                i16 = iMax5;
                            }
                            if (mode2 == i17 && ((ViewGroup.MarginLayoutParams) layoutParams).height == -1) {
                                z3 = true;
                                z14 = true;
                            } else {
                                z3 = false;
                            }
                            i18 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            measuredHeight = childAt.getMeasuredHeight() + i18;
                            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                            if (z) {
                                baseline2 = childAt.getBaseline();
                                z4 = z3;
                                if (baseline2 != -1) {
                                    i19 = layoutParams.b;
                                    if (i19 < 0) {
                                        i19 = i15;
                                    }
                                    int i39 = (((i19 & 112) >> 4) & (-2)) >> 1;
                                    iArr[i39] = Math.max(iArr[i39], baseline2);
                                    iArr2[i39] = Math.max(iArr2[i39], measuredHeight - baseline2);
                                }
                            } else {
                                z4 = z3;
                            }
                            int iMax7 = Math.max(i12, measuredHeight);
                            if (z12 || ((ViewGroup.MarginLayoutParams) layoutParams).height != -1) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            if (layoutParams.a > 0.0f) {
                                if (!z4) {
                                    i18 = measuredHeight;
                                }
                                iMax5 = Math.max(i16, i18);
                                iMax2 = i13;
                            } else {
                                if (!z4) {
                                    i18 = measuredHeight;
                                }
                                iMax2 = Math.max(i13, i18);
                                iMax5 = i16;
                            }
                            i10 = iMax2;
                            z12 = z5;
                            i34 = iMax7;
                        } else {
                            if (((ViewGroup.MarginLayoutParams) layoutParams2).width != 0 || f5 <= 0.0f) {
                                i11 = Integer.MIN_VALUE;
                            } else {
                                ((ViewGroup.MarginLayoutParams) layoutParams2).width = -2;
                                i11 = 0;
                            }
                            iArr = iArr3;
                            z = z10;
                            z2 = z11;
                            i12 = i36;
                            int i40 = i11;
                            layoutParams = layoutParams2;
                            iArr2 = iArr4;
                            i13 = i10;
                            i14 = i;
                            i15 = i3;
                            i16 = iMax5;
                            linearLayoutCompat.measureChildWithMargins(childAt, i14, f4 == 0.0f ? linearLayoutCompat.f : 0, i2, 0);
                            if (i40 != Integer.MIN_VALUE) {
                                ((ViewGroup.MarginLayoutParams) layoutParams).width = i40;
                            }
                            int measuredWidth = childAt.getMeasuredWidth();
                            int i41 = linearLayoutCompat.f;
                            int i42 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                            if (z2) {
                                linearLayoutCompat.f = i42 + measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i41;
                            } else {
                                linearLayoutCompat.f = Math.max(i41, i41 + measuredWidth + i42 + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
                            }
                            if (z9) {
                                iMax6 = Math.max(measuredWidth, iMax6);
                            }
                        }
                        i17 = 1073741824;
                        if (mode2 == i17) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        i18 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                        measuredHeight = childAt.getMeasuredHeight() + i18;
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                        if (z) {
                            baseline2 = childAt.getBaseline();
                            z4 = z3;
                            if (baseline2 != -1) {
                                i19 = layoutParams.b;
                                if (i19 < 0) {
                                    i19 = i15;
                                }
                                int i310 = (((i19 & 112) >> 4) & (-2)) >> 1;
                                iArr[i310] = Math.max(iArr[i310], baseline2);
                                iArr2[i310] = Math.max(iArr2[i310], measuredHeight - baseline2);
                            }
                        } else {
                            z4 = z3;
                        }
                        int iMax8 = Math.max(i12, measuredHeight);
                        if (z12) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        if (layoutParams.a > 0.0f) {
                            if (!z4) {
                                i18 = measuredHeight;
                            }
                            iMax5 = Math.max(i16, i18);
                            iMax2 = i13;
                        } else {
                            if (!z4) {
                                i18 = measuredHeight;
                            }
                            iMax2 = Math.max(i13, i18);
                            iMax5 = i16;
                        }
                        i10 = iMax2;
                        z12 = z5;
                        i34 = iMax8;
                    }
                }
                i33++;
                iArr4 = iArr2;
                i35 = i10;
                iArr3 = iArr;
                z10 = z;
                z11 = z2;
            }
            int i43 = i;
            int[] iArr5 = iArr3;
            int[] iArr6 = iArr4;
            boolean z15 = z10;
            boolean z16 = z11;
            int i44 = i34;
            int i45 = i35;
            int i46 = iMax5;
            if (linearLayoutCompat.f > 0 && linearLayoutCompat.h(childCount)) {
                linearLayoutCompat.f += i4;
            }
            int i47 = iArr5[1];
            int iMax9 = (i47 == -1 && iArr5[0] == -1 && iArr5[2] == -1 && iArr5[3] == -1) ? i44 : Math.max(i44, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[2]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i47, iArr5[2]))));
            if (z9 && (mode == Integer.MIN_VALUE || mode == 0)) {
                linearLayoutCompat.f = 0;
                for (int i48 = 0; i48 < childCount; i48++) {
                    View childAt2 = linearLayoutCompat.getChildAt(i48);
                    if (childAt2 == null) {
                        linearLayoutCompat.f = linearLayoutCompat.f;
                    } else if (childAt2.getVisibility() != 8) {
                        LayoutParams layoutParams3 = (LayoutParams) childAt2.getLayoutParams();
                        int i49 = linearLayoutCompat.f;
                        if (z16) {
                            linearLayoutCompat.f = ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin + iMax6 + ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin + i49;
                        } else {
                            linearLayoutCompat.f = Math.max(i49, i49 + iMax6 + ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin);
                        }
                    }
                }
            }
            int paddingRight = linearLayoutCompat.getPaddingRight() + linearLayoutCompat.getPaddingLeft() + linearLayoutCompat.f;
            linearLayoutCompat.f = paddingRight;
            int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, linearLayoutCompat.getSuggestedMinimumWidth()), i43, 0);
            int i50 = (iResolveSizeAndState & 16777215) - linearLayoutCompat.f;
            if (z13 || (i50 != 0 && f4 > 0.0f)) {
                if (f3 <= 0.0f) {
                    f3 = f4;
                }
                iArr5[3] = -1;
                iArr5[2] = -1;
                iArr5[1] = -1;
                iArr5[0] = -1;
                iArr6[3] = -1;
                iArr6[2] = -1;
                iArr6[1] = -1;
                iArr6[0] = -1;
                linearLayoutCompat.f = 0;
                iMax9 = -1;
                int i51 = 0;
                while (i51 < childCount) {
                    View childAt3 = linearLayoutCompat.getChildAt(i51);
                    if (childAt3 == null || childAt3.getVisibility() == 8) {
                        iResolveSizeAndState = iResolveSizeAndState;
                    } else {
                        LayoutParams layoutParams4 = (LayoutParams) childAt3.getLayoutParams();
                        float f6 = layoutParams4.a;
                        if (f6 > 0.0f) {
                            int i52 = (int) ((i50 * f6) / f3);
                            f3 -= f6;
                            i50 -= i52;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, linearLayoutCompat.getPaddingBottom() + linearLayoutCompat.getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin, ((ViewGroup.MarginLayoutParams) layoutParams4).height);
                            if (((ViewGroup.MarginLayoutParams) layoutParams4).width == 0) {
                                i9 = 1073741824;
                                if (mode == 1073741824) {
                                    if (i52 <= 0) {
                                        i52 = 0;
                                    }
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(i52, 1073741824), childMeasureSpec);
                                }
                                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt3.getMeasuredState() & (-16777216));
                            } else {
                                i9 = 1073741824;
                            }
                            int measuredWidth2 = childAt3.getMeasuredWidth() + i52;
                            if (measuredWidth2 < 0) {
                                measuredWidth2 = 0;
                            }
                            childAt3.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, i9), childMeasureSpec);
                            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt3.getMeasuredState() & (-16777216));
                        }
                        int i53 = linearLayoutCompat.f;
                        if (z16) {
                            linearLayoutCompat.f = childAt3.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin + i53;
                        } else {
                            linearLayoutCompat.f = Math.max(i53, childAt3.getMeasuredWidth() + i53 + ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin);
                        }
                        boolean z17 = mode2 != 1073741824 && ((ViewGroup.MarginLayoutParams) layoutParams4).height == -1;
                        int i54 = ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin;
                        int measuredHeight2 = childAt3.getMeasuredHeight() + i54;
                        iMax9 = Math.max(iMax9, measuredHeight2);
                        if (!z17) {
                            i54 = measuredHeight2;
                        }
                        int iMax10 = Math.max(i45, i54);
                        if (z12) {
                            i8 = -1;
                            boolean z18 = ((ViewGroup.MarginLayoutParams) layoutParams4).height == -1;
                            if (!z15 && (baseline = childAt3.getBaseline()) != i8) {
                                int i55 = layoutParams4.b;
                                if (i55 < 0) {
                                    i55 = i3;
                                }
                                int i56 = (((i55 & 112) >> 4) & (-2)) >> 1;
                                iArr5[i56] = Math.max(iArr5[i56], baseline);
                                iArr6[i56] = Math.max(iArr6[i56], measuredHeight2 - baseline);
                            }
                            i45 = iMax10;
                            z12 = z18;
                        } else {
                            i8 = -1;
                        }
                        if (!z15) {
                        }
                        i45 = iMax10;
                        z12 = z18;
                    }
                    i51++;
                    iResolveSizeAndState = iResolveSizeAndState;
                }
                i5 = iResolveSizeAndState;
                i6 = -16777216;
                linearLayoutCompat.f = linearLayoutCompat.getPaddingRight() + linearLayoutCompat.getPaddingLeft() + linearLayoutCompat.f;
                int i57 = iArr5[1];
                if (i57 == -1 && iArr5[0] == -1 && iArr5[2] == -1 && iArr5[3] == -1) {
                    i7 = 0;
                } else {
                    i7 = 0;
                    iMax9 = Math.max(iMax9, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[2]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i57, iArr5[2]))));
                }
                iMax = i45;
            } else {
                iMax = Math.max(i45, i46);
                if (z9 && mode != 1073741824) {
                    for (int i58 = 0; i58 < childCount; i58++) {
                        View childAt4 = linearLayoutCompat.getChildAt(i58);
                        if (childAt4 != null && childAt4.getVisibility() != 8 && ((LayoutParams) childAt4.getLayoutParams()).a > 0.0f) {
                            childAt4.measure(View.MeasureSpec.makeMeasureSpec(iMax6, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt4.getMeasuredHeight(), 1073741824));
                        }
                    }
                }
                i5 = iResolveSizeAndState;
                i6 = -16777216;
                i7 = 0;
            }
            if (!z12 && mode2 != 1073741824) {
                iMax9 = iMax;
            }
            linearLayoutCompat.setMeasuredDimension(i5 | (iCombineMeasuredStates & i6), View.resolveSizeAndState(Math.max(linearLayoutCompat.getPaddingBottom() + linearLayoutCompat.getPaddingTop() + iMax9, linearLayoutCompat.getSuggestedMinimumHeight()), i2, iCombineMeasuredStates << 16));
            if (z14) {
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(linearLayoutCompat.getMeasuredHeight(), 1073741824);
                int i59 = i7;
                while (i59 < childCount) {
                    View childAt5 = linearLayoutCompat.getChildAt(i59);
                    if (childAt5.getVisibility() != 8) {
                        LayoutParams layoutParams5 = (LayoutParams) childAt5.getLayoutParams();
                        if (((ViewGroup.MarginLayoutParams) layoutParams5).height == -1) {
                            int i60 = ((ViewGroup.MarginLayoutParams) layoutParams5).width;
                            ((ViewGroup.MarginLayoutParams) layoutParams5).width = childAt5.getMeasuredWidth();
                            linearLayoutCompat.measureChildWithMargins(childAt5, i43, 0, iMakeMeasureSpec2, 0);
                            ((ViewGroup.MarginLayoutParams) layoutParams5).width = i60;
                        }
                    }
                    i59++;
                    linearLayoutCompat = this;
                    i43 = i;
                }
                return;
            }
            return;
        }
        linearLayoutCompat.f = 0;
        int childCount2 = linearLayoutCompat.getChildCount();
        int mode3 = View.MeasureSpec.getMode(i);
        int mode4 = View.MeasureSpec.getMode(i2);
        boolean z19 = true;
        int i61 = 0;
        int iMax11 = 0;
        int iMax12 = 0;
        boolean z20 = false;
        int i62 = 0;
        int i63 = 0;
        boolean z21 = false;
        float f7 = 0.0f;
        while (true) {
            int i64 = linearLayoutCompat.m;
            if (i61 >= childCount2) {
                int i65 = childCount2;
                int i66 = mode3;
                float f8 = f2;
                boolean z22 = z9;
                int i67 = i62;
                int i68 = i63;
                int i69 = mode4;
                int i70 = i2;
                if (linearLayoutCompat.f > 0 && linearLayoutCompat.h(i65)) {
                    linearLayoutCompat.f += i64;
                }
                if (z22 && (i69 == Integer.MIN_VALUE || i69 == 0)) {
                    linearLayoutCompat.f = 0;
                    for (int i71 = 0; i71 < i65; i71++) {
                        View childAt6 = linearLayoutCompat.getChildAt(i71);
                        if (childAt6 == null) {
                            linearLayoutCompat.f = linearLayoutCompat.f;
                        } else if (childAt6.getVisibility() != 8) {
                            LayoutParams layoutParams6 = (LayoutParams) childAt6.getLayoutParams();
                            int i72 = linearLayoutCompat.f;
                            linearLayoutCompat.f = Math.max(i72, i72 + iMax4 + ((ViewGroup.MarginLayoutParams) layoutParams6).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams6).bottomMargin);
                        }
                    }
                }
                int paddingBottom = linearLayoutCompat.getPaddingBottom() + linearLayoutCompat.getPaddingTop() + linearLayoutCompat.f;
                linearLayoutCompat.f = paddingBottom;
                int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, linearLayoutCompat.getSuggestedMinimumHeight()), i70, 0);
                int i73 = (iResolveSizeAndState2 & 16777215) - linearLayoutCompat.f;
                if (z20 || (i73 != 0 && f7 > 0.0f)) {
                    if (f8 <= 0.0f) {
                        f8 = f7;
                    }
                    linearLayoutCompat.f = 0;
                    int iCombineMeasuredStates2 = i68;
                    int i74 = 0;
                    while (i74 < i65) {
                        View childAt7 = linearLayoutCompat.getChildAt(i74);
                        if (childAt7.getVisibility() == 8) {
                            i74 = i74;
                        } else {
                            LayoutParams layoutParams7 = (LayoutParams) childAt7.getLayoutParams();
                            float f9 = layoutParams7.a;
                            if (f9 > 0.0f) {
                                int i75 = (int) ((i73 * f9) / f8);
                                f8 -= f9;
                                i73 -= i75;
                                int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i, linearLayoutCompat.getPaddingRight() + linearLayoutCompat.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams7).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams7).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams7).width);
                                if (((ViewGroup.MarginLayoutParams) layoutParams7).height == 0) {
                                    i21 = 1073741824;
                                    if (i69 == 1073741824) {
                                        if (i75 <= 0) {
                                            i75 = 0;
                                        }
                                        childAt7.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(i75, 1073741824));
                                    }
                                    iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, childAt7.getMeasuredState() & (-256));
                                } else {
                                    i21 = 1073741824;
                                }
                                int measuredHeight3 = childAt7.getMeasuredHeight() + i75;
                                if (measuredHeight3 < 0) {
                                    measuredHeight3 = 0;
                                }
                                childAt7.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(measuredHeight3, i21));
                                iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, childAt7.getMeasuredState() & (-256));
                            }
                            int i76 = ((ViewGroup.MarginLayoutParams) layoutParams7).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams7).rightMargin;
                            int measuredWidth3 = childAt7.getMeasuredWidth() + i76;
                            int iMax13 = Math.max(i67, measuredWidth3);
                            if (i66 != 1073741824) {
                                i20 = -1;
                                if (((ViewGroup.MarginLayoutParams) layoutParams7).width == -1) {
                                    measuredWidth3 = i76;
                                }
                            } else {
                                i20 = -1;
                            }
                            iMax11 = Math.max(iMax11, measuredWidth3);
                            boolean z23 = z19 && ((ViewGroup.MarginLayoutParams) layoutParams7).width == i20;
                            int i77 = linearLayoutCompat.f;
                            linearLayoutCompat.f = Math.max(i77, childAt7.getMeasuredHeight() + i77 + ((ViewGroup.MarginLayoutParams) layoutParams7).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams7).bottomMargin);
                            z19 = z23;
                            i67 = iMax13;
                        }
                        i74++;
                    }
                    linearLayoutCompat.f = linearLayoutCompat.getPaddingBottom() + linearLayoutCompat.getPaddingTop() + linearLayoutCompat.f;
                    iMax3 = iMax11;
                    i68 = iCombineMeasuredStates2;
                } else {
                    iMax3 = Math.max(iMax11, iMax12);
                    if (z22 && i69 != 1073741824) {
                        for (int i78 = 0; i78 < i65; i78++) {
                            View childAt8 = linearLayoutCompat.getChildAt(i78);
                            if (childAt8 != null && childAt8.getVisibility() != 8 && ((LayoutParams) childAt8.getLayoutParams()).a > 0.0f) {
                                childAt8.measure(View.MeasureSpec.makeMeasureSpec(childAt8.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(iMax4, 1073741824));
                            }
                        }
                    }
                }
                int i79 = i67;
                if (z19 || i66 == 1073741824) {
                    iMax3 = i79;
                }
                linearLayoutCompat.setMeasuredDimension(View.resolveSizeAndState(Math.max(linearLayoutCompat.getPaddingRight() + linearLayoutCompat.getPaddingLeft() + iMax3, linearLayoutCompat.getSuggestedMinimumWidth()), i, i68), iResolveSizeAndState2);
                if (z21) {
                    int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(linearLayoutCompat.getMeasuredWidth(), 1073741824);
                    int i80 = 0;
                    while (i80 < i65) {
                        View childAt9 = linearLayoutCompat.getChildAt(i80);
                        if (childAt9.getVisibility() != 8) {
                            LayoutParams layoutParams8 = (LayoutParams) childAt9.getLayoutParams();
                            if (((ViewGroup.MarginLayoutParams) layoutParams8).width == -1) {
                                int i81 = ((ViewGroup.MarginLayoutParams) layoutParams8).height;
                                ((ViewGroup.MarginLayoutParams) layoutParams8).height = childAt9.getMeasuredHeight();
                                linearLayoutCompat.measureChildWithMargins(childAt9, iMakeMeasureSpec3, 0, i70, 0);
                                ((ViewGroup.MarginLayoutParams) layoutParams8).height = i81;
                            }
                        }
                        i80++;
                        i70 = i2;
                    }
                    return;
                }
                return;
            }
            int i82 = childCount2;
            View childAt10 = linearLayoutCompat.getChildAt(i61);
            if (childAt10 == null) {
                linearLayoutCompat.f = linearLayoutCompat.f;
            } else {
                if (childAt10.getVisibility() != i31) {
                    if (linearLayoutCompat.h(i61)) {
                        linearLayoutCompat.f += i64;
                    }
                    LayoutParams layoutParams9 = (LayoutParams) childAt10.getLayoutParams();
                    float f10 = layoutParams9.a;
                    f7 += f10;
                    if (mode4 == i30 && ((ViewGroup.MarginLayoutParams) layoutParams9).height == 0 && f10 > 0.0f) {
                        int i83 = linearLayoutCompat.f;
                        linearLayoutCompat.f = Math.max(i83, ((ViewGroup.MarginLayoutParams) layoutParams9).topMargin + i83 + ((ViewGroup.MarginLayoutParams) layoutParams9).bottomMargin);
                        view = childAt10;
                        i25 = mode3;
                        f = f2;
                        z6 = z9;
                        i26 = i82;
                        z20 = true;
                        z7 = true;
                        i28 = mode4;
                        i27 = i61;
                    } else {
                        if (((ViewGroup.MarginLayoutParams) layoutParams9).height != 0 || f10 <= 0.0f) {
                            i22 = i32;
                        } else {
                            ((ViewGroup.MarginLayoutParams) layoutParams9).height = i29;
                            i22 = 0;
                        }
                        if (f7 == 0.0f) {
                            int i84 = i61;
                            i24 = linearLayoutCompat.f;
                            i23 = i84;
                        } else {
                            i23 = i61;
                            i24 = 0;
                        }
                        f = f2;
                        z6 = z9;
                        i25 = mode3;
                        i26 = i82;
                        z7 = true;
                        i27 = i23;
                        i28 = mode4;
                        linearLayoutCompat.measureChildWithMargins(childAt10, i, 0, i2, i24);
                        view = childAt10;
                        if (i22 != i32) {
                            ((ViewGroup.MarginLayoutParams) layoutParams9).height = i22;
                        }
                        int measuredHeight4 = view.getMeasuredHeight();
                        int i85 = linearLayoutCompat.f;
                        linearLayoutCompat.f = Math.max(i85, i85 + measuredHeight4 + ((ViewGroup.MarginLayoutParams) layoutParams9).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams9).bottomMargin);
                        if (z6) {
                            iMax4 = Math.max(measuredHeight4, iMax4);
                        }
                    }
                    int i86 = linearLayoutCompat.b;
                    if (i86 >= 0 && i86 == i27 + 1) {
                        linearLayoutCompat.c = linearLayoutCompat.f;
                    }
                    if (i27 < i86 && layoutParams9.a > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    if (i25 == 1073741824 || ((ViewGroup.MarginLayoutParams) layoutParams9).width != -1) {
                        z8 = false;
                    } else {
                        z8 = z7;
                        z21 = z8;
                    }
                    int i87 = ((ViewGroup.MarginLayoutParams) layoutParams9).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams9).rightMargin;
                    int measuredWidth4 = view.getMeasuredWidth() + i87;
                    int iMax14 = Math.max(i62, measuredWidth4);
                    boolean z24 = z8;
                    int iCombineMeasuredStates3 = View.combineMeasuredStates(i63, view.getMeasuredState());
                    if (z19) {
                        i63 = iCombineMeasuredStates3;
                        boolean z25 = ((ViewGroup.MarginLayoutParams) layoutParams9).width == -1 ? z7 : false;
                        if (layoutParams9.a > 0.0f) {
                            if (!z24) {
                                i87 = measuredWidth4;
                            }
                            iMax12 = Math.max(iMax12, i87);
                        } else {
                            if (!z24) {
                                i87 = measuredWidth4;
                            }
                            iMax11 = Math.max(iMax11, i87);
                        }
                        z19 = z25;
                        i62 = iMax14;
                    } else {
                        i63 = iCombineMeasuredStates3;
                    }
                    if (layoutParams9.a > 0.0f) {
                        if (!z24) {
                            i87 = measuredWidth4;
                        }
                        iMax12 = Math.max(iMax12, i87);
                    } else {
                        if (!z24) {
                            i87 = measuredWidth4;
                        }
                        iMax11 = Math.max(iMax11, i87);
                    }
                    z19 = z25;
                    i62 = iMax14;
                }
                i61 = i27 + 1;
                mode4 = i28;
                mode3 = i25;
                childCount2 = i26;
                f2 = f;
                z9 = z6;
                i29 = -2;
                i30 = 1073741824;
                i31 = 8;
                i32 = Integer.MIN_VALUE;
            }
            i25 = mode3;
            f = f2;
            z6 = z9;
            i26 = i82;
            i28 = mode4;
            i27 = i61;
            i61 = i27 + 1;
            mode4 = i28;
            mode3 = i25;
            childCount2 = i26;
            f2 = f;
            z9 = z6;
            i29 = -2;
            i30 = 1073741824;
            i31 = 8;
            i32 = Integer.MIN_VALUE;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public final float a;
        public int b;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.b = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ac.o);
            this.a = typedArrayObtainStyledAttributes.getFloat(3, 0.0f);
            this.b = typedArrayObtainStyledAttributes.getInt(0, -1);
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i) {
            super(i, -2);
            this.b = -1;
            this.a = 0.0f;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.b = -1;
        }
    }

    public LinearLayoutCompat(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
