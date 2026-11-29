package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class n0 implements e2, u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1993a;

    public /* synthetic */ n0(RecyclerView recyclerView) {
        this.f1993a = recyclerView;
    }

    public void a(a aVar) {
        int i7 = aVar.f1836a;
        RecyclerView recyclerView = this.f1993a;
        if (i7 == 1) {
            recyclerView.mLayout.Z(aVar.f1837b, aVar.d);
            return;
        }
        if (i7 == 2) {
            recyclerView.mLayout.c0(aVar.f1837b, aVar.d);
        } else if (i7 == 4) {
            recyclerView.mLayout.d0(aVar.f1837b, aVar.d);
        } else {
            if (i7 != 8) {
                return;
            }
            recyclerView.mLayout.b0(aVar.f1837b, aVar.d);
        }
    }

    public void b(int i7) {
        RecyclerView recyclerView = this.f1993a;
        View childAt = recyclerView.getChildAt(i7);
        if (childAt != null) {
            recyclerView.dispatchChildDetached(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i7);
    }
}
