package com.google.android.material.textfield;

import a8.b0;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import com.google.android.material.R$drawable;
import com.google.android.material.R$string;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class g extends p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f4831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f4832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f4833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f4834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AnimatorSet f4835i;
    public ValueAnimator j;

    public g(TextInputLayout textInputLayout, int i7) {
        super(textInputLayout, i7);
        int i10 = 0;
        this.f4831e = new a(i10, this);
        this.f4832f = new b(i10, this);
        this.f4833g = new c(this, i10);
        this.f4834h = new d(this, 0);
    }

    public static boolean d(g gVar) {
        EditText editText = gVar.f4857a.getEditText();
        if (editText != null) {
            return (editText.hasFocus() || gVar.f4859c.hasFocus()) && editText.getText().length() > 0;
        }
        return false;
    }

    @Override // com.google.android.material.textfield.p
    public final void a() {
        int i7 = 1;
        int i10 = 0;
        int i11 = this.d;
        if (i11 == 0) {
            i11 = R$drawable.mtrl_ic_cancel;
        }
        TextInputLayout textInputLayout = this.f4857a;
        textInputLayout.setEndIconDrawable(i11);
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R$string.clear_text_end_icon_content_description));
        textInputLayout.setEndIconCheckable(false);
        textInputLayout.setEndIconOnClickListener(new b0(5, this));
        LinkedHashSet linkedHashSet = textInputLayout.f4769b0;
        c cVar = this.f4833g;
        linkedHashSet.add(cVar);
        if (textInputLayout.f4772e != null) {
            cVar.a(textInputLayout);
        }
        textInputLayout.f4775f0.add(this.f4834h);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(c6.a.d);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.addUpdateListener(new f(this, 1));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        LinearInterpolator linearInterpolator = c6.a.f2692a;
        valueAnimatorOfFloat2.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat2.setDuration(100L);
        valueAnimatorOfFloat2.addUpdateListener(new f(this, 0));
        AnimatorSet animatorSet = new AnimatorSet();
        this.f4835i = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.f4835i.addListener(new e(this, i10));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat3.setDuration(100L);
        valueAnimatorOfFloat3.addUpdateListener(new f(this, 0));
        this.j = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new e(this, i7));
    }

    @Override // com.google.android.material.textfield.p
    public final void c(boolean z10) {
        if (this.f4857a.getSuffixText() == null) {
            return;
        }
        e(z10);
    }

    public final void e(boolean z10) {
        boolean z11 = this.f4857a.g() == z10;
        if (z10 && !this.f4835i.isRunning()) {
            this.j.cancel();
            this.f4835i.start();
            if (z11) {
                this.f4835i.end();
                return;
            }
            return;
        }
        if (z10) {
            return;
        }
        this.f4835i.cancel();
        this.j.start();
        if (z11) {
            this.j.end();
        }
    }
}
