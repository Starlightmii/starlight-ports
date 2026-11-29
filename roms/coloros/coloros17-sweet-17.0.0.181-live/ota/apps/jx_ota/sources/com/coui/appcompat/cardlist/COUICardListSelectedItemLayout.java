package com.coui.appcompat.cardlist;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.b;
import c2.a;
import com.coui.appcompat.preference.ListSelectedItemLayout;
import com.oplus.graphics.OplusPathAdapter;
import com.support.appcompat.R$attr;
import com.support.preference.R$dimen;
import com.support.preference.R$styleable;
import d2.c;
import o9.e;
import u4.d;

/* JADX INFO: loaded from: classes.dex */
public class COUICardListSelectedItemLayout extends ListSelectedItemLayout {
    public static final /* synthetic */ int C = 0;
    public final float[] A;
    public View B;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3387f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f3388g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f3389h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3390i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3391j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Path f3392p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3393r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3394s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f3395t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f3396u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f3397v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f3398w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f3399y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public OplusPathAdapter f3400z;

    public COUICardListSelectedItemLayout(Context context) {
        this(context, null);
    }

    private void setCardRadiusStyle(int i9) {
        if (i9 == 4) {
            this.f3393r = true;
            this.f3394s = true;
        } else if (i9 == 1) {
            this.f3393r = true;
            this.f3394s = false;
        } else if (i9 == 3) {
            this.f3393r = false;
            this.f3394s = true;
        } else {
            this.f3393r = false;
            this.f3394s = false;
        }
    }

    private void setPadding(int i9) {
        int i10 = this.f3387f;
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
        setMinimumHeight(this.f3395t + i10 + i11);
        View view = this.B;
        if (view != null) {
            view.setPaddingRelative(view.getPaddingStart(), getPaddingTop() + i10, this.B.getPaddingEnd(), getPaddingBottom() + i11);
        } else {
            setPaddingRelative(getPaddingStart(), this.f3396u + i10, getPaddingEnd(), this.f3397v + i11);
        }
    }

    public final void c() {
        this.f3392p.reset();
        RectF rectF = this.f3388g;
        rectF.set(this.f3391j, 0.0f, getWidth() - this.f3391j, getHeight());
        if (e.t() != 1) {
            Path path = this.f3392p;
            float f3 = this.f3390i;
            boolean z10 = this.f3393r;
            boolean z11 = this.f3394s;
            d.I(path, rectF, f3, z10, z10, z11, z11);
            return;
        }
        if (this.f3400z == null) {
            this.f3400z = new OplusPathAdapter(this.f3392p, 1);
        }
        boolean z12 = this.f3393r;
        float f10 = z12 ? this.f3390i : 0.0f;
        float[] fArr = this.A;
        fArr[0] = f10;
        fArr[1] = z12 ? this.f3390i : 0.0f;
        fArr[2] = z12 ? this.f3390i : 0.0f;
        fArr[3] = z12 ? this.f3390i : 0.0f;
        boolean z13 = this.f3394s;
        fArr[4] = z13 ? this.f3390i : 0.0f;
        fArr[5] = z13 ? this.f3390i : 0.0f;
        fArr[6] = z13 ? this.f3390i : 0.0f;
        fArr[7] = z13 ? this.f3390i : 0.0f;
        if (s4.a.t() > 37) {
            this.f3400z.addSmoothRoundRect(rectF, fArr, Path.Direction.CCW, 2.5f);
        } else {
            this.f3400z.addSmoothRoundRect(rectF, fArr, Path.Direction.CCW);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (this.x) {
            c();
            super.draw(canvas);
        } else {
            canvas.save();
            canvas.clipPath(this.f3392p);
            super.draw(canvas);
            canvas.restore();
        }
    }

    public boolean getIsSelected() {
        return this.f3398w;
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout
    public Path getLayoutPath() {
        if (this.f3392p == null) {
            this.f3392p = new Path();
        }
        return this.f3392p;
    }

    public int getMarginHorizontal() {
        return this.f3391j;
    }

    public float getRadius() {
        return this.f3390i;
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout, android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        c();
        setOutlineProvider(this.f3389h);
        setClipToOutline(true);
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout
    public void setConfigurationChangeListener(c cVar) {
    }

    public void setIsSelected(boolean z10) {
        if (this.f3398w != z10) {
            this.f3398w = z10;
            Drawable background = getBackground();
            if (background instanceof s2.c) {
                ((s2.c) background).c(1, z10, z10, false);
            }
        }
    }

    public void setMainLayoutToSetExtraPadding(View view) {
        this.B = view;
    }

    public void setMarginHorizontal(int i9) {
        this.f3391j = i9;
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
        this.f3390i = f3;
        c();
        invalidate();
    }

    public COUICardListSelectedItemLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUICardListSelectedItemLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9, 0);
        this.f3387f = getResources().getDimensionPixelOffset(R$dimen.coui_list_card_head_or_tail_padding);
        this.f3388g = new RectF();
        new Paint();
        b bVar = new b(this, 2);
        this.f3389h = new a(this, 8);
        this.f3393r = true;
        this.f3394s = true;
        this.x = false;
        this.A = new float[8];
        setForceDarkAllowed(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICardListSelectedItemLayout, i9, 0);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICardListSelectedItemLayout_listIsTiny, false);
        float dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUICardListSelectedItemLayout_couiCardRadius, a8.e.x(R$attr.couiRoundCornerXL, context));
        if (e.t() == 1 && s4.a.t() > 37) {
            dimensionPixelOffset = getResources().getDimensionPixelSize(com.support.appcompat.R$dimen.coui_round_corner_xl_radius_normal_16_1);
        }
        this.f3390i = dimensionPixelOffset;
        Context context2 = getContext();
        if (!z10) {
            this.f3391j = context2.getResources().getDimensionPixelOffset(R$dimen.coui_preference_card_margin_horizontal);
        } else {
            this.f3391j = context2.getResources().getDimensionPixelOffset(R$dimen.coui_preference_card_margin_horizontal_tiny);
        }
        this.f3399y = a8.e.v(R$attr.couiColorCardBackground, context2);
        this.f3395t = getMinimumHeight();
        this.f3396u = getPaddingTop();
        this.f3397v = getPaddingBottom();
        setBackground(bVar);
        this.f3391j = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUICardListSelectedItemLayout_couiCardListHorizontalMargin, this.f3391j);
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
