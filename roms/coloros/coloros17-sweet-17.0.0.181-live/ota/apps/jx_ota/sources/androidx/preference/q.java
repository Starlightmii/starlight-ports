package androidx.preference;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.t1;
import androidx.recyclerview.widget.w1;

/* JADX INFO: loaded from: classes.dex */
public final class q extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Drawable f1952b;
    public int c;
    public boolean d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1953e;

    public /* synthetic */ q(Object obj, int i9) {
        this.f1951a = i9;
        this.f1953e = obj;
    }

    @Override // androidx.recyclerview.widget.b1
    public final void a(Rect rect, View view, RecyclerView recyclerView, t1 t1Var) {
        switch (this.f1951a) {
            case 0:
                if (d(view, recyclerView)) {
                    rect.bottom = this.c;
                }
                break;
            default:
                if (e(view, recyclerView)) {
                    rect.bottom = this.c;
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.b1
    public final void c(Canvas canvas, RecyclerView recyclerView) {
        switch (this.f1951a) {
            case 0:
                if (this.f1952b != null) {
                    int childCount = recyclerView.getChildCount();
                    int width = recyclerView.getWidth();
                    for (int i9 = 0; i9 < childCount; i9++) {
                        View childAt = recyclerView.getChildAt(i9);
                        if (d(childAt, recyclerView)) {
                            int height = childAt.getHeight() + ((int) childAt.getY());
                            this.f1952b.setBounds(0, height, width, this.c + height);
                            this.f1952b.draw(canvas);
                        }
                    }
                    break;
                }
                break;
            default:
                if (this.f1952b != null) {
                    int childCount2 = recyclerView.getChildCount();
                    int width2 = recyclerView.getWidth();
                    for (int i10 = 0; i10 < childCount2; i10++) {
                        View childAt2 = recyclerView.getChildAt(i10);
                        if (e(childAt2, recyclerView)) {
                            int height2 = childAt2.getHeight() + ((int) childAt2.getY());
                            this.f1952b.setBounds(0, height2, width2, this.c + height2);
                            this.f1952b.draw(canvas);
                        }
                    }
                    break;
                }
                break;
        }
    }

    public boolean d(View view, RecyclerView recyclerView) {
        w1 childViewHolder = recyclerView.getChildViewHolder(view);
        boolean z10 = false;
        if (!(childViewHolder instanceof c0) || !((c0) childViewHolder).c) {
            return false;
        }
        boolean z11 = this.d;
        int iIndexOfChild = recyclerView.indexOfChild(view);
        if (iIndexOfChild >= recyclerView.getChildCount() - 1) {
            return z11;
        }
        w1 childViewHolder2 = recyclerView.getChildViewHolder(recyclerView.getChildAt(iIndexOfChild + 1));
        if ((childViewHolder2 instanceof c0) && ((c0) childViewHolder2).f1933b) {
            z10 = true;
        }
        return z10;
    }

    public boolean e(View view, RecyclerView recyclerView) {
        w1 childViewHolder = recyclerView.getChildViewHolder(view);
        boolean z10 = false;
        if (!(childViewHolder instanceof c0) || !((c0) childViewHolder).c) {
            return false;
        }
        boolean z11 = this.d;
        int iIndexOfChild = recyclerView.indexOfChild(view);
        if (iIndexOfChild >= recyclerView.getChildCount() - 1) {
            return z11;
        }
        w1 childViewHolder2 = recyclerView.getChildViewHolder(recyclerView.getChildAt(iIndexOfChild + 1));
        if ((childViewHolder2 instanceof c0) && ((c0) childViewHolder2).f1933b) {
            z10 = true;
        }
        return z10;
    }
}
