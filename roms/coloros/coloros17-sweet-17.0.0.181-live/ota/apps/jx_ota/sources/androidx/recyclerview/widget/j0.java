package androidx.recyclerview.widget;

import android.view.View;
import com.allawn.cryptography.util.cbor.CborTagType;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2131b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2133f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2134g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2135h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2136i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2137j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f2138k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2139l;

    public final void a(View view) {
        int layoutPosition;
        int size = this.f2138k.size();
        View view2 = null;
        int i9 = CborTagType.MAX_VALUE;
        for (int i10 = 0; i10 < size; i10++) {
            View view3 = ((w1) this.f2138k.get(i10)).itemView;
            f1 f1Var = (f1) view3.getLayoutParams();
            if (view3 != view && !f1Var.f2095a.isRemoved() && (layoutPosition = (f1Var.f2095a.getLayoutPosition() - this.d) * this.f2132e) >= 0 && layoutPosition < i9) {
                view2 = view3;
                if (layoutPosition == 0) {
                    break;
                } else {
                    i9 = layoutPosition;
                }
            }
        }
        if (view2 == null) {
            this.d = -1;
        } else {
            this.d = ((f1) view2.getLayoutParams()).f2095a.getLayoutPosition();
        }
    }

    public final boolean b(t1 t1Var) {
        int i9 = this.d;
        return i9 >= 0 && i9 < t1Var.b();
    }

    public final View c(m1 m1Var) {
        List list = this.f2138k;
        if (list == null) {
            View view = m1Var.j(this.d, Long.MAX_VALUE).itemView;
            this.d += this.f2132e;
            return view;
        }
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            View view2 = ((w1) this.f2138k.get(i9)).itemView;
            f1 f1Var = (f1) view2.getLayoutParams();
            if (!f1Var.f2095a.isRemoved() && this.d == f1Var.f2095a.getLayoutPosition()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
