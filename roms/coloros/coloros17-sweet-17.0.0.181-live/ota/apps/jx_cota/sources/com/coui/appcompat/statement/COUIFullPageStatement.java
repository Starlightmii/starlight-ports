package com.coui.appcompat.statement;

import a8.m;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.coui.appcompat.button.COUIButton;
import com.support.statement.R$attr;
import com.support.statement.R$dimen;
import com.support.statement.R$id;
import com.support.statement.R$layout;
import com.support.statement.R$style;
import com.support.statement.R$styleable;
import n5.a;
import n5.b;

/* JADX INFO: loaded from: classes.dex */
public class COUIFullPageStatement extends LinearLayout {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f3938o = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f3939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final COUIButton f3940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final COUIButton f3941c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f3942e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final COUIButton f3943f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f3944g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final COUIMaxHeightScrollView f3945h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ScrollView f3946i;
    public final LinearLayoutCompat j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f3947k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final COUIMaxHeightScrollView f3948l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinearLayout f3949m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final LinearLayout f3950n;

    public COUIFullPageStatement(Context context) {
        this(context, null);
    }

    public final boolean a() {
        return this.f3947k == R$layout.coui_full_page_statement;
    }

    public final void b() {
        if (a()) {
            if (this.d) {
                this.f3949m.setVisibility(8);
                this.f3950n.setVisibility(0);
            } else {
                this.f3949m.setVisibility(0);
                this.f3950n.setVisibility(8);
            }
        }
    }

    public TextView getAppStatement() {
        return this.f3939a;
    }

    public COUIButton getConfirmButton() {
        return (this.d && a()) ? this.f3941c : this.f3940b;
    }

    public TextView getExitButton() {
        return (this.d && a()) ? this.f3943f : this.f3942e;
    }

    public COUIMaxHeightScrollView getScrollTextView() {
        return this.f3945h;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        boolean z10;
        super.onConfigurationChanged(configuration);
        if (this.f3947k == R$layout.coui_full_page_statement_tiny) {
            return;
        }
        if (configuration.smallestScreenWidthDp < 480) {
            z10 = configuration.orientation != 1;
        }
        if (!z10) {
            this.f3940b.getLayoutParams().width = getContext().createConfigurationContext(configuration).getResources().getDimensionPixelOffset(R$dimen.coui_full_page_statement_button_width);
        }
        if (this.d != z10) {
            this.d = z10;
            b();
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        super.onLayout(z10, i7, i10, i11, i12);
        if (this.f3947k == R$layout.coui_full_page_statement_tiny) {
            ViewParent parent = this.f3946i.getParent();
            if (parent instanceof LinearLayout) {
                LinearLayout linearLayout = (LinearLayout) parent;
                int bottom = ((linearLayout.getBottom() - linearLayout.getTop()) - this.f3946i.getTop()) - this.f3946i.getMeasuredHeight();
                ScrollView scrollView = this.f3946i;
                scrollView.layout(scrollView.getLeft(), this.f3946i.getTop() + bottom, this.f3946i.getRight(), this.f3946i.getBottom() + bottom);
            }
        }
    }

    public void setAppStatement(CharSequence charSequence) {
        this.f3939a.setText(charSequence);
    }

    public void setAppStatementTextColor(int i7) {
        this.f3939a.setTextColor(i7);
    }

    public void setButtonDisableColor(int i7) {
        this.f3940b.setDisabledColor(i7);
        if (a()) {
            this.f3941c.setDisabledColor(i7);
        }
    }

    public void setButtonDrawableColor(int i7) {
        this.f3940b.setDrawableColor(i7);
        if (a()) {
            this.f3941c.setDrawableColor(i7);
        }
    }

    public void setButtonListener(b bVar) {
    }

    public void setButtonText(CharSequence charSequence) {
        this.f3940b.setText(charSequence);
        if (a()) {
            this.f3941c.setText(charSequence);
        }
    }

    public void setCustomView(View view) {
        LinearLayoutCompat linearLayoutCompat = this.j;
        if (linearLayoutCompat != null) {
            if (view == null) {
                linearLayoutCompat.removeAllViews();
                this.j.setVisibility(8);
            } else {
                linearLayoutCompat.setVisibility(0);
                this.j.removeAllViews();
                this.j.addView(view);
            }
        }
    }

    public void setExitButtonText(CharSequence charSequence) {
        if (a()) {
            this.f3943f.setText(charSequence);
        }
        this.f3942e.setText(charSequence);
    }

    public void setExitTextColor(int i7) {
        this.f3942e.setTextColor(i7);
    }

    public void setStatementMaxHeight(int i7) {
        this.f3945h.setMaxHeight(i7);
    }

    public void setTitleText(CharSequence charSequence) {
        this.f3944g.setText(charSequence);
    }

    public COUIFullPageStatement(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiFullPageStatementStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUIFullPageStatement(Context context, AttributeSet attributeSet, int i7) {
        int i10 = R$style.Widget_COUI_COUIFullPageStatement;
        super(context, attributeSet, i7, i10);
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIFullPageStatement, i7, i10);
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.COUIFullPageStatement_exitButtonText);
        String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.COUIFullPageStatement_bottomButtonText);
        String string3 = typedArrayObtainStyledAttributes.getString(R$styleable.COUIFullPageStatement_couiFullPageStatementTitleText);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIFullPageStatement_android_layout, R$layout.coui_full_page_statement);
        this.f3947k = resourceId;
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(resourceId, this);
        this.f3939a = (TextView) viewInflate.findViewById(R$id.txt_statement);
        this.f3945h = (COUIMaxHeightScrollView) viewInflate.findViewById(R$id.scroll_text);
        this.d = (context.getResources().getConfiguration().smallestScreenWidthDp < 480) && context.getResources().getConfiguration().orientation != 1;
        this.f3942e = (TextView) viewInflate.findViewById(R$id.txt_exit);
        this.f3940b = (COUIButton) viewInflate.findViewById(R$id.btn_confirm);
        if (a()) {
            this.f3943f = (COUIButton) viewInflate.findViewById(R$id.btn_exit_land);
            this.f3941c = (COUIButton) viewInflate.findViewById(R$id.btn_confirm_land);
            this.f3950n = (LinearLayout) viewInflate.findViewById(R$id.button_layout_land);
            this.f3949m = (LinearLayout) viewInflate.findViewById(R$id.button_layout_normal);
            this.f3941c.setSingleLine(false);
            this.f3941c.setMaxLines(2);
            this.f3941c.setOnClickListener(new a(this, 0));
            this.f3943f.setOnClickListener(new a(this, 1));
        }
        this.f3944g = (TextView) viewInflate.findViewById(R$id.txt_title);
        this.f3948l = (COUIMaxHeightScrollView) viewInflate.findViewById(R$id.title_scroll_view);
        this.f3946i = (ScrollView) viewInflate.findViewById(R$id.scroll_button);
        this.j = (LinearLayoutCompat) viewInflate.findViewById(R$id.custom_functional_area);
        b();
        if (this.f3948l != null) {
            post(new m(11, this));
        }
        q5.a.b(this.f3939a, 2);
        this.f3940b.setSingleLine(false);
        this.f3940b.setMaxLines(2);
        this.f3940b.setOnClickListener(new a(this, 2));
        this.f3942e.setOnClickListener(new a(this, 3));
        q5.a.b(this.f3942e, 4);
        this.f3939a.setText(typedArrayObtainStyledAttributes.getString(R$styleable.COUIFullPageStatement_appStatement));
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIFullPageStatement_couiFullPageStatementTextButtonColor, 0);
        if (color != 0) {
            this.f3942e.setTextColor(color);
        }
        this.f3939a.setTextColor(typedArrayObtainStyledAttributes.getColor(R$styleable.COUIFullPageStatement_couiFullPageStatementTextColor, 0));
        if (string2 != null) {
            this.f3940b.setText(string2);
            if (a()) {
                this.f3941c.setText(string2);
            }
        }
        if (string != null) {
            if (a()) {
                this.f3943f.setText(string);
            }
            this.f3942e.setText(string);
        }
        if (string3 != null) {
            this.f3944g.setText(string3);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
