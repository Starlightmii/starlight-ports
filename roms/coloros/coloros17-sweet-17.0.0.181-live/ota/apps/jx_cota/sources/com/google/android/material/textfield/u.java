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
import androidx.appcompat.widget.l3;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.ViewUtils;
import i0.o0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class u extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f4887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppCompatTextView f4888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f4889c;
    public final CheckableImageButton d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f4890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f4891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View.OnLongClickListener f4892g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4893h;

    public u(TextInputLayout textInputLayout, l3 l3Var) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.f4887a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R$layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.d = checkableImageButton;
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f4888b = appCompatTextView;
        if (z7.d.l(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginEnd(0);
        }
        View.OnLongClickListener onLongClickListener = this.f4892g;
        checkableImageButton.setOnClickListener(null);
        com.bumptech.glide.d.v(checkableImageButton, onLongClickListener);
        this.f4892g = null;
        checkableImageButton.setOnLongClickListener(null);
        com.bumptech.glide.d.v(checkableImageButton, null);
        int i7 = R$styleable.TextInputLayout_startIconTint;
        if (l3Var.f796b.hasValue(i7)) {
            this.f4890e = z7.d.f(getContext(), l3Var, i7);
        }
        int i10 = R$styleable.TextInputLayout_startIconTintMode;
        TypedArray typedArray = l3Var.f796b;
        if (typedArray.hasValue(i10)) {
            this.f4891f = ViewUtils.parseTintMode(typedArray.getInt(i10, -1), null);
        }
        int i11 = R$styleable.TextInputLayout_startIconDrawable;
        if (typedArray.hasValue(i11)) {
            a(l3Var.b(i11));
            int i12 = R$styleable.TextInputLayout_startIconContentDescription;
            if (typedArray.hasValue(i12) && checkableImageButton.getContentDescription() != (text = typedArray.getText(i12))) {
                checkableImageButton.setContentDescription(text);
            }
            checkableImageButton.setCheckable(typedArray.getBoolean(R$styleable.TextInputLayout_startIconCheckable, true));
        }
        appCompatTextView.setVisibility(8);
        appCompatTextView.setId(R$id.textinput_prefix_text);
        appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        WeakHashMap weakHashMap = o0.f6329a;
        appCompatTextView.setAccessibilityLiveRegion(1);
        appCompatTextView.setTextAppearance(typedArray.getResourceId(R$styleable.TextInputLayout_prefixTextAppearance, 0));
        int i13 = R$styleable.TextInputLayout_prefixTextColor;
        if (typedArray.hasValue(i13)) {
            appCompatTextView.setTextColor(l3Var.a(i13));
        }
        CharSequence text2 = typedArray.getText(R$styleable.TextInputLayout_prefixText);
        this.f4889c = TextUtils.isEmpty(text2) ? null : text2;
        appCompatTextView.setText(text2);
        d();
        addView(checkableImageButton);
        addView(appCompatTextView);
    }

    public final void a(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.d;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.f4890e;
            PorterDuff.Mode mode = this.f4891f;
            TextInputLayout textInputLayout = this.f4887a;
            com.bumptech.glide.d.d(textInputLayout, checkableImageButton, colorStateList, mode);
            b(true);
            com.bumptech.glide.d.q(textInputLayout, checkableImageButton, this.f4890e);
            return;
        }
        b(false);
        View.OnLongClickListener onLongClickListener = this.f4892g;
        checkableImageButton.setOnClickListener(null);
        com.bumptech.glide.d.v(checkableImageButton, onLongClickListener);
        this.f4892g = null;
        checkableImageButton.setOnLongClickListener(null);
        com.bumptech.glide.d.v(checkableImageButton, null);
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
        int paddingStart;
        EditText editText = this.f4887a.f4772e;
        if (editText == null) {
            return;
        }
        if (this.d.getVisibility() == 0) {
            paddingStart = 0;
        } else {
            WeakHashMap weakHashMap = o0.f6329a;
            paddingStart = editText.getPaddingStart();
        }
        int compoundPaddingTop = editText.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.material_input_text_to_prefix_suffix_padding);
        int compoundPaddingBottom = editText.getCompoundPaddingBottom();
        WeakHashMap weakHashMap2 = o0.f6329a;
        this.f4888b.setPaddingRelative(paddingStart, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    public final void d() {
        int i7 = (this.f4889c == null || this.f4893h) ? 8 : 0;
        setVisibility((this.d.getVisibility() == 0 || i7 == 0) ? 0 : 8);
        this.f4888b.setVisibility(i7);
        this.f4887a.o();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        super.onMeasure(i7, i10);
        c();
    }
}
