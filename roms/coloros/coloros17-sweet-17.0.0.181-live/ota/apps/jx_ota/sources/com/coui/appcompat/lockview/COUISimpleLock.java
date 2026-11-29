package com.coui.appcompat.lockview;

import a0.e;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.PathInterpolator;
import androidx.core.view.t0;
import androidx.dynamicanimation.animation.g;
import b3.d;
import com.coui.appcompat.animation.c;
import com.heytap.backup.sdk.common.utils.ModuleType;
import com.support.lockview.R$attr;
import com.support.lockview.R$dimen;
import com.support.lockview.R$string;
import com.support.lockview.R$style;
import com.support.lockview.R$styleable;
import g1.i;
import g1.j;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class COUISimpleLock extends View {
    private static final float CIRCLE_MAX_SCALE = 1.2f;
    public static final int DEFAULTTYPE = 0;
    private static final int FOURCIRCLE = 4;
    private static final int FOURINTERVAL = 3;
    private static final float GLOW_FADE_IN_END = 0.4f;
    private static final float GLOW_FADE_IN_START = 0.0f;
    private static final float GLOW_FADE_OUT_PROGRESS = 15.0f;
    private static final float GLOW_FADE_OUT_START = 1.0f;
    private static final float GLOW_MULTIPLIER = 2.0f;
    private static final int MAX_OPACITY = 255;
    private static final int SIXCIRCLE = 6;
    public static final int SIXCIRCLETYPE = 1;
    private static final int SIXINTERVAL = 5;
    private static final float SPRING_BOUNCE = 0.5f;
    private static final float SPRING_RESPONSE = 0.35f;
    private static final String TAG = "COUISimpleLock";
    private final int ADD_ANIMATION;
    private final int CLEAR_ALL_ANIMATION;
    private final float[] DELAY_FOUR;
    private final float[] DELAY_SIX;
    private final int DELETE_ANIMATION;
    private final int DRAW_ALL_ANIMATION;
    private final int FAILED_ANIMATION;
    private final int FALL_HEIGHT;
    private final int FALL_SPEED;
    private final int MORPHING_FILLED_TO_OUTLINED_TIME;
    private final int MORPHING_OUTLINED_TO_FILLED_TIME;
    private final int SHAKE_AND_FALL_TIME;
    private final float[] SHAKE_X_POINT;
    private int animationMode;
    private boolean fail_lastDraw;
    private boolean fto_lastDraw;
    private boolean isFingerprintMode;
    private ValueAnimator mAddAnimator;
    private float[] mAnimaProgresses;
    private float mCircleScale;
    private g[] mCircleScaleTransitions;
    private float[] mCircleScales;
    private int mCodeImageStart;
    public int mCodeNumber;
    private int mContentHeight;
    private int mContentWidth;
    private Context mContext;
    private float mCurValue;
    private String mDecription;
    private ValueAnimator mDeleteAnimator;
    private PathInterpolator mDeleteAnimatorInterpolator;
    private i[] mDotSpringAnimations;
    private boolean mDrawFailedAnimation;
    private Drawable mDrawable;
    private int mDrawableHeight;
    private int mDrawableWidth;
    private Animator mFailedAnimator;
    private Drawable mFilledRectangleDrawable;
    private int mGlowBoundsOffset;
    private Drawable mGlowEffectDrawable;
    private boolean mGlowFadeInStarted;
    private boolean mGlowFadeOutStarted;
    private int mGlowOpacity;
    private int[] mGlowOpacitys;
    private ValueAnimator mGlowProgressAnimator;
    private ValueAnimator[] mGlowProgressAnimators;
    private float mGlowScale;
    private float[] mGlowScales;
    private int[] mInitialGlowOpacitys;
    private float[] mInitialGlowScales;
    private boolean[] mIsInputAnimation;
    private boolean mIsLinearMotorVersion;
    private boolean mIsVibrator;
    private float[] mLastValues;
    private float mMinimumVisibleChange;
    private LinkedList<String> mNumberStrList;
    private int mOpacity;
    private int mOpacityMultiplier;
    private int[] mOpacitys;
    private Drawable mOutlinedRectangleDrawable;
    private float mPreValue;
    private int mRectangleNum;
    private int mRectanglePadding;
    private int mRectangleType;
    private int mRectanglesNumber;
    private int mRectanglesWidth;
    private float mScaleX;
    private float mScaleY;
    private i mSpringAddAnimator;
    private int mStyle;
    private SimpleLockTouchHelper mTouchHelper;
    private float mTransitionX;
    private float mTransitionY;
    private boolean otf_lastDraw;

    public final class SimpleLockTouchHelper extends androidx.customview.widget.b {
        private Rect mTempRect;

        public SimpleLockTouchHelper(View view) {
            super(view);
            this.mTempRect = new Rect();
        }

        public CharSequence getItemDescription(int i9) {
            if (COUISimpleLock.this.mDecription == null || COUISimpleLock.this.mNumberStrList == null) {
                return SimpleLockTouchHelper.class.getSimpleName();
            }
            COUISimpleLock cOUISimpleLock = COUISimpleLock.this;
            cOUISimpleLock.mDecription = cOUISimpleLock.mDecription.replace('y', String.valueOf(COUISimpleLock.this.mRectangleNum).charAt(0));
            return COUISimpleLock.this.mDecription.replace('x', String.valueOf(COUISimpleLock.this.mNumberStrList.size()).charAt(0));
        }

        @Override // androidx.customview.widget.b
        public int getVirtualViewAt(float f3, float f10) {
            return (f3 < COUISimpleLock.GLOW_FADE_IN_START || f3 > ((float) COUISimpleLock.this.mContentWidth) || f10 < COUISimpleLock.GLOW_FADE_IN_START || f10 > ((float) COUISimpleLock.this.mDrawableHeight)) ? -2 : 0;
        }

        @Override // androidx.customview.widget.b
        public void getVisibleVirtualViews(List<Integer> list) {
            list.add(0);
        }

        public boolean onItemClicked(int i9) {
            sendEventForVirtualView(i9, 1);
            return false;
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
            eVar.a(16);
            setRectBounds(i9, this.mTempRect);
            eVar.g(this.mTempRect);
        }

        public void setRectBounds(int i9, Rect rect) {
            if (i9 < 0 || i9 >= 1) {
                return;
            }
            rect.set(0, 0, COUISimpleLock.this.mContentWidth, COUISimpleLock.this.mDrawableHeight);
        }
    }

    public COUISimpleLock(Context context) {
        this(context, null);
    }

    private ValueAnimator createMorphingAnimationFilledToOutLined() {
        ValueAnimator valueAnimator = this.mDeleteAnimator;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(MAX_OPACITY, 0);
        this.mDeleteAnimator = valueAnimatorOfInt;
        valueAnimatorOfInt.setInterpolator(this.mDeleteAnimatorInterpolator);
        this.mDeleteAnimator.setDuration(230L);
        this.mDeleteAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUISimpleLock.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                COUISimpleLock.this.setOpacity(((Integer) valueAnimator2.getAnimatedValue()).intValue());
                COUISimpleLock.this.invalidate();
            }
        });
        this.mDeleteAnimator.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.lockview.COUISimpleLock.6
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUISimpleLock.this.fto_lastDraw = true;
                COUISimpleLock.this.invalidate();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUISimpleLock.this.fto_lastDraw = false;
            }
        });
        return this.mDeleteAnimator;
    }

    private ValueAnimator createMorphingAnimationOutLinedToFilled() {
        ValueAnimator valueAnimator = this.mAddAnimator;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, MAX_OPACITY);
        this.mAddAnimator = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(230L);
        this.mAddAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUISimpleLock.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                COUISimpleLock.this.setOpacity(((Integer) valueAnimator2.getAnimatedValue()).intValue());
                COUISimpleLock.this.invalidate();
            }
        });
        this.mAddAnimator.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.lockview.COUISimpleLock.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUISimpleLock.this.otf_lastDraw = true;
                COUISimpleLock.this.invalidate();
                if (COUISimpleLock.this.mDrawFailedAnimation) {
                    if (COUISimpleLock.this.mFailedAnimator != null && COUISimpleLock.this.mFailedAnimator.isRunning()) {
                        COUISimpleLock.this.otf_lastDraw = false;
                        return;
                    }
                    COUISimpleLock.this.animationMode = 5;
                    COUISimpleLock cOUISimpleLock = COUISimpleLock.this;
                    cOUISimpleLock.mFailedAnimator = cOUISimpleLock.createFailedAnimator();
                    COUISimpleLock.this.mFailedAnimator.start();
                    COUISimpleLock.this.mIsVibrator = true;
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUISimpleLock.this.otf_lastDraw = false;
            }
        });
        return this.mAddAnimator;
    }

    private i createPreAnimationOutLinedToFilled(final int i9) {
        if (!isTransparentStyle()) {
            createMorphingAnimationOutLinedToFilled();
            return null;
        }
        i iVar = this.mDotSpringAnimations[i9];
        if (iVar != null && iVar.f9042i) {
            iVar.c();
        }
        ValueAnimator valueAnimator = this.mGlowProgressAnimators[i9];
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mGlowProgressAnimators[i9].cancel();
        }
        float[] fArr = this.mAnimaProgresses;
        if (fArr != null && i9 < fArr.length) {
            fArr[i9] = 0.0f;
        }
        if (this.mCircleScaleTransitions == null) {
            initScaleTransitions();
        }
        this.mDotSpringAnimations[i9] = new i(this, this.mCircleScaleTransitions[i9]);
        j jVar = new j(GLOW_FADE_OUT_START);
        jVar.b(SPRING_RESPONSE);
        jVar.a(SPRING_BOUNCE);
        i iVar2 = this.mDotSpringAnimations[i9];
        iVar2.x = jVar;
        iVar2.h(this.mMinimumVisibleChange);
        ValueAnimator[] valueAnimatorArr = this.mGlowProgressAnimators;
        if (valueAnimatorArr == null || i9 >= valueAnimatorArr.length) {
            return null;
        }
        valueAnimatorArr[i9] = ValueAnimator.ofFloat(GLOW_FADE_IN_START, GLOW_FADE_OUT_START);
        this.mGlowProgressAnimators[i9].setDuration(230L);
        this.mGlowProgressAnimators[i9].addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUISimpleLock.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                if (COUISimpleLock.this.mAnimaProgresses == null || i9 >= COUISimpleLock.this.mAnimaProgresses.length) {
                    return;
                }
                COUISimpleLock.this.mAnimaProgresses[i9] = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
            }
        });
        this.otf_lastDraw = false;
        this.mGlowProgressAnimators[i9].start();
        this.mDotSpringAnimations[i9].p();
        return this.mDotSpringAnimations[i9];
    }

    private void drawAllCodeAnimation(Canvas canvas, int i9) {
        int i10 = this.mCodeImageStart;
        int i11 = this.mDrawableHeight;
        if (this.otf_lastDraw) {
            drawPreviousState(canvas, this.mCodeNumber);
            this.animationMode = 0;
            return;
        }
        int iJudgeType = judgeType();
        int i12 = i10;
        for (int i13 = 0; i13 < iJudgeType; i13++) {
            int i14 = i12 + this.mDrawableWidth;
            drawOutLinedRectangle(canvas, i12, 0, i14, i11);
            if (i13 <= i9) {
                drawFilledRectangle(canvas, i12, 0, i14, i11);
            }
            if (i13 > i9) {
                drawFilledRectangle(canvas, 0, i12, i14, i11, this.mOpacity);
            }
            i12 = i14 + this.mRectanglePadding;
        }
    }

    private void drawClearAllAnimation(Canvas canvas, int i9) {
        int i10 = this.mCodeImageStart;
        int i11 = this.mDrawableHeight;
        if (this.fto_lastDraw) {
            drawPreviousState(canvas, this.mCodeNumber);
            this.animationMode = 0;
            return;
        }
        int iJudgeType = judgeType();
        int i12 = i10;
        for (int i13 = 0; i13 < iJudgeType; i13++) {
            int i14 = i12 + this.mDrawableWidth;
            drawOutLinedRectangle(canvas, i12, 0, i14, i11);
            if (i13 <= i9) {
                drawFilledRectangleWithAlphaChange(canvas, 0, i12, i14, i11, this.mOpacity);
            }
            i12 = i14 + this.mRectanglePadding;
        }
    }

    private void drawFailedAnimation(Canvas canvas, int i9) {
        int i10 = this.mCodeImageStart;
        int i11 = this.mDrawableHeight;
        if (this.fail_lastDraw) {
            this.animationMode = 0;
            this.mDrawFailedAnimation = false;
            this.mCodeNumber = -1;
            drawPreviousState(canvas, -1);
            return;
        }
        int iJudgeType = judgeType();
        int i12 = i10;
        for (int i13 = 0; i13 < iJudgeType; i13++) {
            int i14 = i12 + this.mDrawableWidth;
            drawOutLinedRectangleShake(canvas, 0, i12, i14, i11, GLOW_FADE_IN_START, GLOW_FADE_IN_START);
            if (i13 <= i9) {
                drawFilledRectangleShakeAndFall(canvas, 0, i12, i14, i11, GLOW_FADE_IN_START, GLOW_FADE_IN_START, i13);
            }
            i12 = i12 + this.mDrawableWidth + this.mRectanglePadding;
        }
    }

    private void drawFilledRectangle(Canvas canvas, int i9, int i10, int i11, int i12) {
        Drawable drawableNewDrawable = this.mFilledRectangleDrawable.getConstantState().newDrawable();
        this.mDrawable = drawableNewDrawable;
        float f3 = this.mTransitionX;
        drawableNewDrawable.setBounds((int) (i9 + f3), i10, (int) (i11 + f3), i12);
        this.mDrawable.draw(canvas);
    }

    private void drawFilledRectangleShakeAndFall(Canvas canvas, int i9, int i10, int i11, int i12, float f3, float f10, int i13) {
        this.mDrawable = this.mFilledRectangleDrawable.getConstantState().newDrawable();
        float f11 = this.mTransitionX;
        this.mDrawable.setBounds((int) (i10 + f11), (int) (i9 + getDelayFallHeight(i13, this.mTransitionY)), (int) (i11 + f11), (int) (i12 + getDelayFallHeight(i13, this.mTransitionY)));
        int delayFallHeight = (int) ((GLOW_FADE_OUT_START - (getDelayFallHeight(i13, this.mTransitionY) / 150.0f)) * 255.0f);
        Drawable drawable = this.mDrawable;
        if (delayFallHeight <= 0) {
            delayFallHeight = 0;
        }
        drawable.setAlpha(delayFallHeight);
        this.mDrawable.draw(canvas);
    }

    private void drawFilledRectangleWithAlphaChange(Canvas canvas, int i9, int i10, int i11, int i12, int i13) {
        Drawable drawableNewDrawable = this.mFilledRectangleDrawable.getConstantState().newDrawable();
        this.mDrawable = drawableNewDrawable;
        float f3 = this.mTransitionX;
        drawableNewDrawable.setBounds((int) (i10 + f3), i9, (int) (i11 + f3), i12);
        this.mDrawable.setAlpha(i13);
        this.mDrawable.draw(canvas);
    }

    private void drawFilledRectangleWithScale(Canvas canvas, int i9, int i10, int i11, int i12, int i13) {
        if (this.mOpacitys[i13] > 0) {
            float f3 = this.mCircleScales[i13];
            if (f3 <= GLOW_FADE_IN_START) {
                return;
            }
            float fMax = Math.max(GLOW_FADE_IN_START, Math.min(CIRCLE_MAX_SCALE, f3));
            float f10 = (i9 + i11) / GLOW_MULTIPLIER;
            float f11 = (i10 + i12) / GLOW_MULTIPLIER;
            int iSave = canvas.save();
            try {
                canvas.translate(this.mTransitionX, GLOW_FADE_IN_START);
                canvas.scale(fMax, fMax, f10 + this.mTransitionX, f11);
                Drawable drawableNewDrawable = this.mFilledRectangleDrawable.getConstantState().newDrawable();
                this.mDrawable = drawableNewDrawable;
                drawableNewDrawable.setBounds(i9, i10, i11, i12);
                this.mDrawable.setAlpha(this.mOpacitys[i13]);
                this.mDrawable.draw(canvas);
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    private void drawFilledToOutLined(Canvas canvas, int i9) {
        int i10 = this.mCodeImageStart;
        int i11 = this.mDrawableHeight;
        if (this.fto_lastDraw) {
            this.animationMode = 0;
            drawPreviousState(canvas, this.mCodeNumber);
            return;
        }
        int iJudgeType = judgeType();
        int i12 = i10;
        for (int i13 = 0; i13 < iJudgeType; i13++) {
            int i14 = i12 + this.mDrawableWidth;
            drawOutLinedRectangle(canvas, i12, 0, i14, i11);
            if (isTransparentStyle()) {
                int i15 = i12;
                int i16 = i13;
                drawFilledRectangleWithScale(canvas, i15, 0, i14, i11, i16);
                drawGlowEffect(canvas, i15, 0, i14, i11, i16);
            } else {
                if (i13 < i9) {
                    drawFilledRectangle(canvas, i12, 0, i14, i11);
                }
                if (i13 == i9) {
                    drawFilledRectangleWithAlphaChange(canvas, 0, i12, i14, i11, this.mOpacity);
                }
            }
            i12 = i14 + this.mRectanglePadding;
        }
    }

    private void drawGlowEffect(Canvas canvas, int i9, int i10, int i11, int i12, int i13) {
        if (d.f2617b == -1) {
            d.f2617b = d.d();
        }
        if (d.f2617b < 3 && this.mGlowEffectDrawable != null && this.mGlowOpacitys[i13] > 0) {
            float f3 = (i9 + i11) / GLOW_MULTIPLIER;
            float f10 = (i10 + i12) / GLOW_MULTIPLIER;
            int iSave = canvas.save();
            try {
                canvas.translate(this.mTransitionX, GLOW_FADE_IN_START);
                float f11 = f3 + this.mTransitionX;
                float f12 = this.mGlowScales[i13];
                canvas.scale(f12, f12, f11, f10);
                Drawable drawableNewDrawable = this.mGlowEffectDrawable.getConstantState().newDrawable();
                int i14 = this.mGlowBoundsOffset;
                drawableNewDrawable.setBounds(i9 - i14, i10 - i14, i11 + i14, i12 + i14);
                drawableNewDrawable.setAlpha(this.mGlowOpacitys[i13]);
                drawableNewDrawable.draw(canvas);
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    private void drawOutLinedRectangle(Canvas canvas, int i9, int i10, int i11, int i12) {
        Drawable drawableNewDrawable = this.mOutlinedRectangleDrawable.getConstantState().newDrawable();
        this.mDrawable = drawableNewDrawable;
        float f3 = this.mTransitionX;
        drawableNewDrawable.setBounds((int) (i9 + f3), i10, (int) (i11 + f3), i12);
        this.mDrawable.draw(canvas);
    }

    private void drawOutLinedRectangleShake(Canvas canvas, int i9, int i10, int i11, int i12, float f3, float f10) {
        Drawable drawableNewDrawable = this.mOutlinedRectangleDrawable.getConstantState().newDrawable();
        this.mDrawable = drawableNewDrawable;
        float f11 = this.mTransitionX;
        drawableNewDrawable.setBounds((int) (i10 + f11), i9, (int) (i11 + f11), i12);
        this.mDrawable.draw(canvas);
    }

    private void drawOutLinedToFilled(Canvas canvas, int i9) {
        int i10 = this.mCodeImageStart;
        int i11 = this.mDrawableHeight;
        int iJudgeType = judgeType();
        int i12 = i10;
        for (int i13 = 0; i13 < iJudgeType; i13++) {
            int i14 = i12 + this.mDrawableWidth;
            drawOutLinedRectangle(canvas, i12, 0, i14, i11);
            if (!isTransparentStyle()) {
                if (i13 < i9) {
                    drawFilledRectangle(canvas, i12, 0, i14, i11);
                }
                if (i13 == i9) {
                    drawFilledRectangle(canvas, 0, i12, i14, i11, this.mOpacity);
                }
            } else if (i13 <= i9) {
                int i15 = i12;
                int i16 = i13;
                drawFilledRectangleWithScale(canvas, i15, 0, i14, i11, i16);
                drawGlowEffect(canvas, i15, 0, i14, i11, i16);
            }
            if (this.mDrawFailedAnimation) {
                drawFilledRectangleShakeAndFall(canvas, 0, i12, i14, i11, GLOW_FADE_IN_START, GLOW_FADE_IN_START, i13);
            }
            i12 = i12 + this.mDrawableWidth + this.mRectanglePadding;
        }
    }

    private void drawPreviousState(Canvas canvas, int i9) {
        int i10 = this.mCodeImageStart;
        int i11 = this.mDrawableHeight;
        int iJudgeType = judgeType();
        int i12 = i10;
        for (int i13 = 0; i13 < iJudgeType; i13++) {
            int i14 = i12 + this.mDrawableWidth;
            if (i13 <= i9) {
                drawFilledRectangle(canvas, i12, 0, i14, i11);
            }
            if (i13 > i9) {
                drawOutLinedRectangle(canvas, i12, 0, i14, i11);
            }
            i12 = i14 + this.mRectanglePadding;
        }
    }

    private float getDelayFallHeight(int i9, float f3) {
        int i10 = this.mRectangleNum;
        if (i10 == 4) {
            float f10 = f3 - this.DELAY_FOUR[i9];
            return f10 >= GLOW_FADE_IN_START ? f10 : GLOW_FADE_IN_START;
        }
        if (i10 != 6) {
            return f3;
        }
        float f11 = f3 - this.DELAY_SIX[i9];
        return f11 >= GLOW_FADE_IN_START ? f11 : GLOW_FADE_IN_START;
    }

    private void initArrays() {
        int i9 = this.mRectangleNum;
        this.mCircleScales = new float[i9];
        this.mOpacitys = new int[i9];
        this.mGlowScales = new float[i9];
        this.mGlowOpacitys = new int[i9];
        this.mAnimaProgresses = new float[i9];
        this.mLastValues = new float[i9];
        this.mInitialGlowScales = new float[i9];
        this.mInitialGlowOpacitys = new int[i9];
        this.mIsInputAnimation = new boolean[i9];
        this.mDotSpringAnimations = new i[i9];
        this.mGlowProgressAnimators = new ValueAnimator[i9];
    }

    private void initScaleData() {
        if (this.mCircleScales == null || this.mOpacitys == null || this.mGlowScales == null || this.mGlowOpacitys == null) {
            return;
        }
        for (int i9 = 0; i9 < this.mRectangleNum; i9++) {
            this.mCircleScales[i9] = 0.0f;
            this.mOpacitys[i9] = 0;
            this.mGlowScales[i9] = 0.0f;
            this.mGlowOpacitys[i9] = 0;
            this.mAnimaProgresses[i9] = 0.0f;
            this.mLastValues[i9] = 0.0f;
            this.mInitialGlowScales[i9] = 0.0f;
            this.mInitialGlowOpacitys[i9] = 0;
            this.mIsInputAnimation[i9] = false;
        }
    }

    private void initScaleTransitions() {
        if (this.mRectangleNum > 0) {
            initArrays();
            initScaleData();
        }
        this.mCircleScaleTransitions = new g[this.mRectangleNum];
        for (final int i9 = 0; i9 < this.mRectangleNum; i9++) {
            this.mCircleScaleTransitions[i9] = new g(androidx.view.e.f(i9, "circleScale_")) { // from class: com.coui.appcompat.lockview.COUISimpleLock.1
                @Override // androidx.dynamicanimation.animation.g
                public float getValue(COUISimpleLock cOUISimpleLock) {
                    int i10;
                    return (cOUISimpleLock.mCircleScales == null || (i10 = i9) < 0 || i10 >= cOUISimpleLock.mCircleScales.length) ? COUISimpleLock.GLOW_FADE_IN_START : cOUISimpleLock.mCircleScales[i9];
                }

                @Override // androidx.dynamicanimation.animation.g
                public void setValue(COUISimpleLock cOUISimpleLock, float f3) {
                    int i10;
                    if (cOUISimpleLock.mCircleScales == null || (i10 = i9) < 0 || i10 >= cOUISimpleLock.mCircleScales.length) {
                        return;
                    }
                    if (cOUISimpleLock.mIsInputAnimation == null || i9 >= cOUISimpleLock.mIsInputAnimation.length || !cOUISimpleLock.mIsInputAnimation[i9]) {
                        float fAbs = Math.abs(f3 - cOUISimpleLock.mLastValues[i9]);
                        cOUISimpleLock.mOpacitys[i9] = Math.max(0, cOUISimpleLock.mOpacitys[i9] - Math.round(255.0f * fAbs));
                        cOUISimpleLock.mCircleScales[i9] = Math.max(COUISimpleLock.GLOW_FADE_IN_START, cOUISimpleLock.mCircleScales[i9] - fAbs);
                        cOUISimpleLock.mGlowScales[i9] = Math.max(COUISimpleLock.GLOW_FADE_IN_START, cOUISimpleLock.mInitialGlowScales[i9] * f3);
                        cOUISimpleLock.mGlowOpacitys[i9] = Math.max(0, Math.round(cOUISimpleLock.mInitialGlowOpacitys[i9] * f3));
                        cOUISimpleLock.mLastValues[i9] = f3;
                    } else {
                        cOUISimpleLock.mCircleScales[i9] = Math.max(COUISimpleLock.GLOW_FADE_IN_START, f3);
                        cOUISimpleLock.mGlowScales[i9] = Math.max(COUISimpleLock.GLOW_FADE_IN_START, f3);
                        float f10 = f3 * 255.0f;
                        cOUISimpleLock.mOpacitys[i9] = Math.round(f10);
                        if (COUISimpleLock.GLOW_FADE_IN_START <= cOUISimpleLock.mAnimaProgresses[i9] && cOUISimpleLock.mAnimaProgresses[i9] <= COUISimpleLock.GLOW_FADE_IN_END) {
                            cOUISimpleLock.mGlowOpacitys[i9] = Math.round(f10);
                        } else if (COUISimpleLock.GLOW_FADE_OUT_START <= cOUISimpleLock.mAnimaProgresses[i9]) {
                            cOUISimpleLock.mGlowOpacitys[i9] = Math.max(0, Math.min(COUISimpleLock.MAX_OPACITY, cOUISimpleLock.mGlowOpacitys[i9] - Math.round(Math.max((Math.abs(f3 - cOUISimpleLock.mLastValues[i9]) * 255.0f) * COUISimpleLock.GLOW_MULTIPLIER, COUISimpleLock.GLOW_FADE_OUT_PROGRESS))));
                        } else if (cOUISimpleLock.mAnimaProgresses[i9] > COUISimpleLock.GLOW_FADE_IN_END) {
                            cOUISimpleLock.mGlowOpacitys[i9] = Math.round(255.0f);
                        }
                        cOUISimpleLock.mLastValues[i9] = f3;
                    }
                    cOUISimpleLock.invalidate();
                }
            };
        }
    }

    private boolean isTransparentStyle() {
        return this.mGlowEffectDrawable != null;
    }

    private int judgeType() {
        int i9 = this.mRectangleNum;
        if (i9 == 4) {
            return 4;
        }
        return i9 == 6 ? 6 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void performFeedback() {
        if (this.mIsLinearMotorVersion) {
            performHapticFeedback(ModuleType.TYPE_BROWSER);
        } else {
            performHapticFeedback(300);
        }
    }

    public Animator createFailedAnimator() {
        Animator animator = this.mFailedAnimator;
        if (animator != null) {
            return animator;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(GLOW_FADE_IN_START, 30.0f, -28.0f, 14.0f, -8.0f, 4.0f, -3.0f, GLOW_FADE_IN_START);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUISimpleLock.7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUISimpleLock.this.setInternalTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                COUISimpleLock.this.invalidate();
            }
        });
        final ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(GLOW_FADE_IN_START, 250.0f);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUISimpleLock.8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUISimpleLock.this.setInternalTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        valueAnimatorOfFloat.setInterpolator(new c());
        valueAnimatorOfFloat2.setInterpolator(new c());
        valueAnimatorOfFloat.setDuration(800L);
        valueAnimatorOfFloat2.setDuration(800L);
        valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.lockview.COUISimpleLock.9
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                COUISimpleLock.this.setInternalTranslationX(COUISimpleLock.GLOW_FADE_IN_START);
                COUISimpleLock.this.fail_lastDraw = true;
                COUISimpleLock.this.mDrawFailedAnimation = false;
                COUISimpleLock.this.invalidate();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                COUISimpleLock.this.animationMode = 5;
                COUISimpleLock.this.setInternalTranslationX(COUISimpleLock.GLOW_FADE_IN_START);
                COUISimpleLock.this.fail_lastDraw = false;
                COUISimpleLock.this.mDrawFailedAnimation = true;
                valueAnimatorOfFloat2.start();
                if (COUISimpleLock.this.isFingerprintMode) {
                    COUISimpleLock.this.isFingerprintMode = false;
                } else if (COUISimpleLock.this.mIsVibrator) {
                    COUISimpleLock.this.performFeedback();
                    COUISimpleLock.this.mIsVibrator = false;
                }
            }
        });
        this.mFailedAnimator = valueAnimatorOfFloat;
        return valueAnimatorOfFloat;
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        SimpleLockTouchHelper simpleLockTouchHelper = this.mTouchHelper;
        if (simpleLockTouchHelper == null || !simpleLockTouchHelper.dispatchHoverEvent(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public Animator getAddAnimator() {
        return createMorphingAnimationOutLinedToFilled();
    }

    public i getAddSpringAnimator() {
        return createPreAnimationOutLinedToFilled(0);
    }

    public Animator getDeleteAnimator() {
        return createMorphingAnimationFilledToOutLined();
    }

    public Animator getFailedAnimator() {
        this.mIsVibrator = true;
        return createFailedAnimator();
    }

    public LinkedList<String> getNumberStrList() {
        return this.mNumberStrList;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i9 = this.animationMode;
        if (i9 == 1) {
            drawFilledToOutLined(canvas, this.mCodeNumber + 1);
            return;
        }
        if (i9 == 2) {
            drawOutLinedToFilled(canvas, this.mCodeNumber);
            return;
        }
        if (i9 == 3) {
            drawClearAllAnimation(canvas, this.mRectanglesNumber);
            return;
        }
        if (i9 == 4) {
            drawAllCodeAnimation(canvas, this.mRectanglesNumber);
        } else if (i9 != 5) {
            drawPreviousState(canvas, this.mCodeNumber);
        } else {
            drawFailedAnimation(canvas, this.mCodeNumber);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i9, int i10) {
        int size = View.MeasureSpec.getSize(i9);
        this.mContentWidth = size;
        this.mCodeImageStart = (size - this.mRectanglesWidth) / 2;
        setMeasuredDimension(size, this.mDrawableHeight + 150);
    }

    public void refresh() {
        String resourceTypeName = getResources().getResourceTypeName(this.mStyle);
        TypedArray typedArrayObtainStyledAttributes = null;
        if ("attr".equals(resourceTypeName)) {
            typedArrayObtainStyledAttributes = this.mContext.obtainStyledAttributes(null, R$styleable.COUISimpleLock, this.mStyle, 0);
        } else if ("style".equals(resourceTypeName)) {
            typedArrayObtainStyledAttributes = this.mContext.obtainStyledAttributes(null, R$styleable.COUISimpleLock, 0, this.mStyle);
        }
        if (typedArrayObtainStyledAttributes != null) {
            this.mOutlinedRectangleDrawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISimpleLock_couiOutLinedRectangleIconDrawable);
            this.mFilledRectangleDrawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISimpleLock_couiFilledRectangleIconDrawable);
            this.mGlowEffectDrawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISimpleLock_couiGlowEffectDrawable);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void reset() {
        ValueAnimator valueAnimator = this.mDeleteAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mDeleteAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.mAddAnimator;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.mAddAnimator.cancel();
        }
        Animator animator = this.mFailedAnimator;
        if (animator != null && animator.isRunning()) {
            this.mFailedAnimator.cancel();
        }
        this.mCodeNumber = -1;
        this.animationMode = 0;
        this.mNumberStrList.clear();
        this.mDrawFailedAnimation = false;
        invalidate();
    }

    public void setAllCode(boolean z10) {
        int i9 = this.mRectangleNum;
        if (i9 == 4) {
            if (this.mDrawFailedAnimation || this.mCodeNumber >= 3) {
                return;
            }
            Animator animator = this.mFailedAnimator;
            if (animator != null && animator.isRunning()) {
                return;
            }
        } else if (i9 == 6) {
            if (this.mDrawFailedAnimation || this.mCodeNumber >= 5) {
                return;
            }
            Animator animator2 = this.mFailedAnimator;
            if (animator2 != null && animator2.isRunning()) {
                return;
            }
        }
        if (z10) {
            ValueAnimator valueAnimator = this.mDeleteAnimator;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.mDeleteAnimator.end();
            }
            ValueAnimator valueAnimator2 = this.mAddAnimator;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.mAddAnimator.end();
            }
            this.animationMode = 4;
            this.mRectanglesNumber = this.mCodeNumber;
            int i10 = this.mRectangleNum;
            if (i10 == 4) {
                this.mCodeNumber = 3;
            } else if (i10 == 6) {
                this.mCodeNumber = 5;
            }
            initScaleData();
        }
    }

    public void setClearAll(boolean z10) {
        int i9 = this.mRectangleNum;
        if (i9 == 4) {
            int i10 = this.mCodeNumber;
            if (i10 == -1 || this.mDrawFailedAnimation || i10 > 3 || !z10) {
                return;
            }
            Animator animator = this.mFailedAnimator;
            if (animator != null && animator.isRunning()) {
                return;
            }
        } else if (i9 == 6) {
            int i11 = this.mCodeNumber;
            if (i11 == -1 || this.mDrawFailedAnimation || i11 > 5 || !z10) {
                return;
            }
            Animator animator2 = this.mFailedAnimator;
            if (animator2 != null && animator2.isRunning()) {
                return;
            }
        }
        ValueAnimator valueAnimator = this.mDeleteAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mDeleteAnimator.end();
        }
        if (this.mDotSpringAnimations != null) {
            int i12 = 0;
            while (true) {
                i[] iVarArr = this.mDotSpringAnimations;
                if (i12 >= iVarArr.length) {
                    break;
                }
                i iVar = iVarArr[i12];
                if (iVar != null && iVar.f9042i) {
                    iVar.c();
                }
                i12++;
            }
        }
        if (this.mGlowProgressAnimators != null) {
            int i13 = 0;
            while (true) {
                ValueAnimator[] valueAnimatorArr = this.mGlowProgressAnimators;
                if (i13 >= valueAnimatorArr.length) {
                    break;
                }
                ValueAnimator valueAnimator2 = valueAnimatorArr[i13];
                if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                    this.mGlowProgressAnimators[i13].cancel();
                }
                i13++;
            }
        }
        ValueAnimator valueAnimator3 = this.mAddAnimator;
        if (valueAnimator3 != null && valueAnimator3.isRunning()) {
            this.mAddAnimator.end();
        }
        LinkedList<String> linkedList = this.mNumberStrList;
        if (linkedList != null) {
            linkedList.clear();
        }
        initScaleData();
        this.mOpacity = 0;
        this.animationMode = 3;
        this.mRectanglesNumber = this.mCodeNumber;
        this.mCodeNumber = -1;
        this.mDeleteAnimator = createMorphingAnimationFilledToOutLined();
    }

    public void setDeleteLast(boolean z10) {
        int i9;
        ValueAnimator valueAnimator;
        int i10 = this.mRectangleNum;
        if ((i10 == 4 || i10 == 6) && ((i9 = this.mCodeNumber) == -1 || !z10 || i9 >= i10 - 1)) {
            return;
        }
        LinkedList<String> linkedList = this.mNumberStrList;
        if (linkedList != null && !linkedList.isEmpty()) {
            this.mNumberStrList.removeFirst();
            String str = this.mDecription;
            if (str != null && this.mNumberStrList != null) {
                this.mDecription = str.replace('y', String.valueOf(this.mRectangleNum).charAt(0));
                announceForAccessibility(this.mDecription.replace('x', String.valueOf(this.mNumberStrList.size()).charAt(0)));
            }
        }
        int i11 = this.mCodeNumber;
        this.mCodeNumber = i11 - 1;
        if (this.mDrawFailedAnimation) {
            return;
        }
        Animator animator = this.mFailedAnimator;
        if (animator == null || !animator.isRunning()) {
            this.animationMode = 1;
            if (this.mCodeNumber < -1) {
                this.mCodeNumber = -1;
                return;
            }
            ValueAnimator valueAnimator2 = this.mDeleteAnimator;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.mDeleteAnimator.end();
            }
            if (i11 < 0 || i11 >= this.mRectangleNum) {
                return;
            }
            if (!isTransparentStyle()) {
                ValueAnimator valueAnimator3 = this.mAddAnimator;
                if (valueAnimator3 != null && valueAnimator3.isRunning()) {
                    this.mAddAnimator.end();
                }
                ValueAnimator valueAnimatorCreateMorphingAnimationFilledToOutLined = createMorphingAnimationFilledToOutLined();
                this.mDeleteAnimator = valueAnimatorCreateMorphingAnimationFilledToOutLined;
                valueAnimatorCreateMorphingAnimationFilledToOutLined.start();
                return;
            }
            this.mIsInputAnimation[i11] = false;
            i iVar = this.mDotSpringAnimations[i11];
            this.fto_lastDraw = false;
            j jVar = iVar.x;
            if (jVar != null) {
                jVar.f9059i = GLOW_FADE_IN_START;
                jVar.a(GLOW_FADE_IN_START);
                this.mDotSpringAnimations[i11].k(GLOW_FADE_IN_START);
                ValueAnimator[] valueAnimatorArr = this.mGlowProgressAnimators;
                if (valueAnimatorArr == null || (valueAnimator = valueAnimatorArr[i11]) == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.mGlowProgressAnimators[i11].cancel();
            }
        }
    }

    public void setFailed(boolean z10) {
        Animator animator = this.mFailedAnimator;
        if (animator != null && animator.isRunning()) {
            this.mFailedAnimator.end();
        }
        initScaleData();
        this.mDrawFailedAnimation = z10;
    }

    public void setFilledRectangleDrawable(Drawable drawable) {
        this.mFilledRectangleDrawable = drawable;
    }

    public void setFingerprintRecognition(boolean z10) {
        this.isFingerprintMode = z10;
    }

    public void setInternalTranslationX(float f3) {
        this.mTransitionX = f3;
    }

    public void setInternalTranslationY(float f3) {
        this.mTransitionY = f3;
    }

    public void setOneCode(int i9) {
        ValueAnimator valueAnimator;
        int i10 = this.mRectangleNum;
        if (i10 == 4) {
            if (this.mCodeNumber > 3) {
                return;
            }
        } else if (i10 == 6 && this.mCodeNumber > 5) {
            return;
        }
        if (i10 == 4) {
            if (this.mCodeNumber == 3) {
                this.mCodeNumber = -1;
            }
        } else if (i10 == 6 && this.mCodeNumber == 5) {
            this.mCodeNumber = -1;
        }
        int i11 = this.mCodeNumber + 1;
        if (i11 < 0 || i11 >= i10) {
            return;
        }
        ValueAnimator valueAnimator2 = this.mDeleteAnimator;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.mDeleteAnimator.end();
        }
        ValueAnimator valueAnimator3 = this.mAddAnimator;
        if (valueAnimator3 != null && valueAnimator3.isRunning()) {
            this.mAddAnimator.end();
        }
        this.animationMode = 2;
        this.mCodeNumber++;
        this.mIsInputAnimation[i11] = true;
        this.mCircleScales[i11] = 0.0f;
        this.mOpacitys[i11] = 0;
        this.mGlowScales[i11] = 0.0f;
        this.mGlowOpacitys[i11] = 0;
        this.mAnimaProgresses[i11] = 0.0f;
        this.mLastValues[i11] = 0.0f;
        this.mInitialGlowScales[i11] = 0.0f;
        this.mInitialGlowOpacitys[i11] = 0;
        if (createPreAnimationOutLinedToFilled(i11) == null && (valueAnimator = this.mAddAnimator) != null) {
            valueAnimator.start();
        }
        if (this.mNumberStrList != null) {
            String strValueOf = String.valueOf(i9);
            if (this.mCodeNumber != this.mRectangleNum - 1) {
                this.mNumberStrList.addFirst(strValueOf);
            } else {
                this.mNumberStrList.clear();
            }
        }
    }

    public void setOpacity(int i9) {
        this.mOpacity = i9;
    }

    public void setOutlinedRectangleDrawable(Drawable drawable) {
        this.mOutlinedRectangleDrawable = drawable;
    }

    public void setRectanglePadding(int i9) {
        this.mRectanglePadding = i9;
    }

    public void setRectangleType(int i9) {
        this.mRectangleType = i9;
    }

    @Override // android.view.View
    public void setScaleX(float f3) {
        this.mScaleX = f3;
    }

    @Override // android.view.View
    public void setScaleY(float f3) {
        this.mScaleY = f3;
    }

    public void setSimpleLockType(int i9) {
        if (i9 == 0) {
            this.mRectangleNum = 4;
            this.mRectanglesWidth = (this.mRectanglePadding * 3) + (this.mDrawableWidth * 4);
        } else if (i9 == 1) {
            this.mRectangleNum = 6;
            this.mRectanglesWidth = (this.mRectanglePadding * 5) + (this.mDrawableWidth * 6);
        }
        initScaleTransitions();
        this.mCodeImageStart = (this.mContentWidth - this.mRectanglesWidth) / 2;
        invalidate();
    }

    public COUISimpleLock(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiSimpleLockStyle);
    }

    public COUISimpleLock(Context context, AttributeSet attributeSet, int i9) {
        this(context, attributeSet, i9, a8.e.E(context) ? R$style.Widget_COUI_COUISimpleLock_Dark : R$style.Widget_COUI_COUISimpleLock);
    }

    public COUISimpleLock(Context context, AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        this.mCodeNumber = -1;
        this.DELETE_ANIMATION = 1;
        this.ADD_ANIMATION = 2;
        this.CLEAR_ALL_ANIMATION = 3;
        this.DRAW_ALL_ANIMATION = 4;
        this.FAILED_ANIMATION = 5;
        this.MORPHING_OUTLINED_TO_FILLED_TIME = 230;
        this.MORPHING_FILLED_TO_OUTLINED_TIME = 230;
        this.SHAKE_AND_FALL_TIME = 800;
        this.FALL_SPEED = 250;
        this.FALL_HEIGHT = 150;
        this.SHAKE_X_POINT = new float[]{GLOW_FADE_IN_START, 30.0f, -28.0f, 14.0f, -8.0f, 4.0f, -3.0f, GLOW_FADE_IN_START};
        this.DELAY_FOUR = new float[]{GLOW_FADE_IN_START, 38.5f, 91.0f, 63.0f};
        this.DELAY_SIX = new float[]{GLOW_FADE_IN_START, 38.5f, 91.0f, 63.0f, 38.5f, 70.0f};
        this.mRectanglesWidth = 0;
        this.mGlowEffectDrawable = null;
        this.mDrawable = null;
        this.mMinimumVisibleChange = 1.0E-4f;
        this.fto_lastDraw = false;
        this.otf_lastDraw = false;
        this.fail_lastDraw = false;
        this.animationMode = 0;
        this.mDrawFailedAnimation = false;
        this.mSpringAddAnimator = null;
        this.mGlowProgressAnimator = null;
        this.mGlowFadeInStarted = false;
        this.mGlowFadeOutStarted = false;
        this.mAddAnimator = null;
        this.mDeleteAnimator = null;
        this.mFailedAnimator = null;
        this.mScaleX = GLOW_FADE_IN_START;
        this.mScaleY = GLOW_FADE_IN_START;
        this.mPreValue = GLOW_FADE_IN_START;
        this.mCurValue = GLOW_FADE_IN_START;
        this.mCircleScale = GLOW_FADE_IN_START;
        this.mOpacity = 0;
        this.mGlowScale = GLOW_FADE_IN_START;
        this.mGlowOpacity = 0;
        this.mTransitionX = GLOW_FADE_IN_START;
        this.mTransitionY = GLOW_FADE_IN_START;
        this.isFingerprintMode = false;
        this.mRectangleType = -1;
        this.mRectangleNum = -1;
        this.mNumberStrList = null;
        this.mTouchHelper = null;
        this.mDecription = null;
        this.mIsVibrator = true;
        this.mDeleteAnimatorInterpolator = new com.coui.appcompat.animation.b(0);
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            this.mStyle = attributeSet.getStyleAttribute();
        } else {
            this.mStyle = i9;
        }
        this.mContext = context;
        setForceDarkAllowed(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISimpleLock, i9, i10);
        this.mRectanglePadding = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISimpleLock_couiRectanglePadding, 0);
        this.mOutlinedRectangleDrawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISimpleLock_couiOutLinedRectangleIconDrawable);
        this.mFilledRectangleDrawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISimpleLock_couiFilledRectangleIconDrawable);
        this.mGlowEffectDrawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISimpleLock_couiGlowEffectDrawable);
        this.mRectangleType = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUISimpleLock_couiCircleNum, 0);
        typedArrayObtainStyledAttributes.recycle();
        Drawable drawable = this.mFilledRectangleDrawable;
        if (drawable != null) {
            this.mDrawable = drawable;
            this.mDrawableWidth = drawable.getIntrinsicWidth();
            this.mDrawableHeight = this.mDrawable.getIntrinsicHeight();
            int i11 = this.mRectangleType;
            if (i11 == 0) {
                this.mRectangleNum = 4;
                this.mRectanglesWidth = (this.mRectanglePadding * 3) + (this.mDrawableWidth * 4);
            } else if (i11 == 1) {
                this.mRectangleNum = 6;
                this.mRectanglesWidth = (this.mRectanglePadding * 5) + (this.mDrawableWidth * 6);
            }
        }
        SimpleLockTouchHelper simpleLockTouchHelper = new SimpleLockTouchHelper(this);
        this.mTouchHelper = simpleLockTouchHelper;
        t0.j(this, simpleLockTouchHelper);
        LinkedList<String> linkedList = new LinkedList<>();
        this.mNumberStrList = linkedList;
        linkedList.clear();
        this.mDecription = context.getResources().getString(R$string.coui_simple_lock_access_description);
        setImportantForAccessibility(1);
        this.mIsLinearMotorVersion = d3.a.a();
        this.mGlowBoundsOffset = context.getResources().getDimensionPixelOffset(R$dimen.coui_glow_ball_offset);
        initScaleTransitions();
    }

    private void drawFilledRectangle(Canvas canvas, int i9, int i10, int i11, int i12, int i13) {
        Drawable drawableNewDrawable = this.mFilledRectangleDrawable.getConstantState().newDrawable();
        this.mDrawable = drawableNewDrawable;
        float f3 = this.mTransitionX;
        drawableNewDrawable.setBounds((int) (i10 + f3), i9, (int) (i11 + f3), i12);
        this.mDrawable.setAlpha(i13 > 0 ? MAX_OPACITY : 0);
        this.mDrawable.draw(canvas);
    }
}
