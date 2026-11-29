package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import g0.h;
import i0.o0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class COUICollapsingTextHelper {
    private static final boolean DEBUG_DRAW = false;
    private static final String ELLIPSIS_NORMAL = "…";
    private static final float FADE_MODE_THRESHOLD_FRACTION_RELATIVE = 0.5f;
    private static final String TAG = "CollapsingTextHelper";
    private boolean boundsChanged;
    public final Rect collapsedBounds;
    private float collapsedDrawX;
    private float collapsedDrawY;
    private t6.b collapsedFontCallback;
    private float collapsedLetterSpacing;
    private ColorStateList collapsedShadowColor;
    private float collapsedShadowDx;
    private float collapsedShadowDy;
    private float collapsedShadowRadius;
    private float collapsedTextBlend;
    private ColorStateList collapsedTextColor;
    private float collapsedTextWidth;
    private Typeface collapsedTypeface;
    private Typeface collapsedTypefaceBold;
    private Typeface collapsedTypefaceDefault;
    public final RectF currentBounds;
    private float currentDrawX;
    private float currentDrawY;
    private float currentLetterSpacing;
    private int currentOffsetY;
    private int currentShadowColor;
    private float currentShadowDx;
    private float currentShadowDy;
    private float currentShadowRadius;
    private float currentTextSize;
    private Typeface currentTypeface;
    private boolean drawTitle;
    public final Rect expandedBounds;
    private float expandedDrawX;
    private float expandedDrawY;
    private t6.b expandedFontCallback;
    private float expandedFraction;
    private float expandedLetterSpacing;
    private int expandedLineCount;
    private ColorStateList expandedShadowColor;
    private float expandedShadowDx;
    private float expandedShadowDy;
    private float expandedShadowRadius;
    private float expandedTextBlend;
    private ColorStateList expandedTextColor;
    private Bitmap expandedTitleTexture;
    private Typeface expandedTypeface;
    private Typeface expandedTypefaceBold;
    private Typeface expandedTypefaceDefault;
    private boolean fadeModeEnabled;
    private float fadeModeStartFraction;
    private float fadeModeThresholdFraction;
    private boolean isRtl;
    private TimeInterpolator mBlendInterpolator;
    private TimeInterpolator positionInterpolator;
    public float scale;
    private int[] state;
    private CharSequence text;
    public StaticLayout textLayout;
    public final TextPaint textPaint;
    private TimeInterpolator textSizeInterpolator;
    private CharSequence textToDraw;
    private CharSequence textToDrawCollapsed;
    private Paint texturePaint;
    private final TextPaint tmpPaint;
    private boolean useTexture;
    private final View view;
    private static final boolean USE_SCALING_TEXTURE = false;
    private static final Paint DEBUG_DRAW_PAINT = null;
    private int expandedTextGravity = 16;
    private int collapsedTextGravity = 16;
    private float expandedTextSize = 15.0f;
    private float collapsedTextSize = 15.0f;
    private boolean isRtlTextDirectionHeuristicsEnabled = true;
    private int maxLines = 1;
    private float lineSpacingAdd = 0.0f;
    private float lineSpacingMultiplier = 1.0f;
    private int hyphenationFrequency = StaticLayoutBuilderCompat.DEFAULT_HYPHENATION_FREQUENCY;
    private final Matrix mTmpOverlayTransformMatrix = new Matrix();
    private final float[] mTmpOverlayCorners = new float[8];

    public COUICollapsingTextHelper(View view) {
        this.view = view;
        TextPaint textPaint = new TextPaint(129);
        this.textPaint = textPaint;
        this.tmpPaint = new TextPaint(textPaint);
        this.collapsedBounds = new Rect();
        this.expandedBounds = new Rect();
        this.currentBounds = new RectF();
        this.fadeModeThresholdFraction = calculateFadeModeThresholdFraction();
        maybeUpdateFontWeightAdjustment(view.getContext().getResources().getConfiguration());
    }

    private static int blendARGB(int i7, int i10, float f2) {
        float f10 = 1.0f - f2;
        return Color.argb(Math.round((Color.alpha(i10) * f2) + (Color.alpha(i7) * f10)), Math.round((Color.red(i10) * f2) + (Color.red(i7) * f10)), Math.round((Color.green(i10) * f2) + (Color.green(i7) * f10)), Math.round((Color.blue(i10) * f2) + (Color.blue(i7) * f10)));
    }

    private static void boundingRectFromMappedQuad(float[] fArr, RectF rectF) {
        rectF.set(Math.min(Math.min(fArr[0], fArr[2]), Math.min(fArr[4], fArr[6])), Math.min(Math.min(fArr[1], fArr[3]), Math.min(fArr[5], fArr[7])), Math.max(Math.max(fArr[0], fArr[2]), Math.max(fArr[4], fArr[6])), Math.max(Math.max(fArr[1], fArr[3]), Math.max(fArr[5], fArr[7])));
    }

    private void calculateBaseOffsets(boolean z10) {
        StaticLayout staticLayout;
        calculateUsingTextSize(1.0f, z10);
        CharSequence charSequence = this.textToDraw;
        if (charSequence != null && (staticLayout = this.textLayout) != null) {
            this.textToDrawCollapsed = TextUtils.ellipsize(charSequence, this.textPaint, staticLayout.getWidth(), TextUtils.TruncateAt.END);
        }
        CharSequence charSequence2 = this.textToDrawCollapsed;
        float fMeasureTextWidth = 0.0f;
        if (charSequence2 != null) {
            this.collapsedTextWidth = measureTextWidth(this.textPaint, charSequence2);
        } else {
            this.collapsedTextWidth = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.collapsedTextGravity, this.isRtl ? 1 : 0);
        int i7 = absoluteGravity & 112;
        if (i7 == 48) {
            this.collapsedDrawY = this.collapsedBounds.top;
        } else if (i7 != 80) {
            this.collapsedDrawY = this.collapsedBounds.centerY() - ((this.textPaint.descent() - this.textPaint.ascent()) / 2.0f);
        } else {
            this.collapsedDrawY = this.textPaint.ascent() + this.collapsedBounds.bottom;
        }
        int i10 = absoluteGravity & 8388615;
        if (i10 == 1) {
            this.collapsedDrawX = this.collapsedBounds.centerX() - (this.collapsedTextWidth / 2.0f);
        } else if (i10 != 5) {
            this.collapsedDrawX = this.collapsedBounds.left;
        } else {
            this.collapsedDrawX = this.collapsedBounds.right - this.collapsedTextWidth;
        }
        calculateUsingTextSize(0.0f, z10);
        StaticLayout staticLayout2 = this.textLayout;
        float height = staticLayout2 != null ? staticLayout2.getHeight() : 0.0f;
        StaticLayout staticLayout3 = this.textLayout;
        if (staticLayout3 == null || this.maxLines <= 1) {
            CharSequence charSequence3 = this.textToDraw;
            if (charSequence3 != null) {
                fMeasureTextWidth = measureTextWidth(this.textPaint, charSequence3);
            }
        } else {
            fMeasureTextWidth = staticLayout3.getWidth();
        }
        StaticLayout staticLayout4 = this.textLayout;
        this.expandedLineCount = staticLayout4 != null ? staticLayout4.getLineCount() : 0;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.expandedTextGravity, this.isRtl ? 1 : 0);
        int i11 = absoluteGravity2 & 112;
        if (i11 == 48) {
            this.expandedDrawY = this.expandedBounds.top;
        } else if (i11 != 80) {
            this.expandedDrawY = this.expandedBounds.centerY() - (height / 2.0f);
        } else {
            this.expandedDrawY = this.textPaint.descent() + (this.expandedBounds.bottom - height);
        }
        int i12 = absoluteGravity2 & 8388615;
        if (i12 == 1) {
            this.expandedDrawX = this.expandedBounds.centerX() - (fMeasureTextWidth / 2.0f);
        } else if (i12 != 5) {
            this.expandedDrawX = this.expandedBounds.left;
        } else {
            this.expandedDrawX = this.expandedBounds.right - fMeasureTextWidth;
        }
        clearTexture();
        setInterpolatedTextSize(this.expandedFraction);
    }

    private void calculateCurrentOffsets() {
        calculateOffsets(this.expandedFraction);
    }

    private float calculateFadeModeTextAlpha(float f2) {
        float f10 = this.fadeModeThresholdFraction;
        return f2 <= f10 ? c6.a.b(1.0f, 0.0f, this.fadeModeStartFraction, f10, f2) : c6.a.b(0.0f, 1.0f, f10, 1.0f, f2);
    }

    private float calculateFadeModeThresholdFraction() {
        float f2 = this.fadeModeStartFraction;
        return okio.a.c(1.0f, f2, FADE_MODE_THRESHOLD_FRACTION_RELATIVE, f2);
    }

    private boolean calculateIsRtl(CharSequence charSequence) {
        boolean zIsDefaultIsRtl = isDefaultIsRtl();
        return this.isRtlTextDirectionHeuristicsEnabled ? isTextDirectionHeuristicsIsRtl(charSequence, zIsDefaultIsRtl) : zIsDefaultIsRtl;
    }

    private void calculateOffsets(float f2) {
        float interpolation;
        interpolateBounds(f2);
        if (!this.fadeModeEnabled) {
            this.currentDrawX = lerp(this.expandedDrawX, this.collapsedDrawX, f2, this.positionInterpolator);
            this.currentDrawY = lerp(this.expandedDrawY, this.collapsedDrawY, f2, this.positionInterpolator);
            setInterpolatedTextSize(f2);
            interpolation = f2;
        } else if (f2 < this.fadeModeThresholdFraction) {
            this.currentDrawX = this.expandedDrawX;
            this.currentDrawY = this.expandedDrawY;
            setInterpolatedTextSize(0.0f);
            interpolation = 0.0f;
        } else {
            this.currentDrawX = this.collapsedDrawX;
            this.currentDrawY = this.collapsedDrawY - Math.max(0, this.currentOffsetY);
            setInterpolatedTextSize(1.0f);
            interpolation = 1.0f;
        }
        TimeInterpolator timeInterpolator = this.mBlendInterpolator;
        if (timeInterpolator == null) {
            timeInterpolator = c6.a.f2693b;
        }
        v0.a aVar = c6.a.f2693b;
        setCollapsedTextBlend(1.0f - lerp(0.0f, 1.0f, 1.0f - f2, aVar));
        setExpandedTextBlend(lerp(1.0f, 0.0f, f2, aVar));
        if (!this.fadeModeEnabled) {
            interpolation = timeInterpolator.getInterpolation(f2);
        }
        if (this.collapsedTextColor != this.expandedTextColor) {
            this.textPaint.setColor(blendARGB(getCurrentExpandedTextColor(), getCurrentCollapsedTextColor(), interpolation));
        } else {
            this.textPaint.setColor(getCurrentCollapsedTextColor());
        }
        float f10 = this.collapsedLetterSpacing;
        float f11 = this.expandedLetterSpacing;
        if (f10 != f11) {
            this.textPaint.setLetterSpacing(lerp(f11, f10, f2, aVar));
        } else {
            this.textPaint.setLetterSpacing(f10);
        }
        this.currentShadowRadius = lerp(this.expandedShadowRadius, this.collapsedShadowRadius, f2, null);
        this.currentShadowDx = lerp(this.expandedShadowDx, this.collapsedShadowDx, f2, null);
        this.currentShadowDy = lerp(this.expandedShadowDy, this.collapsedShadowDy, f2, null);
        int iBlendARGB = blendARGB(getCurrentColor(this.expandedShadowColor), getCurrentColor(this.collapsedShadowColor), f2);
        this.currentShadowColor = iBlendARGB;
        this.textPaint.setShadowLayer(this.currentShadowRadius, this.currentShadowDx, this.currentShadowDy, iBlendARGB);
        if (this.fadeModeEnabled) {
            this.textPaint.setAlpha((int) (calculateFadeModeTextAlpha(f2) * this.textPaint.getAlpha()));
        }
        View view = this.view;
        WeakHashMap weakHashMap = o0.f6329a;
        view.postInvalidateOnAnimation();
    }

    private void calculateUsingTextSize(float f2) {
        calculateUsingTextSize(f2, false);
    }

    private void clearTexture() {
        Bitmap bitmap = this.expandedTitleTexture;
        if (bitmap != null) {
            bitmap.recycle();
            this.expandedTitleTexture = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0044  */
    private void computeMultilineOverlayBoundsUnionStrict(RectF rectF) {
        float f2 = this.currentDrawX;
        float f10 = this.currentDrawY;
        float lineStart = f2 - this.textLayout.getLineStart(0);
        int iMax = Math.max(this.textLayout.getWidth(), 1);
        int iMax2 = Math.max(this.textLayout.getHeight(), 1);
        this.mTmpOverlayTransformMatrix.reset();
        if (this.fadeModeEnabled) {
            this.mTmpOverlayTransformMatrix.postTranslate(lineStart, f10);
        } else {
            float f11 = this.scale;
            if (f11 <= 0.0f || f11 == 1.0f) {
                this.mTmpOverlayTransformMatrix.postTranslate(lineStart, f10);
            } else {
                this.mTmpOverlayTransformMatrix.postScale(f11, f11, f2, f10);
                this.mTmpOverlayTransformMatrix.preTranslate(lineStart, f10);
            }
        }
        float[] fArr = this.mTmpOverlayCorners;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f12 = iMax;
        fArr[2] = f12;
        fArr[3] = 0.0f;
        fArr[4] = f12;
        float f13 = iMax2;
        fArr[5] = f13;
        fArr[6] = 0.0f;
        fArr[7] = f13;
        this.mTmpOverlayTransformMatrix.mapPoints(fArr);
        boundingRectFromMappedQuad(this.mTmpOverlayCorners, rectF);
        CharSequence charSequence = this.textToDrawCollapsed;
        if (charSequence == null || charSequence.length() == 0) {
            return;
        }
        int lineBaseline = this.textLayout.getLineBaseline(0);
        this.textPaint.setTextSize(this.currentTextSize);
        Paint.FontMetrics fontMetrics = this.textPaint.getFontMetrics();
        TextPaint textPaint = this.textPaint;
        CharSequence charSequence2 = this.textToDrawCollapsed;
        float f14 = lineBaseline;
        unionLocalRectThroughMatrix(this.mTmpOverlayTransformMatrix, 0.0f, f14 + fontMetrics.ascent, Math.max(textPaint.measureText(charSequence2, 0, charSequence2.length()), 1.0f), f14 + fontMetrics.descent, rectF);
        if (this.fadeModeEnabled) {
            return;
        }
        String strTrim = this.textToDrawCollapsed.toString().trim();
        if (strTrim.endsWith(ELLIPSIS_NORMAL) && strTrim.length() > 1) {
            strTrim = okio.a.h(strTrim, 1, 0);
        }
        int iMin = Math.min(strTrim.length(), this.textLayout.getLineEnd(0));
        if (iMin > 0) {
            unionLocalRectThroughMatrix(this.mTmpOverlayTransformMatrix, 0.0f, f14 + fontMetrics.ascent, Math.max(this.textPaint.measureText(strTrim, 0, iMin), 1.0f), f14 + fontMetrics.descent, rectF);
        }
    }

    private StaticLayout createStaticLayout(int i7, float f2, boolean z10) {
        StaticLayout staticLayoutBuild;
        try {
            staticLayoutBuild = StaticLayoutBuilderCompat.obtain(this.text, this.textPaint, (int) f2).setEllipsize(TextUtils.TruncateAt.END).setIsRtl(z10).setAlignment(i7 == 1 ? Layout.Alignment.ALIGN_NORMAL : getMultilineTextLayoutAlignment()).setIncludePad(false).setMaxLines(i7).setLineSpacing(this.lineSpacingAdd, this.lineSpacingMultiplier).setHyphenationFrequency(this.hyphenationFrequency).build();
        } catch (StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException e10) {
            Log.e(TAG, e10.getCause().getMessage(), e10);
            staticLayoutBuild = null;
        }
        staticLayoutBuild.getClass();
        return staticLayoutBuild;
    }

    private void drawMultilineTransition(Canvas canvas, float f2, float f10) {
        int alpha = this.textPaint.getAlpha();
        canvas.translate(f2, f10);
        float f11 = alpha;
        this.textPaint.setAlpha((int) (this.expandedTextBlend * f11));
        TextPaint textPaint = this.textPaint;
        textPaint.setShadowLayer(this.currentShadowRadius, this.currentShadowDx, this.currentShadowDy, pa.e.c(this.currentShadowColor, textPaint.getAlpha()));
        this.textLayout.draw(canvas);
        this.textPaint.setAlpha((int) (this.collapsedTextBlend * f11));
        TextPaint textPaint2 = this.textPaint;
        textPaint2.setShadowLayer(this.currentShadowRadius, this.currentShadowDx, this.currentShadowDy, pa.e.c(this.currentShadowColor, textPaint2.getAlpha()));
        int lineBaseline = this.textLayout.getLineBaseline(0);
        CharSequence charSequence = this.textToDrawCollapsed;
        float f12 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f12, this.textPaint);
        this.textPaint.setShadowLayer(this.currentShadowRadius, this.currentShadowDx, this.currentShadowDy, this.currentShadowColor);
        if (this.fadeModeEnabled) {
            return;
        }
        String strTrim = this.textToDrawCollapsed.toString().trim();
        if (strTrim.endsWith(ELLIPSIS_NORMAL)) {
            strTrim = okio.a.h(strTrim, 1, 0);
        }
        this.textPaint.setAlpha(alpha);
        canvas.drawText(strTrim, 0, Math.min(this.textLayout.getLineEnd(0), strTrim.length()), 0.0f, f12, (Paint) this.textPaint);
    }

    private void ensureExpandedTexture() {
        if (this.expandedTitleTexture != null || this.expandedBounds.isEmpty() || TextUtils.isEmpty(this.textToDraw)) {
            return;
        }
        calculateOffsets(0.0f);
        int width = this.textLayout.getWidth();
        int height = this.textLayout.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.expandedTitleTexture = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.textLayout.draw(new Canvas(this.expandedTitleTexture));
        if (this.texturePaint == null) {
            this.texturePaint = new Paint(3);
        }
    }

    private float getCollapsedTextLeftBound(int i7, int i10) {
        float f2;
        float f10;
        int i11;
        if (i10 == 17 || (i10 & 7) == 1) {
            f2 = i7 / 2.0f;
            f10 = this.collapsedTextWidth / 2.0f;
        } else if ((i10 & 8388613) == 8388613 || (i10 & 5) == 5) {
            if (this.isRtl) {
                i11 = this.collapsedBounds.left;
                return i11;
            }
            f2 = this.collapsedBounds.right;
            f10 = this.collapsedTextWidth;
        } else {
            if (!this.isRtl) {
                i11 = this.collapsedBounds.left;
                return i11;
            }
            f2 = this.collapsedBounds.right;
            f10 = this.collapsedTextWidth;
        }
        return f2 - f10;
    }

    private float getCollapsedTextRightBound(RectF rectF, int i7, int i10) {
        float f2;
        float f10;
        if (i10 == 17 || (i10 & 7) == 1) {
            return (this.collapsedTextWidth / 2.0f) + (i7 / 2.0f);
        }
        if ((i10 & 8388613) == 8388613 || (i10 & 5) == 5) {
            if (!this.isRtl) {
                return this.collapsedBounds.right;
            }
            f2 = rectF.left;
            f10 = this.collapsedTextWidth;
        } else {
            if (this.isRtl) {
                return this.collapsedBounds.right;
            }
            f2 = rectF.left;
            f10 = this.collapsedTextWidth;
        }
        return f2 + f10;
    }

    private int getCurrentColor(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.state;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    private int getCurrentExpandedTextColor() {
        return getCurrentColor(this.expandedTextColor);
    }

    private Layout.Alignment getMultilineTextLayoutAlignment() {
        int absoluteGravity = Gravity.getAbsoluteGravity(this.expandedTextGravity, this.isRtl ? 1 : 0) & 7;
        if (absoluteGravity == 1) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (absoluteGravity != 5) {
            return this.isRtl ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return this.isRtl ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
    }

    private void getTextPaintCollapsed(TextPaint textPaint) {
        textPaint.setTextSize(this.collapsedTextSize);
        textPaint.setTypeface(this.collapsedTypeface);
        textPaint.setLetterSpacing(this.collapsedLetterSpacing);
    }

    private void getTextPaintExpanded(TextPaint textPaint) {
        textPaint.setTextSize(this.expandedTextSize);
        textPaint.setTypeface(this.expandedTypeface);
        textPaint.setLetterSpacing(this.expandedLetterSpacing);
    }

    private void interpolateBounds(float f2) {
        if (this.fadeModeEnabled) {
            this.currentBounds.set(f2 < this.fadeModeThresholdFraction ? this.expandedBounds : this.collapsedBounds);
            return;
        }
        this.currentBounds.left = lerp(this.expandedBounds.left, this.collapsedBounds.left, f2, this.positionInterpolator);
        this.currentBounds.top = lerp(this.expandedDrawY, this.collapsedDrawY, f2, this.positionInterpolator);
        this.currentBounds.right = lerp(this.expandedBounds.right, this.collapsedBounds.right, f2, this.positionInterpolator);
        this.currentBounds.bottom = lerp(this.expandedBounds.bottom, this.collapsedBounds.bottom, f2, this.positionInterpolator);
    }

    private static boolean isClose(float f2, float f10) {
        return Math.abs(f2 - f10) < 1.0E-5f;
    }

    private boolean isDefaultIsRtl() {
        View view = this.view;
        WeakHashMap weakHashMap = o0.f6329a;
        return view.getLayoutDirection() == 1;
    }

    private boolean isTextDirectionHeuristicsIsRtl(CharSequence charSequence, boolean z10) {
        return (z10 ? h.d : h.f5855c).b(charSequence, charSequence.length());
    }

    private static float lerp(float f2, float f10, float f11, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f11 = timeInterpolator.getInterpolation(f11);
        }
        return c6.a.a(f2, f10, f11);
    }

    private void mapBitmapCornersThroughDrawTransform(float f2, float f10, float f11, float f12, RectF rectF) {
        this.mTmpOverlayTransformMatrix.reset();
        if (!this.fadeModeEnabled) {
            float f13 = this.scale;
            if (f13 > 0.0f && f13 != 1.0f) {
                this.mTmpOverlayTransformMatrix.postScale(f13, f13, f2, f10);
            }
        }
        float[] fArr = this.mTmpOverlayCorners;
        fArr[0] = f2;
        fArr[1] = f10;
        float f14 = f11 + f2;
        fArr[2] = f14;
        fArr[3] = f10;
        fArr[4] = f14;
        float f15 = f10 + f12;
        fArr[5] = f15;
        fArr[6] = f2;
        fArr[7] = f15;
        this.mTmpOverlayTransformMatrix.mapPoints(fArr);
        boundingRectFromMappedQuad(this.mTmpOverlayCorners, rectF);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0021  */
    private void mapTextLayoutCornersThroughDrawTransform(float f2, float f10, float f11, float f12, RectF rectF) {
        this.mTmpOverlayTransformMatrix.reset();
        if (this.fadeModeEnabled) {
            this.mTmpOverlayTransformMatrix.postTranslate(f2, f10);
        } else {
            float f13 = this.scale;
            if (f13 <= 0.0f || f13 == 1.0f) {
                this.mTmpOverlayTransformMatrix.postTranslate(f2, f10);
            } else {
                this.mTmpOverlayTransformMatrix.postScale(f13, f13, f2, f10);
                this.mTmpOverlayTransformMatrix.preTranslate(f2, f10);
            }
        }
        float[] fArr = this.mTmpOverlayCorners;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = f11;
        fArr[3] = 0.0f;
        fArr[4] = f11;
        fArr[5] = f12;
        fArr[6] = 0.0f;
        fArr[7] = f12;
        this.mTmpOverlayTransformMatrix.mapPoints(fArr);
        boundingRectFromMappedQuad(this.mTmpOverlayCorners, rectF);
    }

    private float measureTextWidth(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    private static boolean rectEquals(Rect rect, int i7, int i10, int i11, int i12) {
        return rect.left == i7 && rect.top == i10 && rect.right == i11 && rect.bottom == i12;
    }

    private void setCollapsedTextBlend(float f2) {
        this.collapsedTextBlend = f2;
        View view = this.view;
        WeakHashMap weakHashMap = o0.f6329a;
        view.postInvalidateOnAnimation();
    }

    private boolean setCollapsedTypefaceInternal(Typeface typeface) {
        t6.b bVar = this.collapsedFontCallback;
        if (bVar != null) {
            bVar.f9391c = true;
        }
        if (this.collapsedTypefaceDefault == typeface) {
            return false;
        }
        this.collapsedTypefaceDefault = typeface;
        Typeface typefaceE = androidx.appcompat.app.b.e(this.view.getContext().getResources().getConfiguration(), typeface);
        this.collapsedTypefaceBold = typefaceE;
        if (typefaceE == null) {
            typefaceE = this.collapsedTypefaceDefault;
        }
        this.collapsedTypeface = typefaceE;
        return true;
    }

    private void setExpandedTextBlend(float f2) {
        this.expandedTextBlend = f2;
        View view = this.view;
        WeakHashMap weakHashMap = o0.f6329a;
        view.postInvalidateOnAnimation();
    }

    private boolean setExpandedTypefaceInternal(Typeface typeface) {
        t6.b bVar = this.expandedFontCallback;
        if (bVar != null) {
            bVar.f9391c = true;
        }
        if (this.expandedTypefaceDefault == typeface) {
            return false;
        }
        this.expandedTypefaceDefault = typeface;
        Typeface typefaceE = androidx.appcompat.app.b.e(this.view.getContext().getResources().getConfiguration(), typeface);
        this.expandedTypefaceBold = typefaceE;
        if (typefaceE == null) {
            typefaceE = this.expandedTypefaceDefault;
        }
        this.expandedTypeface = typefaceE;
        return true;
    }

    private void setInterpolatedTextSize(float f2) {
        calculateUsingTextSize(f2);
        boolean z10 = USE_SCALING_TEXTURE && this.scale != 1.0f;
        this.useTexture = z10;
        if (z10) {
            ensureExpandedTexture();
        }
        View view = this.view;
        WeakHashMap weakHashMap = o0.f6329a;
        view.postInvalidateOnAnimation();
    }

    private boolean shouldDrawMultiline() {
        if (this.maxLines > 1) {
            return (!this.isRtl || this.fadeModeEnabled) && !this.useTexture;
        }
        return false;
    }

    private void unionLocalRectThroughMatrix(Matrix matrix, float f2, float f10, float f11, float f12, RectF rectF) {
        float[] fArr = this.mTmpOverlayCorners;
        fArr[0] = f2;
        fArr[1] = f10;
        fArr[2] = f11;
        fArr[3] = f10;
        fArr[4] = f11;
        fArr[5] = f12;
        fArr[6] = f2;
        fArr[7] = f12;
        matrix.mapPoints(fArr);
        float[] fArr2 = this.mTmpOverlayCorners;
        float fMin = Math.min(fArr2[0], fArr2[2]);
        float[] fArr3 = this.mTmpOverlayCorners;
        float fMin2 = Math.min(fMin, Math.min(fArr3[4], fArr3[6]));
        float[] fArr4 = this.mTmpOverlayCorners;
        float fMax = Math.max(fArr4[0], fArr4[2]);
        float[] fArr5 = this.mTmpOverlayCorners;
        float fMax2 = Math.max(fMax, Math.max(fArr5[4], fArr5[6]));
        float[] fArr6 = this.mTmpOverlayCorners;
        float fMin3 = Math.min(fArr6[1], fArr6[3]);
        float[] fArr7 = this.mTmpOverlayCorners;
        float fMin4 = Math.min(fMin3, Math.min(fArr7[5], fArr7[7]));
        float[] fArr8 = this.mTmpOverlayCorners;
        float fMax3 = Math.max(fArr8[1], fArr8[3]);
        float[] fArr9 = this.mTmpOverlayCorners;
        float fMax4 = Math.max(fMax3, Math.max(fArr9[5], fArr9[7]));
        rectF.union(fMin2, fMin4);
        rectF.union(fMax2, fMax4);
    }

    public boolean computeOverlayBoundsPreParentTransform(RectF rectF) {
        Bitmap bitmap;
        rectF.setEmpty();
        if (this.textToDraw == null || this.textLayout == null) {
            return false;
        }
        float f2 = this.currentDrawX;
        float f10 = this.currentDrawY;
        if (this.useTexture && (bitmap = this.expandedTitleTexture) != null) {
            mapBitmapCornersThroughDrawTransform(f2, f10, Math.max(bitmap.getWidth(), 1.0f), Math.max(this.expandedTitleTexture.getHeight(), 1.0f), rectF);
            return true;
        }
        if (!shouldDrawMultiline() || (this.fadeModeEnabled && this.expandedFraction <= this.fadeModeThresholdFraction)) {
            mapTextLayoutCornersThroughDrawTransform(f2, f10, Math.max(this.textLayout.getWidth(), 1), Math.max(this.textLayout.getHeight(), 1), rectF);
            return true;
        }
        computeMultilineOverlayBoundsUnionStrict(rectF);
        return !rectF.isEmpty();
    }

    public void draw(Canvas canvas) {
        int iSave = canvas.save();
        if (this.textToDraw == null || !this.drawTitle) {
            canvas.restoreToCount(iSave);
            return;
        }
        this.textPaint.setTextSize(this.currentTextSize);
        float f2 = this.currentDrawX;
        float f10 = this.currentDrawY;
        boolean z10 = this.useTexture && this.expandedTitleTexture != null;
        float f11 = this.scale;
        if (f11 != 1.0f && !this.fadeModeEnabled) {
            canvas.scale(f11, f11, f2, f10);
        }
        if (z10) {
            canvas.drawBitmap(this.expandedTitleTexture, f2, f10, this.texturePaint);
            canvas.restoreToCount(iSave);
            return;
        }
        if (!shouldDrawMultiline() || (this.fadeModeEnabled && this.expandedFraction <= this.fadeModeThresholdFraction)) {
            canvas.translate(f2, f10);
            this.textLayout.draw(canvas);
        } else {
            drawMultilineTransition(canvas, this.currentDrawX - this.textLayout.getLineStart(0), f10);
        }
        canvas.restoreToCount(iSave);
    }

    public void getCollapsedTextActualBounds(RectF rectF, int i7, int i10) {
        this.isRtl = calculateIsRtl(this.text);
        rectF.left = getCollapsedTextLeftBound(i7, i10);
        rectF.top = this.collapsedBounds.top;
        rectF.right = getCollapsedTextRightBound(rectF, i7, i10);
        rectF.bottom = getCollapsedTextHeight() + this.collapsedBounds.top;
    }

    public ColorStateList getCollapsedTextColor() {
        return this.collapsedTextColor;
    }

    public int getCollapsedTextGravity() {
        return this.collapsedTextGravity;
    }

    public float getCollapsedTextHeight() {
        getTextPaintCollapsed(this.tmpPaint);
        return -this.tmpPaint.ascent();
    }

    public float getCollapsedTextSize() {
        return this.collapsedTextSize;
    }

    public float getCollapsedTextWidth() {
        return this.collapsedTextWidth;
    }

    public Typeface getCollapsedTypeface() {
        Typeface typeface = this.collapsedTypeface;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public int getCurrentCollapsedTextColor() {
        return getCurrentColor(this.collapsedTextColor);
    }

    public float getCurrentDrawX() {
        return this.currentDrawX;
    }

    public float getCurrentDrawY() {
        return this.currentDrawY;
    }

    public int getExpandedLineCount() {
        return this.expandedLineCount;
    }

    public ColorStateList getExpandedTextColor() {
        return this.expandedTextColor;
    }

    public float getExpandedTextFullHeight() {
        getTextPaintExpanded(this.tmpPaint);
        return this.tmpPaint.descent() + (-this.tmpPaint.ascent());
    }

    public int getExpandedTextGravity() {
        return this.expandedTextGravity;
    }

    public float getExpandedTextHeight() {
        getTextPaintExpanded(this.tmpPaint);
        return -this.tmpPaint.ascent();
    }

    public float getExpandedTextSize() {
        return this.expandedTextSize;
    }

    public Typeface getExpandedTypeface() {
        Typeface typeface = this.expandedTypeface;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public float getExpansionFraction() {
        return this.expandedFraction;
    }

    public float getFadeModeThresholdFraction() {
        return this.fadeModeThresholdFraction;
    }

    public int getHyphenationFrequency() {
        return this.hyphenationFrequency;
    }

    public int getLineCount() {
        StaticLayout staticLayout = this.textLayout;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    public float getLineSpacingAdd() {
        return this.textLayout.getSpacingAdd();
    }

    public float getLineSpacingMultiplier() {
        return this.textLayout.getSpacingMultiplier();
    }

    public int getMaxLines() {
        return this.maxLines;
    }

    public TimeInterpolator getPositionInterpolator() {
        return this.positionInterpolator;
    }

    public CharSequence getText() {
        return this.text;
    }

    public float getTitleLayoutScale() {
        return this.scale;
    }

    public boolean isRtlTextDirectionHeuristicsEnabled() {
        return this.isRtlTextDirectionHeuristicsEnabled;
    }

    public final boolean isStateful() {
        ColorStateList colorStateList = this.collapsedTextColor;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.expandedTextColor;
        return colorStateList2 != null && colorStateList2.isStateful();
    }

    public void maybeUpdateFontWeightAdjustment(Configuration configuration) {
        Typeface typeface = this.collapsedTypefaceDefault;
        if (typeface != null) {
            this.collapsedTypefaceBold = androidx.appcompat.app.b.e(configuration, typeface);
        }
        Typeface typeface2 = this.expandedTypefaceDefault;
        if (typeface2 != null) {
            this.expandedTypefaceBold = androidx.appcompat.app.b.e(configuration, typeface2);
        }
        Typeface typeface3 = this.collapsedTypefaceBold;
        if (typeface3 == null) {
            typeface3 = this.collapsedTypefaceDefault;
        }
        this.collapsedTypeface = typeface3;
        Typeface typeface4 = this.expandedTypefaceBold;
        if (typeface4 == null) {
            typeface4 = this.expandedTypefaceDefault;
        }
        this.expandedTypeface = typeface4;
        recalculate(true);
    }

    public void onBoundsChanged() {
        this.drawTitle = this.collapsedBounds.width() > 0 && this.collapsedBounds.height() > 0 && this.expandedBounds.width() > 0 && this.expandedBounds.height() > 0;
    }

    public void recalculate() {
        recalculate(false);
    }

    public void setBlendInterpolator(TimeInterpolator timeInterpolator) {
        this.mBlendInterpolator = timeInterpolator;
        recalculate();
    }

    public void setCollapsedBounds(int i7, int i10, int i11, int i12) {
        if (rectEquals(this.collapsedBounds, i7, i10, i11, i12)) {
            return;
        }
        this.collapsedBounds.set(i7, i10, i11, i12);
        this.boundsChanged = true;
        onBoundsChanged();
    }

    public void setCollapsedTextAppearance(int i7) {
        t6.e eVar = new t6.e(this.view.getContext(), i7);
        ColorStateList colorStateList = eVar.j;
        if (colorStateList != null) {
            this.collapsedTextColor = colorStateList;
        }
        float f2 = eVar.f9405k;
        if (f2 != 0.0f) {
            this.collapsedTextSize = f2;
        }
        ColorStateList colorStateList2 = eVar.f9397a;
        if (colorStateList2 != null) {
            this.collapsedShadowColor = colorStateList2;
        }
        this.collapsedShadowDx = eVar.f9400e;
        this.collapsedShadowDy = eVar.f9401f;
        this.collapsedShadowRadius = eVar.f9402g;
        this.collapsedLetterSpacing = eVar.f9404i;
        t6.b bVar = this.collapsedFontCallback;
        if (bVar != null) {
            bVar.f9391c = true;
        }
        t6.a aVar = new t6.a() { // from class: com.google.android.material.appbar.COUICollapsingTextHelper.1
            @Override // t6.a
            public void apply(Typeface typeface) {
                COUICollapsingTextHelper.this.setCollapsedTypeface(typeface);
            }
        };
        eVar.a();
        this.collapsedFontCallback = new t6.b(aVar, eVar.f9408n);
        eVar.c(this.view.getContext(), this.collapsedFontCallback);
        recalculate();
    }

    public void setCollapsedTextColor(ColorStateList colorStateList) {
        if (this.collapsedTextColor != colorStateList) {
            this.collapsedTextColor = colorStateList;
            recalculate();
        }
    }

    public void setCollapsedTextGravity(int i7) {
        if (this.collapsedTextGravity != i7) {
            this.collapsedTextGravity = i7;
            recalculate();
        }
    }

    public void setCollapsedTextSize(float f2) {
        if (this.collapsedTextSize != f2) {
            this.collapsedTextSize = f2;
            recalculate();
        }
    }

    public void setCollapsedTypeface(Typeface typeface) {
        if (setCollapsedTypefaceInternal(typeface)) {
            recalculate();
        }
    }

    public void setCurrentOffsetY(int i7) {
        this.currentOffsetY = i7;
    }

    public void setExpandedBounds(int i7, int i10, int i11, int i12) {
        if (rectEquals(this.expandedBounds, i7, i10, i11, i12)) {
            return;
        }
        this.expandedBounds.set(i7, i10, i11, i12);
        this.boundsChanged = true;
        onBoundsChanged();
    }

    public void setExpandedLetterSpacing(float f2) {
        if (this.expandedLetterSpacing != f2) {
            this.expandedLetterSpacing = f2;
            recalculate();
        }
    }

    public void setExpandedTextAppearance(int i7) {
        t6.e eVar = new t6.e(this.view.getContext(), i7);
        ColorStateList colorStateList = eVar.j;
        if (colorStateList != null) {
            this.expandedTextColor = colorStateList;
        }
        float f2 = eVar.f9405k;
        if (f2 != 0.0f) {
            this.expandedTextSize = f2;
        }
        ColorStateList colorStateList2 = eVar.f9397a;
        if (colorStateList2 != null) {
            this.expandedShadowColor = colorStateList2;
        }
        this.expandedShadowDx = eVar.f9400e;
        this.expandedShadowDy = eVar.f9401f;
        this.expandedShadowRadius = eVar.f9402g;
        this.expandedLetterSpacing = eVar.f9404i;
        t6.b bVar = this.expandedFontCallback;
        if (bVar != null) {
            bVar.f9391c = true;
        }
        t6.a aVar = new t6.a() { // from class: com.google.android.material.appbar.COUICollapsingTextHelper.2
            @Override // t6.a
            public void apply(Typeface typeface) {
                COUICollapsingTextHelper.this.setExpandedTypeface(typeface);
            }
        };
        eVar.a();
        this.expandedFontCallback = new t6.b(aVar, eVar.f9408n);
        eVar.c(this.view.getContext(), this.expandedFontCallback);
        recalculate();
    }

    public void setExpandedTextColor(ColorStateList colorStateList) {
        if (this.expandedTextColor != colorStateList) {
            this.expandedTextColor = colorStateList;
            recalculate();
        }
    }

    public void setExpandedTextGravity(int i7) {
        if (this.expandedTextGravity != i7) {
            this.expandedTextGravity = i7;
            recalculate();
        }
    }

    public void setExpandedTextSize(float f2) {
        if (this.expandedTextSize != f2) {
            this.expandedTextSize = f2;
            recalculate();
        }
    }

    public void setExpandedTypeface(Typeface typeface) {
        if (setExpandedTypefaceInternal(typeface)) {
            recalculate();
        }
    }

    public void setExpansionFraction(float f2) {
        float fE = t2.d.e(f2, 0.0f, 1.0f);
        if (fE != this.expandedFraction) {
            this.expandedFraction = fE;
            calculateCurrentOffsets();
        }
    }

    public void setFadeModeEnabled(boolean z10) {
        this.fadeModeEnabled = z10;
    }

    public void setFadeModeStartFraction(float f2) {
        this.fadeModeStartFraction = f2;
        this.fadeModeThresholdFraction = calculateFadeModeThresholdFraction();
    }

    public void setHyphenationFrequency(int i7) {
        this.hyphenationFrequency = i7;
    }

    public void setLineSpacingAdd(float f2) {
        this.lineSpacingAdd = f2;
    }

    public void setLineSpacingMultiplier(float f2) {
        this.lineSpacingMultiplier = f2;
    }

    public void setMaxLines(int i7) {
        if (i7 != this.maxLines) {
            this.maxLines = i7;
            clearTexture();
            recalculate();
        }
    }

    public void setPositionInterpolator(TimeInterpolator timeInterpolator) {
        this.positionInterpolator = timeInterpolator;
        recalculate();
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean z10) {
        this.isRtlTextDirectionHeuristicsEnabled = z10;
    }

    public final boolean setState(int[] iArr) {
        this.state = iArr;
        if (!isStateful()) {
            return false;
        }
        recalculate();
        return true;
    }

    public void setText(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.text, charSequence)) {
            this.text = charSequence;
            this.textToDraw = null;
            clearTexture();
            recalculate();
        }
    }

    public void setTextSizeInterpolator(TimeInterpolator timeInterpolator) {
        this.textSizeInterpolator = timeInterpolator;
        recalculate();
    }

    public void setTypefaces(Typeface typeface) {
        boolean collapsedTypefaceInternal = setCollapsedTypefaceInternal(typeface);
        boolean expandedTypefaceInternal = setExpandedTypefaceInternal(typeface);
        if (collapsedTypefaceInternal || expandedTypefaceInternal) {
            recalculate();
        }
    }

    private void calculateUsingTextSize(float f2, boolean z10) {
        boolean z11;
        float f10;
        float f11;
        boolean z12;
        if (this.text == null) {
            return;
        }
        float fWidth = this.collapsedBounds.width();
        float fWidth2 = this.expandedBounds.width();
        if (isClose(f2, 1.0f)) {
            f10 = this.collapsedTextSize;
            f11 = this.collapsedLetterSpacing;
            this.scale = 1.0f;
            Typeface typeface = this.currentTypeface;
            Typeface typeface2 = this.collapsedTypeface;
            if (typeface != typeface2) {
                this.currentTypeface = typeface2;
                z12 = true;
            } else {
                z12 = false;
            }
        } else {
            float f12 = this.expandedTextSize;
            float f13 = this.expandedLetterSpacing;
            Typeface typeface3 = this.currentTypeface;
            Typeface typeface4 = this.expandedTypeface;
            if (typeface3 != typeface4) {
                this.currentTypeface = typeface4;
                z11 = true;
            } else {
                z11 = false;
            }
            if (isClose(f2, 0.0f)) {
                this.scale = 1.0f;
            } else {
                this.scale = lerp(this.expandedTextSize, this.collapsedTextSize, f2, this.textSizeInterpolator) / this.expandedTextSize;
            }
            float f14 = this.collapsedTextSize / this.expandedTextSize;
            fWidth = (!z10 && fWidth2 * f14 > fWidth) ? Math.min(fWidth / f14, fWidth2) : fWidth2;
            f10 = f12;
            f11 = f13;
            z12 = z11;
        }
        if (fWidth > 0.0f) {
            z12 = ((this.currentTextSize > f10 ? 1 : (this.currentTextSize == f10 ? 0 : -1)) != 0) || ((this.currentLetterSpacing > f11 ? 1 : (this.currentLetterSpacing == f11 ? 0 : -1)) != 0) || this.boundsChanged || z12;
            this.currentTextSize = f10;
            this.currentLetterSpacing = f11;
            this.boundsChanged = false;
        }
        if (this.textToDraw == null || z12) {
            this.textPaint.setTextSize(this.currentTextSize);
            this.textPaint.setTypeface(this.currentTypeface);
            this.textPaint.setLetterSpacing(this.currentLetterSpacing);
            this.textPaint.setLinearText(this.scale != 1.0f);
            this.isRtl = calculateIsRtl(this.text);
            StaticLayout staticLayoutCreateStaticLayout = createStaticLayout(shouldDrawMultiline() ? this.maxLines : 1, fWidth, this.isRtl);
            this.textLayout = staticLayoutCreateStaticLayout;
            this.textToDraw = staticLayoutCreateStaticLayout.getText();
        }
    }

    public void recalculate(boolean z10) {
        if ((this.view.getHeight() <= 0 || this.view.getWidth() <= 0) && !z10) {
            return;
        }
        calculateBaseOffsets(z10);
        calculateCurrentOffsets();
    }

    public void setCollapsedBounds(Rect rect) {
        setCollapsedBounds(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void setExpandedBounds(Rect rect) {
        setExpandedBounds(rect.left, rect.top, rect.right, rect.bottom);
    }
}
