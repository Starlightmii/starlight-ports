package com.google.android.material.radiobutton;

import a7.a;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.widget.b;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ThemeEnforcement;
import pa.e;
import z7.d;

/* JADX INFO: loaded from: classes.dex */
public class MaterialRadioButton extends AppCompatRadioButton {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f4657g = R$style.Widget_MaterialComponents_CompoundButton_RadioButton;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[][] f4658h = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f4659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4660f;

    public MaterialRadioButton(Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f4659e == null) {
            int iK = e.k(this, R$attr.colorControlActivated);
            int iK2 = e.k(this, R$attr.colorOnSurface);
            int iK3 = e.k(this, R$attr.colorSurface);
            this.f4659e = new ColorStateList(f4658h, new int[]{e.x(iK3, iK, 1.0f), e.x(iK3, iK2, 0.54f), e.x(iK3, iK2, 0.38f), e.x(iK3, iK2, 0.38f)});
        }
        return this.f4659e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f4660f && b.a(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f4660f = z10;
        if (z10) {
            b.c(this, getMaterialThemeColorsTintList());
        } else {
            b.c(this, null);
        }
    }

    public MaterialRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.radioButtonStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialRadioButton(Context context, AttributeSet attributeSet, int i7) {
        int i10 = f4657g;
        super(a.a(context, attributeSet, i7, i10), attributeSet, i7);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R$styleable.MaterialRadioButton, i7, i10, new int[0]);
        int i11 = R$styleable.MaterialRadioButton_buttonTint;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            b.c(this, d.e(context2, typedArrayObtainStyledAttributes, i11));
        }
        this.f4660f = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MaterialRadioButton_useMaterialThemeColors, false);
        typedArrayObtainStyledAttributes.recycle();
    }
}
