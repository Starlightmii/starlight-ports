package com.coui.appcompat.preference;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.w1;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.support.preference.R$id;

/* JADX INFO: loaded from: classes.dex */
public final class y extends w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f4340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final COUICardListSelectedItemLayout f4341b;

    public y(View view) {
        super(view);
        COUICardListSelectedItemLayout cOUICardListSelectedItemLayout = (COUICardListSelectedItemLayout) view;
        this.f4341b = cOUICardListSelectedItemLayout;
        TextView textView = (TextView) view.findViewById(R$id.txt_content);
        this.f4340a = textView;
        textView.setAccessibilityDelegate(new androidx.appcompat.widget.x(3));
        cOUICardListSelectedItemLayout.setClickable(true);
    }
}
