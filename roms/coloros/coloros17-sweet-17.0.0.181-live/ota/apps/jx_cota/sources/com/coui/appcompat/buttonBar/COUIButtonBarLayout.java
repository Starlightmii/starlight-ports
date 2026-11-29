package com.coui.appcompat.buttonBar;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BlendMode;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.LinearLayout;
import com.coui.appcompat.button.COUIButton;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$color;
import com.support.dialog.R$dimen;
import com.support.dialog.R$id;
import com.support.dialog.R$styleable;
import h4.c;
import h4.h;
import v5.f;
import x1.d;
import x1.j;

/* JADX INFO: loaded from: classes.dex */
public class COUIButtonBarLayout extends LinearLayout {
    public int A;
    public final int B;
    public boolean C;
    public final int D;
    public final int E;
    public final int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public COUIButton f3062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public COUIButton f3063c;
    public COUIButton d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f3064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f3065f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f3066g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f3067h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3068i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f3069k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3070l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f3071m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f3072n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f3073o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f3074p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f3075q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f3076r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3077s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3078t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f3079u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f3080v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f3081w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f3082x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f3083y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f3084z;

    public COUIButtonBarLayout(Context context) {
        super(context, null);
        this.f3078t = true;
        this.A = -1;
        this.C = true;
    }

    public static int d(Button button) {
        if (button == null || button.getVisibility() != 0) {
            return 0;
        }
        return (int) (button.isAllCaps() ? button.getPaint().measureText(button.getText().toString().toUpperCase()) : button.getPaint().measureText(button.getText().toString()));
    }

    public static boolean e(View view) {
        return view != null && view.getVisibility() == 0;
    }

    private void setButHorizontal(COUIButton cOUIButton) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ((LinearLayout) cOUIButton.getParent()).getLayoutParams();
        layoutParams.weight = 1.0f;
        layoutParams.width = 0;
        if (this.A != -1) {
            layoutParams.height = -2;
        } else {
            layoutParams.height = -1;
        }
        layoutParams.gravity = 16;
        ((LinearLayout) cOUIButton.getParent()).setLayoutParams(layoutParams);
        int i7 = this.f3068i;
        int i10 = this.f3070l;
        int i11 = this.f3071m;
        if (this.A != -1) {
            i7 = this.j;
            i10 = this.f3069k;
            i11 = i10;
        }
        cOUIButton.setMinimumHeight(this.f3075q);
        cOUIButton.setPaddingRelative(i7, i10, i7, i11);
    }

    public final h a(COUIButton cOUIButton) {
        boolean z10 = cOUIButton.getId() == this.A;
        boolean zV = d.v(getContext());
        h hVar = new h();
        if (z10) {
            hVar.f6202a = BlendMode.SRC_OVER;
            hVar.f6203b = 1.0f;
            hVar.f6204c = TypedValue.applyDimension(1, 1.0f, getContext().getResources().getDisplayMetrics());
            hVar.d = 1.0f;
            hVar.f6205e = 1.0f;
            hVar.f6206f = 1.0f;
            return hVar;
        }
        hVar.f6202a = BlendMode.SRC_OVER;
        hVar.f6203b = 1.0f;
        hVar.f6204c = zV ? TypedValue.applyDimension(1, 0.3f, getContext().getResources().getDisplayMetrics()) : TypedValue.applyDimension(1, 1.0f, getContext().getResources().getDisplayMetrics());
        hVar.d = zV ? 0.2f : 1.0f;
        hVar.f6205e = 1.0f;
        hVar.f6206f = 1.0f;
        return hVar;
    }

    public final void b(COUIButton cOUIButton) {
        if (e(cOUIButton)) {
            if (cOUIButton.getId() == this.A) {
                if (cOUIButton.getDrawableColor() == j.d(this.f3061a, R$attr.couiColorContainer8)) {
                    cOUIButton.setDrawableColor(j.e(getContext(), R$attr.couiColorLabelTheme, 0));
                }
                cOUIButton.setTextColor(d.q(this.f3061a, R$color.coui_btn_default_text_color));
                cOUIButton.setAnimType(1);
                cOUIButton.setScaleEnable(true);
                cOUIButton.setAnimEnable(true);
                cOUIButton.setDisabledColor(j.d(getContext(), R$attr.couiColorDisable));
            }
            cOUIButton.setDrawableRadius(-1);
        }
    }

    public final void c(boolean z10, COUIButton cOUIButton) {
        boolean zV = d.v(getContext());
        if (z10) {
            if (cOUIButton.getId() != this.A) {
                cOUIButton.setDrawableColor(Color.argb(zV ? 51 : 204, Color.red(-1), Color.green(-1), Color.blue(-1)));
            } else {
                int iE = j.e(getContext(), R$attr.couiColorLabelTheme, 0);
                cOUIButton.setDrawableColor(Color.argb(zV ? 255 : 190, Color.red(iE), Color.green(iE), Color.blue(iE)));
            }
        }
    }

    public final boolean f(COUIButton cOUIButton) {
        int measuredWidth;
        return e(cOUIButton) && !TextUtils.isEmpty(cOUIButton.getText()) && (measuredWidth = (((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - (this.D * 2)) - (this.j * 2)) > 0 && d(cOUIButton) > measuredWidth;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean, int] */
    public int getButtonCount() {
        ?? E = e(this.f3062b);
        int i7 = E;
        if (e(this.f3063c)) {
            i7 = E + 1;
        }
        return e(this.d) ? i7 + 1 : i7;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f3064e == null || this.f3065f == null || this.f3066g == null || this.f3067h == null) {
            View view = (View) getParent().getParent();
            this.f3064e = view;
            this.f3065f = view.findViewById(R$id.topPanel);
            this.f3066g = this.f3064e.findViewById(R$id.contentPanel);
            this.f3067h = this.f3064e.findViewById(R$id.customPanel);
        }
        COUIButton cOUIButton = this.f3062b;
        if (e(cOUIButton)) {
            ((ViewGroup) cOUIButton.getParent()).setVisibility(0);
        }
        COUIButton cOUIButton2 = this.d;
        if (e(cOUIButton2)) {
            ((ViewGroup) cOUIButton2.getParent()).setVisibility(0);
        }
        COUIButton cOUIButton3 = this.f3063c;
        if (e(cOUIButton3)) {
            ((ViewGroup) cOUIButton3.getParent()).setVisibility(0);
        }
        if (this.A != -1) {
            b(this.f3062b);
            b(this.f3063c);
            b(this.d);
        }
        COUIButton cOUIButton4 = this.f3062b;
        if (cOUIButton4 != null && cOUIButton4.getVisibility() == 0) {
            f.l(cOUIButton4, 100, 100, 100, 100);
            for (ViewParent parent = cOUIButton4.getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof View) {
                    f.l((View) parent, 100, 100, 100, 100);
                }
            }
        }
        COUIButton cOUIButton5 = this.f3063c;
        if (cOUIButton5 != null && cOUIButton5.getVisibility() == 0) {
            f.l(cOUIButton5, 100, 100, 100, 100);
            for (ViewParent parent2 = cOUIButton5.getParent(); parent2 != null; parent2 = parent2.getParent()) {
                if (parent2 instanceof View) {
                    f.l((View) parent2, 100, 100, 100, 100);
                }
            }
        }
        COUIButton cOUIButton6 = this.d;
        if (cOUIButton6 == null || cOUIButton6.getVisibility() != 0) {
            return;
        }
        f.l(cOUIButton6, 100, 100, 100, 100);
        for (ViewParent parent3 = cOUIButton6.getParent(); parent3 != null; parent3 = parent3.getParent()) {
            if (parent3 instanceof View) {
                f.l((View) parent3, 100, 100, 100, 100);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        COUIButton cOUIButton = this.f3062b;
        if (cOUIButton != null && cOUIButton != null) {
            f.l(cOUIButton, 0, 0, 0, 0);
            for (ViewParent parent = cOUIButton.getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof View) {
                    f.l((View) parent, 0, 0, 0, 0);
                }
            }
        }
        COUIButton cOUIButton2 = this.f3063c;
        if (cOUIButton2 != null && cOUIButton2 != null) {
            f.l(cOUIButton2, 0, 0, 0, 0);
            for (ViewParent parent2 = cOUIButton2.getParent(); parent2 != null; parent2 = parent2.getParent()) {
                if (parent2 instanceof View) {
                    f.l((View) parent2, 0, 0, 0, 0);
                }
            }
        }
        COUIButton cOUIButton3 = this.d;
        if (cOUIButton3 != null && cOUIButton3 != null) {
            f.l(cOUIButton3, 0, 0, 0, 0);
            for (ViewParent parent3 = cOUIButton3.getParent(); parent3 != null; parent3 = parent3.getParent()) {
                if (parent3 instanceof View) {
                    f.l((View) parent3, 0, 0, 0, 0);
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        if (this.f3062b == null || this.f3063c == null || this.d == null) {
            this.f3062b = (COUIButton) findViewById(R.id.button1);
            this.f3063c = (COUIButton) findViewById(R.id.button2);
            this.d = (COUIButton) findViewById(R.id.button3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0047  */
    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        boolean z10;
        COUIButton cOUIButton;
        int i11;
        View view;
        View view2;
        View view3;
        int i12;
        int i13;
        super.onMeasure(i7, i10);
        if (this.f3078t) {
            int iMin = Math.min(this.f3084z, getMeasuredWidth());
            int buttonCount = getButtonCount();
            if (buttonCount != 0) {
                int i14 = ((iMin - ((buttonCount - 1) * this.f3072n)) / buttonCount) - (this.f3068i * 2);
                int iD = d(this.f3062b);
                int iD2 = d(this.f3063c);
                int iD3 = d(this.d);
                if (iD <= i14 && iD2 <= i14 && iD3 <= i14) {
                    if (getButtonCount() != 2) {
                        z10 = false;
                    }
                }
            } else if (getButtonCount() != 2) {
                z10 = false;
            }
            z10 = true;
        } else {
            z10 = false;
        }
        COUIButton cOUIButton2 = null;
        if (!z10) {
            setOrientation(0);
            setGravity(16);
            setButHorizontal(this.d);
            setButHorizontal(this.f3062b);
            setButHorizontal(this.f3063c);
            COUIButton cOUIButton3 = this.f3063c;
            cOUIButton3.setPaddingRelative(cOUIButton3.getPaddingStart(), this.f3082x, cOUIButton3.getPaddingEnd(), cOUIButton3.getPaddingBottom());
            COUIButton cOUIButton4 = this.f3063c;
            cOUIButton4.setPaddingRelative(cOUIButton4.getPaddingStart(), cOUIButton4.getPaddingTop(), cOUIButton4.getPaddingEnd(), this.f3083y);
            COUIButton cOUIButton5 = this.f3062b;
            cOUIButton5.setPaddingRelative(cOUIButton5.getPaddingStart(), this.f3082x, cOUIButton5.getPaddingEnd(), cOUIButton5.getPaddingBottom());
            COUIButton cOUIButton6 = this.f3062b;
            cOUIButton6.setPaddingRelative(cOUIButton6.getPaddingStart(), cOUIButton6.getPaddingTop(), cOUIButton6.getPaddingEnd(), this.f3083y);
            COUIButton cOUIButton7 = this.d;
            cOUIButton7.setPaddingRelative(cOUIButton7.getPaddingStart(), this.f3082x, cOUIButton7.getPaddingEnd(), cOUIButton7.getPaddingBottom());
            COUIButton cOUIButton8 = this.d;
            cOUIButton8.setPaddingRelative(cOUIButton8.getPaddingStart(), cOUIButton8.getPaddingTop(), cOUIButton8.getPaddingEnd(), this.f3083y);
            if (getButtonCount() == 2) {
                if (e(this.f3063c) && e(this.f3062b)) {
                    cOUIButton2 = this.f3063c;
                    cOUIButton = this.f3062b;
                } else if (e(this.d) && e(this.f3062b)) {
                    cOUIButton2 = this.d;
                    cOUIButton = this.f3062b;
                } else if (e(this.f3063c) && e(this.d)) {
                    cOUIButton2 = this.f3063c;
                    cOUIButton = this.d;
                } else {
                    cOUIButton = null;
                }
                if (cOUIButton2 != null && cOUIButton != null) {
                    View view4 = (View) cOUIButton2.getParent();
                    if (view4 != null) {
                        int i15 = this.D;
                        int i16 = this.E;
                        view4.setPadding(i15, i16, i16, this.F);
                    }
                    View view5 = (View) cOUIButton.getParent();
                    if (view5 != null) {
                        int i17 = this.E;
                        view5.setPadding(i17, i17, this.D, this.F);
                    }
                }
            }
            super.onMeasure(i7, i10);
            return;
        }
        setOrientation(1);
        setMinimumHeight(0);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ((View) this.d.getParent()).getLayoutParams();
        layoutParams.weight = 1.0f;
        layoutParams.width = -1;
        layoutParams.height = -2;
        int i18 = (e(this.f3063c) || e(this.f3062b)) ? this.f3073o : this.f3074p;
        if (f(this.d)) {
            i18 = this.f3076r;
        }
        this.d.setMinimumHeight(i18);
        ((View) this.d.getParent()).setLayoutParams(layoutParams);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) ((View) this.f3062b.getParent()).getLayoutParams();
        layoutParams2.weight = 1.0f;
        layoutParams2.width = -1;
        layoutParams2.height = -2;
        if (f(this.f3062b)) {
            i11 = this.f3076r;
        } else {
            i11 = e(this.f3063c) ? this.f3073o : this.f3074p;
        }
        this.f3062b.setMinimumHeight(i11);
        ((View) this.f3062b.getParent()).setLayoutParams(layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ((View) this.f3063c.getParent()).getLayoutParams();
        layoutParams3.weight = 1.0f;
        layoutParams3.width = -1;
        layoutParams3.height = -2;
        this.f3063c.setMinimumHeight(f(this.f3063c) ? this.f3076r : this.f3074p);
        ((View) this.f3063c.getParent()).setLayoutParams(layoutParams3);
        if (e(this.f3063c)) {
            if (getButtonCount() > 1) {
                i12 = this.f3079u;
                if (!e(this.f3062b) && !e(this.d) && !e(this.f3065f) && !e(this.f3066g) && !e(this.f3067h)) {
                    i12 += this.f3080v;
                }
                i13 = this.f3079u + this.f3081w;
            } else {
                i12 = this.f3082x;
                i13 = this.f3083y;
                this.f3063c.setMinimumHeight(this.f3075q);
            }
            COUIButton cOUIButton9 = this.f3063c;
            cOUIButton9.setPaddingRelative(cOUIButton9.getPaddingStart(), i12, this.f3063c.getPaddingEnd(), i13);
        }
        if (e(this.f3062b)) {
            int i19 = this.f3079u;
            int i20 = (e(this.d) || e(this.f3065f) || e(this.f3066g) || e(this.f3067h)) ? i19 : this.f3080v + i19;
            if (!e(this.f3063c)) {
                i19 += this.f3081w;
            }
            COUIButton cOUIButton10 = this.f3062b;
            cOUIButton10.setPaddingRelative(cOUIButton10.getPaddingStart(), i20, this.f3062b.getPaddingEnd(), i19);
        }
        if (e(this.d)) {
            int i21 = this.f3079u;
            int i22 = (e(this.f3065f) || e(this.f3066g) || e(this.f3067h)) ? i21 : this.f3080v + i21;
            if (!e(this.f3063c) && !e(this.f3062b)) {
                i21 += this.f3081w;
            }
            COUIButton cOUIButton11 = this.d;
            cOUIButton11.setPaddingRelative(cOUIButton11.getPaddingStart(), i22, this.d.getPaddingEnd(), i21);
        }
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), this.f3077s);
        boolean z11 = getButtonCount() == 1;
        if (e(this.f3063c)) {
            cOUIButton2 = this.f3063c;
        } else if (e(this.f3062b)) {
            cOUIButton2 = this.f3062b;
        } else if (e(this.d)) {
            cOUIButton2 = this.d;
        }
        if (e(this.f3062b) && (view3 = (View) this.f3062b.getParent()) != null) {
            int i23 = (z11 || this.f3062b == cOUIButton2) ? this.F : this.E;
            int i24 = this.D;
            view3.setPadding(i24, this.E, i24, i23);
        }
        if (e(this.f3063c) && (view2 = (View) this.f3063c.getParent()) != null) {
            int i25 = (z11 || this.f3063c == cOUIButton2) ? this.F : this.E;
            int i26 = this.D;
            view2.setPadding(i26, this.E, i26, i25);
        }
        if (e(this.d) && (view = (View) this.d.getParent()) != null) {
            int i27 = (z11 || this.d == cOUIButton2) ? this.F : this.E;
            int i28 = this.D;
            view.setPadding(i28, this.E, i28, i27);
        }
        if (this.C && (getButtonCount() > 1 || (getButtonCount() == 1 && this.A != -1))) {
            ((ViewGroup.MarginLayoutParams) getLayoutParams()).topMargin = this.B;
            super.onMeasure(i7, i10);
        }
        super.onMeasure(i7, i10);
    }

    public void setBlurBackgroundWindow(boolean z10) {
        COUIButton cOUIButton = this.f3062b;
        c cVar = c.FORCE_DISABLE;
        c cVar2 = c.FORCE_ENABLE;
        if (cOUIButton != null) {
            c(z10, cOUIButton);
            COUIButton cOUIButton2 = this.f3062b;
            cOUIButton2.i(z10 ? cVar2 : cVar, a(cOUIButton2));
        }
        COUIButton cOUIButton3 = this.f3063c;
        if (cOUIButton3 != null) {
            c(z10, cOUIButton3);
            COUIButton cOUIButton4 = this.f3063c;
            cOUIButton4.i(z10 ? cVar2 : cVar, a(cOUIButton4));
        }
        COUIButton cOUIButton5 = this.d;
        if (cOUIButton5 != null) {
            c(z10, cOUIButton5);
            COUIButton cOUIButton6 = this.d;
            if (z10) {
                cVar = cVar2;
            }
            cOUIButton6.i(cVar, a(cOUIButton6));
        }
    }

    public void setDynamicLayout(boolean z10) {
        this.f3078t = z10;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i7) {
        if (getOrientation() != i7) {
            super.setOrientation(i7);
            if (e(this.f3062b) || e(this.f3063c) || e(this.d)) {
                if (getOrientation() == 1) {
                    bringChildToFront((View) this.d.getParent());
                    bringChildToFront((View) this.f3062b.getParent());
                    bringChildToFront((View) this.f3063c.getParent());
                } else {
                    bringChildToFront((View) this.f3063c.getParent());
                    bringChildToFront((View) this.d.getParent());
                    bringChildToFront((View) this.f3062b.getParent());
                }
            }
        }
    }

    public void setRecommendButtonId(int i7) {
        this.A = i7;
    }

    @Deprecated
    public void setShowDividerWhenHasItems(boolean z10) {
    }

    public void setTopMarginFlag(boolean z10) {
        this.C = z10;
    }

    @Deprecated
    public void setVerButDividerVerMargin(int i7) {
    }

    @Deprecated
    public void setVerButPaddingOffset(int i7) {
    }

    @Deprecated
    public void setVerButVerPadding(int i7) {
    }

    @Deprecated
    public void setVerNegButVerPaddingOffset(int i7) {
    }

    public void setVerPaddingBottom(int i7) {
        this.f3077s = i7;
    }

    public COUIButtonBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIButtonBarLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f3078t = true;
        this.A = -1;
        this.C = true;
        this.f3061a = context;
        this.f3068i = context.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_button_horizontal_padding);
        this.j = this.f3061a.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_button_horizontal_padding_with_recommend);
        this.f3069k = this.f3061a.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_button_vertical_padding_with_recommend);
        this.f3070l = this.f3061a.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_button_padding_top);
        this.f3071m = this.f3061a.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_button_padding_bottom);
        int dimensionPixelSize = this.f3061a.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_vertical_button_min_height);
        this.f3073o = dimensionPixelSize;
        this.f3074p = dimensionPixelSize;
        this.f3075q = this.f3061a.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_button_height);
        this.f3076r = this.f3061a.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_button_min_height_multiline);
        this.f3084z = this.f3061a.getResources().getDimensionPixelSize(R$dimen.coui_dialog_max_width);
        TypedArray typedArrayObtainStyledAttributes = this.f3061a.obtainStyledAttributes(attributeSet, R$styleable.COUIButtonBarLayout);
        this.f3072n = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIButtonBarLayout_buttonBarDividerSize, this.f3061a.getResources().getDimensionPixelSize(R$dimen.coui_delete_alert_dialog_divider_height_verticalbutton));
        this.f3080v = this.f3061a.getResources().getDimensionPixelSize(R$dimen.coui_bottom_alert_dialog_vertical_button_padding_top_extra_new);
        this.f3081w = this.f3061a.getResources().getDimensionPixelSize(R$dimen.coui_bottom_alert_dialog_vertical_button_padding_bottom_extra_new);
        this.f3079u = this.f3061a.getResources().getDimensionPixelSize(R$dimen.coui_bottom_alert_dialog_vertical_button_padding_vertical_new);
        this.f3082x = this.f3061a.getResources().getDimensionPixelSize(R$dimen.coui_bottom_alert_dialog_horizontal_button_padding_top_extra_new);
        this.f3083y = this.f3061a.getResources().getDimensionPixelSize(R$dimen.coui_bottom_alert_dialog_horizontal_button_padding_bottom_extra_new);
        this.B = this.f3061a.getResources().getDimensionPixelSize(R$dimen.coui_bottom_alert_dialog_buttonbar_margintop);
        this.D = this.f3061a.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_button_parent_padding_horizontal);
        this.E = this.f3061a.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_button_parent_padding_vertical);
        this.F = this.f3061a.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_button_parent_padding_bottom);
        typedArrayObtainStyledAttributes.recycle();
    }
}
