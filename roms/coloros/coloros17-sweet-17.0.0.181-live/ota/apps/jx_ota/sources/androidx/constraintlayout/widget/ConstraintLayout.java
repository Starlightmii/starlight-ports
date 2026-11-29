package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import com.allawn.cryptography.util.cbor.CborTagType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    private static final boolean DEBUG = false;
    private static final boolean DEBUG_DRAW_CONSTRAINTS = false;
    public static final int DESIGN_INFO_ID = 0;
    private static final boolean MEASURE = false;
    private static final String TAG = "ConstraintLayout";
    private static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final String VERSION = "ConstraintLayout-2.0.1";
    SparseArray<View> mChildrenByIds;
    private ArrayList<ConstraintHelper> mConstraintHelpers;
    protected i mConstraintLayoutSpec;
    private o mConstraintSet;
    private int mConstraintSetId;
    private q mConstraintsChangedListener;
    private HashMap<String, Integer> mDesignIds;
    protected boolean mDirtyHierarchy;
    private int mLastMeasureHeight;
    int mLastMeasureHeightMode;
    int mLastMeasureHeightSize;
    private int mLastMeasureWidth;
    int mLastMeasureWidthMode;
    int mLastMeasureWidthSize;
    protected n.g mLayoutWidget;
    private int mMaxHeight;
    private int mMaxWidth;
    f mMeasurer;
    private m.f mMetrics;
    private int mMinHeight;
    private int mMinWidth;
    private int mOnMeasureHeightMeasureSpec;
    private int mOnMeasureWidthMeasureSpec;
    private int mOptimizationLevel;
    private SparseArray<n.f> mTempMapIdToWidget;

    public ConstraintLayout(Context context) {
        super(context);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new n.g();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = CborTagType.MAX_VALUE;
        this.mMaxHeight = CborTagType.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 263;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new f(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        d(null, 0);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i9, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i9, layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:148:0x02ed  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:148:0x02ed -> B:149:0x02ee). Please report as a decompilation issue!!! */
    public void applyConstraintsFromLayoutParams(boolean z10, View view, n.f fVar, e eVar, SparseArray<n.f> sparseArray) {
        float f3;
        n.f fVar2;
        n.f fVar3;
        n.f fVar4;
        n.f fVar5;
        float f10;
        int i9;
        float fAbs;
        int i10;
        eVar.validate();
        eVar.helped = false;
        fVar.X = view.getVisibility();
        if (eVar.isInPlaceholder) {
            fVar.x = true;
            fVar.X = 8;
        }
        fVar.W = view;
        if (view instanceof ConstraintHelper) {
            ((ConstraintHelper) view).i(fVar, this.mLayoutWidget.f11724k0);
        }
        int i11 = -1;
        if (eVar.isGuideline) {
            n.k kVar = (n.k) fVar;
            int i12 = eVar.resolvedGuideBegin;
            int i13 = eVar.resolvedGuideEnd;
            float f11 = eVar.resolvedGuidePercent;
            if (f11 != -1.0f) {
                if (f11 > -1.0f) {
                    kVar.f11759g0 = f11;
                    kVar.f11760h0 = -1;
                    kVar.f11761i0 = -1;
                    return;
                }
                return;
            }
            if (i12 != -1) {
                if (i12 > -1) {
                    kVar.f11759g0 = -1.0f;
                    kVar.f11760h0 = i12;
                    kVar.f11761i0 = -1;
                    return;
                }
                return;
            }
            if (i13 == -1 || i13 <= -1) {
                return;
            }
            kVar.f11759g0 = -1.0f;
            kVar.f11760h0 = -1;
            kVar.f11761i0 = i13;
            return;
        }
        int i14 = eVar.resolvedLeftToLeft;
        int i15 = eVar.resolvedLeftToRight;
        int i16 = eVar.resolvedRightToLeft;
        int i17 = eVar.resolvedRightToRight;
        int i18 = eVar.resolveGoneLeftMargin;
        int i19 = eVar.resolveGoneRightMargin;
        float f12 = eVar.resolvedHorizontalBias;
        int i20 = eVar.circleConstraint;
        if (i20 != -1) {
            n.f fVar6 = sparseArray.get(i20);
            if (fVar6 != null) {
                float f13 = eVar.circleAngle;
                int i21 = eVar.circleRadius;
                ConstraintAnchor$Type constraintAnchor$Type = ConstraintAnchor$Type.CENTER;
                fVar.p(constraintAnchor$Type, fVar6, constraintAnchor$Type, i21, 0);
                fVar.f11716v = f13;
            }
            f10 = 0.0f;
        } else {
            if (i14 != -1) {
                n.f fVar7 = sparseArray.get(i14);
                if (fVar7 != null) {
                    ConstraintAnchor$Type constraintAnchor$Type2 = ConstraintAnchor$Type.LEFT;
                    f3 = f12;
                    fVar.p(constraintAnchor$Type2, fVar7, constraintAnchor$Type2, ((ViewGroup.MarginLayoutParams) eVar).leftMargin, i18);
                } else {
                    f3 = f12;
                }
            } else {
                f3 = f12;
                if (i15 != -1 && (fVar2 = sparseArray.get(i15)) != null) {
                    fVar.p(ConstraintAnchor$Type.LEFT, fVar2, ConstraintAnchor$Type.RIGHT, ((ViewGroup.MarginLayoutParams) eVar).leftMargin, i18);
                }
            }
            if (i16 != -1) {
                n.f fVar8 = sparseArray.get(i16);
                if (fVar8 != null) {
                    fVar.p(ConstraintAnchor$Type.RIGHT, fVar8, ConstraintAnchor$Type.LEFT, ((ViewGroup.MarginLayoutParams) eVar).rightMargin, i19);
                }
            } else if (i17 != -1 && (fVar3 = sparseArray.get(i17)) != null) {
                ConstraintAnchor$Type constraintAnchor$Type3 = ConstraintAnchor$Type.RIGHT;
                fVar.p(constraintAnchor$Type3, fVar3, constraintAnchor$Type3, ((ViewGroup.MarginLayoutParams) eVar).rightMargin, i19);
            }
            int i22 = eVar.topToTop;
            if (i22 != -1) {
                n.f fVar9 = sparseArray.get(i22);
                if (fVar9 != null) {
                    ConstraintAnchor$Type constraintAnchor$Type4 = ConstraintAnchor$Type.TOP;
                    fVar.p(constraintAnchor$Type4, fVar9, constraintAnchor$Type4, ((ViewGroup.MarginLayoutParams) eVar).topMargin, eVar.goneTopMargin);
                }
            } else {
                int i23 = eVar.topToBottom;
                if (i23 != -1 && (fVar4 = sparseArray.get(i23)) != null) {
                    fVar.p(ConstraintAnchor$Type.TOP, fVar4, ConstraintAnchor$Type.BOTTOM, ((ViewGroup.MarginLayoutParams) eVar).topMargin, eVar.goneTopMargin);
                }
            }
            int i24 = eVar.bottomToTop;
            if (i24 != -1) {
                n.f fVar10 = sparseArray.get(i24);
                if (fVar10 != null) {
                    fVar.p(ConstraintAnchor$Type.BOTTOM, fVar10, ConstraintAnchor$Type.TOP, ((ViewGroup.MarginLayoutParams) eVar).bottomMargin, eVar.goneBottomMargin);
                }
            } else {
                int i25 = eVar.bottomToBottom;
                if (i25 != -1 && (fVar5 = sparseArray.get(i25)) != null) {
                    ConstraintAnchor$Type constraintAnchor$Type5 = ConstraintAnchor$Type.BOTTOM;
                    fVar.p(constraintAnchor$Type5, fVar5, constraintAnchor$Type5, ((ViewGroup.MarginLayoutParams) eVar).bottomMargin, eVar.goneBottomMargin);
                }
            }
            int i26 = eVar.baselineToBaseline;
            if (i26 != -1) {
                View view2 = this.mChildrenByIds.get(i26);
                n.f fVar11 = sparseArray.get(eVar.baselineToBaseline);
                if (fVar11 != null && view2 != null && (view2.getLayoutParams() instanceof e)) {
                    e eVar2 = (e) view2.getLayoutParams();
                    eVar.needsBaseline = true;
                    eVar2.needsBaseline = true;
                    ConstraintAnchor$Type constraintAnchor$Type6 = ConstraintAnchor$Type.BASELINE;
                    fVar.h(constraintAnchor$Type6).b(fVar11.h(constraintAnchor$Type6), 0, -1, true);
                    fVar.f11717w = true;
                    eVar2.widget.f11717w = true;
                    fVar.h(ConstraintAnchor$Type.TOP).h();
                    fVar.h(ConstraintAnchor$Type.BOTTOM).h();
                }
            }
            float f14 = f3;
            f10 = 0.0f;
            if (f14 >= 0.0f) {
                fVar.U = f14;
            }
            float f15 = eVar.verticalBias;
            if (f15 >= 0.0f) {
                fVar.V = f15;
            }
        }
        if (z10 && ((i10 = eVar.editorAbsoluteX) != -1 || eVar.editorAbsoluteY != -1)) {
            int i27 = eVar.editorAbsoluteY;
            fVar.P = i10;
            fVar.Q = i27;
        }
        if (eVar.horizontalDimensionFixed) {
            fVar.x(ConstraintWidget$DimensionBehaviour.FIXED);
            fVar.z(((ViewGroup.MarginLayoutParams) eVar).width);
            if (((ViewGroup.MarginLayoutParams) eVar).width == -2) {
                fVar.x(ConstraintWidget$DimensionBehaviour.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) eVar).width == -1) {
            if (eVar.constrainedWidth) {
                fVar.x(ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT);
            } else {
                fVar.x(ConstraintWidget$DimensionBehaviour.MATCH_PARENT);
            }
            fVar.h(ConstraintAnchor$Type.LEFT).f11687e = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
            fVar.h(ConstraintAnchor$Type.RIGHT).f11687e = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
        } else {
            fVar.x(ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT);
            fVar.z(0);
        }
        if (eVar.verticalDimensionFixed) {
            fVar.y(ConstraintWidget$DimensionBehaviour.FIXED);
            fVar.w(((ViewGroup.MarginLayoutParams) eVar).height);
            if (((ViewGroup.MarginLayoutParams) eVar).height == -2) {
                fVar.y(ConstraintWidget$DimensionBehaviour.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) eVar).height == -1) {
            if (eVar.constrainedHeight) {
                fVar.y(ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT);
            } else {
                fVar.y(ConstraintWidget$DimensionBehaviour.MATCH_PARENT);
            }
            fVar.h(ConstraintAnchor$Type.TOP).f11687e = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
            fVar.h(ConstraintAnchor$Type.BOTTOM).f11687e = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
        } else {
            fVar.y(ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT);
            fVar.w(0);
        }
        String str = eVar.dimensionRatio;
        if (str == null || str.length() == 0) {
            fVar.N = f10;
        } else {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                i9 = 0;
            } else {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    i11 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i11 = 1;
                }
                i9 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i9);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    } else {
                        fAbs = f10;
                    }
                } else {
                    String strSubstring3 = str.substring(i9, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                        fAbs = f10;
                    } else {
                        float f16 = Float.parseFloat(strSubstring3);
                        float f17 = Float.parseFloat(strSubstring4);
                        if (f16 <= f10 || f17 <= f10) {
                            fAbs = f10;
                        } else {
                            fAbs = i11 == 1 ? Math.abs(f17 / f16) : Math.abs(f16 / f17);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
            if (fAbs > f10) {
                fVar.N = fAbs;
                fVar.O = i11;
            }
        }
        float f18 = eVar.horizontalWeight;
        float[] fArr = fVar.f11695b0;
        fArr[0] = f18;
        fArr[1] = eVar.verticalWeight;
        fVar.Z = eVar.horizontalChainStyle;
        fVar.f11693a0 = eVar.verticalChainStyle;
        int i28 = eVar.matchConstraintDefaultWidth;
        int i29 = eVar.matchConstraintMinWidth;
        int i30 = eVar.matchConstraintMaxWidth;
        float f19 = eVar.matchConstraintPercentWidth;
        fVar.f11704j = i28;
        fVar.f11707m = i29;
        if (i30 == Integer.MAX_VALUE) {
            i30 = 0;
        }
        fVar.f11708n = i30;
        fVar.f11709o = f19;
        if (f19 > f10 && f19 < 1.0f && i28 == 0) {
            fVar.f11704j = 2;
        }
        int i31 = eVar.matchConstraintDefaultHeight;
        int i32 = eVar.matchConstraintMinHeight;
        int i33 = eVar.matchConstraintMaxHeight;
        float f20 = eVar.matchConstraintPercentHeight;
        fVar.f11705k = i31;
        fVar.f11710p = i32;
        fVar.f11711q = i33 != Integer.MAX_VALUE ? i33 : 0;
        fVar.f11712r = f20;
        if (f20 <= f10 || f20 >= 1.0f || i31 != 0) {
            return;
        }
        fVar.f11705k = 2;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    public final void d(AttributeSet attributeSet, int i9) {
        n.g gVar = this.mLayoutWidget;
        gVar.W = this;
        f fVar = this.mMeasurer;
        gVar.f11723j0 = fVar;
        gVar.f11722i0.f1153f = fVar;
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout, i9, 0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.ConstraintLayout_Layout_android_minWidth) {
                    this.mMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinWidth);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_minHeight) {
                    this.mMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinHeight);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_maxWidth) {
                    this.mMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxWidth);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_maxHeight) {
                    this.mMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxHeight);
                } else if (index == R$styleable.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.mOptimizationLevel = typedArrayObtainStyledAttributes.getInt(index, this.mOptimizationLevel);
                } else if (index == R$styleable.ConstraintLayout_Layout_layoutDescription) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            parseLayoutDescription(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.mConstraintLayoutSpec = null;
                        }
                    }
                } else if (index == R$styleable.ConstraintLayout_Layout_constraintSet) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        o oVar = new o();
                        this.mConstraintSet = oVar;
                        oVar.i(resourceId2, getContext());
                    } catch (Resources.NotFoundException unused2) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        n.g gVar2 = this.mLayoutWidget;
        int i11 = this.mOptimizationLevel;
        gVar2.s0 = i11;
        m.e.f11480p = (i11 & 256) == 256;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<ConstraintHelper> arrayList = this.mConstraintHelpers;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i9 = 0; i9 < size; i9++) {
                this.mConstraintHelpers.get(i9).k(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i11 = Integer.parseInt(strArrSplit[0]);
                        int i12 = Integer.parseInt(strArrSplit[1]);
                        int i13 = Integer.parseInt(strArrSplit[2]);
                        int i14 = (int) ((i11 / 1080.0f) * width);
                        int i15 = (int) ((i12 / 1920.0f) * height);
                        int i16 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f3 = i14;
                        float f10 = i15;
                        float f11 = i14 + ((int) ((i13 / 1080.0f) * width));
                        canvas.drawLine(f3, f10, f11, f10, paint);
                        float f12 = i15 + i16;
                        canvas.drawLine(f11, f10, f11, f12, paint);
                        canvas.drawLine(f11, f12, f3, f12, paint);
                        canvas.drawLine(f3, f12, f3, f10, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f3, f10, f11, f12, paint);
                        canvas.drawLine(f3, f12, f11, f10, paint);
                    }
                }
            }
        }
    }

    public void fillMetrics(m.f fVar) {
        this.mLayoutWidget.f11725l0.getClass();
    }

    @Override // android.view.View
    public void forceLayout() {
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        super.forceLayout();
    }

    public Object getDesignInformation(int i9, Object obj) {
        if (i9 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.mDesignIds;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.mDesignIds.get(str);
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getOptimizationLevel() {
        return this.mLayoutWidget.s0;
    }

    public View getViewById(int i9) {
        return this.mChildrenByIds.get(i9);
    }

    public final n.f getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            return null;
        }
        return ((e) view.getLayoutParams()).widget;
    }

    public boolean isRtl() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    public void loadLayoutDescription(int i9) {
        if (i9 == 0) {
            this.mConstraintLayoutSpec = null;
            return;
        }
        try {
            this.mConstraintLayoutSpec = new i(getContext(), this, i9);
        } catch (Resources.NotFoundException unused) {
            this.mConstraintLayoutSpec = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            e eVar = (e) childAt.getLayoutParams();
            n.f fVar = eVar.widget;
            if ((childAt.getVisibility() != 8 || eVar.isGuideline || eVar.isHelper || eVar.isVirtualGroup || zIsInEditMode) && !eVar.isInPlaceholder) {
                int iN = fVar.n();
                int iO = fVar.o();
                int iM = fVar.m() + iN;
                int iJ = fVar.j() + iO;
                childAt.layout(iN, iO, iM, iJ);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iN, iO, iM, iJ);
                }
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i14 = 0; i14 < size; i14++) {
                this.mConstraintHelpers.get(i14).j();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i9, int i10) {
        boolean z10;
        n.f fVar;
        this.mOnMeasureWidthMeasureSpec = i9;
        this.mOnMeasureHeightMeasureSpec = i10;
        this.mLayoutWidget.f11724k0 = isRtl();
        if (this.mDirtyHierarchy) {
            int i11 = 0;
            this.mDirtyHierarchy = false;
            int childCount = getChildCount();
            int i12 = 0;
            while (true) {
                if (i12 >= childCount) {
                    z10 = false;
                    break;
                } else {
                    if (getChildAt(i12).isLayoutRequested()) {
                        z10 = true;
                        break;
                    }
                    i12++;
                }
            }
            if (z10) {
                boolean zIsInEditMode = isInEditMode();
                int childCount2 = getChildCount();
                for (int i13 = 0; i13 < childCount2; i13++) {
                    n.f viewWidget = getViewWidget(getChildAt(i13));
                    if (viewWidget != null) {
                        viewWidget.t();
                    }
                }
                Object obj = null;
                if (zIsInEditMode) {
                    for (int i14 = 0; i14 < childCount2; i14++) {
                        View childAt = getChildAt(i14);
                        try {
                            String resourceName = getResources().getResourceName(childAt.getId());
                            setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                            int iIndexOf = resourceName.indexOf(47);
                            if (iIndexOf != -1) {
                                resourceName = resourceName.substring(iIndexOf + 1);
                            }
                            int id2 = childAt.getId();
                            if (id2 == 0) {
                                fVar = this.mLayoutWidget;
                            } else {
                                View viewFindViewById = this.mChildrenByIds.get(id2);
                                if (viewFindViewById == null && (viewFindViewById = findViewById(id2)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
                                    onViewAdded(viewFindViewById);
                                }
                                fVar = viewFindViewById == this ? this.mLayoutWidget : viewFindViewById == null ? null : ((e) viewFindViewById.getLayoutParams()).widget;
                            }
                            fVar.Y = resourceName;
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                }
                if (this.mConstraintSetId != -1) {
                    for (int i15 = 0; i15 < childCount2; i15++) {
                        View childAt2 = getChildAt(i15);
                        if (childAt2.getId() == this.mConstraintSetId && (childAt2 instanceof Constraints)) {
                            this.mConstraintSet = ((Constraints) childAt2).getConstraintSet();
                        }
                    }
                }
                o oVar = this.mConstraintSet;
                if (oVar != null) {
                    oVar.c(this);
                }
                this.mLayoutWidget.f11720g0.clear();
                int size = this.mConstraintHelpers.size();
                if (size > 0) {
                    int i16 = 0;
                    while (i16 < size) {
                        ConstraintHelper constraintHelper = this.mConstraintHelpers.get(i16);
                        if (constraintHelper.isInEditMode()) {
                            constraintHelper.setIds(constraintHelper.f1221e);
                        }
                        n.l lVar = constraintHelper.d;
                        if (lVar != null) {
                            lVar.f11765h0 = i11;
                            Arrays.fill(lVar.f11764g0, obj);
                            for (int i17 = i11; i17 < constraintHelper.f1220b; i17++) {
                                int i18 = constraintHelper.f1219a[i17];
                                View viewById = getViewById(i18);
                                if (viewById == null) {
                                    Integer numValueOf = Integer.valueOf(i18);
                                    HashMap map = constraintHelper.f1223g;
                                    String str = (String) map.get(numValueOf);
                                    int iD = constraintHelper.d(this, str);
                                    if (iD != 0) {
                                        constraintHelper.f1219a[i17] = iD;
                                        map.put(Integer.valueOf(iD), str);
                                        viewById = getViewById(iD);
                                    }
                                }
                                if (viewById != null) {
                                    constraintHelper.d.C(getViewWidget(viewById));
                                }
                            }
                            constraintHelper.d.D();
                        }
                        i16++;
                        i11 = 0;
                        obj = null;
                    }
                }
                for (int i19 = 0; i19 < childCount2; i19++) {
                    View childAt3 = getChildAt(i19);
                    if (childAt3 instanceof Placeholder) {
                        Placeholder placeholder = (Placeholder) childAt3;
                        if (placeholder.f1225a == -1 && !placeholder.isInEditMode()) {
                            placeholder.setVisibility(placeholder.c);
                        }
                        View viewFindViewById2 = findViewById(placeholder.f1225a);
                        placeholder.f1226b = viewFindViewById2;
                        if (viewFindViewById2 != null) {
                            ((e) viewFindViewById2.getLayoutParams()).isInPlaceholder = true;
                            placeholder.f1226b.setVisibility(0);
                            placeholder.setVisibility(0);
                        }
                    }
                }
                this.mTempMapIdToWidget.clear();
                this.mTempMapIdToWidget.put(0, this.mLayoutWidget);
                this.mTempMapIdToWidget.put(getId(), this.mLayoutWidget);
                for (int i20 = 0; i20 < childCount2; i20++) {
                    View childAt4 = getChildAt(i20);
                    this.mTempMapIdToWidget.put(childAt4.getId(), getViewWidget(childAt4));
                }
                for (int i21 = 0; i21 < childCount2; i21++) {
                    View childAt5 = getChildAt(i21);
                    n.f viewWidget2 = getViewWidget(childAt5);
                    if (viewWidget2 != null) {
                        e eVar = (e) childAt5.getLayoutParams();
                        n.g gVar = this.mLayoutWidget;
                        gVar.f11720g0.add(viewWidget2);
                        n.f fVar2 = viewWidget2.K;
                        if (fVar2 != null) {
                            ((n.g) fVar2).f11720g0.remove(viewWidget2);
                            viewWidget2.K = null;
                        }
                        viewWidget2.K = gVar;
                        applyConstraintsFromLayoutParams(zIsInEditMode, childAt5, viewWidget2, eVar, this.mTempMapIdToWidget);
                    }
                }
            }
            if (z10) {
                this.mLayoutWidget.G();
            }
        }
        resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, i9, i10);
        int iM = this.mLayoutWidget.m();
        int iJ = this.mLayoutWidget.j();
        n.g gVar2 = this.mLayoutWidget;
        resolveMeasuredDimension(i9, i10, iM, iJ, gVar2.t0, gVar2.f11730u0);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        n.f viewWidget = getViewWidget(view);
        if ((view instanceof Guideline) && !(viewWidget instanceof n.k)) {
            e eVar = (e) view.getLayoutParams();
            n.k kVar = new n.k();
            eVar.widget = kVar;
            eVar.isGuideline = true;
            kVar.C(eVar.orientation);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.l();
            ((e) view.getLayoutParams()).isHelper = true;
            if (!this.mConstraintHelpers.contains(constraintHelper)) {
                this.mConstraintHelpers.add(constraintHelper);
            }
        }
        this.mChildrenByIds.put(view.getId(), view);
        this.mDirtyHierarchy = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.mChildrenByIds.remove(view.getId());
        n.f viewWidget = getViewWidget(view);
        this.mLayoutWidget.f11720g0.remove(viewWidget);
        viewWidget.K = null;
        this.mConstraintHelpers.remove(view);
        this.mDirtyHierarchy = true;
    }

    public void parseLayoutDescription(int i9) {
        this.mConstraintLayoutSpec = new i(getContext(), this, i9);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        super.requestLayout();
    }

    public void resolveMeasuredDimension(int i9, int i10, int i11, int i12, boolean z10, boolean z11) {
        f fVar = this.mMeasurer;
        int i13 = fVar.f1239e;
        int iResolveSizeAndState = View.resolveSizeAndState(i11 + fVar.d, i9, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i12 + i13, i10, 0) & 16777215;
        int iMin = Math.min(this.mMaxWidth, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.mMaxHeight, iResolveSizeAndState2);
        if (z10) {
            iMin |= 16777216;
        }
        if (z11) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.mLastMeasureWidth = iMin;
        this.mLastMeasureHeight = iMin2;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0092  */
    /* JADX WARN: Code duplicated, block: B:13:0x0094  */
    /* JADX WARN: Code duplicated, block: B:157:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:159:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:162:0x02e0 A[LOOP:11: B:160:0x02da->B:162:0x02e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:164:0x031d  */
    /* JADX WARN: Code duplicated, block: B:167:0x0339  */
    /* JADX WARN: Code duplicated, block: B:168:0x0341  */
    /* JADX WARN: Code duplicated, block: B:170:0x0347  */
    /* JADX WARN: Code duplicated, block: B:172:0x0351 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:173:0x0353  */
    /* JADX WARN: Code duplicated, block: B:174:0x0355  */
    /* JADX WARN: Code duplicated, block: B:176:0x0358  */
    /* JADX WARN: Code duplicated, block: B:177:0x035a  */
    /* JADX WARN: Code duplicated, block: B:179:0x035f  */
    /* JADX WARN: Code duplicated, block: B:185:0x0374  */
    /* JADX WARN: Code duplicated, block: B:187:0x037f  */
    /* JADX WARN: Code duplicated, block: B:189:0x038b  */
    /* JADX WARN: Code duplicated, block: B:19:0x009f  */
    /* JADX WARN: Code duplicated, block: B:207:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:209:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:212:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:214:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:217:0x040a  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:222:0x0424  */
    /* JADX WARN: Code duplicated, block: B:224:0x0427 A[LOOP:5: B:223:0x0425->B:224:0x0427, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:225:0x0437  */
    /* JADX WARN: Code duplicated, block: B:228:0x0449  */
    /* JADX WARN: Code duplicated, block: B:230:0x044e  */
    /* JADX WARN: Code duplicated, block: B:232:0x0457  */
    /* JADX WARN: Code duplicated, block: B:234:0x045a  */
    /* JADX WARN: Code duplicated, block: B:237:0x0460  */
    /* JADX WARN: Code duplicated, block: B:238:0x0462  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:241:0x0480  */
    /* JADX WARN: Code duplicated, block: B:243:0x048a  */
    /* JADX WARN: Code duplicated, block: B:244:0x0492  */
    /* JADX WARN: Code duplicated, block: B:246:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:253:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:263:0x051d  */
    /* JADX WARN: Code duplicated, block: B:265:0x0522  */
    /* JADX WARN: Code duplicated, block: B:277:0x0540  */
    /* JADX WARN: Code duplicated, block: B:27:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:284:0x0555  */
    /* JADX WARN: Code duplicated, block: B:287:0x057a  */
    /* JADX WARN: Code duplicated, block: B:289:0x057f  */
    /* JADX WARN: Code duplicated, block: B:294:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:296:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:302:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:308:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:309:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:313:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:315:0x0602  */
    /* JADX WARN: Code duplicated, block: B:316:0x0608  */
    /* JADX WARN: Code duplicated, block: B:319:0x0610  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:321:0x0617  */
    /* JADX WARN: Code duplicated, block: B:323:0x061d  */
    /* JADX WARN: Code duplicated, block: B:326:0x0625  */
    /* JADX WARN: Code duplicated, block: B:327:0x0627  */
    /* JADX WARN: Code duplicated, block: B:330:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x0417 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x0417 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:0x05d2 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fd A[PHI: r7
      0x00fd: PHI (r7v3 boolean) = (r7v2 boolean), (r7v23 boolean) binds: [B:20:0x00a0, B:330:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x010f  */
    public void resolveSystem(n.g gVar, int i9, int i10, int i11) {
        int i12;
        int i13;
        sd.a aVar;
        f fVar;
        int size;
        int iM;
        int iJ;
        boolean z10;
        boolean z11;
        boolean z12;
        sd.a aVar2;
        f fVar2;
        int i14;
        int i15;
        int i16;
        boolean zE;
        int i17;
        sd.a aVar3;
        int i18;
        ArrayList arrayList;
        int size2;
        int i19;
        int i20;
        int i21;
        boolean z13;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        boolean z14;
        boolean z15;
        int iMax;
        boolean z16;
        int iMax2;
        int i22;
        int i23;
        f fVar3;
        int i24;
        int i25;
        int i26;
        boolean z17;
        boolean zB;
        int i27;
        int i28;
        n.f fVar4;
        int iM2;
        int iJ2;
        ArrayList arrayList2;
        int iM3;
        f fVar5;
        int iJ3;
        n.f fVar6;
        int iM4;
        int iJ4;
        f fVar7;
        boolean zB2;
        int iM5;
        int iJ5;
        int size3;
        f fVar8;
        int i29;
        ConstraintLayout constraintLayout;
        int childCount;
        int i30;
        int size4;
        int i31;
        View childAt;
        Placeholder placeholder;
        e eVar;
        n.f fVar9;
        n.f fVar10;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4;
        n.f fVar11;
        n.f fVar12;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourI;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5;
        sd.a aVar4;
        int iMin;
        int iMin2;
        androidx.constraintlayout.solver.widgets.analyzer.e eVar2;
        int i32;
        boolean z18;
        n.g gVar2;
        int i33;
        int i34;
        boolean z19;
        boolean z20;
        int i35;
        boolean z21;
        boolean z22;
        int i36;
        n.f fVar13;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2;
        boolean z23;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7;
        boolean z24;
        boolean z25;
        boolean z26;
        int mode = View.MeasureSpec.getMode(i10);
        int size5 = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size6 = View.MeasureSpec.getSize(i11);
        char c = 0;
        int iMax3 = Math.max(0, getPaddingTop());
        int iMax4 = Math.max(0, getPaddingBottom());
        int i37 = iMax3 + iMax4;
        int paddingWidth = getPaddingWidth();
        f fVar14 = this.mMeasurer;
        fVar14.f1238b = iMax3;
        fVar14.c = iMax4;
        fVar14.d = paddingWidth;
        fVar14.f1239e = i37;
        fVar14.f1240f = i10;
        fVar14.f1241g = i11;
        int iMax5 = Math.max(0, getPaddingStart());
        int iMax6 = Math.max(0, getPaddingEnd());
        if (iMax5 > 0 || iMax6 > 0) {
            if (!isRtl()) {
            }
            i12 = size5 - paddingWidth;
            i13 = size6 - i37;
            setSelfDimensionBehaviour(gVar, mode, i12, mode2, i13);
            gVar.m0 = iMax6;
            gVar.f11726n0 = iMax3;
            aVar = gVar.f11721h0;
            aVar.getClass();
            fVar = gVar.f11723j0;
            size = gVar.f11720g0.size();
            iM = gVar.m();
            iJ = gVar.j();
            if ((i9 & 128) == 128) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10 || (i9 & 64) == 64) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                i36 = 0;
                while (true) {
                    if (i36 < size) {
                        fVar13 = (n.f) gVar.f11720g0.get(i36);
                        constraintWidget$DimensionBehaviourArr2 = fVar13.J;
                        z23 = z11;
                        constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviourArr2[c];
                        constraintWidget$DimensionBehaviour7 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                        if (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour7) {
                            z24 = true;
                        } else {
                            z24 = false;
                        }
                        if (constraintWidget$DimensionBehaviourArr2[1] == constraintWidget$DimensionBehaviour7) {
                            z25 = true;
                        } else {
                            z25 = false;
                        }
                        if (z24 || !z25 || fVar13.N <= 0.0f) {
                            z26 = false;
                        } else {
                            z26 = true;
                        }
                        if ((fVar13.r() || !z26) && !((fVar13.s() && z26) || (fVar13 instanceof n.i) || fVar13.r() || fVar13.s())) {
                            i36++;
                            z11 = z23;
                            c = 0;
                        } else {
                            z12 = false;
                        }
                    } else {
                        z12 = z11;
                    }
                }
            } else {
                z12 = z11;
            }
            if (z12 && ((mode != 1073741824 && mode2 == 1073741824) || z10)) {
                iMin = Math.min(gVar.f11715u[0], i12);
                iMin2 = Math.min(gVar.f11715u[1], i13);
                if (mode == 1073741824 && gVar.m() != iMin) {
                    gVar.z(iMin);
                    gVar.f11722i0.f1151b = true;
                }
                if (mode2 == 1073741824 && gVar.j() != iMin2) {
                    gVar.w(iMin2);
                    gVar.f11722i0.f1151b = true;
                }
                eVar2 = gVar.f11722i0;
                if (mode == 1073741824 || mode2 != 1073741824) {
                    aVar2 = aVar;
                    fVar2 = fVar;
                    i14 = size;
                    i15 = iM;
                    i16 = iJ;
                    i32 = mode2;
                    z18 = eVar2.f1151b;
                    gVar2 = eVar2.f1150a;
                    if (z18) {
                        for (n.f fVar15 : gVar2.f11720g0) {
                            fVar15.f11692a = false;
                            androidx.constraintlayout.solver.widgets.analyzer.k kVar = fVar15.d;
                            kVar.f1177e.f1163j = false;
                            kVar.f1179g = false;
                            kVar.n();
                            androidx.constraintlayout.solver.widgets.analyzer.n nVar = fVar15.f11697e;
                            nVar.f1177e.f1163j = false;
                            nVar.f1179g = false;
                            nVar.m();
                        }
                        i33 = 0;
                        gVar2.f11692a = false;
                        androidx.constraintlayout.solver.widgets.analyzer.k kVar2 = gVar2.d;
                        kVar2.f1177e.f1163j = false;
                        kVar2.f1179g = false;
                        kVar2.n();
                        androidx.constraintlayout.solver.widgets.analyzer.n nVar2 = gVar2.f11697e;
                        nVar2.f1177e.f1163j = false;
                        nVar2.f1179g = false;
                        nVar2.m();
                        eVar2.c();
                    } else {
                        i33 = 0;
                    }
                    eVar2.b(eVar2.d);
                    gVar2.P = i33;
                    gVar2.Q = i33;
                    gVar2.d.f1180h.d(i33);
                    gVar2.f11697e.f1180h.d(i33);
                    i34 = 1073741824;
                    if (mode == 1073741824) {
                        zE = gVar.E(i33, z10);
                        i17 = 1;
                    } else {
                        zE = true;
                        i17 = 0;
                    }
                    if (i32 == 1073741824) {
                        zE &= gVar.E(1, z10);
                        i17++;
                    }
                } else {
                    boolean z27 = eVar2.f1151b;
                    n.g gVar3 = eVar2.f1150a;
                    if (z27 || eVar2.c) {
                        for (n.f fVar16 : gVar3.f11720g0) {
                            fVar16.f11692a = false;
                            fVar16.d.n();
                            fVar16.f11697e.m();
                        }
                        i35 = 0;
                        gVar3.f11692a = false;
                        gVar3.d.n();
                        gVar3.f11697e.m();
                        eVar2.c = false;
                    } else {
                        i35 = 0;
                    }
                    eVar2.b(eVar2.d);
                    gVar3.P = i35;
                    gVar3.Q = i35;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourI2 = gVar3.i(i35);
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourI3 = gVar3.i(1);
                    if (eVar2.f1151b) {
                        eVar2.c();
                    }
                    int iN = gVar3.n();
                    int iO = gVar3.o();
                    androidx.constraintlayout.solver.widgets.analyzer.k kVar3 = gVar3.d;
                    fVar2 = fVar;
                    kVar3.f1180h.d(iN);
                    androidx.constraintlayout.solver.widgets.analyzer.n nVar3 = gVar3.f11697e;
                    i15 = iM;
                    nVar3.f1180h.d(iO);
                    eVar2.g();
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour8 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    i16 = iJ;
                    ArrayList<androidx.constraintlayout.solver.widgets.analyzer.p> arrayList3 = eVar2.f1152e;
                    aVar2 = aVar;
                    androidx.constraintlayout.solver.widgets.analyzer.g gVar4 = kVar3.f1177e;
                    i14 = size;
                    androidx.constraintlayout.solver.widgets.analyzer.g gVar5 = nVar3.f1177e;
                    if (constraintWidget$DimensionBehaviourI2 == constraintWidget$DimensionBehaviour8 || constraintWidget$DimensionBehaviourI3 == constraintWidget$DimensionBehaviour8) {
                        if (z10) {
                            Iterator it = arrayList3.iterator();
                            while (it.hasNext()) {
                                if (!((androidx.constraintlayout.solver.widgets.analyzer.p) it.next()).k()) {
                                    z10 = false;
                                    break;
                                }
                            }
                        }
                        if (z10 && constraintWidget$DimensionBehaviourI2 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                            gVar3.x(ConstraintWidget$DimensionBehaviour.FIXED);
                            gVar3.z(eVar2.d(gVar3, 0));
                            gVar4.d(gVar3.m());
                        }
                        if (z10 && constraintWidget$DimensionBehaviourI3 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                            gVar3.y(ConstraintWidget$DimensionBehaviour.FIXED);
                            gVar3.w(eVar2.d(gVar3, 1));
                            gVar5.d(gVar3.j());
                        }
                    } else {
                        mode2 = mode2;
                    }
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour9 = gVar3.J[0];
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour10 = ConstraintWidget$DimensionBehaviour.FIXED;
                    if (constraintWidget$DimensionBehaviour9 == constraintWidget$DimensionBehaviour10 || constraintWidget$DimensionBehaviour9 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
                        int iM6 = gVar3.m() + iN;
                        kVar3.f1181i.d(iM6);
                        gVar4.d(iM6 - iN);
                        eVar2.g();
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour11 = gVar3.J[1];
                        if (constraintWidget$DimensionBehaviour11 == constraintWidget$DimensionBehaviour10 || constraintWidget$DimensionBehaviour11 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
                            int iJ6 = gVar3.j() + iO;
                            nVar3.f1181i.d(iJ6);
                            gVar5.d(iJ6 - iO);
                        }
                        eVar2.g();
                        z21 = true;
                    } else {
                        z21 = false;
                    }
                    for (androidx.constraintlayout.solver.widgets.analyzer.p pVar : arrayList3) {
                        if (pVar.f1176b != gVar3 || pVar.f1179g) {
                            pVar.e();
                        }
                    }
                    Iterator it2 = arrayList3.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z22 = true;
                            break;
                        }
                        androidx.constraintlayout.solver.widgets.analyzer.p pVar2 = (androidx.constraintlayout.solver.widgets.analyzer.p) it2.next();
                        if (z21 || pVar2.f1176b != gVar3) {
                            if (!pVar2.f1180h.f1163j || ((!pVar2.f1181i.f1163j && !(pVar2 instanceof androidx.constraintlayout.solver.widgets.analyzer.h)) || (!pVar2.f1177e.f1163j && !(pVar2 instanceof androidx.constraintlayout.solver.widgets.analyzer.c) && !(pVar2 instanceof androidx.constraintlayout.solver.widgets.analyzer.h)))) {
                                z22 = false;
                                break;
                            }
                        }
                    }
                    gVar3.x(constraintWidget$DimensionBehaviourI2);
                    gVar3.y(constraintWidget$DimensionBehaviourI3);
                    zE = z22;
                    i32 = mode2;
                    i34 = 1073741824;
                    i17 = 2;
                }
                if (zE) {
                    if (mode == i34) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    if (i32 == i34) {
                        z20 = true;
                    } else {
                        z20 = false;
                    }
                    gVar.A(z19, z20);
                }
            } else {
                aVar2 = aVar;
                fVar2 = fVar;
                i14 = size;
                i15 = iM;
                i16 = iJ;
                zE = false;
                i17 = 0;
            }
            if (zE || i17 != 2) {
                if (i14 > 0) {
                    size3 = gVar.f11720g0.size();
                    fVar8 = gVar.f11723j0;
                    i29 = 0;
                    while (i29 < size3) {
                        fVar12 = (n.f) gVar.f11720g0.get(i29);
                        if ((fVar12 instanceof n.k) && !(fVar12.d.f1177e.f1163j && fVar12.f11697e.f1177e.f1163j)) {
                            constraintWidget$DimensionBehaviourI = fVar12.i(0);
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourI4 = fVar12.i(1);
                            constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                            if (constraintWidget$DimensionBehaviourI == constraintWidget$DimensionBehaviour5 || fVar12.f11704j == 1 || constraintWidget$DimensionBehaviourI4 != constraintWidget$DimensionBehaviour5 || fVar12.f11705k == 1) {
                                aVar4 = aVar2;
                                aVar4.b(fVar8, fVar12, false);
                            } else {
                                aVar4 = aVar2;
                            }
                        } else {
                            aVar4 = aVar2;
                        }
                        i29++;
                        aVar2 = aVar4;
                    }
                    aVar3 = aVar2;
                    constraintLayout = fVar8.f1237a;
                    childCount = constraintLayout.getChildCount();
                    for (i30 = 0; i30 < childCount; i30++) {
                        childAt = constraintLayout.getChildAt(i30);
                        if (childAt instanceof Placeholder) {
                            placeholder = (Placeholder) childAt;
                            if (placeholder.f1226b == null) {
                                e eVar3 = (e) placeholder.getLayoutParams();
                                eVar = (e) placeholder.f1226b.getLayoutParams();
                                fVar9 = eVar.widget;
                                fVar9.X = 0;
                                fVar10 = eVar3.widget;
                                constraintWidget$DimensionBehaviour3 = fVar10.J[0];
                                constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.FIXED;
                                if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour4) {
                                    fVar10.z(fVar9.m());
                                }
                                fVar11 = eVar3.widget;
                                if (fVar11.J[1] != constraintWidget$DimensionBehaviour4) {
                                    fVar11.w(eVar.widget.j());
                                }
                                eVar.widget.X = 8;
                            }
                        }
                    }
                    size4 = constraintLayout.mConstraintHelpers.size();
                    if (size4 > 0) {
                        for (i31 = 0; i31 < size4; i31++) {
                            ((ConstraintHelper) constraintLayout.mConstraintHelpers.get(i31)).getClass();
                        }
                    }
                } else {
                    aVar3 = aVar2;
                }
                i18 = gVar.s0;
                arrayList = (ArrayList) aVar3.f13067a;
                size2 = arrayList.size();
                i19 = i15;
                i20 = i16;
                if (i14 > 0) {
                    aVar3.c(gVar, i19, i20);
                }
                if (size2 > 0) {
                    constraintWidget$DimensionBehaviourArr = gVar.J;
                    constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
                    constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour2) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    int iM7 = gVar.m();
                    n.g gVar6 = (n.g) aVar3.c;
                    iMax = Math.max(iM7, gVar6.S);
                    z16 = false;
                    iMax2 = Math.max(gVar.j(), gVar6.T);
                    i22 = 0;
                    while (i22 < size2) {
                        fVar6 = (n.f) arrayList.get(i22);
                        if (fVar6 instanceof n.i) {
                            iM4 = fVar6.m();
                            iJ4 = fVar6.j();
                            fVar7 = fVar2;
                            zB2 = z16 | aVar3.b(fVar7, fVar6, true);
                            iM5 = fVar6.m();
                            iJ5 = fVar6.j();
                            if (iM5 != iM4) {
                                fVar6.z(iM5);
                                if (z14 && fVar6.n() + fVar6.L > iMax) {
                                    iMax = Math.max(iMax, fVar6.h(ConstraintAnchor$Type.RIGHT).c() + fVar6.n() + fVar6.L);
                                }
                                zB2 = true;
                            }
                            if (iJ5 != iJ4) {
                                fVar6.w(iJ5);
                                if (z15 && fVar6.o() + fVar6.M > iMax2) {
                                    iMax2 = Math.max(iMax2, fVar6.h(ConstraintAnchor$Type.BOTTOM).c() + fVar6.o() + fVar6.M);
                                }
                                zB2 = true;
                            }
                            z16 = zB2 | ((n.i) fVar6).f11752o0;
                        } else {
                            fVar7 = fVar2;
                        }
                        i22++;
                        i19 = i19;
                        fVar2 = fVar7;
                        i18 = i18;
                    }
                    int i38 = i18;
                    i23 = i19;
                    fVar3 = fVar2;
                    i25 = 0;
                    for (i24 = 2; i25 < i24; i24 = 2) {
                        zB = z16;
                        i27 = 0;
                        while (i27 < size2) {
                            fVar4 = (n.f) arrayList.get(i27);
                            if (((fVar4 instanceof n.l) || (fVar4 instanceof n.i)) && !(fVar4 instanceof n.k)) {
                                if (fVar4.X == 8 && ((!fVar4.d.f1177e.f1163j || !fVar4.f11697e.f1177e.f1163j) && !(fVar4 instanceof n.i))) {
                                    iM2 = fVar4.m();
                                    iJ2 = fVar4.j();
                                    int i39 = fVar4.R;
                                    arrayList2 = arrayList;
                                    zB |= aVar3.b(fVar3, fVar4, true);
                                    iM3 = fVar4.m();
                                    fVar5 = fVar3;
                                    iJ3 = fVar4.j();
                                    if (iM3 != iM2) {
                                        fVar4.z(iM3);
                                        if (z14 && fVar4.n() + fVar4.L > iMax) {
                                            iMax = Math.max(iMax, fVar4.h(ConstraintAnchor$Type.RIGHT).c() + fVar4.n() + fVar4.L);
                                        }
                                        zB = true;
                                    }
                                    if (iJ3 != iJ2) {
                                        fVar4.w(iJ3);
                                        if (z15 && fVar4.o() + fVar4.M > iMax2) {
                                            iMax2 = Math.max(iMax2, fVar4.h(ConstraintAnchor$Type.BOTTOM).c() + fVar4.o() + fVar4.M);
                                        }
                                        zB = true;
                                    }
                                    if (!fVar4.f11717w && i39 != fVar4.R) {
                                        zB = true;
                                    }
                                }
                                i27++;
                                arrayList = arrayList2;
                                fVar3 = fVar5;
                            }
                            fVar5 = fVar3;
                            arrayList2 = arrayList;
                            i27++;
                            arrayList = arrayList2;
                            fVar3 = fVar5;
                        }
                        f fVar17 = fVar3;
                        ArrayList arrayList4 = arrayList;
                        i28 = i23;
                        if (zB) {
                            aVar3.c(gVar, i28, i20);
                            z16 = false;
                        } else {
                            z16 = zB;
                        }
                        i25++;
                        i23 = i28;
                        arrayList = arrayList4;
                        fVar3 = fVar17;
                    }
                    i26 = i23;
                    if (z16) {
                        aVar3.c(gVar, i26, i20);
                        if (gVar.m() < iMax) {
                            gVar.z(iMax);
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        if (gVar.j() < iMax2) {
                            gVar.w(iMax2);
                            z17 = true;
                        }
                        if (z17) {
                            aVar3.c(gVar, i26, i20);
                        }
                    }
                    i21 = i38;
                } else {
                    i21 = i18;
                }
                gVar.s0 = i21;
                if ((i21 & 256) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                m.e.f11480p = z13;
            }
            return;
        }
        iMax5 = Math.max(0, getPaddingLeft());
        iMax6 = iMax5;
        i12 = size5 - paddingWidth;
        i13 = size6 - i37;
        setSelfDimensionBehaviour(gVar, mode, i12, mode2, i13);
        gVar.m0 = iMax6;
        gVar.f11726n0 = iMax3;
        aVar = gVar.f11721h0;
        aVar.getClass();
        fVar = gVar.f11723j0;
        size = gVar.f11720g0.size();
        iM = gVar.m();
        iJ = gVar.j();
        if ((i9 & 128) == 128) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            z11 = true;
        } else {
            z11 = true;
        }
        if (z11) {
            i36 = 0;
            while (true) {
                if (i36 < size) {
                    fVar13 = (n.f) gVar.f11720g0.get(i36);
                    constraintWidget$DimensionBehaviourArr2 = fVar13.J;
                    z23 = z11;
                    constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviourArr2[c];
                    constraintWidget$DimensionBehaviour7 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour7) {
                        z24 = true;
                    } else {
                        z24 = false;
                    }
                    if (constraintWidget$DimensionBehaviourArr2[1] == constraintWidget$DimensionBehaviour7) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    if (z24) {
                        z26 = false;
                    } else {
                        z26 = false;
                    }
                    if (fVar13.r()) {
                        i36++;
                        z11 = z23;
                        c = 0;
                    } else {
                        i36++;
                        z11 = z23;
                        c = 0;
                    }
                    z12 = false;
                } else {
                    z12 = z11;
                }
            }
        } else {
            z12 = z11;
        }
        if (z12 && ((mode != 1073741824 && mode2 == 1073741824) || z10)) {
            iMin = Math.min(gVar.f11715u[0], i12);
            iMin2 = Math.min(gVar.f11715u[1], i13);
            if (mode == 1073741824) {
                gVar.z(iMin);
                gVar.f11722i0.f1151b = true;
            }
            if (mode2 == 1073741824) {
                gVar.w(iMin2);
                gVar.f11722i0.f1151b = true;
            }
            eVar2 = gVar.f11722i0;
            if (mode == 1073741824) {
                aVar2 = aVar;
                fVar2 = fVar;
                i14 = size;
                i15 = iM;
                i16 = iJ;
                i32 = mode2;
                z18 = eVar2.f1151b;
                gVar2 = eVar2.f1150a;
                if (z18) {
                    while (r0.hasNext()) {
                        fVar15.f11692a = false;
                        androidx.constraintlayout.solver.widgets.analyzer.k kVar4 = fVar15.d;
                        kVar4.f1177e.f1163j = false;
                        kVar4.f1179g = false;
                        kVar4.n();
                        androidx.constraintlayout.solver.widgets.analyzer.n nVar4 = fVar15.f11697e;
                        nVar4.f1177e.f1163j = false;
                        nVar4.f1179g = false;
                        nVar4.m();
                    }
                    i33 = 0;
                    gVar2.f11692a = false;
                    androidx.constraintlayout.solver.widgets.analyzer.k kVar5 = gVar2.d;
                    kVar5.f1177e.f1163j = false;
                    kVar5.f1179g = false;
                    kVar5.n();
                    androidx.constraintlayout.solver.widgets.analyzer.n nVar5 = gVar2.f11697e;
                    nVar5.f1177e.f1163j = false;
                    nVar5.f1179g = false;
                    nVar5.m();
                    eVar2.c();
                } else {
                    i33 = 0;
                }
                eVar2.b(eVar2.d);
                gVar2.P = i33;
                gVar2.Q = i33;
                gVar2.d.f1180h.d(i33);
                gVar2.f11697e.f1180h.d(i33);
                i34 = 1073741824;
                if (mode == 1073741824) {
                    zE = gVar.E(i33, z10);
                    i17 = 1;
                } else {
                    zE = true;
                    i17 = 0;
                }
                if (i32 == 1073741824) {
                    zE &= gVar.E(1, z10);
                    i17++;
                }
            } else {
                aVar2 = aVar;
                fVar2 = fVar;
                i14 = size;
                i15 = iM;
                i16 = iJ;
                i32 = mode2;
                z18 = eVar2.f1151b;
                gVar2 = eVar2.f1150a;
                if (z18) {
                    while (r0.hasNext()) {
                        fVar15.f11692a = false;
                        androidx.constraintlayout.solver.widgets.analyzer.k kVar6 = fVar15.d;
                        kVar6.f1177e.f1163j = false;
                        kVar6.f1179g = false;
                        kVar6.n();
                        androidx.constraintlayout.solver.widgets.analyzer.n nVar6 = fVar15.f11697e;
                        nVar6.f1177e.f1163j = false;
                        nVar6.f1179g = false;
                        nVar6.m();
                    }
                    i33 = 0;
                    gVar2.f11692a = false;
                    androidx.constraintlayout.solver.widgets.analyzer.k kVar7 = gVar2.d;
                    kVar7.f1177e.f1163j = false;
                    kVar7.f1179g = false;
                    kVar7.n();
                    androidx.constraintlayout.solver.widgets.analyzer.n nVar7 = gVar2.f11697e;
                    nVar7.f1177e.f1163j = false;
                    nVar7.f1179g = false;
                    nVar7.m();
                    eVar2.c();
                } else {
                    i33 = 0;
                }
                eVar2.b(eVar2.d);
                gVar2.P = i33;
                gVar2.Q = i33;
                gVar2.d.f1180h.d(i33);
                gVar2.f11697e.f1180h.d(i33);
                i34 = 1073741824;
                if (mode == 1073741824) {
                    zE = gVar.E(i33, z10);
                    i17 = 1;
                } else {
                    zE = true;
                    i17 = 0;
                }
                if (i32 == 1073741824) {
                    zE &= gVar.E(1, z10);
                    i17++;
                }
            }
            if (zE) {
                if (mode == i34) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                if (i32 == i34) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                gVar.A(z19, z20);
            }
        } else {
            aVar2 = aVar;
            fVar2 = fVar;
            i14 = size;
            i15 = iM;
            i16 = iJ;
            zE = false;
            i17 = 0;
        }
        if (zE) {
        }
        if (i14 > 0) {
            size3 = gVar.f11720g0.size();
            fVar8 = gVar.f11723j0;
            i29 = 0;
            while (i29 < size3) {
                fVar12 = (n.f) gVar.f11720g0.get(i29);
                if (fVar12 instanceof n.k) {
                    aVar4 = aVar2;
                } else {
                    constraintWidget$DimensionBehaviourI = fVar12.i(0);
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourI5 = fVar12.i(1);
                    constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (constraintWidget$DimensionBehaviourI == constraintWidget$DimensionBehaviour5) {
                    }
                    aVar4 = aVar2;
                    aVar4.b(fVar8, fVar12, false);
                }
                i29++;
                aVar2 = aVar4;
            }
            aVar3 = aVar2;
            constraintLayout = fVar8.f1237a;
            childCount = constraintLayout.getChildCount();
            while (i30 < childCount) {
                childAt = constraintLayout.getChildAt(i30);
                if (childAt instanceof Placeholder) {
                    placeholder = (Placeholder) childAt;
                    if (placeholder.f1226b == null) {
                        e eVar4 = (e) placeholder.getLayoutParams();
                        eVar = (e) placeholder.f1226b.getLayoutParams();
                        fVar9 = eVar.widget;
                        fVar9.X = 0;
                        fVar10 = eVar4.widget;
                        constraintWidget$DimensionBehaviour3 = fVar10.J[0];
                        constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.FIXED;
                        if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour4) {
                            fVar10.z(fVar9.m());
                        }
                        fVar11 = eVar4.widget;
                        if (fVar11.J[1] != constraintWidget$DimensionBehaviour4) {
                            fVar11.w(eVar.widget.j());
                        }
                        eVar.widget.X = 8;
                    }
                }
            }
            size4 = constraintLayout.mConstraintHelpers.size();
            if (size4 > 0) {
                while (i31 < size4) {
                    ((ConstraintHelper) constraintLayout.mConstraintHelpers.get(i31)).getClass();
                }
            }
        } else {
            aVar3 = aVar2;
        }
        i18 = gVar.s0;
        arrayList = (ArrayList) aVar3.f13067a;
        size2 = arrayList.size();
        i19 = i15;
        i20 = i16;
        if (i14 > 0) {
            aVar3.c(gVar, i19, i20);
        }
        if (size2 > 0) {
            constraintWidget$DimensionBehaviourArr = gVar.J;
            constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
            constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour2) {
                z15 = true;
            } else {
                z15 = false;
            }
            int iM8 = gVar.m();
            n.g gVar7 = (n.g) aVar3.c;
            iMax = Math.max(iM8, gVar7.S);
            z16 = false;
            iMax2 = Math.max(gVar.j(), gVar7.T);
            i22 = 0;
            while (i22 < size2) {
                fVar6 = (n.f) arrayList.get(i22);
                if (fVar6 instanceof n.i) {
                    fVar7 = fVar2;
                } else {
                    iM4 = fVar6.m();
                    iJ4 = fVar6.j();
                    fVar7 = fVar2;
                    zB2 = z16 | aVar3.b(fVar7, fVar6, true);
                    iM5 = fVar6.m();
                    iJ5 = fVar6.j();
                    if (iM5 != iM4) {
                        fVar6.z(iM5);
                        if (z14) {
                            iMax = Math.max(iMax, fVar6.h(ConstraintAnchor$Type.RIGHT).c() + fVar6.n() + fVar6.L);
                        }
                        zB2 = true;
                    }
                    if (iJ5 != iJ4) {
                        fVar6.w(iJ5);
                        if (z15) {
                            iMax2 = Math.max(iMax2, fVar6.h(ConstraintAnchor$Type.BOTTOM).c() + fVar6.o() + fVar6.M);
                        }
                        zB2 = true;
                    }
                    z16 = zB2 | ((n.i) fVar6).f11752o0;
                }
                i22++;
                i19 = i19;
                fVar2 = fVar7;
                i18 = i18;
            }
            int i310 = i18;
            i23 = i19;
            fVar3 = fVar2;
            i25 = 0;
            while (i25 < i24) {
                zB = z16;
                i27 = 0;
                while (i27 < size2) {
                    fVar4 = (n.f) arrayList.get(i27);
                    if (fVar4 instanceof n.l) {
                        if (fVar4.X == 8) {
                            fVar5 = fVar3;
                            arrayList2 = arrayList;
                        } else {
                            iM2 = fVar4.m();
                            iJ2 = fVar4.j();
                            int i311 = fVar4.R;
                            arrayList2 = arrayList;
                            zB |= aVar3.b(fVar3, fVar4, true);
                            iM3 = fVar4.m();
                            fVar5 = fVar3;
                            iJ3 = fVar4.j();
                            if (iM3 != iM2) {
                                fVar4.z(iM3);
                                if (z14) {
                                    iMax = Math.max(iMax, fVar4.h(ConstraintAnchor$Type.RIGHT).c() + fVar4.n() + fVar4.L);
                                }
                                zB = true;
                            }
                            if (iJ3 != iJ2) {
                                fVar4.w(iJ3);
                                if (z15) {
                                    iMax2 = Math.max(iMax2, fVar4.h(ConstraintAnchor$Type.BOTTOM).c() + fVar4.o() + fVar4.M);
                                }
                                zB = true;
                            }
                            if (!fVar4.f11717w) {
                            }
                        }
                    } else if (fVar4.X == 8) {
                        fVar5 = fVar3;
                        arrayList2 = arrayList;
                    } else {
                        iM2 = fVar4.m();
                        iJ2 = fVar4.j();
                        int i312 = fVar4.R;
                        arrayList2 = arrayList;
                        zB |= aVar3.b(fVar3, fVar4, true);
                        iM3 = fVar4.m();
                        fVar5 = fVar3;
                        iJ3 = fVar4.j();
                        if (iM3 != iM2) {
                            fVar4.z(iM3);
                            if (z14) {
                                iMax = Math.max(iMax, fVar4.h(ConstraintAnchor$Type.RIGHT).c() + fVar4.n() + fVar4.L);
                            }
                            zB = true;
                        }
                        if (iJ3 != iJ2) {
                            fVar4.w(iJ3);
                            if (z15) {
                                iMax2 = Math.max(iMax2, fVar4.h(ConstraintAnchor$Type.BOTTOM).c() + fVar4.o() + fVar4.M);
                            }
                            zB = true;
                        }
                        if (!fVar4.f11717w) {
                        }
                    }
                    i27++;
                    arrayList = arrayList2;
                    fVar3 = fVar5;
                }
                f fVar18 = fVar3;
                ArrayList arrayList5 = arrayList;
                i28 = i23;
                if (zB) {
                    aVar3.c(gVar, i28, i20);
                    z16 = false;
                } else {
                    z16 = zB;
                }
                i25++;
                i23 = i28;
                arrayList = arrayList5;
                fVar3 = fVar18;
            }
            i26 = i23;
            if (z16) {
                aVar3.c(gVar, i26, i20);
                if (gVar.m() < iMax) {
                    gVar.z(iMax);
                    z17 = true;
                } else {
                    z17 = false;
                }
                if (gVar.j() < iMax2) {
                    gVar.w(iMax2);
                    z17 = true;
                }
                if (z17) {
                    aVar3.c(gVar, i26, i20);
                }
            }
            i21 = i310;
        } else {
            i21 = i18;
        }
        gVar.s0 = i21;
        if ((i21 & 256) == 256) {
            z13 = true;
        } else {
            z13 = false;
        }
        m.e.f11480p = z13;
    }

    public void setConstraintSet(o oVar) {
        this.mConstraintSet = oVar;
    }

    public void setDesignInformation(int i9, Object obj, Object obj2) {
        if (i9 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.mDesignIds == null) {
                this.mDesignIds = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            Integer num = (Integer) obj2;
            num.intValue();
            this.mDesignIds.put(strSubstring, num);
        }
    }

    @Override // android.view.View
    public void setId(int i9) {
        this.mChildrenByIds.remove(getId());
        super.setId(i9);
        this.mChildrenByIds.put(getId(), this);
    }

    public void setMaxHeight(int i9) {
        if (i9 == this.mMaxHeight) {
            return;
        }
        this.mMaxHeight = i9;
        requestLayout();
    }

    public void setMaxWidth(int i9) {
        if (i9 == this.mMaxWidth) {
            return;
        }
        this.mMaxWidth = i9;
        requestLayout();
    }

    public void setMinHeight(int i9) {
        if (i9 == this.mMinHeight) {
            return;
        }
        this.mMinHeight = i9;
        requestLayout();
    }

    public void setMinWidth(int i9) {
        if (i9 == this.mMinWidth) {
            return;
        }
        this.mMinWidth = i9;
        requestLayout();
    }

    public void setOnConstraintsChanged(q qVar) {
        i iVar = this.mConstraintLayoutSpec;
        if (iVar != null) {
            iVar.getClass();
        }
    }

    public void setOptimizationLevel(int i9) {
        this.mOptimizationLevel = i9;
        this.mLayoutWidget.s0 = i9;
        m.e.f11480p = (i9 & 256) == 256;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r2
      0x003e: PHI (r2v4 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour) = 
      (r2v3 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour)
      (r2v0 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour)
     binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    public void setSelfDimensionBehaviour(n.g gVar, int i9, int i10, int i11, int i12) {
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        f fVar = this.mMeasurer;
        int i13 = fVar.f1239e;
        int i14 = fVar.d;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.FIXED;
        int childCount = getChildCount();
        if (i9 == Integer.MIN_VALUE) {
            constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i10 = Math.max(0, this.mMinWidth);
            }
        } else if (i9 == 0) {
            constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            i10 = childCount == 0 ? Math.max(0, this.mMinWidth) : 0;
        } else if (i9 != 1073741824) {
            constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour2;
        } else {
            i10 = Math.min(this.mMaxWidth - i14, i10);
            constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour2;
        }
        if (i11 == Integer.MIN_VALUE) {
            constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i12 = Math.max(0, this.mMinHeight);
            }
        } else if (i11 == 0) {
            constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i12 = Math.max(0, this.mMinHeight);
            } else {
                i12 = 0;
            }
        } else if (i11 != 1073741824) {
            i12 = 0;
        } else {
            i12 = Math.min(this.mMaxHeight - i13, i12);
        }
        if (i10 != gVar.m() || i12 != gVar.j()) {
            gVar.f11722i0.c = true;
        }
        gVar.P = 0;
        gVar.Q = 0;
        int i15 = this.mMaxWidth - i14;
        int[] iArr = gVar.f11715u;
        iArr[0] = i15;
        iArr[1] = this.mMaxHeight - i13;
        gVar.S = 0;
        gVar.T = 0;
        gVar.x(constraintWidget$DimensionBehaviour);
        gVar.z(i10);
        gVar.y(constraintWidget$DimensionBehaviour2);
        gVar.w(i12);
        int i16 = this.mMinWidth - i14;
        if (i16 < 0) {
            gVar.S = 0;
        } else {
            gVar.S = i16;
        }
        int i17 = this.mMinHeight - i13;
        if (i17 < 0) {
            gVar.T = 0;
        } else {
            gVar.T = i17;
        }
    }

    public void setState(int i9, int i10, int i11) {
        i iVar = this.mConstraintLayoutSpec;
        if (iVar != null) {
            iVar.b(i10, i11, i9);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public e generateDefaultLayoutParams() {
        return new e(-2, -2);
    }

    @Override // android.view.ViewGroup
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new n.g();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = CborTagType.MAX_VALUE;
        this.mMaxHeight = CborTagType.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 263;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new f(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        d(attributeSet, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new n.g();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = CborTagType.MAX_VALUE;
        this.mMaxHeight = CborTagType.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 263;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new f(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        d(attributeSet, i9);
    }
}
