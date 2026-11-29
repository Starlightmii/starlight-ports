package com.google.android.setupdesign.view;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import com.google.android.setupdesign.R$attr;
import com.google.android.setupdesign.R$id;
import com.google.android.setupdesign.R$layout;
import com.google.android.setupdesign.R$style;
import z6.f;

/* JADX INFO: loaded from: classes.dex */
public class NavigationBar extends LinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Button f5990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Button f5991b;
    public Button c;

    public NavigationBar(Context context) {
        super(a(context));
        b();
    }

    public static ContextThemeWrapper a(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R$attr.sudNavBarTheme, R.attr.colorForeground, R.attr.colorBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId == 0) {
            float[] fArr = new float[3];
            float[] fArr2 = new float[3];
            Color.colorToHSV(typedArrayObtainStyledAttributes.getColor(1, 0), fArr);
            Color.colorToHSV(typedArrayObtainStyledAttributes.getColor(2, 0), fArr2);
            resourceId = fArr[2] > fArr2[2] ? R$style.SudNavBarThemeDark : R$style.SudNavBarThemeLight;
        }
        typedArrayObtainStyledAttributes.recycle();
        return new ContextThemeWrapper(context, resourceId);
    }

    public final void b() {
        View.inflate(getContext(), R$layout.sud_navbar_view, this);
        this.f5990a = (Button) findViewById(R$id.sud_navbar_next);
        this.f5991b = (Button) findViewById(R$id.sud_navbar_back);
        this.c = (Button) findViewById(R$id.sud_navbar_more);
    }

    public Button getBackButton() {
        return this.f5991b;
    }

    public Button getMoreButton() {
        return this.c;
    }

    public Button getNextButton() {
        return this.f5990a;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
    }

    public void setNavigationBarListener(f fVar) {
    }

    public NavigationBar(Context context, AttributeSet attributeSet) {
        super(a(context), attributeSet);
        b();
    }

    @TargetApi(11)
    public NavigationBar(Context context, AttributeSet attributeSet, int i9) {
        super(a(context), attributeSet, i9);
        b();
    }
}
