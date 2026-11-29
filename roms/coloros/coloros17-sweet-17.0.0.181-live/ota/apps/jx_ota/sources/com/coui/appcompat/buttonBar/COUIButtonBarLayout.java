package com.coui.appcompat.buttonBar;

import a8.e;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.LinearLayout;
import b3.d;
import com.coui.appcompat.button.COUIButton;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$color;
import com.support.dialog.R$dimen;
import com.support.dialog.R$id;
import com.support.dialog.R$styleable;
import r.g;

/* JADX INFO: loaded from: classes.dex */
public class COUIButtonBarLayout extends LinearLayout {
    public final int A;
    public int B;
    public COUIButton.ButtonType C;
    public final int D;
    public boolean E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int[] J;
    public final boolean[] K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public COUIButton f3371b;
    public COUIButton c;
    public COUIButton d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f3372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f3373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f3374g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f3375h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3376i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3377j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f3378p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f3379r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f3380s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3381t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3382u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f3383v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f3384w;
    public final int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f3385y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f3386z;

    public COUIButtonBarLayout(Context context) {
        super(context, null);
        this.f3382u = true;
        this.B = -1;
        this.C = COUIButton.ButtonType.PRIMARY;
        this.E = true;
        this.J = new int[3];
        this.K = new boolean[3];
    }

    public static boolean d(View view) {
        return view != null && view.getVisibility() == 0;
    }

    private void setButHorizontal(COUIButton cOUIButton) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ((LinearLayout) cOUIButton.getParent()).getLayoutParams();
        layoutParams.weight = 1.0f;
        layoutParams.width = 0;
        layoutParams.gravity = 16;
        ((LinearLayout) cOUIButton.getParent()).setLayoutParams(layoutParams);
        int i9 = this.f3376i;
        int i10 = this.f3385y;
        int i11 = this.f3386z;
        cOUIButton.setMinimumHeight(this.f3379r);
        cOUIButton.setPaddingRelative(i9, i10, i9, i11);
    }

    public final void a(COUIButton cOUIButton) {
        if (d(cOUIButton)) {
            int id2 = cOUIButton.getId();
            int i9 = this.B;
            if (id2 == i9) {
                COUIButton.ButtonType buttonType = this.C;
                COUIButton.ButtonType buttonType2 = COUIButton.ButtonType.AI_PAYMENT;
                if (buttonType == buttonType2) {
                    cOUIButton.setButtonType(buttonType2);
                    cOUIButton.setDrawableRadius(-1);
                    cOUIButton.setTextColor(new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{e.v(R$attr.couiColorAiPaymentPrimaryTextDisabled, this.f3370a), e.v(R$attr.couiColorAiPaymentPrimaryText, this.f3370a)}));
                    return;
                }
                if (cOUIButton.getDrawableColor() == cOUIButton.j(this.f3370a)) {
                    cOUIButton.setDrawableColor(e.w(getContext(), R$attr.couiColorLabelTheme, 0));
                }
                cOUIButton.setButtonType(COUIButton.ButtonType.PRIMARY);
                cOUIButton.setTextColor(g.c(R$color.coui_btn_default_text_color, this.f3370a));
                cOUIButton.setAnimType(1);
                cOUIButton.setAnimEnable(true);
                cOUIButton.setDisabledColor(e.v(R$attr.couiColorDisable, getContext()));
            } else if (i9 == -1 || this.C != COUIButton.ButtonType.AI_PAYMENT) {
                cOUIButton.setButtonType(COUIButton.ButtonType.SECONDARY);
            } else {
                cOUIButton.setButtonType(COUIButton.ButtonType.AI_PAYMENT_SECONDARY);
                cOUIButton.setTextColor(new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{e.v(R$attr.couiColorAiPaymentSecondaryTextDisabled, this.f3370a), e.v(R$attr.couiColorAiPaymentSecondaryText, this.f3370a)}));
            }
            cOUIButton.setDrawableRadius(-1);
        }
    }

    public final COUIButton.ButtonType b(COUIButton cOUIButton) {
        int id2 = cOUIButton.getId();
        int i9 = this.B;
        if (id2 != i9) {
            return (i9 == -1 || this.C != COUIButton.ButtonType.AI_PAYMENT) ? COUIButton.ButtonType.SECONDARY : COUIButton.ButtonType.AI_PAYMENT_SECONDARY;
        }
        COUIButton.ButtonType buttonType = this.C;
        COUIButton.ButtonType buttonType2 = COUIButton.ButtonType.AI_PAYMENT;
        return buttonType == buttonType2 ? buttonType2 : COUIButton.ButtonType.PRIMARY;
    }

    public final int c(Button button) {
        byte b4;
        int iMeasureText = 0;
        if (button != null && button.getVisibility() == 0) {
            if (button == this.f3371b) {
                b4 = 2;
            } else if (button == this.c) {
                b4 = 1;
            } else {
                b4 = button == this.d ? (byte) 0 : (byte) -1;
            }
            int[] iArr = this.J;
            boolean[] zArr = this.K;
            if (b4 >= 0 && zArr[b4]) {
                return iArr[b4];
            }
            CharSequence text = button.getText();
            if (!TextUtils.isEmpty(text)) {
                TextPaint paint = button.getPaint();
                BoringLayout.Metrics metricsIsBoring = BoringLayout.isBoring(text, paint);
                int i9 = metricsIsBoring != null ? metricsIsBoring.width : -1;
                if (i9 >= 0) {
                    iMeasureText = i9;
                } else if (text instanceof Spanned) {
                    Spanned spanned = (Spanned) text;
                    Object[] spans = spanned.getSpans(0, spanned.length(), Object.class);
                    int length = spans.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            iMeasureText = (int) Math.ceil(Layout.getDesiredWidth(spanned, paint));
                            break;
                        }
                        if (spans[i10] instanceof ReplacementSpan) {
                            StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(spanned, 0, spanned.length(), paint, (int) Math.min(this.A, ((long) spanned.length()) * ((long) Math.ceil(paint.getTextSize())))).setIncludePad(false).setLineSpacing(0.0f, 1.0f).build();
                            if (staticLayoutBuild.getLineCount() <= 0) {
                                break;
                            }
                            iMeasureText = (int) Math.ceil(staticLayoutBuild.getLineWidth(0));
                            break;
                        }
                        i10++;
                    }
                } else {
                    iMeasureText = (int) paint.measureText(text.toString());
                }
            }
            if (b4 >= 0) {
                iArr[b4] = iMeasureText;
                zArr[b4] = true;
            }
        }
        return iMeasureText;
    }

    public final boolean e(COUIButton cOUIButton) {
        if (!d(cOUIButton) || TextUtils.isEmpty(cOUIButton.getText())) {
            return false;
        }
        int measuredWidth = (((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - (this.F * 2)) - (this.f3376i * 2);
        return measuredWidth > 0 && c(cOUIButton) > measuredWidth;
    }

    public final boolean f(Button button, int i9) {
        return button != null && button.getVisibility() == 0 && !TextUtils.isEmpty(button.getText()) && c(button) > i9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean, int] */
    public int getButtonCount() {
        ?? D = d(this.f3371b);
        int i9 = D;
        if (d(this.c)) {
            i9 = D + 1;
        }
        return d(this.d) ? i9 + 1 : i9;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f3372e == null || this.f3373f == null || this.f3374g == null || this.f3375h == null) {
            View view = (View) getParent().getParent();
            this.f3372e = view;
            this.f3373f = view.findViewById(R$id.topPanel);
            this.f3374g = this.f3372e.findViewById(R$id.contentPanel);
            this.f3375h = this.f3372e.findViewById(R$id.customPanel);
        }
        COUIButton cOUIButton = this.f3371b;
        if (d(cOUIButton)) {
            ((ViewGroup) cOUIButton.getParent()).setVisibility(0);
        }
        COUIButton cOUIButton2 = this.d;
        if (d(cOUIButton2)) {
            ((ViewGroup) cOUIButton2.getParent()).setVisibility(0);
        }
        COUIButton cOUIButton3 = this.c;
        if (d(cOUIButton3)) {
            ((ViewGroup) cOUIButton3.getParent()).setVisibility(0);
        }
        if (this.B != -1) {
            a(this.f3371b);
            a(this.c);
            a(this.d);
        }
        COUIButton cOUIButton4 = this.f3371b;
        if (cOUIButton4 != null && cOUIButton4.getVisibility() == 0) {
            d.i(cOUIButton4, 100, 100, 100, 100);
            for (ViewParent parent = cOUIButton4.getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof View) {
                    d.i((View) parent, 100, 100, 100, 100);
                }
            }
        }
        COUIButton cOUIButton5 = this.c;
        if (cOUIButton5 != null && cOUIButton5.getVisibility() == 0) {
            d.i(cOUIButton5, 100, 100, 100, 100);
            for (ViewParent parent2 = cOUIButton5.getParent(); parent2 != null; parent2 = parent2.getParent()) {
                if (parent2 instanceof View) {
                    d.i((View) parent2, 100, 100, 100, 100);
                }
            }
        }
        COUIButton cOUIButton6 = this.d;
        if (cOUIButton6 == null || cOUIButton6.getVisibility() != 0) {
            return;
        }
        d.i(cOUIButton6, 100, 100, 100, 100);
        for (ViewParent parent3 = cOUIButton6.getParent(); parent3 != null; parent3 = parent3.getParent()) {
            if (parent3 instanceof View) {
                d.i((View) parent3, 100, 100, 100, 100);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        COUIButton cOUIButton = this.f3371b;
        if (cOUIButton != null && cOUIButton != null) {
            d.i(cOUIButton, 0, 0, 0, 0);
            for (ViewParent parent = cOUIButton.getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof View) {
                    d.i((View) parent, 0, 0, 0, 0);
                }
            }
        }
        COUIButton cOUIButton2 = this.c;
        if (cOUIButton2 != null && cOUIButton2 != null) {
            d.i(cOUIButton2, 0, 0, 0, 0);
            for (ViewParent parent2 = cOUIButton2.getParent(); parent2 != null; parent2 = parent2.getParent()) {
                if (parent2 instanceof View) {
                    d.i((View) parent2, 0, 0, 0, 0);
                }
            }
        }
        COUIButton cOUIButton3 = this.d;
        if (cOUIButton3 != null && cOUIButton3 != null) {
            d.i(cOUIButton3, 0, 0, 0, 0);
            for (ViewParent parent3 = cOUIButton3.getParent(); parent3 != null; parent3 = parent3.getParent()) {
                if (parent3 instanceof View) {
                    d.i((View) parent3, 0, 0, 0, 0);
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        if (this.f3371b == null || this.c == null || this.d == null) {
            this.f3371b = (COUIButton) findViewById(R.id.button1);
            this.c = (COUIButton) findViewById(R.id.button2);
            this.d = (COUIButton) findViewById(R.id.button3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0055  */
    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        boolean z10;
        COUIButton cOUIButton;
        View view;
        View view2;
        View view3;
        int i11;
        int i12;
        for (int i13 = 0; i13 < 3; i13++) {
            this.K[i13] = false;
        }
        super.onMeasure(i9, i10);
        if (this.f3382u) {
            if (getButtonCount() == 2) {
                int iMin = Math.min(this.A, getMeasuredWidth());
                int buttonCount = getButtonCount();
                int i14 = buttonCount <= 0 ? 0 : (((iMin / buttonCount) - (this.f3376i * 2)) - this.F) - this.G;
                if (i14 <= 0 || (!f(this.f3371b, i14) && !f(this.c, i14) && !f(this.d, i14))) {
                    z10 = false;
                }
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
            setButHorizontal(this.f3371b);
            setButHorizontal(this.c);
            if (getButtonCount() == 2) {
                if (d(this.c) && d(this.f3371b)) {
                    cOUIButton2 = this.c;
                    cOUIButton = this.f3371b;
                } else if (d(this.d) && d(this.f3371b)) {
                    cOUIButton2 = this.d;
                    cOUIButton = this.f3371b;
                } else if (d(this.c) && d(this.d)) {
                    cOUIButton2 = this.c;
                    cOUIButton = this.d;
                } else {
                    cOUIButton = null;
                }
                if (cOUIButton2 != null && cOUIButton != null) {
                    View view4 = (View) cOUIButton2.getParent();
                    if (view4 != null) {
                        view4.setPaddingRelative(this.F, this.H, this.G, this.I);
                    }
                    View view5 = (View) cOUIButton.getParent();
                    if (view5 != null) {
                        view5.setPaddingRelative(this.G, this.H, this.F, this.I);
                    }
                }
            }
            super.onMeasure(i9, i10);
            return;
        }
        setOrientation(1);
        setMinimumHeight(0);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ((View) this.d.getParent()).getLayoutParams();
        layoutParams.weight = 1.0f;
        layoutParams.width = -1;
        layoutParams.height = -2;
        int i15 = (d(this.c) || d(this.f3371b)) ? this.f3377j : this.f3378p;
        if (e(this.d)) {
            i15 = this.f3380s;
        }
        this.d.setMinimumHeight(i15);
        ((View) this.d.getParent()).setLayoutParams(layoutParams);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) ((View) this.f3371b.getParent()).getLayoutParams();
        layoutParams2.weight = 1.0f;
        layoutParams2.width = -1;
        layoutParams2.height = -2;
        this.f3371b.setMinimumHeight(e(this.f3371b) ? this.f3380s : d(this.c) ? this.f3377j : this.f3378p);
        ((View) this.f3371b.getParent()).setLayoutParams(layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ((View) this.c.getParent()).getLayoutParams();
        layoutParams3.weight = 1.0f;
        layoutParams3.width = -1;
        layoutParams3.height = -2;
        this.c.setMinimumHeight(e(this.c) ? this.f3380s : this.f3378p);
        ((View) this.c.getParent()).setLayoutParams(layoutParams3);
        if (d(this.c)) {
            if (getButtonCount() > 1) {
                i11 = this.f3383v;
                if (!d(this.f3371b) && !d(this.d) && !d(this.f3373f) && !d(this.f3374g) && !d(this.f3375h)) {
                    i11 += this.f3384w;
                }
                i12 = this.f3383v + this.x;
            } else {
                i11 = this.f3385y;
                i12 = this.f3386z;
                this.c.setMinimumHeight(this.f3379r);
            }
            COUIButton cOUIButton3 = this.c;
            cOUIButton3.setPaddingRelative(cOUIButton3.getPaddingStart(), i11, this.c.getPaddingEnd(), i12);
        }
        if (d(this.f3371b)) {
            int i16 = this.f3383v;
            int i17 = (d(this.d) || d(this.f3373f) || d(this.f3374g) || d(this.f3375h)) ? i16 : this.f3384w + i16;
            if (!d(this.c)) {
                i16 += this.x;
            }
            COUIButton cOUIButton4 = this.f3371b;
            cOUIButton4.setPaddingRelative(cOUIButton4.getPaddingStart(), i17, this.f3371b.getPaddingEnd(), i16);
        }
        if (d(this.d)) {
            int i18 = this.f3383v;
            int i19 = (d(this.f3373f) || d(this.f3374g) || d(this.f3375h)) ? i18 : this.f3384w + i18;
            if (!d(this.c) && !d(this.f3371b)) {
                i18 += this.x;
            }
            COUIButton cOUIButton5 = this.d;
            cOUIButton5.setPaddingRelative(cOUIButton5.getPaddingStart(), i19, this.d.getPaddingEnd(), i18);
        }
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), this.f3381t);
        boolean z11 = getButtonCount() == 1;
        if (d(this.c)) {
            cOUIButton2 = this.c;
        } else if (d(this.f3371b)) {
            cOUIButton2 = this.f3371b;
        } else if (d(this.d)) {
            cOUIButton2 = this.d;
        }
        if (d(this.f3371b) && (view3 = (View) this.f3371b.getParent()) != null) {
            int i20 = (z11 || this.f3371b == cOUIButton2) ? this.I : this.H;
            int i21 = this.F;
            view3.setPadding(i21, this.H, i21, i20);
        }
        if (d(this.c) && (view2 = (View) this.c.getParent()) != null) {
            int i22 = (z11 || this.c == cOUIButton2) ? this.I : this.H;
            int i23 = this.F;
            view2.setPadding(i23, this.H, i23, i22);
        }
        if (d(this.d) && (view = (View) this.d.getParent()) != null) {
            int i24 = (z11 || this.d == cOUIButton2) ? this.I : this.H;
            int i25 = this.F;
            view.setPadding(i25, this.H, i25, i24);
        }
        if (this.E && (getButtonCount() > 1 || (getButtonCount() == 1 && this.B != -1))) {
            ((ViewGroup.MarginLayoutParams) getLayoutParams()).topMargin = this.D;
            super.onMeasure(i9, i10);
        }
        super.onMeasure(i9, i10);
    }

    public void setBlurBackgroundWindow(boolean z10) {
        COUIButton cOUIButton = this.f3371b;
        if (cOUIButton != null) {
            cOUIButton.o(z10 ? COUIButton.MaterialEffectState.FOLLOW_SYSTEM : COUIButton.MaterialEffectState.FORCE_DISABLE, b(cOUIButton));
        }
        COUIButton cOUIButton2 = this.c;
        if (cOUIButton2 != null) {
            cOUIButton2.o(z10 ? COUIButton.MaterialEffectState.FOLLOW_SYSTEM : COUIButton.MaterialEffectState.FORCE_DISABLE, b(cOUIButton2));
        }
        COUIButton cOUIButton3 = this.d;
        if (cOUIButton3 != null) {
            cOUIButton3.o(z10 ? COUIButton.MaterialEffectState.FOLLOW_SYSTEM : COUIButton.MaterialEffectState.FORCE_DISABLE, b(cOUIButton3));
        }
    }

    public void setDynamicLayout(boolean z10) {
        this.f3382u = z10;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i9) {
        if (getOrientation() != i9) {
            super.setOrientation(i9);
            if (d(this.f3371b) || d(this.c) || d(this.d)) {
                if (getOrientation() == 1) {
                    bringChildToFront((View) this.d.getParent());
                    bringChildToFront((View) this.f3371b.getParent());
                    bringChildToFront((View) this.c.getParent());
                } else {
                    bringChildToFront((View) this.c.getParent());
                    bringChildToFront((View) this.d.getParent());
                    bringChildToFront((View) this.f3371b.getParent());
                }
            }
        }
    }

    public void setRecommendButtonId(int i9) {
        this.B = i9;
    }

    public void setRecommendButtonType(COUIButton.ButtonType buttonType) {
        COUIButton.ButtonType buttonType2 = COUIButton.ButtonType.AI_PAYMENT;
        if (buttonType == buttonType2) {
            this.C = buttonType2;
        } else {
            this.C = COUIButton.ButtonType.PRIMARY;
        }
    }

    @Deprecated
    public void setShowDividerWhenHasItems(boolean z10) {
    }

    public void setTopMarginFlag(boolean z10) {
        this.E = z10;
    }

    @Deprecated
    public void setVerButDividerVerMargin(int i9) {
    }

    @Deprecated
    public void setVerButPaddingOffset(int i9) {
    }

    @Deprecated
    public void setVerButVerPadding(int i9) {
    }

    @Deprecated
    public void setVerNegButVerPaddingOffset(int i9) {
    }

    public void setVerPaddingBottom(int i9) {
        this.f3381t = i9;
    }

    public COUIButtonBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIButtonBarLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f3382u = true;
        this.B = -1;
        this.C = COUIButton.ButtonType.PRIMARY;
        this.E = true;
        this.J = new int[3];
        this.K = new boolean[3];
        this.f3370a = context;
        this.f3376i = context.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_button_horizontal_padding);
        int dimensionPixelSize = this.f3370a.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_vertical_button_min_height);
        this.f3377j = dimensionPixelSize;
        this.f3378p = dimensionPixelSize;
        this.f3379r = this.f3370a.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_button_height);
        this.f3380s = this.f3370a.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_button_min_height_multiline);
        this.A = this.f3370a.getResources().getDimensionPixelSize(R$dimen.coui_dialog_max_width);
        TypedArray typedArrayObtainStyledAttributes = this.f3370a.obtainStyledAttributes(attributeSet, R$styleable.COUIButtonBarLayout);
        this.f3384w = this.f3370a.getResources().getDimensionPixelSize(R$dimen.coui_bottom_alert_dialog_vertical_button_padding_top_extra_new);
        this.x = this.f3370a.getResources().getDimensionPixelSize(R$dimen.coui_bottom_alert_dialog_vertical_button_padding_bottom_extra_new);
        this.f3383v = this.f3370a.getResources().getDimensionPixelSize(R$dimen.coui_bottom_alert_dialog_vertical_button_padding_vertical_new);
        this.f3385y = this.f3370a.getResources().getDimensionPixelSize(R$dimen.coui_bottom_alert_dialog_horizontal_button_padding_top_extra_new);
        this.f3386z = this.f3370a.getResources().getDimensionPixelSize(R$dimen.coui_bottom_alert_dialog_horizontal_button_padding_bottom_extra_new);
        this.D = this.f3370a.getResources().getDimensionPixelSize(R$dimen.coui_bottom_alert_dialog_buttonbar_margintop);
        this.F = this.f3370a.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_button_parent_padding_horizontal);
        this.G = this.f3370a.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_button_parent_padding_horizontal_inside);
        this.H = this.f3370a.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_button_parent_padding_vertical);
        this.I = this.f3370a.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_button_parent_padding_bottom);
        typedArrayObtainStyledAttributes.recycle();
    }
}
