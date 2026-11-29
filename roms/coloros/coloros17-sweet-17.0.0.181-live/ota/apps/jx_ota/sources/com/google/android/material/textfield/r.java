package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.n3;
import androidx.core.view.f0;
import androidx.core.view.h0;
import androidx.core.view.t0;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.ViewUtils;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class r extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f5872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppCompatTextView f5873b;
    public CharSequence c;
    public final CheckableImageButton d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f5874e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f5875f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View.OnLongClickListener f5876g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5877h;

    public r(TextInputLayout textInputLayout, n3 n3Var) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.f5872a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R$layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.d = checkableImageButton;
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f5873b = appCompatTextView;
        if (hg.c.C(getContext())) {
            androidx.core.view.k.g((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        View.OnLongClickListener onLongClickListener = this.f5876g;
        checkableImageButton.setOnClickListener(null);
        o9.e.e0(checkableImageButton, onLongClickListener);
        this.f5876g = null;
        checkableImageButton.setOnLongClickListener(null);
        o9.e.e0(checkableImageButton, null);
        int i9 = R$styleable.TextInputLayout_startIconTint;
        if (n3Var.f820b.hasValue(i9)) {
            this.f5874e = hg.c.q(getContext(), n3Var, i9);
        }
        int i10 = R$styleable.TextInputLayout_startIconTintMode;
        TypedArray typedArray = n3Var.f820b;
        if (typedArray.hasValue(i10)) {
            this.f5875f = ViewUtils.parseTintMode(typedArray.getInt(i10, -1), null);
        }
        int i11 = R$styleable.TextInputLayout_startIconDrawable;
        if (typedArray.hasValue(i11)) {
            a(n3Var.b(i11));
            int i12 = R$styleable.TextInputLayout_startIconContentDescription;
            if (typedArray.hasValue(i12) && checkableImageButton.getContentDescription() != (text = typedArray.getText(i12))) {
                checkableImageButton.setContentDescription(text);
            }
            checkableImageButton.setCheckable(typedArray.getBoolean(R$styleable.TextInputLayout_startIconCheckable, true));
        }
        appCompatTextView.setVisibility(8);
        appCompatTextView.setId(R$id.textinput_prefix_text);
        appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        WeakHashMap weakHashMap = t0.f1408a;
        h0.f(appCompatTextView, 1);
        appCompatTextView.setTextAppearance(typedArray.getResourceId(R$styleable.TextInputLayout_prefixTextAppearance, 0));
        int i13 = R$styleable.TextInputLayout_prefixTextColor;
        if (typedArray.hasValue(i13)) {
            appCompatTextView.setTextColor(n3Var.a(i13));
        }
        CharSequence text2 = typedArray.getText(R$styleable.TextInputLayout_prefixText);
        this.c = TextUtils.isEmpty(text2) ? null : text2;
        appCompatTextView.setText(text2);
        d();
        addView(checkableImageButton);
        addView(appCompatTextView);
    }

    public final void a(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.d;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.f5874e;
            PorterDuff.Mode mode = this.f5875f;
            TextInputLayout textInputLayout = this.f5872a;
            o9.e.e(textInputLayout, checkableImageButton, colorStateList, mode);
            b(true);
            o9.e.X(textInputLayout, checkableImageButton, this.f5874e);
            return;
        }
        b(false);
        View.OnLongClickListener onLongClickListener = this.f5876g;
        checkableImageButton.setOnClickListener(null);
        o9.e.e0(checkableImageButton, onLongClickListener);
        this.f5876g = null;
        checkableImageButton.setOnLongClickListener(null);
        o9.e.e0(checkableImageButton, null);
        if (checkableImageButton.getContentDescription() != null) {
            checkableImageButton.setContentDescription(null);
        }
    }

    public final void b(boolean z10) {
        CheckableImageButton checkableImageButton = this.d;
        if ((checkableImageButton.getVisibility() == 0) != z10) {
            checkableImageButton.setVisibility(z10 ? 0 : 8);
            c();
            d();
        }
    }

    public final void c() {
        int iF;
        EditText editText = this.f5872a.f5777e;
        if (editText == null) {
            return;
        }
        if (this.d.getVisibility() == 0) {
            iF = 0;
        } else {
            WeakHashMap weakHashMap = t0.f1408a;
            iF = f0.f(editText);
        }
        int compoundPaddingTop = editText.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.material_input_text_to_prefix_suffix_padding);
        int compoundPaddingBottom = editText.getCompoundPaddingBottom();
        WeakHashMap weakHashMap2 = t0.f1408a;
        f0.k(this.f5873b, iF, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    public final void d() {
        int i9 = (this.c == null || this.f5877h) ? 8 : 0;
        setVisibility((this.d.getVisibility() == 0 || i9 == 0) ? 0 : 8);
        this.f5873b.setVisibility(i9);
        this.f5872a.o();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        c();
    }
}
