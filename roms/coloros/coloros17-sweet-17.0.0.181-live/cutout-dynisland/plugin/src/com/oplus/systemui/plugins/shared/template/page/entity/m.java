package com.oplus.systemui.plugins.shared.template.page.entity;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.systemui.plugins.r8.C0108d;
import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.W7;
import com.oplus.systemui.plugins.shared.template.page.viewmodel.B;
import com.oplus.systemui.plugins.shared.template.page.viewmodel.Q;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends RecyclerView.Adapter {
    public final /* synthetic */ q a;

    public m(q qVar) {
        this.a = qVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((Number) ((kotlinx.coroutines.flow.p) ((l) this.a).p.q().b).getValue()).intValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        n holder = (n) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.a.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ViewGroup rootView = holder.a;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        t tVar = holder.b;
        if (tVar != null) {
            tVar.dispose();
        }
        holder.b = null;
        l lVar = (l) holder.c;
        lVar.getClass();
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        B b = lVar.p;
        C0294jj c0294jj = b.e;
        C0108d c0108d = new C0108d(i, c0294jj);
        kotlinx.coroutines.flow.o oVar = new kotlinx.coroutines.flow.o();
        Object obj = ((com.oplus.systemui.plugins.shared.data.model.c) c0294jj.getValue()).b().get(i);
        W7 w7 = b.d;
        t tVar2 = new t(lVar.n, lVar.o, new Q(b.c, w7, kotlinx.coroutines.flow.c.f(c0108d, w7, oVar, obj), b.f, b.g, b.h, b.i), rootView);
        com.oplus.systemui.plugins.shared.template.animator.page.d dVar = lVar.d;
        if (dVar != null) {
            tVar2.j(dVar);
        }
        holder.b = tVar2;
        tVar2.b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        q qVar = this.a;
        View viewInflate = LayoutInflater.from(qVar.g).inflate(qVar.h, parent, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        viewGroup.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return new n(qVar, viewGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        n holder = (n) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        t tVar = holder.b;
        if (tVar != null) {
            tVar.dispose();
        }
        holder.b = null;
        super.onViewRecycled(holder);
    }
}
