package com.cos.sweetextras;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.animation.PathInterpolator;

/* JADX INFO: loaded from: classes.dex */
public final class M3E {
    public static final int ICON_APPS = 7;
    public static final int ICON_BACK = 1;
    public static final int ICON_BLUR = 10;
    public static final int ICON_CHEVRON = 12;
    public static final int ICON_CLOUD = 3;
    public static final int ICON_ID = 5;
    public static final int ICON_MOON = 11;
    public static final int ICON_PATCH = 6;
    public static final int ICON_REFRESH = 8;
    public static final int ICON_RESET = 4;
    public static final int ICON_SHIELD = 2;
    public static final int ICON_WARN = 9;

    public final class Tokens {
        public final boolean dark;
        public final int error;
        public final int errorContainer;
        public final int okContainer;
        public final int onErrorContainer;
        public final int onOkContainer;
        public final int onPrimary;
        public final int onPrimaryContainer;
        public final int onSecondaryContainer;
        public final int onSurface;
        public final int onSurfaceVariant;
        public final int onTertiaryContainer;
        public final int outline;
        public final int outlineVariant;
        public final int primary;
        public final int primaryContainer;
        public final int ripple;
        public final int secondaryContainer;
        public final int surface;
        public final int surfaceContainer;
        public final int surfaceContainerHigh;
        public final int surfaceContainerHighest;
        public final int surfaceContainerLow;
        public final int tertiary;
        public final int tertiaryContainer;

        public static int withAlpha(int i, int i2) {
            return (i & 16777215) | ((i2 & 255) << 24);
        }

        private static int sysColor(Resources resources, String str, int i) {
            try {
                int identifier = resources.getIdentifier(str, "color", "android");
                if (identifier != 0) {
                    return resources.getColor(identifier, null);
                }
            } catch (Throwable unused) {
            }
            return i;
        }

        public static int blend(int i, int i2, float f) {
            int i3 = (i >> 16) & 255;
            int i4 = (i >> 8) & 255;
            int i5 = i & 255;
            return Color.rgb(Math.round(((((i2 >> 16) & 255) - i3) * f) + i3), Math.round(((((i2 >> 8) & 255) - i4) * f) + i4), Math.round((((i2 & 255) - i5) * f) + i5));
        }

        public Tokens(Context context) {
            Resources resources = context.getResources();
            Configuration configuration = resources.getConfiguration();
            boolean z = configuration != null && (configuration.uiMode & 48) == 32;
            this.dark = z;
            int iSysColor = sysColor(resources, "system_accent1_200", -4864769);
            sysColor(resources, "system_accent1_300", -7362305);
            int iSysColor2 = sysColor(resources, "system_accent1_600", -12690202);
            int iSysColor3 = sysColor(resources, "system_accent1_700", -14137913);
            int iSysColor4 = sysColor(resources, "system_accent1_800", -14863729);
            int iSysColor5 = sysColor(resources, "system_accent1_100", -2300929);
            int iSysColor6 = sysColor(resources, "system_accent1_900", -16114852);
            int iSysColor7 = sysColor(resources, "system_accent2_100", -2104331);
            sysColor(resources, "system_accent2_700", -12827555);
            int iSysColor8 = sysColor(resources, "system_accent2_800", -14012091);
            int iSysColor9 = sysColor(resources, "system_accent2_900", -15130832);
            sysColor(resources, "system_accent3_100", -8014);
            int iSysColor10 = sysColor(resources, "system_accent3_200", -13184);
            int iSysColor11 = sysColor(resources, "system_accent3_700", -8762624);
            int iSysColor12 = sysColor(resources, "system_accent3_800", -11324672);
            boolean z2 = z;
            int iSysColor13 = sysColor(resources, "system_neutral1_10", -329219);
            int iSysColor14 = sysColor(resources, "system_neutral1_50", -855817);
            int iSysColor15 = sysColor(resources, "system_neutral1_100", -1645331);
            int iSysColor16 = sysColor(resources, "system_neutral1_900", -15658216);
            int iSysColor17 = sysColor(resources, "system_neutral2_200", -3815728);
            int iSysColor18 = sysColor(resources, "system_neutral2_500", -9078912);
            int iSysColor19 = sysColor(resources, "system_neutral2_700", -12237233);
            int iSysColor20 = sysColor(resources, "system_neutral2_800", -13750216);
            if (z2) {
                int iBlend = blend(iSysColor16, -16777216, 0.22f);
                this.surface = iBlend;
                this.surfaceContainerLow = blend(iBlend, iSysColor20, 0.35f);
                this.surfaceContainer = blend(iBlend, iSysColor20, 0.58f);
                int iBlend2 = blend(iBlend, iSysColor20, 0.8f);
                this.surfaceContainerHigh = iBlend2;
                this.surfaceContainerHighest = blend(iSysColor20, iSysColor19, 0.35f);
                this.primary = iSysColor;
                this.onPrimary = iSysColor6;
                this.primaryContainer = blend(iSysColor4, iBlend2, 0.15f);
                this.onPrimaryContainer = iSysColor5;
                this.secondaryContainer = iSysColor8;
                this.onSecondaryContainer = iSysColor7;
                this.tertiary = iSysColor10;
                this.tertiaryContainer = blend(-12572151, iSysColor12, 0.35f);
                this.onTertiaryContainer = -8792;
                this.onSurface = -1644818;
                this.onSurfaceVariant = iSysColor17;
                this.outline = iSysColor18;
                this.outlineVariant = iSysColor19;
                this.error = -19285;
                this.errorContainer = -11264997;
                this.onErrorContainer = -9514;
                this.okContainer = -15452892;
                this.onOkContainer = -7343944;
                this.ripple = withAlpha(-1, 30);
                return;
            }
            this.surface = iSysColor14;
            this.surfaceContainerLow = iSysColor13;
            this.surfaceContainer = -1;
            this.surfaceContainerHigh = blend(-1, iSysColor5, 0.22f);
            this.surfaceContainerHighest = iSysColor15;
            this.primary = iSysColor2;
            this.onPrimary = -1;
            this.primaryContainer = iSysColor5;
            this.onPrimaryContainer = iSysColor6;
            this.secondaryContainer = iSysColor7;
            this.onSecondaryContainer = iSysColor9;
            this.tertiary = iSysColor11;
            this.tertiaryContainer = -3626;
            this.onTertiaryContainer = -10733568;
            this.onSurface = -15066336;
            this.onSurfaceVariant = iSysColor19;
            this.outline = iSysColor18;
            this.outlineVariant = iSysColor17;
            this.error = -4580838;
            this.errorContainer = -9514;
            this.onErrorContainer = -9895931;
            this.okContainer = -2492442;
            this.onOkContainer = -16099538;
            this.ripple = withAlpha(iSysColor3, 28);
        }
    }

    public static int dp(Context context, float f) {
        float f2 = context.getResources().getDisplayMetrics().density;
        if (f2 <= 0.0f) {
            f2 = 2.75f;
        }
        return Math.round(f * f2);
    }

    public static float dpf(Context context, float f) {
        float f2 = context.getResources().getDisplayMetrics().density;
        if (f2 <= 0.0f) {
            f2 = 2.75f;
        }
        return f * f2;
    }

    public static Drawable pillBg(Context context, int i, int i2, int i3, float f) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(dpf(context, 999.0f));
        if (f > 0.0f) {
            gradientDrawable.setStroke(dp(context, f), i3);
        }
        if (i2 == 0) {
            return gradientDrawable;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setColor(-1);
        gradientDrawable2.setCornerRadius(dpf(context, 999.0f));
        return new RippleDrawable(ColorStateList.valueOf(i2), gradientDrawable, gradientDrawable2);
    }

    public static Drawable roundedBg(Context context, int i, float f, int i2, int i3, float f2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(dpf(context, f));
        if (f2 > 0.0f) {
            gradientDrawable.setStroke(dp(context, f2), i3);
        }
        if (i2 == 0) {
            return gradientDrawable;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setColor(-1);
        gradientDrawable2.setCornerRadius(dpf(context, f));
        return new RippleDrawable(ColorStateList.valueOf(i2), gradientDrawable, gradientDrawable2);
    }

    public static Drawable segmentedBg(Context context, int i, int i2, int i3, int i4) {
        float fDpf = dpf(context, 24.0f);
        float fDpf2 = dpf(context, 6.0f);
        float f = i == 0 ? fDpf : fDpf2;
        if (i != i2 - 1) {
            fDpf = fDpf2;
        }
        float[] fArr = {f, f, f, f, fDpf, fDpf, fDpf, fDpf};
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i3);
        gradientDrawable.setCornerRadii(fArr);
        if (i4 == 0) {
            return gradientDrawable;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setColor(-1);
        gradientDrawable2.setCornerRadii(fArr);
        return new RippleDrawable(ColorStateList.valueOf(i4), gradientDrawable, gradientDrawable2);
    }

    public final class IconView extends View {
        private final int mIcon;
        private final Paint mPaint;
        private final Path mPath;
        private final RectF mRect;
        private int mTint;

        public IconView(Context context, int i, int i2) {
            super(context);
            Paint paint = new Paint(1);
            this.mPaint = paint;
            this.mPath = new Path();
            this.mRect = new RectF();
            this.mIcon = i;
            this.mTint = i2;
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }

        public void setTint(int i) {
            this.mTint = i;
            invalidate();
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            int width = getWidth();
            int height = getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            float fMin = Math.min(width, height);
            float f = (width - fMin) * 0.5f;
            float f2 = (height - fMin) * 0.5f;
            float f3 = fMin / 24.0f;
            this.mPaint.setColor(this.mTint);
            this.mPaint.setStyle(Paint.Style.STROKE);
            float f4 = 2.0f * f3;
            this.mPaint.setStrokeWidth(f4);
            this.mPath.reset();
            switch (this.mIcon) {
                case M3E.ICON_BACK /* 1 */:
                    float f5 = (12.0f * f3) + f2;
                    float f6 = (5.5f * f3) + f;
                    canvas.drawLine((19.0f * f3) + f, f5, f6, f5, this.mPaint);
                    float f7 = (11.5f * f3) + f;
                    this.mPath.moveTo(f7, (6.0f * f3) + f2);
                    this.mPath.lineTo(f6, f5);
                    this.mPath.lineTo(f7, (f3 * 18.0f) + f2);
                    canvas.drawPath(this.mPath, this.mPaint);
                    break;
                case M3E.ICON_SHIELD /* 2 */:
                    float f8 = (12.0f * f3) + f;
                    this.mPath.moveTo(f8, (3.0f * f3) + f2);
                    float f9 = (19.0f * f3) + f;
                    float f10 = (6.0f * f3) + f2;
                    this.mPath.lineTo(f9, f10);
                    float f11 = (11.5f * f3) + f2;
                    this.mPath.lineTo(f9, f11);
                    this.mPath.lineTo(f8, (20.5f * f3) + f2);
                    float f12 = (5.0f * f3) + f;
                    this.mPath.lineTo(f12, f11);
                    this.mPath.lineTo(f12, f10);
                    this.mPath.close();
                    canvas.drawPath(this.mPath, this.mPaint);
                    this.mPath.reset();
                    this.mPath.moveTo((8.8f * f3) + f, (11.8f * f3) + f2);
                    this.mPath.lineTo((11.1f * f3) + f, (14.1f * f3) + f2);
                    this.mPath.lineTo((15.5f * f3) + f, (f3 * 9.4f) + f2);
                    canvas.drawPath(this.mPath, this.mPaint);
                    break;
                case M3E.ICON_CLOUD /* 3 */:
                    float f13 = f3 * 4.0f;
                    this.mRect.set(f + f13, (10.0f * f3) + f2, (20.0f * f3) + f, (18.0f * f3) + f2);
                    canvas.drawRoundRect(this.mRect, f13, f13, this.mPaint);
                    float f14 = (12.0f * f3) + f;
                    canvas.drawLine(f14, (4.5f * f3) + f2, f14, (13.5f * f3) + f2, this.mPaint);
                    float f15 = (10.8f * f3) + f2;
                    this.mPath.moveTo((9.0f * f3) + f, f15);
                    this.mPath.lineTo(f14, (13.8f * f3) + f2);
                    this.mPath.lineTo((f3 * 15.0f) + f, f15);
                    canvas.drawPath(this.mPath, this.mPaint);
                    break;
                case M3E.ICON_RESET /* 4 */:
                    float f16 = 5.0f * f3;
                    float f17 = f + f16;
                    float f18 = 19.0f * f3;
                    this.mRect.set(f17, f2 + f16, f + f18, f2 + f18);
                    canvas.drawArc(this.mRect, -60.0f, 285.0f, false, this.mPaint);
                    this.mPath.moveTo(f17, (5.5f * f3) + f2);
                    float f19 = (10.2f * f3) + f2;
                    this.mPath.lineTo(f17, f19);
                    this.mPath.lineTo((f3 * 9.7f) + f, f19);
                    canvas.drawPath(this.mPath, this.mPaint);
                    break;
                case M3E.ICON_ID /* 5 */:
                    this.mRect.set((3.5f * f3) + f, (5.5f * f3) + f2, (20.5f * f3) + f, (18.5f * f3) + f2);
                    float f20 = 3.0f * f3;
                    canvas.drawRoundRect(this.mRect, f20, f20, this.mPaint);
                    canvas.drawCircle((9.0f * f3) + f, (11.5f * f3) + f2, 2.2f * f3, this.mPaint);
                    float f21 = 13.5f * f3;
                    float f22 = f + f21;
                    float f23 = (10.0f * f3) + f2;
                    float f24 = (f3 * 17.5f) + f;
                    canvas.drawLine(f22, f23, f24, f23, this.mPaint);
                    float f25 = f2 + f21;
                    canvas.drawLine(f22, f25, f24, f25, this.mPaint);
                    break;
                case M3E.ICON_PATCH /* 6 */:
                    float f26 = (4.0f * f3) + f;
                    float f27 = (20.0f * f3) + f;
                    this.mRect.set(f26, (5.5f * f3) + f2, f27, (19.5f * f3) + f2);
                    float f28 = 3.0f * f3;
                    canvas.drawRoundRect(this.mRect, f28, f28, this.mPaint);
                    float f29 = (10.0f * f3) + f2;
                    canvas.drawLine(f26, f29, f27, f29, this.mPaint);
                    float f30 = (8.5f * f3) + f;
                    float f31 = (3.5f * f3) + f2;
                    float f32 = (7.0f * f3) + f2;
                    canvas.drawLine(f30, f31, f30, f32, this.mPaint);
                    float f33 = (f3 * 15.5f) + f;
                    canvas.drawLine(f33, f31, f33, f32, this.mPaint);
                    break;
                case M3E.ICON_APPS /* 7 */:
                    float f34 = 4.5f * f3;
                    float f35 = f + f34;
                    float f36 = f2 + f34;
                    float f37 = 10.5f * f3;
                    float f38 = f + f37;
                    float f39 = f37 + f2;
                    this.mRect.set(f35, f36, f38, f39);
                    canvas.drawRoundRect(this.mRect, f4, f4, this.mPaint);
                    float f40 = 13.5f * f3;
                    float f41 = f + f40;
                    float f42 = f3 * 19.5f;
                    float f43 = f + f42;
                    this.mRect.set(f41, f36, f43, f39);
                    canvas.drawRoundRect(this.mRect, f4, f4, this.mPaint);
                    float f44 = f40 + f2;
                    float f45 = f2 + f42;
                    this.mRect.set(f35, f44, f38, f45);
                    canvas.drawRoundRect(this.mRect, f4, f4, this.mPaint);
                    this.mRect.set(f41, f44, f43, f45);
                    canvas.drawRoundRect(this.mRect, f4, f4, this.mPaint);
                    break;
                case M3E.ICON_REFRESH /* 8 */:
                    float f46 = 5.0f * f3;
                    float f47 = 19.0f * f3;
                    this.mRect.set(f + f46, f2 + f46, f + f47, f2 + f47);
                    canvas.drawArc(this.mRect, 35.0f, 290.0f, false, this.mPaint);
                    this.mPath.moveTo((16.5f * f3) + f, (4.5f * f3) + f2);
                    this.mPath.lineTo((19.2f * f3) + f, (8.6f * f3) + f2);
                    this.mPath.lineTo((14.5f * f3) + f, (f3 * 9.2f) + f2);
                    canvas.drawPath(this.mPath, this.mPaint);
                    break;
                case M3E.ICON_WARN /* 9 */:
                    float f48 = (12.0f * f3) + f;
                    this.mPath.moveTo(f48, (4.0f * f3) + f2);
                    float f49 = (19.0f * f3) + f2;
                    this.mPath.lineTo((20.5f * f3) + f, f49);
                    this.mPath.lineTo((3.5f * f3) + f, f49);
                    this.mPath.close();
                    canvas.drawPath(this.mPath, this.mPaint);
                    canvas.drawLine(f48, (10.0f * f3) + f2, f48, (14.2f * f3) + f2, this.mPaint);
                    this.mPaint.setStyle(Paint.Style.FILL);
                    canvas.drawCircle(f48, (16.8f * f3) + f2, f3 * 1.1f, this.mPaint);
                    break;
                case M3E.ICON_BLUR /* 10 */:
                    float f50 = 4.8f * f3;
                    canvas.drawCircle((9.5f * f3) + f, (10.0f * f3) + f2, f50, this.mPaint);
                    canvas.drawCircle((14.5f * f3) + f, (f3 * 14.0f) + f2, f50, this.mPaint);
                    break;
                case M3E.ICON_MOON /* 11 */:
                    float f51 = (5.0f * f3) + f2;
                    this.mRect.set((5.5f * f3) + f, f51, (19.0f * f3) + f, (18.5f * f3) + f2);
                    canvas.drawArc(this.mRect, 25.0f, 255.0f, false, this.mPaint);
                    this.mRect.set((9.5f * f3) + f, f51, (19.5f * f3) + f, (f3 * 15.0f) + f2);
                    canvas.drawArc(this.mRect, 110.0f, 150.0f, false, this.mPaint);
                    break;
                case M3E.ICON_CHEVRON /* 12 */:
                    float f52 = (9.5f * f3) + f;
                    this.mPath.moveTo(f52, (6.5f * f3) + f2);
                    this.mPath.lineTo((15.0f * f3) + f, (12.0f * f3) + f2);
                    this.mPath.lineTo(f52, (f3 * 17.5f) + f2);
                    canvas.drawPath(this.mPath, this.mPaint);
                    break;
            }
        }
    }

    public final class RadioView extends View {
        private final Paint mPaint;
        private boolean mSelected;
        private final Tokens mT;

        public RadioView(Context context, Tokens tokens) {
            super(context);
            this.mPaint = new Paint(1);
            this.mT = tokens;
        }

        public void setSelectedState(boolean z) {
            this.mSelected = z;
            invalidate();
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            float width = getWidth() * 0.5f;
            float height = getHeight() * 0.5f;
            float fMin = Math.min(width, height) - M3E.dpf(getContext(), 2.0f);
            this.mPaint.setStyle(Paint.Style.STROKE);
            this.mPaint.setStrokeWidth(M3E.dpf(getContext(), 2.2f));
            this.mPaint.setColor(this.mSelected ? this.mT.primary : this.mT.outline);
            canvas.drawCircle(width, height, fMin, this.mPaint);
            if (this.mSelected) {
                this.mPaint.setStyle(Paint.Style.FILL);
                this.mPaint.setColor(this.mT.primary);
                canvas.drawCircle(width, height, fMin * 0.54f, this.mPaint);
            }
        }
    }

    public final class SwitchView extends View {
        private float mAnim;
        private ValueAnimator mAnimator;
        private final Path mCheckPath;
        private boolean mChecked;
        private OnToggleListener mListener;
        private final Paint mPaint;
        private final Tokens mT;
        private final RectF mTrackRect;

        public interface OnToggleListener {
            void onToggle(boolean z);
        }

        public SwitchView(Context context, Tokens tokens) {
            super(context);
            this.mAnim = 0.0f;
            this.mPaint = new Paint(1);
            this.mTrackRect = new RectF();
            this.mCheckPath = new Path();
            this.mT = tokens;
            setClickable(true);
            setOnClickListener(new View.OnClickListener() { // from class: com.cos.sweetextras.M3E.SwitchView.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    SwitchView switchView = SwitchView.this;
                    switchView.setChecked(!switchView.mChecked, true);
                    if (SwitchView.this.mListener != null) {
                        SwitchView.this.mListener.onToggle(SwitchView.this.mChecked);
                    }
                }
            });
        }

        public void setOnToggleListener(OnToggleListener onToggleListener) {
            this.mListener = onToggleListener;
        }

        public boolean isChecked() {
            return this.mChecked;
        }

        public void setChecked(boolean z, boolean z2) {
            this.mChecked = z;
            float f = z ? 1.0f : 0.0f;
            ValueAnimator valueAnimator = this.mAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (!z2) {
                this.mAnim = f;
                invalidate();
                return;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.mAnim, f);
            this.mAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(210L);
            this.mAnimator.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.0f, 1.0f));
            this.mAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.cos.sweetextras.M3E.SwitchView.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    SwitchView.this.mAnim = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    SwitchView.this.invalidate();
                }
            });
            this.mAnimator.start();
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            float width = getWidth();
            float height = getHeight();
            if (width <= 0.0f || height <= 0.0f) {
                return;
            }
            float fDpf = M3E.dpf(getContext(), 2.0f);
            float f = fDpf * 0.5f;
            this.mTrackRect.set(f, f, width - f, height - f);
            float f2 = height * 0.5f;
            Tokens tokens = this.mT;
            int iBlend = Tokens.blend(tokens.surfaceContainerHighest, tokens.primary, this.mAnim);
            Paint paint = this.mPaint;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            this.mPaint.setColor(iBlend);
            canvas.drawRoundRect(this.mTrackRect, f2, f2, this.mPaint);
            if (this.mAnim < 0.99f) {
                this.mPaint.setStyle(Paint.Style.STROKE);
                this.mPaint.setStrokeWidth(fDpf);
                this.mPaint.setColor(Tokens.withAlpha(this.mT.outline, Math.round((1.0f - this.mAnim) * 255.0f)));
                canvas.drawRoundRect(this.mTrackRect, f2, f2, this.mPaint);
            }
            float fDpf2 = M3E.dpf(getContext(), 8.0f);
            float fDpf3 = M3E.dpf(getContext(), 12.0f) - fDpf2;
            float f3 = this.mAnim;
            float f4 = (fDpf3 * f3) + fDpf2;
            float f5 = (((width - f2) - f2) * f3) + f2;
            Tokens tokens2 = this.mT;
            int iBlend2 = Tokens.blend(tokens2.outline, tokens2.onPrimary, f3);
            this.mPaint.setStyle(style);
            this.mPaint.setColor(iBlend2);
            canvas.drawCircle(f5, f2, f4, this.mPaint);
            float f6 = this.mAnim;
            if (f6 > 0.35f) {
                float fMin = Math.min(1.0f, (f6 - 0.35f) / 0.65f);
                this.mPaint.setStyle(Paint.Style.STROKE);
                this.mPaint.setStrokeCap(Paint.Cap.ROUND);
                this.mPaint.setStrokeJoin(Paint.Join.ROUND);
                this.mPaint.setStrokeWidth(M3E.dpf(getContext(), 2.1f));
                this.mPaint.setColor(Tokens.withAlpha(this.mT.primary, Math.round(fMin * 255.0f)));
                float fDpf4 = M3E.dpf(getContext(), 5.5f);
                this.mCheckPath.reset();
                this.mCheckPath.moveTo(f5 - (0.85f * fDpf4), (0.05f * fDpf4) + f2);
                this.mCheckPath.lineTo(f5 - (0.15f * fDpf4), (0.72f * fDpf4) + f2);
                this.mCheckPath.lineTo((0.9f * fDpf4) + f5, f2 - (fDpf4 * 0.65f));
                canvas.drawPath(this.mCheckPath, this.mPaint);
            }
        }
    }
}
