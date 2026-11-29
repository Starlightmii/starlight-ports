package com.google.android.material.tabs;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.n3;
import com.google.android.material.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class TabItem extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f5729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Drawable f5730b;
    public final int c;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        n3 n3VarE = n3.e(context, attributeSet, R$styleable.TabItem);
        int i9 = R$styleable.TabItem_android_text;
        TypedArray typedArray = n3VarE.f820b;
        this.f5729a = typedArray.getText(i9);
        this.f5730b = n3VarE.b(R$styleable.TabItem_android_icon);
        this.c = typedArray.getResourceId(R$styleable.TabItem_android_layout, 0);
        n3VarE.g();
    }
}
