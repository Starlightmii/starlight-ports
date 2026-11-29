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
import b5.b;
import com.coui.appcompat.preference.ListSelectedItemLayout;
import com.coui.appcompat.progressbar.j;
import com.oplus.graphics.OplusPathAdapter;
import com.support.appcompat.R$attr;
import com.support.input.R$dimen;
import com.support.input.R$styleable;
import pa.d;
import ra.i;
import v4.c;
import w4.a;

/* JADX INFO: loaded from: classes.dex */
public class COUIInputListSelectedItemLayout extends ListSelectedItemLayout {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f3326v = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3327f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f3328g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f3329h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3330i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Path f3331k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3332l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3333m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f3334n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f3335o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f3336p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3337q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3338r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f3339s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public OplusPathAdapter f3340t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float[] f3341u;

    public COUIInputListSelectedItemLayout(Context context) {
        this(context, null);
    }

    private void setCardRadiusStyle(int i7) {
        if (i7 == 4) {
            this.f3332l = true;
            this.f3333m = true;
        } else if (i7 == 1) {
            this.f3332l = true;
            this.f3333m = false;
        } else if (i7 == 3) {
            this.f3332l = false;
            this.f3333m = true;
        } else {
            this.f3332l = false;
            this.f3333m = false;
        }
    }

    private void setPadding(int i7) {
        int i10 = this.f3327f;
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
        setMinimumHeight(this.f3334n + i10 + i11);
        setPaddingRelative(getPaddingStart(), this.f3335o + i10, getPaddingEnd(), this.f3336p + i11);
    }

    public final void c() {
        this.f3331k.reset();
        RectF rectF = this.f3328g;
        rectF.set(this.j, 0.0f, getWidth() - this.j, getHeight());
        if (i.b() != 1) {
            Path path = this.f3331k;
            float f2 = this.f3330i;
            boolean z10 = this.f3332l;
            boolean z11 = this.f3333m;
            b.b(path, rectF, f2, z10, z10, z11, z11);
            return;
        }
        if (this.f3340t == null) {
            this.f3340t = new OplusPathAdapter(this.f3331k, 1);
        }
        boolean z12 = this.f3332l;
        float f10 = z12 ? this.f3330i : 0.0f;
        float[] fArr = this.f3341u;
        fArr[0] = f10;
        fArr[1] = z12 ? this.f3330i : 0.0f;
        fArr[2] = z12 ? this.f3330i : 0.0f;
        fArr[3] = z12 ? this.f3330i : 0.0f;
        boolean z13 = this.f3333m;
        fArr[4] = z13 ? this.f3330i : 0.0f;
        fArr[5] = z13 ? this.f3330i : 0.0f;
        fArr[6] = z13 ? this.f3330i : 0.0f;
        fArr[7] = z13 ? this.f3330i : 0.0f;
        if (d.l() > 37) {
            this.f3340t.addSmoothRoundRect(rectF, fArr, Path.Direction.CCW, 2.5f);
        } else {
            this.f3340t.addSmoothRoundRect(rectF, fArr, Path.Direction.CCW);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (this.f3338r) {
            c();
            super.draw(canvas);
        } else {
            canvas.save();
            canvas.clipPath(this.f3331k);
            super.draw(canvas);
            canvas.restore();
        }
    }

    public boolean getIsSelected() {
        return this.f3337q;
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout
    public Path getLayoutPath() {
        if (this.f3331k == null) {
            this.f3331k = new Path();
        }
        return this.f3331k;
    }

    public int getMarginHorizontal() {
        return this.j;
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout, android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        c();
        setOutlineProvider(this.f3329h);
        setClipToOutline(true);
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout
    public void setConfigurationChangeListener(c cVar) {
    }

    public void setIsSelected(boolean z10) {
        if (this.f3337q != z10) {
            this.f3337q = z10;
            Drawable background = getBackground();
            if (background instanceof l5.c) {
                ((l5.c) background).d(1, z10, z10, false);
            }
        }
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
        this.f3330i = f2;
        c();
        invalidate();
    }

    public COUIInputListSelectedItemLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIInputListSelectedItemLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7, 0);
        this.f3327f = getResources().getDimensionPixelOffset(R$dimen.coui_list_input_head_or_tail_padding);
        this.f3328g = new RectF();
        new Paint();
        androidx.appcompat.widget.b bVar = new androidx.appcompat.widget.b(this, 2);
        this.f3329h = new j(this, 7);
        this.f3332l = true;
        this.f3333m = true;
        this.f3338r = false;
        this.f3341u = new float[8];
        setForceDarkAllowed(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIInputListSelectedItemLayout, i7, 0);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIInputListSelectedItemLayout_listIsTiny, false);
        float dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIInputListSelectedItemLayout_couiInputRadius, x1.j.f(context, R$attr.couiRoundCornerXL));
        if (i.b() == 1 && d.l() > 37) {
            dimensionPixelOffset = getResources().getDimensionPixelSize(com.support.appcompat.R$dimen.coui_round_corner_xl_radius_normal_16_1);
        }
        this.f3330i = dimensionPixelOffset;
        Context context2 = getContext();
        if (!z10) {
            this.j = context2.getResources().getDimensionPixelOffset(R$dimen.coui_preference_input_margin_horizontal);
        } else {
            this.j = context2.getResources().getDimensionPixelOffset(R$dimen.coui_preference_input_margin_horizontal_tiny);
        }
        this.f3339s = x1.j.d(context2, R$attr.couiColorCardBackground);
        this.f3334n = getMinimumHeight();
        this.f3335o = getPaddingTop();
        this.f3336p = getPaddingBottom();
        setBackground(bVar);
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIInputListSelectedItemLayout_couiInputListHorizontalMargin, this.j);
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
