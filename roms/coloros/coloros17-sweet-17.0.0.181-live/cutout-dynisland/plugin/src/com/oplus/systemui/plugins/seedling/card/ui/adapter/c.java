package com.oplus.systemui.plugins.seedling.card.ui.adapter;

import androidx.recyclerview.widget.DiffUtil;
import com.oplus.systemui.plugins.seedling.card.ui.model.o;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c extends DiffUtil.Callback {
    public final /* synthetic */ d a;
    public final /* synthetic */ Object b;

    public c(d dVar, List list) {
        this.a = dVar;
        this.b = list;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        return Intrinsics.areEqual(this.a.b.get(i), this.b.get(i2));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        return ((o) this.a.b.get(i)).a == ((o) this.b.get(i2)).a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        return this.a.b.size();
    }
}
