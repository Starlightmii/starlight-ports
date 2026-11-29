package com.coui.appcompat.poplist;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.w1;
import com.support.poplist.R$id;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f4013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m0 f4014b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(m0 m0Var, View view) {
        super(view);
        this.f4014b = m0Var;
        this.f4013a = (TextView) view.findViewById(R$id.popup_list_window_header_item_title);
    }
}
