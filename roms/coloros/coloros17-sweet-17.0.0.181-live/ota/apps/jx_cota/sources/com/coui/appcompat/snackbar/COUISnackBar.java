package com.coui.appcompat.snackbar;

import a8.m;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import c8.b;
import com.coui.appcompat.progressbar.l;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.support.appcompat.R$attr;
import com.support.snackbar.R$color;
import com.support.snackbar.R$dimen;
import com.support.snackbar.R$id;
import com.support.snackbar.R$layout;
import com.support.snackbar.R$styleable;
import i5.d;
import i5.e;
import i5.g;
import v5.f;
import w4.a;
import x1.j;
import y3.h;
import y3.i;

/* JADX INFO: loaded from: classes.dex */
public class COUISnackBar extends RelativeLayout {
    public static final /* synthetic */ int D = 0;
    public int A;
    public int B;
    public final l C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3916c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ViewGroup f3919g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ViewGroup f3920h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f3921i;
    public TextView j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageView f3922k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f3923l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3924m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3925n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3926o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3927p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f3928q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public m f3929r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Rect f3930s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ResponsiveUIModel f3931t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3932u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f3933v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f3934w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public h f3935x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f3936y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f3937z;

    public COUISnackBar(Context context) {
        super(context);
        getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_max_width);
        getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_child_margin_vertical);
        this.f3914a = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_child_margin_horizontal_start);
        getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_vertical);
        this.f3915b = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_context_margin_start_with_icon);
        this.f3916c = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_icon_width);
        this.d = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_top_horizontal);
        this.f3917e = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_top_horizontal_tiny);
        getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_horizontal_start);
        this.f3918f = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_horizontal_end);
        this.f3925n = false;
        this.f3930s = new Rect();
        this.f3931t = new ResponsiveUIModel(getContext(), 0, 0);
        this.f3932u = true;
        this.f3933v = true;
        this.f3936y = 0.0f;
        this.f3937z = -1;
        this.C = new l(this, 1);
        f(context, null);
    }

    public static int e(View view) {
        if (view == null) {
            return 0;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    private int getContainerWidth() {
        int paddingRight = this.f3920h.getPaddingRight() + this.f3920h.getPaddingLeft() + this.f3926o;
        if (this.j.getVisibility() == 0) {
            paddingRight += this.j.getMeasuredWidth() + this.f3918f;
        }
        return this.f3922k.getDrawable() != null ? this.f3916c + this.f3915b + paddingRight : paddingRight;
    }

    private int getMaxWidth() {
        Rect rect = this.f3930s;
        getWindowVisibleDisplayFrame(rect);
        int iMax = Math.max(0, rect.width());
        int iMax2 = Math.max(0, rect.height());
        ResponsiveUIModel responsiveUIModel = this.f3931t;
        responsiveUIModel.rebuild(iMax, iMax2).chooseMargin(MarginType.MARGIN_SMALL);
        return responsiveUIModel.calculateGridWidth(6);
    }

    private void setActionText(String str) {
        this.j.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSnackBarProgress(float f2) {
        float f10;
        this.f3936y = f2;
        float f11 = f2 / 10000.0f;
        float f12 = 0.8f;
        float f13 = 0.0f;
        float f14 = 1.0f;
        if (this.f3934w) {
            f10 = 1.0f;
        } else {
            f10 = 0.0f;
            f13 = 1.0f;
            f14 = 0.8f;
            f12 = 1.0f;
        }
        this.f3920h.setScaleX(f.g(f12, f14, f11));
        this.f3920h.setScaleY(f.g(f12, f14, f11));
        this.f3920h.setAlpha(f.g(f13, f10, f11));
    }

    private void setTinyParams(TextView textView) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
        Resources resources = getResources();
        int i7 = R$dimen.coui_snack_bar_action_margin_bottom_single_lines_tiny;
        marginLayoutParams.topMargin = resources.getDimensionPixelSize(i7);
        marginLayoutParams.bottomMargin = getResources().getDimensionPixelSize(i7);
        textView.setLayoutParams(marginLayoutParams);
        textView.setPadding(textView.getPaddingStart(), 0, textView.getPaddingEnd(), 0);
    }

    public final void b(View view, int i7) {
        if (view == null || e(view) == i7) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        int measuredHeight = (i7 - view.getMeasuredHeight()) / 2;
        if (this.f3937z != 0) {
            view.offsetTopAndBottom(measuredHeight - layoutParams.topMargin);
        }
        layoutParams.topMargin = measuredHeight;
        layoutParams.bottomMargin = measuredHeight;
    }

    public final void c(boolean z10) {
        this.f3934w = z10;
        this.f3935x = new h(Float.valueOf(this.f3936y), this.C);
        i iVar = new i();
        iVar.a(0.0f);
        if (z10) {
            iVar.b(0.3f);
        } else {
            iVar.b(0.25f);
        }
        h hVar = this.f3935x;
        hVar.f10778y = iVar;
        hVar.a(new d(this, z10));
        this.f3935x.j(0.0f);
        this.f3935x.k(10000.0f);
    }

    public final void d() {
        h hVar = this.f3935x;
        if (hVar != null && hVar.f10770h && !this.f3934w) {
            a.a("COUISnackBar", "is in dismissing");
            return;
        }
        m mVar = this.f3929r;
        if (mVar != null) {
            removeCallbacks(mVar);
        }
        c(false);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0097 A[Catch: all -> 0x00a8, Exception -> 0x00ac, TryCatch #0 {Exception -> 0x00ac, blocks: (B:19:0x008f, B:21:0x0097, B:26:0x00ae), top: B:34:0x008f, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:6:0x004c  */
    public void f(Context context, AttributeSet attributeSet) {
        boolean z10;
        TypedArray typedArrayObtainStyledAttributes;
        int i7;
        View viewInflate = View.inflate(context, R$layout.coui_snack_bar_item, this);
        this.f3923l = viewInflate;
        this.f3920h = (ViewGroup) viewInflate.findViewById(R$id.snack_bar);
        this.f3921i = (TextView) this.f3923l.findViewById(R$id.tv_snack_bar_content);
        this.j = (TextView) this.f3923l.findViewById(R$id.tv_snack_bar_action);
        this.f3922k = (ImageView) this.f3923l.findViewById(R$id.iv_snack_bar_icon);
        Context context2 = getContext();
        try {
            try {
                try {
                    if (context2.getDisplay().getDisplayId() == 1) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } catch (UnsupportedOperationException e10) {
                    Log.w("COUISnackBar", e10.toString());
                    if (ra.i.d(context2) || Settings.Global.getInt(context2.getContentResolver(), "oplus_system_folding_mode", 0) != 0) {
                        z10 = false;
                    }
                    this.f3924m = z10;
                    new ViewGroup.MarginLayoutParams(context, attributeSet);
                    setVisibility(8);
                    this.f3929r = new m(10, this);
                    typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISnackBar, 0, 0);
                    i7 = R$styleable.COUISnackBar_defaultSnackBarContentText;
                    if (typedArrayObtainStyledAttributes.getString(i7) != null) {
                        setContentText(typedArrayObtainStyledAttributes.getString(i7));
                        setDuration(typedArrayObtainStyledAttributes.getInt(R$styleable.COUISnackBar_snackBarDisappearTime, 0));
                    }
                    setIconDrawable(typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISnackBar_couiSnackBarIcon));
                    typedArrayObtainStyledAttributes.recycle();
                    ra.i.j();
                    this.f3920h.setOutlineProvider(new i5.f(this, j.f(context, R$attr.couiRoundCornerL), j.f(context, R$attr.couiRoundCornerLRadius), j.g(context, R$attr.couiRoundCornerLWeight), j.f(context, R$attr.couiRoundCornerXXL)));
                    this.f3920h.setClipToOutline(true);
                    ViewGroup viewGroup = this.f3920h;
                    int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_snack_bar_shadow_size);
                    context.getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.support_shadow_size_level_one);
                    f.j(viewGroup, 2, dimensionPixelOffset, getContext().getResources().getColor(R$color.coui_snack_bar_background_shadow_color), 1.0f);
                    Resources resources = getResources();
                    int i10 = com.support.grid.R$dimen.grid_guide_column_card_margin_start;
                    this.A = resources.getDimensionPixelOffset(i10) - this.f3920h.getPaddingStart();
                    this.B = getResources().getDimensionPixelOffset(i10) - this.f3920h.getPaddingEnd();
                    return;
                } catch (RuntimeException e11) {
                    Log.w("COUISnackBar", e11.toString());
                    if (ra.i.d(context2)) {
                    }
                    z10 = false;
                    this.f3924m = z10;
                    new ViewGroup.MarginLayoutParams(context, attributeSet);
                    setVisibility(8);
                    this.f3929r = new m(10, this);
                    typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISnackBar, 0, 0);
                    i7 = R$styleable.COUISnackBar_defaultSnackBarContentText;
                    if (typedArrayObtainStyledAttributes.getString(i7) != null) {
                        setContentText(typedArrayObtainStyledAttributes.getString(i7));
                        setDuration(typedArrayObtainStyledAttributes.getInt(R$styleable.COUISnackBar_snackBarDisappearTime, 0));
                    }
                    setIconDrawable(typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISnackBar_couiSnackBarIcon));
                    typedArrayObtainStyledAttributes.recycle();
                    ra.i.j();
                    this.f3920h.setOutlineProvider(new i5.f(this, j.f(context, R$attr.couiRoundCornerL), j.f(context, R$attr.couiRoundCornerLRadius), j.g(context, R$attr.couiRoundCornerLWeight), j.f(context, R$attr.couiRoundCornerXXL)));
                    this.f3920h.setClipToOutline(true);
                    ViewGroup viewGroup2 = this.f3920h;
                    int dimensionPixelOffset2 = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_snack_bar_shadow_size);
                    context.getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.support_shadow_size_level_one);
                    f.j(viewGroup2, 2, dimensionPixelOffset2, getContext().getResources().getColor(R$color.coui_snack_bar_background_shadow_color), 1.0f);
                    Resources resources2 = getResources();
                    int i11 = com.support.grid.R$dimen.grid_guide_column_card_margin_start;
                    this.A = resources2.getDimensionPixelOffset(i11) - this.f3920h.getPaddingStart();
                    this.B = getResources().getDimensionPixelOffset(i11) - this.f3920h.getPaddingEnd();
                    return;
                }
                i7 = R$styleable.COUISnackBar_defaultSnackBarContentText;
                if (typedArrayObtainStyledAttributes.getString(i7) != null) {
                    setContentText(typedArrayObtainStyledAttributes.getString(i7));
                    setDuration(typedArrayObtainStyledAttributes.getInt(R$styleable.COUISnackBar_snackBarDisappearTime, 0));
                }
                setIconDrawable(typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISnackBar_couiSnackBarIcon));
            } catch (Exception e12) {
                Log.e("COUISnackBar", "Failure setting COUISnackBar " + e12.getMessage());
            }
            typedArrayObtainStyledAttributes.recycle();
            ra.i.j();
            this.f3920h.setOutlineProvider(new i5.f(this, j.f(context, R$attr.couiRoundCornerL), j.f(context, R$attr.couiRoundCornerLRadius), j.g(context, R$attr.couiRoundCornerLWeight), j.f(context, R$attr.couiRoundCornerXXL)));
            this.f3920h.setClipToOutline(true);
            ViewGroup viewGroup3 = this.f3920h;
            int dimensionPixelOffset3 = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_snack_bar_shadow_size);
            context.getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.support_shadow_size_level_one);
            f.j(viewGroup3, 2, dimensionPixelOffset3, getContext().getResources().getColor(R$color.coui_snack_bar_background_shadow_color), 1.0f);
            Resources resources3 = getResources();
            int i12 = com.support.grid.R$dimen.grid_guide_column_card_margin_start;
            this.A = resources3.getDimensionPixelOffset(i12) - this.f3920h.getPaddingStart();
            this.B = getResources().getDimensionPixelOffset(i12) - this.f3920h.getPaddingEnd();
            return;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
        this.f3924m = z10;
        new ViewGroup.MarginLayoutParams(context, attributeSet);
        setVisibility(8);
        this.f3929r = new m(10, this);
        typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISnackBar, 0, 0);
    }

    public final void g(String str, b bVar) {
        if (!TextUtils.isEmpty(str)) {
            this.j.setVisibility(0);
            setActionText(str);
            j.n(this.j);
            this.j.setOnClickListener(new e(this, bVar));
            return;
        }
        this.j.setVisibility(8);
        this.j.setOnClickListener(null);
        m mVar = this.f3929r;
        if (mVar != null) {
            removeCallbacks(mVar);
        }
    }

    public String getActionText() {
        return String.valueOf(this.j.getText());
    }

    public TextView getActionView() {
        return this.j;
    }

    public String getContentText() {
        return String.valueOf(this.f3921i.getText());
    }

    public TextView getContentView() {
        return this.f3921i;
    }

    public int getDuration() {
        return this.f3927p;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f3929r);
        this.f3919g = null;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        Resources resources;
        int i13;
        super.onLayout(z10, i7, i10, i11, i12);
        if (z10 && this.f3933v) {
            if (!(this.f3921i.getLineCount() > 1 || (getContainerWidth() > this.f3920h.getMeasuredWidth()))) {
                this.f3932u = true;
                int iMax = Math.max(e(this.f3921i), e(this.j));
                if (this.f3924m) {
                    setTinyParams(this.f3921i);
                    setTinyParams(this.j);
                } else {
                    if (this.f3922k.getDrawable() != null) {
                        iMax = Math.max(e(this.f3922k), iMax);
                        b(this.f3922k, iMax);
                    }
                    b(this.f3921i, iMax);
                    b(this.j, iMax);
                }
                this.f3937z = 0;
                return;
            }
            this.f3932u = false;
            int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_child_margin_vertical_multi_lines);
            if (this.f3922k.getDrawable() != null) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f3922k.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f3921i.getLayoutParams();
                int measuredHeight = this.f3921i.getMeasuredHeight();
                int measuredHeight2 = this.f3922k.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    layoutParams.topMargin = dimensionPixelSize;
                    marginLayoutParams.topMargin = ((measuredHeight2 - measuredHeight) / 2) + dimensionPixelSize;
                } else {
                    marginLayoutParams.topMargin = dimensionPixelSize;
                    layoutParams.topMargin = ((measuredHeight - measuredHeight2) / 2) + dimensionPixelSize;
                }
                this.f3921i.setLayoutParams(marginLayoutParams);
            } else {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f3921i.getLayoutParams();
                marginLayoutParams2.topMargin = dimensionPixelSize;
                this.f3921i.setLayoutParams(marginLayoutParams2);
            }
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.j.getLayoutParams();
            layoutParams2.topMargin = this.f3921i.getMeasuredHeight() + dimensionPixelSize + (this.f3924m ? this.f3917e : this.d);
            if (this.f3924m) {
                resources = getResources();
                i13 = R$dimen.coui_snack_bar_action_margin_bottom_multi_lines_tiny;
            } else {
                resources = getResources();
                i13 = R$dimen.coui_snack_bar_action_margin_bottom_multi_lines;
            }
            layoutParams2.bottomMargin = resources.getDimensionPixelSize(i13);
            this.j.setLayoutParams(layoutParams2);
            if (this.f3924m) {
                int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_padding_tiny);
                TextView textView = this.j;
                textView.setPadding(textView.getPaddingLeft(), dimensionPixelSize2, this.j.getPaddingRight(), dimensionPixelSize2);
            }
            this.f3937z = 1;
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        int i11;
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        this.f3926o = ((int) this.f3921i.getPaint().measureText(this.f3928q)) + (this.f3914a << 1);
        int paddingRight = this.f3920h.getPaddingRight() + this.f3920h.getPaddingLeft() + getMaxWidth();
        if (paddingRight > size) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f3920h.getLayoutParams();
            layoutParams.setMarginStart(this.A);
            layoutParams.setMarginEnd(this.B);
            this.f3920h.setLayoutParams(layoutParams);
            i11 = (size - this.A) - this.B;
        } else {
            i11 = (paddingRight <= 0 || mode == 0) ? size : paddingRight;
        }
        boolean z10 = getContainerWidth() > i11;
        if (this.f3921i.getLineCount() <= 1 && !z10 && this.f3937z == 1) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f3922k.getLayoutParams();
            Resources resources = getResources();
            int i12 = R$dimen.coui_snack_bar_icon_margin_top_horizontal;
            layoutParams2.topMargin = resources.getDimensionPixelSize(i12);
            layoutParams2.bottomMargin = getResources().getDimensionPixelSize(i12);
            this.f3922k.setLayoutParams(layoutParams2);
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.f3921i.getLayoutParams();
            Resources resources2 = getResources();
            int i13 = R$dimen.coui_snack_bar_child_margin_vertical;
            layoutParams3.topMargin = resources2.getDimensionPixelSize(i13);
            layoutParams3.bottomMargin = getResources().getDimensionPixelSize(i13);
            this.f3921i.setLayoutParams(layoutParams3);
            RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.j.getLayoutParams();
            Resources resources3 = getResources();
            int i14 = R$dimen.coui_snack_bar_action_margin_vertical;
            layoutParams4.topMargin = resources3.getDimensionPixelSize(i14);
            layoutParams4.bottomMargin = getResources().getDimensionPixelSize(i14);
            this.j.setLayoutParams(layoutParams4);
        }
        if (paddingRight > 0 && mode != 0) {
            i7 = View.MeasureSpec.makeMeasureSpec(Math.min(paddingRight, size), mode);
        }
        if (this.f3924m) {
            RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) this.f3920h.getLayoutParams();
            Resources resources4 = getResources();
            int i15 = R$dimen.coui_snack_bar_layout_margin_tiny;
            layoutParams5.setMarginStart(resources4.getDimensionPixelOffset(i15));
            layoutParams5.setMarginEnd(getResources().getDimensionPixelOffset(i15));
            this.f3920h.setLayoutParams(layoutParams5);
        }
        super.onMeasure(i7, i10);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0010  */
    /* JADX WARN: Code duplicated, block: B:16:0x002a  */
    /* JADX WARN: Code duplicated, block: B:18:0x002e  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        m mVar;
        int action = motionEvent.getAction();
        if (action == 0) {
            mVar = this.f3929r;
            if (mVar != null) {
                removeCallbacks(mVar);
            }
        } else if (action == 1) {
            if (this.f3929r != null && getDuration() != 0) {
                removeCallbacks(this.f3929r);
                postDelayed(this.f3929r, getDuration());
                return true;
            }
        } else if (action == 2) {
            mVar = this.f3929r;
            if (mVar != null) {
                removeCallbacks(mVar);
            }
        } else if (action == 3) {
            if (this.f3929r != null) {
                removeCallbacks(this.f3929r);
                postDelayed(this.f3929r, getDuration());
                return true;
            }
        }
        return true;
    }

    public void setContentText(int i7) {
        setContentText(getResources().getString(i7));
    }

    public void setDismissWithoutAnimate(boolean z10) {
        this.f3925n = z10;
    }

    public void setDuration(int i7) {
        this.f3927p = i7;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        m mVar;
        super.setEnabled(z10);
        this.j.setEnabled(z10);
        this.f3921i.setEnabled(z10);
        this.f3922k.setEnabled(z10);
        if (getDuration() == 0 || (mVar = this.f3929r) == null) {
            return;
        }
        removeCallbacks(mVar);
        postDelayed(this.f3929r, getDuration());
    }

    @Deprecated
    public void setIconDrawable(int i7) {
        setIconDrawable(getResources().getDrawable(i7, getContext().getTheme()));
    }

    public void setOnStatusChangeListener(g gVar) {
    }

    public void setParent(ViewGroup viewGroup) {
        this.f3919g = viewGroup;
    }

    public void setContentText(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f3921i.setText(str);
            this.f3928q = str;
            return;
        }
        this.f3921i.setVisibility(8);
        m mVar = this.f3929r;
        if (mVar != null) {
            removeCallbacks(mVar);
        }
    }

    @Deprecated
    public void setIconDrawable(Drawable drawable) {
        if (drawable == null) {
            this.f3922k.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) this.f3921i.getLayoutParams()).setMarginStart(getContext().getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_child_margin_horizontal_no_icon_start));
        } else {
            this.f3922k.setVisibility(0);
            this.f3922k.setImageDrawable(drawable);
            ((ViewGroup.MarginLayoutParams) this.f3921i.getLayoutParams()).setMarginStart(this.f3914a);
        }
    }

    public COUISnackBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_max_width);
        getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_child_margin_vertical);
        this.f3914a = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_child_margin_horizontal_start);
        getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_vertical);
        this.f3915b = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_context_margin_start_with_icon);
        this.f3916c = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_icon_width);
        this.d = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_top_horizontal);
        this.f3917e = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_top_horizontal_tiny);
        getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_horizontal_start);
        this.f3918f = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_horizontal_end);
        this.f3925n = false;
        this.f3930s = new Rect();
        this.f3931t = new ResponsiveUIModel(getContext(), 0, 0);
        this.f3932u = true;
        this.f3933v = true;
        this.f3936y = 0.0f;
        this.f3937z = -1;
        this.C = new l(this, 1);
        f(context, attributeSet);
    }
}
