package com.google.android.material.switchmaterial;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import x5.a;

/* JADX INFO: loaded from: classes.dex */
public class SwitchMaterial extends SwitchCompat {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final int f5724g0 = R$style.Widget_MaterialComponents_CompoundButton_Switch;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final int[][] f5725h0 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final a f5726c0;
    public ColorStateList d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public ColorStateList f5727e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f5728f0;

    public SwitchMaterial(Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.d0 == null) {
            int iY = e9.a.y(this, R$attr.colorSurface);
            int iY2 = e9.a.y(this, R$attr.colorControlActivated);
            float dimension = getResources().getDimension(R$dimen.mtrl_switch_thumb_elevation);
            a aVar = this.f5726c0;
            if (aVar.f13563a) {
                dimension += ViewUtils.getParentAbsoluteElevation(this);
            }
            int iB = aVar.b(dimension, iY);
            this.d0 = new ColorStateList(f5725h0, new int[]{e9.a.L(iY, iY2, 1.0f), iB, e9.a.L(iY, iY2, 0.38f), iB});
        }
        return this.d0;
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.f5727e0 == null) {
            int iY = e9.a.y(this, R$attr.colorSurface);
            int iY2 = e9.a.y(this, R$attr.colorControlActivated);
            int iY3 = e9.a.y(this, R$attr.colorOnSurface);
            this.f5727e0 = new ColorStateList(f5725h0, new int[]{e9.a.L(iY, iY2, 0.54f), e9.a.L(iY, iY3, 0.32f), e9.a.L(iY, iY2, 0.12f), e9.a.L(iY, iY3, 0.12f)});
        }
        return this.f5727e0;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f5728f0 && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.f5728f0 && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f5728f0 = z10;
        if (z10) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        } else {
            setThumbTintList(null);
            setTrackTintList(null);
        }
    }

    public SwitchMaterial(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.switchStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SwitchMaterial(Context context, AttributeSet attributeSet, int i9) {
        int i10 = f5724g0;
        super(m6.a.a(context, attributeSet, i9, i10), attributeSet, i9);
        Context context2 = getContext();
        this.f5726c0 = new a(context2);
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R$styleable.SwitchMaterial, i9, i10, new int[0]);
        this.f5728f0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SwitchMaterial_useMaterialThemeColors, false);
        typedArrayObtainStyledAttributes.recycle();
    }
}
