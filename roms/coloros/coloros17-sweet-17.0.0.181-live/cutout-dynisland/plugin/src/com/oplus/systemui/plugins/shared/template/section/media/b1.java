package com.oplus.systemui.plugins.shared.template.section.media;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b1 extends ListAdapter {
    public final /* synthetic */ e1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(e1 e1Var) {
        super(new a1());
        this.a = e1Var;
    }

    public final c1 a(int i) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        View childAt = this.a.s.getChildAt(0);
        RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
        if (recyclerView == null || (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i)) == null || !(viewHolderFindViewHolderForAdapterPosition instanceof c1)) {
            return null;
        }
        return (c1) viewHolderFindViewHolderForAdapterPosition;
    }

    public final void b(List list, com.oplus.systemui.plugins.seedling.notification.surface.viewholder.e eVar) {
        List<com.oplus.systemui.plugins.shared.data.media.model.k> currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        e1 e1Var = this.a;
        if (!((Boolean) ((kotlinx.coroutines.flow.p) e1Var.l.e.b).getValue()).booleanValue() && (list == null || currentList.size() != list.size())) {
            HashSet hashSet = new HashSet(currentList.size());
            for (com.oplus.systemui.plugins.shared.data.media.model.k kVar : currentList) {
                Intrinsics.checkNotNull(kVar);
                hashSet.add(com.heytap.log.strategy.f.B(kVar));
            }
            if (list != null && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!hashSet.contains(com.heytap.log.strategy.f.B((com.oplus.systemui.plugins.shared.data.media.model.k) it.next()))) {
                        e1Var.u = true;
                        break;
                    }
                }
            }
        }
        super.submitList(list, new com.oplus.systemui.plugins.seedling.data.schedule.c(this, currentList, list, this.a, eVar, 2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        Object item = getItem(i);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        return com.heytap.log.strategy.f.B((com.oplus.systemui.plugins.shared.data.media.model.k) item).hashCode();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    /* JADX WARN: Code duplicated, block: B:23:0x0067  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        s1 s1Var;
        c1 holder = (c1) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i < 0 || i >= getCurrentList().size()) {
            return;
        }
        com.oplus.systemui.plugins.shared.data.media.model.k cardModel = (com.oplus.systemui.plugins.shared.data.media.model.k) getCurrentList().get(i);
        Intrinsics.checkNotNull(cardModel);
        getCurrentList().size();
        holder.getClass();
        Intrinsics.checkNotNullParameter(cardModel, "cardModel");
        com.oplus.systemui.plugins.shared.data.media.model.k kVar = holder.d;
        if (kVar != null) {
            if (Intrinsics.areEqual(kVar.a, cardModel.a)) {
                com.oplus.systemui.plugins.shared.data.media.model.k kVar2 = holder.d;
                if ((kVar2 != null ? kVar2.c.a.m : null) == null) {
                    s1Var = holder.b;
                    if (s1Var != null) {
                        s1Var.dispose();
                    }
                    holder.b = null;
                    holder.c = null;
                    holder.d = null;
                } else {
                    if (!Intrinsics.areEqual(kVar2 != null ? kVar2.c.a.m : null, cardModel.c.a.m)) {
                        s1Var = holder.b;
                        if (s1Var != null) {
                            s1Var.dispose();
                        }
                        holder.b = null;
                        holder.c = null;
                        holder.d = null;
                    }
                }
            } else {
                s1Var = holder.b;
                if (s1Var != null) {
                    s1Var.dispose();
                }
                holder.b = null;
                holder.c = null;
                holder.d = null;
            }
        } else {
            s1Var = holder.b;
            if (s1Var != null) {
                s1Var.dispose();
            }
            holder.b = null;
            holder.c = null;
            holder.d = null;
        }
        holder.d = cardModel;
        kotlinx.coroutines.flow.p pVar = holder.c;
        if (pVar != null) {
            pVar.g(cardModel);
        }
        s1 s1Var2 = holder.b;
        if (s1Var2 == null) {
            e1 e1Var = holder.e;
            M m = e1Var.l;
            InterfaceC0172f8 interfaceC0172f8 = m.a;
            kotlinx.coroutines.flow.p pVarA = holder.c;
            if (pVarA == null) {
                pVarA = AbstractC0423o8.a(cardModel);
                holder.c = pVarA;
                Unit unit = Unit.a;
            }
            s1 s1Var3 = new s1(e1Var.k, new K0(interfaceC0172f8, m.b, m, pVarA, e1Var.l.g), holder.a, e1Var.o);
            holder.b = s1Var3;
            s1Var3.m0 = i;
            s1Var3.n0 = e1Var.r;
            s1Var3.b0 = e1Var.v;
            s1Var3.b();
        } else {
            s1Var2.m0 = i;
        }
        holder.itemView.setOnClickListener(new com.oplus.systemui.plugins.shared.template.component.view.b(4, holder));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        e1 e1Var = this.a;
        ViewGroup viewGroup = e1Var.x;
        if (viewGroup == null) {
            View viewInflate = ((LayoutInflater) e1Var.w.getValue()).inflate(R.layout.media_card_section, parent, false);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewInflate;
        }
        e1Var.x = null;
        viewGroup.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return new c1(e1Var, viewGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        c1 holder = (c1) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        s1 s1Var = holder.b;
        if (s1Var != null) {
            s1Var.dispose();
        }
        holder.b = null;
        holder.c = null;
        holder.d = null;
        super.onViewRecycled(holder);
    }
}
