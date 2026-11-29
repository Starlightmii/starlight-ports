package androidx.recyclerview.widget;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1914c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1916f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1917g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1918h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1919i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f1920k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1921l;

    public final void a(View view) {
        int layoutPosition;
        int size = this.f1920k.size();
        View view2 = null;
        int i7 = Integer.MAX_VALUE;
        for (int i10 = 0; i10 < size; i10++) {
            View view3 = ((s1) this.f1920k.get(i10)).itemView;
            b1 b1Var = (b1) view3.getLayoutParams();
            if (view3 != view && !b1Var.f1860a.isRemoved() && (layoutPosition = (b1Var.f1860a.getLayoutPosition() - this.d) * this.f1915e) >= 0 && layoutPosition < i7) {
                view2 = view3;
                if (layoutPosition == 0) {
                    break;
                } else {
                    i7 = layoutPosition;
                }
            }
        }
        if (view2 == null) {
            this.d = -1;
        } else {
            this.d = ((b1) view2.getLayoutParams()).f1860a.getLayoutPosition();
        }
    }

    public final boolean b(p1 p1Var) {
        int i7 = this.d;
        return i7 >= 0 && i7 < p1Var.b();
    }

    public final View c(i1 i1Var) {
        List list = this.f1920k;
        if (list == null) {
            View view = i1Var.j(this.d, Long.MAX_VALUE).itemView;
            this.d += this.f1915e;
            return view;
        }
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            View view2 = ((s1) this.f1920k.get(i7)).itemView;
            b1 b1Var = (b1) view2.getLayoutParams();
            if (!b1Var.f1860a.isRemoved() && this.d == b1Var.f1860a.getLayoutPosition()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
