package com.coui.appcompat.tablayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.l3;
import com.support.tablayout.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public final class COUITabItem extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f3984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Drawable f3985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3986c;

    public COUITabItem(Context context) {
        this(context, null);
    }

    public COUITabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        l3 l3VarE = l3.e(context, attributeSet, R$styleable.COUITabItem);
        int i7 = R$styleable.COUITabItem_android_text;
        TypedArray typedArray = l3VarE.f796b;
        this.f3984a = typedArray.getText(i7);
        this.f3985b = l3VarE.b(R$styleable.COUITabItem_android_icon);
        this.f3986c = typedArray.getResourceId(R$styleable.COUITabItem_android_layout, 0);
        l3VarE.g();
    }
}
