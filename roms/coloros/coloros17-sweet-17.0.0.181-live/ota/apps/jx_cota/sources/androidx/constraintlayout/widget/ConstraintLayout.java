package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import okhttp3.internal.http2.Http2Connection;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    private static final boolean DEBUG = false;
    private static final boolean DEBUG_DRAW_CONSTRAINTS = false;
    public static final int DESIGN_INFO_ID = 0;
    private static final boolean MEASURE = false;
    private static final boolean OPTIMIZE_HEIGHT_CHANGE = false;
    private static final String TAG = "ConstraintLayout";
    private static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final String VERSION = "ConstraintLayout-2.1.4";
    private static r sSharedValues;
    SparseArray<View> mChildrenByIds;
    private ArrayList<ConstraintHelper> mConstraintHelpers;
    protected g mConstraintLayoutSpec;
    private n mConstraintSet;
    private int mConstraintSetId;
    private p mConstraintsChangedListener;
    private HashMap<String, Integer> mDesignIds;
    protected boolean mDirtyHierarchy;
    private int mLastMeasureHeight;
    int mLastMeasureHeightMode;
    int mLastMeasureHeightSize;
    private int mLastMeasureWidth;
    int mLastMeasureWidthMode;
    int mLastMeasureWidthSize;
    protected p.f mLayoutWidget;
    private int mMaxHeight;
    private int mMaxWidth;
    d mMeasurer;
    private n.d mMetrics;
    private int mMinHeight;
    private int mMinWidth;
    private int mOnMeasureHeightMeasureSpec;
    private int mOnMeasureWidthMeasureSpec;
    private int mOptimizationLevel;
    private SparseArray<p.e> mTempMapIdToWidget;

    public ConstraintLayout(Context context) {
        super(context);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new p.f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = TarConstants.MAGIC_OFFSET;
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
        this.mMeasurer = new d(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        d(null, 0);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static r getSharedValues() {
        if (sSharedValues == null) {
            r rVar = new r();
            new SparseIntArray();
            rVar.f1224a = new HashMap();
            sSharedValues = rVar;
        }
        return sSharedValues;
    }

    /* JADX WARN: Code duplicated, block: B:164:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:49:0x0104  */
    /* JADX WARN: Code duplicated, block: B:56:0x011e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0127  */
    /* JADX WARN: Code duplicated, block: B:59:0x0135  */
    /* JADX WARN: Code duplicated, block: B:61:0x013b  */
    /* JADX WARN: Code duplicated, block: B:68:0x015e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0167  */
    /* JADX WARN: Code duplicated, block: B:73:0x0174  */
    /* JADX WARN: Code duplicated, block: B:75:0x0179  */
    /* JADX WARN: Code duplicated, block: B:80:0x0191  */
    /* JADX WARN: Code duplicated, block: B:82:0x019f  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:85:0x01af  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:93:0x01cc  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:164:0x02e4 -> B:165:0x02e5). Please report as a decompilation issue!!! */
    public void applyConstraintsFromLayoutParams(boolean z10, View view, p.e eVar, c cVar, SparseArray<p.e> sparseArray) {
        ConstraintLayout constraintLayout;
        int i7;
        int i10;
        float f2;
        p.e eVar2;
        int i11;
        int i12;
        int i13;
        p.e eVar3;
        int i14;
        int i15;
        int i16;
        int i17;
        p.e eVar4;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        p.e eVar5;
        int i23;
        int i24;
        c cVar2;
        int i25;
        int i26;
        p.e eVar6;
        int i27;
        float f10;
        p.e eVar7;
        p.e eVar8;
        p.e eVar9;
        int i28;
        float fAbs;
        int i29;
        float f11;
        p.e eVar10 = eVar;
        cVar.validate();
        cVar.helped = false;
        eVar10.f8036i0 = view.getVisibility();
        if (cVar.isInPlaceholder) {
            eVar10.F = true;
            eVar10.f8036i0 = 8;
        }
        eVar10.f8034h0 = view;
        if (view instanceof ConstraintHelper) {
            constraintLayout = this;
            ((ConstraintHelper) view).m(eVar10, constraintLayout.mLayoutWidget.f8069z0);
        } else {
            constraintLayout = this;
        }
        int i30 = -1;
        if (cVar.isGuideline) {
            p.i iVar = (p.i) eVar10;
            int i31 = cVar.resolvedGuideBegin;
            int i32 = cVar.resolvedGuideEnd;
            float f12 = cVar.resolvedGuidePercent;
            if (f12 != -1.0f) {
                if (f12 > -1.0f) {
                    iVar.f8091u0 = f12;
                    iVar.f8092v0 = -1;
                    iVar.f8093w0 = -1;
                    return;
                }
                return;
            }
            if (i31 != -1) {
                if (i31 > -1) {
                    iVar.f8091u0 = -1.0f;
                    iVar.f8092v0 = i31;
                    iVar.f8093w0 = -1;
                    return;
                }
                return;
            }
            if (i32 == -1 || i32 <= -1) {
                return;
            }
            iVar.f8091u0 = -1.0f;
            iVar.f8092v0 = -1;
            iVar.f8093w0 = i32;
            return;
        }
        int i33 = cVar.resolvedLeftToLeft;
        int i34 = cVar.resolvedLeftToRight;
        int i35 = cVar.resolvedRightToLeft;
        int i36 = cVar.resolvedRightToRight;
        int i37 = cVar.resolveGoneLeftMargin;
        int i38 = cVar.resolveGoneRightMargin;
        float f13 = cVar.resolvedHorizontalBias;
        int i39 = cVar.circleConstraint;
        if (i39 != -1) {
            p.e eVar11 = sparseArray.get(i39);
            if (eVar11 != null) {
                float f14 = cVar.circleAngle;
                f11 = 0.0f;
                eVar.w(7, eVar11, 7, cVar.circleRadius, 0);
                eVar10 = eVar;
                eVar10.D = f14;
            } else {
                f11 = 0.0f;
            }
            eVar6 = eVar10;
            cVar2 = cVar;
            i7 = 1;
            f2 = f11;
            i14 = 4;
            i13 = 2;
            i27 = 5;
            i21 = 3;
        } else {
            if (i33 != -1) {
                p.e eVar12 = sparseArray.get(i33);
                if (eVar12 != null) {
                    i7 = 1;
                    f2 = 0.0f;
                    i10 = 2;
                    eVar10.w(2, eVar12, 2, ((ViewGroup.MarginLayoutParams) cVar).leftMargin, i37);
                } else {
                    i7 = 1;
                    i10 = 2;
                    f2 = 0.0f;
                }
            } else {
                i7 = 1;
                i10 = 2;
                f2 = 0.0f;
                if (i34 != -1 && (eVar2 = sparseArray.get(i34)) != null) {
                    eVar.w(2, eVar2, 4, ((ViewGroup.MarginLayoutParams) cVar).leftMargin, i37);
                    i11 = 2;
                    i12 = 4;
                }
                if (i35 != -1) {
                    eVar9 = sparseArray.get(i35);
                    if (eVar9 != null) {
                        eVar.w(i12, eVar9, i11, ((ViewGroup.MarginLayoutParams) cVar).rightMargin, i38);
                    }
                    i13 = i11;
                } else {
                    i13 = i11;
                    if (i36 != -1 && (eVar3 = sparseArray.get(i36)) != null) {
                        eVar.w(i12, eVar3, i12, ((ViewGroup.MarginLayoutParams) cVar).rightMargin, i38);
                    }
                }
                i14 = i12;
                i15 = cVar.topToTop;
                if (i15 != -1) {
                    eVar8 = sparseArray.get(i15);
                    if (eVar8 != null) {
                        i16 = 3;
                        eVar.w(3, eVar8, 3, ((ViewGroup.MarginLayoutParams) cVar).topMargin, cVar.goneTopMargin);
                    } else {
                        i16 = 3;
                    }
                } else {
                    i16 = 3;
                    i17 = cVar.topToBottom;
                    if (i17 == -1 && (eVar4 = sparseArray.get(i17)) != null) {
                        eVar.w(3, eVar4, 5, ((ViewGroup.MarginLayoutParams) cVar).topMargin, cVar.goneTopMargin);
                        i18 = 3;
                        i19 = 5;
                    }
                    i20 = cVar.bottomToTop;
                    if (i20 != -1) {
                        eVar7 = sparseArray.get(i20);
                        if (eVar7 != null) {
                            eVar.w(i19, eVar7, i18, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin, cVar.goneBottomMargin);
                        }
                        i21 = i18;
                    } else {
                        i21 = i18;
                        i22 = cVar.bottomToBottom;
                        if (i22 != -1 && (eVar5 = sparseArray.get(i22)) != null) {
                            eVar.w(i19, eVar5, i19, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin, cVar.goneBottomMargin);
                        }
                    }
                    i23 = i19;
                    i24 = cVar.baselineToBaseline;
                    if (i24 != -1) {
                        cVar2 = cVar;
                        constraintLayout.e(eVar, cVar2, sparseArray, i24, 6);
                    } else {
                        cVar2 = cVar;
                        i25 = cVar2.baselineToTop;
                        if (i25 != -1) {
                            e(eVar, cVar2, sparseArray, i25, i21);
                        } else {
                            i26 = cVar2.baselineToBottom;
                            if (i26 != -1) {
                                e(eVar, cVar2, sparseArray, i26, i23);
                                eVar6 = eVar;
                                i27 = i23;
                            }
                            if (f13 >= f2) {
                                eVar6.f8030f0 = f13;
                            }
                            f10 = cVar2.verticalBias;
                            if (f10 >= f2) {
                                eVar6.f8032g0 = f10;
                            }
                        }
                    }
                    eVar6 = eVar;
                    i27 = i23;
                    if (f13 >= f2) {
                        eVar6.f8030f0 = f13;
                    }
                    f10 = cVar2.verticalBias;
                    if (f10 >= f2) {
                        eVar6.f8032g0 = f10;
                    }
                }
                i18 = i16;
                i19 = 5;
                i20 = cVar.bottomToTop;
                if (i20 != -1) {
                    eVar7 = sparseArray.get(i20);
                    if (eVar7 != null) {
                        eVar.w(i19, eVar7, i18, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin, cVar.goneBottomMargin);
                    }
                    i21 = i18;
                } else {
                    i21 = i18;
                    i22 = cVar.bottomToBottom;
                    if (i22 != -1) {
                        eVar.w(i19, eVar5, i19, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin, cVar.goneBottomMargin);
                    }
                }
                i23 = i19;
                i24 = cVar.baselineToBaseline;
                if (i24 != -1) {
                    cVar2 = cVar;
                    constraintLayout.e(eVar, cVar2, sparseArray, i24, 6);
                } else {
                    cVar2 = cVar;
                    i25 = cVar2.baselineToTop;
                    if (i25 != -1) {
                        e(eVar, cVar2, sparseArray, i25, i21);
                    } else {
                        i26 = cVar2.baselineToBottom;
                        if (i26 != -1) {
                            e(eVar, cVar2, sparseArray, i26, i23);
                            eVar6 = eVar;
                            i27 = i23;
                        }
                        if (f13 >= f2) {
                            eVar6.f8030f0 = f13;
                        }
                        f10 = cVar2.verticalBias;
                        if (f10 >= f2) {
                            eVar6.f8032g0 = f10;
                        }
                    }
                }
                eVar6 = eVar;
                i27 = i23;
                if (f13 >= f2) {
                    eVar6.f8030f0 = f13;
                }
                f10 = cVar2.verticalBias;
                if (f10 >= f2) {
                    eVar6.f8032g0 = f10;
                }
            }
            i11 = i10;
            i12 = 4;
            if (i35 != -1) {
                eVar9 = sparseArray.get(i35);
                if (eVar9 != null) {
                    eVar.w(i12, eVar9, i11, ((ViewGroup.MarginLayoutParams) cVar).rightMargin, i38);
                }
                i13 = i11;
            } else {
                i13 = i11;
                if (i36 != -1) {
                    eVar.w(i12, eVar3, i12, ((ViewGroup.MarginLayoutParams) cVar).rightMargin, i38);
                }
            }
            i14 = i12;
            i15 = cVar.topToTop;
            if (i15 != -1) {
                eVar8 = sparseArray.get(i15);
                if (eVar8 != null) {
                    i16 = 3;
                    eVar.w(3, eVar8, 3, ((ViewGroup.MarginLayoutParams) cVar).topMargin, cVar.goneTopMargin);
                } else {
                    i16 = 3;
                }
            } else {
                i16 = 3;
                i17 = cVar.topToBottom;
                if (i17 == -1) {
                }
                i20 = cVar.bottomToTop;
                if (i20 != -1) {
                    eVar7 = sparseArray.get(i20);
                    if (eVar7 != null) {
                        eVar.w(i19, eVar7, i18, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin, cVar.goneBottomMargin);
                    }
                    i21 = i18;
                } else {
                    i21 = i18;
                    i22 = cVar.bottomToBottom;
                    if (i22 != -1) {
                        eVar.w(i19, eVar5, i19, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin, cVar.goneBottomMargin);
                    }
                }
                i23 = i19;
                i24 = cVar.baselineToBaseline;
                if (i24 != -1) {
                    cVar2 = cVar;
                    constraintLayout.e(eVar, cVar2, sparseArray, i24, 6);
                } else {
                    cVar2 = cVar;
                    i25 = cVar2.baselineToTop;
                    if (i25 != -1) {
                        e(eVar, cVar2, sparseArray, i25, i21);
                    } else {
                        i26 = cVar2.baselineToBottom;
                        if (i26 != -1) {
                            e(eVar, cVar2, sparseArray, i26, i23);
                            eVar6 = eVar;
                            i27 = i23;
                        }
                        if (f13 >= f2) {
                            eVar6.f8030f0 = f13;
                        }
                        f10 = cVar2.verticalBias;
                        if (f10 >= f2) {
                            eVar6.f8032g0 = f10;
                        }
                    }
                }
                eVar6 = eVar;
                i27 = i23;
                if (f13 >= f2) {
                    eVar6.f8030f0 = f13;
                }
                f10 = cVar2.verticalBias;
                if (f10 >= f2) {
                    eVar6.f8032g0 = f10;
                }
            }
            i18 = i16;
            i19 = 5;
            i20 = cVar.bottomToTop;
            if (i20 != -1) {
                eVar7 = sparseArray.get(i20);
                if (eVar7 != null) {
                    eVar.w(i19, eVar7, i18, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin, cVar.goneBottomMargin);
                }
                i21 = i18;
            } else {
                i21 = i18;
                i22 = cVar.bottomToBottom;
                if (i22 != -1) {
                    eVar.w(i19, eVar5, i19, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin, cVar.goneBottomMargin);
                }
            }
            i23 = i19;
            i24 = cVar.baselineToBaseline;
            if (i24 != -1) {
                cVar2 = cVar;
                constraintLayout.e(eVar, cVar2, sparseArray, i24, 6);
            } else {
                cVar2 = cVar;
                i25 = cVar2.baselineToTop;
                if (i25 != -1) {
                    e(eVar, cVar2, sparseArray, i25, i21);
                } else {
                    i26 = cVar2.baselineToBottom;
                    if (i26 != -1) {
                        e(eVar, cVar2, sparseArray, i26, i23);
                        eVar6 = eVar;
                        i27 = i23;
                    }
                    if (f13 >= f2) {
                        eVar6.f8030f0 = f13;
                    }
                    f10 = cVar2.verticalBias;
                    if (f10 >= f2) {
                        eVar6.f8032g0 = f10;
                    }
                }
            }
            eVar6 = eVar;
            i27 = i23;
            if (f13 >= f2) {
                eVar6.f8030f0 = f13;
            }
            f10 = cVar2.verticalBias;
            if (f10 >= f2) {
                eVar6.f8032g0 = f10;
            }
        }
        if (z10 && ((i29 = cVar2.editorAbsoluteX) != -1 || cVar2.editorAbsoluteY != -1)) {
            int i40 = cVar2.editorAbsoluteY;
            eVar6.f8022a0 = i29;
            eVar6.f8024b0 = i40;
        }
        boolean z11 = cVar2.horizontalDimensionFixed;
        p.d dVar = p.d.f8018b;
        p.d dVar2 = p.d.f8017a;
        p.d dVar3 = p.d.d;
        p.d dVar4 = p.d.f8019c;
        if (z11) {
            eVar6.N(dVar2);
            eVar6.P(((ViewGroup.MarginLayoutParams) cVar2).width);
            if (((ViewGroup.MarginLayoutParams) cVar2).width == -2) {
                eVar6.N(dVar);
            }
        } else if (((ViewGroup.MarginLayoutParams) cVar2).width == -1) {
            if (cVar2.constrainedWidth) {
                eVar6.N(dVar4);
            } else {
                eVar6.N(dVar3);
            }
            eVar6.j(i13).f8014g = ((ViewGroup.MarginLayoutParams) cVar2).leftMargin;
            eVar6.j(i14).f8014g = ((ViewGroup.MarginLayoutParams) cVar2).rightMargin;
        } else {
            eVar6.N(dVar4);
            eVar6.P(0);
        }
        if (cVar2.verticalDimensionFixed) {
            eVar6.O(dVar2);
            eVar6.M(((ViewGroup.MarginLayoutParams) cVar2).height);
            if (((ViewGroup.MarginLayoutParams) cVar2).height == -2) {
                eVar6.O(dVar);
            }
        } else if (((ViewGroup.MarginLayoutParams) cVar2).height == -1) {
            if (cVar2.constrainedHeight) {
                eVar6.O(dVar4);
            } else {
                eVar6.O(dVar3);
            }
            eVar6.j(i21).f8014g = ((ViewGroup.MarginLayoutParams) cVar2).topMargin;
            eVar6.j(i27).f8014g = ((ViewGroup.MarginLayoutParams) cVar2).bottomMargin;
        } else {
            eVar6.O(dVar4);
            eVar6.M(0);
        }
        String str = cVar2.dimensionRatio;
        if (str == null || str.length() == 0) {
            eVar6.Y = f2;
        } else {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                i28 = 0;
            } else {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    i30 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i30 = i7;
                }
                i28 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i28);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    } else {
                        fAbs = f2;
                    }
                } else {
                    String strSubstring3 = str.substring(i28, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                        fAbs = f2;
                    } else {
                        float f15 = Float.parseFloat(strSubstring3);
                        float f16 = Float.parseFloat(strSubstring4);
                        if (f15 <= f2 || f16 <= f2) {
                            fAbs = f2;
                        } else {
                            fAbs = i30 == i7 ? Math.abs(f16 / f15) : Math.abs(f15 / f16);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
            if (fAbs > f2) {
                eVar6.Y = fAbs;
                eVar6.Z = i30;
            }
        }
        float f17 = cVar2.horizontalWeight;
        float[] fArr = eVar6.f8045n0;
        fArr[0] = f17;
        fArr[1] = cVar2.verticalWeight;
        eVar6.f8041l0 = cVar2.horizontalChainStyle;
        eVar6.f8043m0 = cVar2.verticalChainStyle;
        int i41 = cVar2.wrapBehaviorInParent;
        if (i41 >= 0 && i41 <= 3) {
            eVar6.f8050q = i41;
        }
        int i42 = cVar2.matchConstraintDefaultWidth;
        int i43 = cVar2.matchConstraintMinWidth;
        int i44 = cVar2.matchConstraintMaxWidth;
        float f18 = cVar2.matchConstraintPercentWidth;
        eVar6.f8052r = i42;
        eVar6.f8058u = i43;
        if (i44 == Integer.MAX_VALUE) {
            i44 = 0;
        }
        eVar6.f8059v = i44;
        eVar6.f8060w = f18;
        if (f18 > f2 && f18 < 1.0f && i42 == 0) {
            eVar6.f8052r = 2;
        }
        int i45 = cVar2.matchConstraintDefaultHeight;
        int i46 = cVar2.matchConstraintMinHeight;
        int i47 = cVar2.matchConstraintMaxHeight;
        float f19 = cVar2.matchConstraintPercentHeight;
        eVar6.f8054s = i45;
        eVar6.f8061x = i46;
        eVar6.f8062y = i47 != Integer.MAX_VALUE ? i47 : 0;
        eVar6.f8063z = f19;
        if (f19 <= f2 || f19 >= 1.0f || i45 != 0) {
            return;
        }
        eVar6.f8054s = 2;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    public final void d(AttributeSet attributeSet, int i7) {
        p.f fVar = this.mLayoutWidget;
        fVar.f8034h0 = this;
        d dVar = this.mMeasurer;
        fVar.f8068y0 = dVar;
        fVar.f8066w0.f8325f = dVar;
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout, i7, 0);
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
                        n nVar = new n();
                        this.mConstraintSet = nVar;
                        nVar.j(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        p.f fVar2 = this.mLayoutWidget;
        fVar2.H0 = this.mOptimizationLevel;
        n.c.f7177p = fVar2.X(512);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<ConstraintHelper> arrayList = this.mConstraintHelpers;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i7 = 0; i7 < size; i7++) {
                this.mConstraintHelpers.get(i7).o(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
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
                        float f2 = i14;
                        float f10 = i15;
                        float f11 = i14 + ((int) ((i13 / 1080.0f) * width));
                        canvas.drawLine(f2, f10, f11, f10, paint);
                        float f12 = i15 + i16;
                        canvas.drawLine(f11, f10, f11, f12, paint);
                        canvas.drawLine(f11, f12, f2, f12, paint);
                        canvas.drawLine(f2, f12, f2, f10, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f2, f10, f11, f12, paint);
                        canvas.drawLine(f2, f12, f11, f10, paint);
                    }
                }
            }
        }
    }

    public final void e(p.e eVar, c cVar, SparseArray sparseArray, int i7, int i10) {
        View view = this.mChildrenByIds.get(i7);
        p.e eVar2 = (p.e) sparseArray.get(i7);
        if (eVar2 == null || view == null || !(view.getLayoutParams() instanceof c)) {
            return;
        }
        cVar.needsBaseline = true;
        if (i10 == 6) {
            c cVar2 = (c) view.getLayoutParams();
            cVar2.needsBaseline = true;
            cVar2.widget.E = true;
        }
        eVar.j(6).b(eVar2.j(i10), cVar.baselineMargin, cVar.goneBaselineMargin, true);
        eVar.E = true;
        eVar.j(3).j();
        eVar.j(5).j();
    }

    public void fillMetrics(n.d dVar) {
        this.mLayoutWidget.A0.getClass();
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

    public Object getDesignInformation(int i7, Object obj) {
        if (i7 != 0 || !(obj instanceof String)) {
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
        return this.mLayoutWidget.H0;
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        if (this.mLayoutWidget.j == null) {
            int id2 = getId();
            if (id2 != -1) {
                this.mLayoutWidget.j = getContext().getResources().getResourceEntryName(id2);
            } else {
                this.mLayoutWidget.j = "parent";
            }
        }
        p.f fVar = this.mLayoutWidget;
        if (fVar.f8039k0 == null) {
            fVar.f8039k0 = fVar.j;
            Log.v(TAG, " setDebugName " + this.mLayoutWidget.f8039k0);
        }
        ArrayList arrayList = this.mLayoutWidget.f8064u0;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            p.e eVar = (p.e) obj;
            View view = eVar.f8034h0;
            if (view != null) {
                if (eVar.j == null && (id = view.getId()) != -1) {
                    eVar.j = getContext().getResources().getResourceEntryName(id);
                }
                if (eVar.f8039k0 == null) {
                    eVar.f8039k0 = eVar.j;
                    Log.v(TAG, " setDebugName " + eVar.f8039k0);
                }
            }
        }
        this.mLayoutWidget.o(sb);
        return sb.toString();
    }

    public View getViewById(int i7) {
        return this.mChildrenByIds.get(i7);
    }

    public final p.e getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof c) {
            return ((c) view.getLayoutParams()).widget;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof c) {
            return ((c) view.getLayoutParams()).widget;
        }
        return null;
    }

    public boolean isRtl() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    public void loadLayoutDescription(int i7) {
        if (i7 == 0) {
            this.mConstraintLayoutSpec = null;
            return;
        }
        try {
            this.mConstraintLayoutSpec = new g(getContext(), this, i7);
        } catch (Resources.NotFoundException unused) {
            this.mConstraintLayoutSpec = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            c cVar = (c) childAt.getLayoutParams();
            p.e eVar = cVar.widget;
            if ((childAt.getVisibility() != 8 || cVar.isGuideline || cVar.isHelper || cVar.isVirtualGroup || zIsInEditMode) && !cVar.isInPlaceholder) {
                int iS = eVar.s();
                int iT = eVar.t();
                int iR = eVar.r() + iS;
                int iL = eVar.l() + iT;
                childAt.layout(iS, iT, iR, iL);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iS, iT, iR, iL);
                }
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i14 = 0; i14 < size; i14++) {
                this.mConstraintHelpers.get(i14).n();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i7, int i10) {
        boolean z10;
        p.e eVar;
        if (this.mOnMeasureWidthMeasureSpec == i7) {
            int i11 = this.mOnMeasureHeightMeasureSpec;
        }
        int i12 = 0;
        if (!this.mDirtyHierarchy) {
            int childCount = getChildCount();
            for (int i13 = 0; i13 < childCount; i13++) {
                if (getChildAt(i13).isLayoutRequested()) {
                    this.mDirtyHierarchy = true;
                    break;
                }
            }
        }
        this.mOnMeasureWidthMeasureSpec = i7;
        this.mOnMeasureHeightMeasureSpec = i10;
        this.mLayoutWidget.f8069z0 = isRtl();
        if (this.mDirtyHierarchy) {
            this.mDirtyHierarchy = false;
            int childCount2 = getChildCount();
            int i14 = 0;
            while (true) {
                if (i14 >= childCount2) {
                    z10 = false;
                    break;
                } else {
                    if (getChildAt(i14).isLayoutRequested()) {
                        z10 = true;
                        break;
                    }
                    i14++;
                }
            }
            if (z10) {
                boolean zIsInEditMode = isInEditMode();
                int childCount3 = getChildCount();
                for (int i15 = 0; i15 < childCount3; i15++) {
                    p.e viewWidget = getViewWidget(getChildAt(i15));
                    if (viewWidget != null) {
                        viewWidget.D();
                    }
                }
                Object obj = null;
                if (zIsInEditMode) {
                    for (int i16 = 0; i16 < childCount3; i16++) {
                        View childAt = getChildAt(i16);
                        try {
                            String resourceName = getResources().getResourceName(childAt.getId());
                            setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                            int iIndexOf = resourceName.indexOf(47);
                            if (iIndexOf != -1) {
                                resourceName = resourceName.substring(iIndexOf + 1);
                            }
                            int id = childAt.getId();
                            if (id == 0) {
                                eVar = this.mLayoutWidget;
                            } else {
                                View viewFindViewById = this.mChildrenByIds.get(id);
                                if (viewFindViewById == null && (viewFindViewById = findViewById(id)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
                                    onViewAdded(viewFindViewById);
                                }
                                eVar = viewFindViewById == this ? this.mLayoutWidget : viewFindViewById == null ? null : ((c) viewFindViewById.getLayoutParams()).widget;
                            }
                            eVar.f8039k0 = resourceName;
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                }
                if (this.mConstraintSetId != -1) {
                    for (int i17 = 0; i17 < childCount3; i17++) {
                        View childAt2 = getChildAt(i17);
                        if (childAt2.getId() == this.mConstraintSetId && (childAt2 instanceof Constraints)) {
                            this.mConstraintSet = ((Constraints) childAt2).getConstraintSet();
                        }
                    }
                }
                n nVar = this.mConstraintSet;
                if (nVar != null) {
                    nVar.c(this);
                }
                this.mLayoutWidget.f8064u0.clear();
                int size = this.mConstraintHelpers.size();
                if (size > 0) {
                    int i18 = 0;
                    while (i18 < size) {
                        ConstraintHelper constraintHelper = this.mConstraintHelpers.get(i18);
                        if (constraintHelper.isInEditMode()) {
                            constraintHelper.setIds(constraintHelper.f1079e);
                        }
                        p.j jVar = constraintHelper.d;
                        if (jVar != null) {
                            jVar.f8098v0 = i12;
                            Arrays.fill(jVar.f8097u0, obj);
                            for (int i19 = i12; i19 < constraintHelper.f1077b; i19++) {
                                int i20 = constraintHelper.f1076a[i19];
                                View viewById = getViewById(i20);
                                if (viewById == null) {
                                    Integer numValueOf = Integer.valueOf(i20);
                                    HashMap map = constraintHelper.f1082h;
                                    String str = (String) map.get(numValueOf);
                                    int iH = constraintHelper.h(this, str);
                                    if (iH != 0) {
                                        constraintHelper.f1076a[i19] = iH;
                                        map.put(Integer.valueOf(iH), str);
                                        viewById = getViewById(iH);
                                    }
                                }
                                if (viewById != null) {
                                    constraintHelper.d.S(getViewWidget(viewById));
                                }
                            }
                            constraintHelper.d.U();
                        }
                        i18++;
                        i12 = 0;
                        obj = null;
                    }
                }
                for (int i21 = 0; i21 < childCount3; i21++) {
                    View childAt3 = getChildAt(i21);
                    if (childAt3 instanceof Placeholder) {
                        Placeholder placeholder = (Placeholder) childAt3;
                        if (placeholder.f1085a == -1 && !placeholder.isInEditMode()) {
                            placeholder.setVisibility(placeholder.f1087c);
                        }
                        View viewFindViewById2 = findViewById(placeholder.f1085a);
                        placeholder.f1086b = viewFindViewById2;
                        if (viewFindViewById2 != null) {
                            ((c) viewFindViewById2.getLayoutParams()).isInPlaceholder = true;
                            placeholder.f1086b.setVisibility(0);
                            placeholder.setVisibility(0);
                        }
                    }
                }
                this.mTempMapIdToWidget.clear();
                this.mTempMapIdToWidget.put(0, this.mLayoutWidget);
                this.mTempMapIdToWidget.put(getId(), this.mLayoutWidget);
                for (int i22 = 0; i22 < childCount3; i22++) {
                    View childAt4 = getChildAt(i22);
                    this.mTempMapIdToWidget.put(childAt4.getId(), getViewWidget(childAt4));
                }
                for (int i23 = 0; i23 < childCount3; i23++) {
                    View childAt5 = getChildAt(i23);
                    p.e viewWidget2 = getViewWidget(childAt5);
                    if (viewWidget2 != null) {
                        c cVar = (c) childAt5.getLayoutParams();
                        p.f fVar = this.mLayoutWidget;
                        fVar.f8064u0.add(viewWidget2);
                        p.e eVar2 = viewWidget2.V;
                        if (eVar2 != null) {
                            ((p.f) eVar2).f8064u0.remove(viewWidget2);
                            viewWidget2.D();
                        }
                        viewWidget2.V = fVar;
                        applyConstraintsFromLayoutParams(zIsInEditMode, childAt5, viewWidget2, cVar, this.mTempMapIdToWidget);
                    }
                }
            }
            if (z10) {
                p.f fVar2 = this.mLayoutWidget;
                fVar2.f8065v0.I(fVar2);
            }
        }
        resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, i7, i10);
        int iR = this.mLayoutWidget.r();
        int iL = this.mLayoutWidget.l();
        p.f fVar3 = this.mLayoutWidget;
        resolveMeasuredDimension(i7, i10, iR, iL, fVar3.I0, fVar3.J0);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        p.e viewWidget = getViewWidget(view);
        if ((view instanceof Guideline) && !(viewWidget instanceof p.i)) {
            c cVar = (c) view.getLayoutParams();
            p.i iVar = new p.i();
            cVar.widget = iVar;
            cVar.isGuideline = true;
            iVar.T(cVar.orientation);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.q();
            ((c) view.getLayoutParams()).isHelper = true;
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
        p.e viewWidget = getViewWidget(view);
        this.mLayoutWidget.f8064u0.remove(viewWidget);
        viewWidget.D();
        this.mConstraintHelpers.remove(view);
        this.mDirtyHierarchy = true;
    }

    public void parseLayoutDescription(int i7) {
        this.mConstraintLayoutSpec = new g(getContext(), this, i7);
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

    public void resolveMeasuredDimension(int i7, int i10, int i11, int i12, boolean z10, boolean z11) {
        d dVar = this.mMeasurer;
        int i13 = dVar.f1103e;
        int iResolveSizeAndState = View.resolveSizeAndState(i11 + dVar.d, i7, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i12 + i13, i10, 0) & 16777215;
        int iMin = Math.min(this.mMaxWidth, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.mMaxHeight, iResolveSizeAndState2);
        if (z10) {
            iMin |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        }
        if (z11) {
            iMin2 |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        }
        setMeasuredDimension(iMin, iMin2);
        this.mLastMeasureWidth = iMin;
        this.mLastMeasureHeight = iMin2;
    }

    /* JADX WARN: Code duplicated, block: B:149:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:151:0x0308  */
    /* JADX WARN: Code duplicated, block: B:153:0x0311 A[LOOP:11: B:152:0x030f->B:153:0x0311, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:155:0x035e  */
    /* JADX WARN: Code duplicated, block: B:158:0x037a  */
    /* JADX WARN: Code duplicated, block: B:159:0x0380  */
    /* JADX WARN: Code duplicated, block: B:161:0x0384  */
    /* JADX WARN: Code duplicated, block: B:163:0x038e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x0390  */
    /* JADX WARN: Code duplicated, block: B:165:0x0392  */
    /* JADX WARN: Code duplicated, block: B:167:0x0395  */
    /* JADX WARN: Code duplicated, block: B:168:0x0397  */
    /* JADX WARN: Code duplicated, block: B:16:0x0098  */
    /* JADX WARN: Code duplicated, block: B:170:0x039c  */
    /* JADX WARN: Code duplicated, block: B:178:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:180:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:19:0x009f  */
    /* JADX WARN: Code duplicated, block: B:207:0x040b  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:234:0x0444  */
    /* JADX WARN: Code duplicated, block: B:238:0x0455  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:240:0x045d  */
    /* JADX WARN: Code duplicated, block: B:243:0x0464  */
    /* JADX WARN: Code duplicated, block: B:245:0x047f  */
    /* JADX WARN: Code duplicated, block: B:248:0x048f  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:253:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:255:0x04ae A[LOOP:5: B:254:0x04ac->B:255:0x04ae, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:258:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:260:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:262:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:264:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:267:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:268:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:271:0x0503  */
    /* JADX WARN: Code duplicated, block: B:273:0x050f  */
    /* JADX WARN: Code duplicated, block: B:274:0x0517  */
    /* JADX WARN: Code duplicated, block: B:276:0x0538  */
    /* JADX WARN: Code duplicated, block: B:27:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:283:0x055f  */
    /* JADX WARN: Code duplicated, block: B:289:0x0584  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:295:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:297:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:309:0x05c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:317:0x05da  */
    /* JADX WARN: Code duplicated, block: B:320:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:323:0x0605  */
    /* JADX WARN: Code duplicated, block: B:325:0x060a  */
    /* JADX WARN: Code duplicated, block: B:328:0x062a  */
    /* JADX WARN: Code duplicated, block: B:330:0x062e  */
    /* JADX WARN: Code duplicated, block: B:332:0x0631  */
    /* JADX WARN: Code duplicated, block: B:334:0x0636  */
    /* JADX WARN: Code duplicated, block: B:337:0x0655  */
    /* JADX WARN: Code duplicated, block: B:339:0x0659  */
    /* JADX WARN: Code duplicated, block: B:342:0x065e  */
    /* JADX WARN: Code duplicated, block: B:345:0x0664  */
    /* JADX WARN: Code duplicated, block: B:349:0x0677 A[LOOP:7: B:293:0x059e->B:349:0x0677, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:352:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:380:0x0448 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:383:0x049e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:384:0x049e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:390:0x0683 A[EDGE_INSN: B:390:0x0683->B:350:0x0683 BREAK  A[LOOP:7: B:293:0x059e->B:349:0x0677], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0100 A[PHI: r6 r7
      0x0100: PHI (r6v3 int) = (r6v2 int), (r6v59 int) binds: [B:18:0x009d, B:352:0x0100] A[DONT_GENERATE, DONT_INLINE]
      0x0100: PHI (r7v1 int) = (r7v0 int), (r7v53 int) binds: [B:18:0x009d, B:352:0x0100] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x011c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0142  */
    /* JADX WARN: Multi-variable type inference failed */
    public void resolveSystem(p.f fVar, int i7, int i10, int i11) {
        int i12;
        int i13;
        t8.a aVar;
        d dVar;
        int size;
        int iR;
        int iL;
        boolean zC;
        int i14;
        p.d dVar2;
        int i15;
        int i16;
        int i17;
        int i18;
        p.d dVar3;
        p.d dVar4;
        d dVar5;
        int i19;
        boolean zU;
        int i20;
        ArrayList arrayList;
        int size2;
        int i21;
        p.d[] dVarArr;
        boolean z10;
        boolean z11;
        int iMax;
        int iMax2;
        int i22;
        boolean z12;
        boolean z13;
        d dVar6;
        boolean z14;
        int i23;
        boolean z15;
        int i24;
        ArrayList arrayList2;
        int i25;
        p.e eVar;
        int iR2;
        int iL2;
        ArrayList arrayList3;
        int i26;
        int iR3;
        boolean z16;
        int iL3;
        p.e eVar2;
        int iR4;
        int iL4;
        boolean z17;
        d dVar7;
        boolean z18;
        int iR5;
        boolean z19;
        int iL5;
        boolean z20;
        int size3;
        d dVar8;
        int i27;
        ConstraintLayout constraintLayout;
        int childCount;
        int i28;
        int size4;
        int i29;
        View childAt;
        Placeholder placeholder;
        c cVar;
        p.e eVar3;
        p.e eVar4;
        p.e eVar5;
        p.e eVar6;
        p.d dVarK;
        p.d dVarK2;
        boolean z21;
        q.k kVar;
        q.m mVar;
        int iMin;
        boolean z22;
        q.e eVar7;
        boolean z23;
        p.f fVar2;
        int i30;
        int i31;
        ArrayList arrayList4;
        int size5;
        int i32;
        boolean z24;
        boolean z25;
        int i33;
        int i34;
        int i35;
        boolean z26;
        int i36;
        p.e eVar8;
        p.d[] dVarArr2;
        int i37;
        int i38;
        int i39;
        int i40;
        int mode = View.MeasureSpec.getMode(i10);
        int size6 = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size7 = View.MeasureSpec.getSize(i11);
        int i41 = 0;
        int iMax3 = Math.max(0, getPaddingTop());
        int iMax4 = Math.max(0, getPaddingBottom());
        int i42 = iMax3 + iMax4;
        int paddingWidth = getPaddingWidth();
        d dVar9 = this.mMeasurer;
        dVar9.f1101b = iMax3;
        dVar9.f1102c = iMax4;
        dVar9.d = paddingWidth;
        dVar9.f1103e = i42;
        dVar9.f1104f = i10;
        dVar9.f1105g = i11;
        int iMax5 = Math.max(0, getPaddingStart());
        int iMax6 = Math.max(0, getPaddingEnd());
        if (iMax5 > 0 || iMax6 > 0) {
            if (!isRtl()) {
            }
            i12 = size6 - paddingWidth;
            i13 = size7 - i42;
            setSelfDimensionBehaviour(fVar, mode, i12, mode2, i13);
            fVar.B0 = iMax6;
            fVar.C0 = iMax3;
            aVar = fVar.f8065v0;
            aVar.getClass();
            dVar = fVar.f8068y0;
            size = fVar.f8064u0.size();
            iR = fVar.r();
            iL = fVar.l();
            zC = p.k.c(i7, 128);
            if (!zC || p.k.c(i7, 64)) {
                i14 = 1;
            } else {
                i14 = 0;
            }
            dVar2 = p.d.f8019c;
            if (i14 != 0) {
                i36 = 0;
                while (true) {
                    if (i36 < size) {
                        i15 = i41;
                        eVar8 = (p.e) fVar.f8064u0.get(i36);
                        i16 = 1;
                        dVarArr2 = eVar8.U;
                        i37 = i14;
                        if (dVarArr2[i15] == dVar2) {
                            i38 = 1;
                        } else {
                            i38 = i15;
                        }
                        if (dVarArr2[1] == dVar2) {
                            i39 = 1;
                        } else {
                            i39 = i15;
                        }
                        if (i38 != 0 || i39 == 0 || eVar8.Y <= 0.0f) {
                            i40 = i15;
                        } else {
                            i40 = 1;
                        }
                        if ((eVar8.y() || i40 == 0) && !((eVar8.z() && i40 != 0) || (eVar8 instanceof p.m) || eVar8.y() || eVar8.z())) {
                            i36++;
                            i14 = i37;
                            i41 = i15;
                        } else {
                            i17 = i15;
                        }
                    } else {
                        i15 = i41;
                        i16 = 1;
                        i17 = i14;
                    }
                }
            } else {
                i15 = i41;
                i16 = 1;
                i17 = i14;
            }
            i18 = i17 & (((mode == 1073741824 || mode2 != 1073741824) && !zC) ? i15 : i16);
            dVar3 = p.d.f8018b;
            dVar4 = p.d.f8017a;
            if (i18 != 0) {
                int iMin2 = Math.min(fVar.C[i15], i12);
                iMin = Math.min(fVar.C[i16], i13);
                if (mode == 1073741824 || fVar.r() == iMin2) {
                    z22 = i16;
                } else {
                    fVar.P(iMin2);
                    boolean z27 = i16;
                    fVar.f8066w0.f8322b = z27;
                    z22 = z27;
                }
                if (mode2 == 1073741824 && fVar.l() != iMin) {
                    fVar.M(iMin);
                    fVar.f8066w0.f8322b = z22;
                }
                eVar7 = fVar.f8066w0;
                if (mode == 1073741824 || mode2 != 1073741824) {
                    i18 = i18;
                    dVar5 = dVar;
                    size = size;
                    i19 = iR;
                    z23 = eVar7.f8322b;
                    fVar2 = eVar7.f8321a;
                    if (z23) {
                        arrayList4 = fVar2.f8064u0;
                        i32 = 0;
                        for (size5 = arrayList4.size(); i32 < size5; size5 = size5) {
                            Object obj = arrayList4.get(i32);
                            i32++;
                            p.e eVar9 = (p.e) obj;
                            eVar9.i();
                            eVar9.f8021a = false;
                            ArrayList arrayList5 = arrayList4;
                            q.k kVar2 = eVar9.d;
                            kVar2.f8353e.j = false;
                            kVar2.f8355g = false;
                            kVar2.n();
                            q.m mVar2 = eVar9.f8027e;
                            mVar2.f8353e.j = false;
                            mVar2.f8355g = false;
                            mVar2.m();
                            arrayList4 = arrayList5;
                        }
                        i30 = 0;
                        fVar2.i();
                        fVar2.f8021a = false;
                        q.k kVar3 = fVar2.d;
                        kVar3.f8353e.j = false;
                        kVar3.f8355g = false;
                        kVar3.n();
                        q.m mVar3 = fVar2.f8027e;
                        mVar3.f8353e.j = false;
                        mVar3.f8355g = false;
                        mVar3.m();
                        eVar7.c();
                    } else {
                        i30 = 0;
                    }
                    eVar7.b(eVar7.d);
                    fVar2.f8022a0 = i30;
                    fVar2.f8024b0 = i30;
                    fVar2.d.f8356h.d(i30);
                    fVar2.f8027e.f8356h.d(i30);
                    i31 = 1073741824;
                    if (mode == 1073741824) {
                        zU = fVar.U(i30, zC);
                        i20 = 1;
                    } else {
                        zU = true;
                        i20 = 0;
                    }
                    if (mode2 == 1073741824) {
                        zU &= fVar.U(1, zC);
                        i20++;
                    }
                } else {
                    boolean z28 = eVar7.f8322b;
                    p.f fVar3 = eVar7.f8321a;
                    if (z28 || eVar7.f8323c) {
                        ArrayList arrayList6 = fVar3.f8064u0;
                        int size8 = arrayList6.size();
                        int i43 = i15;
                        while (i43 < size8) {
                            Object obj2 = arrayList6.get(i43);
                            i43++;
                            ArrayList arrayList7 = arrayList6;
                            p.e eVar10 = (p.e) obj2;
                            eVar10.i();
                            eVar10.f8021a = i15;
                            eVar10.d.n();
                            eVar10.f8027e.m();
                            size8 = size8;
                            arrayList6 = arrayList7;
                            i15 = 0;
                        }
                        fVar3.i();
                        i33 = 0;
                        fVar3.f8021a = false;
                        fVar3.d.n();
                        fVar3.f8027e.m();
                        eVar7.f8323c = false;
                    } else {
                        i33 = i15;
                    }
                    eVar7.b(eVar7.d);
                    fVar3.f8022a0 = i33;
                    fVar3.f8024b0 = i33;
                    p.d dVarK3 = fVar3.k(i33);
                    p.d dVarK4 = fVar3.k(1);
                    if (eVar7.f8322b) {
                        eVar7.c();
                    }
                    int iS = fVar3.s();
                    dVar5 = dVar;
                    int iT = fVar3.t();
                    i19 = iR;
                    fVar3.d.f8356h.d(iS);
                    fVar3.f8027e.f8356h.d(iT);
                    eVar7.g();
                    ArrayList arrayList8 = eVar7.f8324e;
                    if (dVarK3 == dVar3 || dVarK4 == dVar3) {
                        i34 = iS;
                        if (zC) {
                            int size9 = arrayList8.size();
                            i35 = iT;
                            int i44 = 0;
                            while (i44 < size9) {
                                Object obj3 = arrayList8.get(i44);
                                i44++;
                                if (!((q.o) obj3).k()) {
                                    zC = false;
                                    break;
                                }
                            }
                        } else {
                            i35 = iT;
                        }
                        if (zC && dVarK3 == dVar3) {
                            fVar3.N(dVar4);
                            fVar3.P(eVar7.d(fVar3, 0));
                            fVar3.d.f8353e.d(fVar3.r());
                        }
                        if (zC && dVarK4 == dVar3) {
                            fVar3.O(dVar4);
                            fVar3.M(eVar7.d(fVar3, 1));
                            fVar3.f8027e.f8353e.d(fVar3.l());
                        }
                    } else {
                        i34 = iS;
                        i35 = iT;
                    }
                    p.d dVar10 = fVar3.U[0];
                    p.d dVar11 = p.d.d;
                    if (dVar10 == dVar4 || dVar10 == dVar11) {
                        int iR6 = fVar3.r() + i34;
                        fVar3.d.f8357i.d(iR6);
                        fVar3.d.f8353e.d(iR6 - i34);
                        eVar7.g();
                        p.d dVar12 = fVar3.U[1];
                        if (dVar12 == dVar4 || dVar12 == dVar11) {
                            int iL6 = fVar3.l() + i35;
                            fVar3.f8027e.f8357i.d(iL6);
                            fVar3.f8027e.f8353e.d(iL6 - i35);
                        }
                        eVar7.g();
                        z26 = true;
                    } else {
                        z26 = false;
                    }
                    int size10 = arrayList8.size();
                    int i45 = 0;
                    while (i45 < size10) {
                        Object obj4 = arrayList8.get(i45);
                        i45++;
                        q.o oVar = (q.o) obj4;
                        boolean z29 = z26;
                        if (oVar.f8351b != fVar3 || oVar.f8355g) {
                            oVar.e();
                        }
                        z26 = z29;
                    }
                    boolean z30 = z26;
                    int size11 = arrayList8.size();
                    int i46 = 0;
                    while (true) {
                        if (i46 >= size11) {
                            zU = true;
                            break;
                        }
                        Object obj5 = arrayList8.get(i46);
                        i46++;
                        q.o oVar2 = (q.o) obj5;
                        if (z30 || oVar2.f8351b != fVar3) {
                            if (!oVar2.f8356h.j || ((!oVar2.f8357i.j && !(oVar2 instanceof q.i)) || (!oVar2.f8353e.j && !(oVar2 instanceof q.c) && !(oVar2 instanceof q.i)))) {
                                zU = false;
                                break;
                            }
                        }
                    }
                    fVar3.N(dVarK3);
                    fVar3.O(dVarK4);
                    i20 = 2;
                    i31 = 1073741824;
                }
                if (zU) {
                    if (mode == i31) {
                        z24 = true;
                    } else {
                        z24 = false;
                    }
                    if (mode2 == i31) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    fVar.Q(z24, z25);
                }
            } else {
                i18 = i18;
                dVar5 = dVar;
                size = size;
                i19 = iR;
                zU = false;
                i20 = 0;
            }
            if (zU || i20 != 2) {
                int i47 = fVar.H0;
                if (size > 0) {
                    size3 = fVar.f8064u0.size();
                    boolean zX = fVar.X(64);
                    dVar8 = fVar.f8068y0;
                    for (i27 = 0; i27 < size3; i27++) {
                        eVar6 = (p.e) fVar.f8064u0.get(i27);
                        if (!(eVar6 instanceof p.i) && !(eVar6 instanceof p.a) && !eVar6.G && (!zX || (kVar = eVar6.d) == null || (mVar = eVar6.f8027e) == null || !kVar.f8353e.j || !mVar.f8353e.j)) {
                            dVarK = eVar6.k(0);
                            dVarK2 = eVar6.k(1);
                            if (dVarK == dVar2 || eVar6.f8052r == 1 || dVarK2 != dVar2 || eVar6.f8054s == 1) {
                                z21 = false;
                            } else {
                                z21 = true;
                            }
                            if (!z21 && fVar.X(1) && !(eVar6 instanceof p.m)) {
                                if (dVarK == dVar2 && eVar6.f8052r == 0 && dVarK2 != dVar2 && !eVar6.y()) {
                                    z21 = true;
                                }
                                if (dVarK2 == dVar2 && eVar6.f8054s == 0 && dVarK != dVar2 && !eVar6.y()) {
                                    z21 = true;
                                }
                                if ((dVarK != dVar2 || dVarK2 == dVar2) && eVar6.Y > 0.0f) {
                                }
                            }
                            if (z21) {
                                aVar.r(0, dVar8, eVar6);
                            }
                        }
                    }
                    constraintLayout = dVar8.f1100a;
                    childCount = constraintLayout.getChildCount();
                    for (i28 = 0; i28 < childCount; i28++) {
                        childAt = constraintLayout.getChildAt(i28);
                        if (childAt instanceof Placeholder) {
                            placeholder = (Placeholder) childAt;
                            if (placeholder.f1086b == null) {
                                c cVar2 = (c) placeholder.getLayoutParams();
                                cVar = (c) placeholder.f1086b.getLayoutParams();
                                eVar3 = cVar.widget;
                                eVar3.f8036i0 = 0;
                                eVar4 = cVar2.widget;
                                if (eVar4.U[0] != dVar4) {
                                    eVar4.P(eVar3.r());
                                }
                                eVar5 = cVar2.widget;
                                if (eVar5.U[1] != dVar4) {
                                    eVar5.M(cVar.widget.l());
                                }
                                cVar.widget.f8036i0 = 8;
                            }
                        }
                    }
                    size4 = constraintLayout.mConstraintHelpers.size();
                    if (size4 > 0) {
                        for (i29 = 0; i29 < size4; i29++) {
                            ((ConstraintHelper) constraintLayout.mConstraintHelpers.get(i29)).getClass();
                        }
                    }
                }
                aVar.I(fVar);
                arrayList = (ArrayList) aVar.f9424b;
                size2 = arrayList.size();
                i21 = i19;
                if (size > 0) {
                    aVar.F(fVar, 0, i21, iL);
                }
                if (size2 > 0) {
                    dVarArr = fVar.U;
                    if (dVarArr[0] == dVar3) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (dVarArr[1] == dVar3) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    int iR7 = fVar.r();
                    p.f fVar4 = (p.f) aVar.d;
                    iMax = Math.max(iR7, fVar4.d0);
                    iMax2 = Math.max(fVar.l(), fVar4.f8028e0);
                    i22 = 0;
                    z12 = false;
                    while (i22 < size2) {
                        eVar2 = (p.e) arrayList.get(i22);
                        if (eVar2 instanceof p.m) {
                            iR4 = eVar2.r();
                            iL4 = eVar2.l();
                            z17 = z11;
                            dVar7 = dVar5;
                            z18 = z10;
                            boolean zR = z12 | aVar.r(1, dVar7, eVar2);
                            iR5 = eVar2.r();
                            z19 = zR;
                            iL5 = eVar2.l();
                            if (iR5 != iR4) {
                                eVar2.P(iR5);
                                if (z18 && eVar2.s() + eVar2.W > iMax) {
                                    iMax = Math.max(iMax, eVar2.j(4).e() + eVar2.s() + eVar2.W);
                                }
                                z19 = true;
                            }
                            if (iL5 != iL4) {
                                eVar2.M(iL5);
                                if (z17 && eVar2.t() + eVar2.X > iMax2) {
                                    iMax2 = Math.max(iMax2, eVar2.j(5).e() + eVar2.t() + eVar2.X);
                                }
                                z20 = true;
                            } else {
                                z20 = z19;
                            }
                            z12 = z20 | ((p.m) eVar2).C0;
                        } else {
                            z17 = z11;
                            dVar7 = dVar5;
                            z18 = z10;
                        }
                        i22++;
                        z10 = z18;
                        dVar5 = dVar7;
                        z11 = z17;
                    }
                    z13 = z11;
                    dVar6 = dVar5;
                    z14 = z10;
                    i23 = 0;
                    while (i23 < 2) {
                        z15 = z12;
                        i24 = 0;
                        while (i24 < size2) {
                            eVar = (p.e) arrayList.get(i24);
                            if (((eVar instanceof p.j) || (eVar instanceof p.m)) && !(eVar instanceof p.i)) {
                                if (eVar.f8036i0 == 8 && ((i18 == 0 || !eVar.d.f8353e.j || !eVar.f8027e.f8353e.j) && !(eVar instanceof p.m))) {
                                    iR2 = eVar.r();
                                    iL2 = eVar.l();
                                    arrayList3 = arrayList;
                                    int i48 = eVar.f8026c0;
                                    i26 = size2;
                                    boolean zR2 = aVar.r(i23 == 1 ? 2 : 1, dVar6, eVar) | z15;
                                    iR3 = eVar.r();
                                    z16 = zR2;
                                    iL3 = eVar.l();
                                    if (iR3 != iR2) {
                                        eVar.P(iR3);
                                        if (!z14 && eVar.s() + eVar.W > iMax) {
                                            iMax = Math.max(iMax, eVar.j(4).e() + eVar.s() + eVar.W);
                                        }
                                        z16 = true;
                                    }
                                    if (iL3 != iL2) {
                                        eVar.M(iL3);
                                        if (!z13 && eVar.t() + eVar.X > iMax2) {
                                            iMax2 = Math.max(iMax2, eVar.j(5).e() + eVar.t() + eVar.X);
                                        }
                                        z16 = true;
                                    }
                                    if (eVar.E || i48 == eVar.f8026c0) {
                                        z15 = z16;
                                    } else {
                                        z15 = true;
                                    }
                                }
                                i24++;
                                arrayList = arrayList3;
                                size2 = i26;
                            }
                            arrayList3 = arrayList;
                            i26 = size2;
                            i24++;
                            arrayList = arrayList3;
                            size2 = i26;
                        }
                        arrayList2 = arrayList;
                        i25 = size2;
                        if (z15) {
                            break;
                        }
                        i23++;
                        aVar.F(fVar, i23, i21, iL);
                        arrayList = arrayList2;
                        size2 = i25;
                        z12 = false;
                    }
                }
                fVar.H0 = i47;
                n.c.f7177p = fVar.X(512);
            }
            return;
        }
        iMax5 = Math.max(0, getPaddingLeft());
        iMax6 = iMax5;
        i12 = size6 - paddingWidth;
        i13 = size7 - i42;
        setSelfDimensionBehaviour(fVar, mode, i12, mode2, i13);
        fVar.B0 = iMax6;
        fVar.C0 = iMax3;
        aVar = fVar.f8065v0;
        aVar.getClass();
        dVar = fVar.f8068y0;
        size = fVar.f8064u0.size();
        iR = fVar.r();
        iL = fVar.l();
        zC = p.k.c(i7, 128);
        if (zC) {
            i14 = 1;
        } else {
            i14 = 1;
        }
        dVar2 = p.d.f8019c;
        if (i14 != 0) {
            i36 = 0;
            while (true) {
                if (i36 < size) {
                    i15 = i41;
                    eVar8 = (p.e) fVar.f8064u0.get(i36);
                    i16 = 1;
                    dVarArr2 = eVar8.U;
                    i37 = i14;
                    if (dVarArr2[i15] == dVar2) {
                        i38 = 1;
                    } else {
                        i38 = i15;
                    }
                    if (dVarArr2[1] == dVar2) {
                        i39 = 1;
                    } else {
                        i39 = i15;
                    }
                    if (i38 != 0) {
                        i40 = i15;
                    } else {
                        i40 = i15;
                    }
                    if (eVar8.y()) {
                        i36++;
                        i14 = i37;
                        i41 = i15;
                    } else {
                        i36++;
                        i14 = i37;
                        i41 = i15;
                    }
                    i17 = i15;
                } else {
                    i15 = i41;
                    i16 = 1;
                    i17 = i14;
                }
            }
        } else {
            i15 = i41;
            i16 = 1;
            i17 = i14;
        }
        i18 = i17 & (((mode == 1073741824 || mode2 != 1073741824) && !zC) ? i15 : i16);
        dVar3 = p.d.f8018b;
        dVar4 = p.d.f8017a;
        if (i18 != 0) {
            int iMin3 = Math.min(fVar.C[i15], i12);
            iMin = Math.min(fVar.C[i16], i13);
            if (mode == 1073741824) {
                z22 = i16;
            } else {
                z22 = i16;
            }
            if (mode2 == 1073741824) {
                fVar.M(iMin);
                fVar.f8066w0.f8322b = z22;
            }
            eVar7 = fVar.f8066w0;
            if (mode == 1073741824) {
                i18 = i18;
                dVar5 = dVar;
                size = size;
                i19 = iR;
                z23 = eVar7.f8322b;
                fVar2 = eVar7.f8321a;
                if (z23) {
                    arrayList4 = fVar2.f8064u0;
                    i32 = 0;
                    while (i32 < size5) {
                        Object obj6 = arrayList4.get(i32);
                        i32++;
                        p.e eVar11 = (p.e) obj6;
                        eVar11.i();
                        eVar11.f8021a = false;
                        ArrayList arrayList9 = arrayList4;
                        q.k kVar4 = eVar11.d;
                        kVar4.f8353e.j = false;
                        kVar4.f8355g = false;
                        kVar4.n();
                        q.m mVar4 = eVar11.f8027e;
                        mVar4.f8353e.j = false;
                        mVar4.f8355g = false;
                        mVar4.m();
                        arrayList4 = arrayList9;
                    }
                    i30 = 0;
                    fVar2.i();
                    fVar2.f8021a = false;
                    q.k kVar5 = fVar2.d;
                    kVar5.f8353e.j = false;
                    kVar5.f8355g = false;
                    kVar5.n();
                    q.m mVar5 = fVar2.f8027e;
                    mVar5.f8353e.j = false;
                    mVar5.f8355g = false;
                    mVar5.m();
                    eVar7.c();
                } else {
                    i30 = 0;
                }
                eVar7.b(eVar7.d);
                fVar2.f8022a0 = i30;
                fVar2.f8024b0 = i30;
                fVar2.d.f8356h.d(i30);
                fVar2.f8027e.f8356h.d(i30);
                i31 = 1073741824;
                if (mode == 1073741824) {
                    zU = fVar.U(i30, zC);
                    i20 = 1;
                } else {
                    zU = true;
                    i20 = 0;
                }
                if (mode2 == 1073741824) {
                    zU &= fVar.U(1, zC);
                    i20++;
                }
            } else {
                i18 = i18;
                dVar5 = dVar;
                size = size;
                i19 = iR;
                z23 = eVar7.f8322b;
                fVar2 = eVar7.f8321a;
                if (z23) {
                    arrayList4 = fVar2.f8064u0;
                    i32 = 0;
                    while (i32 < size5) {
                        Object obj7 = arrayList4.get(i32);
                        i32++;
                        p.e eVar12 = (p.e) obj7;
                        eVar12.i();
                        eVar12.f8021a = false;
                        ArrayList arrayList10 = arrayList4;
                        q.k kVar6 = eVar12.d;
                        kVar6.f8353e.j = false;
                        kVar6.f8355g = false;
                        kVar6.n();
                        q.m mVar6 = eVar12.f8027e;
                        mVar6.f8353e.j = false;
                        mVar6.f8355g = false;
                        mVar6.m();
                        arrayList4 = arrayList10;
                    }
                    i30 = 0;
                    fVar2.i();
                    fVar2.f8021a = false;
                    q.k kVar7 = fVar2.d;
                    kVar7.f8353e.j = false;
                    kVar7.f8355g = false;
                    kVar7.n();
                    q.m mVar7 = fVar2.f8027e;
                    mVar7.f8353e.j = false;
                    mVar7.f8355g = false;
                    mVar7.m();
                    eVar7.c();
                } else {
                    i30 = 0;
                }
                eVar7.b(eVar7.d);
                fVar2.f8022a0 = i30;
                fVar2.f8024b0 = i30;
                fVar2.d.f8356h.d(i30);
                fVar2.f8027e.f8356h.d(i30);
                i31 = 1073741824;
                if (mode == 1073741824) {
                    zU = fVar.U(i30, zC);
                    i20 = 1;
                } else {
                    zU = true;
                    i20 = 0;
                }
                if (mode2 == 1073741824) {
                    zU &= fVar.U(1, zC);
                    i20++;
                }
            }
            if (zU) {
                if (mode == i31) {
                    z24 = true;
                } else {
                    z24 = false;
                }
                if (mode2 == i31) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                fVar.Q(z24, z25);
            }
        } else {
            i18 = i18;
            dVar5 = dVar;
            size = size;
            i19 = iR;
            zU = false;
            i20 = 0;
        }
        if (zU) {
        }
        int i49 = fVar.H0;
        if (size > 0) {
            size3 = fVar.f8064u0.size();
            boolean zX2 = fVar.X(64);
            dVar8 = fVar.f8068y0;
            while (i27 < size3) {
                eVar6 = (p.e) fVar.f8064u0.get(i27);
                if (!(eVar6 instanceof p.i)) {
                    dVarK = eVar6.k(0);
                    dVarK2 = eVar6.k(1);
                    if (dVarK == dVar2) {
                        z21 = false;
                    } else {
                        z21 = false;
                    }
                    if (!z21) {
                        if (dVarK == dVar2) {
                            z21 = true;
                        }
                        if (dVarK2 == dVar2) {
                            z21 = true;
                        }
                        z21 = dVarK != dVar2 ? true : true;
                    }
                    if (z21) {
                        aVar.r(0, dVar8, eVar6);
                    }
                }
            }
            constraintLayout = dVar8.f1100a;
            childCount = constraintLayout.getChildCount();
            while (i28 < childCount) {
                childAt = constraintLayout.getChildAt(i28);
                if (childAt instanceof Placeholder) {
                    placeholder = (Placeholder) childAt;
                    if (placeholder.f1086b == null) {
                        c cVar3 = (c) placeholder.getLayoutParams();
                        cVar = (c) placeholder.f1086b.getLayoutParams();
                        eVar3 = cVar.widget;
                        eVar3.f8036i0 = 0;
                        eVar4 = cVar3.widget;
                        if (eVar4.U[0] != dVar4) {
                            eVar4.P(eVar3.r());
                        }
                        eVar5 = cVar3.widget;
                        if (eVar5.U[1] != dVar4) {
                            eVar5.M(cVar.widget.l());
                        }
                        cVar.widget.f8036i0 = 8;
                    }
                }
            }
            size4 = constraintLayout.mConstraintHelpers.size();
            if (size4 > 0) {
                while (i29 < size4) {
                    ((ConstraintHelper) constraintLayout.mConstraintHelpers.get(i29)).getClass();
                }
            }
        }
        aVar.I(fVar);
        arrayList = (ArrayList) aVar.f9424b;
        size2 = arrayList.size();
        i21 = i19;
        if (size > 0) {
            aVar.F(fVar, 0, i21, iL);
        }
        if (size2 > 0) {
            dVarArr = fVar.U;
            if (dVarArr[0] == dVar3) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (dVarArr[1] == dVar3) {
                z11 = true;
            } else {
                z11 = false;
            }
            int iR8 = fVar.r();
            p.f fVar5 = (p.f) aVar.d;
            iMax = Math.max(iR8, fVar5.d0);
            iMax2 = Math.max(fVar.l(), fVar5.f8028e0);
            i22 = 0;
            z12 = false;
            while (i22 < size2) {
                eVar2 = (p.e) arrayList.get(i22);
                if (eVar2 instanceof p.m) {
                    z17 = z11;
                    dVar7 = dVar5;
                    z18 = z10;
                } else {
                    iR4 = eVar2.r();
                    iL4 = eVar2.l();
                    z17 = z11;
                    dVar7 = dVar5;
                    z18 = z10;
                    boolean zR3 = z12 | aVar.r(1, dVar7, eVar2);
                    iR5 = eVar2.r();
                    z19 = zR3;
                    iL5 = eVar2.l();
                    if (iR5 != iR4) {
                        eVar2.P(iR5);
                        if (z18) {
                            iMax = Math.max(iMax, eVar2.j(4).e() + eVar2.s() + eVar2.W);
                        }
                        z19 = true;
                    }
                    if (iL5 != iL4) {
                        eVar2.M(iL5);
                        if (z17) {
                            iMax2 = Math.max(iMax2, eVar2.j(5).e() + eVar2.t() + eVar2.X);
                        }
                        z20 = true;
                    } else {
                        z20 = z19;
                    }
                    z12 = z20 | ((p.m) eVar2).C0;
                }
                i22++;
                z10 = z18;
                dVar5 = dVar7;
                z11 = z17;
            }
            z13 = z11;
            dVar6 = dVar5;
            z14 = z10;
            i23 = 0;
            while (i23 < 2) {
                z15 = z12;
                i24 = 0;
                while (i24 < size2) {
                    eVar = (p.e) arrayList.get(i24);
                    if (eVar instanceof p.j) {
                        if (eVar.f8036i0 == 8) {
                            arrayList3 = arrayList;
                            i26 = size2;
                        } else {
                            iR2 = eVar.r();
                            iL2 = eVar.l();
                            arrayList3 = arrayList;
                            int i410 = eVar.f8026c0;
                            i26 = size2;
                            boolean zR4 = aVar.r(i23 == 1 ? 2 : 1, dVar6, eVar) | z15;
                            iR3 = eVar.r();
                            z16 = zR4;
                            iL3 = eVar.l();
                            if (iR3 != iR2) {
                                eVar.P(iR3);
                                if (!z14) {
                                }
                                z16 = true;
                            }
                            if (iL3 != iL2) {
                                eVar.M(iL3);
                                if (!z13) {
                                }
                                z16 = true;
                            }
                            if (eVar.E) {
                                z15 = z16;
                            } else {
                                z15 = z16;
                            }
                        }
                    } else if (eVar.f8036i0 == 8) {
                        arrayList3 = arrayList;
                        i26 = size2;
                    } else {
                        iR2 = eVar.r();
                        iL2 = eVar.l();
                        arrayList3 = arrayList;
                        int i411 = eVar.f8026c0;
                        i26 = size2;
                        boolean zR5 = aVar.r(i23 == 1 ? 2 : 1, dVar6, eVar) | z15;
                        iR3 = eVar.r();
                        z16 = zR5;
                        iL3 = eVar.l();
                        if (iR3 != iR2) {
                            eVar.P(iR3);
                            if (!z14) {
                            }
                            z16 = true;
                        }
                        if (iL3 != iL2) {
                            eVar.M(iL3);
                            if (!z13) {
                            }
                            z16 = true;
                        }
                        if (eVar.E) {
                            z15 = z16;
                        } else {
                            z15 = z16;
                        }
                    }
                    i24++;
                    arrayList = arrayList3;
                    size2 = i26;
                }
                arrayList2 = arrayList;
                i25 = size2;
                if (z15) {
                    break;
                    break;
                }
                i23++;
                aVar.F(fVar, i23, i21, iL);
                arrayList = arrayList2;
                size2 = i25;
                z12 = false;
            }
        }
        fVar.H0 = i49;
        n.c.f7177p = fVar.X(512);
    }

    public void setConstraintSet(n nVar) {
        this.mConstraintSet = nVar;
    }

    public void setDesignInformation(int i7, Object obj, Object obj2) {
        if (i7 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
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
    public void setId(int i7) {
        this.mChildrenByIds.remove(getId());
        super.setId(i7);
        this.mChildrenByIds.put(getId(), this);
    }

    public void setMaxHeight(int i7) {
        if (i7 == this.mMaxHeight) {
            return;
        }
        this.mMaxHeight = i7;
        requestLayout();
    }

    public void setMaxWidth(int i7) {
        if (i7 == this.mMaxWidth) {
            return;
        }
        this.mMaxWidth = i7;
        requestLayout();
    }

    public void setMinHeight(int i7) {
        if (i7 == this.mMinHeight) {
            return;
        }
        this.mMinHeight = i7;
        requestLayout();
    }

    public void setMinWidth(int i7) {
        if (i7 == this.mMinWidth) {
            return;
        }
        this.mMinWidth = i7;
        requestLayout();
    }

    public void setOnConstraintsChanged(p pVar) {
        g gVar = this.mConstraintLayoutSpec;
        if (gVar != null) {
            gVar.getClass();
        }
    }

    public void setOptimizationLevel(int i7) {
        this.mOptimizationLevel = i7;
        p.f fVar = this.mLayoutWidget;
        fVar.H0 = i7;
        n.c.f7177p = fVar.X(512);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x003e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    /* JADX WARN: Code duplicated, block: B:20:0x004a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0054  */
    /* JADX WARN: Code duplicated, block: B:24:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:30:0x006c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0095  */
    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    /* JADX WARN: Code duplicated, block: B:37:0x009f  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a2  */
    public void setSelfDimensionBehaviour(p.f fVar, int i7, int i10, int i11, int i12) {
        p.d dVar;
        int i13;
        int i14;
        d dVar2 = this.mMeasurer;
        int i15 = dVar2.f1103e;
        int i16 = dVar2.d;
        p.d dVar3 = p.d.f8017a;
        int childCount = getChildCount();
        p.d dVar4 = p.d.f8018b;
        if (i7 != Integer.MIN_VALUE) {
            if (i7 != 0) {
                if (i7 != 1073741824) {
                    dVar = dVar3;
                } else {
                    i10 = Math.min(this.mMaxWidth - i16, i10);
                    dVar = dVar3;
                }
                if (i11 != Integer.MIN_VALUE) {
                    if (i11 != 0) {
                        if (i11 == 1073741824) {
                            i12 = Math.min(this.mMaxHeight - i15, i12);
                        }
                        if (i10 == fVar.r() || i12 != fVar.l()) {
                            fVar.f8066w0.f8323c = true;
                        }
                        fVar.f8022a0 = 0;
                        fVar.f8024b0 = 0;
                        int i17 = this.mMaxWidth - i16;
                        int[] iArr = fVar.C;
                        iArr[0] = i17;
                        iArr[1] = this.mMaxHeight - i15;
                        fVar.d0 = 0;
                        fVar.f8028e0 = 0;
                        fVar.N(dVar);
                        fVar.P(i10);
                        fVar.O(dVar3);
                        fVar.M(i12);
                        i13 = this.mMinWidth - i16;
                        if (i13 < 0) {
                            fVar.d0 = 0;
                        } else {
                            fVar.d0 = i13;
                        }
                        i14 = this.mMinHeight - i15;
                        if (i14 < 0) {
                            fVar.f8028e0 = 0;
                        } else {
                            fVar.f8028e0 = i14;
                        }
                    }
                    if (childCount == 0) {
                        i12 = Math.max(0, this.mMinHeight);
                    } else {
                        dVar3 = dVar4;
                    }
                    i12 = 0;
                    if (i10 == fVar.r()) {
                        fVar.f8066w0.f8323c = true;
                    } else {
                        fVar.f8066w0.f8323c = true;
                    }
                    fVar.f8022a0 = 0;
                    fVar.f8024b0 = 0;
                    int i18 = this.mMaxWidth - i16;
                    int[] iArr2 = fVar.C;
                    iArr2[0] = i18;
                    iArr2[1] = this.mMaxHeight - i15;
                    fVar.d0 = 0;
                    fVar.f8028e0 = 0;
                    fVar.N(dVar);
                    fVar.P(i10);
                    fVar.O(dVar3);
                    fVar.M(i12);
                    i13 = this.mMinWidth - i16;
                    if (i13 < 0) {
                        fVar.d0 = 0;
                    } else {
                        fVar.d0 = i13;
                    }
                    i14 = this.mMinHeight - i15;
                    if (i14 < 0) {
                        fVar.f8028e0 = 0;
                    } else {
                        fVar.f8028e0 = i14;
                    }
                }
                if (childCount == 0) {
                    i12 = Math.max(0, this.mMinHeight);
                }
                dVar3 = dVar4;
                if (i10 == fVar.r()) {
                    fVar.f8066w0.f8323c = true;
                } else {
                    fVar.f8066w0.f8323c = true;
                }
                fVar.f8022a0 = 0;
                fVar.f8024b0 = 0;
                int i19 = this.mMaxWidth - i16;
                int[] iArr3 = fVar.C;
                iArr3[0] = i19;
                iArr3[1] = this.mMaxHeight - i15;
                fVar.d0 = 0;
                fVar.f8028e0 = 0;
                fVar.N(dVar);
                fVar.P(i10);
                fVar.O(dVar3);
                fVar.M(i12);
                i13 = this.mMinWidth - i16;
                if (i13 < 0) {
                    fVar.d0 = 0;
                } else {
                    fVar.d0 = i13;
                }
                i14 = this.mMinHeight - i15;
                if (i14 < 0) {
                    fVar.f8028e0 = 0;
                } else {
                    fVar.f8028e0 = i14;
                }
            }
            if (childCount == 0) {
                i10 = Math.max(0, this.mMinWidth);
            } else {
                dVar = dVar4;
            }
            i10 = 0;
            if (i11 != Integer.MIN_VALUE) {
                if (i11 != 0) {
                    if (i11 == 1073741824) {
                        i12 = Math.min(this.mMaxHeight - i15, i12);
                    }
                    if (i10 == fVar.r()) {
                        fVar.f8066w0.f8323c = true;
                    } else {
                        fVar.f8066w0.f8323c = true;
                    }
                    fVar.f8022a0 = 0;
                    fVar.f8024b0 = 0;
                    int i110 = this.mMaxWidth - i16;
                    int[] iArr4 = fVar.C;
                    iArr4[0] = i110;
                    iArr4[1] = this.mMaxHeight - i15;
                    fVar.d0 = 0;
                    fVar.f8028e0 = 0;
                    fVar.N(dVar);
                    fVar.P(i10);
                    fVar.O(dVar3);
                    fVar.M(i12);
                    i13 = this.mMinWidth - i16;
                    if (i13 < 0) {
                        fVar.d0 = 0;
                    } else {
                        fVar.d0 = i13;
                    }
                    i14 = this.mMinHeight - i15;
                    if (i14 < 0) {
                        fVar.f8028e0 = 0;
                    } else {
                        fVar.f8028e0 = i14;
                    }
                }
                if (childCount == 0) {
                    i12 = Math.max(0, this.mMinHeight);
                } else {
                    dVar3 = dVar4;
                }
                i12 = 0;
                if (i10 == fVar.r()) {
                    fVar.f8066w0.f8323c = true;
                } else {
                    fVar.f8066w0.f8323c = true;
                }
                fVar.f8022a0 = 0;
                fVar.f8024b0 = 0;
                int i111 = this.mMaxWidth - i16;
                int[] iArr5 = fVar.C;
                iArr5[0] = i111;
                iArr5[1] = this.mMaxHeight - i15;
                fVar.d0 = 0;
                fVar.f8028e0 = 0;
                fVar.N(dVar);
                fVar.P(i10);
                fVar.O(dVar3);
                fVar.M(i12);
                i13 = this.mMinWidth - i16;
                if (i13 < 0) {
                    fVar.d0 = 0;
                } else {
                    fVar.d0 = i13;
                }
                i14 = this.mMinHeight - i15;
                if (i14 < 0) {
                    fVar.f8028e0 = 0;
                } else {
                    fVar.f8028e0 = i14;
                }
            }
            if (childCount == 0) {
                i12 = Math.max(0, this.mMinHeight);
            }
            dVar3 = dVar4;
            if (i10 == fVar.r()) {
                fVar.f8066w0.f8323c = true;
            } else {
                fVar.f8066w0.f8323c = true;
            }
            fVar.f8022a0 = 0;
            fVar.f8024b0 = 0;
            int i112 = this.mMaxWidth - i16;
            int[] iArr6 = fVar.C;
            iArr6[0] = i112;
            iArr6[1] = this.mMaxHeight - i15;
            fVar.d0 = 0;
            fVar.f8028e0 = 0;
            fVar.N(dVar);
            fVar.P(i10);
            fVar.O(dVar3);
            fVar.M(i12);
            i13 = this.mMinWidth - i16;
            if (i13 < 0) {
                fVar.d0 = 0;
            } else {
                fVar.d0 = i13;
            }
            i14 = this.mMinHeight - i15;
            if (i14 < 0) {
                fVar.f8028e0 = 0;
            } else {
                fVar.f8028e0 = i14;
            }
        }
        if (childCount == 0) {
            i10 = Math.max(0, this.mMinWidth);
        }
        dVar = dVar4;
        if (i11 != Integer.MIN_VALUE) {
            if (i11 != 0) {
                if (i11 == 1073741824) {
                    i12 = Math.min(this.mMaxHeight - i15, i12);
                }
                if (i10 == fVar.r()) {
                    fVar.f8066w0.f8323c = true;
                } else {
                    fVar.f8066w0.f8323c = true;
                }
                fVar.f8022a0 = 0;
                fVar.f8024b0 = 0;
                int i113 = this.mMaxWidth - i16;
                int[] iArr7 = fVar.C;
                iArr7[0] = i113;
                iArr7[1] = this.mMaxHeight - i15;
                fVar.d0 = 0;
                fVar.f8028e0 = 0;
                fVar.N(dVar);
                fVar.P(i10);
                fVar.O(dVar3);
                fVar.M(i12);
                i13 = this.mMinWidth - i16;
                if (i13 < 0) {
                    fVar.d0 = 0;
                } else {
                    fVar.d0 = i13;
                }
                i14 = this.mMinHeight - i15;
                if (i14 < 0) {
                    fVar.f8028e0 = 0;
                } else {
                    fVar.f8028e0 = i14;
                }
            }
            if (childCount == 0) {
                i12 = Math.max(0, this.mMinHeight);
            } else {
                dVar3 = dVar4;
            }
            i12 = 0;
            if (i10 == fVar.r()) {
                fVar.f8066w0.f8323c = true;
            } else {
                fVar.f8066w0.f8323c = true;
            }
            fVar.f8022a0 = 0;
            fVar.f8024b0 = 0;
            int i114 = this.mMaxWidth - i16;
            int[] iArr8 = fVar.C;
            iArr8[0] = i114;
            iArr8[1] = this.mMaxHeight - i15;
            fVar.d0 = 0;
            fVar.f8028e0 = 0;
            fVar.N(dVar);
            fVar.P(i10);
            fVar.O(dVar3);
            fVar.M(i12);
            i13 = this.mMinWidth - i16;
            if (i13 < 0) {
                fVar.d0 = 0;
            } else {
                fVar.d0 = i13;
            }
            i14 = this.mMinHeight - i15;
            if (i14 < 0) {
                fVar.f8028e0 = 0;
            } else {
                fVar.f8028e0 = i14;
            }
        }
        if (childCount == 0) {
            i12 = Math.max(0, this.mMinHeight);
        }
        dVar3 = dVar4;
        if (i10 == fVar.r()) {
            fVar.f8066w0.f8323c = true;
        } else {
            fVar.f8066w0.f8323c = true;
        }
        fVar.f8022a0 = 0;
        fVar.f8024b0 = 0;
        int i115 = this.mMaxWidth - i16;
        int[] iArr9 = fVar.C;
        iArr9[0] = i115;
        iArr9[1] = this.mMaxHeight - i15;
        fVar.d0 = 0;
        fVar.f8028e0 = 0;
        fVar.N(dVar);
        fVar.P(i10);
        fVar.O(dVar3);
        fVar.M(i12);
        i13 = this.mMinWidth - i16;
        if (i13 < 0) {
            fVar.d0 = 0;
        } else {
            fVar.d0 = i13;
        }
        i14 = this.mMinHeight - i15;
        if (i14 < 0) {
            fVar.f8028e0 = 0;
        } else {
            fVar.f8028e0 = i14;
        }
    }

    public void setState(int i7, int i10, int i11) {
        g gVar = this.mConstraintLayoutSpec;
        if (gVar != null) {
            gVar.b(i10, i11, i7);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public c generateDefaultLayoutParams() {
        return new c(-2, -2);
    }

    @Override // android.view.ViewGroup
    public c generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new c(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new p.f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = TarConstants.MAGIC_OFFSET;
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
        this.mMeasurer = new d(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        d(attributeSet, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new p.f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = TarConstants.MAGIC_OFFSET;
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
        this.mMeasurer = new d(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        d(attributeSet, i7);
    }
}
