package com.oplus.systemui.plugins.seedling.card.ui.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int b = 0;
    public final CardView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (CardView) itemView.findViewById(R.id.seeding_card_view);
    }
}
