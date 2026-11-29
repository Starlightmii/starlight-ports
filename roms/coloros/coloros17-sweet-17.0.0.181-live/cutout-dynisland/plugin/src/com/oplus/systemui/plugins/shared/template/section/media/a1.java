package com.oplus.systemui.plugins.shared.template.section.media;

import androidx.recyclerview.widget.DiffUtil;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a1 extends DiffUtil.ItemCallback {
    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final boolean areContentsTheSame(Object obj, Object obj2) {
        com.oplus.systemui.plugins.shared.data.media.model.k oldItem = (com.oplus.systemui.plugins.shared.data.media.model.k) obj;
        com.oplus.systemui.plugins.shared.data.media.model.k newItem = (com.oplus.systemui.plugins.shared.data.media.model.k) obj2;
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(com.heytap.log.strategy.f.B(oldItem), com.heytap.log.strategy.f.B(newItem));
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final boolean areItemsTheSame(Object obj, Object obj2) {
        com.oplus.systemui.plugins.shared.data.media.model.k oldItem = (com.oplus.systemui.plugins.shared.data.media.model.k) obj;
        com.oplus.systemui.plugins.shared.data.media.model.k newItem = (com.oplus.systemui.plugins.shared.data.media.model.k) obj2;
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(com.heytap.log.strategy.f.B(oldItem), com.heytap.log.strategy.f.B(newItem));
    }
}
