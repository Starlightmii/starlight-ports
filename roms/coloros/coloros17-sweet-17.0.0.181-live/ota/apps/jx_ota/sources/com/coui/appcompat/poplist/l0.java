package com.coui.appcompat.poplist;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.recyclerview.widget.w1;
import com.support.poplist.R$id;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f4033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f4034b;
    public final TextView c;
    public final Space d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f4035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Space f4036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CheckBox f4037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public o0 f4038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4039i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j0 f4040j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ m0 f4041k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(m0 m0Var, View view) {
        super(view);
        this.f4041k = m0Var;
        this.f4033a = (ImageView) view.findViewById(R$id.popup_list_window_item_icon);
        TextView textView = (TextView) view.findViewById(R$id.popup_list_window_item_title);
        this.f4034b = textView;
        textView.getPaint().setLinearText(true);
        textView.getPaint().setSubpixelText(true);
        this.c = (TextView) view.findViewById(R$id.popup_list_window_item_description);
        this.d = (Space) view.findViewById(R$id.popup_list_window_item_title_end_gap);
        this.f4035e = (LinearLayout) view.findViewById(R$id.popup_list_window_item_hint_layout);
        this.f4036f = (Space) view.findViewById(R$id.popup_list_window_item_hint_end_gap);
        CheckBox checkBox = (CheckBox) view.findViewById(R$id.popup_list_window_item_state_icon);
        this.f4037g = checkBox;
        if (checkBox != null) {
            checkBox.setAccessibilityDelegate(m0Var.f4068b);
            checkBox.setBackground(null);
        }
        view.setClickable(true);
        view.setFocusable(true);
        view.setFocusableInTouchMode(false);
        view.setDefaultFocusHighlightEnabled(false);
        this.f4040j = new j0(this, view, 1);
    }
}
