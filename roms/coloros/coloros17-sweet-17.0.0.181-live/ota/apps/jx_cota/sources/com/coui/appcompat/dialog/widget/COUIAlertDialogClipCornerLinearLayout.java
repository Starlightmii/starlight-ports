package com.coui.appcompat.dialog.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.coui.appcompat.progressbar.j;
import com.support.appcompat.R$attr;
import com.support.dialog.R$styleable;
import ra.i;

/* JADX INFO: loaded from: classes.dex */
public class COUIAlertDialogClipCornerLinearLayout extends LinearLayoutCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3165c;
    public final boolean d;

    public COUIAlertDialogClipCornerLinearLayout(Context context) {
        super(context);
        this.f3164b = false;
        this.f3165c = false;
        this.d = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f3163a > 0) {
            setClipToOutline(true);
            setOutlineProvider(new j(this, 5));
        }
    }

    public void setBlurBackgroundWindow(boolean z10) {
        this.f3164b = z10;
    }

    public void setIsSupportRoundCornerWhenBlur(boolean z10) {
        this.f3165c = z10;
    }

    public COUIAlertDialogClipCornerLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3164b = false;
        this.f3165c = false;
        this.d = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIAlertDialogClipCornerLinearLayout);
        boolean zJ = i.j();
        this.d = zJ;
        this.f3163a = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIAlertDialogClipCornerLinearLayout_clip_radius, x1.j.f(getContext(), zJ ? R$attr.couiRoundCornerXLRadius : R$attr.couiRoundCornerXL));
        typedArrayObtainStyledAttributes.recycle();
    }

    public COUIAlertDialogClipCornerLinearLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f3164b = false;
        this.f3165c = false;
        this.d = false;
    }
}
