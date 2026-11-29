package com.oplus.otaui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import rd.a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseUiView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f8300b;
    public float c;
    public int d;

    public BaseUiView(Context context) {
        super(context);
        this.f8299a = 0;
        this.f8300b = 0.0f;
        this.c = 0.1f;
        this.d = 255;
    }

    public a getEndCallback() {
        return null;
    }

    public int getMAlpha() {
        return this.d;
    }

    public float getMBlurMarkFilter() {
        return this.c;
    }

    public int getMRadius() {
        return this.f8299a;
    }

    public float getMScale() {
        return this.f8300b;
    }

    public void setEndCallback(a aVar) {
    }

    public void setMAlpha(int i9) {
        this.d = i9;
        invalidate();
    }

    public void setMBlurMarkFilter(float f3) {
        this.c = f3;
        invalidate();
    }

    public void setMRadius(int i9) {
        this.f8299a = i9;
        invalidate();
    }

    public void setMScale(float f3) {
        this.f8300b = f3;
        invalidate();
    }

    public BaseUiView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8299a = 0;
        this.f8300b = 0.0f;
        this.c = 0.1f;
        this.d = 255;
    }

    public BaseUiView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f8299a = 0;
        this.f8300b = 0.0f;
        this.c = 0.1f;
        this.d = 255;
    }
}
