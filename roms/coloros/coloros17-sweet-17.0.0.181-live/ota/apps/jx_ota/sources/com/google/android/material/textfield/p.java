package com.google.android.material.textfield;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.f0;
import androidx.core.view.h0;
import androidx.core.view.t0;
import com.google.android.material.R$dimen;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextInputLayout f5851b;
    public LinearLayout c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FrameLayout f5852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AnimatorSet f5853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f5854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5855h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5856i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f5857j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5858k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AppCompatTextView f5859l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f5860m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5861n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ColorStateList f5862o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f5863p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5864q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public AppCompatTextView f5865r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5866s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ColorStateList f5867t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Typeface f5868u;

    public p(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f5850a = context;
        this.f5851b = textInputLayout;
        this.f5854g = context.getResources().getDimensionPixelSize(R$dimen.design_textinput_caption_translate_y);
    }

    public final void a(AppCompatTextView appCompatTextView, int i9) {
        if (this.c == null && this.f5852e == null) {
            Context context = this.f5850a;
            LinearLayout linearLayout = new LinearLayout(context);
            this.c = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.c;
            TextInputLayout textInputLayout = this.f5851b;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.f5852e = new FrameLayout(context);
            this.c.addView(this.f5852e, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                b();
            }
        }
        if (i9 == 0 || i9 == 1) {
            this.f5852e.setVisibility(0);
            this.f5852e.addView(appCompatTextView);
        } else {
            this.c.addView(appCompatTextView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.c.setVisibility(0);
        this.d++;
    }

    public final void b() {
        if (this.c != null) {
            TextInputLayout textInputLayout = this.f5851b;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.f5850a;
                boolean zC = hg.c.C(context);
                LinearLayout linearLayout = this.c;
                int i9 = R$dimen.material_helper_text_font_1_3_padding_horizontal;
                WeakHashMap weakHashMap = t0.f1408a;
                int iF = f0.f(editText);
                if (zC) {
                    iF = context.getResources().getDimensionPixelSize(i9);
                }
                int i10 = R$dimen.material_helper_text_font_1_3_padding_top;
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.material_helper_text_default_padding_top);
                if (zC) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
                }
                int iE = f0.e(editText);
                if (zC) {
                    iE = context.getResources().getDimensionPixelSize(i9);
                }
                f0.k(linearLayout, iF, dimensionPixelSize, iE, 0);
            }
        }
    }

    public final void c() {
        AnimatorSet animatorSet = this.f5853f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final void d(ArrayList arrayList, boolean z10, AppCompatTextView appCompatTextView, int i9, int i10, int i11) {
        if (appCompatTextView == null || !z10) {
            return;
        }
        if (i9 == i11 || i9 == i10) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(appCompatTextView, (Property<AppCompatTextView, Float>) View.ALPHA, i11 == i9 ? 1.0f : 0.0f);
            objectAnimatorOfFloat.setDuration(167L);
            objectAnimatorOfFloat.setInterpolator(n5.a.f11830a);
            arrayList.add(objectAnimatorOfFloat);
            if (i11 == i9) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(appCompatTextView, (Property<AppCompatTextView, Float>) View.TRANSLATION_Y, -this.f5854g, 0.0f);
                objectAnimatorOfFloat2.setDuration(217L);
                objectAnimatorOfFloat2.setInterpolator(n5.a.d);
                arrayList.add(objectAnimatorOfFloat2);
            }
        }
    }

    public final boolean e() {
        return (this.f5856i != 1 || this.f5859l == null || TextUtils.isEmpty(this.f5857j)) ? false : true;
    }

    public final TextView f(int i9) {
        if (i9 == 1) {
            return this.f5859l;
        }
        if (i9 != 2) {
            return null;
        }
        return this.f5865r;
    }

    public final void g() {
        this.f5857j = null;
        c();
        if (this.f5855h == 1) {
            if (!this.f5864q || TextUtils.isEmpty(this.f5863p)) {
                this.f5856i = 0;
            } else {
                this.f5856i = 2;
            }
        }
        j(this.f5855h, this.f5856i, i(this.f5859l, ""));
    }

    public final void h(AppCompatTextView appCompatTextView, int i9) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.c;
        if (linearLayout == null) {
            return;
        }
        if ((i9 == 0 || i9 == 1) && (frameLayout = this.f5852e) != null) {
            frameLayout.removeView(appCompatTextView);
        } else {
            linearLayout.removeView(appCompatTextView);
        }
        int i10 = this.d - 1;
        this.d = i10;
        LinearLayout linearLayout2 = this.c;
        if (i10 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    public final boolean i(AppCompatTextView appCompatTextView, CharSequence charSequence) {
        WeakHashMap weakHashMap = t0.f1408a;
        TextInputLayout textInputLayout = this.f5851b;
        return h0.c(textInputLayout) && textInputLayout.isEnabled() && !(this.f5856i == this.f5855h && appCompatTextView != null && TextUtils.equals(appCompatTextView.getText(), charSequence));
    }

    public final void j(int i9, int i10, boolean z10) {
        TextView textViewF;
        TextView textViewF2;
        if (i9 == i10) {
            return;
        }
        if (z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f5853f = animatorSet;
            ArrayList arrayList = new ArrayList();
            d(arrayList, this.f5864q, this.f5865r, 2, i9, i10);
            d(arrayList, this.f5858k, this.f5859l, 1, i9, i10);
            a.a.G(animatorSet, arrayList);
            animatorSet.addListener(new o(this, i10, f(i9), i9, f(i10)));
            animatorSet.start();
        } else if (i9 != i10) {
            if (i10 != 0 && (textViewF2 = f(i10)) != null) {
                textViewF2.setVisibility(0);
                textViewF2.setAlpha(1.0f);
            }
            if (i9 != 0 && (textViewF = f(i9)) != null) {
                textViewF.setVisibility(4);
                if (i9 == 1) {
                    textViewF.setText((CharSequence) null);
                }
            }
            this.f5855h = i10;
        }
        TextInputLayout textInputLayout = this.f5851b;
        textInputLayout.p();
        textInputLayout.t(z10, false);
        textInputLayout.y();
    }
}
