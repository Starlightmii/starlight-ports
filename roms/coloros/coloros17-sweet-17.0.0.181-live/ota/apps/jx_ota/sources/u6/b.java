package u6;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.view.t0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.t1;
import androidx.recyclerview.widget.w1;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f13280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13281b;
    public int c;
    public int d;

    @Override // androidx.recyclerview.widget.b1
    public final void a(Rect rect, View view, RecyclerView recyclerView, t1 t1Var) {
        if (d(view, recyclerView)) {
            int i9 = this.f13281b;
            if (i9 == 0) {
                i9 = this.c;
            }
            rect.bottom = i9;
        }
    }

    @Override // androidx.recyclerview.widget.b1
    public final void b(Canvas canvas, RecyclerView recyclerView) {
        if (this.f13280a == null) {
            return;
        }
        int childCount = recyclerView.getChildCount();
        int width = recyclerView.getWidth();
        int i9 = this.f13281b;
        if (i9 == 0) {
            i9 = this.c;
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = recyclerView.getChildAt(i10);
            if (d(childAt, recyclerView)) {
                WeakHashMap weakHashMap = t0.f1408a;
                int height = childAt.getHeight() + ((int) childAt.getY());
                this.f13280a.setBounds(0, height, width, height + i9);
                this.f13280a.draw(canvas);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean d(View view, RecyclerView recyclerView) {
        w1 childViewHolder = recyclerView.getChildViewHolder(view);
        int layoutPosition = childViewHolder.getLayoutPosition();
        int itemCount = recyclerView.getAdapter().getItemCount() - 1;
        if (!(childViewHolder instanceof a) || ((a) childViewHolder).b()) {
            if (this.d == 0) {
                return true;
            }
        } else if (this.d == 1 || layoutPosition == itemCount) {
            return false;
        }
        if (layoutPosition < itemCount) {
            Object objFindViewHolderForLayoutPosition = recyclerView.findViewHolderForLayoutPosition(layoutPosition + 1);
            if ((objFindViewHolderForLayoutPosition instanceof a) && !((a) objFindViewHolderForLayoutPosition).a()) {
                return false;
            }
        }
        return true;
    }
}
