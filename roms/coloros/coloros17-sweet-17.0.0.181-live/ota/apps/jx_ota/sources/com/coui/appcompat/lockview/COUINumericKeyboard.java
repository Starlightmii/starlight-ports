package com.coui.appcompat.lockview;

import a0.c;
import a0.e;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import androidx.core.view.t0;
import androidx.dynamicanimation.animation.h;
import com.support.lockview.R$array;
import com.support.lockview.R$attr;
import com.support.lockview.R$color;
import com.support.lockview.R$dimen;
import com.support.lockview.R$drawable;
import com.support.lockview.R$integer;
import com.support.lockview.R$string;
import com.support.lockview.R$style;
import com.support.lockview.R$styleable;
import f2.d;
import g1.g;
import g1.i;
import g1.j;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class COUINumericKeyboard extends View {
    public static final long ALPHA_DELAY = 166;
    public static final long ALPHA_DURATION = 167;
    public static final long ALPHA_OFFSET = 16;
    private static final float BLUR_END_SCALE = 2.0f;
    private static final float BLUR_START_SCALE = 1.0f;
    public static final int CELL_COLUMN_COUNT = 3;
    public static final int CELL_ROW_COUNT = 4;
    public static final float DEFAULT_ALPHA_VALUE = 255.0f;
    private static final int ELEVEN = 11;

    @Deprecated
    public static final int EMPTY_NINE_AND_ELEVEN = 1;
    private static final int FADE_ANIMATOR_TIME = 160;
    private static final int FADE_BLUR_ANIMATOR_TIME = 400;
    private static final float FADE_END_SCALE = 2.5f;
    private static final float FADE_START_SCALE = 2.15f;
    public static final int FONT_VARIATION_DEFAULT = 550;
    public static final int FONT_VARIATION_DEFAULT_PLUS = 200;
    public static final String FONT_VARIATION_SETTINGS = "font_variation_settings";
    private static final float GRADIENT_COLOR_STOP_END = 1.0f;
    private static final float GRADIENT_COLOR_STOP_START = 0.0f;
    private static final float GRADIENT_INNER_STOP_1 = 0.7f;
    private static final float GRADIENT_OUTER_STOP_1 = 0.3f;
    private static final float GRADIENT_OUTER_STOP_3 = 0.8f;
    private static final float INNER_SHADOW_DX = 0.0f;
    private static final float INNER_SHADOW_DY_1 = -8.0f;
    private static final float INNER_SHADOW_DY_2 = 2.0f;
    private static final float INNER_SHADOW_RADIUS_1 = 32.0f;
    private static final float INNER_SHADOW_RADIUS_2 = 8.0f;
    private static final float INNER_SHADOW_STROKE_WIDTH_1 = 20.0f;
    private static final float INNER_SHADOW_STROKE_WIDTH_2 = 12.0f;
    private static final int KEYCODE_0_COLUMN = 1;
    private static final int KEYCODE_0_ROW = 3;
    private static final int LIGHT_EFFECT = 1;
    private static final int NINE = 9;

    @Deprecated
    public static final int RETAIN_ELEVEN = 3;

    @Deprecated
    public static final int RETAIN_NINE = 2;
    private static final int RIPPLE_EFFECT = 0;
    private static final int SHOW_ANIMATOR_TIME = 100;
    private static final float SHOW_END_SCALE = 2.15f;
    private static final float SHOW_START_SCALE = 1.0f;
    private static final float SIDE_STYLE_SPRING_RESPONSE = 0.2f;
    public static final int SIDE_TYPE_DELETE = 1;
    public static final int SIDE_TYPE_FINISH = 2;
    public static final int SIDE_TYPE_NONE = 0;
    private static final String TAG = "COUINumericKeyboard";
    private static final int TEN = 10;
    public static final long TRANSLATE_Y_DURATION = 500;
    public static final long TRANSLATE_Y_OFFSET = 16;

    @Deprecated
    public int NUMERIC;

    @Deprecated
    public int WORD;
    private final AccessibilityManager mAccessibilityManagerService;
    private int mAdditionalPressableArea;
    private Interpolator mAlphaInterpolator;
    private int mBorderLineAlpha;
    private int mBorderLineColor;
    private int mBorderLineHighLightAlpha;
    private int mBorderLineHighLightColor;
    private final Paint mBorderLinePaint;
    private final float mButtonBorderWidth;
    private final Path mButtonPath;
    private int mCellHeight;
    private int mCellWidth;
    private float mCircleMaxAlpha;
    private int mCircleRadius;
    private final Paint mClipPaint;
    private Context mContext;
    private Typeface mCustomTypeface;
    private int mDefaultHeight;
    private int mDefaultWidth;
    public SideStyle mDeleteStyle;
    private boolean mDownState;
    private KeyboardDrawDelegate mDrawDelegate;
    private float mDrawableAlpha;
    private int mDrawableTranslateX;
    private int mDrawableTranslateY;
    private boolean mEnableHapticFeedback;
    private PatternExploreByTouchHelper mExploreByTouchHelper;
    public final SideStyle mFinishStyle;
    public int mFontVariationDefaultPlus;
    private RadialGradient mGradient;
    private RadialGradient mGradient2;
    private boolean mHasCustomTypeface;
    private int mHorizontalSpacing;
    private final int mInnerGradientColor1;
    private final int mInnerGradientColor2;
    private Bitmap mInnerShadowBitmap;
    private Paint mInnerShadowBitmapPaint;
    private InnerShadowHelper mInnerShadowHelper;
    private Matrix mInnerShadowMatrix;
    private boolean mIsLinearMotorVersion;
    private Drawable mKeyboardDelete;
    private int mKeyboardLineColor;
    private int mKeyboardNumberTextAlpha;
    private int mKeyboardNumberTextColor;
    private float mKeyboardNumberTextSize;
    private int[] mKeyboardNumbers;
    private SideStyle mLeftStyle;
    private int mLightShaderRadius;
    private Paint mLinePaint;
    private final int mLowerInnerShadowColor;
    private int mMaxTranslateY;
    private float mNormalAlpha;
    private GradientDrawable mNumberBackground;
    private int mNumberBackgroundAlpha;
    private int mNumberBackgroundColor;
    private int mNumberBackgroundRadius;
    private final RectF mNumberBounds;
    private float mNumberOffsetY;
    private Paint.FontMetrics mNumberTextFontMetrics;
    private TextPaint mNumberTextPaint;
    private OnClickItemListener mOnClickItemListener;
    private final int mOuterGradientColor1;
    private final int mOuterGradientColor2;
    private final int mOuterGradientColor3;
    private Paint mPaint;
    private int mPreVariation;
    private int mPressEffectStyle;
    private int mPressedColor;
    private SideStyle mRightStyle;
    private Path mShadowLayerPath;
    private int mSideBackgroundColor;
    private int mStyle;
    private float mTextAlpha;
    private int mTextTranslateX;
    private int mTextTranslateY;
    private Cell mTouchCell;
    private final RectF mTranslateBounds;
    private Interpolator mTranslateYInterpolator;
    private String mTtfPath;
    private final int mUpperInnerShadowColor;
    private int mVerticalSpacing;
    private int mViewSize;
    private Paint.FontMetricsInt mWordTextFontMetrics;
    private TextPaint mWordTextPaint;
    private Cell[][] sCells;
    private static final Interpolator DEFAULT_OUT_EASE_INTERPOLATOR = new com.coui.appcompat.animation.b(3);
    private static final float GRADIENT_OUTER_STOP_2 = 0.6f;
    private static final Interpolator PATH_INTERPOLATOR = new PathInterpolator(0.0f, 0.0f, GRADIENT_OUTER_STOP_2, 1.0f);

    public class Cell {
        float blurAlpha;
        Drawable blurCircle;
        ValueAnimator blurFadeAnimator;
        float blurScale;
        String cellLettersStr;
        float cellNumberAlpha;
        String cellNumberStr;
        int cellNumberTranslateX;
        int cellNumberTranslateY;
        int column;
        ValueAnimator fadeAnimator;
        float mButtonScale;
        d mButtonScaleHelper;
        float mInnerLightAlpha;
        boolean mInvalidatePaths;
        LightEffectHelper mLightEffectHelper;
        Path mLightEffectPath;
        Path mNumberPaths;
        float normalAlpha;
        Drawable normalCircle;
        float normalScale;
        int pointerId;
        int pressedColor;
        int row;
        ValueAnimator showAnimator;

        /* JADX INFO: Access modifiers changed from: private */
        public void refreshLightEffectDrawPath() {
            if (this.mInvalidatePaths) {
                refreshNumberPaths();
                this.mLightEffectPath.reset();
                this.mLightEffectPath.addOval(-COUINumericKeyboard.this.mLightShaderRadius, -COUINumericKeyboard.this.mLightShaderRadius, COUINumericKeyboard.this.mLightShaderRadius, COUINumericKeyboard.this.mLightShaderRadius, Path.Direction.CCW);
                this.mLightEffectPath.op(this.mNumberPaths, Path.Op.INTERSECT);
                this.mInvalidatePaths = false;
            }
        }

        private void refreshNumberPaths() {
            this.mNumberPaths.reset();
            float centerXForColumn = COUINumericKeyboard.this.getCenterXForColumn(this.column);
            float centerYForRow = COUINumericKeyboard.this.getCenterYForRow(this.row);
            for (int i9 = 0; i9 < 4; i9++) {
                for (int i10 = 0; i10 < 3; i10++) {
                    if ((i9 != 3 || i10 != 0) && ((i9 != 3 || i10 != 2) && (i9 != this.row || i10 != this.column))) {
                        this.mNumberPaths.addOval((COUINumericKeyboard.this.getCenterXForColumn(i10) - (COUINumericKeyboard.this.mNumberBackgroundRadius * COUINumericKeyboard.this.sCells[i9][i10].mButtonScale)) - centerXForColumn, (COUINumericKeyboard.this.getCenterYForRow(i9) - (COUINumericKeyboard.this.mNumberBackgroundRadius * COUINumericKeyboard.this.sCells[i9][i10].mButtonScale)) - centerYForRow, ((COUINumericKeyboard.this.mNumberBackgroundRadius * COUINumericKeyboard.this.sCells[i9][i10].mButtonScale) + COUINumericKeyboard.this.getCenterXForColumn(i10)) - centerXForColumn, ((COUINumericKeyboard.this.mNumberBackgroundRadius * COUINumericKeyboard.this.sCells[i9][i10].mButtonScale) + COUINumericKeyboard.this.getCenterYForRow(i9)) - centerYForRow, Path.Direction.CCW);
                    }
                }
            }
        }

        public boolean equals(Cell cell) {
            if (cell == null) {
                return false;
            }
            if (this == cell) {
                return true;
            }
            return this.row == cell.row && this.column == cell.column;
        }

        public int getColumn() {
            return this.column;
        }

        public int getRow() {
            return this.row;
        }

        public int hashCode() {
            return (this.row * 31) + this.column;
        }

        public void setCellNumberAlpha(float f3) {
            this.cellNumberAlpha = f3;
            COUINumericKeyboard.this.invalidate();
        }

        public void setCellNumberTranslateX(int i9) {
            this.cellNumberTranslateX = i9;
            COUINumericKeyboard.this.invalidate();
        }

        public void setCellNumberTranslateY(int i9) {
            this.cellNumberTranslateY = i9;
            COUINumericKeyboard.this.invalidate();
        }

        public void setCircleColor(int i9) {
            if (i9 != 0) {
                this.pressedColor = i9;
                Drawable drawable = this.normalCircle;
                if (drawable != null) {
                    drawable.mutate().setTint(i9);
                }
                Drawable drawable2 = this.blurCircle;
                if (drawable2 != null) {
                    drawable2.mutate().setTint(i9);
                }
            }
        }

        public String toString() {
            return "row " + this.row + "column " + this.column;
        }

        private Cell(int i9, int i10) {
            this.cellNumberStr = "";
            this.cellLettersStr = "";
            this.cellNumberAlpha = 1.0f;
            this.mButtonScale = 1.0f;
            this.normalAlpha = -1.0f;
            this.blurAlpha = -1.0f;
            this.mInnerLightAlpha = 0.0f;
            this.pointerId = -1;
            this.mLightEffectPath = new Path();
            this.mNumberPaths = new Path();
            this.mInvalidatePaths = true;
            COUINumericKeyboard.this.checkRange(i9, i10);
            this.row = i9;
            this.column = i10;
            if (COUINumericKeyboard.this.mPressEffectStyle == 0) {
                this.normalCircle = COUINumericKeyboard.this.getContext().getDrawable(R$drawable.coui_number_keyboard_normal_circle);
                this.blurCircle = COUINumericKeyboard.this.getContext().getDrawable(R$drawable.coui_number_keyboard_blur_circle);
                this.normalCircle.setTint(COUINumericKeyboard.this.mPressedColor);
                this.blurCircle.setTint(COUINumericKeyboard.this.mPressedColor);
            }
            this.pressedColor = COUINumericKeyboard.this.mPressedColor;
        }

        public boolean equals(Object obj) {
            try {
                return equals((Cell) obj);
            } catch (ClassCastException unused) {
                Log.e(COUINumericKeyboard.TAG, "ClassCastException when equals");
                return false;
            }
        }
    }

    public interface KeyboardDrawDelegate {
        Paint[] getCustomKeyboardPaint(int i9, int i10, RectF rectF);
    }

    public interface OnClickItemListener {
        void onClickLeft();

        void onClickNumber(int i9);

        void onClickRight();
    }

    @Deprecated
    public interface OnItemTouchListener {
        void OnItemTouch();
    }

    @Deprecated
    public interface OnTouchTextListener {
        void onTouchText(int i9);
    }

    @Deprecated
    public interface OnTouchUpListener {
        void OnTouchUp();
    }

    public final class PatternExploreByTouchHelper extends androidx.customview.widget.b {
        private Rect mTempRect;

        public PatternExploreByTouchHelper(View view) {
            super(view);
            this.mTempRect = new Rect();
        }

        private Rect getBoundsForVirtualView(int i9) {
            int centerXForColumn;
            int centerYForRow;
            Rect rect = this.mTempRect;
            if (i9 != -1) {
                Cell cellOf = COUINumericKeyboard.this.of(i9 / 3, i9 % 3);
                centerXForColumn = (int) COUINumericKeyboard.this.getCenterXForColumn(cellOf.column);
                centerYForRow = (int) COUINumericKeyboard.this.getCenterYForRow(cellOf.row);
            } else {
                centerXForColumn = 0;
                centerYForRow = 0;
            }
            rect.left = centerXForColumn - COUINumericKeyboard.this.mCircleRadius;
            rect.right = COUINumericKeyboard.this.mCircleRadius + centerXForColumn;
            rect.top = centerYForRow - COUINumericKeyboard.this.mCircleRadius;
            rect.bottom = COUINumericKeyboard.this.mCircleRadius + centerYForRow;
            return rect;
        }

        private int getVirtualViewIdForHit(float f3, float f10) {
            Cell cellCheckForNewHit = COUINumericKeyboard.this.checkForNewHit(f3, f10);
            if (cellCheckForNewHit == null) {
                return -1;
            }
            int row = (cellCheckForNewHit.getRow() * 3) + cellCheckForNewHit.getColumn();
            if (row == 9) {
                COUINumericKeyboard cOUINumericKeyboard = COUINumericKeyboard.this;
                if (cOUINumericKeyboard.isEmptyStyle(cOUINumericKeyboard.mLeftStyle)) {
                    row = -1;
                }
            }
            if (row == 11) {
                COUINumericKeyboard cOUINumericKeyboard2 = COUINumericKeyboard.this;
                if (cOUINumericKeyboard2.isEmptyStyle(cOUINumericKeyboard2.mRightStyle)) {
                    return -1;
                }
            }
            return row;
        }

        public int getItemCounts() {
            return 12;
        }

        public CharSequence getItemDescription(int i9) {
            if (i9 == 9) {
                COUINumericKeyboard cOUINumericKeyboard = COUINumericKeyboard.this;
                if (!cOUINumericKeyboard.isEmptyStyle(cOUINumericKeyboard.mLeftStyle)) {
                    return COUINumericKeyboard.this.mLeftStyle.mDescription;
                }
            }
            if (i9 == 11) {
                COUINumericKeyboard cOUINumericKeyboard2 = COUINumericKeyboard.this;
                if (!cOUINumericKeyboard2.isEmptyStyle(cOUINumericKeyboard2.mRightStyle)) {
                    return COUINumericKeyboard.this.mRightStyle.mDescription;
                }
            }
            return i9 == -1 ? PatternExploreByTouchHelper.class.getSimpleName() : dc.a.h(new StringBuilder(), COUINumericKeyboard.this.mKeyboardNumbers[i9], "");
        }

        @Override // androidx.customview.widget.b
        public int getVirtualViewAt(float f3, float f10) {
            return getVirtualViewIdForHit(f3, f10);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0020  */
        /* JADX WARN: Code duplicated, block: B:12:0x0024  */
        /* JADX WARN: Code duplicated, block: B:14:0x0030  */
        /* JADX WARN: Code duplicated, block: B:15:0x0038  */
        @Override // androidx.customview.widget.b
        public void getVisibleVirtualViews(List<Integer> list) {
            COUINumericKeyboard cOUINumericKeyboard;
            for (int i9 = 0; i9 < getItemCounts(); i9++) {
                if (i9 == 9) {
                    COUINumericKeyboard cOUINumericKeyboard2 = COUINumericKeyboard.this;
                    if (cOUINumericKeyboard2.isEmptyStyle(cOUINumericKeyboard2.mLeftStyle)) {
                        list.add(-1);
                    } else if (i9 == 11) {
                        cOUINumericKeyboard = COUINumericKeyboard.this;
                        if (cOUINumericKeyboard.isEmptyStyle(cOUINumericKeyboard.mRightStyle)) {
                            list.add(-1);
                        } else {
                            list.add(Integer.valueOf(i9));
                        }
                    } else {
                        list.add(Integer.valueOf(i9));
                    }
                } else if (i9 == 11) {
                    cOUINumericKeyboard = COUINumericKeyboard.this;
                    if (cOUINumericKeyboard.isEmptyStyle(cOUINumericKeyboard.mRightStyle)) {
                        list.add(-1);
                    } else {
                        list.add(Integer.valueOf(i9));
                    }
                } else {
                    list.add(Integer.valueOf(i9));
                }
            }
        }

        public boolean onItemClicked(int i9) {
            invalidateVirtualView(i9);
            if (COUINumericKeyboard.this.isEnabled()) {
                COUINumericKeyboard.this.callback(i9);
                COUINumericKeyboard.this.announceForAccessibility(getItemDescription(i9));
            }
            sendEventForVirtualView(i9, 1);
            return true;
        }

        @Override // androidx.customview.widget.b
        public boolean onPerformActionForVirtualView(int i9, int i10, Bundle bundle) {
            if (i10 != 16) {
                return false;
            }
            return onItemClicked(i9);
        }

        @Override // androidx.core.view.c
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // androidx.customview.widget.b
        public void onPopulateEventForVirtualView(int i9, AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.getText().add(getItemDescription(i9));
        }

        @Override // androidx.customview.widget.b
        public void onPopulateNodeForVirtualView(int i9, e eVar) {
            eVar.j(getItemDescription(i9));
            eVar.h("android.widget.Button");
            eVar.b(c.f20g);
            eVar.f32a.setClickable(true);
            eVar.g(getBoundsForVirtualView(i9));
        }
    }

    public static class SideStyle {
        private float mAlpha;
        private String mDescription;
        private Drawable mDrawable;
        private boolean mIsDisappearing;
        private i mSideStyleAlphaAnimator;
        private String mText;
        private int mTextColor;
        private float mTextSize;
        private int mType;

        public static class Builder {
            private String mDescription;
            private Drawable mDrawable;
            private String mText;
            private int mTextColor;
            private float mTextSize;
            private int mType = 0;

            public SideStyle build() {
                return new SideStyle(this);
            }

            public Builder description(String str) {
                this.mDescription = str;
                return this;
            }

            public Builder drawable(Drawable drawable) {
                this.mDrawable = drawable;
                return this;
            }

            public Builder text(String str) {
                this.mText = str;
                return this;
            }

            public Builder textColor(int i9) {
                this.mTextColor = i9;
                return this;
            }

            public Builder textSize(float f3) {
                this.mTextSize = f3;
                return this;
            }

            public Builder type(int i9) {
                this.mType = i9;
                return this;
            }
        }

        private SideStyle(Builder builder) {
            this.mAlpha = 0.0f;
            this.mSideStyleAlphaAnimator = null;
            this.mIsDisappearing = false;
            this.mDrawable = builder.mDrawable;
            this.mText = builder.mText;
            this.mTextColor = builder.mTextColor;
            this.mTextSize = builder.mTextSize;
            this.mDescription = builder.mDescription;
            this.mType = builder.mType;
        }
    }

    public COUINumericKeyboard(Context context) {
        this(context, null);
    }

    public static void applySideStyleToIconView(SideStyle sideStyle, ImageView imageView) {
        if (sideStyle == null || imageView == null) {
            return;
        }
        if (sideStyle.mDrawable != null) {
            imageView.setImageDrawable(sideStyle.mDrawable);
        }
        if (sideStyle.mDescription != null) {
            imageView.setContentDescription(sideStyle.mDescription);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callback(int i9) {
        OnClickItemListener onClickItemListener = this.mOnClickItemListener;
        if (onClickItemListener != null) {
            if (i9 >= 0 && i9 <= 8) {
                onClickItemListener.onClickNumber(i9 + 1);
            }
            if (i9 == 10) {
                this.mOnClickItemListener.onClickNumber(0);
            }
            if (i9 == 9) {
                this.mOnClickItemListener.onClickLeft();
            }
            if (i9 == 11) {
                this.mOnClickItemListener.onClickRight();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Cell checkForNewHit(float f3, float f10) {
        int columnHit;
        int rowHit = getRowHit(f10);
        if (rowHit >= 0 && (columnHit = getColumnHit(f3)) >= 0) {
            return of(rowHit, columnHit);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkRange(int i9, int i10) {
        if (i9 < 0 || i9 > 3) {
            throw new IllegalArgumentException("row must be in range 0-3");
        }
        if (i10 < 0 || i10 > 2) {
            throw new IllegalArgumentException("column must be in range 0-2");
        }
    }

    private void drawBackground(Canvas canvas, float f3, float f10, int i9, int i10, int i11, float f11) {
        int i12 = this.mNumberBackgroundRadius;
        this.mNumberBackground.setBounds(((int) (f3 - (i12 * f11))) + i10, ((int) (f10 - (i12 * f11))) + i11, ((int) ((i12 * f11) + f3)) + i10, ((int) ((i12 * f11) + f10)) + i11);
        this.mNumberBackground.setAlpha(i9);
        this.mNumberBackground.draw(canvas);
    }

    private void drawCell(Canvas canvas, int i9, int i10) {
        Cell cell = this.sCells[i10][i9];
        float centerXForColumn = getCenterXForColumn(i9);
        float centerYForRow = getCenterYForRow(i10);
        int i11 = (i10 * 3) + i9;
        if (i11 == 9) {
            drawSide(this.mLeftStyle, canvas, centerXForColumn, centerYForRow, cell);
            return;
        }
        if (i11 == 11) {
            drawSide(this.mRightStyle, canvas, centerXForColumn, centerYForRow, cell);
            return;
        }
        if (i11 != -1) {
            this.mNumberTextPaint.setTextSize(this.mKeyboardNumberTextSize * cell.mButtonScale);
            float fMeasureText = this.mNumberTextPaint.measureText(cell.cellNumberStr);
            Paint.FontMetrics fontMetrics = this.mNumberTextFontMetrics;
            float f3 = (centerYForRow - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f)) - this.mNumberOffsetY;
            this.mNumberTextPaint.setAlpha((int) (cell.cellNumberAlpha * this.mKeyboardNumberTextAlpha));
            int i12 = this.mPressEffectStyle;
            if (i12 == 0) {
                this.mNumberBackground.setColor(this.mNumberBackgroundColor);
                drawBackground(canvas, centerXForColumn, centerYForRow, (int) (cell.cellNumberAlpha * this.mNumberBackgroundAlpha), cell.cellNumberTranslateX, cell.cellNumberTranslateY, 1.0f);
            } else if (i12 == 1) {
                KeyboardDrawDelegate keyboardDrawDelegate = this.mDrawDelegate;
                if (keyboardDrawDelegate != null) {
                    RectF rectF = this.mNumberBounds;
                    int i13 = this.mNumberBackgroundRadius;
                    float f10 = cell.mButtonScale;
                    rectF.left = (int) (centerXForColumn - (i13 * f10));
                    rectF.top = (int) (centerYForRow - (i13 * f10));
                    rectF.right = (int) ((i13 * f10) + centerXForColumn);
                    rectF.bottom = (int) ((i13 * f10) + centerYForRow);
                    Paint[] customKeyboardPaint = keyboardDrawDelegate.getCustomKeyboardPaint(i10, i9, rectF);
                    if (customKeyboardPaint != null && customKeyboardPaint.length > 0) {
                        canvas.save();
                        int length = customKeyboardPaint.length;
                        int i14 = 0;
                        while (i14 < length) {
                            Paint paint = customKeyboardPaint[i14];
                            if (paint != null) {
                                paint.setAlpha((int) (paint.getAlpha() * cell.cellNumberAlpha));
                                RectF rectF2 = this.mTranslateBounds;
                                RectF rectF3 = this.mNumberBounds;
                                float f11 = rectF3.left;
                                int i15 = cell.cellNumberTranslateX;
                                rectF2.left = f11 + i15;
                                float f12 = rectF3.top;
                                int i16 = cell.cellNumberTranslateY;
                                rectF2.top = f12 + i16;
                                rectF2.right = rectF3.right + i15;
                                rectF2.bottom = rectF3.bottom + i16;
                                canvas.drawOval(rectF2, paint);
                            }
                            i14++;
                            customKeyboardPaint = customKeyboardPaint;
                        }
                        canvas.restore();
                    }
                }
                drawInnerShadowLayer(canvas, centerXForColumn, centerYForRow, cell, cell.cellNumberTranslateX, cell.cellNumberTranslateY, cell.cellNumberAlpha);
                drawInnerBorder(canvas, centerXForColumn, centerYForRow, cell, cell.cellNumberTranslateX, cell.cellNumberTranslateY, cell.cellNumberAlpha);
            }
            this.mNumberTextPaint.setAlpha((int) (cell.cellNumberAlpha * this.mKeyboardNumberTextAlpha));
            canvas.drawText(cell.cellNumberStr, (centerXForColumn - (fMeasureText / 2.0f)) + cell.cellNumberTranslateX, f3 + cell.cellNumberTranslateY, this.mNumberTextPaint);
        }
    }

    private void drawInnerBorder(Canvas canvas, float f3, float f10, Cell cell, int i9, int i10, float f11) {
        int iSave = canvas.save();
        this.mButtonPath.reset();
        this.mButtonPath.addCircle(f3 + i9, f10 + i10, this.mNumberBackgroundRadius * cell.mButtonScale, Path.Direction.CW);
        canvas.clipPath(this.mButtonPath);
        this.mBorderLinePaint.setStyle(Paint.Style.STROKE);
        this.mBorderLinePaint.setStrokeWidth(this.mButtonBorderWidth * 2.0f);
        if (cell.mInnerLightAlpha > 0.0f) {
            this.mBorderLinePaint.setColor(this.mBorderLineHighLightAlpha);
            this.mBorderLinePaint.setAlpha((int) cell.mInnerLightAlpha);
            this.mBorderLinePaint.setBlendMode(BlendMode.LUMINOSITY);
            canvas.drawPath(this.mButtonPath, this.mBorderLinePaint);
        }
        this.mBorderLinePaint.setColor(this.mBorderLineColor);
        this.mBorderLinePaint.setAlpha((int) (this.mBorderLineAlpha * f11));
        canvas.drawPath(this.mButtonPath, this.mBorderLinePaint);
        canvas.restoreToCount(iSave);
    }

    private void drawInnerShadowLayer(Canvas canvas, float f3, float f10, Cell cell, int i9, int i10, float f11) {
        int iSave = canvas.save();
        if (this.mInnerShadowBitmapPaint == null) {
            this.mInnerShadowBitmapPaint = new Paint();
        }
        this.mInnerShadowBitmapPaint.setAlpha((int) (f11 * 255.0f));
        Matrix matrix = this.mInnerShadowMatrix;
        if (matrix == null) {
            this.mInnerShadowMatrix = new Matrix();
        } else {
            matrix.reset();
        }
        Matrix matrix2 = this.mInnerShadowMatrix;
        float f12 = cell.mButtonScale;
        matrix2.postScale(f12, f12);
        Matrix matrix3 = this.mInnerShadowMatrix;
        float f13 = f3 + i9;
        int i11 = this.mNumberBackgroundRadius;
        float f14 = cell.mButtonScale;
        matrix3.postTranslate(f13 - (i11 * f14), (f10 + i10) - (i11 * f14));
        canvas.drawBitmap(this.mInnerShadowBitmap, this.mInnerShadowMatrix, this.mInnerShadowBitmapPaint);
        canvas.clipPath(this.mShadowLayerPath);
        canvas.restoreToCount(iSave);
    }

    private void drawLightEffect(Canvas canvas, int i9, int i10) {
        Cell cell = this.sCells[i10][i9];
        if (cell == null || getTouchIndex(cell) == -1 || cell.mInnerLightAlpha <= 0.0f) {
            return;
        }
        cell.refreshLightEffectDrawPath();
        float centerXForColumn = getCenterXForColumn(cell.column);
        float centerYForRow = getCenterYForRow(cell.row);
        canvas.save();
        canvas.translate(centerXForColumn, centerYForRow);
        cell.mLightEffectHelper.drawLightEffect(canvas, cell.mButtonScale, cell.mLightEffectPath, this.mClipPaint, 0.0f, 0.0f);
        canvas.restore();
    }

    private void drawPressCircle(Canvas canvas, int i9, int i10) {
        Cell cell = this.sCells[i10][i9];
        if (cell != null) {
            float centerXForColumn = getCenterXForColumn(cell.column);
            float centerYForRow = getCenterYForRow(cell.row);
            if (getTouchIndex(cell) != -1) {
                if (cell.normalAlpha >= 0.0f || cell.blurAlpha >= 0.0f) {
                    int i11 = this.mCircleRadius;
                    int i12 = (int) (centerXForColumn - i11);
                    int i13 = (int) (centerYForRow - i11);
                    int i14 = (int) (i11 + centerXForColumn);
                    int i15 = (int) (i11 + centerYForRow);
                    canvas.save();
                    int i16 = this.mPressedColor;
                    if (i16 != cell.pressedColor) {
                        cell.setCircleColor(i16);
                    }
                    float f3 = cell.normalScale;
                    canvas.scale(f3, f3, centerXForColumn, centerYForRow);
                    cell.normalCircle.setAlpha((int) Math.max(0.0f, cell.normalAlpha * 255.0f));
                    cell.normalCircle.setBounds(i12, i13, i14, i15);
                    cell.normalCircle.draw(canvas);
                    canvas.restore();
                    canvas.save();
                    float f10 = cell.blurScale;
                    canvas.scale(f10, f10, centerXForColumn, centerYForRow);
                    cell.blurCircle.setBounds(i12, i13, i14, i15);
                    cell.blurCircle.setAlpha((int) Math.max(0.0f, cell.blurAlpha * 255.0f));
                    cell.blurCircle.draw(canvas);
                    canvas.restore();
                    if (cell.normalAlpha == 0.0f) {
                        cell.normalAlpha = -1.0f;
                    }
                    if (cell.blurAlpha == 0.0f) {
                        cell.blurAlpha = -1.0f;
                    }
                }
            }
        }
    }

    private void drawSide(SideStyle sideStyle, Canvas canvas, float f3, float f10, Cell cell) {
        if (isEmptyStyle(sideStyle)) {
            return;
        }
        this.mNumberBackground.setColor(this.mSideBackgroundColor);
        if (sideStyle.mDrawable != null) {
            int intrinsicWidth = (int) (f3 - ((sideStyle.mDrawable.getIntrinsicWidth() * cell.mButtonScale) / 2.0f));
            int intrinsicWidth2 = (int) ((sideStyle.mDrawable.getIntrinsicWidth() * cell.mButtonScale) + intrinsicWidth);
            int intrinsicHeight = (int) (f10 - ((sideStyle.mDrawable.getIntrinsicHeight() * cell.mButtonScale) / 2.0f));
            int intrinsicHeight2 = (int) ((sideStyle.mDrawable.getIntrinsicHeight() * cell.mButtonScale) + intrinsicHeight);
            drawBackground(canvas, f3, f10, (int) (sideStyle.mAlpha * this.mDrawableAlpha), this.mDrawableTranslateX, this.mDrawableTranslateY, cell.mButtonScale);
            Drawable drawable = sideStyle.mDrawable;
            int i9 = this.mDrawableTranslateX;
            int i10 = this.mDrawableTranslateY;
            drawable.setBounds(intrinsicWidth + i9, intrinsicHeight + i10, intrinsicWidth2 + i9, intrinsicHeight2 + i10);
            sideStyle.mDrawable.setAlpha((int) (sideStyle.mAlpha * this.mDrawableAlpha));
            sideStyle.mDrawable.draw(canvas);
        } else if (!TextUtils.isEmpty(sideStyle.mText)) {
            this.mWordTextPaint.setTextSize(sideStyle.mTextSize * cell.mButtonScale);
            this.mWordTextPaint.setColor(sideStyle.mTextColor);
            this.mWordTextPaint.setAlpha((int) (sideStyle.mAlpha * this.mTextAlpha));
            float fMeasureText = this.mWordTextPaint.measureText(sideStyle.mText);
            Paint.FontMetricsInt fontMetricsInt = this.mWordTextPaint.getFontMetricsInt();
            this.mWordTextFontMetrics = fontMetricsInt;
            float f11 = f10 - ((fontMetricsInt.descent + fontMetricsInt.ascent) / 2);
            drawBackground(canvas, f3, f10, (int) (sideStyle.mAlpha * this.mTextAlpha), this.mTextTranslateX, this.mTextTranslateY, cell.mButtonScale);
            canvas.drawText(sideStyle.mText, (f3 - (fMeasureText / 2.0f)) + this.mTextTranslateX, f11 + this.mTextTranslateY, this.mWordTextPaint);
        }
        if (this.mPressEffectStyle == 1) {
            drawInnerBorder(canvas, f3, f10, cell, 0, 0, 0.0f);
        }
    }

    private void ensureButtonScaleAnimator(final Cell cell) {
        if (cell != null && cell.mButtonScaleHelper == null) {
            d dVar = new d(getContext());
            cell.mButtonScaleHelper = dVar;
            dVar.f8795e = new f2.c() { // from class: com.coui.appcompat.lockview.COUINumericKeyboard.5
                @Override // f2.c
                public int getTargetHeight() {
                    return COUINumericKeyboard.this.mNumberBackgroundRadius * 2;
                }

                @Override // f2.c
                public int getTargetWidth() {
                    return COUINumericKeyboard.this.mNumberBackgroundRadius * 2;
                }

                @Override // f2.c
                public void onScaleUpdate(float f3) {
                    Cell cell2 = cell;
                    cell2.mButtonScale = f3;
                    COUINumericKeyboard.this.invalidatePaths(cell2);
                    COUINumericKeyboard.this.invalidate();
                }
            };
        }
    }

    private void ensureLightEffectAnimator(final Cell cell) {
        if (cell != null && cell.mLightEffectHelper == null) {
            LightEffectHelper lightEffectHelper = new LightEffectHelper(this, this.mNumberBackgroundRadius, this.mLightShaderRadius, this.mGradient2, this.mGradient);
            cell.mLightEffectHelper = lightEffectHelper;
            lightEffectHelper.setCallback(new LightEffectHelper.LightEffectHelperCallback() { // from class: com.coui.appcompat.lockview.COUINumericKeyboard.4
                @Override // com.coui.appcompat.lockview.LightEffectHelper.LightEffectHelperCallback
                public void onInnerLightUpdate(float f3) {
                    cell.mInnerLightAlpha = f3;
                }
            });
        }
    }

    private void ensureRightStyleAnimator(final SideStyle sideStyle) {
        if (sideStyle.mSideStyleAlphaAnimator == null) {
            j jVar = new j();
            jVar.a(0.0f);
            jVar.b(SIDE_STYLE_SPRING_RESPONSE);
            sideStyle.mSideStyleAlphaAnimator = new i(new h(sideStyle.mAlpha));
            sideStyle.mSideStyleAlphaAnimator.x = jVar;
            sideStyle.mSideStyleAlphaAnimator.b(new g() { // from class: com.coui.appcompat.lockview.a
                @Override // g1.g
                public final void a(g1.h hVar, float f3, float f10) {
                    this.f3823a.lambda$ensureRightStyleAnimator$0(sideStyle, hVar, f3, f10);
                }
            });
        }
    }

    private void executeLightEffectAnimator(Cell cell, boolean z10) {
        if (cell != null) {
            ensureLightEffectAnimator(cell);
            ensureButtonScaleAnimator(cell);
            cell.mLightEffectHelper.executeLightEffectAnimator(z10);
            cell.mButtonScaleHelper.a(z10);
            if (z10) {
                return;
            }
            cell.pointerId = -1;
        }
    }

    private Cell findCellByPointerId(int i9) {
        for (int i10 = 0; i10 < 4; i10++) {
            for (int i11 = 0; i11 < 3; i11++) {
                Cell cell = this.sCells[i10][i11];
                if (cell.pointerId == i9) {
                    return cell;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCenterXForColumn(int i9) {
        float paddingLeft = getPaddingLeft();
        int i10 = this.mCellWidth;
        return (i10 / 2.0f) + paddingLeft + (i10 * i9) + (this.mHorizontalSpacing * i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCenterYForRow(int i9) {
        float paddingTop = getPaddingTop();
        int i10 = this.mCellHeight;
        return (i10 / 2.0f) + paddingTop + (i10 * i9) + (this.mVerticalSpacing * i9);
    }

    private int getColumnHit(float f3) {
        for (int i9 = 0; i9 < 3; i9++) {
            int centerXForColumn = (int) getCenterXForColumn(i9);
            int iMax = Math.max(0, Math.min(this.mHorizontalSpacing / 2, this.mAdditionalPressableArea));
            int iMax2 = Math.max((centerXForColumn - (this.mCellWidth / 2)) - iMax, 0);
            int i10 = (this.mCellWidth / 2) + centerXForColumn + iMax;
            if (iMax2 <= f3 && f3 <= i10) {
                return i9;
            }
        }
        return -1;
    }

    private int[] getDeleteCellIndex() {
        SideStyle sideStyle = this.mLeftStyle;
        if (sideStyle != null && sideStyle.mType == 1) {
            return new int[]{0, 3};
        }
        SideStyle sideStyle2 = this.mRightStyle;
        if (sideStyle2 == null || sideStyle2.mType != 1) {
            return null;
        }
        return new int[]{2, 3};
    }

    private int[] getFinishCellIndex() {
        SideStyle sideStyle = this.mLeftStyle;
        if (sideStyle != null && sideStyle.mType == 2) {
            return new int[]{0, 3};
        }
        SideStyle sideStyle2 = this.mRightStyle;
        if (sideStyle2 == null || sideStyle2.mType != 2) {
            return null;
        }
        return new int[]{2, 3};
    }

    private float[] getKeyboardNumberPosition(int i9) {
        int i10;
        int i11 = 3;
        if (i9 >= 8 && i9 <= 16) {
            int i12 = i9 - 8;
            i10 = i12 % 3;
            i11 = i12 / 3;
        } else if (i9 >= 145 && i9 <= 153) {
            int i13 = i9 - 145;
            i10 = i13 % 3;
            i11 = i13 / 3;
        } else if (i9 == 67) {
            int[] deleteCellIndex = getDeleteCellIndex();
            if (deleteCellIndex == null || deleteCellIndex.length != 2) {
                return new float[]{-1.0f, -1.0f};
            }
            i10 = deleteCellIndex[0];
            i11 = deleteCellIndex[1];
        } else if (i9 == 7 || i9 == 144) {
            i10 = 1;
        } else {
            if (i9 != 66 && i9 != FADE_ANIMATOR_TIME) {
                return new float[]{-1.0f, -1.0f};
            }
            int[] finishCellIndex = getFinishCellIndex();
            if (finishCellIndex == null || finishCellIndex.length != 2) {
                return new float[]{-1.0f, -1.0f};
            }
            i10 = finishCellIndex[0];
            i11 = finishCellIndex[1];
        }
        Cell cell = this.sCells[i11][i10];
        float centerXForColumn = getCenterXForColumn(i10);
        float centerYForRow = getCenterYForRow(i11);
        Paint.FontMetrics fontMetrics = this.mNumberTextFontMetrics;
        return new float[]{centerXForColumn + cell.cellNumberTranslateX, (centerYForRow - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f)) + cell.cellNumberTranslateY};
    }

    private int getRowHit(float f3) {
        for (int i9 = 0; i9 < 4; i9++) {
            int centerYForRow = (int) getCenterYForRow(i9);
            int iMax = Math.max(0, Math.min(this.mVerticalSpacing / 2, this.mAdditionalPressableArea));
            int iMax2 = Math.max((centerYForRow - (this.mCellHeight / 2)) - iMax, 0);
            int i10 = (this.mCellHeight / 2) + centerYForRow + iMax;
            if (iMax2 <= f3 && f3 <= i10) {
                return i9;
            }
        }
        return -1;
    }

    private Typeface getTypeface(int[] iArr) {
        Typeface typeface = Typeface.DEFAULT;
        if (iArr[0] == 0) {
            return new Typeface.Builder(this.mTtfPath).build();
        }
        return new Typeface.Builder(this.mTtfPath).setFontVariationSettings(androidx.view.e.f(iArr[1] + this.mFontVariationDefaultPlus, "'wght' ")).build();
    }

    private synchronized void handleActionCancel(int i9) {
        try {
            Cell cellFindCellByPointerId = findCellByPointerId(i9);
            int i10 = this.mPressEffectStyle;
            if (i10 == 0) {
                initFadeAnimator(cellFindCellByPointerId);
            } else if (i10 == 1) {
                executeLightEffectAnimator(cellFindCellByPointerId, false);
            }
            int touchIndex = getTouchIndex(cellFindCellByPointerId);
            if (this.mAccessibilityManagerService.isTouchExplorationEnabled() && cellFindCellByPointerId != null) {
                this.mExploreByTouchHelper.invalidateRoot();
                if (this.mEnableHapticFeedback && touchIndex != -1) {
                    setTouchFeedback();
                }
            }
            invalidate();
        } catch (Throwable th) {
            throw th;
        }
    }

    private void handleActionDown(MotionEvent motionEvent, int i9) {
        handleActionDown(motionEvent.getX(i9), motionEvent.getY(i9), motionEvent.getPointerId(i9));
    }

    private void handleActionMove(MotionEvent motionEvent, int i9) {
        int iFindPointerIndex = motionEvent.findPointerIndex(i9);
        if (iFindPointerIndex >= 0) {
            handleActionMove(motionEvent.getX(iFindPointerIndex), motionEvent.getY(iFindPointerIndex), i9);
        }
    }

    private void handleActionUp(MotionEvent motionEvent, int i9) {
        handleActionUp(motionEvent.getX(i9), motionEvent.getY(i9), motionEvent.getPointerId(i9));
    }

    private void handleKeyEvent(int i9, boolean z10) {
        if (isValidKeyCode(i9)) {
            float[] keyboardNumberPosition = getKeyboardNumberPosition(i9);
            if (z10) {
                handleActionDown(keyboardNumberPosition[0], keyboardNumberPosition[1], -1);
            } else {
                handleActionUp(keyboardNumberPosition[0], keyboardNumberPosition[1], -1);
            }
        }
    }

    private void initCellAnim(Cell cell, List<Animator> list, int i9) {
        cell.setCellNumberAlpha(0.0f);
        cell.setCellNumberTranslateY(this.mMaxTranslateY);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(cell, "cellNumberAlpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setStartDelay((((long) ((i9 == 10 && isEmptyStyle(this.mLeftStyle)) ? i9 - 1 : i9)) * 16) + 166);
        objectAnimatorOfFloat.setDuration(167L);
        objectAnimatorOfFloat.setInterpolator(this.mAlphaInterpolator);
        list.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(cell, "cellNumberTranslateY", this.mMaxTranslateY, 0);
        if (i9 == 10 && isEmptyStyle(this.mLeftStyle)) {
            i9--;
        }
        objectAnimatorOfInt.setStartDelay(16 * ((long) i9));
        objectAnimatorOfInt.setDuration(500L);
        objectAnimatorOfInt.setInterpolator(this.mTranslateYInterpolator);
        list.add(objectAnimatorOfInt);
    }

    private void initFadeAnimator(final Cell cell) {
        if (cell == null) {
            return;
        }
        cell.pointerId = -1;
        if (cell.fadeAnimator == null) {
            ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("scaleHolder", 2.15f, FADE_END_SCALE), PropertyValuesHolder.ofFloat("alphaHolder", this.mCircleMaxAlpha, 0.0f));
            valueAnimatorOfPropertyValuesHolder.setDuration(160L);
            valueAnimatorOfPropertyValuesHolder.setInterpolator(PATH_INTERPOLATOR);
            valueAnimatorOfPropertyValuesHolder.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUINumericKeyboard.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    Cell cell2 = cell;
                    if (cell2 == null) {
                        return;
                    }
                    cell2.normalAlpha = ((Float) valueAnimator.getAnimatedValue("alphaHolder")).floatValue();
                    cell.normalScale = ((Float) valueAnimator.getAnimatedValue("scaleHolder")).floatValue();
                    COUINumericKeyboard.this.invalidate();
                }
            });
            cell.fadeAnimator = valueAnimatorOfPropertyValuesHolder;
        }
        if (cell.blurFadeAnimator == null) {
            ValueAnimator valueAnimatorOfPropertyValuesHolder2 = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofKeyframe("blurAlpha", Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.5f, this.mCircleMaxAlpha), Keyframe.ofFloat(1.0f, 0.0f)), PropertyValuesHolder.ofFloat("blurScale", 1.0f, 2.0f));
            valueAnimatorOfPropertyValuesHolder2.setDuration(400L);
            valueAnimatorOfPropertyValuesHolder2.setInterpolator(PATH_INTERPOLATOR);
            valueAnimatorOfPropertyValuesHolder2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUINumericKeyboard.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    Cell cell2 = cell;
                    if (cell2 == null) {
                        return;
                    }
                    cell2.blurAlpha = ((Float) valueAnimator.getAnimatedValue("blurAlpha")).floatValue();
                    cell.blurScale = ((Float) valueAnimator.getAnimatedValue("blurScale")).floatValue();
                    COUINumericKeyboard.this.invalidate();
                }
            });
            cell.blurFadeAnimator = valueAnimatorOfPropertyValuesHolder2;
        }
        ValueAnimator valueAnimator = cell.showAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            cell.showAnimator.end();
        }
        cell.fadeAnimator.start();
        cell.blurFadeAnimator.start();
    }

    private void initInnerShadowBitmap() {
        Path path = this.mShadowLayerPath;
        if (path == null) {
            this.mShadowLayerPath = new Path();
        } else {
            path.reset();
        }
        Path path2 = this.mShadowLayerPath;
        int i9 = this.mNumberBackgroundRadius;
        path2.addCircle(i9, i9, i9, Path.Direction.CCW);
        InnerShadowHelper innerShadowHelper = this.mInnerShadowHelper;
        if (innerShadowHelper == null) {
            this.mInnerShadowHelper = new InnerShadowHelper(this.mCellWidth, this.mCellHeight);
        } else {
            innerShadowHelper.reset();
        }
        this.mInnerShadowHelper.addInnerShadowLayer(INNER_SHADOW_RADIUS_1, 0.0f, INNER_SHADOW_DY_1, this.mUpperInnerShadowColor, 0, INNER_SHADOW_STROKE_WIDTH_1, this.mShadowLayerPath);
        this.mInnerShadowHelper.addInnerShadowLayer(INNER_SHADOW_RADIUS_2, 0.0f, 2.0f, this.mLowerInnerShadowColor, 0, INNER_SHADOW_STROKE_WIDTH_2, this.mShadowLayerPath);
        this.mInnerShadowBitmap = this.mInnerShadowHelper.createInnerShadowBitmap();
    }

    private void initPaint() {
        Paint paint = new Paint(5);
        this.mPaint = paint;
        paint.setColor(this.mPressedColor);
        this.mPaint.setMaskFilter(new BlurMaskFilter(INNER_SHADOW_STROKE_WIDTH_1, BlurMaskFilter.Blur.NORMAL));
        this.mPaint.setAlpha(0);
        this.mNumberTextPaint.setTextSize(this.mKeyboardNumberTextSize);
        this.mNumberTextPaint.setColor(this.mKeyboardNumberTextColor);
        this.mNumberTextPaint.setAntiAlias(true);
        this.mKeyboardNumberTextAlpha = this.mNumberTextPaint.getAlpha();
        if (this.mHasCustomTypeface) {
            Typeface typeface = this.mCustomTypeface;
            if (typeface != null) {
                this.mNumberTextPaint.setTypeface(typeface);
                invalidate();
            }
        } else {
            updateNumberTextTypeface();
        }
        this.mNumberTextFontMetrics = this.mNumberTextPaint.getFontMetrics();
        this.mLinePaint.setColor(this.mKeyboardLineColor);
        this.mLinePaint.setAntiAlias(true);
        this.mLinePaint.setStyle(Paint.Style.STROKE);
        this.mWordTextPaint.setFakeBoldText(true);
        this.mWordTextPaint.setAntiAlias(true);
    }

    private void initRadialGradient() {
        int[] iArr = {0, this.mOuterGradientColor1, this.mOuterGradientColor2, this.mOuterGradientColor3, 0};
        float[] fArr = {0.0f, GRADIENT_OUTER_STOP_1, GRADIENT_OUTER_STOP_2, GRADIENT_OUTER_STOP_3, 1.0f};
        float f3 = this.mLightShaderRadius;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.mGradient = new RadialGradient(0.0f, 0.0f, f3, iArr, fArr, tileMode);
        this.mGradient2 = new RadialGradient(0.0f, 0.0f, this.mNumberBackgroundRadius, new int[]{0, this.mInnerGradientColor1, this.mInnerGradientColor2}, new float[]{0.0f, GRADIENT_INNER_STOP_1, 1.0f}, tileMode);
    }

    private void initShowAnimator(final Cell cell) {
        if (cell == null) {
            return;
        }
        if (cell.showAnimator == null) {
            ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("scaleHolder", 1.0f, 2.15f), PropertyValuesHolder.ofFloat("alphaHolder", 0.0f, this.mCircleMaxAlpha));
            valueAnimatorOfPropertyValuesHolder.setDuration(100L);
            valueAnimatorOfPropertyValuesHolder.setInterpolator(DEFAULT_OUT_EASE_INTERPOLATOR);
            valueAnimatorOfPropertyValuesHolder.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUINumericKeyboard.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    Cell cell2 = cell;
                    if (cell2 == null) {
                        return;
                    }
                    cell2.normalAlpha = ((Float) valueAnimator.getAnimatedValue("alphaHolder")).floatValue();
                    cell.normalScale = ((Float) valueAnimator.getAnimatedValue("scaleHolder")).floatValue();
                    COUINumericKeyboard.this.invalidate();
                }
            });
            cell.showAnimator = valueAnimatorOfPropertyValuesHolder;
        }
        cell.showAnimator.removeAllListeners();
        if (cell.showAnimator.isRunning()) {
            cell.showAnimator.end();
        }
        ValueAnimator valueAnimator = cell.fadeAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            cell.fadeAnimator.end();
        }
        cell.showAnimator.start();
    }

    private void initSideAnim(SideStyle sideStyle, List<Animator> list, int i9) {
        if (isEmptyStyle(sideStyle)) {
            return;
        }
        if (sideStyle.mDrawable != null) {
            setDrawableAlpha(0.0f);
            setDrawableTranslateY(this.mMaxTranslateY);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "drawableAlpha", 0.0f, 1.0f);
            long j2 = ((long) i9) * 16;
            objectAnimatorOfFloat.setStartDelay(166 + j2);
            objectAnimatorOfFloat.setDuration(167L);
            objectAnimatorOfFloat.setInterpolator(this.mAlphaInterpolator);
            list.add(objectAnimatorOfFloat);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "drawableTranslateY", this.mMaxTranslateY, 0);
            objectAnimatorOfInt.setStartDelay(j2);
            objectAnimatorOfInt.setDuration(500L);
            objectAnimatorOfInt.setInterpolator(this.mTranslateYInterpolator);
            list.add(objectAnimatorOfInt);
            return;
        }
        if (TextUtils.isEmpty(sideStyle.mText)) {
            return;
        }
        setTextAlpha(0.0f);
        setTextTranslateY(this.mMaxTranslateY);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "textAlpha", 0.0f, 1.0f);
        long j3 = ((long) i9) * 16;
        objectAnimatorOfFloat2.setStartDelay(166 + j3);
        objectAnimatorOfFloat2.setDuration(167L);
        objectAnimatorOfFloat2.setInterpolator(this.mAlphaInterpolator);
        list.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(this, "textTranslateY", this.mMaxTranslateY, 0);
        objectAnimatorOfInt2.setStartDelay(j3);
        objectAnimatorOfInt2.setDuration(500L);
        objectAnimatorOfInt2.setInterpolator(this.mTranslateYInterpolator);
        list.add(objectAnimatorOfInt2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void invalidatePaths(Cell cell) {
        Cell cell2;
        int i9;
        if (cell == null) {
            return;
        }
        for (int i10 = 0; i10 < 4; i10++) {
            for (int i11 = 0; i11 < 3; i11++) {
                int i12 = cell.row;
                if ((i10 != i12 || i11 != cell.column) && (i9 = (cell2 = this.sCells[i10][i11]).row) >= i12 - 1) {
                    int i13 = cell2.column;
                    int i14 = cell.column;
                    if (i13 >= i14 - 1 && i9 <= i12 + 1 && i13 <= i14 + 1) {
                        cell2.mInvalidatePaths = true;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isEmptyStyle(SideStyle sideStyle) {
        return sideStyle == null || (sideStyle.mDrawable == null && TextUtils.isEmpty(sideStyle.mText)) || sideStyle.mAlpha == 0.0f;
    }

    private boolean isMultiPointerEvent(MotionEvent motionEvent) {
        return motionEvent.getPointerId(motionEvent.getActionIndex()) > 0;
    }

    private boolean isValidKeyCode(int i9) {
        return (i9 >= 7 && i9 <= 16) || (i9 >= 144 && i9 <= 153) || i9 == 67 || i9 == 66 || i9 == FADE_ANIMATOR_TIME;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureRightStyleAnimator$0(SideStyle sideStyle, g1.h hVar, float f3, float f10) {
        sideStyle.mAlpha = f3;
        invalidate();
    }

    private boolean needFadeWhenDisabled(int i9) {
        return this.mNormalAlpha > 0.0f && (1 == i9 || 3 == i9 || i9 == 0);
    }

    private void setTouchFeedback() {
        if (this.mIsLinearMotorVersion) {
            performHapticFeedback(302);
        } else {
            performHapticFeedback(301);
        }
    }

    private void setTouchSoundFeedBack() {
        playSoundEffect(0);
    }

    private void showSideStyle(SideStyle sideStyle, boolean z10) {
        if (sideStyle == null) {
            return;
        }
        ensureRightStyleAnimator(sideStyle);
        sideStyle.mSideStyleAlphaAnimator.k(z10 ? 255.0f : 0.0f);
        sideStyle.mIsDisappearing = !z10;
    }

    private void updateNumberTextTypeface() {
        int[] statusAndVariation = getStatusAndVariation();
        if (statusAndVariation == null) {
            return;
        }
        this.mNumberTextPaint.setFontVariationSettings(androidx.view.e.f(statusAndVariation[1] + this.mFontVariationDefaultPlus, "'wght' "));
        invalidate();
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.mExploreByTouchHelper.dispatchHoverEvent(motionEvent) | super.dispatchHoverEvent(motionEvent);
    }

    public AnimatorSet getEnterAnim() {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < 4; i9++) {
            for (int i10 = 0; i10 < 3; i10++) {
                Cell cellOf = of(i9, i10);
                int i11 = (i9 * 3) + i10;
                if (i11 == 9) {
                    initSideAnim(this.mLeftStyle, arrayList, i11);
                } else if (i11 == 11) {
                    SideStyle sideStyle = this.mRightStyle;
                    if (isEmptyStyle(this.mLeftStyle)) {
                        i11--;
                    }
                    initSideAnim(sideStyle, arrayList, i11);
                } else {
                    initCellAnim(cellOf, arrayList, i11);
                }
            }
        }
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    public int[] getStatusAndVariation() {
        int i9 = Settings.System.getInt(this.mContext.getContentResolver(), FONT_VARIATION_SETTINGS, FONT_VARIATION_DEFAULT);
        int[] iArr = {(61440 & i9) >> 12, i9 & 4095};
        int i10 = this.mPreVariation;
        int i11 = iArr[1];
        if (i10 == i11) {
            return null;
        }
        this.mPreVariation = i11;
        return iArr;
    }

    @Deprecated
    public int getTouchIndex() {
        return 0;
    }

    public boolean isTactileFeedbackEnabled() {
        return this.mEnableHapticFeedback;
    }

    public synchronized Cell of(int i9, int i10) {
        checkRange(i9, i10);
        return this.sCells[i9][i10];
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.mHasCustomTypeface) {
            return;
        }
        updateNumberTextTypeface();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.mPaint != null) {
            this.mPaint = null;
        }
        if (this.mTouchCell != null) {
            this.mTouchCell = null;
        }
        this.mDownState = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i9 = this.mPressEffectStyle;
        if (i9 == 0) {
            for (int i10 = 0; i10 < 4; i10++) {
                for (int i11 = 0; i11 < 3; i11++) {
                    drawPressCircle(canvas, i11, i10);
                    drawCell(canvas, i11, i10);
                }
            }
            return;
        }
        if (i9 != 1) {
            return;
        }
        for (int i12 = 0; i12 < 4; i12++) {
            for (int i13 = 0; i13 < 3; i13++) {
                drawCell(canvas, i13, i12);
            }
        }
        for (int i14 = 0; i14 < 4; i14++) {
            for (int i15 = 0; i15 < 3; i15++) {
                drawLightEffect(canvas, i15, i14);
            }
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        if (this.mAccessibilityManagerService.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7) {
                motionEvent.setAction(2);
            } else if (action == 9) {
                motionEvent.setAction(0);
            } else if (action == 10) {
                motionEvent.setAction(1);
            }
            onTouchEvent(motionEvent);
            motionEvent.setAction(action);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i9, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() == 0) {
            handleKeyEvent(i9, true);
        }
        return super.onKeyDown(i9, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i9, KeyEvent keyEvent) {
        if (keyEvent.getScanCode() != 0) {
            handleKeyEvent(i9, false);
        }
        return super.onKeyUp(i9, keyEvent);
    }

    @Override // android.view.View
    public void onMeasure(int i9, int i10) {
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i10);
        if (mode == Integer.MIN_VALUE) {
            size = this.mDefaultWidth;
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = this.mDefaultHeight;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i9, int i10, int i11, int i12) {
        int i13 = this.mViewSize;
        this.mCellWidth = i13;
        this.mCellHeight = i13;
        this.mNumberBackgroundRadius = i13 / 2;
        this.mHorizontalSpacing = (((getWidth() - getPaddingLeft()) - getPaddingRight()) - (this.mCellWidth * 3)) / 2;
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int i14 = this.mCellHeight;
        this.mVerticalSpacing = (height - (i14 * 4)) / 3;
        this.mCircleRadius = i14 / 2;
        if (i9 <= 0 || i10 <= 0 || this.mPressEffectStyle != 1) {
            return;
        }
        initRadialGradient();
        initInnerShadowBitmap();
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bf  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        int actionMasked = motionEvent.getActionMasked();
        if (!isEnabled()) {
            if (needFadeWhenDisabled(actionMasked)) {
                int pointerCount = motionEvent.getPointerCount();
                for (int i9 = 0; i9 < pointerCount; i9++) {
                    handleActionCancel(motionEvent.getPointerId(i9));
                }
            }
            return false;
        }
        Cell cellCheckForNewHit = checkForNewHit(motionEvent.getX(actionIndex), motionEvent.getY(actionIndex));
        int touchIndex = getTouchIndex(cellCheckForNewHit);
        if (touchIndex == 9 && this.mLeftStyle.mSideStyleAlphaAnimator != null && this.mLeftStyle.mSideStyleAlphaAnimator.f9042i && this.mLeftStyle.mIsDisappearing) {
            return true;
        }
        if (touchIndex == 11 && this.mRightStyle.mSideStyleAlphaAnimator != null && this.mRightStyle.mSideStyleAlphaAnimator.f9042i && this.mRightStyle.mIsDisappearing) {
            return true;
        }
        if (touchIndex != -1 && cellCheckForNewHit != null && cellCheckForNewHit.cellNumberAlpha < 1.0f) {
            return true;
        }
        if (actionMasked == 0) {
            this.mDownState = true;
            handleActionDown(motionEvent, actionIndex);
        } else if (actionMasked == 1) {
            this.mDownState = false;
            handleActionUp(motionEvent, actionIndex);
        } else if (actionMasked == 2) {
            int pointerCount2 = motionEvent.getPointerCount();
            for (int i10 = 0; i10 < pointerCount2; i10++) {
                handleActionMove(motionEvent, motionEvent.getPointerId(i10));
            }
        } else if (actionMasked == 3) {
            int pointerCount3 = motionEvent.getPointerCount();
            for (int i11 = 0; i11 < pointerCount3; i11++) {
                handleActionCancel(motionEvent.getPointerId(i11));
            }
            this.mDownState = false;
        } else if (actionMasked == 5) {
            this.mDownState = true;
            handleActionDown(motionEvent, actionIndex);
        } else if (actionMasked == 6) {
            this.mDownState = false;
            handleActionUp(motionEvent, actionIndex);
        }
        return true;
    }

    public void refresh() {
        String resourceTypeName = getResources().getResourceTypeName(this.mStyle);
        TypedArray typedArrayObtainStyledAttributes = null;
        if ("attr".equals(resourceTypeName)) {
            typedArrayObtainStyledAttributes = this.mContext.obtainStyledAttributes(null, R$styleable.COUINumericKeyboard, this.mStyle, 0);
        } else if ("style".equals(resourceTypeName)) {
            typedArrayObtainStyledAttributes = this.mContext.obtainStyledAttributes(null, R$styleable.COUINumericKeyboard, 0, this.mStyle);
        }
        if (typedArrayObtainStyledAttributes != null) {
            this.mPressedColor = typedArrayObtainStyledAttributes.getColor(R$styleable.COUINumericKeyboard_couiNumPressColor, 0);
            this.mKeyboardNumberTextColor = typedArrayObtainStyledAttributes.getColor(R$styleable.COUINumericKeyboard_couiNumberColor, 0);
            this.mKeyboardLineColor = typedArrayObtainStyledAttributes.getColor(R$styleable.COUINumericKeyboard_couiLineColor, 0);
            this.mCircleMaxAlpha = typedArrayObtainStyledAttributes.getFloat(R$styleable.COUINumericKeyboard_couiCircleMaxAlpha, 0.0f);
            this.mNumberBackgroundColor = typedArrayObtainStyledAttributes.getColor(R$styleable.COUINumericKeyboard_couiNumberBackgroundColor, 0);
            this.mSideBackgroundColor = typedArrayObtainStyledAttributes.getColor(R$styleable.COUINumericKeyboard_couiSideBackgroundColor, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.mKeyboardDelete.setTint(this.mKeyboardNumberTextColor);
        initPaint();
    }

    public void setCellViewSize(int i9) {
        this.mViewSize = i9;
    }

    public void setCircleMaxAlpha(int i9) {
        setCircleMaxAlpha(i9 / 255.0f);
    }

    public void setCustomTypeFace(Typeface typeface) {
        if (this.mHasCustomTypeface) {
            this.mCustomTypeface = typeface;
            this.mNumberTextPaint.setTypeface(typeface);
            invalidate();
        }
    }

    public void setDeleteStyle(Drawable drawable) {
        this.mDeleteStyle = new SideStyle.Builder().drawable(drawable).description(getResources().getString(R$string.coui_number_keyboard_delete)).type(1).build();
    }

    public void setDrawableAlpha(float f3) {
        this.mDrawableAlpha = f3;
        invalidate();
    }

    public void setDrawableTranslateX(int i9) {
        this.mDrawableTranslateX = i9;
        invalidate();
    }

    public void setDrawableTranslateY(int i9) {
        this.mDrawableTranslateY = i9;
        invalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        Paint paint;
        if (!z10 && this.mDownState && (paint = this.mPaint) != null) {
            paint.setAlpha(0);
            this.mDownState = false;
            invalidate();
        }
        super.setEnabled(z10);
    }

    @Deprecated
    public void setHasFinishButton(boolean z10) {
    }

    @Deprecated
    public void setItemTouchListener(OnItemTouchListener onItemTouchListener) {
    }

    public void setKeyboardDrawDelegate(KeyboardDrawDelegate keyboardDrawDelegate) {
        this.mDrawDelegate = keyboardDrawDelegate;
    }

    public void setKeyboardLineColor(int i9) {
        this.mKeyboardLineColor = i9;
        initPaint();
    }

    public void setKeyboardNumberTextColor(int i9) {
        this.mKeyboardNumberTextColor = i9;
        this.mKeyboardDelete.setTint(i9);
    }

    public void setLeftStyle(SideStyle sideStyle) {
        this.mLeftStyle = sideStyle;
        this.mExploreByTouchHelper.invalidateVirtualView(9);
        if (sideStyle != null) {
            sideStyle.mAlpha = 255.0f;
        }
        invalidate();
    }

    public void setNumberBackgroundColor(int i9) {
        this.mNumberBackgroundColor = i9;
    }

    public void setNumberOffsetY(float f3) {
        if (this.mNumberOffsetY != f3) {
            this.mNumberOffsetY = f3;
            invalidate();
        }
    }

    public void setOnClickItemListener(OnClickItemListener onClickItemListener) {
        this.mOnClickItemListener = onClickItemListener;
    }

    public void setPressedColor(int i9) {
        this.mPressedColor = i9;
        initPaint();
    }

    public void setRightStyle(SideStyle sideStyle) {
        this.mRightStyle = sideStyle;
        this.mExploreByTouchHelper.invalidateVirtualView(11);
        if (sideStyle != null) {
            sideStyle.mAlpha = 255.0f;
        }
        invalidate();
    }

    public void setSideBackgroundColor(int i9) {
        this.mSideBackgroundColor = i9;
    }

    public void setTactileFeedbackEnabled(boolean z10) {
        this.mEnableHapticFeedback = z10;
    }

    public void setTextAlpha(float f3) {
        this.mTextAlpha = f3;
        invalidate();
    }

    public void setTextTranslateX(int i9) {
        this.mTextTranslateX = i9;
        invalidate();
    }

    public void setTextTranslateY(int i9) {
        this.mTextTranslateY = i9;
        invalidate();
    }

    @Deprecated
    public void setTouchTextListener(OnTouchTextListener onTouchTextListener) {
    }

    @Deprecated
    public void setTouchUpListener(OnTouchUpListener onTouchUpListener) {
    }

    @Deprecated
    public void setType(int i9) {
    }

    public void setWordTextNormalColor(int i9) {
        this.mFinishStyle.mTextColor = i9;
    }

    public COUINumericKeyboard(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiNumericKeyboardStyle);
    }

    private int getTouchIndex(Cell cell) {
        if (cell == null) {
            return -1;
        }
        int row = (cell.getRow() * 3) + cell.getColumn();
        if (row == 9 && isEmptyStyle(this.mLeftStyle)) {
            row = -1;
        }
        if (row == 11 && isEmptyStyle(this.mRightStyle)) {
            return -1;
        }
        return row;
    }

    private void handleActionDown(float f3, float f10, int i9) {
        if (this.mAccessibilityManagerService.isTouchExplorationEnabled()) {
            return;
        }
        Cell cellCheckForNewHit = checkForNewHit(f3, f10);
        if (cellCheckForNewHit != null) {
            int touchIndex = getTouchIndex(cellCheckForNewHit);
            this.mExploreByTouchHelper.invalidateRoot();
            if (this.mEnableHapticFeedback && touchIndex != -1) {
                setTouchFeedback();
            }
            if (i9 != -1) {
                cellCheckForNewHit.pointerId = i9;
            }
            int i10 = this.mPressEffectStyle;
            if (i10 == 0) {
                initShowAnimator(cellCheckForNewHit);
            } else if (i10 == 1) {
                executeLightEffectAnimator(cellCheckForNewHit, true);
            }
        }
        invalidate();
    }

    private void handleActionUp(float f3, float f10, int i9) {
        int i10;
        Cell cellCheckForNewHit = checkForNewHit(f3, f10);
        int touchIndex = getTouchIndex(cellCheckForNewHit);
        if (this.mAccessibilityManagerService.isTouchExplorationEnabled()) {
            if (cellCheckForNewHit == null || (i10 = cellCheckForNewHit.pointerId) == -1 || i10 != i9) {
                return;
            }
            this.mExploreByTouchHelper.invalidateRoot();
            if (!this.mEnableHapticFeedback || touchIndex == -1) {
                return;
            }
            setTouchFeedback();
            return;
        }
        if (cellCheckForNewHit != null && cellCheckForNewHit.pointerId == i9) {
            callback(touchIndex);
        }
        if (i9 != -1 && (cellCheckForNewHit == null || cellCheckForNewHit.pointerId != i9)) {
            cellCheckForNewHit = findCellByPointerId(i9);
        }
        int i11 = this.mPressEffectStyle;
        if (i11 == 0) {
            initFadeAnimator(cellCheckForNewHit);
        } else if (i11 == 1) {
            executeLightEffectAnimator(cellCheckForNewHit, false);
        }
        if (touchIndex != -1 && isEnabled() && !hasOnClickListeners()) {
            setTouchSoundFeedBack();
        }
        invalidate();
    }

    public void setCircleMaxAlpha(float f3) {
        if (f3 < 0.0f || f3 > 1.0f) {
            e2.a.c(TAG, "The alpha value must be greater than or equal to 0 and less than or equal to 1");
            return;
        }
        this.mCircleMaxAlpha = f3;
        for (int i9 = 0; i9 < 4; i9++) {
            for (int i10 = 0; i10 < 3; i10++) {
                Cell cell = this.sCells[i9][i10];
                if (cell != null) {
                    ValueAnimator valueAnimator = cell.showAnimator;
                    if (valueAnimator != null && !valueAnimator.isRunning()) {
                        this.sCells[i9][i10].showAnimator = null;
                    }
                    ValueAnimator valueAnimator2 = this.sCells[i9][i10].fadeAnimator;
                    if (valueAnimator2 != null && !valueAnimator2.isRunning()) {
                        this.sCells[i9][i10].fadeAnimator = null;
                    }
                    ValueAnimator valueAnimator3 = this.sCells[i9][i10].blurFadeAnimator;
                    if (valueAnimator3 != null && !valueAnimator3.isRunning()) {
                        this.sCells[i9][i10].blurFadeAnimator = null;
                    }
                }
            }
        }
    }

    public COUINumericKeyboard(Context context, AttributeSet attributeSet, int i9) {
        this(context, attributeSet, i9, R$style.Widget_COUI_COUINumericKeyboard);
    }

    private void handleActionMove(float f3, float f10, int i9) {
        Cell cellCheckForNewHit = checkForNewHit(f3, f10);
        if (i9 != -1) {
            if (cellCheckForNewHit == null || cellCheckForNewHit.pointerId != i9) {
                handleActionCancel(i9);
            }
        }
    }

    public COUINumericKeyboard(Context context, AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        this.mClipPaint = new Paint(1);
        this.mNumberBounds = new RectF();
        this.mTranslateBounds = new RectF();
        this.mButtonPath = new Path();
        this.NUMERIC = 1;
        this.WORD = 2;
        AnonymousClass1 anonymousClass1 = null;
        this.mPaint = null;
        this.mTouchCell = null;
        this.mDrawDelegate = null;
        this.mEnableHapticFeedback = true;
        int i11 = 0;
        this.mDownState = false;
        this.sCells = (Cell[][]) Array.newInstance((Class<?>) Cell.class, 4, 3);
        this.mKeyboardDelete = null;
        this.mNumberBackgroundAlpha = 255;
        this.mKeyboardNumbers = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, -1, 0, -1};
        this.mNumberTextPaint = new TextPaint();
        this.mNumberTextFontMetrics = null;
        this.mWordTextFontMetrics = null;
        this.mLinePaint = new Paint();
        this.mKeyboardNumberTextSize = -1.0f;
        this.mKeyboardNumberTextColor = -1;
        this.mKeyboardNumberTextAlpha = 255;
        this.mKeyboardLineColor = -1;
        this.mBorderLineColor = 0;
        this.mBorderLineAlpha = 0;
        this.mBorderLineHighLightAlpha = 0;
        this.mBorderLineHighLightColor = 0;
        this.mWordTextPaint = new TextPaint();
        this.mNormalAlpha = 0.12f;
        this.mPreVariation = -1;
        this.mDrawableAlpha = 1.0f;
        this.mTextAlpha = 1.0f;
        this.mAlphaInterpolator = new com.coui.appcompat.animation.b(0);
        this.mTranslateYInterpolator = new com.coui.appcompat.animation.b(1);
        this.mLightShaderRadius = 0;
        this.mPressEffectStyle = 0;
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            this.mStyle = attributeSet.getStyleAttribute();
        } else {
            this.mStyle = i9;
        }
        setForceDarkAllowed(false);
        this.mContext = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUINumericKeyboard, i9, i10);
        this.mPressedColor = typedArrayObtainStyledAttributes.getColor(R$styleable.COUINumericKeyboard_couiNumPressColor, 0);
        Resources resources = context.getResources();
        this.mLightShaderRadius = resources.getDimensionPixelOffset(R$dimen.coui_numeric_light_shader_radius);
        this.mDefaultWidth = resources.getDimensionPixelSize(R$dimen.coui_numeric_keyboard_view_width);
        this.mDefaultHeight = resources.getDimensionPixelSize(R$dimen.coui_numeric_keyboard_view_height);
        this.mViewSize = resources.getDimensionPixelSize(R$dimen.coui_numeric_keyboard_view_size);
        this.mAdditionalPressableArea = resources.getDimensionPixelOffset(R$dimen.coui_additional_pressable_area);
        this.mKeyboardNumberTextSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUINumericKeyboard_couiNumberTextSize, resources.getDimensionPixelSize(R$dimen.number_keyboard_number_size));
        this.mMaxTranslateY = resources.getDimensionPixelSize(R$dimen.coui_numeric_keyboard_max_translate_y);
        this.mFontVariationDefaultPlus = resources.getInteger(R$integer.font_variation_default_plus);
        this.mNumberOffsetY = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUINumericKeyboard_couiNumberOffsetY, resources.getDimensionPixelOffset(R$dimen.coui_numeric_keyboard_number_offset_y));
        this.mKeyboardNumberTextColor = typedArrayObtainStyledAttributes.getColor(R$styleable.COUINumericKeyboard_couiNumberColor, 0);
        this.mKeyboardLineColor = typedArrayObtainStyledAttributes.getColor(R$styleable.COUINumericKeyboard_couiLineColor, 0);
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.COUINumericKeyboard_couiWordTextNormalColor, 0);
        this.mCircleMaxAlpha = typedArrayObtainStyledAttributes.getFloat(R$styleable.COUINumericKeyboard_couiCircleMaxAlpha, 0.0f);
        this.mNumberBackgroundColor = typedArrayObtainStyledAttributes.getColor(R$styleable.COUINumericKeyboard_couiNumberBackgroundColor, 0);
        this.mSideBackgroundColor = typedArrayObtainStyledAttributes.getColor(R$styleable.COUINumericKeyboard_couiSideBackgroundColor, 0);
        this.mKeyboardDelete = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUINumericKeyboard_couiKeyboardDelete);
        this.mHasCustomTypeface = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUINumericKeyboard_couiSetCustomTypeface, false);
        this.mPressEffectStyle = typedArrayObtainStyledAttributes.getInt(R$styleable.COUINumericKeyboard_couiPressEffect, 0);
        if (!b3.d.b(b3.d.f2616a)) {
            this.mPressEffectStyle = 0;
        }
        typedArrayObtainStyledAttributes.recycle();
        this.mButtonBorderWidth = resources.getDimension(R$dimen.coui_keyboard_button_border_width);
        int color2 = resources.getColor(R$color.coui_numeric_keyboard_border_color);
        this.mBorderLineColor = color2;
        this.mBorderLineAlpha = Color.alpha(color2);
        int color3 = resources.getColor(R$color.coui_numeric_keyboard_border_highlight_color);
        this.mBorderLineHighLightColor = color3;
        this.mBorderLineHighLightAlpha = Color.alpha(color3);
        this.mUpperInnerShadowColor = resources.getColor(R$color.coui_numeric_keyboard_upper_inner_shadow_color);
        this.mLowerInnerShadowColor = resources.getColor(R$color.coui_numeric_keyboard_lower_inner_shadow_color);
        this.mOuterGradientColor1 = resources.getColor(R$color.coui_numeric_keyboard_outer_gradient_color_1);
        this.mOuterGradientColor2 = resources.getColor(R$color.coui_numeric_keyboard_outer_gradient_color_2);
        this.mOuterGradientColor3 = resources.getColor(R$color.coui_numeric_keyboard_outer_gradient_color_3);
        this.mInnerGradientColor1 = resources.getColor(R$color.coui_numeric_keyboard_inner_gradient_color_1);
        this.mInnerGradientColor2 = resources.getColor(R$color.coui_numeric_keyboard_inner_gradient_color_2);
        if (this.mKeyboardDelete == null) {
            this.mKeyboardDelete = context.getDrawable(R$drawable.ic_coui_number_keyboard_launhcer_delete);
        }
        PatternExploreByTouchHelper patternExploreByTouchHelper = new PatternExploreByTouchHelper(this);
        this.mExploreByTouchHelper = patternExploreByTouchHelper;
        t0.j(this, patternExploreByTouchHelper);
        setImportantForAccessibility(1);
        this.mExploreByTouchHelper.invalidateRoot();
        String[] stringArray = context.getResources().getStringArray(R$array.coui_number_keyboard_letters);
        this.mIsLinearMotorVersion = d3.a.a();
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.mNumberBackground = gradientDrawable;
        gradientDrawable.setShape(1);
        this.mNumberBackground.setCornerRadius(this.mNumberBackgroundRadius);
        int i12 = 0;
        while (i12 < 4) {
            int i13 = i11;
            while (i13 < 3) {
                this.sCells[i12][i13] = new Cell(i12, i13);
                Cell cell = this.sCells[i12][i13];
                int i14 = (i12 * 3) + i13;
                cell.cellLettersStr = stringArray[i14];
                int i15 = this.mKeyboardNumbers[i14];
                if (i15 > -1) {
                    cell.cellNumberStr = String.format(Locale.getDefault(), "%d", Integer.valueOf(i15));
                }
                i13++;
                anonymousClass1 = null;
            }
            i12++;
            anonymousClass1 = null;
            i11 = 0;
        }
        this.mTtfPath = getResources().getString(R$string.ttf_path);
        String string = getResources().getString(R$string.coui_numeric_keyboard_sure);
        this.mFinishStyle = new SideStyle.Builder().text(string).textColor(color).textSize(resources.getDimensionPixelSize(R$dimen.coui_number_keyboard_finish_text_size)).description(string).type(2).build();
        this.mKeyboardDelete.setTint(this.mKeyboardNumberTextColor);
        this.mDeleteStyle = new SideStyle.Builder().drawable(this.mKeyboardDelete).description(getResources().getString(R$string.coui_number_keyboard_delete)).type(1).build();
        this.mAccessibilityManagerService = (AccessibilityManager) context.getSystemService("accessibility");
        initPaint();
        this.mInnerShadowMatrix = new Matrix();
        this.mBorderLinePaint = new Paint();
    }

    public void setRightStyle(SideStyle sideStyle, boolean z10) {
        if (!z10) {
            setRightStyle(sideStyle);
            return;
        }
        if (sideStyle != null) {
            this.mRightStyle = sideStyle;
            showSideStyle(sideStyle, true);
        } else {
            showSideStyle(this.mRightStyle, false);
        }
        this.mExploreByTouchHelper.invalidateVirtualView(11);
        invalidate();
    }
}
