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
import b5.b;
import com.coui.appcompat.preference.ListSelectedItemLayout;
import com.coui.appcompat.progressbar.j;
import com.oplus.graphics.OplusPathAdapter;
import com.support.appcompat.R$attr;
import com.support.preference.R$dimen;
import com.support.preference.R$styleable;
import pa.d;
import ra.i;
import v4.c;
import w4.a;

/* JADX INFO: loaded from: classes.dex */
public class COUICardListSelectedItemLayout extends ListSelectedItemLayout {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f3085w = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3086f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f3087g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f3088h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3089i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Path f3090k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3091l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3092m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f3093n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f3094o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f3095p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3096q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3097r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f3098s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public OplusPathAdapter f3099t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float[] f3100u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public View f3101v;

    public COUICardListSelectedItemLayout(Context context) {
        this(context, null);
    }

    private void setCardRadiusStyle(int i7) {
        if (i7 == 4) {
            this.f3091l = true;
            this.f3092m = true;
        } else if (i7 == 1) {
            this.f3091l = true;
            this.f3092m = false;
        } else if (i7 == 3) {
            this.f3091l = false;
            this.f3092m = true;
        } else {
            this.f3091l = false;
            this.f3092m = false;
        }
    }

    private void setPadding(int i7) {
        int i10 = this.f3086f;
        int i11 = 0;
        if (i7 != 1) {
            if (i7 == 3) {
                i11 = i10;
                i10 = 0;
            } else if (i7 == 4) {
                i11 = i10;
            } else {
                i10 = 0;
            }
        }
        setMinimumHeight(this.f3093n + i10 + i11);
        View view = this.f3101v;
        if (view != null) {
            view.setPaddingRelative(view.getPaddingStart(), getPaddingTop() + i10, this.f3101v.getPaddingEnd(), getPaddingBottom() + i11);
        } else {
            setPaddingRelative(getPaddingStart(), this.f3094o + i10, getPaddingEnd(), this.f3095p + i11);
        }
    }

    public final void c() {
        this.f3090k.reset();
        RectF rectF = this.f3087g;
        rectF.set(this.j, 0.0f, getWidth() - this.j, getHeight());
        if (i.b() != 1) {
            Path path = this.f3090k;
            float f2 = this.f3089i;
            boolean z10 = this.f3091l;
            boolean z11 = this.f3092m;
            b.b(path, rectF, f2, z10, z10, z11, z11);
            return;
        }
        if (this.f3099t == null) {
            this.f3099t = new OplusPathAdapter(this.f3090k, 1);
        }
        boolean z12 = this.f3091l;
        float f10 = z12 ? this.f3089i : 0.0f;
        float[] fArr = this.f3100u;
        fArr[0] = f10;
        fArr[1] = z12 ? this.f3089i : 0.0f;
        fArr[2] = z12 ? this.f3089i : 0.0f;
        fArr[3] = z12 ? this.f3089i : 0.0f;
        boolean z13 = this.f3092m;
        fArr[4] = z13 ? this.f3089i : 0.0f;
        fArr[5] = z13 ? this.f3089i : 0.0f;
        fArr[6] = z13 ? this.f3089i : 0.0f;
        fArr[7] = z13 ? this.f3089i : 0.0f;
        if (d.l() > 37) {
            this.f3099t.addSmoothRoundRect(rectF, fArr, Path.Direction.CCW, 2.5f);
        } else {
            this.f3099t.addSmoothRoundRect(rectF, fArr, Path.Direction.CCW);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (this.f3097r) {
            c();
            super.draw(canvas);
        } else {
            canvas.save();
            canvas.clipPath(this.f3090k);
            super.draw(canvas);
            canvas.restore();
        }
    }

    public boolean getIsSelected() {
        return this.f3096q;
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout
    public Path getLayoutPath() {
        if (this.f3090k == null) {
            this.f3090k = new Path();
        }
        return this.f3090k;
    }

    public int getMarginHorizontal() {
        return this.j;
    }

    public float getRadius() {
        return this.f3089i;
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout, android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        c();
        setOutlineProvider(this.f3088h);
        setClipToOutline(true);
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout
    public void setConfigurationChangeListener(c cVar) {
    }

    public void setIsSelected(boolean z10) {
        if (this.f3096q != z10) {
            this.f3096q = z10;
            Drawable background = getBackground();
            if (background instanceof l5.c) {
                ((l5.c) background).d(1, z10, z10, false);
            }
        }
    }

    public void setMainLayoutToSetExtraPadding(View view) {
        this.f3101v = view;
    }

    public void setMarginHorizontal(int i7) {
        this.j = i7;
        requestLayout();
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout
    public void setPositionInGroup(int i7) {
        if (i7 > 0) {
            setPadding(i7);
            setCardRadiusStyle(i7);
            c();
        }
    }

    public void setRadius(float f2) {
        this.f3089i = f2;
        c();
        invalidate();
    }

    public COUICardListSelectedItemLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUICardListSelectedItemLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7, 0);
        this.f3086f = getResources().getDimensionPixelOffset(R$dimen.coui_list_card_head_or_tail_padding);
        this.f3087g = new RectF();
        new Paint();
        androidx.appcompat.widget.b bVar = new androidx.appcompat.widget.b(this, 1);
        this.f3088h = new j(this, 4);
        this.f3091l = true;
        this.f3092m = true;
        this.f3097r = false;
        this.f3100u = new float[8];
        setForceDarkAllowed(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICardListSelectedItemLayout, i7, 0);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICardListSelectedItemLayout_listIsTiny, false);
        float dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUICardListSelectedItemLayout_couiCardRadius, x1.j.f(context, R$attr.couiRoundCornerXL));
        if (i.b() == 1 && d.l() > 37) {
            dimensionPixelOffset = getResources().getDimensionPixelSize(com.support.appcompat.R$dimen.coui_round_corner_xl_radius_normal_16_1);
        }
        this.f3089i = dimensionPixelOffset;
        Context context2 = getContext();
        if (!z10) {
            this.j = context2.getResources().getDimensionPixelOffset(R$dimen.coui_preference_card_margin_horizontal);
        } else {
            this.j = context2.getResources().getDimensionPixelOffset(R$dimen.coui_preference_card_margin_horizontal_tiny);
        }
        this.f3098s = x1.j.d(context2, R$attr.couiColorCardBackground);
        this.f3093n = getMinimumHeight();
        this.f3094o = getPaddingTop();
        this.f3095p = getPaddingBottom();
        setBackground(bVar);
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUICardListSelectedItemLayout_couiCardListHorizontalMargin, this.j);
        typedArrayObtainStyledAttributes.recycle();
        if (getId() != -1) {
            try {
                if ("single_card".equals(getContext().getResources().getResourceEntryName(getId()))) {
                    this.f3502c = true;
                }
            } catch (Resources.NotFoundException e10) {
                a.b("COUICardListSelectedItemLayout", e10.getMessage());
            }
        }
    }
}
