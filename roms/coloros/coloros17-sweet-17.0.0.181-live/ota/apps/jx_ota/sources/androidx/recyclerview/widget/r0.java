package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class r0 implements i2, y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f2195a;

    public /* synthetic */ r0(RecyclerView recyclerView) {
        this.f2195a = recyclerView;
    }

    public void a(a aVar) {
        int i9 = aVar.f2024a;
        RecyclerView recyclerView = this.f2195a;
        if (i9 == 1) {
            recyclerView.mLayout.Z(aVar.f2025b, aVar.d);
            return;
        }
        if (i9 == 2) {
            recyclerView.mLayout.c0(aVar.f2025b, aVar.d);
        } else if (i9 == 4) {
            recyclerView.mLayout.d0(aVar.f2025b, aVar.d);
        } else {
            if (i9 != 8) {
                return;
            }
            recyclerView.mLayout.b0(aVar.f2025b, aVar.d);
        }
    }

    public void b(int i9) {
        RecyclerView recyclerView = this.f2195a;
        View childAt = recyclerView.getChildAt(i9);
        if (childAt != null) {
            recyclerView.dispatchChildDetached(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i9);
    }
}
