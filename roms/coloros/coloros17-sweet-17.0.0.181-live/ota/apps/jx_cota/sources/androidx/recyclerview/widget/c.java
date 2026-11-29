package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class c extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUIGridRecyclerView f1868a;

    public c(COUIGridRecyclerView cOUIGridRecyclerView) {
        this.f1868a = cOUIGridRecyclerView;
    }

    @Override // androidx.recyclerview.widget.x0
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, p1 p1Var) {
        super.getItemOffsets(rect, view, recyclerView, p1Var);
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        COUIGridRecyclerView cOUIGridRecyclerView = this.f1868a;
        int i7 = cOUIGridRecyclerView.f1794h;
        if (childAdapterPosition % i7 != i7 - 1) {
            float childAdapterPosition2 = ((recyclerView.getChildAdapterPosition(view) % cOUIGridRecyclerView.f1794h) + 1.0f) * cOUIGridRecyclerView.f1788a;
            int iRound = Math.round(Math.round(cOUIGridRecyclerView.f1788a + (childAdapterPosition2 - Math.round(childAdapterPosition2))));
            if (cOUIGridRecyclerView.getLayoutDirection() == 1) {
                rect.left = iRound;
            } else {
                rect.right = iRound;
            }
            Log.d("COUIGridRecyclerView", "   mHorizontalGap = " + cOUIGridRecyclerView.f1788a + " horizontalGap = " + iRound + " getChildAdapterPosition = " + recyclerView.getChildAdapterPosition(view) + " outRect = " + rect);
        }
        if (recyclerView.getChildAdapterPosition(view) < (((int) Math.ceil(recyclerView.mAdapter.getItemCount() / cOUIGridRecyclerView.f1794h)) - 1) * cOUIGridRecyclerView.f1794h) {
            rect.bottom = (int) cOUIGridRecyclerView.f1790c;
        }
    }
}
