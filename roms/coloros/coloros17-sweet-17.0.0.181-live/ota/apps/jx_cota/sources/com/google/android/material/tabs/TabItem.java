package com.google.android.material.tabs;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.l3;
import com.google.android.material.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class TabItem extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f4715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Drawable f4716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4717c;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        l3 l3VarE = l3.e(context, attributeSet, R$styleable.TabItem);
        int i7 = R$styleable.TabItem_android_text;
        TypedArray typedArray = l3VarE.f796b;
        this.f4715a = typedArray.getText(i7);
        this.f4716b = l3VarE.b(R$styleable.TabItem_android_icon);
        this.f4717c = typedArray.getResourceId(R$styleable.TabItem_android_layout, 0);
        l3VarE.g();
    }
}
