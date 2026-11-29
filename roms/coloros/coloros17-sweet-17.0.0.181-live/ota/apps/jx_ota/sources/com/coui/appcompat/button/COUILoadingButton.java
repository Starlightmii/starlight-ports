package com.coui.appcompat.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import androidx.appcompat.R$attr;
import com.support.appcompat.R$styleable;
import com.support.button.R$dimen;
import com.support.button.R$string;
import n1.b;

/* JADX INFO: loaded from: classes.dex */
public class COUILoadingButton extends COUIButton {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public String f3368g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f3369h0;

    public COUILoadingButton(Context context) {
        this(context, null);
    }

    public int getButtonState() {
        return 0;
    }

    public String getLoadingText() {
        return this.f3368g0;
    }

    public boolean getShowLoadingText() {
        return this.f3369h0;
    }

    public void setLoadingText(String str) {
        if (str == null || !this.f3369h0) {
            return;
        }
        this.f3368g0 = str;
    }

    public void setOnLoadingStateChangeListener(b bVar) {
    }

    public void setOriginalText(String str) {
    }

    public void setShowLoadingText(boolean z10) {
        this.f3369h0 = z10;
    }

    public COUILoadingButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.buttonStyle);
    }

    public COUILoadingButton(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f3368g0 = "";
        new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIButton, i9, 0);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIButton_isShowLoadingText, false);
        this.f3369h0 = z10;
        if (z10) {
            String string = typedArrayObtainStyledAttributes.getString(R$styleable.COUIButton_loadingText);
            this.f3368g0 = string;
            if (string == null) {
                this.f3368g0 = "";
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        getText().toString();
        context.getString(R$string.loading_button_dots);
        context.getResources().getDimensionPixelOffset(R$dimen.coui_loading_btn_circle_radius);
        context.getResources().getDimensionPixelOffset(R$dimen.coui_loading_btn_circle_spacing);
    }
}
