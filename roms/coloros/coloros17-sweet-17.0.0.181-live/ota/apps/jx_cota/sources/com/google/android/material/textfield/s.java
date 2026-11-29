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
import com.google.android.material.R$dimen;
import i0.o0;
import java.util.ArrayList;
import java.util.WeakHashMap;
import x1.b0;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextInputLayout f4866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayout f4867c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FrameLayout f4868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AnimatorSet f4869f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f4870g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4871h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4872i;
    public CharSequence j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4873k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AppCompatTextView f4874l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f4875m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4876n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ColorStateList f4877o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f4878p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4879q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public AppCompatTextView f4880r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4881s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ColorStateList f4882t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Typeface f4883u;

    public s(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f4865a = context;
        this.f4866b = textInputLayout;
        this.f4870g = context.getResources().getDimensionPixelSize(R$dimen.design_textinput_caption_translate_y);
    }

    public final void a(AppCompatTextView appCompatTextView, int i7) {
        if (this.f4867c == null && this.f4868e == null) {
            Context context = this.f4865a;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f4867c = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f4867c;
            TextInputLayout textInputLayout = this.f4866b;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.f4868e = new FrameLayout(context);
            this.f4867c.addView(this.f4868e, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                b();
            }
        }
        if (i7 == 0 || i7 == 1) {
            this.f4868e.setVisibility(0);
            this.f4868e.addView(appCompatTextView);
        } else {
            this.f4867c.addView(appCompatTextView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f4867c.setVisibility(0);
        this.d++;
    }

    public final void b() {
        if (this.f4867c != null) {
            TextInputLayout textInputLayout = this.f4866b;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.f4865a;
                boolean zL = z7.d.l(context);
                LinearLayout linearLayout = this.f4867c;
                int i7 = R$dimen.material_helper_text_font_1_3_padding_horizontal;
                WeakHashMap weakHashMap = o0.f6329a;
                int paddingStart = editText.getPaddingStart();
                if (zL) {
                    paddingStart = context.getResources().getDimensionPixelSize(i7);
                }
                int i10 = R$dimen.material_helper_text_font_1_3_padding_top;
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.material_helper_text_default_padding_top);
                if (zL) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
                }
                int paddingEnd = editText.getPaddingEnd();
                if (zL) {
                    paddingEnd = context.getResources().getDimensionPixelSize(i7);
                }
                linearLayout.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, 0);
            }
        }
    }

    public final void c() {
        AnimatorSet animatorSet = this.f4869f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final void d(ArrayList arrayList, boolean z10, AppCompatTextView appCompatTextView, int i7, int i10, int i11) {
        if (appCompatTextView == null || !z10) {
            return;
        }
        if (i7 == i11 || i7 == i10) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(appCompatTextView, (Property<AppCompatTextView, Float>) View.ALPHA, i11 == i7 ? 1.0f : 0.0f);
            objectAnimatorOfFloat.setDuration(167L);
            objectAnimatorOfFloat.setInterpolator(c6.a.f2692a);
            arrayList.add(objectAnimatorOfFloat);
            if (i11 == i7) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(appCompatTextView, (Property<AppCompatTextView, Float>) View.TRANSLATION_Y, -this.f4870g, 0.0f);
                objectAnimatorOfFloat2.setDuration(217L);
                objectAnimatorOfFloat2.setInterpolator(c6.a.d);
                arrayList.add(objectAnimatorOfFloat2);
            }
        }
    }

    public final boolean e() {
        return (this.f4872i != 1 || this.f4874l == null || TextUtils.isEmpty(this.j)) ? false : true;
    }

    public final TextView f(int i7) {
        if (i7 == 1) {
            return this.f4874l;
        }
        if (i7 != 2) {
            return null;
        }
        return this.f4880r;
    }

    public final void g() {
        this.j = null;
        c();
        if (this.f4871h == 1) {
            if (!this.f4879q || TextUtils.isEmpty(this.f4878p)) {
                this.f4872i = 0;
            } else {
                this.f4872i = 2;
            }
        }
        j(this.f4871h, this.f4872i, i(this.f4874l, ""));
    }

    public final void h(AppCompatTextView appCompatTextView, int i7) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f4867c;
        if (linearLayout == null) {
            return;
        }
        if ((i7 == 0 || i7 == 1) && (frameLayout = this.f4868e) != null) {
            frameLayout.removeView(appCompatTextView);
        } else {
            linearLayout.removeView(appCompatTextView);
        }
        int i10 = this.d - 1;
        this.d = i10;
        LinearLayout linearLayout2 = this.f4867c;
        if (i10 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    public final boolean i(AppCompatTextView appCompatTextView, CharSequence charSequence) {
        WeakHashMap weakHashMap = o0.f6329a;
        TextInputLayout textInputLayout = this.f4866b;
        if (textInputLayout.isLaidOut() && textInputLayout.isEnabled()) {
            return (this.f4872i == this.f4871h && appCompatTextView != null && TextUtils.equals(appCompatTextView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    public final void j(int i7, int i10, boolean z10) {
        TextView textViewF;
        TextView textViewF2;
        if (i7 == i10) {
            return;
        }
        if (z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f4869f = animatorSet;
            ArrayList arrayList = new ArrayList();
            d(arrayList, this.f4879q, this.f4880r, 2, i7, i10);
            d(arrayList, this.f4873k, this.f4874l, 1, i7, i10);
            b0.w(animatorSet, arrayList);
            animatorSet.addListener(new q(this, i10, f(i7), i7, f(i10)));
            animatorSet.start();
        } else if (i7 != i10) {
            if (i10 != 0 && (textViewF2 = f(i10)) != null) {
                textViewF2.setVisibility(0);
                textViewF2.setAlpha(1.0f);
            }
            if (i7 != 0 && (textViewF = f(i7)) != null) {
                textViewF.setVisibility(4);
                if (i7 == 1) {
                    textViewF.setText((CharSequence) null);
                }
            }
            this.f4871h = i10;
        }
        TextInputLayout textInputLayout = this.f4866b;
        textInputLayout.p();
        textInputLayout.t(z10, false);
        textInputLayout.y();
    }
}
