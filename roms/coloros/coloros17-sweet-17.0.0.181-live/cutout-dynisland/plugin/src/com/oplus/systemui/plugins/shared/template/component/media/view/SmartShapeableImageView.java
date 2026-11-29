package com.oplus.systemui.plugins.shared.template.component.media.view;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.AttributeSet;
import android.view.View;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class SmartShapeableImageView extends CustomLottieView {
    public final float F;
    public ImageType G;
    public Drawable H;
    public Function1 I;
    public int J;
    public int K;
    public final boolean L;
    public int M;
    public boolean N;
    public final int O;
    public final int P;
    public GradientDrawable Q;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ImageType {
        public static final ImageType b;
        public static final ImageType c;
        public static final ImageType d;
        public static final /* synthetic */ ImageType[] e;

        static {
            ImageType imageType = new ImageType("SQUARE", 0);
            b = imageType;
            ImageType imageType2 = new ImageType("HORIZONTAL", 1);
            c = imageType2;
            ImageType imageType3 = new ImageType("VERTICAL", 2);
            d = imageType3;
            ImageType[] imageTypeArr = {imageType, imageType2, imageType3};
            e = imageTypeArr;
            kotlin.enums.a.a(imageTypeArr);
        }

        public static ImageType valueOf(String str) {
            return (ImageType) Enum.valueOf(ImageType.class, str);
        }

        public static ImageType[] values() {
            return (ImageType[]) e.clone();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartShapeableImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.G = ImageType.b;
        this.O = context.getResources().getColor(R.color.album_stroke_default_color);
        this.P = context.getResources().getDimensionPixelSize(R.dimen.album_stroke_width);
        int[] SmartShapeableImageView = com.oplus.systemui.plugins.shared.a.g;
        Intrinsics.checkNotNullExpressionValue(SmartShapeableImageView, "SmartShapeableImageView");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, SmartShapeableImageView, 0, 0);
        this.F = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
        this.L = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final ImageType getImageShapeType() {
        return this.G;
    }

    public final Function1<ImageType, Unit> getOnImageShapeChanged() {
        return this.I;
    }

    public final Drawable getRealDrawable() {
        return this.H;
    }

    public final int getSmoothCorner() {
        return this.M;
    }

    public final void m() {
        int i;
        Drawable foreground = getForeground();
        GradientDrawable gradientDrawable = foreground instanceof GradientDrawable ? (GradientDrawable) foreground : null;
        if (gradientDrawable == null) {
            Resources resources = getContext().getResources();
            int iB = com.oplus.systemui.plugins.common.util.k.b();
            if (iB != 1) {
                i = iB != 2 ? R.drawable.card_view_stroke_lite : R.drawable.card_view_stroke_new;
            } else {
                i = R.drawable.card_view_stroke;
            }
            Drawable drawable = resources.getDrawable(i);
            gradientDrawable = drawable instanceof GradientDrawable ? (GradientDrawable) drawable : null;
            setForeground(gradientDrawable != null ? gradientDrawable.mutate() : null);
        }
        if (gradientDrawable != null) {
            this.Q = gradientDrawable;
        }
    }

    public final void n() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Triple tripleH = com.heytap.log.strategy.f.H(context, this.M, false);
        com.oplus.systemui.plugins.common.util.k.c(this, null, 0.0f, new Triple(Integer.valueOf(this.M), Float.valueOf(((Number) tripleH.e()).floatValue()), Float.valueOf(((Number) tripleH.f()).floatValue())), 12);
    }

    @Override // com.airbnb.lottie.a, android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        n();
        GradientDrawable gradientDrawable = this.Q;
        if (gradientDrawable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("foregroundDrawable");
            gradientDrawable = null;
        }
        gradientDrawable.setStroke(this.P, this.O);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int iOrdinal = this.G.ordinal();
        if (iOrdinal == 0) {
            if (!this.L || this.N) {
                int iMin = Math.min(size, size2);
                setMeasuredDimension(iMin, iMin);
                return;
            } else if (size2 >= size) {
                setMeasuredDimension(size, size);
                return;
            } else {
                super.onMeasure(i, i2);
                return;
            }
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            int mode = View.MeasureSpec.getMode(i2);
            int size3 = View.MeasureSpec.getSize(i2);
            if (mode == Integer.MIN_VALUE) {
                size3 = Math.min(size2, size3);
            } else if (mode != 1073741824) {
                size3 = size2;
            }
            int iMin2 = Math.min(size3, size2);
            int i6 = this.J;
            setMeasuredDimension(Math.min(Math.min((i6 <= 0 || (i5 = this.K) <= 0) ? size : (int) ((i6 * iMin2) / i5), size), size), iMin2);
            return;
        }
        int mode2 = View.MeasureSpec.getMode(i);
        int size4 = View.MeasureSpec.getSize(i);
        if (mode2 == Integer.MIN_VALUE) {
            size4 = Math.min(size, size4);
        } else if (mode2 != 1073741824) {
            size4 = size;
        }
        int iMin3 = Math.min(size4, size);
        int i7 = this.J;
        int iMin4 = Math.min(Math.min((i7 <= 0 || (i4 = this.K) <= 0) ? size2 : (int) ((i4 * iMin3) / i7), size2), size2);
        if (!this.N) {
            setMeasuredDimension(iMin3, iMin4);
            return;
        }
        int i8 = this.J;
        if (i8 > 0 && (i3 = this.K) > 0) {
            size = (int) ((i8 * iMin4) / i3);
        }
        setMeasuredDimension(size, iMin4);
    }

    public final void setAlbumAlpha(int i) {
        setImageAlpha(i);
        GradientDrawable gradientDrawable = this.Q;
        if (gradientDrawable != null) {
            if (gradientDrawable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("foregroundDrawable");
                gradientDrawable = null;
            }
            gradientDrawable.setAlpha(i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0008  */
    @Override // com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView, com.airbnb.lottie.a, com.oplus.systemui.plugins.r8.C0583u1, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        ImageType imageType;
        super.setImageDrawable(drawable);
        GradientDrawable gradientDrawable = null;
        boolean z = false;
        if (drawable == null) {
            drawable = null;
        } else if (drawable instanceof TransitionDrawable) {
            TransitionDrawable transitionDrawable = (TransitionDrawable) drawable;
            if (transitionDrawable.getNumberOfLayers() < 2 ? (drawable = transitionDrawable.getDrawable(0)) == null : (drawable = transitionDrawable.getDrawable(1)) == null) {
                drawable = null;
            }
        }
        if (drawable != null) {
            this.H = drawable;
            boolean z2 = (this.J == drawable.getIntrinsicWidth() && this.K == drawable.getIntrinsicHeight()) ? false : true;
            this.J = drawable.getIntrinsicWidth();
            this.K = drawable.getIntrinsicHeight();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
                this.G = ImageType.b;
            } else {
                float fMax = Math.max(intrinsicWidth, intrinsicHeight) / Math.min(intrinsicWidth, intrinsicHeight);
                float f = this.F;
                if (fMax <= f) {
                    imageType = ImageType.b;
                } else {
                    imageType = intrinsicWidth > intrinsicHeight ? ImageType.c : ImageType.d;
                }
                ImageType imageType2 = this.G;
                if (imageType != imageType2) {
                    StringBuilder sb = new StringBuilder("imageType:");
                    sb.append(imageType2);
                    sb.append("->");
                    sb.append(imageType);
                    sb.append(", ");
                    com.heytap.log.a.x(sb, intrinsicWidth, "*", intrinsicHeight, ", ratio:");
                    sb.append(fMax);
                    sb.append(", threshold:");
                    sb.append(f);
                    com.oplus.systemui.plugins.common.util.o.d("Template", "SmartShapeableImageView", sb.toString(), null, 8);
                    this.G = imageType;
                    Function1 function1 = this.I;
                    if (function1 != null) {
                        function1.invoke(imageType);
                    }
                    z = true;
                }
            }
            if (z2 || z) {
                requestLayout();
                n();
                GradientDrawable gradientDrawable2 = this.Q;
                if (gradientDrawable2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("foregroundDrawable");
                } else {
                    gradientDrawable = gradientDrawable2;
                }
                gradientDrawable.setStroke(this.P, this.O);
            }
        }
    }

    public final void setOnImageShapeChanged(Function1<? super ImageType, Unit> function1) {
        this.I = function1;
    }

    public final void setRealDrawable(Drawable drawable) {
        this.H = drawable;
    }

    public final void setSmallTabletLand(boolean z) {
        this.N = z;
    }

    public final void setSmoothCorner(int i) {
        this.M = i;
    }
}
