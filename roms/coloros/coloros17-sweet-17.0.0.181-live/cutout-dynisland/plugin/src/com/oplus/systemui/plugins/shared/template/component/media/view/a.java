package com.oplus.systemui.plugins.shared.template.component.media.view;

import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a extends DefaultItemAnimator {
    public boolean a;

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateAdd(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!this.a) {
            return super.animateAdd(holder);
        }
        holder.itemView.setAlpha(1.0f);
        dispatchAddFinished(holder);
        return false;
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateChange(RecyclerView.ViewHolder oldHolder, RecyclerView.ViewHolder newHolder, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(oldHolder, "oldHolder");
        Intrinsics.checkNotNullParameter(newHolder, "newHolder");
        if (!this.a) {
            return super.animateChange(oldHolder, newHolder, i, i2, i3, i4);
        }
        if (oldHolder == newHolder) {
            dispatchChangeFinished(oldHolder, true);
            return false;
        }
        dispatchChangeFinished(oldHolder, true);
        dispatchChangeFinished(newHolder, false);
        return false;
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateMove(RecyclerView.ViewHolder holder, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!this.a) {
            return super.animateMove(holder, i, i2, i3, i4);
        }
        holder.itemView.setTranslationX(0.0f);
        holder.itemView.setTranslationY(0.0f);
        dispatchMoveFinished(holder);
        return false;
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateRemove(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!this.a) {
            return super.animateRemove(holder);
        }
        holder.itemView.setAlpha(1.0f);
        dispatchRemoveFinished(holder);
        return false;
    }
}
