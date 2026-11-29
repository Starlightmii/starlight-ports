package com.google.android.material.datepicker;

import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.t0;
import androidx.recyclerview.widget.w1;
import com.google.android.material.R$id;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class z extends w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f5557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MaterialCalendarGridView f5558b;

    public z(LinearLayout linearLayout, boolean z10) {
        super(linearLayout);
        TextView textView = (TextView) linearLayout.findViewById(R$id.month_title);
        this.f5557a = textView;
        WeakHashMap weakHashMap = t0.f1408a;
        new androidx.core.view.a0(androidx.core.R$id.tag_accessibility_heading, Boolean.class, 0, 28, 2).g(textView, Boolean.TRUE);
        this.f5558b = (MaterialCalendarGridView) linearLayout.findViewById(R$id.month_grid);
        if (z10) {
            return;
        }
        textView.setVisibility(8);
    }
}
