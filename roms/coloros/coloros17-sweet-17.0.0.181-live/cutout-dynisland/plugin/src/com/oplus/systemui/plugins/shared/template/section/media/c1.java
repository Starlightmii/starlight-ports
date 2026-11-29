package com.oplus.systemui.plugins.shared.template.section.media;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c1 extends RecyclerView.ViewHolder {
    public final ViewGroup a;
    public s1 b;
    public kotlinx.coroutines.flow.p c;
    public com.oplus.systemui.plugins.shared.data.media.model.k d;
    public final /* synthetic */ e1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(e1 e1Var, ViewGroup cardView) {
        super(cardView);
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        this.e = e1Var;
        this.a = cardView;
    }
}
