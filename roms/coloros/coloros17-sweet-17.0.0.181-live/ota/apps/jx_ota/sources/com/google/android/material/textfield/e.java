package com.google.android.material.textfield;

import a2.a0;
import a2.c0;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import com.google.android.material.R$drawable;
import com.google.android.material.R$string;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class e extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a2.h f5818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c0 f5819f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f5820g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f5821h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AnimatorSet f5822i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ValueAnimator f5823j;

    public e(TextInputLayout textInputLayout, int i9) {
        super(textInputLayout, i9);
        this.f5818e = new a2.h(this, 4);
        this.f5819f = new c0(this, 1);
        this.f5820g = new a(this, 0);
        this.f5821h = new b(this, 0);
    }

    public static boolean d(e eVar) {
        EditText editText = eVar.f5845a.getEditText();
        return editText != null && (editText.hasFocus() || eVar.c.hasFocus()) && editText.getText().length() > 0;
    }

    @Override // com.google.android.material.textfield.n
    public final void a() {
        int i9 = 1;
        int i10 = 0;
        int i11 = this.d;
        if (i11 == 0) {
            i11 = R$drawable.mtrl_ic_cancel;
        }
        TextInputLayout textInputLayout = this.f5845a;
        textInputLayout.setEndIconDrawable(i11);
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R$string.clear_text_end_icon_content_description));
        textInputLayout.setEndIconCheckable(false);
        textInputLayout.setEndIconOnClickListener(new a0(this, 7));
        LinkedHashSet linkedHashSet = textInputLayout.f5784h0;
        a aVar = this.f5820g;
        linkedHashSet.add(aVar);
        if (textInputLayout.f5777e != null) {
            aVar.a(textInputLayout);
        }
        textInputLayout.f5790l0.add(this.f5821h);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(n5.a.d);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.addUpdateListener(new d(this, 1));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        LinearInterpolator linearInterpolator = n5.a.f11830a;
        valueAnimatorOfFloat2.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat2.setDuration(100L);
        valueAnimatorOfFloat2.addUpdateListener(new d(this, 0));
        AnimatorSet animatorSet = new AnimatorSet();
        this.f5822i = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.f5822i.addListener(new c(this, i10));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat3.setDuration(100L);
        valueAnimatorOfFloat3.addUpdateListener(new d(this, 0));
        this.f5823j = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new c(this, i9));
    }

    @Override // com.google.android.material.textfield.n
    public final void c(boolean z10) {
        if (this.f5845a.getSuffixText() == null) {
            return;
        }
        e(z10);
    }

    public final void e(boolean z10) {
        boolean z11 = this.f5845a.g() == z10;
        if (z10 && !this.f5822i.isRunning()) {
            this.f5823j.cancel();
            this.f5822i.start();
            if (z11) {
                this.f5822i.end();
                return;
            }
            return;
        }
        if (z10) {
            return;
        }
        this.f5822i.cancel();
        this.f5823j.start();
        if (z11) {
            this.f5823j.end();
        }
    }
}
