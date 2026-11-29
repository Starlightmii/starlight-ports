package androidx.constraintlayout.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class c extends ViewGroup.MarginLayoutParams {
    public static final int BASELINE = 5;
    public static final int BOTTOM = 4;
    public static final int CHAIN_PACKED = 2;
    public static final int CHAIN_SPREAD = 0;
    public static final int CHAIN_SPREAD_INSIDE = 1;
    public static final int CIRCLE = 8;
    public static final int END = 7;
    public static final int GONE_UNSET = Integer.MIN_VALUE;
    public static final int HORIZONTAL = 0;
    public static final int LEFT = 1;
    public static final int MATCH_CONSTRAINT = 0;
    public static final int MATCH_CONSTRAINT_PERCENT = 2;
    public static final int MATCH_CONSTRAINT_SPREAD = 0;
    public static final int MATCH_CONSTRAINT_WRAP = 1;
    public static final int PARENT_ID = 0;
    public static final int RIGHT = 2;
    public static final int START = 6;
    public static final int TOP = 3;
    public static final int UNSET = -1;
    public static final int VERTICAL = 1;
    public static final int WRAP_BEHAVIOR_HORIZONTAL_ONLY = 1;
    public static final int WRAP_BEHAVIOR_INCLUDED = 0;
    public static final int WRAP_BEHAVIOR_SKIPPED = 3;
    public static final int WRAP_BEHAVIOR_VERTICAL_ONLY = 2;
    public int baselineMargin;
    public int baselineToBaseline;
    public int baselineToBottom;
    public int baselineToTop;
    public int bottomToBottom;
    public int bottomToTop;
    public float circleAngle;
    public int circleConstraint;
    public int circleRadius;
    public boolean constrainedHeight;
    public boolean constrainedWidth;
    public String constraintTag;
    public String dimensionRatio;
    int dimensionRatioSide;
    float dimensionRatioValue;
    public int editorAbsoluteX;
    public int editorAbsoluteY;
    public int endToEnd;
    public int endToStart;
    public int goneBaselineMargin;
    public int goneBottomMargin;
    public int goneEndMargin;
    public int goneLeftMargin;
    public int goneRightMargin;
    public int goneStartMargin;
    public int goneTopMargin;
    public int guideBegin;
    public int guideEnd;
    public float guidePercent;
    public boolean guidelineUseRtl;
    boolean heightSet;
    public boolean helped;
    public float horizontalBias;
    public int horizontalChainStyle;
    boolean horizontalDimensionFixed;
    public float horizontalWeight;
    boolean isGuideline;
    boolean isHelper;
    boolean isInPlaceholder;
    boolean isVirtualGroup;
    public int leftToLeft;
    public int leftToRight;
    public int matchConstraintDefaultHeight;
    public int matchConstraintDefaultWidth;
    public int matchConstraintMaxHeight;
    public int matchConstraintMaxWidth;
    public int matchConstraintMinHeight;
    public int matchConstraintMinWidth;
    public float matchConstraintPercentHeight;
    public float matchConstraintPercentWidth;
    boolean needsBaseline;
    public int orientation;
    int resolveGoneLeftMargin;
    int resolveGoneRightMargin;
    int resolvedGuideBegin;
    int resolvedGuideEnd;
    float resolvedGuidePercent;
    float resolvedHorizontalBias;
    int resolvedLeftToLeft;
    int resolvedLeftToRight;
    int resolvedRightToLeft;
    int resolvedRightToRight;
    public int rightToLeft;
    public int rightToRight;
    public int startToEnd;
    public int startToStart;
    public int topToBottom;
    public int topToTop;
    public float verticalBias;
    public int verticalChainStyle;
    boolean verticalDimensionFixed;
    public float verticalWeight;
    p.e widget;
    boolean widthSet;
    public int wrapBehaviorInParent;

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.guideBegin = -1;
        this.guideEnd = -1;
        this.guidePercent = -1.0f;
        this.guidelineUseRtl = true;
        this.leftToLeft = -1;
        this.leftToRight = -1;
        this.rightToLeft = -1;
        this.rightToRight = -1;
        this.topToTop = -1;
        this.topToBottom = -1;
        this.bottomToTop = -1;
        this.bottomToBottom = -1;
        this.baselineToBaseline = -1;
        this.baselineToTop = -1;
        this.baselineToBottom = -1;
        this.circleConstraint = -1;
        this.circleRadius = 0;
        this.circleAngle = 0.0f;
        this.startToEnd = -1;
        this.startToStart = -1;
        this.endToStart = -1;
        this.endToEnd = -1;
        this.goneLeftMargin = Integer.MIN_VALUE;
        this.goneTopMargin = Integer.MIN_VALUE;
        this.goneRightMargin = Integer.MIN_VALUE;
        this.goneBottomMargin = Integer.MIN_VALUE;
        this.goneStartMargin = Integer.MIN_VALUE;
        this.goneEndMargin = Integer.MIN_VALUE;
        this.goneBaselineMargin = Integer.MIN_VALUE;
        this.baselineMargin = 0;
        this.widthSet = true;
        this.heightSet = true;
        this.horizontalBias = 0.5f;
        this.verticalBias = 0.5f;
        this.dimensionRatio = null;
        this.dimensionRatioValue = 0.0f;
        this.dimensionRatioSide = 1;
        this.horizontalWeight = -1.0f;
        this.verticalWeight = -1.0f;
        this.horizontalChainStyle = 0;
        this.verticalChainStyle = 0;
        this.matchConstraintDefaultWidth = 0;
        this.matchConstraintDefaultHeight = 0;
        this.matchConstraintMinWidth = 0;
        this.matchConstraintMinHeight = 0;
        this.matchConstraintMaxWidth = 0;
        this.matchConstraintMaxHeight = 0;
        this.matchConstraintPercentWidth = 1.0f;
        this.matchConstraintPercentHeight = 1.0f;
        this.editorAbsoluteX = -1;
        this.editorAbsoluteY = -1;
        this.orientation = -1;
        this.constrainedWidth = false;
        this.constrainedHeight = false;
        this.constraintTag = null;
        this.wrapBehaviorInParent = 0;
        this.horizontalDimensionFixed = true;
        this.verticalDimensionFixed = true;
        this.needsBaseline = false;
        this.isGuideline = false;
        this.isHelper = false;
        this.isInPlaceholder = false;
        this.isVirtualGroup = false;
        this.resolvedLeftToLeft = -1;
        this.resolvedLeftToRight = -1;
        this.resolvedRightToLeft = -1;
        this.resolvedRightToRight = -1;
        this.resolveGoneLeftMargin = Integer.MIN_VALUE;
        this.resolveGoneRightMargin = Integer.MIN_VALUE;
        this.resolvedHorizontalBias = 0.5f;
        this.widget = new p.e();
        this.helped = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            int i10 = b.f1099a.get(index);
            switch (i10) {
                case 1:
                    this.orientation = typedArrayObtainStyledAttributes.getInt(index, this.orientation);
                    break;
                case 2:
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.circleConstraint);
                    this.circleConstraint = resourceId;
                    if (resourceId == -1) {
                        this.circleConstraint = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 3:
                    this.circleRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.circleRadius);
                    break;
                case 4:
                    float f2 = typedArrayObtainStyledAttributes.getFloat(index, this.circleAngle) % 360.0f;
                    this.circleAngle = f2;
                    if (f2 < 0.0f) {
                        this.circleAngle = (360.0f - f2) % 360.0f;
                    }
                    break;
                case 5:
                    this.guideBegin = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.guideBegin);
                    break;
                case 6:
                    this.guideEnd = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.guideEnd);
                    break;
                case 7:
                    this.guidePercent = typedArrayObtainStyledAttributes.getFloat(index, this.guidePercent);
                    break;
                case 8:
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.leftToLeft);
                    this.leftToLeft = resourceId2;
                    if (resourceId2 == -1) {
                        this.leftToLeft = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 9:
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.leftToRight);
                    this.leftToRight = resourceId3;
                    if (resourceId3 == -1) {
                        this.leftToRight = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 10:
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.rightToLeft);
                    this.rightToLeft = resourceId4;
                    if (resourceId4 == -1) {
                        this.rightToLeft = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 11:
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.rightToRight);
                    this.rightToRight = resourceId5;
                    if (resourceId5 == -1) {
                        this.rightToRight = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 12:
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.topToTop);
                    this.topToTop = resourceId6;
                    if (resourceId6 == -1) {
                        this.topToTop = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 13:
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.topToBottom);
                    this.topToBottom = resourceId7;
                    if (resourceId7 == -1) {
                        this.topToBottom = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 14:
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.bottomToTop);
                    this.bottomToTop = resourceId8;
                    if (resourceId8 == -1) {
                        this.bottomToTop = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 15:
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.bottomToBottom);
                    this.bottomToBottom = resourceId9;
                    if (resourceId9 == -1) {
                        this.bottomToBottom = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 16:
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.baselineToBaseline);
                    this.baselineToBaseline = resourceId10;
                    if (resourceId10 == -1) {
                        this.baselineToBaseline = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 17:
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.startToEnd);
                    this.startToEnd = resourceId11;
                    if (resourceId11 == -1) {
                        this.startToEnd = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 18:
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.startToStart);
                    this.startToStart = resourceId12;
                    if (resourceId12 == -1) {
                        this.startToStart = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 19:
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.endToStart);
                    this.endToStart = resourceId13;
                    if (resourceId13 == -1) {
                        this.endToStart = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 20:
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.endToEnd);
                    this.endToEnd = resourceId14;
                    if (resourceId14 == -1) {
                        this.endToEnd = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 21:
                    this.goneLeftMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneLeftMargin);
                    break;
                case 22:
                    this.goneTopMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneTopMargin);
                    break;
                case 23:
                    this.goneRightMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneRightMargin);
                    break;
                case 24:
                    this.goneBottomMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneBottomMargin);
                    break;
                case 25:
                    this.goneStartMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneStartMargin);
                    break;
                case 26:
                    this.goneEndMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneEndMargin);
                    break;
                case 27:
                    this.constrainedWidth = typedArrayObtainStyledAttributes.getBoolean(index, this.constrainedWidth);
                    break;
                case 28:
                    this.constrainedHeight = typedArrayObtainStyledAttributes.getBoolean(index, this.constrainedHeight);
                    break;
                case 29:
                    this.horizontalBias = typedArrayObtainStyledAttributes.getFloat(index, this.horizontalBias);
                    break;
                case 30:
                    this.verticalBias = typedArrayObtainStyledAttributes.getFloat(index, this.verticalBias);
                    break;
                case 31:
                    int i11 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    this.matchConstraintDefaultWidth = i11;
                    if (i11 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                    }
                    break;
                case 32:
                    int i12 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    this.matchConstraintDefaultHeight = i12;
                    if (i12 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                    }
                    break;
                case 33:
                    try {
                        this.matchConstraintMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.matchConstraintMinWidth);
                    } catch (Exception unused) {
                        if (typedArrayObtainStyledAttributes.getInt(index, this.matchConstraintMinWidth) == -2) {
                            this.matchConstraintMinWidth = -2;
                        }
                    }
                    break;
                case 34:
                    try {
                        this.matchConstraintMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.matchConstraintMaxWidth);
                    } catch (Exception unused2) {
                        if (typedArrayObtainStyledAttributes.getInt(index, this.matchConstraintMaxWidth) == -2) {
                            this.matchConstraintMaxWidth = -2;
                        }
                    }
                    break;
                case 35:
                    this.matchConstraintPercentWidth = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.matchConstraintPercentWidth));
                    this.matchConstraintDefaultWidth = 2;
                    break;
                case 36:
                    try {
                        this.matchConstraintMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.matchConstraintMinHeight);
                    } catch (Exception unused3) {
                        if (typedArrayObtainStyledAttributes.getInt(index, this.matchConstraintMinHeight) == -2) {
                            this.matchConstraintMinHeight = -2;
                        }
                    }
                    break;
                case 37:
                    try {
                        this.matchConstraintMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.matchConstraintMaxHeight);
                    } catch (Exception unused4) {
                        if (typedArrayObtainStyledAttributes.getInt(index, this.matchConstraintMaxHeight) == -2) {
                            this.matchConstraintMaxHeight = -2;
                        }
                    }
                    break;
                case 38:
                    this.matchConstraintPercentHeight = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.matchConstraintPercentHeight));
                    this.matchConstraintDefaultHeight = 2;
                    break;
                default:
                    switch (i10) {
                        case 44:
                            n.n(this, typedArrayObtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            this.horizontalWeight = typedArrayObtainStyledAttributes.getFloat(index, this.horizontalWeight);
                            break;
                        case 46:
                            this.verticalWeight = typedArrayObtainStyledAttributes.getFloat(index, this.verticalWeight);
                            break;
                        case 47:
                            this.horizontalChainStyle = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            this.verticalChainStyle = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            this.editorAbsoluteX = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.editorAbsoluteX);
                            break;
                        case 50:
                            this.editorAbsoluteY = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.editorAbsoluteY);
                            break;
                        case 51:
                            this.constraintTag = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, this.baselineToTop);
                            this.baselineToTop = resourceId15;
                            if (resourceId15 == -1) {
                                this.baselineToTop = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 53:
                            int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, this.baselineToBottom);
                            this.baselineToBottom = resourceId16;
                            if (resourceId16 == -1) {
                                this.baselineToBottom = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 54:
                            this.baselineMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.baselineMargin);
                            break;
                        case 55:
                            this.goneBaselineMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneBaselineMargin);
                            break;
                        default:
                            switch (i10) {
                                case 64:
                                    n.m(this, typedArrayObtainStyledAttributes, index, 0);
                                    this.widthSet = true;
                                    break;
                                case 65:
                                    n.m(this, typedArrayObtainStyledAttributes, index, 1);
                                    this.heightSet = true;
                                    break;
                                case 66:
                                    this.wrapBehaviorInParent = typedArrayObtainStyledAttributes.getInt(index, this.wrapBehaviorInParent);
                                    break;
                                case 67:
                                    this.guidelineUseRtl = typedArrayObtainStyledAttributes.getBoolean(index, this.guidelineUseRtl);
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        validate();
    }

    public String getConstraintTag() {
        return this.constraintTag;
    }

    public p.e getConstraintWidget() {
        return this.widget;
    }

    public void reset() {
        p.e eVar = this.widget;
        if (eVar != null) {
            eVar.D();
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004a  */
    /* JADX WARN: Code duplicated, block: B:20:0x0051  */
    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    /* JADX WARN: Code duplicated, block: B:26:0x005e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x007a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:41:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x008d  */
    @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
    @TargetApi(17)
    public void resolveLayoutDirection(int i7) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
        int i15 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
        super.resolveLayoutDirection(i7);
        boolean z10 = false;
        boolean z11 = 1 == getLayoutDirection();
        this.resolvedRightToLeft = -1;
        this.resolvedRightToRight = -1;
        this.resolvedLeftToLeft = -1;
        this.resolvedLeftToRight = -1;
        this.resolveGoneLeftMargin = this.goneLeftMargin;
        this.resolveGoneRightMargin = this.goneRightMargin;
        float f2 = this.horizontalBias;
        this.resolvedHorizontalBias = f2;
        int i16 = this.guideBegin;
        this.resolvedGuideBegin = i16;
        int i17 = this.guideEnd;
        this.resolvedGuideEnd = i17;
        float f10 = this.guidePercent;
        this.resolvedGuidePercent = f10;
        if (z11) {
            int i18 = this.startToEnd;
            if (i18 != -1) {
                this.resolvedRightToLeft = i18;
            } else {
                int i19 = this.startToStart;
                if (i19 != -1) {
                    this.resolvedRightToRight = i19;
                } else {
                    i10 = this.endToStart;
                    if (i10 != -1) {
                        this.resolvedLeftToRight = i10;
                        z10 = true;
                    }
                    i11 = this.endToEnd;
                    if (i11 != -1) {
                        this.resolvedLeftToLeft = i11;
                        z10 = true;
                    }
                    i12 = this.goneStartMargin;
                    if (i12 != Integer.MIN_VALUE) {
                        this.resolveGoneRightMargin = i12;
                    }
                    i13 = this.goneEndMargin;
                    if (i13 != Integer.MIN_VALUE) {
                        this.resolveGoneLeftMargin = i13;
                    }
                    if (z10) {
                        this.resolvedHorizontalBias = 1.0f - f2;
                    }
                    if (this.isGuideline && this.orientation == 1 && this.guidelineUseRtl) {
                        if (f10 != -1.0f) {
                            this.resolvedGuidePercent = 1.0f - f10;
                            this.resolvedGuideBegin = -1;
                            this.resolvedGuideEnd = -1;
                        } else if (i16 != -1) {
                            this.resolvedGuideEnd = i16;
                            this.resolvedGuideBegin = -1;
                            this.resolvedGuidePercent = -1.0f;
                        } else if (i17 != -1) {
                            this.resolvedGuideBegin = i17;
                            this.resolvedGuideEnd = -1;
                            this.resolvedGuidePercent = -1.0f;
                        }
                    }
                }
            }
            z10 = true;
            i10 = this.endToStart;
            if (i10 != -1) {
                this.resolvedLeftToRight = i10;
                z10 = true;
            }
            i11 = this.endToEnd;
            if (i11 != -1) {
                this.resolvedLeftToLeft = i11;
                z10 = true;
            }
            i12 = this.goneStartMargin;
            if (i12 != Integer.MIN_VALUE) {
                this.resolveGoneRightMargin = i12;
            }
            i13 = this.goneEndMargin;
            if (i13 != Integer.MIN_VALUE) {
                this.resolveGoneLeftMargin = i13;
            }
            if (z10) {
                this.resolvedHorizontalBias = 1.0f - f2;
            }
            if (this.isGuideline) {
                if (f10 != -1.0f) {
                    this.resolvedGuidePercent = 1.0f - f10;
                    this.resolvedGuideBegin = -1;
                    this.resolvedGuideEnd = -1;
                } else if (i16 != -1) {
                    this.resolvedGuideEnd = i16;
                    this.resolvedGuideBegin = -1;
                    this.resolvedGuidePercent = -1.0f;
                } else if (i17 != -1) {
                    this.resolvedGuideBegin = i17;
                    this.resolvedGuideEnd = -1;
                    this.resolvedGuidePercent = -1.0f;
                }
            }
        } else {
            int i20 = this.startToEnd;
            if (i20 != -1) {
                this.resolvedLeftToRight = i20;
            }
            int i21 = this.startToStart;
            if (i21 != -1) {
                this.resolvedLeftToLeft = i21;
            }
            int i22 = this.endToStart;
            if (i22 != -1) {
                this.resolvedRightToLeft = i22;
            }
            int i23 = this.endToEnd;
            if (i23 != -1) {
                this.resolvedRightToRight = i23;
            }
            int i24 = this.goneStartMargin;
            if (i24 != Integer.MIN_VALUE) {
                this.resolveGoneLeftMargin = i24;
            }
            int i25 = this.goneEndMargin;
            if (i25 != Integer.MIN_VALUE) {
                this.resolveGoneRightMargin = i25;
            }
        }
        if (this.endToStart == -1 && this.endToEnd == -1 && this.startToStart == -1 && this.startToEnd == -1) {
            int i26 = this.rightToLeft;
            if (i26 != -1) {
                this.resolvedRightToLeft = i26;
                if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i15 > 0) {
                    ((ViewGroup.MarginLayoutParams) this).rightMargin = i15;
                }
            } else {
                int i27 = this.rightToRight;
                if (i27 != -1) {
                    this.resolvedRightToRight = i27;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i15 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i15;
                    }
                }
            }
            int i28 = this.leftToLeft;
            if (i28 != -1) {
                this.resolvedLeftToLeft = i28;
                if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i14 <= 0) {
                    return;
                }
                ((ViewGroup.MarginLayoutParams) this).leftMargin = i14;
                return;
            }
            int i29 = this.leftToRight;
            if (i29 != -1) {
                this.resolvedLeftToRight = i29;
                if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i14 <= 0) {
                    return;
                }
                ((ViewGroup.MarginLayoutParams) this).leftMargin = i14;
            }
        }
    }

    public void setWidgetDebugName(String str) {
        this.widget.f8039k0 = str;
    }

    public void validate() {
        this.isGuideline = false;
        this.horizontalDimensionFixed = true;
        this.verticalDimensionFixed = true;
        int i7 = ((ViewGroup.MarginLayoutParams) this).width;
        if (i7 == -2 && this.constrainedWidth) {
            this.horizontalDimensionFixed = false;
            if (this.matchConstraintDefaultWidth == 0) {
                this.matchConstraintDefaultWidth = 1;
            }
        }
        int i10 = ((ViewGroup.MarginLayoutParams) this).height;
        if (i10 == -2 && this.constrainedHeight) {
            this.verticalDimensionFixed = false;
            if (this.matchConstraintDefaultHeight == 0) {
                this.matchConstraintDefaultHeight = 1;
            }
        }
        if (i7 == 0 || i7 == -1) {
            this.horizontalDimensionFixed = false;
            if (i7 == 0 && this.matchConstraintDefaultWidth == 1) {
                ((ViewGroup.MarginLayoutParams) this).width = -2;
                this.constrainedWidth = true;
            }
        }
        if (i10 == 0 || i10 == -1) {
            this.verticalDimensionFixed = false;
            if (i10 == 0 && this.matchConstraintDefaultHeight == 1) {
                ((ViewGroup.MarginLayoutParams) this).height = -2;
                this.constrainedHeight = true;
            }
        }
        if (this.guidePercent == -1.0f && this.guideBegin == -1 && this.guideEnd == -1) {
            return;
        }
        this.isGuideline = true;
        this.horizontalDimensionFixed = true;
        this.verticalDimensionFixed = true;
        if (!(this.widget instanceof p.i)) {
            this.widget = new p.i();
        }
        ((p.i) this.widget).T(this.orientation);
    }

    public c(int i7, int i10) {
        super(i7, i10);
        this.guideBegin = -1;
        this.guideEnd = -1;
        this.guidePercent = -1.0f;
        this.guidelineUseRtl = true;
        this.leftToLeft = -1;
        this.leftToRight = -1;
        this.rightToLeft = -1;
        this.rightToRight = -1;
        this.topToTop = -1;
        this.topToBottom = -1;
        this.bottomToTop = -1;
        this.bottomToBottom = -1;
        this.baselineToBaseline = -1;
        this.baselineToTop = -1;
        this.baselineToBottom = -1;
        this.circleConstraint = -1;
        this.circleRadius = 0;
        this.circleAngle = 0.0f;
        this.startToEnd = -1;
        this.startToStart = -1;
        this.endToStart = -1;
        this.endToEnd = -1;
        this.goneLeftMargin = Integer.MIN_VALUE;
        this.goneTopMargin = Integer.MIN_VALUE;
        this.goneRightMargin = Integer.MIN_VALUE;
        this.goneBottomMargin = Integer.MIN_VALUE;
        this.goneStartMargin = Integer.MIN_VALUE;
        this.goneEndMargin = Integer.MIN_VALUE;
        this.goneBaselineMargin = Integer.MIN_VALUE;
        this.baselineMargin = 0;
        this.widthSet = true;
        this.heightSet = true;
        this.horizontalBias = 0.5f;
        this.verticalBias = 0.5f;
        this.dimensionRatio = null;
        this.dimensionRatioValue = 0.0f;
        this.dimensionRatioSide = 1;
        this.horizontalWeight = -1.0f;
        this.verticalWeight = -1.0f;
        this.horizontalChainStyle = 0;
        this.verticalChainStyle = 0;
        this.matchConstraintDefaultWidth = 0;
        this.matchConstraintDefaultHeight = 0;
        this.matchConstraintMinWidth = 0;
        this.matchConstraintMinHeight = 0;
        this.matchConstraintMaxWidth = 0;
        this.matchConstraintMaxHeight = 0;
        this.matchConstraintPercentWidth = 1.0f;
        this.matchConstraintPercentHeight = 1.0f;
        this.editorAbsoluteX = -1;
        this.editorAbsoluteY = -1;
        this.orientation = -1;
        this.constrainedWidth = false;
        this.constrainedHeight = false;
        this.constraintTag = null;
        this.wrapBehaviorInParent = 0;
        this.horizontalDimensionFixed = true;
        this.verticalDimensionFixed = true;
        this.needsBaseline = false;
        this.isGuideline = false;
        this.isHelper = false;
        this.isInPlaceholder = false;
        this.isVirtualGroup = false;
        this.resolvedLeftToLeft = -1;
        this.resolvedLeftToRight = -1;
        this.resolvedRightToLeft = -1;
        this.resolvedRightToRight = -1;
        this.resolveGoneLeftMargin = Integer.MIN_VALUE;
        this.resolveGoneRightMargin = Integer.MIN_VALUE;
        this.resolvedHorizontalBias = 0.5f;
        this.widget = new p.e();
        this.helped = false;
    }

    public c(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.guideBegin = -1;
        this.guideEnd = -1;
        this.guidePercent = -1.0f;
        this.guidelineUseRtl = true;
        this.leftToLeft = -1;
        this.leftToRight = -1;
        this.rightToLeft = -1;
        this.rightToRight = -1;
        this.topToTop = -1;
        this.topToBottom = -1;
        this.bottomToTop = -1;
        this.bottomToBottom = -1;
        this.baselineToBaseline = -1;
        this.baselineToTop = -1;
        this.baselineToBottom = -1;
        this.circleConstraint = -1;
        this.circleRadius = 0;
        this.circleAngle = 0.0f;
        this.startToEnd = -1;
        this.startToStart = -1;
        this.endToStart = -1;
        this.endToEnd = -1;
        this.goneLeftMargin = Integer.MIN_VALUE;
        this.goneTopMargin = Integer.MIN_VALUE;
        this.goneRightMargin = Integer.MIN_VALUE;
        this.goneBottomMargin = Integer.MIN_VALUE;
        this.goneStartMargin = Integer.MIN_VALUE;
        this.goneEndMargin = Integer.MIN_VALUE;
        this.goneBaselineMargin = Integer.MIN_VALUE;
        this.baselineMargin = 0;
        this.widthSet = true;
        this.heightSet = true;
        this.horizontalBias = 0.5f;
        this.verticalBias = 0.5f;
        this.dimensionRatio = null;
        this.dimensionRatioValue = 0.0f;
        this.dimensionRatioSide = 1;
        this.horizontalWeight = -1.0f;
        this.verticalWeight = -1.0f;
        this.horizontalChainStyle = 0;
        this.verticalChainStyle = 0;
        this.matchConstraintDefaultWidth = 0;
        this.matchConstraintDefaultHeight = 0;
        this.matchConstraintMinWidth = 0;
        this.matchConstraintMinHeight = 0;
        this.matchConstraintMaxWidth = 0;
        this.matchConstraintMaxHeight = 0;
        this.matchConstraintPercentWidth = 1.0f;
        this.matchConstraintPercentHeight = 1.0f;
        this.editorAbsoluteX = -1;
        this.editorAbsoluteY = -1;
        this.orientation = -1;
        this.constrainedWidth = false;
        this.constrainedHeight = false;
        this.constraintTag = null;
        this.wrapBehaviorInParent = 0;
        this.horizontalDimensionFixed = true;
        this.verticalDimensionFixed = true;
        this.needsBaseline = false;
        this.isGuideline = false;
        this.isHelper = false;
        this.isInPlaceholder = false;
        this.isVirtualGroup = false;
        this.resolvedLeftToLeft = -1;
        this.resolvedLeftToRight = -1;
        this.resolvedRightToLeft = -1;
        this.resolvedRightToRight = -1;
        this.resolveGoneLeftMargin = Integer.MIN_VALUE;
        this.resolveGoneRightMargin = Integer.MIN_VALUE;
        this.resolvedHorizontalBias = 0.5f;
        this.widget = new p.e();
        this.helped = false;
    }
}
