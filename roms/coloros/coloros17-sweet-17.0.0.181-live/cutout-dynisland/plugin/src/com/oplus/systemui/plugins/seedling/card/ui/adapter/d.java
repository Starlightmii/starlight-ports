package com.oplus.systemui.plugins.seedling.card.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.log.strategy.f;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.C0057b4;
import com.oplus.systemui.plugins.r8.O3;
import com.oplus.systemui.plugins.seedling.card.ui.model.o;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d extends RecyclerView.Adapter {
    public final Context a;
    public final ArrayList b;
    public final LinkedHashMap c;
    public final com.oplus.systemui.plugins.seedling.card.ui.view.touch.b d;
    public h e;
    public final HashMap f;

    public d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = new ArrayList();
        this.c = new LinkedHashMap();
        this.d = new com.oplus.systemui.plugins.seedling.card.ui.view.touch.b(context, new com.oplus.systemui.plugins.baseservice.common.d(13, this));
        this.f = new HashMap();
    }

    public static final boolean a(d dVar, View view) {
        dVar.getClass();
        return (view instanceof CardView) && !((CardView) view).getBlockViewState();
    }

    public static final O3 b(d dVar, View view) {
        dVar.getClass();
        if (!(view instanceof CardView)) {
            return null;
        }
        C0057b4 c0057b4 = CardView.l;
        HashMap map = dVar.f;
        if (map.get(view) == null) {
            map.put(view, new O3(view));
        }
        return (O3) map.get(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        b holder = (b) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ArrayList arrayList = this.b;
        o oVar = arrayList.isEmpty() ? null : (o) arrayList.get(i);
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardListAdapter", "onBindViewHolder, position: " + i + " viewItem: " + oVar, null, 8);
        if (oVar != null) {
            View view = oVar.c;
            CardView cardView = (CardView) f.I(view);
            com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardListAdapter", "bindViewHolder, seedlingView: " + view + " seedlingViewParent: " + cardView, null, 8);
            CardView cardView2 = holder.a;
            if (cardView2 != null) {
                if (!Intrinsics.areEqual(cardView2, cardView) && cardView != null) {
                    cardView.j();
                }
                cardView2.h(oVar);
            }
            CardView cardView3 = holder.a;
            if (cardView3 != null) {
                cardView3.setOnTouchListener(new a(0, cardView3, this));
                cardView3.setClickable(true);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = b.b;
        LayoutInflater inflater = LayoutInflater.from(this.a);
        Intrinsics.checkNotNullExpressionValue(inflater, "from(...)");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = inflater.inflate(R.layout.seedling_card_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new b(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        b holder = (b) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardListAdapter", "onViewRecycled " + holder.a, null, 8);
        CardView cardView = holder.a;
        if (cardView != null) {
            cardView.j();
        }
        super.onViewRecycled(holder);
    }
}
