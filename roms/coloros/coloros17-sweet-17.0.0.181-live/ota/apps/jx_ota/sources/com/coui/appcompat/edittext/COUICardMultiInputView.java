package com.coui.appcompat.edittext;

import a2.c;
import a2.d;
import a8.e;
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

/* JADX INFO: loaded from: classes.dex */
public class COUICardMultiInputView extends ConstraintLayout implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f3514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final COUIEditText f3515b;
    public final a2.b c;
    public final LinearLayout d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f3516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InputMethodManager f3519h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f3520i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3521j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3522p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3523r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ValueAnimator f3524s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final c f3525t;

    public COUICardMultiInputView(Context context) {
        this(context, null);
    }

    public static void e(COUICardMultiInputView cOUICardMultiInputView, int i9, int i10) {
        ValueAnimator valueAnimator = cOUICardMultiInputView.f3524s;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            cOUICardMultiInputView.f3524s.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i9, i10);
        cOUICardMultiInputView.f3524s = valueAnimatorOfInt;
        valueAnimatorOfInt.addUpdateListener(new d(cOUICardMultiInputView, 0));
        cOUICardMultiInputView.f3524s.setDuration(250L);
        cOUICardMultiInputView.f3524s.setEvaluator(new ArgbEvaluator());
        cOUICardMultiInputView.f3524s.start();
    }

    public final void f() {
        boolean z10 = this.f3517f;
        TextView textView = this.f3516e;
        COUIEditText cOUIEditText = this.f3515b;
        if (!z10 || this.f3518g <= 0) {
            textView.setVisibility(8);
            cOUIEditText.setPadding(cOUIEditText.getPaddingLeft(), cOUIEditText.getPaddingTop(), cOUIEditText.getPaddingRight(), cOUIEditText.getPaddingTop());
            return;
        }
        textView.setVisibility(0);
        textView.setText(cOUIEditText.getText().length() + "/" + this.f3518g);
        cOUIEditText.post(new c(this, 0));
        cOUIEditText.addTextChangedListener(new a2.b(this, 1));
    }

    public COUIEditText getEditText() {
        return this.f3515b;
    }

    public CharSequence getHint() {
        return this.f3514a;
    }

    public int getLayoutResId() {
        return R$layout.coui_multi_input_card_view;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        c cVar;
        super.onDetachedFromWindow();
        COUIEditText cOUIEditText = this.f3515b;
        if (cOUIEditText != null && (cVar = this.f3525t) != null) {
            cOUIEditText.removeCallbacks(cVar);
        }
        ValueAnimator valueAnimator = this.f3524s;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.f3524s.cancel();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            LinearLayout linearLayout = this.d;
            int measuredHeight = (linearLayout.getMeasuredHeight() - linearLayout.getPaddingTop()) - linearLayout.getPaddingBottom();
            COUIEditText cOUIEditText = this.f3515b;
            this.f3521j = (measuredHeight - cOUIEditText.getPaddingTop()) - cOUIEditText.getPaddingBottom();
            boolean z10 = cOUIEditText.getLineHeight() * cOUIEditText.getLineCount() > this.f3521j;
            if (this.f3520i.contains((int) motionEvent.getX(), (int) motionEvent.getY()) && z10 && cOUIEditText.getLineCount() >= 1) {
                linearLayout.requestDisallowInterceptTouchEvent(true);
            }
        }
        return false;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        Rect rect = this.f3520i;
        rect.left = 0;
        rect.top = 0;
        rect.right = getMeasuredWidth();
        rect.bottom = getMeasuredHeight() - this.d.getPaddingBottom();
    }

    public void setHint(CharSequence charSequence) {
        this.f3514a = charSequence;
        this.f3515b.setTopHint(charSequence);
    }

    public void setMaxCount(int i9) {
        this.f3518g = i9;
        f();
    }

    public COUICardMultiInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUICardMultiInputView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.c = null;
        this.f3520i = new Rect();
        this.f3523r = false;
        this.f3525t = new c(this, 1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIInputView, i9, 0);
        this.f3514a = typedArrayObtainStyledAttributes.getText(R$styleable.COUIInputView_couiHint);
        this.f3518g = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIInputView_couiInputMaxCount, 0);
        this.f3517f = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIInputView_couiEnableInputCount, false);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(getLayoutResId(), (ViewGroup) this, true);
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.edittext_container);
        this.d = linearLayout;
        context.getTheme().applyStyle(R$style.COUIMultiInputViewStyle, true);
        COUIEditText cOUIEditText = new COUIEditText(context, attributeSet, R$attr.couiCardMultiInputEditTextStyle);
        this.f3515b = cOUIEditText;
        cOUIEditText.setMaxLines(3);
        cOUIEditText.setEllipsize(TextUtils.TruncateAt.END);
        cOUIEditText.setGravity(8388659);
        linearLayout.addView(cOUIEditText, -1, -1);
        linearLayout.addOnLayoutChangeListener(this);
        this.f3516e = (TextView) findViewById(R$id.input_count);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.support_preference_category_layout_title_margin_start);
        this.f3522p = e.v(com.support.appcompat.R$attr.couiColorHintNeutral, getContext());
        findViewById(R$id.single_card).setOnTouchListener(new a2.a(this, dimensionPixelSize));
        if (this.c == null) {
            this.c = new a2.b(this, 0);
        }
        cOUIEditText.addTextChangedListener(this.c);
        cOUIEditText.setTopHint(this.f3514a);
        f();
    }
}
