package com.coui.appcompat.edittext;

import a2.a0;
import a2.b0;
import a2.c0;
import a2.d0;
import a2.f0;
import a2.g0;
import a2.h;
import a2.h0;
import a2.w;
import a2.x;
import a2.z;
import a8.e;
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
import b3.d;
import com.coui.appcompat.uiutil.AnimLevel;
import com.support.input.R$attr;
import com.support.input.R$dimen;
import com.support.input.R$id;
import com.support.input.R$layout;
import com.support.input.R$style;
import com.support.input.R$styleable;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class COUIInputView extends ConstraintLayout {
    public static final /* synthetic */ int J = 0;
    public boolean A;
    public final ImageButton B;
    public h C;
    public c0 D;
    public final CheckBox E;
    public final int F;
    public String G;
    public String H;
    public final z I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f3580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f3581b;
    public boolean c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public COUIEditText f3583f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g0 f3584g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f3585h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f3586i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3587j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3588p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3589r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f3590s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f3591t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ValueAnimator f3592u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ValueAnimator f3593v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final com.coui.appcompat.animation.b f3594w;
    public final LinearLayout x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Paint f3595y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final boolean f3596z;

    public COUIInputView(Context context) {
        this(context, null);
    }

    public static void e(COUIInputView cOUIInputView, boolean z10) {
        boolean z11;
        int i9 = 1;
        ImageButton imageButton = cOUIInputView.B;
        if (imageButton != null) {
            boolean z12 = false;
            if (imageButton.getVisibility() == 0) {
                z11 = cOUIInputView.f3583f.f3570r;
            } else {
                z11 = cOUIInputView.f3583f.f3570r && cOUIInputView.getCustomButtonShowNum() < 2;
            }
            if (!z11 || !z10 || TextUtils.isEmpty(cOUIInputView.f3583f.getText().toString())) {
                imageButton.setVisibility(8);
                return;
            }
            AnimLevel animLevel = d.f2616a;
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
            cOUIInputView.post(new z(cOUIInputView, i9));
        }
    }

    private int getCountTextWidth() {
        if (!this.c) {
            return 0;
        }
        Paint paint = this.f3595y;
        TextView textView = this.f3581b;
        if (paint == null) {
            Paint paint2 = new Paint();
            this.f3595y = paint2;
            paint2.setTextSize(textView.getTextSize());
        }
        return ((int) this.f3595y.measureText((String) textView.getText())) + 8;
    }

    private int getCustomButtonShowNum() {
        TextView textView;
        View view = this.f3580a;
        if (!(view instanceof ViewGroup)) {
            return 0;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i9 = 0;
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt.getVisibility() == 0 && (textView = this.f3581b) != null && textView.getId() != childAt.getId()) {
                i9++;
            }
        }
        return i9;
    }

    public final void f(CharSequence charSequence) {
        if (Locale.getDefault().getLanguage().equals("zh")) {
            String str = this.H;
            if (str == null || !str.equals(charSequence.toString())) {
                this.H = charSequence.toString();
                boolean z10 = charSequence.length() > 0 && Pattern.matches("^((13[0-9])|(14[5,7])|(15[0-3,5-9])|(17[0,3,5-8])|(18[0-9])|(147))\\d{8}$", charSequence);
                boolean z11 = charSequence.length() > 0 && Pattern.matches("^([1-9]{1})(\\d{14}|\\d{15}|\\d{16}|\\d{17}|\\d{18})$", charSequence);
                if (!z10 && !z11) {
                    r(charSequence);
                    return;
                }
                this.G = charSequence.toString();
                SpannableString spannableString = new SpannableString(charSequence);
                int length = spannableString.length() / 4;
                for (int i9 = 0; i9 < length; i9++) {
                    if (z10) {
                        int i10 = (i9 + 1) * 4;
                        spannableString.setSpan(new h0(), i10 - 2, i10 - 1, 17);
                    } else {
                        int i11 = (i9 + 1) * 4;
                        spannableString.setSpan(new h0(), i11 - 1, i11, 17);
                    }
                }
                int selectionStart = this.f3583f.getSelectionStart();
                this.f3583f.setText(spannableString);
                COUIEditText cOUIEditText = this.f3583f;
                cOUIEditText.setSelection(Math.min(selectionStart, cOUIEditText.getText().length()));
            }
        }
    }

    public TextView getCountTextView() {
        return this.f3581b;
    }

    public COUIEditText getEditText() {
        return this.f3583f;
    }

    public int getEdittextPaddingBottom() {
        return !TextUtils.isEmpty(this.f3586i) ? getResources().getDimensionPixelSize(R$dimen.coui_input_edit_error_text_has_title_padding_bottom) : (int) getResources().getDimension(com.support.appcompat.R$dimen.coui_input_edit_text_no_title_padding_bottom);
    }

    public int getEdittextPaddingEnd() {
        return this.f3580a.getWidth();
    }

    public int getEdittextPaddingTop() {
        return !TextUtils.isEmpty(this.f3586i) ? getResources().getDimensionPixelSize(R$dimen.coui_input_edit_text_has_title_padding_top) : (int) getResources().getDimension(com.support.appcompat.R$dimen.coui_input_edit_text_no_title_padding_top);
    }

    public CharSequence getHint() {
        return this.f3585h;
    }

    public int getLayoutResId() {
        return R$layout.coui_input_view;
    }

    public int getMaxCount() {
        return this.d;
    }

    public CharSequence getTitle() {
        return this.f3586i;
    }

    public int getTitlePaddingTop() {
        return getResources().getDimensionPixelSize(R$dimen.coui_input_preference_title_padding_top);
    }

    public final void h() {
        k();
        if (this.C == null) {
            h hVar = new h(this, 3);
            this.C = hVar;
            this.f3583f.addTextChangedListener(hVar);
        }
        if (this.D == null) {
            c0 c0Var = new c0(this, 0);
            this.D = c0Var;
            this.f3583f.setOnFocusChangeListener(c0Var);
        }
    }

    public void k() {
        boolean z10 = this.c;
        TextView textView = this.f3581b;
        if (!z10 || this.d <= 0) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        textView.setText(this.f3583f.getText().length() + "/" + this.d);
    }

    public final void l() {
        boolean z10 = this.f3589r;
        TextView textView = this.f3590s;
        if (!z10) {
            textView.setVisibility(8);
            return;
        }
        if (!TextUtils.isEmpty(textView.getText())) {
            textView.setVisibility(0);
        }
        COUIEditText cOUIEditText = this.f3583f;
        b0 b0Var = new b0(this);
        w wVar = cOUIEditText.f3574u0;
        if (wVar.f125m == null) {
            wVar.f125m = new ArrayList();
        }
        if (wVar.f125m.contains(b0Var)) {
            return;
        }
        wVar.f125m.add(b0Var);
    }

    public final void m() {
        boolean z10;
        CheckBox checkBox = this.E;
        if (checkBox.getVisibility() == 0) {
            z10 = this.f3587j;
        } else {
            z10 = this.f3587j && getCustomButtonShowNum() < 2;
        }
        if (!z10) {
            checkBox.setVisibility(8);
            int i9 = this.f3582e;
            if (i9 == -1) {
                return;
            }
            if (i9 == 0) {
                this.f3583f.setInputType(1);
                return;
            }
            if (i9 == 1) {
                this.f3583f.setInputType(2);
                return;
            } else if (i9 != 2) {
                this.f3583f.setInputType(0);
                return;
            } else {
                this.f3583f.setInputType(18);
                return;
            }
        }
        checkBox.setVisibility(0);
        if (this.f3588p == 1) {
            checkBox.setChecked(false);
            int i10 = this.f3582e;
            if (i10 == 1 || i10 == 2) {
                this.f3583f.setInputType(18);
            } else {
                this.f3583f.setInputType(129);
            }
        } else {
            checkBox.setChecked(true);
            int i11 = this.f3582e;
            if (i11 == 1 || i11 == 2) {
                this.f3583f.setInputType(2);
            } else {
                this.f3583f.setInputType(145);
            }
        }
        checkBox.setOnCheckedChangeListener(new d0(this, 0));
    }

    public COUIEditText n(Context context, AttributeSet attributeSet) {
        context.getTheme().applyStyle(R$style.COUIInputViewStyle, true);
        COUIEditText cOUIEditText = new COUIEditText(context, attributeSet, R$attr.couiInputPreferenceEditTextStyle);
        cOUIEditText.setShowDeleteIcon(false);
        cOUIEditText.setVerticalScrollBarEnabled(false);
        cOUIEditText.setMinHeight(this.F);
        return cOUIEditText;
    }

    public boolean o() {
        return this instanceof COUICardSingleInputView;
    }

    public final void p(Context context, AttributeSet attributeSet) {
        COUIEditText cOUIEditTextN = n(context, attributeSet);
        this.f3583f = cOUIEditTextN;
        cOUIEditTextN.setMaxLines(5);
        this.x.addView(this.f3583f, -1, -2);
        if (!TextUtils.isEmpty(this.f3586i)) {
            CharSequence charSequence = this.f3586i;
            TextView textView = this.f3591t;
            textView.setText(charSequence);
            textView.setVisibility(0);
        }
        this.f3583f.setTopHint(this.f3585h);
        if (this.f3596z) {
            this.f3583f.setDefaultStrokeColor(e.v(com.support.appcompat.R$attr.couiColorPrimary, getContext()));
        }
        h();
        m();
        l();
        ImageButton imageButton = this.B;
        if (imageButton != null && !this.f3583f.s0) {
            imageButton.setOnClickListener(new a0(this, 0));
        }
        s(false);
    }

    public void q(Context context, AttributeSet attributeSet) {
        p(context, attributeSet);
    }

    public final void r(CharSequence charSequence) {
        if (this.G != null) {
            String strValueOf = String.valueOf(charSequence);
            int selectionStart = this.f3583f.getSelectionStart();
            this.f3583f.setText(strValueOf);
            COUIEditText cOUIEditText = this.f3583f;
            cOUIEditText.setSelection(Math.min(selectionStart, cOUIEditText.getText().length()));
            this.G = null;
        }
    }

    public final void s(boolean z10) {
        z zVar = this.I;
        if (!z10) {
            zVar.run();
        } else {
            this.f3583f.removeCallbacks(zVar);
            this.f3583f.post(zVar);
        }
    }

    public void setCustomFormat(Boolean bool) {
        this.A = bool.booleanValue();
        if (this.f3583f.getText() == null) {
            return;
        }
        if (o() && this.A) {
            f(this.f3583f.getText());
        } else {
            r(this.f3583f.getText());
        }
    }

    public void setEnableError(boolean z10) {
        if (this.f3589r != z10) {
            this.f3589r = z10;
            l();
            s(false);
        }
    }

    public void setEnableInputCount(boolean z10) {
        this.c = z10;
        h();
        s(true);
    }

    public void setEnablePassword(boolean z10) {
        if (this.f3587j != z10) {
            this.f3587j = z10;
            m();
            s(true);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f3583f.setEnabled(z10);
        this.f3591t.setEnabled(z10);
        this.f3580a.setEnabled(z10);
        this.E.setEnabled(z10);
        this.f3581b.setEnabled(z10);
    }

    public void setErrorStateChangeCallBack(f0 f0Var) {
    }

    public void setHint(CharSequence charSequence) {
        this.f3585h = charSequence;
        this.f3583f.setTopHint(charSequence);
    }

    public void setMaxCount(int i9) {
        this.d = i9;
        h();
    }

    public void setOnEditTextChangeListener(g0 g0Var) {
        this.f3584g = g0Var;
    }

    public void setPasswordType(int i9) {
        if (this.f3588p != i9) {
            this.f3588p = i9;
            m();
            s(true);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null || charSequence.equals(this.f3586i)) {
            return;
        }
        this.f3586i = charSequence;
        if (!TextUtils.isEmpty(charSequence)) {
            CharSequence charSequence2 = this.f3586i;
            TextView textView = this.f3591t;
            textView.setText(charSequence2);
            textView.setVisibility(0);
        }
        s(false);
    }

    public COUIInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIInputView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f3584g = null;
        this.f3594w = new com.coui.appcompat.animation.b(0);
        this.f3595y = null;
        this.f3596z = false;
        this.A = true;
        this.I = new z(this, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIInputView, i9, 0);
        this.f3586i = typedArrayObtainStyledAttributes.getText(R$styleable.COUIInputView_couiTitle);
        this.f3585h = typedArrayObtainStyledAttributes.getText(R$styleable.COUIInputView_couiHint);
        this.f3587j = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIInputView_couiEnablePassword, false);
        this.f3588p = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIInputView_couiPasswordType, 0);
        this.f3589r = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIInputView_couiEnableError, false);
        this.d = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIInputView_couiInputMaxCount, 0);
        this.c = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIInputView_couiEnableInputCount, false);
        this.f3582e = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIInputView_couiInputType, -1);
        this.A = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIInputView_couiInputCustomFormat, true);
        this.f3596z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIInputView_couiEditLineColor, false);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(getLayoutResId(), (ViewGroup) this, true);
        this.f3591t = (TextView) findViewById(R$id.title);
        this.f3581b = (TextView) findViewById(R$id.input_count);
        this.f3590s = (TextView) findViewById(R$id.text_input_error);
        View viewFindViewById = findViewById(R$id.button_layout);
        this.f3580a = viewFindViewById;
        this.x = (LinearLayout) findViewById(R$id.edittext_container);
        this.B = (ImageButton) findViewById(R$id.delete_button);
        this.E = (CheckBox) findViewById(R$id.checkbox_password);
        getResources().getDimensionPixelSize(R$dimen.coui_inputview_delete_button_margin_end_with_passwordicon);
        this.F = getResources().getDimensionPixelOffset(R$dimen.coui_inputView_edittext_content_minheight);
        q(context, attributeSet);
        if (viewFindViewById != null) {
            viewFindViewById.addOnLayoutChangeListener(new x(this, 0));
        }
    }
}
