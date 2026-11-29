package com.coui.appcompat.input;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.b;
import c2.a;
import com.coui.appcompat.preference.ListSelectedItemLayout;
import com.oplus.graphics.OplusPathAdapter;
import com.support.appcompat.R$attr;
import com.support.input.R$dimen;
import com.support.input.R$styleable;
import d2.c;
import o9.e;
import u4.d;

/* JADX INFO: loaded from: classes.dex */
public class COUIInputListSelectedItemLayout extends ListSelectedItemLayout {
    public static final /* synthetic */ int B = 0;
    public final float[] A;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f3730g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f3731h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3732i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3733j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Path f3734p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3735r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3736s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f3737t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f3738u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f3739v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f3740w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f3741y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public OplusPathAdapter f3742z;

    public COUIInputListSelectedItemLayout(Context context) {
        this(context, null);
    }

    private void setCardRadiusStyle(int i9) {
        if (i9 == 4) {
            this.f3735r = true;
            this.f3736s = true;
        } else if (i9 == 1) {
            this.f3735r = true;
            this.f3736s = false;
        } else if (i9 == 3) {
            this.f3735r = false;
            this.f3736s = true;
        } else {
            this.f3735r = false;
            this.f3736s = false;
        }
    }

    private void setPadding(int i9) {
        int i10 = this.f3729f;
        int i11 = 0;
        if (i9 != 1) {
            if (i9 == 3) {
                i11 = i10;
                i10 = 0;
            } else if (i9 == 4) {
                i11 = i10;
            } else {
                i10 = 0;
            }
        }
        setMinimumHeight(this.f3737t + i10 + i11);
        setPaddingRelative(getPaddingStart(), this.f3738u + i10, getPaddingEnd(), this.f3739v + i11);
    }

    public final void c() {
        this.f3734p.reset();
        RectF rectF = this.f3730g;
        rectF.set(this.f3733j, 0.0f, getWidth() - this.f3733j, getHeight());
        if (e.t() != 1) {
            Path path = this.f3734p;
            float f3 = this.f3732i;
            boolean z10 = this.f3735r;
            boolean z11 = this.f3736s;
            d.I(path, rectF, f3, z10, z10, z11, z11);
            return;
        }
        if (this.f3742z == null) {
            this.f3742z = new OplusPathAdapter(this.f3734p, 1);
        }
        boolean z12 = this.f3735r;
        float f10 = z12 ? this.f3732i : 0.0f;
        float[] fArr = this.A;
        fArr[0] = f10;
        fArr[1] = z12 ? this.f3732i : 0.0f;
        fArr[2] = z12 ? this.f3732i : 0.0f;
        fArr[3] = z12 ? this.f3732i : 0.0f;
        boolean z13 = this.f3736s;
        fArr[4] = z13 ? this.f3732i : 0.0f;
        fArr[5] = z13 ? this.f3732i : 0.0f;
        fArr[6] = z13 ? this.f3732i : 0.0f;
        fArr[7] = z13 ? this.f3732i : 0.0f;
        if (s4.a.t() > 37) {
            this.f3742z.addSmoothRoundRect(rectF, fArr, Path.Direction.CCW, 2.5f);
        } else {
            this.f3742z.addSmoothRoundRect(rectF, fArr, Path.Direction.CCW);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (this.x) {
            c();
            super.draw(canvas);
        } else {
            canvas.save();
            canvas.clipPath(this.f3734p);
            super.draw(canvas);
            canvas.restore();
        }
    }

    public boolean getIsSelected() {
        return this.f3740w;
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout
    public Path getLayoutPath() {
        if (this.f3734p == null) {
            this.f3734p = new Path();
        }
        return this.f3734p;
    }

    public int getMarginHorizontal() {
        return this.f3733j;
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout, android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        c();
        setOutlineProvider(this.f3731h);
        setClipToOutline(true);
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout
    public void setConfigurationChangeListener(c cVar) {
    }

    public void setIsSelected(boolean z10) {
        if (this.f3740w != z10) {
            this.f3740w = z10;
            Drawable background = getBackground();
            if (background instanceof s2.c) {
                ((s2.c) background).c(1, z10, z10, false);
            }
        }
    }

    public void setMarginHorizontal(int i9) {
        this.f3733j = i9;
        requestLayout();
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout
    public void setPositionInGroup(int i9) {
        if (i9 > 0) {
            setPadding(i9);
            setCardRadiusStyle(i9);
            c();
        }
    }

    public void setRadius(float f3) {
        this.f3732i = f3;
        c();
        invalidate();
    }

    public COUIInputListSelectedItemLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIInputListSelectedItemLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9, 0);
        this.f3729f = getResources().getDimensionPixelOffset(R$dimen.coui_list_input_head_or_tail_padding);
        this.f3730g = new RectF();
        new Paint();
        b bVar = new b(this, 1);
        this.f3731h = new a(this, 0);
        this.f3735r = true;
        this.f3736s = true;
        this.x = false;
        this.A = new float[8];
        setForceDarkAllowed(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIInputListSelectedItemLayout, i9, 0);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIInputListSelectedItemLayout_listIsTiny, false);
        float dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIInputListSelectedItemLayout_couiInputRadius, a8.e.x(R$attr.couiRoundCornerXL, context));
        if (e.t() == 1 && s4.a.t() > 37) {
            dimensionPixelOffset = getResources().getDimensionPixelSize(com.support.appcompat.R$dimen.coui_round_corner_xl_radius_normal_16_1);
        }
        this.f3732i = dimensionPixelOffset;
        Context context2 = getContext();
        if (!z10) {
            this.f3733j = context2.getResources().getDimensionPixelOffset(R$dimen.coui_preference_input_margin_horizontal);
        } else {
            this.f3733j = context2.getResources().getDimensionPixelOffset(R$dimen.coui_preference_input_margin_horizontal_tiny);
        }
        this.f3741y = a8.e.v(R$attr.couiColorCardBackground, context2);
        this.f3737t = getMinimumHeight();
        this.f3738u = getPaddingTop();
        this.f3739v = getPaddingBottom();
        setBackground(bVar);
        this.f3733j = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIInputListSelectedItemLayout_couiInputListHorizontalMargin, this.f3733j);
        typedArrayObtainStyledAttributes.recycle();
        if (getId() != -1) {
            try {
                if ("single_card".equals(getContext().getResources().getResourceEntryName(getId()))) {
                    this.c = true;
                }
            } catch (Resources.NotFoundException e3) {
                e2.a.c("COUICardListSelectedItemLayout", e3.getMessage());
            }
        }
    }
}
