package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.oplus.systemui.plugins.R;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0220h0 extends C0583u1 implements InterfaceC0303k0 {
    public final /* synthetic */ C0275j0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0220h0(C0275j0 c0275j0, Context context) {
        super(context, null, R.attr.actionOverflowButtonStyle);
        this.e = c0275j0;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        Tn.a(this, getContentDescription());
        setOnTouchListener(new C0081c0(this, this));
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0303k0
    public final boolean b() {
        return false;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0303k0
    public final boolean c() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.e.l();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int iMax = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            AbstractC0090c9.f(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
        }
        return frame;
    }
}
