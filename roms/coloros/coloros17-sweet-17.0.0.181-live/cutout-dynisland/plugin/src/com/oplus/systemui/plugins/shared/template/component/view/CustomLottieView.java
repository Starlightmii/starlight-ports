package com.oplus.systemui.plugins.shared.template.component.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.oplus.graphics.OplusCanvasAdapter;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.T9;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public class CustomLottieView extends com.airbnb.lottie.a {
    public final RectF A;
    public final RectF B;
    public final RectF C;
    public com.oplus.systemui.plugins.shared.template.action.c D;
    public final b E;
    public Shape s;
    public float t;
    public float u;
    public int v;
    public float w;
    public int x;
    public float y;
    public final Paint z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Shape {
        public static final Shape b;
        public static final Shape c;
        public static final Shape d;
        public static final /* synthetic */ Shape[] e;
        public static final /* synthetic */ T9 f;

        static {
            Shape shape = new Shape("NONE", 0);
            b = shape;
            Shape shape2 = new Shape("CIRCLE", 1);
            c = shape2;
            Shape shape3 = new Shape("ROUND_RECT", 2);
            d = shape3;
            Shape[] shapeArr = {shape, shape2, shape3};
            e = shapeArr;
            f = kotlin.enums.a.a(shapeArr);
        }

        public static Shape valueOf(String str) {
            return (Shape) Enum.valueOf(Shape.class, str);
        }

        public static Shape[] values() {
            return (Shape[]) e.clone();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomLottieView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void setupAttributes(AttributeSet attributeSet) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int[] CustomLottieView = com.oplus.systemui.plugins.shared.a.c;
        Intrinsics.checkNotNullExpressionValue(CustomLottieView, "CustomLottieView");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, CustomLottieView, 0, 0);
        this.s = ((Shape[]) Shape.f.toArray(new Shape[0]))[typedArrayObtainStyledAttributes.getInt(1, 0)];
        this.t = typedArrayObtainStyledAttributes.getDimension(0, TypedValue.applyDimension(1, 8.0f, typedArrayObtainStyledAttributes.getResources().getDisplayMetrics()));
        this.w = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        this.x = typedArrayObtainStyledAttributes.getColor(3, 0);
        this.y = typedArrayObtainStyledAttributes.getFloat(2, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int iSave = canvas.save();
        try {
            super.dispatchDraw(canvas);
            i(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public final float getCornerRadius() {
        return this.t;
    }

    public final Shape getCurrentShape() {
        return this.s;
    }

    public final float getStrokeAlpha() {
        return this.y;
    }

    public final int getStrokeColor() {
        return this.x;
    }

    public final float getStrokeWidth() {
        return this.w;
    }

    public final void i(Canvas canvas) {
        if (this.w <= 0.0f || this.x == 0 || this.y <= 0.0f) {
            return;
        }
        int iOrdinal = this.s.ordinal();
        Paint paint = this.z;
        RectF rectF = this.C;
        if (iOrdinal == 0) {
            canvas.drawRect(rectF, paint);
            return;
        }
        if (iOrdinal == 1) {
            float fWidth = rectF.width();
            float fHeight = rectF.height();
            if (fWidth > fHeight) {
                fWidth = fHeight;
            }
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), fWidth / 2.0f, paint);
            return;
        }
        if (iOrdinal != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int i = this.v;
        if (i == 2) {
            OplusCanvasAdapter oplusCanvasAdapter = new OplusCanvasAdapter(canvas, 1);
            float f = this.t;
            oplusCanvasAdapter.drawSmoothRoundRect(rectF, f, f, paint, this.u);
        } else if (i != 1) {
            float f2 = this.t;
            canvas.drawRoundRect(rectF, f2, f2, paint);
        } else {
            OplusCanvasAdapter oplusCanvasAdapter2 = new OplusCanvasAdapter(canvas, 0);
            float f3 = this.t;
            oplusCanvasAdapter2.drawSmoothRoundRect(rectF, f3, f3, paint, this.u);
        }
    }

    public final void j(int i, int i2) {
        float f = this.w / 2;
        float f2 = i;
        float f3 = i2;
        this.A.set(0.0f, 0.0f, f2, f3);
        float f4 = f2 - f;
        float f5 = f3 - f;
        this.B.set(f, f, f4, f5);
        this.C.set(f, f, f4, f5);
    }

    public final void k() {
        this.z.setAlpha((int) (this.y * Color.alpha(this.x)));
    }

    public final void l() {
        setClipToOutline(this.s != Shape.b);
        invalidateOutline();
        invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        j(i, i2);
        invalidateOutline();
    }

    public final void setCornerRadius(float f) {
        if (this.t == f) {
            return;
        }
        this.t = f;
        if (this.s == Shape.d) {
            l();
        }
    }

    @Override // com.airbnb.lottie.a, com.oplus.systemui.plugins.r8.C0583u1, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        com.oplus.systemui.plugins.common.util.n.a(new com.oplus.systemui.plugins.seedling.data.interactor.a(11, this));
    }

    public final void setOnViewClickListener(com.oplus.systemui.plugins.shared.template.action.c cVar) {
        this.D = cVar;
    }

    public final void setPicViewClickable(boolean z) {
        setOnClickListener(z ? this.E : null);
        setClickable(z);
    }

    public final void setShape(Shape shape) {
        Intrinsics.checkNotNullParameter(shape, "shape");
        if (this.s != shape) {
            this.s = shape;
            l();
        }
    }

    public final void setStrokeAlpha(float f) {
        float fD = AbstractC0594uc.d(f, 0.0f, 1.0f);
        if (this.y == fD) {
            return;
        }
        this.y = fD;
        k();
        invalidate();
    }

    public void setStrokeColor(int i) {
        if (this.x != i) {
            this.x = i;
            this.z.setColor(i);
            k();
            invalidate();
        }
    }

    public final void setStrokeWidth(float f) {
        if (this.w == f) {
            return;
        }
        this.w = f;
        this.z.setStrokeWidth(f);
        j((int) f, getHeight());
        invalidate();
    }

    public /* synthetic */ CustomLottieView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomLottieView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Shape shape = Shape.b;
        this.s = shape;
        this.u = 3.0f;
        this.y = 1.0f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        this.z = paint;
        this.A = new RectF();
        this.B = new RectF();
        this.C = new RectF();
        this.E = new b(0, this);
        setupAttributes(attributeSet);
        paint.setColor(this.x);
        paint.setStrokeWidth(this.w);
        k();
        setOutlineProvider(new c(this));
        setClipToOutline(this.s != shape);
    }
}
