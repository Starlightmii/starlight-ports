package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.os.LinearmotorVibrator;
import com.oplus.pantanal.log.printer.PrinterConfigKt;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.C0057b4;
import com.oplus.systemui.plugins.r8.Yp;
import com.oplus.systemui.plugins.r8.fr;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class COUIFastScroller extends RecyclerView.ItemDecoration implements RecyclerView.OnItemTouchListener {
    private static final int ANIMATION_STATE_FADING_IN = 1;
    private static final int ANIMATION_STATE_FADING_OUT = 3;
    private static final int ANIMATION_STATE_IN = 2;
    private static final int ANIMATION_STATE_OUT = 0;
    private static final int DIRECTION = 1;
    private static final int DRAG_NONE = 0;
    private static final int DRAG_X = 1;
    private static final int DRAG_Y = 2;
    private static final String HEIGHT_ANIM_HOLDER = "HEIGHT_ANIM_HOLDER";
    private static final int HIDE_DELAY_AFTER_DRAGGING_MS = 2000;
    private static final int HIDE_DELAY_AFTER_VISIBLE_MS = 2000;
    private static final int HIDE_DURATION_MS = 160;
    private static final String MEDIUM_FONT = "sans-serif-medium";
    private static final int MIN_VELOCITY_WEAK = 250;
    private static final int MIN_VELOCITY_WEAKEST = 70;
    public static final int MIN_VIBRATOR_TIME = 100;
    private static final int SCROLLBAR_FULL_OPAQUE = 255;
    private static final int SHOW_DURATION_MS = 160;
    private static final int STATE_DRAGGING = 2;
    private static final int STATE_HIDDEN = 0;
    private static final int STATE_VISIBLE = 1;
    private static final String THUMB_TRANSLATE_X_HOLDER = "THUMB_TRANSLATE_X_HOLDER";
    private static final float TOUCH_SCALE_FACTOR = 2.5f;
    private static final String WIDTH_ANIM_HOLDER = "WIDTH_ANIM_HOLDER";
    private float mCurrentThumbShadowX;
    private float mCurrentThumbShadowY;
    private final int mDefaultVerticalMarginEnd;
    private final int mDefaultVerticalThumbHeight;
    private final int mDefaultVerticalThumbWidth;
    private final String mDots;
    private boolean mHasMotorVibrator;
    private final float mHeightEndScale;
    private PropertyValuesHolder mHeightScaleHolder;
    private ValueAnimator mMessageAlphaAnimator;
    private MessageAnimatorUpdateListener mMessageAnimatorUpdateListener;
    private final Drawable mMessageBackgroundDrawable;
    private int mMessageBackgroundHeight;
    private final int mMessageBackgroundInternalPadding;
    private int mMessageBackgroundShadowPaddingEnd;
    private int mMessageBackgroundShadowPaddingTop;
    private final int mMessageBackgroundTopOffset;
    private final int mMessageMarginEnd;
    private final int mMessageMaximumWidth;
    private final int mMessageMinimumWidth;
    private TextPaint mMessagePaint;
    private final int mMessageTextPadding;
    private float mMessageTextShadowPaddingY;
    private float mMessageWidth;
    private boolean mNeedShowMessage;
    private PressAnimatorListener mPressAnimatorListener;
    private RecyclerView mRecyclerView;
    private final int mScaleEndThumbTranslateX;
    private float mScaleEndThumbTranslateY;
    private final int mScaleEndVerticalThumbHeight;
    private final int mScaleEndVerticalThumbWidth;
    private final int mScrollbarMinimumRange;
    private float mTextWidth;
    private float mTextX;
    private float mTextY;
    private int mThumbBackgroundShadowPaddingEnd;
    private int mThumbBackgroundShadowPaddingTop;
    private int mThumbBottomMargin;
    private final int mThumbDrawableBackgroundScaleCenterX;
    private final int mThumbDrawableBackgroundScaleCenterY;
    private ValueAnimator mThumbScaleAnimator;
    private ThumbScaleAnimatorUpdateListener mThumbScaleAnimatorUpdateListener;
    private int mThumbTopMargin;
    private PropertyValuesHolder mThumbTranslateXHolder;
    private VelocityTracker mVelocityTracker;
    private float mVerticalDragY;
    private int mVerticalThumbCenterY;
    private final Drawable mVerticalThumbDrawable;
    private final Drawable mVerticalThumbDrawableBackground;
    private int mVibrateLevel;
    private final float mWidthEndScale;
    private PropertyValuesHolder mWidthScaleHolder;
    private float mCurrentWidthScale = 1.0f;
    private float mCurrentHeightScale = 1.0f;
    private float mCurrentThumbTranslateX = 0.0f;
    private float mCurrentThumbTranslateScaleX = 0.0f;
    private float mCurrentThumbTranslateY = 0.0f;
    private final PathInterpolator mCommonInterpolator = new C0057b4(0);
    private AnimatorSet mPressAnimators = new AnimatorSet();
    private int mPressAnimatorState = 0;
    private float mMessageAlphaAnimatedValue = 0.0f;
    private String mMessage = "";
    private String mRealShowMessage = "";
    private boolean mIsThumbAlwaysShow = false;
    private int mRecyclerViewWidth = 0;
    private int mRecyclerViewHeight = 0;
    private int mTrackerMaxVelocity = 8000;
    private int mLowVelocityThreshold = PrinterConfigKt.MSG_LEN_DEFAULT;
    private int mMidVelocityThreshold = 6000;
    private int mTrackerPeriod = 1000;
    private long lastVibratorTime = -1;
    private Object mLinearMotorVibrator = null;
    private boolean mEnableAdaptiveVibrator = true;
    private boolean mEnabled = true;
    private boolean mNeedVerticalScrollbar = false;
    private int mState = 0;
    private int mDragState = 0;
    private float mVibrateIntensity = 1.0f;
    private final int[] mVerticalRange = new int[2];
    final ValueAnimator mShowHideAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
    int mAnimationState = 0;
    private final Runnable mHideRunnable = new Runnable() { // from class: androidx.recyclerview.widget.COUIFastScroller.1
        @Override // java.lang.Runnable
        public void run() {
            if (COUIFastScroller.this.mIsThumbAlwaysShow) {
                return;
            }
            COUIFastScroller.this.hide(160);
        }
    };
    private final RecyclerView.OnScrollListener mOnScrollListener = new RecyclerView.OnScrollListener() { // from class: androidx.recyclerview.widget.COUIFastScroller.2
        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            if (COUIFastScroller.this.mEnabled) {
                COUIFastScroller.this.performFeedback();
                COUIFastScroller.this.updateScrollPosition(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
            }
        }
    };

    public class AnimatorListener extends AnimatorListenerAdapter {
        private boolean mCanceled = false;

        public AnimatorListener() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.mCanceled = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.mCanceled) {
                this.mCanceled = false;
                return;
            }
            if (((Float) COUIFastScroller.this.mShowHideAnimator.getAnimatedValue()).floatValue() == 0.0f) {
                COUIFastScroller cOUIFastScroller = COUIFastScroller.this;
                cOUIFastScroller.mAnimationState = 0;
                cOUIFastScroller.setState(0);
            } else {
                COUIFastScroller cOUIFastScroller2 = COUIFastScroller.this;
                cOUIFastScroller2.mAnimationState = 2;
                cOUIFastScroller2.requestRedraw();
            }
        }
    }

    public class AnimatorUpdater implements ValueAnimator.AnimatorUpdateListener {
        public AnimatorUpdater() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            COUIFastScroller.this.mVerticalThumbDrawableBackground.setAlpha(iFloatValue);
            COUIFastScroller.this.mVerticalThumbDrawable.setAlpha(iFloatValue);
            COUIFastScroller.this.requestRedraw();
        }
    }

    public class MessageAnimatorUpdateListener implements ValueAnimator.AnimatorUpdateListener {
        private MessageAnimatorUpdateListener() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            COUIFastScroller.this.mMessageAlphaAnimatedValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            int i = (int) (COUIFastScroller.this.mMessageAlphaAnimatedValue * 255.0f);
            COUIFastScroller.this.mMessageBackgroundDrawable.setAlpha(i);
            COUIFastScroller.this.mMessagePaint.setAlpha(i);
            COUIFastScroller.this.requestRedraw();
        }
    }

    public class PressAnimatorListener extends AnimatorListenerAdapter {
        private boolean isCancel = false;

        public PressAnimatorListener() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.isCancel = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.isCancel) {
                this.isCancel = false;
            } else if (COUIFastScroller.this.mCurrentWidthScale != 1.0f) {
                COUIFastScroller.this.mPressAnimatorState = 2;
            } else {
                COUIFastScroller.this.mPressAnimatorState = 0;
            }
        }
    }

    public class ThumbScaleAnimatorUpdateListener implements ValueAnimator.AnimatorUpdateListener {
        private ThumbScaleAnimatorUpdateListener() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            COUIFastScroller.this.mCurrentHeightScale = ((Float) valueAnimator.getAnimatedValue(COUIFastScroller.HEIGHT_ANIM_HOLDER)).floatValue();
            COUIFastScroller.this.mCurrentWidthScale = ((Float) valueAnimator.getAnimatedValue(COUIFastScroller.WIDTH_ANIM_HOLDER)).floatValue();
            COUIFastScroller.this.mCurrentThumbTranslateScaleX = ((Float) valueAnimator.getAnimatedValue(COUIFastScroller.THUMB_TRANSLATE_X_HOLDER)).floatValue();
            COUIFastScroller cOUIFastScroller = COUIFastScroller.this;
            cOUIFastScroller.mCurrentThumbTranslateX = cOUIFastScroller.mCurrentThumbTranslateScaleX * COUIFastScroller.this.mScaleEndThumbTranslateX;
            COUIFastScroller cOUIFastScroller2 = COUIFastScroller.this;
            cOUIFastScroller2.mCurrentThumbTranslateY = COUIFastScroller.this.mScaleEndThumbTranslateY * cOUIFastScroller2.mCurrentThumbTranslateScaleX;
            COUIFastScroller.this.requestRedraw();
        }
    }

    public COUIFastScroller(RecyclerView recyclerView, Context context) {
        this.mScaleEndThumbTranslateY = 0.0f;
        this.mHasMotorVibrator = true;
        this.mMessageBackgroundHeight = 0;
        this.mMessageBackgroundShadowPaddingEnd = 0;
        this.mThumbBackgroundShadowPaddingEnd = 0;
        this.mMessageBackgroundShadowPaddingTop = 0;
        this.mThumbBackgroundShadowPaddingTop = 0;
        this.mCurrentThumbShadowY = 0.0f;
        this.mCurrentThumbShadowX = 0.0f;
        this.mMessageTextShadowPaddingY = 0.0f;
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_default_width);
        this.mDefaultVerticalThumbWidth = dimensionPixelOffset;
        int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_default_height);
        this.mDefaultVerticalThumbHeight = dimensionPixelOffset2;
        this.mDefaultVerticalMarginEnd = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_default_vertical_margin_end);
        int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_scale_end_width);
        this.mScaleEndVerticalThumbWidth = dimensionPixelOffset3;
        int dimensionPixelOffset4 = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_scale_end_height);
        this.mScaleEndVerticalThumbHeight = dimensionPixelOffset4;
        this.mThumbDrawableBackgroundScaleCenterX = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_bar_background_scale_x_offset);
        this.mThumbBackgroundShadowPaddingEnd = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_scale_shadow_padding_end);
        this.mThumbBackgroundShadowPaddingTop = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_scale_shadow_padding_top);
        this.mThumbDrawableBackgroundScaleCenterY = dimensionPixelOffset2 / 2;
        this.mWidthEndScale = dimensionPixelOffset3 / dimensionPixelOffset;
        this.mHeightEndScale = dimensionPixelOffset4 / dimensionPixelOffset2;
        Drawable drawable = context.getDrawable(R.drawable.coui_fast_scroller_slide_bar_background);
        this.mVerticalThumbDrawableBackground = drawable;
        drawable.setBounds(0, 0, dimensionPixelOffset, dimensionPixelOffset2);
        drawable.setAlpha(SCROLLBAR_FULL_OPAQUE);
        Drawable drawable2 = context.getDrawable(R.drawable.coui_fast_scroller_union);
        this.mVerticalThumbDrawable = drawable2;
        this.mScaleEndThumbTranslateX = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_bar_thumb_translate_x);
        this.mScaleEndThumbTranslateY = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_bar_thumb_translate_y);
        this.mCurrentThumbShadowY = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_bar_thumb_shadow_padding_y);
        this.mCurrentThumbShadowX = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_bar_thumb_shadow_padding_x);
        int dimensionPixelOffset5 = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_union_width);
        int dimensionPixelOffset6 = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_union_height);
        int i = (dimensionPixelOffset - dimensionPixelOffset5) / 2;
        int i2 = (dimensionPixelOffset2 - dimensionPixelOffset6) / 2;
        drawable2.setBounds(i, i2, dimensionPixelOffset5 + i, dimensionPixelOffset6 + i2);
        drawable2.setAlpha(SCROLLBAR_FULL_OPAQUE);
        Drawable drawable3 = context.getDrawable(R.drawable.coui_fast_scroller_message_background);
        this.mMessageBackgroundDrawable = drawable3;
        drawable3.setAlpha(0);
        this.mMessageTextPadding = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_message_text_padding);
        this.mMessageBackgroundInternalPadding = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_message_background_internal_padding);
        this.mMessageBackgroundTopOffset = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_message_background_top_offset);
        this.mMessageBackgroundHeight = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_message_minimum_height);
        this.mMessageBackgroundShadowPaddingEnd = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_message_shadow_padding_end);
        this.mMessageBackgroundShadowPaddingTop = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_message_shadow_padding_top);
        this.mMessageTextShadowPaddingY = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_message_text_shadow_padding_top);
        this.mMessageMaximumWidth = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_max_message_width);
        this.mMessageMinimumWidth = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_message_minimum_width);
        this.mMessageMarginEnd = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_message_margin_end);
        this.mDots = context.getString(R.string.fast_scroller_dots);
        this.mScrollbarMinimumRange = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_minimum_range);
        this.mThumbTopMargin = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_thumb_top_margin);
        this.mThumbBottomMargin = context.getResources().getDimensionPixelOffset(R.dimen.coui_fast_scroller_thumb_bottom_margin);
        this.mHasMotorVibrator = VibrateUtils.isLinearMotorVersion(context);
        initMessagePaint(context);
        initAnimators();
        attachToRecyclerView(recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelHide() {
        this.mRecyclerView.removeCallbacks(this.mHideRunnable);
    }

    private void computeVelocityWithTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            initOrResetVelocityTracker();
            this.mVelocityTracker.addMovement(motionEvent);
            return;
        }
        if (action != 1) {
            if (action == 2) {
                initVelocityTrackerIfNotExists();
                this.mVelocityTracker.addMovement(motionEvent);
                return;
            } else if (action != 3) {
                return;
            }
        }
        recycleVelocityTracker();
    }

    private void destroyCallbacks() {
        this.mRecyclerView.removeItemDecoration(this);
        this.mRecyclerView.removeOnItemTouchListener(this);
        this.mRecyclerView.removeOnScrollListener(this.mOnScrollListener);
        cancelHide();
    }

    private void drawVerticalScrollbar(Canvas canvas) {
        int i;
        int i2;
        float f;
        float f2;
        float f3;
        this.mVerticalThumbDrawableBackground.mutate();
        this.mVerticalThumbDrawable.mutate();
        int i3 = this.mRecyclerViewWidth;
        int i4 = this.mVerticalThumbCenterY;
        int i5 = (i4 - (this.mDefaultVerticalThumbHeight / 2)) + this.mThumbBackgroundShadowPaddingTop;
        float f4 = ((i4 - (this.mScaleEndVerticalThumbHeight / 2.0f)) - this.mMessageBackgroundTopOffset) + this.mMessageBackgroundShadowPaddingTop;
        float f5 = -this.mCurrentThumbTranslateY;
        float f6 = -this.mCurrentThumbShadowY;
        float f7 = -this.mMessageTextShadowPaddingY;
        if (isLayoutRTL()) {
            int i6 = this.mDefaultVerticalMarginEnd;
            i = i6 - this.mThumbBackgroundShadowPaddingEnd;
            f = ((i6 + this.mScaleEndVerticalThumbWidth) - this.mMessageMarginEnd) - this.mMessageBackgroundShadowPaddingEnd;
            f2 = this.mCurrentThumbTranslateX;
            f3 = -this.mCurrentThumbShadowX;
            i2 = this.mThumbDrawableBackgroundScaleCenterX - i;
        } else {
            int i7 = i3 - this.mDefaultVerticalThumbWidth;
            int i8 = this.mDefaultVerticalMarginEnd;
            i = (i7 - i8) + this.mThumbBackgroundShadowPaddingEnd;
            float f8 = this.mMessageBackgroundShadowPaddingEnd + ((((i3 - this.mMessageWidth) - this.mScaleEndVerticalThumbWidth) - i8) - this.mMessageMarginEnd);
            float f9 = -this.mCurrentThumbTranslateX;
            float f10 = this.mCurrentThumbShadowX;
            i2 = (i3 - i) - this.mThumbDrawableBackgroundScaleCenterX;
            f = f8;
            f2 = f9;
            f3 = f10;
        }
        int iSave = canvas.save();
        canvas.translate(i, i5);
        int iSave2 = canvas.save();
        float f11 = i2;
        canvas.scale(this.mCurrentWidthScale, this.mCurrentHeightScale, f11, this.mThumbDrawableBackgroundScaleCenterY);
        this.mVerticalThumbDrawableBackground.draw(canvas);
        canvas.restoreToCount(iSave2);
        canvas.translate(f3, f6);
        canvas.translate(f2, f5);
        canvas.scale(this.mCurrentWidthScale, this.mCurrentHeightScale, f11, this.mThumbDrawableBackgroundScaleCenterY);
        this.mVerticalThumbDrawable.draw(canvas);
        canvas.restoreToCount(iSave);
        if (!this.mNeedShowMessage || this.mMessageAlphaAnimatedValue == 0.0f) {
            return;
        }
        int iSave3 = canvas.save();
        canvas.translate(f, f4);
        this.mMessageBackgroundDrawable.draw(canvas);
        canvas.translate(0.0f, f7);
        canvas.drawText(this.mRealShowMessage, this.mTextX, this.mTextY, this.mMessagePaint);
        canvas.restoreToCount(iSave3);
    }

    private void executePressAnimator(boolean z) {
        this.mWidthScaleHolder.setFloatValues(this.mCurrentWidthScale, z ? this.mWidthEndScale : 1.0f);
        this.mHeightScaleHolder.setFloatValues(this.mCurrentHeightScale, z ? this.mHeightEndScale : 1.0f);
        this.mThumbTranslateXHolder.setFloatValues(this.mCurrentThumbTranslateScaleX, z ? 1.0f : 0.0f);
        if (this.mNeedShowMessage) {
            this.mMessageAlphaAnimator.setFloatValues(this.mMessageAlphaAnimatedValue, z ? 1.0f : 0.0f);
        }
        this.mPressAnimators.start();
    }

    private boolean filterVibrator() {
        if (this.lastVibratorTime == -1) {
            this.lastVibratorTime = System.currentTimeMillis();
            return false;
        }
        if (System.currentTimeMillis() - this.lastVibratorTime < 100) {
            return true;
        }
        this.lastVibratorTime = System.currentTimeMillis();
        return false;
    }

    private int[] getVerticalRange() {
        int[] iArr = this.mVerticalRange;
        iArr[0] = this.mThumbTopMargin;
        iArr[1] = this.mRecyclerViewHeight - this.mThumbBottomMargin;
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hide(int i) {
        int i2 = this.mAnimationState;
        if (i2 == 1) {
            this.mShowHideAnimator.cancel();
        } else if (i2 != 2) {
            return;
        }
        this.mAnimationState = 3;
        ValueAnimator valueAnimator = this.mShowHideAnimator;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.mShowHideAnimator.setDuration(i);
        this.mShowHideAnimator.start();
    }

    private void initAnimators() {
        this.mShowHideAnimator.addListener(new AnimatorListener());
        this.mShowHideAnimator.addUpdateListener(new AnimatorUpdater());
        this.mShowHideAnimator.setInterpolator(this.mCommonInterpolator);
        this.mThumbScaleAnimatorUpdateListener = new ThumbScaleAnimatorUpdateListener();
        this.mPressAnimatorListener = new PressAnimatorListener();
        this.mMessageAnimatorUpdateListener = new MessageAnimatorUpdateListener();
        this.mWidthScaleHolder = PropertyValuesHolder.ofFloat(WIDTH_ANIM_HOLDER, 0.0f, 0.0f);
        this.mHeightScaleHolder = PropertyValuesHolder.ofFloat(HEIGHT_ANIM_HOLDER, 0.0f, 0.0f);
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(THUMB_TRANSLATE_X_HOLDER, 0.0f, 0.0f);
        this.mThumbTranslateXHolder = propertyValuesHolderOfFloat;
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(this.mWidthScaleHolder, this.mHeightScaleHolder, propertyValuesHolderOfFloat);
        this.mThumbScaleAnimator = valueAnimatorOfPropertyValuesHolder;
        valueAnimatorOfPropertyValuesHolder.setDuration(200L);
        this.mThumbScaleAnimator.setInterpolator(this.mCommonInterpolator);
        this.mThumbScaleAnimator.addUpdateListener(this.mThumbScaleAnimatorUpdateListener);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(new float[0]);
        this.mMessageAlphaAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(this.mMessageAnimatorUpdateListener);
        this.mMessageAlphaAnimator.setDuration(160L);
        this.mMessageAlphaAnimator.setInterpolator(this.mCommonInterpolator);
        resetPressAnimator(false);
    }

    private void initMessagePaint(Context context) {
        TextPaint textPaint = new TextPaint();
        this.mMessagePaint = textPaint;
        textPaint.setAntiAlias(true);
        this.mMessagePaint.setTextSize(context.getResources().getDimensionPixelSize(R.dimen.coui_fast_scroller_message_text_size));
        this.mMessagePaint.setTypeface(Typeface.create(MEDIUM_FONT, 0));
        this.mMessagePaint.setColor(fr.s(context, R.attr.couiColorPrimaryNeutral));
        this.mMessagePaint.setAlpha(0);
        Paint.FontMetrics fontMetrics = this.mMessagePaint.getFontMetrics();
        float f = fontMetrics.bottom;
        this.mTextY = ((this.mScaleEndVerticalThumbHeight + (f - fontMetrics.top)) / 2.0f) - f;
    }

    private void initOrResetVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    private void initVelocityTrackerIfNotExists() {
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
    }

    private boolean isLayoutRTL() {
        RecyclerView recyclerView = this.mRecyclerView;
        WeakHashMap weakHashMap = Yp.a;
        return recyclerView.getLayoutDirection() == 1;
    }

    private void letGo() {
        int i = this.mPressAnimatorState;
        if (i == 1) {
            this.mPressAnimators.cancel();
        } else if (i != 2) {
            return;
        }
        this.mPressAnimatorState = 3;
        executePressAnimator(false);
    }

    private boolean performAdaptiveFeedback() {
        VelocityTracker velocityTracker;
        if (this.mLinearMotorVibrator == null) {
            LinearmotorVibrator linearMotorVibrator = VibrateUtils.getLinearMotorVibrator(this.mRecyclerView.getContext());
            this.mLinearMotorVibrator = linearMotorVibrator;
            this.mHasMotorVibrator = linearMotorVibrator != null;
        }
        if (this.mLinearMotorVibrator == null || (velocityTracker = this.mVelocityTracker) == null) {
            return false;
        }
        velocityTracker.computeCurrentVelocity(this.mTrackerPeriod, this.mTrackerMaxVelocity);
        int iAbs = (int) Math.abs(this.mVelocityTracker.getYVelocity());
        int i = iAbs > this.mMidVelocityThreshold ? 0 : 1;
        if ((iAbs > 70 && iAbs < 250 && filterVibrator()) || iAbs < 70) {
            return true;
        }
        VibrateUtils.setLinearMotorVibratorStrength((LinearmotorVibrator) this.mLinearMotorVibrator, i, iAbs, this.mTrackerMaxVelocity, 1200, VibrateUtils.STRENGTH_MAX_GRANULAR, this.mVibrateLevel, this.mVibrateIntensity);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void performFeedback() {
        if (this.mHasMotorVibrator && this.mEnableAdaptiveVibrator) {
            performAdaptiveFeedback();
        }
    }

    private void press() {
        int i = this.mPressAnimatorState;
        if (i != 0) {
            if (i != 3) {
                return;
            } else {
                this.mPressAnimators.cancel();
            }
        }
        this.mPressAnimatorState = 1;
        executePressAnimator(true);
    }

    private void recycleVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    private void resetHideDelay(int i) {
        cancelHide();
        if (this.mIsThumbAlwaysShow) {
            return;
        }
        this.mRecyclerView.postDelayed(this.mHideRunnable, i);
    }

    private void resetPressAnimator(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.mPressAnimators = animatorSet;
        animatorSet.play(this.mThumbScaleAnimator);
        this.mPressAnimators.addListener(this.mPressAnimatorListener);
        if (z) {
            this.mPressAnimators.playTogether(this.mMessageAlphaAnimator);
        }
    }

    private int scrollTo(float f, float f2, int[] iArr, int i) {
        int i2 = iArr[1] - iArr[0];
        if (i2 == 0) {
            return 0;
        }
        return (int) (((f2 - f) / i2) * (i - this.mRecyclerViewHeight));
    }

    private void setupCallbacks() {
        this.mRecyclerView.addItemDecoration(this);
        this.mRecyclerView.addOnItemTouchListener(this);
        this.mRecyclerView.addOnScrollListener(this.mOnScrollListener);
        this.mRecyclerView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: androidx.recyclerview.widget.COUIFastScroller.3
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                VibrateUtils.registerHapticObserver(COUIFastScroller.this.mRecyclerView.getContext());
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                VibrateUtils.unRegisterHapticObserver();
                COUIFastScroller.this.mRecyclerView.removeOnAttachStateChangeListener(this);
                COUIFastScroller.this.cancelHide();
            }
        });
    }

    private void show() {
        int i = this.mAnimationState;
        if (i != 0) {
            if (i != 3) {
                return;
            } else {
                this.mShowHideAnimator.cancel();
            }
        }
        this.mAnimationState = 1;
        ValueAnimator valueAnimator = this.mShowHideAnimator;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.mShowHideAnimator.setDuration(160L);
        this.mShowHideAnimator.start();
    }

    private void verticalScrollTo(float f) {
        int iScrollTo;
        int[] verticalRange = getVerticalRange();
        if (((f <= verticalRange[0] || f >= verticalRange[1]) && !this.mRecyclerView.canScrollVertically(1)) || Math.abs(this.mVerticalThumbCenterY - f) < 2.0f || (iScrollTo = scrollTo(this.mVerticalDragY, f, verticalRange, this.mRecyclerView.computeVerticalScrollRange())) == 0) {
            return;
        }
        this.mRecyclerView.scrollBy(0, iScrollTo);
        this.mVerticalDragY = f;
    }

    public void attachToRecyclerView(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            destroyCallbacks();
        }
        this.mRecyclerView = recyclerView;
        if (recyclerView != null) {
            setupCallbacks();
        }
    }

    public boolean getEnable() {
        return this.mEnabled;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public boolean getNeedShowMessage() {
        return this.mNeedShowMessage;
    }

    public String getRealShowMessage() {
        return this.mRealShowMessage;
    }

    public boolean getThumbAlwaysShow() {
        return this.mIsThumbAlwaysShow;
    }

    public int getThumbBottomMargin() {
        return this.mThumbBottomMargin;
    }

    public int getThumbTopMargin() {
        return this.mThumbTopMargin;
    }

    public Drawable getVerticalThumbDrawable() {
        return this.mVerticalThumbDrawableBackground;
    }

    public boolean isDragging() {
        return this.mState == 2;
    }

    public boolean isPointInsideVerticalThumb(float f, float f2) {
        int i = this.mDefaultVerticalThumbWidth;
        int i2 = this.mDefaultVerticalMarginEnd;
        int i3 = this.mThumbBackgroundShadowPaddingEnd;
        float f3 = (i + i2) - (i3 * TOUCH_SCALE_FACTOR);
        float f4 = (i3 * TOUCH_SCALE_FACTOR) + ((this.mRecyclerViewWidth - i) - i2);
        int i4 = this.mVerticalThumbCenterY;
        int i5 = this.mDefaultVerticalThumbHeight;
        int i6 = this.mThumbBackgroundShadowPaddingTop;
        float f5 = (i6 * TOUCH_SCALE_FACTOR) + (i4 - (i5 / 2.0f));
        float f6 = ((i5 / 2.0f) + i4) - (i6 * TOUCH_SCALE_FACTOR);
        if (isLayoutRTL()) {
            if (f > f3) {
                return false;
            }
        } else if (f < f4) {
            return false;
        }
        return f2 >= f5 && f2 <= f6;
    }

    public boolean isVisible() {
        return this.mState == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        if (this.mRecyclerViewWidth != this.mRecyclerView.getWidth() || this.mRecyclerViewHeight != this.mRecyclerView.getHeight()) {
            this.mRecyclerViewWidth = this.mRecyclerView.getWidth();
            this.mRecyclerViewHeight = this.mRecyclerView.getHeight();
            setState(0);
        } else {
            if (this.mAnimationState == 0 || !this.mNeedVerticalScrollbar) {
                return;
            }
            drawVerticalScrollbar(canvas);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i = this.mState;
        if (i != 1) {
            return i == 2;
        }
        boolean zIsPointInsideVerticalThumb = isPointInsideVerticalThumb(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0 || !zIsPointInsideVerticalThumb) {
            return false;
        }
        this.mDragState = 2;
        this.mVerticalDragY = (int) motionEvent.getY();
        setState(2);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.mState == 0) {
            return;
        }
        if (this.mEnableAdaptiveVibrator) {
            computeVelocityWithTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            if (isPointInsideVerticalThumb(motionEvent.getX(), motionEvent.getY())) {
                this.mDragState = 2;
                this.mVerticalDragY = (int) motionEvent.getY();
                setState(2);
                return;
            }
            return;
        }
        if (action != 1) {
            if (action == 2) {
                if (this.mState == 2) {
                    show();
                    if (this.mDragState == 2) {
                        verticalScrollTo(motionEvent.getY());
                        return;
                    }
                    return;
                }
                return;
            }
            if (action != 3) {
                return;
            }
        }
        if (this.mState == 2) {
            this.mVerticalDragY = 0.0f;
            setState(1);
            this.mDragState = 0;
        }
    }

    public void requestRedraw() {
        this.mRecyclerView.invalidate();
    }

    public void setEnable(boolean z) {
        this.mEnabled = z;
        if (z || this.mState == 0) {
            return;
        }
        hide(160);
    }

    public void setEnableAdaptiveVibrator(boolean z) {
        this.mEnableAdaptiveVibrator = z;
    }

    public void setMessage(String str) {
        if (str == null || str.equals(this.mMessage) || str.trim().equals("")) {
            return;
        }
        this.mMessage = str;
        this.mRealShowMessage = str;
        float fMeasureText = this.mMessagePaint.measureText(str);
        this.mTextWidth = fMeasureText;
        float f = fMeasureText + this.mMessageTextPadding + this.mMessageBackgroundInternalPadding;
        this.mMessageWidth = f;
        if (f > this.mMessageMaximumWidth) {
            for (int i = 1; i < str.length(); i++) {
                String str2 = str.substring(0, str.length() - i) + this.mDots;
                this.mRealShowMessage = str2;
                float fMeasureText2 = this.mMessagePaint.measureText(str2);
                this.mTextWidth = fMeasureText2;
                float f2 = fMeasureText2 + this.mMessageTextPadding + this.mMessageBackgroundInternalPadding;
                this.mMessageWidth = f2;
                if (f2 <= this.mMessageMaximumWidth) {
                    break;
                }
            }
        } else {
            int i2 = this.mMessageMinimumWidth;
            if (f < i2) {
                this.mMessageWidth = i2;
            }
        }
        this.mMessageBackgroundDrawable.setBounds(0, 0, (int) this.mMessageWidth, this.mMessageBackgroundHeight);
        this.mTextX = (this.mMessageWidth - this.mTextWidth) / 2.0f;
        requestRedraw();
    }

    public void setNeedShowMessage(boolean z) {
        if (this.mNeedShowMessage != z) {
            resetPressAnimator(z);
            this.mNeedShowMessage = z;
            requestRedraw();
        }
    }

    public void setState(int i) {
        if (i == 2 && this.mState != 2) {
            press();
            cancelHide();
        }
        if (i == 0) {
            requestRedraw();
        } else {
            show();
        }
        if (this.mState == 2 && i != 2) {
            resetHideDelay(VibrateUtils.STRENGTH_MAX_STEP);
            letGo();
        } else if (i == 1) {
            resetHideDelay(VibrateUtils.STRENGTH_MAX_STEP);
        }
        this.mState = i;
    }

    public void setThumbAlwaysShow(boolean z) {
        if (z != this.mIsThumbAlwaysShow) {
            this.mIsThumbAlwaysShow = z;
            if (z) {
                cancelHide();
            } else if (this.mState == 1) {
                resetHideDelay(VibrateUtils.STRENGTH_MAX_STEP);
            }
        }
    }

    public void setThumbBottomMargin(int i) {
        this.mThumbBottomMargin = i;
    }

    public void setThumbTopMargin(int i) {
        this.mThumbTopMargin = i;
    }

    public void setVibrateIntensity(float f) {
        this.mVibrateIntensity = f;
    }

    public void setVibrateLevel(int i) {
        this.mVibrateLevel = i;
    }

    public void updateScrollPosition(int i, int i2) {
        int[] verticalRange = getVerticalRange();
        int iComputeVerticalScrollRange = this.mRecyclerView.computeVerticalScrollRange();
        int i3 = verticalRange[1];
        int i4 = verticalRange[0];
        int i5 = i3 - i4;
        boolean z = iComputeVerticalScrollRange - i5 > 0 && this.mRecyclerViewHeight >= this.mScrollbarMinimumRange;
        this.mNeedVerticalScrollbar = z;
        if (!z) {
            if (this.mState != 0) {
                setState(0);
                return;
            }
            return;
        }
        float f = i2 / (iComputeVerticalScrollRange - this.mRecyclerViewHeight);
        if (f > 1.0f) {
            this.mVerticalThumbCenterY = i5 + i4;
        } else {
            this.mVerticalThumbCenterY = (int) ((f * i5) + i4);
        }
        int i6 = this.mState;
        if (i6 == 0 || i6 == 1) {
            setState(1);
        }
    }
}
