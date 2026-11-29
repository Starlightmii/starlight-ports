package com.coui.appcompat.edittext;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.support.input.R$attr;
import com.support.input.R$dimen;
import com.support.input.R$id;
import com.support.input.R$layout;
import com.support.input.R$style;
import com.support.input.R$styleable;
import s4.c;
import x1.j;

/* JADX INFO: loaded from: classes.dex */
public class COUICardMultiInputView extends ConstraintLayout implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f3207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final COUIEditText f3208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s4.b f3209c;
    public final LinearLayout d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f3210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InputMethodManager f3213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f3214i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3215k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3216l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ValueAnimator f3217m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final c f3218n;

    public COUICardMultiInputView(Context context) {
        this(context, null);
    }

    public static void f(COUICardMultiInputView cOUICardMultiInputView, int i7, int i10) {
        ValueAnimator valueAnimator = cOUICardMultiInputView.f3217m;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            cOUICardMultiInputView.f3217m.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i7, i10);
        cOUICardMultiInputView.f3217m = valueAnimatorOfInt;
        valueAnimatorOfInt.addUpdateListener(new c7.c(7, cOUICardMultiInputView));
        cOUICardMultiInputView.f3217m.setDuration(250L);
        cOUICardMultiInputView.f3217m.setEvaluator(new ArgbEvaluator());
        cOUICardMultiInputView.f3217m.start();
    }

    public COUIEditText getEditText() {
        return this.f3208b;
    }

    public CharSequence getHint() {
        return this.f3207a;
    }

    public int getLayoutResId() {
        return R$layout.coui_multi_input_card_view;
    }

    public final void h() {
        boolean z10 = this.f3211f;
        TextView textView = this.f3210e;
        COUIEditText cOUIEditText = this.f3208b;
        if (!z10 || this.f3212g <= 0) {
            textView.setVisibility(8);
            cOUIEditText.setPadding(cOUIEditText.getPaddingLeft(), cOUIEditText.getPaddingTop(), cOUIEditText.getPaddingRight(), cOUIEditText.getPaddingTop());
            return;
        }
        textView.setVisibility(0);
        textView.setText(cOUIEditText.getText().length() + "/" + this.f3212g);
        cOUIEditText.post(new c(this, 0));
        cOUIEditText.addTextChangedListener(new s4.b(this, 1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        c cVar;
        super.onDetachedFromWindow();
        COUIEditText cOUIEditText = this.f3208b;
        if (cOUIEditText != null && (cVar = this.f3218n) != null) {
            cOUIEditText.removeCallbacks(cVar);
        }
        ValueAnimator valueAnimator = this.f3217m;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.f3217m.cancel();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            LinearLayout linearLayout = this.d;
            int measuredHeight = (linearLayout.getMeasuredHeight() - linearLayout.getPaddingTop()) - linearLayout.getPaddingBottom();
            COUIEditText cOUIEditText = this.f3208b;
            this.j = (measuredHeight - cOUIEditText.getPaddingTop()) - cOUIEditText.getPaddingBottom();
            boolean z10 = cOUIEditText.getLineHeight() * cOUIEditText.getLineCount() > this.j;
            if (this.f3214i.contains((int) motionEvent.getX(), (int) motionEvent.getY()) && z10 && cOUIEditText.getLineCount() >= 1) {
                linearLayout.requestDisallowInterceptTouchEvent(true);
            }
        }
        return false;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i7, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        Rect rect = this.f3214i;
        rect.left = 0;
        rect.top = 0;
        rect.right = getMeasuredWidth();
        rect.bottom = getMeasuredHeight() - this.d.getPaddingBottom();
    }

    public void setHint(CharSequence charSequence) {
        this.f3207a = charSequence;
        this.f3208b.setTopHint(charSequence);
    }

    public void setMaxCount(int i7) {
        this.f3212g = i7;
        h();
    }

    public COUICardMultiInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUICardMultiInputView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f3209c = null;
        this.f3214i = new Rect();
        this.f3216l = false;
        this.f3218n = new c(this, 1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIInputView, i7, 0);
        this.f3207a = typedArrayObtainStyledAttributes.getText(R$styleable.COUIInputView_couiHint);
        this.f3212g = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIInputView_couiInputMaxCount, 0);
        this.f3211f = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIInputView_couiEnableInputCount, false);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(getLayoutResId(), (ViewGroup) this, true);
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.edittext_container);
        this.d = linearLayout;
        context.getTheme().applyStyle(R$style.COUIMultiInputViewStyle, true);
        COUIEditText cOUIEditText = new COUIEditText(context, attributeSet, R$attr.couiCardMultiInputEditTextStyle);
        this.f3208b = cOUIEditText;
        cOUIEditText.setMaxLines(3);
        cOUIEditText.setEllipsize(TextUtils.TruncateAt.END);
        cOUIEditText.setGravity(8388659);
        linearLayout.addView(cOUIEditText, -1, -1);
        linearLayout.addOnLayoutChangeListener(this);
        this.f3210e = (TextView) findViewById(R$id.input_count);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.support_preference_category_layout_title_margin_start);
        this.f3215k = j.d(getContext(), com.support.appcompat.R$attr.couiColorHintNeutral);
        findViewById(R$id.single_card).setOnTouchListener(new s4.a(this, dimensionPixelSize));
        if (this.f3209c == null) {
            this.f3209c = new s4.b(this, 0);
        }
        cOUIEditText.addTextChangedListener(this.f3209c);
        cOUIEditText.setTopHint(this.f3207a);
        h();
    }
}
