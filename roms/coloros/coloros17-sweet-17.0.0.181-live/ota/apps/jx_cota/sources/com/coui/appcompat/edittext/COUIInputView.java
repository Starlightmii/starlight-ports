package com.coui.appcompat.edittext;

import a8.b0;
import a8.z;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import b4.r;
import com.support.input.R$attr;
import com.support.input.R$dimen;
import com.support.input.R$id;
import com.support.input.R$layout;
import com.support.input.R$style;
import com.support.input.R$styleable;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Pattern;
import s4.s;
import s4.t;
import s4.u;
import s4.w;
import s4.x;
import s4.y;
import x1.j;

/* JADX INFO: loaded from: classes.dex */
public class COUIInputView extends ConstraintLayout {
    public static final /* synthetic */ int D = 0;
    public String A;
    public String B;
    public final t C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f3279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f3280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3281c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public COUIEditText f3283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public x f3284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f3285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f3286i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3287k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3288l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextView f3289m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final TextView f3290n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ValueAnimator f3291o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ValueAnimator f3292p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final x3.b f3293q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final LinearLayout f3294r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Paint f3295s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f3296t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3297u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ImageButton f3298v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public com.google.android.material.textfield.a f3299w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.google.android.material.textfield.b f3300x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final CheckBox f3301y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f3302z;

    public COUIInputView(Context context) {
        this(context, null);
    }

    public static void f(COUIInputView cOUIInputView, boolean z10) {
        boolean z11;
        ImageButton imageButton = cOUIInputView.f3298v;
        if (imageButton != null) {
            boolean z12 = false;
            if (imageButton.getVisibility() == 0) {
                z11 = cOUIInputView.f3283f.f3257l;
            } else {
                z11 = cOUIInputView.f3283f.f3257l && cOUIInputView.getCustomButtonShowNum() < 2;
            }
            if (!z11 || !z10 || TextUtils.isEmpty(cOUIInputView.f3283f.getText().toString())) {
                imageButton.setVisibility(8);
                return;
            }
            boolean localVisibleRect = imageButton.getLocalVisibleRect(new Rect());
            int visibility = imageButton.getVisibility();
            boolean zIsShown = imageButton.isShown();
            if (localVisibleRect && visibility == 0 && zIsShown) {
                z12 = true;
            }
            if (z12) {
                return;
            }
            imageButton.setVisibility(4);
            cOUIInputView.post(new t(cOUIInputView, 1));
        }
    }

    private int getCountTextWidth() {
        if (!this.f3281c) {
            return 0;
        }
        Paint paint = this.f3295s;
        TextView textView = this.f3280b;
        if (paint == null) {
            Paint paint2 = new Paint();
            this.f3295s = paint2;
            paint2.setTextSize(textView.getTextSize());
        }
        return ((int) this.f3295s.measureText((String) textView.getText())) + 8;
    }

    private int getCustomButtonShowNum() {
        TextView textView;
        View view = this.f3279a;
        if (!(view instanceof ViewGroup)) {
            return 0;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i7 = 0;
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt.getVisibility() == 0 && (textView = this.f3280b) != null && textView.getId() != childAt.getId()) {
                i7++;
            }
        }
        return i7;
    }

    public TextView getCountTextView() {
        return this.f3280b;
    }

    public COUIEditText getEditText() {
        return this.f3283f;
    }

    public int getEdittextPaddingBottom() {
        return !TextUtils.isEmpty(this.f3286i) ? getResources().getDimensionPixelSize(R$dimen.coui_input_edit_error_text_has_title_padding_bottom) : (int) getResources().getDimension(com.support.appcompat.R$dimen.coui_input_edit_text_no_title_padding_bottom);
    }

    public int getEdittextPaddingEnd() {
        return this.f3279a.getWidth();
    }

    public int getEdittextPaddingTop() {
        return !TextUtils.isEmpty(this.f3286i) ? getResources().getDimensionPixelSize(R$dimen.coui_input_edit_text_has_title_padding_top) : (int) getResources().getDimension(com.support.appcompat.R$dimen.coui_input_edit_text_no_title_padding_top);
    }

    public CharSequence getHint() {
        return this.f3285h;
    }

    public int getLayoutResId() {
        return R$layout.coui_input_view;
    }

    public int getMaxCount() {
        return this.d;
    }

    public CharSequence getTitle() {
        return this.f3286i;
    }

    public int getTitlePaddingTop() {
        return getResources().getDimensionPixelSize(R$dimen.coui_input_preference_title_padding_top);
    }

    public final void h(CharSequence charSequence) {
        if (Locale.getDefault().getLanguage().equals("zh")) {
            String str = this.B;
            if (str == null || !str.equals(charSequence.toString())) {
                this.B = charSequence.toString();
                boolean z10 = charSequence.length() > 0 && Pattern.matches("^((13[0-9])|(14[5,7])|(15[0-3,5-9])|(17[0,3,5-8])|(18[0-9])|(147))\\d{8}$", charSequence);
                boolean z11 = charSequence.length() > 0 && Pattern.matches("^([1-9]{1})(\\d{14}|\\d{15}|\\d{16}|\\d{17}|\\d{18})$", charSequence);
                if (!z10 && !z11) {
                    s(charSequence);
                    return;
                }
                this.A = charSequence.toString();
                SpannableString spannableString = new SpannableString(charSequence);
                int length = spannableString.length() / 4;
                for (int i7 = 0; i7 < length; i7++) {
                    if (z10) {
                        int i10 = (i7 + 1) * 4;
                        spannableString.setSpan(new y(), i10 - 2, i10 - 1, 17);
                    } else {
                        int i11 = (i7 + 1) * 4;
                        spannableString.setSpan(new y(), i11 - 1, i11, 17);
                    }
                }
                int selectionStart = this.f3283f.getSelectionStart();
                this.f3283f.setText(spannableString);
                COUIEditText cOUIEditText = this.f3283f;
                cOUIEditText.setSelection(Math.min(selectionStart, cOUIEditText.getText().length()));
            }
        }
    }

    public final void k() {
        l();
        if (this.f3299w == null) {
            com.google.android.material.textfield.a aVar = new com.google.android.material.textfield.a(8, this);
            this.f3299w = aVar;
            this.f3283f.addTextChangedListener(aVar);
        }
        if (this.f3300x == null) {
            com.google.android.material.textfield.b bVar = new com.google.android.material.textfield.b(2, this);
            this.f3300x = bVar;
            this.f3283f.setOnFocusChangeListener(bVar);
        }
    }

    public void l() {
        boolean z10 = this.f3281c;
        TextView textView = this.f3280b;
        if (!z10 || this.d <= 0) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        textView.setText(this.f3283f.getText().length() + "/" + this.d);
    }

    public final void m() {
        boolean z10 = this.f3288l;
        TextView textView = this.f3289m;
        if (!z10) {
            textView.setVisibility(8);
            return;
        }
        if (!TextUtils.isEmpty(textView.getText())) {
            textView.setVisibility(0);
        }
        COUIEditText cOUIEditText = this.f3283f;
        u uVar = new u(this);
        s sVar = cOUIEditText.f3264o0;
        if (sVar.f8954m == null) {
            sVar.f8954m = new ArrayList();
        }
        if (sVar.f8954m.contains(uVar)) {
            return;
        }
        sVar.f8954m.add(uVar);
    }

    public final void n() {
        boolean z10;
        CheckBox checkBox = this.f3301y;
        if (checkBox.getVisibility() == 0) {
            z10 = this.j;
        } else {
            z10 = this.j && getCustomButtonShowNum() < 2;
        }
        if (!z10) {
            checkBox.setVisibility(8);
            int i7 = this.f3282e;
            if (i7 == -1) {
                return;
            }
            if (i7 == 0) {
                this.f3283f.setInputType(1);
                return;
            }
            if (i7 == 1) {
                this.f3283f.setInputType(2);
                return;
            } else if (i7 != 2) {
                this.f3283f.setInputType(0);
                return;
            } else {
                this.f3283f.setInputType(18);
                return;
            }
        }
        checkBox.setVisibility(0);
        if (this.f3287k == 1) {
            checkBox.setChecked(false);
            int i10 = this.f3282e;
            if (i10 == 1 || i10 == 2) {
                this.f3283f.setInputType(18);
            } else {
                this.f3283f.setInputType(129);
            }
        } else {
            checkBox.setChecked(true);
            int i11 = this.f3282e;
            if (i11 == 1 || i11 == 2) {
                this.f3283f.setInputType(2);
            } else {
                this.f3283f.setInputType(145);
            }
        }
        checkBox.setOnCheckedChangeListener(new z(2, this));
    }

    public COUIEditText o(Context context, AttributeSet attributeSet) {
        context.getTheme().applyStyle(R$style.COUIInputViewStyle, true);
        COUIEditText cOUIEditText = new COUIEditText(context, attributeSet, R$attr.couiInputPreferenceEditTextStyle);
        cOUIEditText.setShowDeleteIcon(false);
        cOUIEditText.setVerticalScrollBarEnabled(false);
        cOUIEditText.setMinHeight(this.f3302z);
        return cOUIEditText;
    }

    public boolean p() {
        return this instanceof COUICardSingleInputView;
    }

    public final void q(Context context, AttributeSet attributeSet) {
        COUIEditText cOUIEditTextO = o(context, attributeSet);
        this.f3283f = cOUIEditTextO;
        cOUIEditTextO.setMaxLines(5);
        this.f3294r.addView(this.f3283f, -1, -2);
        if (!TextUtils.isEmpty(this.f3286i)) {
            CharSequence charSequence = this.f3286i;
            TextView textView = this.f3290n;
            textView.setText(charSequence);
            textView.setVisibility(0);
        }
        this.f3283f.setTopHint(this.f3285h);
        if (this.f3296t) {
            this.f3283f.setDefaultStrokeColor(j.d(getContext(), com.support.appcompat.R$attr.couiColorPrimary));
        }
        k();
        n();
        m();
        ImageButton imageButton = this.f3298v;
        if (imageButton != null && !this.f3283f.f3260m0) {
            imageButton.setOnClickListener(new b0(8, this));
        }
        t(false);
    }

    public void r(Context context, AttributeSet attributeSet) {
        q(context, attributeSet);
    }

    public final void s(CharSequence charSequence) {
        if (this.A != null) {
            String strValueOf = String.valueOf(charSequence);
            int selectionStart = this.f3283f.getSelectionStart();
            this.f3283f.setText(strValueOf);
            COUIEditText cOUIEditText = this.f3283f;
            cOUIEditText.setSelection(Math.min(selectionStart, cOUIEditText.getText().length()));
            this.A = null;
        }
    }

    public void setCustomFormat(Boolean bool) {
        this.f3297u = bool.booleanValue();
        if (this.f3283f.getText() == null) {
            return;
        }
        if (p() && this.f3297u) {
            h(this.f3283f.getText());
        } else {
            s(this.f3283f.getText());
        }
    }

    public void setEnableError(boolean z10) {
        if (this.f3288l != z10) {
            this.f3288l = z10;
            m();
            t(false);
        }
    }

    public void setEnableInputCount(boolean z10) {
        this.f3281c = z10;
        k();
        t(true);
    }

    public void setEnablePassword(boolean z10) {
        if (this.j != z10) {
            this.j = z10;
            n();
            t(true);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f3283f.setEnabled(z10);
        this.f3290n.setEnabled(z10);
        this.f3279a.setEnabled(z10);
        this.f3301y.setEnabled(z10);
        this.f3280b.setEnabled(z10);
    }

    public void setErrorStateChangeCallBack(w wVar) {
    }

    public void setHint(CharSequence charSequence) {
        this.f3285h = charSequence;
        this.f3283f.setTopHint(charSequence);
    }

    public void setMaxCount(int i7) {
        this.d = i7;
        k();
    }

    public void setOnEditTextChangeListener(x xVar) {
        this.f3284g = xVar;
    }

    public void setPasswordType(int i7) {
        if (this.f3287k != i7) {
            this.f3287k = i7;
            n();
            t(true);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null || charSequence.equals(this.f3286i)) {
            return;
        }
        this.f3286i = charSequence;
        if (!TextUtils.isEmpty(charSequence)) {
            CharSequence charSequence2 = this.f3286i;
            TextView textView = this.f3290n;
            textView.setText(charSequence2);
            textView.setVisibility(0);
        }
        t(false);
    }

    public final void t(boolean z10) {
        t tVar = this.C;
        if (!z10) {
            tVar.run();
        } else {
            this.f3283f.removeCallbacks(tVar);
            this.f3283f.post(tVar);
        }
    }

    public COUIInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIInputView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f3284g = null;
        this.f3293q = new x3.b(0);
        this.f3295s = null;
        this.f3296t = false;
        this.f3297u = true;
        this.C = new t(this, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIInputView, i7, 0);
        this.f3286i = typedArrayObtainStyledAttributes.getText(R$styleable.COUIInputView_couiTitle);
        this.f3285h = typedArrayObtainStyledAttributes.getText(R$styleable.COUIInputView_couiHint);
        this.j = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIInputView_couiEnablePassword, false);
        this.f3287k = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIInputView_couiPasswordType, 0);
        this.f3288l = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIInputView_couiEnableError, false);
        this.d = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIInputView_couiInputMaxCount, 0);
        this.f3281c = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIInputView_couiEnableInputCount, false);
        this.f3282e = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIInputView_couiInputType, -1);
        this.f3297u = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIInputView_couiInputCustomFormat, true);
        this.f3296t = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIInputView_couiEditLineColor, false);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(getLayoutResId(), (ViewGroup) this, true);
        this.f3290n = (TextView) findViewById(R$id.title);
        this.f3280b = (TextView) findViewById(R$id.input_count);
        this.f3289m = (TextView) findViewById(R$id.text_input_error);
        View viewFindViewById = findViewById(R$id.button_layout);
        this.f3279a = viewFindViewById;
        this.f3294r = (LinearLayout) findViewById(R$id.edittext_container);
        this.f3298v = (ImageButton) findViewById(R$id.delete_button);
        this.f3301y = (CheckBox) findViewById(R$id.checkbox_password);
        getResources().getDimensionPixelSize(R$dimen.coui_inputview_delete_button_margin_end_with_passwordicon);
        this.f3302z = getResources().getDimensionPixelOffset(R$dimen.coui_inputView_edittext_content_minheight);
        r(context, attributeSet);
        if (viewFindViewById != null) {
            viewFindViewById.addOnLayoutChangeListener(new r(1, this));
        }
    }
}
