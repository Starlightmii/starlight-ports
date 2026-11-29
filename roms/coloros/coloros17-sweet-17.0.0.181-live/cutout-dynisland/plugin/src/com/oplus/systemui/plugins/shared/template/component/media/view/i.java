package com.oplus.systemui.plugins.shared.template.component.media.view;

import android.content.Context;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class i extends LinearSmoothScroller {
    public final long a;
    public final /* synthetic */ LyricsRecyclerView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(LyricsRecyclerView lyricsRecyclerView, Context context, long j) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = lyricsRecyclerView;
        this.a = j;
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public final int calculateDtToFit(int i, int i2, int i3, int i4, int i5) {
        LyricsRecyclerView lyricsRecyclerView = this.b;
        int i6 = i3 + lyricsRecyclerView.q;
        int i7 = i6 - i;
        if (i2 > i) {
            return i7;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = lyricsRecyclerView.findViewHolderForAdapterPosition(getTargetPosition());
        if (viewHolderFindViewHolderForAdapterPosition == null || viewHolderFindViewHolderForAdapterPosition.itemView.getHeight() <= 0) {
            return 0;
        }
        return i6 - viewHolderFindViewHolderForAdapterPosition.itemView.getTop();
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public final int calculateTimeForDeceleration(int i) {
        return (int) this.a;
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public final int calculateTimeForScrolling(int i) {
        return (int) this.a;
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public final int getVerticalSnapPreference() {
        return -1;
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public final void onStart() {
        super.onStart();
        int targetPosition = getTargetPosition();
        LyricsRecyclerView lyricsRecyclerView = this.b;
        int i = lyricsRecyclerView.c;
        int i2 = lyricsRecyclerView.u;
        StringBuilder sbN = com.heytap.log.a.n("CenterSmoothScroller#onStart target=", targetPosition, i, " currentPosition=", " gen=");
        sbN.append(i2);
        com.oplus.systemui.plugins.common.util.o.d("Template", "LyricsRecyclerView", sbN.toString(), null, 8);
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public final void onStop() {
        super.onStop();
        int targetPosition = getTargetPosition();
        LyricsRecyclerView lyricsRecyclerView = this.b;
        int i = lyricsRecyclerView.c;
        int i2 = lyricsRecyclerView.u;
        h hVar = lyricsRecyclerView.z;
        int i3 = hVar.a;
        int i4 = hVar.b;
        StringBuilder sbN = com.heytap.log.a.n("CenterSmoothScroller#onStop target=", targetPosition, i, " currentPosition=", " gen=");
        com.heytap.log.a.x(sbN, i2, " transition=[", i3, ",");
        com.oplus.systemui.plugins.common.util.o.d("Template", "LyricsRecyclerView", com.heytap.log.a.i(sbN, i4, "] "), null, 8);
        int i5 = hVar.a;
        int i6 = hVar.b;
        if (i6 < 0 || i6 == lyricsRecyclerView.c || i6 < 0) {
            return;
        }
        lyricsRecyclerView.m(new c(i6, lyricsRecyclerView, 4));
    }
}
