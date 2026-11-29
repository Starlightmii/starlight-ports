package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUIGridRecyclerView f2047a;

    public c(COUIGridRecyclerView cOUIGridRecyclerView) {
        this.f2047a = cOUIGridRecyclerView;
    }

    @Override // androidx.recyclerview.widget.b1
    public final void a(Rect rect, View view, RecyclerView recyclerView, t1 t1Var) {
        super.a(rect, view, recyclerView, t1Var);
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        COUIGridRecyclerView cOUIGridRecyclerView = this.f2047a;
        int i9 = cOUIGridRecyclerView.f1982h;
        if (childAdapterPosition % i9 != i9 - 1) {
            float childAdapterPosition2 = ((recyclerView.getChildAdapterPosition(view) % cOUIGridRecyclerView.f1982h) + 1.0f) * cOUIGridRecyclerView.f1977a;
            int iRound = Math.round(Math.round(cOUIGridRecyclerView.f1977a + (childAdapterPosition2 - Math.round(childAdapterPosition2))));
            if (cOUIGridRecyclerView.getLayoutDirection() == 1) {
                rect.left = iRound;
            } else {
                rect.right = iRound;
            }
            Log.d("COUIGridRecyclerView", "   mHorizontalGap = " + cOUIGridRecyclerView.f1977a + " horizontalGap = " + iRound + " getChildAdapterPosition = " + recyclerView.getChildAdapterPosition(view) + " outRect = " + rect);
        }
        if (recyclerView.getChildAdapterPosition(view) < (((int) Math.ceil(recyclerView.mAdapter.getItemCount() / cOUIGridRecyclerView.f1982h)) - 1) * cOUIGridRecyclerView.f1982h) {
            rect.bottom = (int) cOUIGridRecyclerView.c;
        }
    }
}
