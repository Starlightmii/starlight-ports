package com.oplus.systemui.plugins.shared.template.component.media.view;

import androidx.recyclerview.widget.DiffUtil;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class j extends DiffUtil.ItemCallback {
    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final boolean areContentsTheSame(Object obj, Object obj2) {
        com.oplus.systemui.plugins.shared.data.media.model.r oldItem = (com.oplus.systemui.plugins.shared.data.media.model.r) obj;
        com.oplus.systemui.plugins.shared.data.media.model.r newItem = (com.oplus.systemui.plugins.shared.data.media.model.r) obj2;
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(oldItem, newItem);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final boolean areItemsTheSame(Object obj, Object obj2) {
        com.oplus.systemui.plugins.shared.data.media.model.r oldItem = (com.oplus.systemui.plugins.shared.data.media.model.r) obj;
        com.oplus.systemui.plugins.shared.data.media.model.r newItem = (com.oplus.systemui.plugins.shared.data.media.model.r) obj2;
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(oldItem, newItem);
    }
}
