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
import l6.a;
import pa.e;

/* JADX INFO: loaded from: classes.dex */
public class SwitchMaterial extends SwitchCompat {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final int f4713a0 = R$style.Widget_MaterialComponents_CompoundButton_Switch;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final int[][] f4714b0 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public final a T;
    public ColorStateList U;
    public ColorStateList V;
    public boolean W;

    public SwitchMaterial(Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.U == null) {
            int iK = e.k(this, R$attr.colorSurface);
            int iK2 = e.k(this, R$attr.colorControlActivated);
            float dimension = getResources().getDimension(R$dimen.mtrl_switch_thumb_elevation);
            a aVar = this.T;
            if (aVar.f7003a) {
                dimension += ViewUtils.getParentAbsoluteElevation(this);
            }
            int iA = aVar.a(dimension, iK);
            this.U = new ColorStateList(f4714b0, new int[]{e.x(iK, iK2, 1.0f), iA, e.x(iK, iK2, 0.38f), iA});
        }
        return this.U;
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.V == null) {
            int iK = e.k(this, R$attr.colorSurface);
            int iK2 = e.k(this, R$attr.colorControlActivated);
            int iK3 = e.k(this, R$attr.colorOnSurface);
            this.V = new ColorStateList(f4714b0, new int[]{e.x(iK, iK2, 0.54f), e.x(iK, iK3, 0.32f), e.x(iK, iK2, 0.12f), e.x(iK, iK3, 0.12f)});
        }
        return this.V;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.W && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.W && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.W = z10;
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
    public SwitchMaterial(Context context, AttributeSet attributeSet, int i7) {
        int i10 = f4713a0;
        super(a7.a.a(context, attributeSet, i7, i10), attributeSet, i7);
        Context context2 = getContext();
        this.T = new a(context2);
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R$styleable.SwitchMaterial, i7, i10, new int[0]);
        this.W = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SwitchMaterial_useMaterialThemeColors, false);
        typedArrayObtainStyledAttributes.recycle();
    }
}
