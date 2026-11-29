package com.coui.appcompat.poplist;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.w1;
import com.support.poplist.R$id;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f4028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f4029b;
    public o0 c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j0 f4031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m0 f4032g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(m0 m0Var, View view) {
        super(view);
        this.f4032g = m0Var;
        this.f4028a = (ImageView) view.findViewById(R$id.popup_list_window_horizontal_item_icon);
        TextView textView = (TextView) view.findViewById(R$id.popup_list_window_horizontal_item_title);
        this.f4029b = textView;
        textView.getPaint().setLinearText(true);
        textView.getPaint().setSubpixelText(true);
        view.setClickable(true);
        view.setFocusable(true);
        view.setFocusableInTouchMode(false);
        view.setDefaultFocusHighlightEnabled(false);
        this.f4031f = new j0(this, view, 0);
    }
}
