package com.coui.appcompat.dialog.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.LinearLayoutCompat;
import c2.a;
import com.support.appcompat.R$attr;
import com.support.dialog.R$styleable;
import o9.e;

/* JADX INFO: loaded from: classes.dex */
public class COUIAlertDialogClipCornerLinearLayout extends LinearLayoutCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3474b;
    public boolean c;
    public final boolean d;

    public COUIAlertDialogClipCornerLinearLayout(Context context) {
        super(context);
        this.f3474b = false;
        this.c = false;
        this.d = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f3473a > 0) {
            setClipToOutline(true);
            setOutlineProvider(new a(this, 10));
        }
    }

    public void setBlurBackgroundWindow(boolean z10) {
        this.f3474b = z10;
    }

    public void setIsSupportRoundCornerWhenBlur(boolean z10) {
        this.c = z10;
    }

    public COUIAlertDialogClipCornerLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3474b = false;
        this.c = false;
        this.d = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIAlertDialogClipCornerLinearLayout);
        boolean zD = e.D();
        this.d = zD;
        this.f3473a = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIAlertDialogClipCornerLinearLayout_clip_radius, a8.e.x(zD ? R$attr.couiRoundCornerXLRadius : R$attr.couiRoundCornerXL, getContext()));
        typedArrayObtainStyledAttributes.recycle();
    }

    public COUIAlertDialogClipCornerLinearLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f3474b = false;
        this.c = false;
        this.d = false;
    }
}
